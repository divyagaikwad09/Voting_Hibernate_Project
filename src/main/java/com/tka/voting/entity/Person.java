package com.tka.voting.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "person")
public class Person {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int aadharId;

	private String name;

	// ONE TO ONE
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "voter_id", unique = true)
	private VotingCard votingCard;

	// MANY TO ONE
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "address_id")
	private Address address;

	@Override
	public String toString() {
		return "Person [aadharId=" + aadharId + ", name=" + name + ", votingCard=" + votingCard + ", address=" + address
				+ "]";
	}

}
