package com.vc.service;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vc.dto.UserRequest;
import com.vc.entity.User;
import com.vc.exception.UserNotFoundException;
import com.vc.repository.UserRepository;

@Service
public class UserService {

    @Autowired
	private UserRepository repository;

	//insert
	public User saveUser(UserRequest userReq) {
		User user= User.build(0, 
				userReq.getName(),
				userReq.getEmail(),
				userReq.getMobile(),
				userReq.getGender(),
				userReq.getAge(),
				userReq.getNationality()	); 
		return repository.save(user);
	}
	// update 
	public User updateUser(int usid, UserRequest userReq) throws UserNotFoundException {
	    // 1. Fetch the user from DB
	    User existingUser = repository.findByuserId(usid);
	    // 2. Check if user exists
	    if (existingUser == null) {
	        throw new UserNotFoundException("User not found for id " + usid);
	    }
	    // 3. Update fields
	    existingUser.setName(userReq.getName());
	    existingUser.setEmail(userReq.getEmail());
	    existingUser.setMobile(userReq.getMobile());
	    existingUser.setGender(userReq.getGender());
	    existingUser.setAge(userReq.getAge());
	    existingUser.setNationality(userReq.getNationality());

	    // 4. Save updated user
	    return repository.save(existingUser);
	}
	// partial update 
	public User partialUpdateUser(Integer usid, UserRequest userReq) throws UserNotFoundException {
        User existingUser = repository.findByuserId(usid);

        if (existingUser == null) {
            throw new UserNotFoundException("User not found for id " + usid);
        }

        // Update only non-null fields from DTO
        if (userReq.getName() != null) existingUser.setName(userReq.getName());
        if (userReq.getEmail() != null) existingUser.setEmail(userReq.getEmail());
        if (userReq.getMobile() != null) existingUser.setMobile(userReq.getMobile());
        if (userReq.getGender() != null) existingUser.setGender(userReq.getGender());
        if (userReq.getAge() != null) existingUser.setAge(userReq.getAge()); // age default = 0
        if (userReq.getNationality() != null) existingUser.setNationality(userReq.getNationality());

        return repository.save(existingUser);
    }

	
	//view all
	public List<User> getAllUsers(){
		return repository.findAll();
	}
	//view by id
	public User getUser(int id) throws UserNotFoundException {
		User byuserId = repository.findByuserId(id);
		if(byuserId != null) {
			return byuserId;
		}
		else {
			throw new UserNotFoundException("User not found for "+ id);
		}
	}
	
	// delete by id
	public String deletebyid(int id) throws UserNotFoundException {
		Optional<User> byId = repository.findById(id);
		if(byId.isPresent()) {
		 repository.deleteById(id);
		 return "Your Account details has been deleted from system data";
		}
		else {
			throw new UserNotFoundException("User not found for given Id Number  "+ id);
		}
	}
	
}