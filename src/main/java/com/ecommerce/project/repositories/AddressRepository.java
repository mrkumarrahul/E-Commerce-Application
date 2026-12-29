package com.ecommerce.project.repositories;

import com.ecommerce.project.model.Address;
import com.ecommerce.project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AddressRepository extends JpaRepository<Address,Long> {

    @Query("Select address from Address address WHERE address.user.email=?1")
    Address findByUserId(String userId);

    //Address findAddressByUserId(String userId);
}
