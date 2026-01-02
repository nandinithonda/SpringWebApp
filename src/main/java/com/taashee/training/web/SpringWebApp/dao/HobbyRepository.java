/**
 * 
 */
package com.taashee.training.web.SpringWebApp.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import com.taashee.training.web.SpringWebApp.model.Hobby;
/**
 * 
 */
@Repository
public interface HobbyRepository extends JpaRepository<Hobby,Integer>{

	@Query("select h from hobby h where username=?1")
	UserDetails getUserByUsername(String username);

}
