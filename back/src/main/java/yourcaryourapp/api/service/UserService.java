package yourcaryourapp.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import yourcaryourapp.api.model.User;
import yourcaryourapp.api.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

  private final UserRepository userRepository;

  public User save(User user) {
    return userRepository.save(user);
  }

  public User findById(int id) {
    return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
  }

  public User findByEmail(String email) {
    return userRepository.findByEmail(email);
  }

  public List<User> findAll() {
    return (List<User>) userRepository.findAll();
  }

  public void deleteById(int id) {
    userRepository.deleteById(id);
  }
}