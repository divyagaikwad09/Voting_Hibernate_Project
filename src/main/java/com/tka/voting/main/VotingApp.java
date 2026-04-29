package com.tka.voting.main;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import com.tka.voting.DAOImpl.PersonDAOImpl;
import com.tka.voting.dao.PersonDAO;
import com.tka.voting.entity.Address;
import com.tka.voting.entity.Person;
import com.tka.voting.entity.VotingCard;

public class VotingApp {

	static Scanner sc = new Scanner(System.in);
	static PersonDAO dao = new PersonDAOImpl();

	public static void main(String[] args) {

		while (true) {

			System.out.println("\n=====Voting Card MENU =====");
			System.out.println("1. Insert Person");
			System.out.println("2. Display Person");
			System.out.println("3. Delete Person");
			System.out.println("4. Assign Same Address to Multiple Persons");
			System.out.println("5. Exit");

			System.out.print("Enter choice: ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				insert();
				break;

			case 2:
				display();
				break;

			case 3:
				delete();
				break;

			case 4:
				multiInsert();
				break;

			case 5:
				System.out.println("Thank You!");
				sc.close();
				System.exit(0);

			default:
				System.out.println("Invalid Choice!");
			}
		}
	}

	static void insert() {

		sc.nextLine();

		System.out.print("Enter Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Voter ID: ");
		String vid = sc.nextLine().trim();

		System.out.print("Enter Constituency: ");
		String con = sc.nextLine();

		System.out.print("Enter Pincode: ");
		int pin = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter City: ");
		String city = sc.nextLine();

		Person p = new Person(0, name, new VotingCard(vid, con, null), new Address(pin, city));

		try {
			dao.savePerson(p);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	static void multiInsert() {

		System.out.print("Enter number of persons: ");
		int n = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter common Pincode: ");
		int pin = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter common City: ");
		String city = sc.nextLine();

		Address address = new Address(pin, city);

		List<Person> list = new ArrayList<>();
		Set<String> voterSet = new HashSet<>();

		for (int i = 0; i < n; i++) {

			System.out.println("\nEnter details for Person " + (i + 1));

			System.out.print("Name: ");
			String name = sc.nextLine();

			System.out.print("Voter ID: ");
			String vid = sc.nextLine().trim();

			if (voterSet.contains(vid)) {
				System.out.println("Duplicate voterId in input! Operation cancelled.");
				return;
			}
			voterSet.add(vid);

			System.out.print("Constituency: ");
			String con = sc.nextLine();

			Person p = new Person(0, name, new VotingCard(vid, con, null), address);

			list.add(p);
		}

		address.setPersons(list);

		dao.savePersons(list);
	}

	static void display() {

		System.out.print("Enter Person ID: ");
		int id = sc.nextInt();

		Person p = dao.getPersonById(id);

		if (p != null) {
			System.out.println("\n--- Person Details ---");
			System.out.println("ID: " + p.getAadharId());
			System.out.println("Name: " + p.getName());

			if (p.getVotingCard() != null) {
				System.out.println("Voter ID: " + p.getVotingCard().getVoterId());
				System.out.println("Constituency: " + p.getVotingCard().getConstituency());
			}

			if (p.getAddress() != null) {
				System.out.println("City: " + p.getAddress().getCityName());
				System.out.println("Pincode: " + p.getAddress().getPincode());
			}

		} else {
			System.out.println("Person Not Found!");
		}
	}

	static void delete() {

		System.out.print("Enter Person ID to delete: ");
		int id = sc.nextInt();

		dao.deletePerson(id);
	}
}