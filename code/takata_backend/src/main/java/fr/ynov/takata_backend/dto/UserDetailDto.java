package fr.ynov.takata_backend.dto;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import fr.ynov.takata_backend.enums.RoleUser;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDetailDto implements UserDetails {
	
	private String mail;
	private String password;
	private RoleUser role;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return List.of(new SimpleGrantedAuthority(role.name()));
	}

	@Override
	public String getPassword() {
		return this.password;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return this.mail;
	}

}
