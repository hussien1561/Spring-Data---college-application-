package com.example.college_application.repository;

import com.example.college_application.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student , Long > {

    Student findByNameIgnoreCase ( String name );

    List<Student> findByFullTime (boolean isFullTime );

    List<Student> findByAge (Integer age );

    List<Student> findByFullTimeOrAge ( boolean isFullTime  ,   Integer age     );

    List<Student> findByClassNameAndAge ( String className , Integer age );

    List<Student> findByAgeGreaterThan ( Integer minAge   );


    // student with first name in alphabet
    Student findFirstByOrderByNameAsc ();

    //find top 3 oldest students
    List<Student>  findTop3ByOrderByAgeDesc();

    // find the oldest student
    Student findTopByOrderByAgeDesc();


    @Query("SELECT s  FROM Student s" )
    List<Student> findAllStudents ();





    // use jpql   to select all students

    @Query("SELECT s FROM Student s WHERE s.name LIKE :name" )
    List<Student> selectStudentByCriteria (@Param("name") String nCriteria   );





    @Query("SELECT s FROM Student s WHERE s.age = :age")
    List<Student> selStuByAge(@Param("age") Integer age);






}
