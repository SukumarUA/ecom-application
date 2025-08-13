package controller;

import model.User;
import service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    /*@GetMapping("/users")
    public List<User> getUsers() {}

    @Autowired
    private UserService userService;

    private List<User> userList = new ArrayList<>();*/

    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
    }
    
    /*@GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable long id){
        return ResponseEntity.ok(Optional.ofNullable(userService.fetchUser(id)));
    }*/

    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable long id) {
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping("/api/users")
    public  ResponseEntity <String>  createUser(@RequestBody User user){
        userService.addUser(user);
        /*userList.add(user);*/
        return ResponseEntity.ok("User created");
    }

    /*@PutMapping("/api/users/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable long id,
            @RequestBody User updatedUser) {

        return userService.updatedUser(id, updatedUser)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }*/

    @PutMapping("/api/users/{id}")
    public ResponseEntity<Boolean> updateUser(@PathVariable long id, @RequestBody User updatedUser) {
        return userService.updateUser(id, updatedUser)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }




}
