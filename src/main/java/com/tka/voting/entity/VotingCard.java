package com.tka.voting.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name = "voting_card")
public class VotingCard {

	@Id
	private String voterId;

	private String constituency;

	@OneToOne(mappedBy = "votingCard")
	private Person person;
}
