package com.ecommerce.ecommerce.service.impl;

import com.ecommerce.ecommerce.model.ChatHistory;
import com.ecommerce.ecommerce.model.User;
import com.ecommerce.ecommerce.repository.ChatHistoryRepsitory;
import com.ecommerce.ecommerce.repository.UserRepsitory;
import com.ecommerce.ecommerce.service.ChatHistoryService;
import com.ecommerce.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {

    @Autowired
    private ChatHistoryRepsitory chatHistoryRepsitory;

    // save user in database
//    @Override
//    public User saveUser(User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        return userRepsitory.save(user);
//    }

    // get all user form database
    @Override
    public ChatHistory insertOrUpdateChatHistory(ChatHistory chat) {
         System.out.println(chatHistoryRepsitory.findByIdUser(1).orElse(null));
         System.out.println(chatHistoryRepsitory.findByIdUser(0).orElse(null));
        if (chatHistoryRepsitory.findByIdUser(chat.getIdUser()).isPresent()) {
            ChatHistory previousEntry = chatHistoryRepsitory.findByIdUser(chat.getIdUser()).get();
            chat.setId(previousEntry.getId());
            System.out.println(chat.toString());
        }
        return chatHistoryRepsitory.save(chat);
        // return chat;
    }

    @Override
    public ChatHistory getPreviousChat(int userId) {
        return chatHistoryRepsitory.findByIdUser(userId).orElse(null);
    }

}