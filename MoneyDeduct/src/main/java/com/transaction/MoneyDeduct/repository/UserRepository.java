package com.transaction.MoneyDeduct.repository;

import com.transaction.MoneyDeduct.entiry.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
