package com.example.demo.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Comment {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String content;

@ManyToOne(cascade = CascadeType.ALL)
@JoinColumn(name="User_ID", referencedColumnName = "id")
private User user;

@ManyToOne(cascade = CascadeType.ALL)
@JoinColumn(name="Post_Id", referencedColumnName = "id")
private Post post;

	
}
