package com.api.licitacoes.model.usecase.User;

import com.api.licitacoes.model.entity.User;
import com.api.licitacoes.exception.DomainException;
import com.api.licitacoes.model.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CreateUserUseCase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User execute(User user) {
        userRepository
                .findByEmailAndEnabledTrue(user.getEmail())
                .ifPresent((usr) -> {
                    throw new DomainException("Email already exists: " + usr.getEmail());
                });

        var password = this.passwordEncoder.encode(user.getPassword());
        user.setPassword(password);

        return userRepository.save(user);
    }

}
