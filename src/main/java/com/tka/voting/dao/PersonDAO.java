package com.tka.voting.dao;

import java.util.List;

import com.tka.voting.entity.Person;

public interface PersonDAO {
	void savePerson(Person person);

	Person getPersonById(int id);

	void deletePerson(int id);

	void savePersons(List<Person> persons);

}
