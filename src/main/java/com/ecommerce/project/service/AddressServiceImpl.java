package com.ecommerce.project.service;

import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.model.Address;
import com.ecommerce.project.model.User;
import com.ecommerce.project.payload.AddressDTO;
import com.ecommerce.project.repositories.AddressRepository;
import com.ecommerce.project.repositories.UserRepository;
import com.ecommerce.project.util.AuthUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService{

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    AuthUtils authUtils;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    UserRepository userRepository;

    @Override
    public AddressDTO createAddress(AddressDTO addressDTO, User user) {
        Address address=modelMapper.map(addressDTO,Address.class);
        List<Address> addressList=user.getAddresses();
        addressList.add(address);
        user.setAddresses(addressList);

        address.setUser(user);
        user.getAddresses().add(address);
        Address savedAddress = addressRepository.save(address);

        return modelMapper.map(savedAddress,AddressDTO.class);
    }

    @Override
    public List<AddressDTO> getAddresses() {
        List<Address> addresses=addressRepository.findAll();
        List<AddressDTO> addressDTOS=addresses.stream()
                .map(address -> modelMapper.map(address,AddressDTO.class))
                .toList();
        return addressDTOS;
    }

    @Override
    public AddressDTO getAddress(Long addressId) {
        Address address= addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: ","AddressId" , addressId));

        return modelMapper.map(address,AddressDTO.class);
    }

    @Override
    public List<AddressDTO> getAddressByUser(User user) {
        List<Address> addresses = user.getAddresses();
        return addresses.stream()
                .map(address -> modelMapper.map(address,AddressDTO.class))
                .toList();
    }

//    @Override
//    public AddressDTO updateAddressById(Long addressId, AddressDTO addressDTO) {
//        Address address=addressRepository.findById(addressId)
//                .orElseThrow(()->new ResourceNotFoundException("Address","addressId",addressId));
//
////        address.setId(addressDTO.getId());
//        address.setBuildingName(addressDTO.getBuildingName());
//        address.setCityName(addressDTO.getCityName());
//        address.setPinCode(addressDTO.getPinCode());
//        address.setCountry(addressDTO.getCountry());
//        address.setStateName(addressDTO.getStateName());
//
//
//        Address updatedAddress=addressRepository.save(address);
//
//        User user= address.getUsers();
//        user.getAddresses().removeIf(address1 -> address1.getId().equals(addressId));
//        user.getAddresses().add(updatedAddress);
//        userRepository.save(user);
//
//        return modelMapper.map(updatedAddress,AddressDTO.class);
//
//    }

@Override
public AddressDTO updateAddressById(Long addressId, AddressDTO addressDTO) {

    Address address = addressRepository.findById(addressId)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Address", "addressId", addressId));

    address.setBuildingName(addressDTO.getBuildingName());
    address.setCityName(addressDTO.getCityName());
    address.setPinCode(addressDTO.getPinCode());
    address.setCountry(addressDTO.getCountry());
    address.setStateName(addressDTO.getStateName());

    Address updatedAddress = addressRepository.save(address);

    return modelMapper.map(updatedAddress, AddressDTO.class);
}

    @Override
    public String deleteAddress(Long addressId) {
        Address addressFromDatabase = addressRepository.findById(addressId)
                        .orElseThrow(()->new ResourceNotFoundException("address","AddressId",addressId));

        User user = addressFromDatabase.getUsers();
        user.getAddresses().removeIf(address -> address.getId().equals(addressId));
        userRepository.save(user);
        addressRepository.delete(addressFromDatabase);
        return "Address with addressId: "+addressId+" deleted";
    }




}
