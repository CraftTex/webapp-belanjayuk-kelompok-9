package com.ecommerce.ecommerce.controller;

import com.ecommerce.ecommerce.dto.LoginRequest;
import com.ecommerce.ecommerce.dto.OrderRequest;
import com.ecommerce.ecommerce.model.Alamat;
import com.ecommerce.ecommerce.model.Order;
import com.ecommerce.ecommerce.service.OrderService;
import com.midtrans.Midtrans;
import com.midtrans.httpclient.SnapApi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@CrossOrigin(origins = "*", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
        RequestMethod.DELETE })

@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest orderRequest) {
        try {
            // Memanggil layanan untuk menyimpan pesanan
            Order order = orderService.saveOrder(orderRequest.getIdUser(), orderRequest.getCartIds());

            // Mengembalikan respons sukses
            return ResponseEntity.ok(order);
        } catch (IllegalArgumentException e) {
            // Menangani error jika ID keranjang tidak valid
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            // Menangani error lainnya
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while creating the order.");
        }
    }

    @PostMapping
    public ResponseEntity<Order> saveOrder(@RequestBody Order order) {
        return new ResponseEntity<Order>(orderService.saveAndUpdateOrder(order), HttpStatus.CREATED);
    }

    // GetAll Rest Api
    @GetMapping
    public List<Order> getAllOrder(@RequestParam(required = false) String id) {
        return orderService.getAllOrder(id);
    }

    // Get by Id Rest Api
    @GetMapping("{id}")
    // localhost:8080/api/orders/1
    public ResponseEntity<Order> getOrderById(@PathVariable("id") long orderID) {
        return new ResponseEntity<Order>(orderService.getOrderById(orderID), HttpStatus.OK);
    }

    // Get by User_Id Rest Api
//    @GetMapping("user/{id}")
//    // localhost:8080/api/orders/1
//    public ResponseEntity<?> getOrderByUserId(@PathVariable("id") long orderID) {
//        return new ResponseEntity<Optional<Order>>(orderService.getUserOrder(orderID), HttpStatus.OK);
//    }

    // Update Rest Api
    @PostMapping("/edit/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable("id") long id,
            @RequestBody Order order) {
        return new ResponseEntity<Order>(orderService.updateOrder(order, id), HttpStatus.OK);
    }

    // Delete Rest Api
    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable("id") long id) {
        // delete order from db
        orderService.deleteOrder(id);
        return new ResponseEntity<String>("Order deleted Successfully.", HttpStatus.OK);
    }

    @GetMapping("/user/{idUser}")
    public ResponseEntity<?> getOrderByUser(@PathVariable long idUser) {
        List<Order> allOrder = orderService.getAllOrder(null);
        System.out.println("Received Request for User : "+idUser);

        List<Order> filteredOrder =  allOrder.stream().filter(order -> Objects.equals(idUser, order.getIdUser())).toList();
        return new ResponseEntity<List<Order>>(filteredOrder, HttpStatus.OK);
    }

    public Map<String, Object> requestBody(String total) {
        UUID idRand = UUID.randomUUID();
        Map<String, Object> params = new HashMap<>();

        Map<String, String> transactionDetails = new HashMap<>();
        transactionDetails.put("order_id", idRand.toString());
        transactionDetails.put("gross_amount", total);

        Map<String, String> creditCard = new HashMap<>();
        creditCard.put("secure", "true");

        params.put("transaction_details", transactionDetails);
        params.put("credit_card", creditCard);

        return params;
    }

    // @Value("$api.key.midtrans")
    private static String midTransKey = null;

    @PostMapping("/payment")
    public ResponseEntity<?> createTransaction(@RequestBody Map<String,String> request) {
        try {
            // TODO: FIX checkout.html's javascript to the updated format
            String total = request.get("total");
            String orderId = getOrderId(request);
            System.out.println("Received orderId : "+ orderId +", with a total of : "+ total);
            // TODO: this is only a bandaid fix just so the program runs, in production throw an error
            if (Objects.equals(midTransKey, null)) {
                return ResponseEntity.status(501).body("not implemented");
            }
            Midtrans.serverKey = midTransKey;
            Midtrans.isProduction = false;
            String transactionToken = SnapApi.createTransactionToken(requestBody(total));
            return ResponseEntity.ok(transactionToken);
//              return ResponseEntity.ok(200);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    private static String getOrderId(Map<String, String> request) {
        return request.get("orderId");
    }

    // just for testing
    public static void main(String[] args) {
        System.out.println(Objects.equals(midTransKey, null));
    }
}