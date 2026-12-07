package com.security.vault.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.vault.core.VaultTemplate;
import org.springframework.vault.support.VaultResponseSupport;

import com.security.vault.model.DbCredentials;

@Service
public class VaultSecretService {

	@Autowired
	private VaultTemplate vaultTemplate;
	
	// The mount path inside Vault (KV v2 engine defaults to "secret")
    private final String PATH = "secret/data/myapp/database";
    
    /**
     * Write credentials to Vault
     */
    public void saveCredentials(String username, String password) {
        DbCredentials credentials = new DbCredentials(username, password);
        Map<String, Map<String, String>>  v2Data = vaultVersion2Format(credentials);
        vaultTemplate.write(PATH, v2Data);
        //vaultTemplate.write(PATH, credentials);
    }
    
	private Map<String, Map<String, String>> vaultVersion2Format(DbCredentials credentials) {
        // Convert DbCredentials to a format suitable for Vault KV v2
        return Map.of("data", Map.of(
                "username", credentials.getUsername(),
                "password", credentials.getPassword()
        ));
    }
    
    /**
     * Read credentials back from Vault
     */
    public DbCredentials getCredentials() {
        VaultResponseSupport<DbCredentials> response = 
                vaultTemplate.read(PATH, DbCredentials.class);
        
        return response != null ? response.getData() : null;
    }

    /**
     * Delete credentials from Vault
     */
    public void deleteCredentials() {
        vaultTemplate.delete(PATH);
    }
    
}
