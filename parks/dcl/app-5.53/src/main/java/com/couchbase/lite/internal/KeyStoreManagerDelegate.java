package com.couchbase.lite.internal;

import android.annotation.SuppressLint;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import com.couchbase.lite.CBLError;
import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4KeyPair;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.security.Signature;
import com.couchbase.lite.internal.utils.Fn;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class KeyStoreManagerDelegate extends KeyStoreManager {
    static final String ANDROID_KEY_STORE = "AndroidKeyStore";

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public void free(C4KeyPair c4KeyPair) {
    }

    KeyStoreManagerDelegate() {
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public byte[] getKeyData(C4KeyPair c4KeyPair) {
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null) {
            return null;
        }
        return getEncodedKey(keyStoreLoadKeyStore, c4KeyPair);
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public byte[] sign(C4KeyPair c4KeyPair, Signature.SignatureDigestAlgorithm signatureDigestAlgorithm, byte[] bArr) {
        String keyAlias;
        PrivateKey privateKey;
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null || (privateKey = getPrivateKey(keyStoreLoadKeyStore, (keyAlias = c4KeyPair.getKeyAlias()))) == null) {
            return null;
        }
        try {
            return Signature.signHashData(privateKey, bArr, signatureDigestAlgorithm);
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
            Log.w(LogDomain.LISTENER, "Sign: failed with " + keyAlias, e);
            return null;
        }
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public byte[] decrypt(C4KeyPair c4KeyPair, byte[] bArr) {
        String keyAlias;
        PrivateKey privateKey;
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null || (privateKey = getPrivateKey(keyStoreLoadKeyStore, (keyAlias = c4KeyPair.getKeyAlias()))) == null) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, privateKey);
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            Log.w(LogDomain.LISTENER, "Decrypt: failed with " + keyAlias, e);
            return null;
        }
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public boolean findAlias(KeyStore keyStore, String str) {
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null) {
            throw new CouchbaseLiteError("Failed loading keystore");
        }
        try {
            return keyStoreLoadKeyStore.containsAlias(str);
        } catch (KeyStoreException e) {
            throw new CouchbaseLiteError("Failed loading keystore", e);
        }
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public PrivateKey getKey(KeyStore keyStore, String str, char[] cArr) {
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null) {
            throw new CouchbaseLiteError("Failed loading keystore");
        }
        return getPrivateKey(str, keyStoreLoadKeyStore, null);
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public List<Certificate> getCertificateChain(KeyStore keyStore, String str) {
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null) {
            throw new CouchbaseLiteError("Failed loading keystore");
        }
        return getCertificates(keyStoreLoadKeyStore, str);
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    @SuppressLint({"NewApi"})
    public void createSelfSignedCertEntry(KeyStore keyStore, String str, char[] cArr, boolean z, Map<String, String> map, Date date) throws CouchbaseLiteException {
        if (findAlias(null, str)) {
            throw new CouchbaseLiteException("Key already exits: " + str, CBLError.Domain.CBLITE, 22);
        }
        HashMap map2 = new HashMap(map);
        String str2 = (String) map2.remove(BaseTLSIdentity.CERT_ATTRIBUTE_COMMON_NAME);
        if (str2 == null) {
            throw new IllegalArgumentException("The Common Name (CN) attribute is required");
        }
        try {
            initKeyFactoryM(str, new Date(getExpirationMs(date)), new X500Principal("CN=" + str2, map2)).generateKeyPair();
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e) {
            throw new CouchbaseLiteException("Failed to create entry: " + str, e);
        }
    }

    @Override // com.couchbase.lite.internal.KeyStoreManager
    public int deleteEntries(KeyStore keyStore, Fn.Predicate<String> predicate) throws CouchbaseLiteException {
        KeyStore keyStoreLoadKeyStore = loadKeyStore();
        if (keyStoreLoadKeyStore == null) {
            throw new CouchbaseLiteError("Failed loading keystore");
        }
        return deleteStoreEntries(keyStoreLoadKeyStore, predicate);
    }

    @SuppressLint({"WrongConstant"})
    private KeyPairGenerator initKeyFactoryPreM(String str, Date date, X500Principal x500Principal) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(new KeyPairGeneratorSpec.Builder(CouchbaseLiteInternal.getContext()).setAlias(str).setKeyType("RSA").setKeySize(KeyStoreManager.KeySize.BIT_2048.getBitLength()).setSubject(x500Principal).setSerialNumber(BigInteger.ONE).setStartDate(new Date()).setEndDate(date).build());
        return keyPairGenerator;
    }

    private KeyPairGenerator initKeyFactoryM(String str, Date date, X500Principal x500Principal) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 15).setAlgorithmParameterSpec(new RSAKeyGenParameterSpec(KeyStoreManager.KeySize.BIT_2048.getBitLength(), RSAKeyGenParameterSpec.F0)).setDigests("NONE", "SHA-256").setSignaturePaddings("PKCS1").setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setCertificateSubject(x500Principal).setCertificateSerialNumber(BigInteger.ONE).setCertificateNotBefore(new Date()).setCertificateNotAfter(date).setUserAuthenticationRequired(false).build());
        return keyPairGenerator;
    }

    private KeyStore loadKeyStore() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore;
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            Log.w(LogDomain.LISTENER, "Failed to load key store", e);
            return null;
        }
    }

    private PrivateKey getPrivateKey(KeyStore keyStore, String str) {
        try {
            Key key = keyStore.getKey(str, null);
            if (!(key instanceof PrivateKey)) {
                Log.w(LogDomain.LISTENER, "No private key found for alias " + str);
                return null;
            }
            return (PrivateKey) key;
        } catch (Exception e) {
            Log.w(LogDomain.LISTENER, "Failed retrieving key for alias " + str, e);
            return null;
        }
    }
}
