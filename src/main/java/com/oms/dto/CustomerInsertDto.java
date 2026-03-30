package com.oms.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerInsertDto {

	@NotBlank(message = "customer full name is required")
	private String fullName;

	@NotBlank(message = "customer email is required")
	@Email(message = "enter vaild mail")
	private String email;

	@NotBlank(message = "phone number is required")
	@Pattern(regexp = "^(\\+91)?[6-9]\\d{9}$", message = "Phone number must be 10 digits")
	private String phone;

	@NotBlank(message = "address is required")
	private String address;

}
