/*package com.example.demo.Service;

import com.example.demo.dto.userDTO;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DemoService {
    List<userDTO> users =new ArrayList<>();

    public userDTO createuser(userDTO user)         // display == getAllUsers
    {
        users.add(user);
        return user;
    }
    public List<userDTO> display()
    {
        return users;
    }
}  */


package com.example.demo.Service;

import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.exception.ResourceNotFoundException;
import  com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
//import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DemoService {
    //    List<userDTO> users =new ArrayList<>();
    private UserRepository userRepository;
    public UserRequest createuser(UserRequest user)
    {
        //users.add(user);
        User user1 = new User();
        user1.setName(user.getName());
        user1.setEmail(user.getEmail());
        user1.setPassword(user.getPassword());
        userRepository.save(user1);
        return user;
    }
    public DemoService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

    public List<User> display(){    return userRepository.findAll();}         //  ---------------  >Get All User}

//    public UserResponse display(Long id) { // display == getAllUsers
//        Optional<User> op=userRepository.findById(id);            //    ------------> Return Single User
//        if (op.isPresent()){
//        User user=op.get();
//        UserResponse response=new UserResponse();
//        response.setName(user.getName());
//        response.setEmail(user.getEmail());
//        return response;}
//        else {
//            throw new ResourceNotFoundException("User Not Found");
//        }
//    }

    public User update(Long id,User userdetail)         //  --------->
    {
        Optional<User> op=userRepository.findById(id);//orElseThrow(() -> new RuntimeException("User Not Found"));
        if (op.isPresent())
        {
            User exist = op.get();
            exist.setName(userdetail.getName());
            exist.setEmail(userdetail.getEmail());
            return userRepository.save(exist);
        }
        return userdetail;
    }

    public void  delete(Long id)
    {
//        Optional<User> op= userRepository.findById(id);
//        if (op.isPresent())
//        {}
            userRepository.deleteById(id);
//            return op;
    }

    public UserResponse display(Long id) { // display == getAllUsers
        Optional<User> op=userRepository.findById(id);            //    ------------> Return Single User
        if (op.isPresent()){
            User user=op.get();
            UserResponse response=new UserResponse();
            response.setName(user.getName());
            response.setEmail(user.getEmail());
            return response;}
        else {
            throw new ResourceNotFoundException("User Not Found");
        }
    }

    public String login(String email,String password) { // display == getAllUsers
        User op=userRepository.findAllByEmail((email));
        if ( op!=null && op.getEmail().equals(email) && op.getPassword().equals(password)){
            return "Successfully Login!";}
        else {
            return "Failed to Login : Enter the Valid Details";
        }
    }

}

