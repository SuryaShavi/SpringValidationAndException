package com.vc.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor(staticName="build")
@Data
@NoArgsConstructor
public class UserRequest {
	@NotNull(message = "User name cannot be empty")
	private String name;
	@Email(message="Invalid email id")
	private String email;
	@Pattern(regexp="^\\d{10}$",message="invalid mobile number")
	private String mobile;
	@Pattern(regexp = "^(?i)(male|female)$", message = "Gender must be either 'male' or 'female'")
	private String gender;
	@Max(70)
	@Min(18)
	private Integer age;
	@NotBlank
	private String nationality;
	

	
}
