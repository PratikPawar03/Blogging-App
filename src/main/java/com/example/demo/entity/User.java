package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

private String email_id;

private String password;

@OneToMany(mappedBy = "user")
private List<Comment> comment;

@OneToMany(mappedBy = "user")
private List<Post> post;

@ManyToMany(cascade = CascadeType.ALL)
@JoinTable(name = "User_Role", joinColumns = @JoinColumn(name="User_ID"), inverseJoinColumns = @JoinColumn(name="Role_Id"))
private List<Role> role;

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getEmail_id() {
	return email_id;
}

public void setEmail_id(String email_id) {
	this.email_id = email_id;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}

public List<Comment> getComment() {
	return comment;
}

public void setComment(List<Comment> comment) {
	this.comment = comment;
}

public List<Post> getPost() {
	return post;
}

public void setPost(List<Post> post) {
	this.post = post;
}

public List<Role> getRole() {
	return role;
}

public void setRole(List<Role> role) {
	this.role = role;
}

public User(int id, String email_id, String password, List<Comment> comment, List<Post> post, List<Role> role) {
	super();
	this.id = id;
	this.email_id = email_id;
	this.password = password;
	this.comment = comment;
	this.post = post;
	this.role = role;
}

public User() {
	super();
	// TODO Auto-generated constructor stub
}








	
	
}
