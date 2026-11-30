package com.disney.wdpro.support.util;

import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class EncryptionHelper {
    private static final String AES_MODE = "AES/CBC/PKCS5Padding";
    private static final String ALGORITHM_NAME = "AES";
    private static final String CHARSET = "UTF-8";
    private static final String HASH_ALGORITHM = "SHA-256";
    private static EncryptionHelper INSTANCE;
    private Cipher decryptCipher;
    private Cipher encryptCipher;
    private static final byte[] passphrase = {106, 32, 99, 113, 104, 98, 98, 119, 120, 72, 87, 73, 67, 32, 50, 69, 95, 67, 72, 68, 83, 32, 67, 72, 69, 66, 68, 70, 72, 68, 66, 81};
    private static final byte[] ivBytes = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    private EncryptionHelper() {
        try {
            this.encryptCipher = initCipher(1);
            this.decryptCipher = initCipher(2);
        } catch (UnsupportedEncodingException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            e.printStackTrace();
        }
    }

    private SecretKeySpec generateKey() throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance(HASH_ALGORITHM);
        byte[] bArr = passphrase;
        messageDigest.update(bArr, 0, bArr.length);
        return new SecretKeySpec(messageDigest.digest(), ALGORITHM_NAME);
    }

    public static EncryptionHelper getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new EncryptionHelper();
        }
        return INSTANCE;
    }

    private Cipher initCipher(int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        Security.setProperty("crypto.policy", "unlimited");
        SecretKeySpec secretKeySpecGenerateKey = generateKey();
        Cipher cipher = Cipher.getInstance(AES_MODE);
        cipher.init(i, secretKeySpecGenerateKey, new IvParameterSpec(ivBytes));
        return cipher;
    }

    public String decrypt(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            Cipher cipherInitCipher = initCipher(2);
            this.decryptCipher = cipherInitCipher;
            return new String(cipherInitCipher.doFinal(bArrDecode), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encrypt(String str) {
        try {
            return Base64.encodeToString(this.encryptCipher.doFinal(str.getBytes("UTF-8")), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
