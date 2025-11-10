package com.example.demo.entity;

import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Category {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String title;
private String Description;

@OneToMany(mappedBy = "category")
private List<Post> post;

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

public String getDescription() {
	return Description;
}

public void setDescription(String description) {
	Description = description;
}

public List<Post> getPost() {
	return post;
}

public void setPost(List<Post> post) {
	this.post = post;
}


	
	
}
