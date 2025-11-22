package hiberdemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import entity.Students;
import entity.Subjects;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentsAndSubjects {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		// First Insertion of Data

		Subjects sub1 = new Subjects();
		sub1.setSubId(6);
		sub1.setSubName("Java Script");

		Subjects sub2 = new Subjects();
		sub2.setSubId(7);
		sub2.setSubName("React JS");

		List<Subjects> subs = new ArrayList<Subjects>();
		subs.add(sub1);
		subs.add(sub2);

		Students st1 = new Students();
		st1.setId(501);
		st1.setName("MahaLakshmi");
		st1.setSubjects(subs);

		et.begin();
		em.persist(st1);
		em.persist(sub1);
		em.persist(sub2);
		et.commit();

		// Adding new Student for already existing subject along with new Subject

		et.begin();
		Subjects sub5 = em.find(Subjects.class, 1);
		if (sub5 != null) {
			Subjects sub6 = new Subjects();
			sub6.setSubId(3);
			sub6.setSubName("Spring");

			List<Subjects> subss = new ArrayList<Subjects>();
			subss.add(sub6);
			subss.add(sub2);

			Students st2 = new Students();
			st2.setId(102);
			st2.setName("Shasi");
			st2.setSubjects(subss);

			em.persist(st2);
			em.persist(sub6);
			et.commit();

		}

		// Adding new Student for existing subjects

		et.begin();
		Subjects subjects1 = em.find(Subjects.class, 2);
		Subjects subjects2 = em.find(Subjects.class, 3);
		Subjects subjects3 = em.find(Subjects.class, 4);

		if (subjects1 != null && subjects2 != null && subjects3 != null) {
			List<Subjects> subsss = new ArrayList<Subjects>();
			subsss.add(subjects1);
			subsss.add(subjects2);
			subsss.add(subjects3);

			Students st3 = new Students();
			st3.setId(403);
			st3.setName("Tejeswari");
			st3.setSubjects(subsss);

			em.persist(st3);
			et.commit();

		}

		// Fetching Students

		Students students = em.find(Students.class, 103);
		if (students != null) {
			List<Subjects> subjects = students.getSubjects();
			for (Subjects subjects4 : subjects) {
				System.out.println(students.getName() + "  is studying " + subjects4.getSubName());
			}
		}

		// Deleting Student
		// Only Student and Student associated subjects will delete..subjects will not
		// delete in Subjects table

		et.begin();
		Students st = em.find(Students.class, 103);
		if (st != null) {
			em.remove(st);
			et.commit();
		}

		// Updating the Student

		et.begin();
		Students st5 = em.find(Students.class, 101);
		if (st5 != null) {
			st5.setName("Vijay Kumar");
			em.merge(st5);
			et.commit();

		}

	}

}
