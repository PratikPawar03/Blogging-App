package com.example.demo.entity;

import java.util.List;

import org.hibernate.annotations.Comments;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Post {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String title;

private String image;
private String postDate;

@ManyToOne(cascade = CascadeType.ALL)
@JoinColumn(name="User_id", referencedColumnName = "id")
private User user;
	
@OneToMany(mappedBy = "post")
private List<Comments> comment;

@ManyToOne(cascade = CascadeType.ALL)
@JoinColumn(name="Category_Id", referencedColumnName = "id")
private Category category;

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getTitle() {
	return title;
}

public void setTitle(String title) {
	this.title = title;
}

public String getImage() {
	return image;
}

public void setImage(String image) {
	this.image = image;
}

public String getPostDate() {
	return postDate;
}

public void setPostDate(String postDate) {
	this.postDate = postDate;
}

public User getUser() {
	return user;
}

public void setUser(User user) {
	this.user = user;
}

public List<Comments> getComment() {
	return comment;
}

public void setComment(List<Comments> comment) {
	this.comment = comment;
}

public Category getCategory() {
	return category;
}

public void setCategory(Category category) {
	this.category = category;
}

public Post(int id, String title, String image, String postDate, User user, List<Comments> comment, Category category) {
	super();
	this.id = id;
	this.title = title;
	this.image = image;
	this.postDate = postDate;
	this.user = user;
	this.comment = comment;
	this.category = category;
}

public Post() {
	super();
	// TODO Auto-generated constructor stub
}


	
}
