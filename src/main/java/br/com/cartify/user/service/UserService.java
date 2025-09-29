package br.com.cartify.user;

import br.com.cartify.auth.AuthProvider;
import br.com.cartify.exception.EmailAlreadyInUseRuntimeException;
import br.com.cartify.user.entity.User;
import br.com.cartify.user.entity.UserDTO;
import br.com.cartify.user.entity.UserResponseDTO;
import br.com.cartify.user.entity.UserRole;
import br.com.cartify.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO registerUser (UserDTO userDTO){
        String normalizedEmail = userDTO.email().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new EmailAlreadyInUseRuntimeException();
        }

        User user = new User();
        user.setFullName(userDTO.fullName());
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(userDTO.password()));
        user.setAddress(userDTO.address());
        user.setPhoneNumber(userDTO.phoneNumber());
        user.setActive(true);
        user.setRole(UserRole.USER);
        user.setProvider(AuthProvider.LOCAL);

        User saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getUserId(),
                saved.getFullName(),
                saved.getEmail(),
                saved.getAddress(),
                saved.getPhoneNumber()
        );
    }
    public Page<User> getAllUsers (UserSpecification specification, Pageable pageable){
        return userRepository.findAll(specification, pageable);
    }
}
