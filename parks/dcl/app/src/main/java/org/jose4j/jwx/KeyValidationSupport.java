package org.jose4j.jwx;

import apptentive.com.android.encryption.KeyResolver23;
import java.security.Key;
import java.security.interfaces.RSAKey;
import org.jose4j.lang.ByteUtil;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes7.dex */
public class KeyValidationSupport {
    public static void checkRsaKeySize(Key key) throws InvalidKeyException {
        int iBitLength;
        if (key == null) {
            throw new InvalidKeyException("The RSA key must not be null.");
        }
        if (!(key instanceof RSAKey) || (iBitLength = ((RSAKey) key).getModulus().bitLength()) >= 2048) {
            return;
        }
        throw new InvalidKeyException("An RSA key of size 2048 bits or larger MUST be used with the all JOSE RSA algorithms (given key was only " + iBitLength + " bits).");
    }

    public static <K extends Key> K castKey(Key key, Class<K> cls) throws InvalidKeyException {
        notNull(key);
        try {
            return cls.cast(key);
        } catch (ClassCastException e) {
            throw new InvalidKeyException("Invalid key " + e);
        }
    }

    public static void notNull(Key key) throws InvalidKeyException {
        if (key == null) {
            throw new InvalidKeyException("The key must not be null.");
        }
    }

    public static void validateAesWrappingKey(Key key, String str, int i) throws InvalidKeyException {
        int length;
        notNull(key);
        String algorithm = key.getAlgorithm();
        if (!KeyResolver23.ALGORITHM.equals(algorithm)) {
            throw new InvalidKeyException("Invalid key for JWE " + str + ", expected an " + KeyResolver23.ALGORITHM + " key but an " + algorithm + " key was provided.");
        }
        if (key.getEncoded() == null || (length = key.getEncoded().length) == i) {
            return;
        }
        throw new InvalidKeyException("Invalid key for JWE " + str + ", expected a " + ByteUtil.bitLength(i) + " bit key but a " + ByteUtil.bitLength(length) + " bit key was provided.");
    }
}
