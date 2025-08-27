package yourcaryourapp.api.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import yourcaryourapp.api.model.User;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {

  User findByEmail(String email);

}
