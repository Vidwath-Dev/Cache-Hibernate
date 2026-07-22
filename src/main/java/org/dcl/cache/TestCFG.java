package org.dcl.cache;

import javax.persistence.*;

public class TestCFG {

	public static void main(String[] args) {
		EntityManagerFactory fac=Persistence.createEntityManagerFactory("dev");
		EntityManager man1=fac.createEntityManager();
		EntityManager man2=fac.createEntityManager();
		
		man1.find(User.class, 1);  //First time it will hit database
		man1.find(User.class, 1);
		man2.find(User.class, 1);	//Second time it will hit database
		man2.find(User.class, 1);
		
		
	}
}