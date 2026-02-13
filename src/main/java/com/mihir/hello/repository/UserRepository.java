package com.mihir.hello.repository;

import com.mihir.hello.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// 4. REPOSITORY LAYER - Database Access
@Repository  // Marks this as a data access component
public interface UserRepository extends JpaRepository<User, Long> {
    // JpaRepository provides: save(), findAll(), findById(), delete(), etc.

    // Custom query methods (Spring generates SQL automatically!)
    List<User> findByName(String name);
    Optional<User> findByEmail(String email);
    List<User> findByAgeGreaterThan(Integer age);
    List<User> findByNameAndAge(String name, Integer age);

     // Custom SQL query
     @Query("SELECT u FROM User u WHERE u.email LIKE %:domain%")
     List<User> findByEmailDomain(@Param("domain") String domain);



}
