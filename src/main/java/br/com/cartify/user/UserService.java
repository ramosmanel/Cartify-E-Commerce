package br.com.cartify.user;

import br.com.cartify.auth.AuthProvider;
import br.com.cartify.exception.EmailAlreadyInUseRuntimeException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO  registerUser (UserDTO userDTO){
        String normalizedEmail = userDTO.email().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new EmailAlreadyInUseRuntimeException();
        }

        User user = new User();
        user.setFullName(userDTO.fullName());
        user.setEmail(userDTO.email());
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
}
