package org.dcl.cache;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SaveUser {

	public static void main(String[] args) {
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man=fac.createEntityManager();
		EntityTransaction tran=man.getTransaction();
		tran.begin();
		
		User u=new User();
		u.setName("Vidwath");
		u.setEmail("vidwathdevk23@gmail.com");
		
		man.persist(u);
		
		tran.commit();
	}
}
