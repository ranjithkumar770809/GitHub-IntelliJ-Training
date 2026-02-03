package com.example.demo.controller;

import com.example.demo.Service.DemoService;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.model.User;
import com.example.demo.utility.jwtutil;
import io.jsonwebtoken.Jwt;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService)
    {
        this.demoService=demoService;
    }
//ResponseEntity<List<user>>

    @GetMapping("/listview/{id}")                  //  ------------------------------>  Return Single User
    public ResponseEntity<UserResponse> display(@PathVariable Long id)
    {
        UserResponse user=demoService.display(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/listview")
    public ResponseEntity<List<User>> display(HttpServletRequest request) {           //Get All User
        List<User> users = demoService.display();
        System.out.println("Method: " + request.getMethod());
        return ResponseEntity.ok(users);
    }

//    @PutMapping("/update/{id}")         // Update User
//    public ResponseEntity<User> update(@PathVariable Long id,@RequestBody User userdetail)
//    {
//        User update = demoService.update(id, userdetail);
//        return ResponseEntity.ok(update);
//    }

    @DeleteMapping("/delete/{id}")      //Delete User
    public ResponseEntity<String> delete(@PathVariable Long id)
    {
        demoService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
//    public ResponseEntity<User> delete(@PathVariable Long id)
//    {
//        //Optional<User> delete =demoService.delete(id);
//        return ResponseEntity.ok(delete);
//    }
//@Autowired
//    private UserService userService;
//
//    @PutMapping("/{id}")
//    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
//        User updatedUser = userService.updateUser(id, userDetails);
//        return ResponseEntity.ok(updatedUser);
//    }

//    public ResponseEntity<List<UserRequest>> display(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        List<UserRequest> users=demoService.display();
//        System.out.println("Method: "+request.getMethod());
//        response.setStatus(204);
//        ObjectMapper mapper=new ObjectMapper();
//        mapper.writeValue(response.getWriter(), users);
//        return ResponseEntity.ok(users);
//    }

    @GetMapping("/greet")
    public String MethodName()      //MethodName is define as  Name of the Method
    {
        return "Hello Rk World!";
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserRequest user)
    {
        //demoService.createuser(user);
        //System.out.println(user);
        UserRequest createduser=demoService.createuser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(createduser);
    }

    @PutMapping("/update/{id}")         // Update User
    public ResponseEntity<User> update(@PathVariable Long id,@RequestBody User userdetail)
    {
        User update = demoService.update(id, userdetail);
        return ResponseEntity.ok(update);
    }

    @GetMapping("/login/{email}/{password}")
    public ResponseEntity<String> login(@PathVariable String email, @PathVariable String password)
    {
        String log=demoService.login(email,password);
        return ResponseEntity.ok(log);
    }


    @PostMapping("/test/login")
    public ResponseEntity<String> login(HttpServletResponse response){
        String token = jwtutil.generateToken(2,"rak@gmail.com");
        Cookie cookie =new Cookie("RK",token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60 * 1000);
        response.addCookie(cookie);
        return ResponseEntity.ok("Login Successful");
    }

//    @PostMapping("/test")
//    public User fun(@RequestBody User user)
//    {
//
//    }


}
