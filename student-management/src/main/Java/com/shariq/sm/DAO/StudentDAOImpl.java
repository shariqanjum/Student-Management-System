package com.shariq.sm.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shariq.sm.api.Student;
import com.shariq.sm.rowmapper.StudentRowMapper;

@Repository
public class StudentDAOImpl implements StudentDAO {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<Student> loadStudents() { 
		
		//i will write some logic to get me the students data from the db
		
		String sql = "SELECT * FROM students";
		
		List<Student> theListofStudent = jdbcTemplate.query(sql,new  StudentRowMapper());
		
		return theListofStudent;
	}

	@Override
	public void saveStudent(Student student) {
		
		Object[] sqlParameters= {student.getName(),student.getMobile(),student.getCountry()};
		
		String sql="INSERT INTO students(name,mobile,country) VALUES(?,?,?)";
		
		jdbcTemplate.update(sql,sqlParameters);
		
		System.out.println("One record inserted...");
		
		
	}

	@Override
	public Student getStudent(int id) {
		
		String sql = "SELECT * FROM students WHERE ID=?";
		
		Student student = jdbcTemplate.queryForObject(sql, new StudentRowMapper(), id);
		
		return student;
	}

	@Override
	public void update(Student student) {

		String sql = "UPDATE STUDENTS SET name = ? , mobile = ? , country = ? WHERE id = ?";

		jdbcTemplate.update(sql, student.getName(), student.getMobile(), student.getCountry(), student.getId());

		System.out.println("One record updated..");

	}

	@Override
	public void deleteStudent(int id) {
		
		String sql = "DELETE FROM STUDENTS WHERE ID = ?";
		
		jdbcTemplate.update(sql,id);
		
	}

}
