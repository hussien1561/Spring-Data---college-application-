package com.example.college_application;

import com.example.college_application.model.Student;
import com.example.college_application.repository.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class CollegeApplication {

	public static void main(String[] args) {


		ApplicationContext context = SpringApplication.run(CollegeApplication.class, args);

		StudentRepo  studentRepository = context.getBean(StudentRepo.class);



		// create 5 students

		createStudent( studentRepository , "Ali"    , "computer science" , true , 21 );
		createStudent( studentRepository , "bilal"  , "business"         , true , 25 );
		createStudent( studentRepository , "dina"   , "graphic design"   , false ,  22 );
		createStudent( studentRepository , "ziad"   , "computer science" ,  true ,  22  );
		createStudent( studentRepository , "yasmine" , "graphic design"   , false , 22  );


		// find all students in college
		//findStudents( studentRepository );


		// find information of student yasmine
		//findByNameIgnoreCase(  studentRepository  ,"yasmine"  );


		// find   full time students
		//findFullTimeStudents( studentRepository );

		// find students that have age   22
		//findStudentsByAge( studentRepository , 22 );


		// find students who are full time or have age 22
		//findStudentsByAgeOrFullTime( studentRepository , 22);






		//find students by class name and age
		//findStudentBYClassNameAndAge( studentRepository , "computer science" ,  22  );





		// find students whose  age greater than 21
		//findByAgeGreaterThan( studentRepository , 21 );



		// find student  with   first  name in alphabet
		findStudentWithFirstName( studentRepository );










		// find three oldest students
		findThreeOldest( studentRepository);









		// method to find the oldest student
		findOldestStudent( studentRepository);








	}

	// method to create students

	public static void createStudent (  StudentRepo  studentRepository  ,  String name  , String className , boolean isFullTime , int age  ) {
		studentRepository.save(  new Student( name , className , isFullTime , age   )    );

	}


	// method to   find all student    and    display them

	public static void findStudents (  StudentRepo  studentRepository  ) {

		List<Student> students =  studentRepository.findAll();

		System.out.println( "all students in the college");

		for ( Student s : students  ){
			System.out.println( s );
		}
	}


	//method to   find student  by name   ignore case

	public static void findByNameIgnoreCase (  StudentRepo   studentRepository, String name ) {

		Student student =  studentRepository.findByNameIgnoreCase( name );

		System.out.println("student with name :" + name  );
		System.out.println( student );

	}



	// method to find    full time students

	public static void findFullTimeStudents ( StudentRepo   studentRepository  ){

		List<Student> students  = studentRepository.findByFullTime( true );

		System.out.println("full time students in the college");

		for ( Student s : students  ){
			System.out.println( s );
		}
	}


	// method to   find students with certain  age
	public static void findStudentsByAge (  StudentRepo  studentRepository ,   int age   ) {

		List<Student>  students   =  studentRepository.findByAge( age );

		System.out.println( "students that have age : " + age  );
		for ( Student s : students  ){
			System.out.println( s );
		}

	}


	public static void findStudentsByAgeOrFullTime  ( StudentRepo  studentRepository ,    int age   ) {

		List<Student> students = studentRepository.findByFullTimeOrAge( true  , age );

		System.out.println( "the students who are full time  students or have age : " + age );

		for ( Student s : students  ){
			System.out.println( s );
		}

	}

	

	public static void findStudentBYClassNameAndAge ( StudentRepo  studentRepository , String className , int  age  ) {


		List<Student> students =  studentRepository.findByClassNameAndAge( className  , age);

		System.out.println(  "students in class " + className + " with age : "+ age   );

		for ( Student s : students  ){
			System.out.println( s );
		}
	}


	// find students whose  age greater than X

	public static void findByAgeGreaterThan (  StudentRepo  studentRepository , int  age  ) {

		List<Student> students = studentRepository.findByAgeGreaterThan(age );

		System.out.println("students with age more than : " + age );

		for ( Student s : students  ){
			System.out.println( s );
		}


	}


	// find student whi has the   first  name

	public static void findStudentWithFirstName (  StudentRepo  studentRepository  ){

		Student student = studentRepository.findFirstByOrderByNameAsc();

		System.out.println("student who  has the  first name in alphabet");

		System.out.println( student );

	}



	public static void findThreeOldest ( StudentRepo  studentRepository ){


		List<Student>  students = studentRepository.findTop3ByOrderByAgeDesc();

		System.out.println("the 3 students who have the greater   age  : "  );

		for ( Student s : students  ){
			System.out.println( s );
		}

	}


	// method to find the oldest student

	public static void findOldestStudent ( StudentRepo  studentRepository ){


		Student  student = studentRepository.findTopByOrderByAgeDesc();

		System.out.println("the student who has the greater age");

		System.out.println( student );

	}













}
