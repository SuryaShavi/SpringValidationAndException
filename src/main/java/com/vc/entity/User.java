package com.vc.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "User_Data")
@AllArgsConstructor(staticName="build")
@Data
@NoArgsConstructor
public class User {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int userId;
		
		private String name;
		private String email;
		private String mobile;
		private String gender;
		private int age;
		private String nationality;
		
}
