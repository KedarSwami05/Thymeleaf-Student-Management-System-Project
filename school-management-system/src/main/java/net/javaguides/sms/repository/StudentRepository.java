package net.javaguides.sms.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import net.javaguides.sms.entity.Student;

//Dont need to annotate with @Repository because JpaRepository already has that annotation (SimpleJpaRepository)
// Dont add @Transactional because JpaRepository already has that annotation
public interface StudentRepository extends JpaRepository<Student, Long> { // jpaRepo has two parameter 1st is Type of JPA
																		// entity and 2nd is datatype fot ID

}
