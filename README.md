# THIS APP IS NOT PRODUCTION READY, DO NOT USE IT ON PRODUCTION


![Main Screenshot](Example.png)  
This is a simple web app for a shopping with an attached ai chatbot. The Chatbot is accessible inside the dropdown menu under your profile picture (click the user profile picture). The Chatbot is running gemini flash 3.5 and it is prompted to act as your guide (see `AiController.java`), although it **could be susceptible to prompt injection** as there are only basic prompt based measures used to keep the model in check.  
This app also has some level of midtrans integration but **it was not tested** so use it at your own risk.

## Running
To run the app, you will need atleast JDK version 23 installed and a mysql database server. Do note that this project will **automatically create a new database inside the server**
#### 1. Creating `application.properties`
Head to `src\main\resources` and make a copy of `application.properties.example` and remove the `.example`, open it and fill in the blanks (you can leave the `api.key.midtrans` as is since its disabled currently).
#### 2. Build and Run
Navigate to the root folder of the project and run `mvnw.cmd spring-boot:run`.  
Alternatively if you are using an IDE like IntelliJ or VS Code with the Java Extension, you could run it directly from  
`src\main\java\com\ecommerce\ecommerce\EcommerceApplication.java`
#### 3. Accessing the App
Open your browser and navigate to `http://localhost:9000/login` and you should be directed to the login page, just register an account and head towrads the chatbot to start using it.

### Acknowledgement
    This was a university group project that I was a part of.  
    I only worked on the Chatbot section of the app and some minor bug fixes, everything else was created by Muhammad Ilyas Alyasa for a completely different group project before he reused it as the base for this group project, so full credits to him. 
    This project is reuploaded on my personal github page as the original repository is managed by our university and couldn't be set to public.  
    The purpose of this repository is to showcase my part of the project and therefore do not include the mobile app section developed by my group members Danu Tryas Pristowo, John Andrew Goodman, and Ramadhani Saputra.  
    Finally since this project was originally given to me through a copy, there were no commit history older than mine which i deleted as it leaked an API key.
    
    My group:
        Danu Tryas Pristowo (danutryas)
        John Andrew Goodman 
        Muhammad Ilyas Alyasa 
        Ramadhani Saputra (lengkomekdi)
        Muhammad Nadine Zuhdan Azra (CraftTex)
    
    