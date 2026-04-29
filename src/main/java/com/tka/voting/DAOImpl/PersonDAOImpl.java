package com.tka.voting.DAOImpl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.tka.sms.exceptionHandling.DuplicateVoterIdException;
import com.tka.voting.dao.PersonDAO;
import com.tka.voting.database.DatabaseConfiguration;
import com.tka.voting.entity.Person;

public class PersonDAOImpl implements PersonDAO {

	@Override
	public void savePerson(Person person) {

		Session session = DatabaseConfiguration.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();

		try {
			if (person.getVotingCard() == null) {
				throw new RuntimeException("VotingCard cannot be null");
			}

			String voterId = person.getVotingCard().getVoterId();

			Query<Person> query = session.createQuery("from Person where votingCard.voterId = :vid", Person.class);

			query.setParameter("vid", voterId);
			query.setMaxResults(1);

			if (!query.getResultList().isEmpty()) {
				throw new DuplicateVoterIdException("Data Not Inserted. Cannot Assign Similar voterID.");
			}

			session.save(person);
			transaction.commit();

			System.out.println("Data Inserted Successfully.");

		} catch (Exception e) {
			transaction.rollback();
			throw e;
		} finally {
			session.close();
		}
	}

	@Override
	public Person getPersonById(int id) {
		Session session = DatabaseConfiguration.getSessionFactory().openSession();

		Person person = session.get(Person.class, id);
		session.close();

		return person;
	}

	@Override
	public void deletePerson(int id) {
		Session session = DatabaseConfiguration.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();

		try {
			Person p = session.get(Person.class, id);

			if (p != null) {
				session.delete(p);
				System.out.println("Deleted Successfully");
			} else {
				System.out.println("Person Not Found");
			}

			transaction.commit();

		} catch (Exception e) {
			transaction.rollback();
			System.out.println(e.getMessage());
		} finally {
			session.close();
		}
	}

	@Override
	public void savePersons(List<Person> persons) {

		Session session = DatabaseConfiguration.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		try {

			for (Person person : persons) {
				session.save(person);
			}

			tx.commit();
			System.out.println("All persons inserted successfully.");

		} catch (Exception e) {
			tx.rollback();
			System.out.println(e.getMessage());
		} finally {
			session.close();
		}
	}
}
