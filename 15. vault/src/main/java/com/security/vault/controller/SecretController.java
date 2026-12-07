package com.security.vault.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.security.vault.model.DbCredentials;
import com.security.vault.service.VaultSecretService;

@RestController
@RequestMapping("/secrets")
public class SecretController {
	
	 @Autowired
	 private VaultSecretService secretService;
	 
	 @PostMapping
	 public String save(@RequestParam String user, @RequestParam String pass) {
		 secretService.saveCredentials(user, pass);
	     return "Secret saved successfully!";
	 }

	 @GetMapping
	 public DbCredentials get() {
	     return secretService.getCredentials();
	 }

	 @DeleteMapping
	 public String delete() {
	     secretService.deleteCredentials();
	     return "Secret deleted!";
	 }

}
