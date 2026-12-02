package domain;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class SeguridadContraseña {
	
	private static final int ITERACIONES = 600000;
	private static final int LONGITUD_CLAVE = 256;
	private static final int LONGITUD_SALT = 16;
	
	
	public static String generarSalt() {
		SecureRandom random = new SecureRandom();
		
		byte[] salt = new byte[LONGITUD_SALT];
		
		random.nextBytes(salt);
		
		return Base64.getEncoder().encodeToString(salt);
		
	}
	
	//Generamos el hash de una contraseña
	public static String generarHash(char[] contrasena, String salt) throws GeneralSecurityException{
		
		byte[] saltBytes = Base64.getDecoder().decode(salt);
		
		PBEKeySpec especificacion = new PBEKeySpec(
				contrasena, saltBytes, ITERACIONES, LONGITUD_CLAVE);
		try {
			
				SecretKeyFactory fabrica = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
				byte[] hash = fabrica.generateSecret(especificacion).getEncoded();
				return Base64.getEncoder().encodeToString(hash);
		}finally {
			especificacion.clearPassword();
		}
		
	}
	
	//Comprobamos si la contraseña introducida es correcta
	public static boolean verificarContrasena(
            char[] contrasena, String salt, String hashGuardado)
            throws GeneralSecurityException {

        String hashIntroducido = generarHash(contrasena, salt);

        return MessageDigest.isEqual(
                Base64.getDecoder().decode(hashIntroducido),
                Base64.getDecoder().decode(hashGuardado));
    }

	
}
