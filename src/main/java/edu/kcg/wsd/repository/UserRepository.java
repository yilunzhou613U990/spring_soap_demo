package edu.kcg.wsd.repository;



import edu.kcg.wsd.pojo.UserJPA;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<UserJPA, Integer> {
    List<UserJPA> findByName(String name);
}
