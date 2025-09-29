package br.com.cartify.user.controller;

import br.com.cartify.doc.UserDocs;
import br.com.cartify.user.DTO.UserResponseDTO;
import br.com.cartify.user.service.UserService;
import br.com.cartify.user.entity.UserSpecification;
import br.com.cartify.user.DTO.UserDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController implements UserDocs {

    private static final int MAX_PAGE_SIZE = 100;
    @Autowired
    UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserDTO userDTO) {
        UserResponseDTO created = userService.registerUser(userDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> viewAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "25") int size,
            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String phoneNumber
    )
    {
        Pageable pageable = PageRequest.of(page, size);
        UserSpecification specification = new UserSpecification(fullName, email, address, phoneNumber);

        List<UserResponseDTO> users = userService
                .getAllUsers(specification, pageable)
                .map(UserResponseDTO::new)
                .toList();

        return ResponseEntity.ok(users);
    }
}
