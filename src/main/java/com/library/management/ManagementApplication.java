package com.library.management;

import com.library.management.entity.Admin;
import com.library.management.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(ManagementApplication.class, args);
	}
	@Bean
	CommandLineRunner initDatabase(AdminRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				Admin admin = new Admin();
				admin.setUserName("admin");
				admin.setPassWord("123456");
				admin.setFullName("Vu Ba Hung");
				repository.save(admin);
				admin.setRole("SUPER_ADMIN");
				System.out.println(">>> Đã tạo tài khoản Admin mặc định: admin / admin123");
			}
		};
	}
}
