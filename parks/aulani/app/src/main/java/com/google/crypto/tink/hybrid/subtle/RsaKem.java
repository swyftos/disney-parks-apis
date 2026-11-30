package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.internal.BigIntegerEncoding;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
class RsaKem {
    static final byte[] EMPTY_AAD = new byte[0];
    static final int MIN_RSA_KEY_LENGTH_BITS = 2048;

    private RsaKem() {
    }

    static void validateRsaModulus(BigInteger mod) throws GeneralSecurityException {
        if (mod.bitLength() < MIN_RSA_KEY_LENGTH_BITS) {
            throw new GeneralSecurityException(String.format("RSA key must be of at least size %d bits, but got %d", Integer.valueOf(MIN_RSA_KEY_LENGTH_BITS), Integer.valueOf(mod.bitLength())));
        }
    }

    static int bigIntSizeInBytes(BigInteger mod) {
        return (mod.bitLength() + 7) / 8;
    }

    static byte[] rsaEncrypt(PublicKey publicKey, byte[] x) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
        cipher.init(1, publicKey);
        try {
            return cipher.doFinal(x);
        } catch (RuntimeException e) {
            throw new GeneralSecurityException(e);
        }
    }

    static byte[] rsaDecrypt(PrivateKey privateKey, byte[] x) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
        cipher.init(2, privateKey);
        try {
            return cipher.doFinal(x);
        } catch (RuntimeException e) {
            throw new GeneralSecurityException(e);
        }
    }

    static byte[] generateSecret(BigInteger max) {
        int iBigIntSizeInBytes = bigIntSizeInBytes(max);
        SecureRandom secureRandom = new SecureRandom();
        while (true) {
            BigInteger bigInteger = new BigInteger(max.bitLength(), secureRandom);
            if (bigInteger.signum() > 0 && bigInteger.compareTo(max) < 0) {
                try {
                    return BigIntegerEncoding.toBigEndianBytesOfFixedLength(bigInteger, iBigIntSizeInBytes);
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException("Unable to convert BigInteger to byte array", e);
                }
            }
        }
    }

    static KeyPair generateRsaKeyPair(int keySize) {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(keySize);
            return keyPairGenerator.generateKeyPair();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No support for RSA algorithm.", e);
        }
    }
}
