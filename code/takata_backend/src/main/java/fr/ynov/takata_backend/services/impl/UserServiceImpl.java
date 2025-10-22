package fr.ynov.takata_backend.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import fr.ynov.takata_backend.dto.UserDto;
import fr.ynov.takata_backend.entities.User;
import fr.ynov.takata_backend.generic.GenericServiceImpl;
import fr.ynov.takata_backend.repositories.UserRepository;
import fr.ynov.takata_backend.services.UserService;
import fr.ynov.takata_backend.tools.JwtTokenTool;
import jakarta.transaction.Transactional;
@Service
@Transactional
public class UserServiceImpl extends GenericServiceImpl<User, UserDto, Long, UserRepository> 
implements UserService, UserDetailsService{

	private final PasswordEncoder passwordEncoder;
	private final JwtTokenTool tokenTool;
	
	public UserServiceImpl(UserRepository repository, PasswordEncoder passwordEncoder, JwtTokenTool tokenToo,
			ModelMapper mapper) {
		super(repository, User.class, UserDto.class, mapper);
		this.passwordEncoder = passwordEncoder;
		this.tokenTool = tokenToo;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

}
