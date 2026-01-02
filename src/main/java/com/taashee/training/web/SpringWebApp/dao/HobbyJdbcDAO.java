package com.taashee.training.web.SpringWebApp.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import com.taashee.training.web.SpringWebApp.model.Hobby;
@Repository
public class HobbyJdbcDAO {

	 private static final String ADD_HOBBIES_QUERY="insert into hobby(name,added_by,type) values (?,?,?)";
		private static final String UPDATE_HOBBIES_QUERY="update hobby set name=?,added_by=?,type=? where id=?";
		private static final String DELETE_HOBBIES_QUERY="delete from hobby where id=?";
		private static final String SEARCH_HOBBY_QUERY="select * from hobby where name like ? and added_by like ? and type like ? ";
		private static final String GET_HOBBY_BY_ID_QUERY = "select * from hobby where id=?";
		private static final String GET_USERCREDENTIALS_QUERY= "SELECT * FROM hobby where username like  ?";
		private static final String GET_ALLHOBBIES_QUERY= "SELECT * FROM hobby";
		private final JdbcTemplate jdbcTemplate;
		
         @Autowired
		public HobbyJdbcDAO(JdbcTemplate jdbcTemplate) {
			this.jdbcTemplate = jdbcTemplate;
		}




		public List<Hobby> getAllHobbies() {
			// TODO Auto-generated method stub
			return jdbcTemplate.query(GET_ALLHOBBIES_QUERY,new HobbyRowMapper());
		}




		public Object addHobby(String name, String added_by, String type) {
			 return jdbcTemplate.update(ADD_HOBBIES_QUERY,new Object[] {name,added_by,type});
			
		}




		public Hobby getHobbyById(int id) {
			return jdbcTemplate.queryForObject(GET_HOBBY_BY_ID_QUERY, new HobbyRowMapper(),new Object[] {id});
		}




		public int updateHobby(Hobby hobby) {
			 return jdbcTemplate.update(UPDATE_HOBBIES_QUERY,new Object[] {hobby.getName(),hobby.getAdded_by(),hobby.getType(),hobby.getId()});
			
		}




		public int deleteHobby(int id) {
			// TODO Auto-generated method stub
			 return jdbcTemplate.update(DELETE_HOBBIES_QUERY,new Object[] {id});
		}




		public UserDetails getUserByUsername(String username) {
			
			return  jdbcTemplate.queryForObject(GET_USERCREDENTIALS_QUERY,new HobbyRowMapper(),new Object[] {username});
		}	
}
