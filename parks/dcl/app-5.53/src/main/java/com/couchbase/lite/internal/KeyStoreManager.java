package com.couchbase.lite.internal;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4KeyPair;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.security.Signature;
import com.couchbase.lite.internal.utils.Fn;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class KeyStoreManager {
    public static final String ANON_COMMON_NAME = "CBLAnonymousCertificate";
    public static final int ANON_EXPIRATION_YEARS = 1;
    public static final String ANON_IDENTITY_ALIAS = "CBL-ANON-";
    protected static final String CIPHER_TYPE = "RSA/ECB/PKCS1Padding";
    static final long CLOCK_DRIFT_MS = 60000;
    protected static final String ERROR_LOADING_KEYSTORE = "Failed loading keystore";
    private static final AtomicReference<KeyStoreManager> INSTANCE = new AtomicReference<>();

    public enum KeyAlgorithm {
        RSA
    }

    public abstract void createSelfSignedCertEntry(KeyStore keyStore, String str, char[] cArr, boolean z, Map<String, String> map, Date date) throws CouchbaseLiteException;

    public abstract byte[] decrypt(C4KeyPair c4KeyPair, byte[] bArr);

    public abstract int deleteEntries(KeyStore keyStore, Fn.Predicate<String> predicate) throws CouchbaseLiteException;

    public abstract boolean findAlias(KeyStore keyStore, String str) throws CouchbaseLiteException;

    public abstract void free(C4KeyPair c4KeyPair);

    public abstract List<Certificate> getCertificateChain(KeyStore keyStore, String str);

    public abstract PrivateKey getKey(KeyStore keyStore, String str, char[] cArr);

    public abstract byte[] getKeyData(C4KeyPair c4KeyPair);

    public abstract byte[] sign(C4KeyPair c4KeyPair, Signature.SignatureDigestAlgorithm signatureDigestAlgorithm, byte[] bArr);

    public enum KeySize {
        BIT_512(512),
        BIT_768(768),
        BIT_1024(1024),
        BIT_2048(2048),
        BIT_3072(3072),
        BIT_4096(C4Constants.DocumentFlags.EXISTS);

        private static final Map<Integer, KeySize> KEY_SIZES;
        final int len;

        static {
            HashMap map = new HashMap();
            for (KeySize keySize : values()) {
                map.put(Integer.valueOf(keySize.len), keySize);
            }
            KEY_SIZES = Collections.unmodifiableMap(map);
        }

        public static KeySize getKeySize(int i) {
            KeySize keySize = KEY_SIZES.get(Integer.valueOf(i));
            if (keySize != null) {
                return keySize;
            }
            throw new IllegalArgumentException("Unsupported key length: " + i);
        }

        KeySize(int i) {
            this.len = i;
        }

        public int getBitLength() {
            return this.len;
        }

        public int getByteLength() {
            return (this.len + 7) / 8;
        }
    }

    public enum CertUsage {
        UNSPECIFIED(0),
        TLS_CLIENT(128),
        TLS_SERVER(64),
        EMAIL(32),
        OBJECT_SIGNING(16),
        TLS_CA(4),
        EMAIL_CA(2),
        OBJECT_SIGNING_CA(1);

        final byte code;

        CertUsage(int i) {
            this.code = (byte) i;
        }

        public byte getCode() {
            return this.code;
        }
    }

    public static KeyStoreManager getInstance() {
        AtomicReference<KeyStoreManager> atomicReference = INSTANCE;
        KeyStoreManager keyStoreManager = atomicReference.get();
        if (keyStoreManager != null) {
            return keyStoreManager;
        }
        atomicReference.compareAndSet(null, new KeyStoreManagerDelegate());
        return atomicReference.get();
    }

    public static void checkAlias(String str) throws CouchbaseLiteException {
        if (str.startsWith(ANON_IDENTITY_ALIAS)) {
            throw new CouchbaseLiteException("Attempt to use reserved identity prefix CBL-ANON-");
        }
    }

    public static void setInstance(KeyStoreManager keyStoreManager) {
        INSTANCE.set(keyStoreManager);
    }

    protected final byte[] getEncodedKey(KeyStore keyStore, C4KeyPair c4KeyPair) {
        try {
            Certificate certificate = keyStore.getCertificate(c4KeyPair.getKeyAlias());
            if (certificate == null) {
                Log.w(LogDomain.LISTENER, "No certificate found for alias: " + c4KeyPair.getKeyAlias());
                return null;
            }
            PublicKey publicKey = certificate.getPublicKey();
            if (publicKey == null) {
                Log.w(LogDomain.LISTENER, "No public key for alias " + c4KeyPair.getKeyAlias());
                return null;
            }
            return publicKey.getEncoded();
        } catch (KeyStoreException e) {
            throw new CouchbaseLiteError("Uninitialized key store", e);
        }
    }

    protected final PrivateKey getPrivateKey(String str, KeyStore keyStore, KeyStore.ProtectionParameter protectionParameter) {
        try {
            Key key = keyStore.getKey(str, protectionParameter instanceof KeyStore.PasswordProtection ? ((KeyStore.PasswordProtection) protectionParameter).getPassword() : null);
            if (key instanceof PrivateKey) {
                return (PrivateKey) key;
            }
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException e) {
            Log.w(LogDomain.LISTENER, "Key: no private key found for alias: " + str, e);
        }
        return null;
    }

    protected final List<Certificate> getCertificates(KeyStore keyStore, String str) {
        Certificate[] certificateChain;
        try {
            certificateChain = keyStore.getCertificateChain(str);
        } catch (KeyStoreException e) {
            Log.i(LogDomain.LISTENER, "Certs: no cert chain for " + str, e);
            certificateChain = null;
        }
        if (certificateChain == null || certificateChain.length <= 0) {
            return null;
        }
        return new ArrayList(Arrays.asList(certificateChain));
    }

    protected final int deleteStoreEntries(KeyStore keyStore, Fn.Predicate<String> predicate) throws CouchbaseLiteException {
        try {
            ArrayList list = Collections.list(keyStore.aliases());
            int i = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                String str = (String) list.get(size);
                if (predicate.test(str)) {
                    try {
                        keyStore.deleteEntry(str);
                        i++;
                    } catch (KeyStoreException e) {
                        throw new CouchbaseLiteException("Delete: failed with " + str, e);
                    }
                }
            }
            return i;
        } catch (KeyStoreException e2) {
            throw new CouchbaseLiteException("Failed deleting entries", e2);
        }
    }

    protected final long getExpirationMs(Date date) {
        if (date == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(1, 1);
            return calendar.getTime().getTime();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long time = date.getTime();
        if (time < jCurrentTimeMillis - CLOCK_DRIFT_MS) {
            throw new IllegalArgumentException("Key/certificate expiration date must be in the future: " + date);
        }
        return Math.max(time, jCurrentTimeMillis + CLOCK_DRIFT_MS);
    }
}
