package com.aadiandjava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message = "Email is Required...")
	@Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Enter valid email address")
	@Column(unique = true)
	private String email;
	
	@NotBlank(message = "username is required")
	@Size(min = 5,max = 15,message = "username should be atleast 5 char to 15 char")
	@Column(unique = true)
	private String username;
	
	@NotBlank(message = "password is required...")
	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[#@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",message = "password should be contain 1 special char , 1 digit , 1 uppercase char , 1 lowercase char , min 8 char")
	private String password;
	
	private String role;
	
	@NotBlank(message = "Mobile number is Required..")
	@Pattern(regexp = "^[6-9][0-9]{9}$",
    message = "Enter valid 10 digit mobile number")
    private String mobileNo;
	
	@NotBlank(message = "Address is Required...")
	private String address;
	
	@NotBlank(message = "Gender is Required...")
	private String gender;
	
	//ProfilePicture
}
