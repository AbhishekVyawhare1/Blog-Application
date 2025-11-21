    package com.blog.controllers;

    import com.blog.payloads.ApiResponse;
    import com.blog.payloads.UserDto;
    import com.blog.services.UserService;
    import jakarta.validation.Valid;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.security.access.prepost.PreAuthorize;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/api/users")
    public class UserController {

        @Autowired
        private UserService userService;

        @PostMapping("/add")
        public ResponseEntity<UserDto> saveUsers(@Valid @RequestBody UserDto userDto) {
            UserDto userDto1 = this.userService.createUser(userDto);
            return new ResponseEntity<>(userDto1, HttpStatus.CREATED);
        }

        @GetMapping("/")
        public ResponseEntity<List<UserDto>> getAllUsers() {
            List<UserDto> allUsers = this.userService.getAllUsers();
            return new ResponseEntity<>(allUsers,HttpStatus.OK);
        }

        @GetMapping("/{userId}")
        public ResponseEntity<UserDto> getUserById(@PathVariable Integer userId) {
            UserDto userById = this.userService.getUserById(userId);
            return new ResponseEntity<>(userById,HttpStatus.OK);
        }

        @PutMapping("/{userId}")
        public ResponseEntity<UserDto> updateUserBydId(@Valid @RequestBody UserDto userDto, @PathVariable Integer userId) {
            UserDto userDto1 = this.userService.updateUsers(userDto, userId);
            return  new ResponseEntity<>(userDto1,HttpStatus.OK);
        }

//        @PreAuthorize("hasRole('ADMIN')")
        @DeleteMapping("/{userId}")
        public ResponseEntity<ApiResponse> deleteById(@PathVariable Integer userId) {
                this.userService.deleteUserById(userId);
                return new ResponseEntity<ApiResponse>(new ApiResponse("User Deleted SuccessFully",true),HttpStatus.OK);
        }

    }
