package com.ramanasoft.user.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

@Service
public class BlacklistedTokenService {

		private static Set<String>blackListedToken=new HashSet<>();
		
		public void blaclListToken(String token) {
			blackListedToken.add(token);
		}
		
		public boolean isValidToken(String token) {
		return	blackListedToken.contains(token);
		}
		
		public void logout(String token) {
			if(token!= null && token.startsWith("Bearer ")) {
				token=token.substring(7);
			}
			blaclListToken(token);
		}
		
}
