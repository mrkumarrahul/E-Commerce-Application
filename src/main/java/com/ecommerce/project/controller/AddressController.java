package com.ecommerce.project.controller;

import com.ecommerce.project.model.Address;
import com.ecommerce.project.model.User;
import com.ecommerce.project.payload.AddressDTO;
import com.ecommerce.project.service.AddressService;
import com.ecommerce.project.util.AuthUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController {

      @Autowired
      AuthUtils authUtil;

      @Autowired
      AddressService addressService;

      @PostMapping("/addresses")
      public ResponseEntity<AddressDTO> createAddress(@Valid @RequestBody AddressDTO addressDTO){
          User user = authUtil.loggedInUser();
          AddressDTO savedAddressDTO = addressService.createAddress(addressDTO ,user);
          return new ResponseEntity<>(savedAddressDTO, HttpStatus.CREATED);
      }

      @GetMapping("/addresses")
      public ResponseEntity<List<AddressDTO>> getAddresses(){
           List<AddressDTO> addressList= addressService.getAddresses();
           return new ResponseEntity<>(addressList,HttpStatus.OK);
      }

      @GetMapping("/addresses/{addressId}")
      public ResponseEntity<AddressDTO> getAddress(@Valid @PathVariable Long addressId){
          AddressDTO addressDTO = addressService.getAddress(addressId);
          return new ResponseEntity<>(addressDTO,HttpStatus.OK);
      }

      @GetMapping("/address")
      public ResponseEntity<List<AddressDTO>> getAddress(){
          User user=authUtil.loggedInUser();
          List<AddressDTO> addressDTO=addressService.getAddressByUser(user);
          return new ResponseEntity<>(addressDTO,HttpStatus.OK);
      }

    @PutMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> updateAddressById(@PathVariable Long addressId, @RequestBody AddressDTO addressDTO){
        AddressDTO addressDTO1=addressService.updateAddressById(addressId,addressDTO);
        return new ResponseEntity<>(addressDTO,HttpStatus.CREATED);
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long addressId){
          String address=addressService.deleteAddress(addressId);
          return new ResponseEntity<>(address,HttpStatus.OK);
    }

}
