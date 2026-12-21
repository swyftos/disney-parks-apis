package com.couchbase.lite.internal.core;

import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.KeyStoreManager;
import com.couchbase.lite.internal.core.impl.NativeC4KeyPair;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.security.Signature;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.security.KeyPair;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4KeyPair implements AutoCloseable {
    private static final Map<Integer, Signature.SignatureDigestAlgorithm> C4_TO_DIGEST_ALGORITHM;
    private static final Map<KeyStoreManager.KeyAlgorithm, Byte> KEY_ALGORITHM_TO_C4;
    private final NativeImpl impl;
    private final String keyAlias;
    private final int keyByteSize;
    private final char[] keyPassword;

    @SuppressFBWarnings({"SE_BAD_FIELD"})
    private final KeyStore keyStore;
    private final KeyPair keys;
    private final AtomicReference<Peer> peer = new AtomicReference<>();
    private final long token;
    private static final LogDomain LOG_DOMAIN = LogDomain.LISTENER;
    private static final NativeImpl NATIVE_IMPL = new NativeC4KeyPair();
    static final TaggedWeakPeerBinding<C4KeyPair> KEY_PAIR_CONTEXT = new TaggedWeakPeerBinding<>();

    public interface NativeImpl {
        void nFree(long j);

        long nFromExternal(byte b, int i, long j) throws LiteCoreException;

        byte[] nGenerateSelfSignedCertificate(long j, byte b, int i, String[][] strArr, byte b2, long j2) throws LiteCoreException;
    }

    static {
        EnumMap enumMap = new EnumMap(KeyStoreManager.KeyAlgorithm.class);
        enumMap.put(KeyStoreManager.KeyAlgorithm.RSA, (byte) 0);
        KEY_ALGORITHM_TO_C4 = Collections.unmodifiableMap(enumMap);
        HashMap map = new HashMap();
        map.put(0, Signature.SignatureDigestAlgorithm.NONE);
        map.put(4, Signature.SignatureDigestAlgorithm.SHA1);
        map.put(5, Signature.SignatureDigestAlgorithm.SHA224);
        map.put(6, Signature.SignatureDigestAlgorithm.SHA256);
        map.put(7, Signature.SignatureDigestAlgorithm.SHA384);
        map.put(8, Signature.SignatureDigestAlgorithm.SHA512);
        C4_TO_DIGEST_ALGORITHM = Collections.unmodifiableMap(map);
    }

    static class Peer extends C4NativePeer {
        private final NativeImpl impl;

        protected Peer(long j, NativeImpl nativeImpl) {
            super(j);
            this.impl = nativeImpl;
        }

        @Override // java.lang.AutoCloseable
        public void close() throws Exception {
            closePeer(null);
        }

        protected void finalize() throws Throwable {
            try {
                closePeer(C4KeyPair.LOG_DOMAIN);
            } finally {
                super.finalize();
            }
        }

        byte[] generateCert(final NativeImpl nativeImpl, final byte b, final int i, final String[][] strArr, final byte b2, final long j) throws CouchbaseLiteException {
            try {
                return (byte[]) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4KeyPair$Peer$$ExternalSyntheticLambda1
                    @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
                    public final Object apply(Object obj) {
                        return nativeImpl.nGenerateSelfSignedCertificate(((Long) obj).longValue(), b, i, strArr, b2, j);
                    }
                });
            } catch (LiteCoreException e) {
                throw CouchbaseLiteException.convertException(e);
            }
        }

        private void closePeer(LogDomain logDomain) throws Exception {
            releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4KeyPair$Peer$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) {
                    C4KeyPair.Peer.m460$r8$lambda$vwDRgss85djhKUG8gqk2SLX5M(this.f$0, (Long) obj);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$vwD-Rgss85dj-hKUG8gqk2SLX5M, reason: not valid java name */
        public static /* synthetic */ void m460$r8$lambda$vwDRgss85djhKUG8gqk2SLX5M(Peer peer, Long l) {
            NativeImpl nativeImpl = peer.impl;
            if (nativeImpl != null) {
                nativeImpl.nFree(l.longValue());
            }
        }
    }

    public static C4KeyPair createKeyPair(KeyStore keyStore, String str, char[] cArr, KeyStoreManager.KeyAlgorithm keyAlgorithm, KeyStoreManager.KeySize keySize) throws CouchbaseLiteException {
        return createKeyPair(NATIVE_IMPL, keyStore, str, cArr, keyAlgorithm, keySize, null);
    }

    public static C4KeyPair createKeyPair(KeyStore keyStore, String str, char[] cArr, KeyStoreManager.KeyAlgorithm keyAlgorithm, KeyStoreManager.KeySize keySize, KeyPair keyPair) throws CouchbaseLiteException {
        return createKeyPair(NATIVE_IMPL, keyStore, str, cArr, keyAlgorithm, keySize, keyPair);
    }

    public static C4KeyPair createKeyPair(String str, KeyStoreManager.KeyAlgorithm keyAlgorithm, KeyStoreManager.KeySize keySize) throws CouchbaseLiteException {
        return createKeyPair(NATIVE_IMPL, null, str, null, keyAlgorithm, keySize, null);
    }

    static C4KeyPair createKeyPair(NativeImpl nativeImpl, KeyStore keyStore, String str, char[] cArr, KeyStoreManager.KeyAlgorithm keyAlgorithm, KeyStoreManager.KeySize keySize, KeyPair keyPair) throws CouchbaseLiteException {
        char[] cArr2;
        if (cArr != null) {
            int length = cArr.length;
            cArr2 = new char[length];
            System.arraycopy(cArr, 0, cArr2, 0, length);
        } else {
            cArr2 = null;
        }
        char[] cArr3 = cArr2;
        TaggedWeakPeerBinding<C4KeyPair> taggedWeakPeerBinding = KEY_PAIR_CONTEXT;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4KeyPair c4KeyPair = new C4KeyPair(nativeImpl, jReserveKey, keyStore, str, cArr3, keySize.getByteLength(), keyPair);
        taggedWeakPeerBinding.bind(jReserveKey, c4KeyPair);
        try {
            c4KeyPair.setPeer(nativeImpl.nFromExternal(getC4KeyAlgorithm(keyAlgorithm), keySize.getBitLength(), jReserveKey));
            return c4KeyPair;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    static byte[] getKeyDataCallback(long j) {
        C4KeyPair keyPair = getKeyPair(j);
        Log.d(LOG_DOMAIN, "^C4KeyPair.getData: %s@%x", keyPair, Long.valueOf(j));
        if (keyPair == null) {
            return null;
        }
        return KeyStoreManager.getInstance().getKeyData(keyPair);
    }

    static byte[] signCallback(long j, int i, byte[] bArr) {
        C4KeyPair keyPair = getKeyPair(j);
        Log.d(LOG_DOMAIN, "^C4KeyPair.sign(%d: %d): %s@%x", Integer.valueOf(i), Integer.valueOf(bArr.length), keyPair, Long.valueOf(j));
        if (keyPair == null) {
            return null;
        }
        byte[] bArrSign = KeyStoreManager.getInstance().sign(keyPair, getDigestAlgorithm(i), bArr);
        if (bArrSign == null || bArrSign.length != keyPair.keyByteSize) {
            return null;
        }
        return bArrSign;
    }

    static byte[] decryptCallback(long j, byte[] bArr) {
        C4KeyPair keyPair = getKeyPair(j);
        Log.d(LOG_DOMAIN, "^C4KeyPair.decrypt(%d): %s@%x", Integer.valueOf(bArr.length), keyPair, Long.valueOf(j));
        if (keyPair == null) {
            return null;
        }
        return KeyStoreManager.getInstance().decrypt(keyPair, bArr);
    }

    static void freeCallback(long j) {
        C4KeyPair keyPair = getKeyPair(j);
        Log.d(LOG_DOMAIN, "^C4KeyPair.free: %s@%x", keyPair, Long.valueOf(j));
        if (keyPair == null) {
            return;
        }
        KeyStoreManager.getInstance().free(keyPair);
    }

    private static C4KeyPair getKeyPair(long j) {
        C4KeyPair binding = KEY_PAIR_CONTEXT.getBinding(j);
        if (binding != null) {
            return binding;
        }
        Log.w(LOG_DOMAIN, "Could not find the key pair @" + j);
        return null;
    }

    private static byte getC4KeyAlgorithm(KeyStoreManager.KeyAlgorithm keyAlgorithm) {
        Byte b = KEY_ALGORITHM_TO_C4.get(keyAlgorithm);
        if (b == null) {
            throw new IllegalArgumentException("Unrecognized encryption algorithm");
        }
        return b.byteValue();
    }

    private static Signature.SignatureDigestAlgorithm getDigestAlgorithm(int i) {
        Signature.SignatureDigestAlgorithm signatureDigestAlgorithm = C4_TO_DIGEST_ALGORITHM.get(Integer.valueOf(i));
        if (signatureDigestAlgorithm != null) {
            return signatureDigestAlgorithm;
        }
        throw new IllegalArgumentException("Unrecognized algorithm algorithm: " + i);
    }

    private C4KeyPair(NativeImpl nativeImpl, long j, KeyStore keyStore, String str, char[] cArr, int i, KeyPair keyPair) {
        this.impl = (NativeImpl) Preconditions.assertNotNull(nativeImpl, "native impl");
        this.token = Preconditions.assertNotZero(j, C4Replicator.REPLICATOR_AUTH_TOKEN);
        this.keyStore = keyStore;
        this.keyAlias = (String) Preconditions.assertNotNull(str, "alias");
        this.keyPassword = cArr;
        this.keyByteSize = i;
        this.keys = keyPair;
    }

    public KeyStore getKeyStore() {
        return this.keyStore;
    }

    public String getKeyAlias() {
        return this.keyAlias;
    }

    public char[] getKeyPassword() {
        char[] cArr = this.keyPassword;
        if (cArr == null) {
            return null;
        }
        return Arrays.copyOf(cArr, cArr.length);
    }

    public KeyPair getKeys() {
        return this.keys;
    }

    public byte[] generateSelfSignedCertificate(KeyStoreManager.KeyAlgorithm keyAlgorithm, KeyStoreManager.KeySize keySize, Map<String, String> map, KeyStoreManager.CertUsage certUsage, long j) throws CouchbaseLiteException {
        Peer peer = (Peer) Preconditions.assertNotNull(this.peer.get(), "peer");
        String[][] strArr = new String[map.size()][];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i] = new String[]{entry.getKey(), entry.getValue()};
            i++;
        }
        return peer.generateCert(this.impl, getC4KeyAlgorithm(keyAlgorithm), keySize.getBitLength(), strArr, certUsage.getCode(), j);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        KEY_PAIR_CONTEXT.unbind(this.token);
        Peer andSet = this.peer.getAndSet(null);
        if (andSet != null) {
            andSet.close();
        }
    }

    public String toString() {
        return "C4KeyPair{" + ClassUtils.objId(this) + "/" + super.toString() + ": " + this.token + "}";
    }

    void setPeer(long j) {
        this.peer.compareAndSet(null, new Peer(j, this.impl));
    }

    long getPeer() {
        return ((Peer) Preconditions.assertNotNull(this.peer.get(), "peer")).getPeer();
    }
}
