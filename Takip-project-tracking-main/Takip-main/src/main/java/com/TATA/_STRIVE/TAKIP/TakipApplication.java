package com.TATA._STRIVE.TAKIP;

import com.TATA._STRIVE.TAKIP.Entity.Ceo;
import com.TATA._STRIVE.TAKIP.Entity.Manager;
import com.TATA._STRIVE.TAKIP.Repository.CeoRepository;
import com.TATA._STRIVE.TAKIP.Repository.ClientRepository;
import com.TATA._STRIVE.TAKIP.Repository.EmployeeRepository;
import com.TATA._STRIVE.TAKIP.Repository.ManagerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class TakipApplication implements CommandLineRunner {
	@Autowired
	public CeoRepository ceoRepository;
	private ManagerRepository managerRepository;
	private EmployeeRepository employeeRepository;
	private ClientRepository clientRepository;

	public static void main(String[] args)
	{
		SpringApplication.run(TakipApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {

	}
}

