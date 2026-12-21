package com.apptentive.android.sdk.encryption.resolvers;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.apptentive.android.sdk.encryption.EncryptionKey;
import com.apptentive.android.sdk.util.ObjectUtils;
import com.apptentive.android.sdk.util.StringUtils;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
class KeyResolver18 implements KeyResolver {
    private static final String DEFAULT_KEY_ALGORITHM = "AES";
    private static final String DEFAULT_TRANSFORMATION = "AES/CBC/PKCS7Padding";
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private static final String PREFS_KEY_SYMMETRIC_KEY = "key";
    private static final String PREFS_NAME_SYMMETRIC_KEY = "com.apptentive.sdk.security.keys";
    private static final String WRAPPER_KEY_ALGORITHM = "RSA";
    private static final String WRAPPER_TRANSFORMATION = "RSA/ECB/PKCS1Padding";

    KeyResolver18() {
    }

    @Override // com.apptentive.android.sdk.encryption.resolvers.KeyResolver
    public EncryptionKey resolveKey(Context context, String str) throws NoSuchPaddingException, IllegalBlockSizeException, UnrecoverableKeyException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return new EncryptionKey(resolveSymmetricKey(context, str), DEFAULT_TRANSFORMATION);
    }

    private SecretKey resolveSymmetricKey(Context context, String str) throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPair keyPairResolveWrapperKey = resolveWrapperKey(context, str);
        SecretKey secretKeyLoadSymmetricKey = loadSymmetricKey(context, keyPairResolveWrapperKey);
        return secretKeyLoadSymmetricKey != null ? secretKeyLoadSymmetricKey : generateSymmetricKey(context, keyPairResolveWrapperKey);
    }

    private SecretKey generateSymmetricKey(Context context, KeyPair keyPair) throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        SecretKey secretKeyGenerateSymmetricKey = generateSymmetricKey();
        storeSymmetricKey(context, secretKeyGenerateSymmetricKey, keyPair);
        return secretKeyGenerateSymmetricKey;
    }

    private static SecretKey generateSymmetricKey() throws NoSuchAlgorithmException {
        return KeyGenerator.getInstance("AES").generateKey();
    }

    private static void storeSymmetricKey(Context context, SecretKey secretKey, KeyPair keyPair) throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        getKeyPrefs(context).edit().putString(PREFS_KEY_SYMMETRIC_KEY, wrapSymmetricKey(keyPair, secretKey)).apply();
    }

    private static SecretKey loadSymmetricKey(Context context, KeyPair keyPair) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String string = getKeyPrefs(context).getString(PREFS_KEY_SYMMETRIC_KEY, null);
        if (StringUtils.isNullOrEmpty(string)) {
            return null;
        }
        return unwrapSymmetricKey(keyPair, string);
    }

    private static KeyPair resolveWrapperKey(Context context, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPair keyPairLoadExistingWrapperKey = loadExistingWrapperKey(str);
        if (keyPairLoadExistingWrapperKey != null) {
            Log.v(LogTags.SECURITY, "Loaded existing asymmetric wrapper key (alias: %s)", new Object[]{str});
            return keyPairLoadExistingWrapperKey;
        }
        KeyPair keyPairGenerateWrapperKey = generateWrapperKey(context, str);
        Log.v(LogTags.SECURITY, "Generated new asymmetric wrapper key (alias: %s)", new Object[]{str});
        return keyPairGenerateWrapperKey;
    }

    private static KeyPair loadExistingWrapperKey(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        Certificate certificate;
        PublicKey publicKey;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        PrivateKey privateKey = (PrivateKey) ObjectUtils.as(keyStore.getKey(str, null), PrivateKey.class);
        if (privateKey == null || (certificate = keyStore.getCertificate(str)) == null || (publicKey = certificate.getPublicKey()) == null) {
            return null;
        }
        return new KeyPair(publicKey, privateKey);
    }

    private static KeyPair generateWrapperKey(Context context, String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(WRAPPER_KEY_ALGORITHM, "AndroidKeyStore");
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 25);
        keyPairGenerator.initialize(new KeyPairGeneratorSpec.Builder(context).setAlias(str).setSerialNumber(BigInteger.ONE).setSubject(new X500Principal("CN=${alias} CA Certificate")).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build());
        return keyPairGenerator.generateKeyPair();
    }

    private static String wrapSymmetricKey(KeyPair keyPair, SecretKey secretKey) throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(WRAPPER_TRANSFORMATION);
        cipher.init(3, keyPair.getPublic());
        return Base64.encodeToString(cipher.wrap(secretKey), 0);
    }

    private static SecretKey unwrapSymmetricKey(KeyPair keyPair, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrDecode = Base64.decode(str, 0);
        Cipher cipher = Cipher.getInstance(WRAPPER_TRANSFORMATION);
        cipher.init(4, keyPair.getPrivate());
        return (SecretKey) cipher.unwrap(bArrDecode, "AES", 3);
    }

    private static SharedPreferences getKeyPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME_SYMMETRIC_KEY, 0);
    }
}
