package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

public class UserDto {

	private String email_id;

	private String password;

	private List<Comment> comment;

	private List<Post> post;

	private List<Role> role;
}
