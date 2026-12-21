package com.couchbase.lite.internal.core;

import com.couchbase.lite.CBLError;
import com.couchbase.lite.ConnectionStatus;
import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.ListenerAuthenticator;
import com.couchbase.lite.ListenerCertificateAuthenticator;
import com.couchbase.lite.ListenerPasswordAuthenticator;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4Listener;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.PlatformUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.internal.utils.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4Listener implements AutoCloseable {
    public static final String AUTH_MODE_BASIC = "Basic";
    private final ListenerAuthenticator authenticator;
    private final NativeImpl impl;
    private C4ListenerPeer peer;
    private final long token;
    private static final NativeImpl NATIVE_IMPL = new NativeC4Listener();
    static final TaggedWeakPeerBinding<C4Listener> LISTENER_CONTEXT = new TaggedWeakPeerBinding<>();

    public interface NativeImpl {
        public static final int SYNC_API = 2;

        void nFree(long j);

        ConnectionStatus nGetConnectionStatus(long j);

        int nGetPort(long j);

        String nGetUriFromPath(String str);

        List<String> nGetUrls(long j, long j2) throws LiteCoreException;

        void nShareDbCollections(long j, String str, long j2, long[] jArr) throws LiteCoreException;

        long nStartHttp(long j, int i, String str, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws LiteCoreException;

        long nStartTls(long j, int i, String str, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j2, byte[] bArr, boolean z6, byte[] bArr2, boolean z7) throws LiteCoreException;
    }

    class C4ListenerPeer extends C4NativePeer {
        protected C4ListenerPeer(long j) {
            super(j);
        }

        @Override // java.lang.AutoCloseable
        public void close() throws Exception {
            closePeer(null);
        }

        void closePeer(LogDomain logDomain) throws Exception {
            releasePeer(logDomain, new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Listener$C4ListenerPeer$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) {
                    C4Listener.C4ListenerPeer.m463$r8$lambda$cIs2BYUb2Cpp0lX05r3JbgOK48(this.f$0, (Long) obj);
                }
            });
        }

        /* JADX INFO: renamed from: $r8$lambda$cIs2BYUb-2Cpp0lX05r3JbgOK48, reason: not valid java name */
        public static /* synthetic */ void m463$r8$lambda$cIs2BYUb2Cpp0lX05r3JbgOK48(C4ListenerPeer c4ListenerPeer, Long l) {
            NativeImpl nativeImpl = C4Listener.this.impl;
            if (nativeImpl != null) {
                nativeImpl.nFree(l.longValue());
            }
        }
    }

    public static C4Listener createHttpListener(int i, String str, String str2, ListenerPasswordAuthenticator listenerPasswordAuthenticator, boolean z, boolean z2, boolean z3) throws CouchbaseLiteException {
        return createHttpListener(NATIVE_IMPL, i, str, str2, listenerPasswordAuthenticator, z, z2, z3);
    }

    static C4Listener createHttpListener(NativeImpl nativeImpl, int i, String str, String str2, ListenerPasswordAuthenticator listenerPasswordAuthenticator, boolean z, boolean z2, boolean z3) throws CouchbaseLiteException {
        TaggedWeakPeerBinding<C4Listener> taggedWeakPeerBinding = LISTENER_CONTEXT;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4Listener c4Listener = new C4Listener(jReserveKey, nativeImpl, listenerPasswordAuthenticator);
        taggedWeakPeerBinding.bind(jReserveKey, c4Listener);
        try {
            c4Listener.setPeer(nativeImpl.nStartHttp(jReserveKey, i, str, 2, str2, false, false, z, z2, z3, listenerPasswordAuthenticator != null));
            return c4Listener;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    public static C4Listener createTlsListenerPasswordAuth(int i, String str, String str2, ListenerPasswordAuthenticator listenerPasswordAuthenticator, boolean z, boolean z2, boolean z3, Certificate certificate, C4KeyPair c4KeyPair) throws CouchbaseLiteException {
        return createTlsListenerPasswordAuth(NATIVE_IMPL, i, str, str2, listenerPasswordAuthenticator, z, z2, z3, certificate, c4KeyPair);
    }

    public static C4Listener createTlsListenerPasswordAuth(NativeImpl nativeImpl, int i, String str, String str2, ListenerPasswordAuthenticator listenerPasswordAuthenticator, boolean z, boolean z2, boolean z3, Certificate certificate, C4KeyPair c4KeyPair) throws CouchbaseLiteException {
        Preconditions.assertNotNull(str2, "database path");
        Preconditions.assertNotNull(certificate, "server cert");
        C4KeyPair c4KeyPair2 = (C4KeyPair) Preconditions.assertNotNull(c4KeyPair, "key pair");
        TaggedWeakPeerBinding<C4Listener> taggedWeakPeerBinding = LISTENER_CONTEXT;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4Listener c4Listener = new C4Listener(jReserveKey, nativeImpl, listenerPasswordAuthenticator);
        taggedWeakPeerBinding.bind(jReserveKey, c4Listener);
        try {
            c4Listener.setPeer(nativeImpl.nStartTls(jReserveKey, i, str, 2, str2, false, false, z, z2, z3, c4KeyPair2.getPeer(), certificate.getEncoded(), false, null, listenerPasswordAuthenticator != null));
            return c4Listener;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        } catch (CertificateEncodingException e2) {
            throw new CouchbaseLiteException("Bad cert encoding", e2, C4Constants.LogDomain.LISTENER, CBLError.Code.TLS_CLIENT_CERT_REJECTED);
        }
    }

    public static C4Listener createTlsListenerCertAuth(int i, String str, String str2, ListenerCertificateAuthenticator listenerCertificateAuthenticator, boolean z, boolean z2, boolean z3, Certificate certificate, C4KeyPair c4KeyPair) throws CouchbaseLiteException {
        return createTlsListenerCertAuth(NATIVE_IMPL, i, str, str2, listenerCertificateAuthenticator, z, z2, z3, certificate, c4KeyPair);
    }

    public static C4Listener createTlsListenerCertAuth(NativeImpl nativeImpl, int i, String str, String str2, ListenerCertificateAuthenticator listenerCertificateAuthenticator, boolean z, boolean z2, boolean z3, Certificate certificate, C4KeyPair c4KeyPair) throws CouchbaseLiteException {
        if (c4KeyPair == null) {
            throw new IllegalArgumentException("keyPair must not be null");
        }
        TaggedWeakPeerBinding<C4Listener> taggedWeakPeerBinding = LISTENER_CONTEXT;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4Listener c4Listener = new C4Listener(jReserveKey, nativeImpl, listenerCertificateAuthenticator);
        taggedWeakPeerBinding.bind(jReserveKey, c4Listener);
        try {
            c4Listener.setPeer(nativeImpl.nStartTls(jReserveKey, i, str, 2, str2, false, false, z, z2, z3, c4KeyPair.getPeer(), certificate.getEncoded(), true, listenerCertificateAuthenticator == null ? null : listenerCertificateAuthenticator.getRootCerts(), false));
            return c4Listener;
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        } catch (CertificateEncodingException e2) {
            throw new CouchbaseLiteException("Bad cert encoding", e2, C4Constants.LogDomain.LISTENER, CBLError.Code.TLS_CLIENT_CERT_REJECTED);
        }
    }

    static boolean httpAuthCallback(long j, String str) {
        C4Listener binding = LISTENER_CONTEXT.getBinding(j);
        if (binding == null) {
            Log.w(LogDomain.LISTENER, "No listener for token: " + j);
            return false;
        }
        return binding.authenticateBasic(str);
    }

    static boolean certAuthCallback(long j, byte[] bArr) {
        C4Listener binding = LISTENER_CONTEXT.getBinding(j);
        if (binding == null) {
            Log.w(LogDomain.LISTENER, "No listener for token: " + j);
            return false;
        }
        return binding.authenticateCert(bArr);
    }

    C4Listener(long j, NativeImpl nativeImpl, ListenerAuthenticator listenerAuthenticator) {
        this.token = Preconditions.assertNotZero(j, C4Replicator.REPLICATOR_AUTH_TOKEN);
        this.impl = (NativeImpl) Preconditions.assertNotNull(nativeImpl, "native impl");
        this.authenticator = listenerAuthenticator;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        LISTENER_CONTEXT.unbind(this.token);
        C4ListenerPeer c4ListenerPeer = this.peer;
        if (c4ListenerPeer != null) {
            c4ListenerPeer.close();
        }
    }

    public String toString() {
        return "C4Listener{" + ClassUtils.objId(this) + "/" + super.toString() + ": " + this.token + "}";
    }

    public void shareDbCollections(final String str, C4Database c4Database, Set<C4Collection> set) throws Exception {
        final C4ListenerPeer c4ListenerPeer = this.peer;
        if (c4ListenerPeer == null) {
            throw new CouchbaseLiteError("C4Listener is null");
        }
        final long[] jArr = new long[set.size()];
        Iterator<C4Collection> it = set.iterator();
        final int i = 0;
        while (it.hasNext()) {
            it.next().withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda5
                @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
                public final Object apply(Object obj) {
                    return C4Listener.m461$r8$lambda$ctHr7nMjP_fvSI1Vqgwf94BqM4(jArr, i, (Long) obj);
                }
            });
            i++;
        }
        try {
            c4Database.voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda6
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) throws Exception {
                    C4Listener.m462$r8$lambda$etnQqD3ubnKFMpHMSKK1mxr_4(this.f$0, c4ListenerPeer, str, jArr, (Long) obj);
                }
            });
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$ctHr7nMjP_fvSI1Vqgwf94B-qM4, reason: not valid java name */
    public static /* synthetic */ Long m461$r8$lambda$ctHr7nMjP_fvSI1Vqgwf94BqM4(long[] jArr, int i, Long l) {
        jArr[i] = l.longValue();
        return l;
    }

    /* JADX INFO: renamed from: $r8$lambda$e-t-nQqD3ubnKFMpHMSKK1mxr_4, reason: not valid java name */
    public static /* synthetic */ void m462$r8$lambda$etnQqD3ubnKFMpHMSKK1mxr_4(final C4Listener c4Listener, C4ListenerPeer c4ListenerPeer, final String str, final long[] jArr, final Long l) throws Exception {
        c4Listener.getClass();
        c4ListenerPeer.withPeer(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                C4Listener c4Listener2 = this.f$0;
                c4Listener2.impl.nShareDbCollections(((Long) obj).longValue(), str, l.longValue(), jArr);
            }
        });
    }

    public List<String> getUrls(C4Database c4Database) {
        final C4ListenerPeer c4ListenerPeer = this.peer;
        if (c4ListenerPeer == null) {
            return null;
        }
        try {
            return (List) c4Database.withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda1
                @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
                public final Object apply(Object obj) {
                    return C4Listener.$r8$lambda$3zF69FuOXbKspxSK7K3Ney3D8l0(this.f$0, c4ListenerPeer, (Long) obj);
                }
            });
        } catch (LiteCoreException e) {
            Log.w(LogDomain.LISTENER, "Failed getting URLs", e);
            return null;
        }
    }

    public static /* synthetic */ List $r8$lambda$3zF69FuOXbKspxSK7K3Ney3D8l0(final C4Listener c4Listener, C4ListenerPeer c4ListenerPeer, final Long l) {
        c4Listener.getClass();
        return (List) c4ListenerPeer.withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetUrls(((Long) obj).longValue(), l.longValue());
            }
        });
    }

    public int getPort() {
        C4ListenerPeer c4ListenerPeer = (C4ListenerPeer) Preconditions.assertNotNull(this.peer, "peer");
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Integer) c4ListenerPeer.nonNullWithPeerOrThrow(new Fn.NonNullFunction() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunction
            public final Object apply(Object obj) {
                return Integer.valueOf(nativeImpl.nGetPort(((Long) obj).longValue()));
            }
        })).intValue();
    }

    public ConnectionStatus getConnectionStatus() {
        C4ListenerPeer c4ListenerPeer = this.peer;
        if (c4ListenerPeer == null) {
            throw new CouchbaseLiteError("C4Listener is null");
        }
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (ConnectionStatus) c4ListenerPeer.nonNullWithPeerOrThrow(new Fn.NonNullFunction() { // from class: com.couchbase.lite.internal.core.C4Listener$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunction
            public final Object apply(Object obj) {
                return nativeImpl.nGetConnectionStatus(((Long) obj).longValue());
            }
        });
    }

    public String getUriFromPath(String str) {
        return this.impl.nGetUriFromPath(str);
    }

    protected void finalize() throws Throwable {
        C4ListenerPeer c4ListenerPeer = this.peer;
        if (c4ListenerPeer == null) {
            return;
        }
        try {
            c4ListenerPeer.closePeer(LogDomain.LISTENER);
        } finally {
            super.finalize();
        }
    }

    void setPeer(long j) {
        this.peer = new C4ListenerPeer(j);
    }

    boolean authenticateBasic(String str) {
        String[] strArrSplit;
        ListenerAuthenticator listenerAuthenticator = this.authenticator;
        if (!(listenerAuthenticator instanceof InternalPwdAuthenticator)) {
            throw new IllegalArgumentException("authenticator must be a password authenticator");
        }
        InternalPwdAuthenticator internalPwdAuthenticator = (InternalPwdAuthenticator) listenerAuthenticator;
        if (str == null) {
            return false;
        }
        String[] strArrSplit2 = str.split("\\s+");
        if (!"Basic".equals(strArrSplit2[0])) {
            Log.i(LogDomain.LISTENER, "Unrecognized authentication mode: %s", strArrSplit2[0]);
            return false;
        }
        if (strArrSplit2.length > 2) {
            Log.i(LogDomain.LISTENER, "Unrecognized authentication material");
            return false;
        }
        if (strArrSplit2.length <= 1 || StringUtils.isEmpty(strArrSplit2[1])) {
            strArrSplit = null;
        } else {
            byte[] bArrDecodeString = PlatformUtils.getDecoder().decodeString(strArrSplit2[1]);
            if (bArrDecodeString == null || bArrDecodeString.length <= 0) {
                Log.i(LogDomain.LISTENER, "Unrecognized authentication material");
                return false;
            }
            strArrSplit = new String(bArrDecodeString, StandardCharsets.UTF_8).split(":");
        }
        return internalPwdAuthenticator.authenticate(StringUtils.getArrayString(strArrSplit, 0), StringUtils.getArrayString(strArrSplit, 1).toCharArray());
    }

    boolean authenticateCert(byte[] bArr) {
        ListenerAuthenticator listenerAuthenticator = this.authenticator;
        if (!(listenerAuthenticator instanceof InternalCertAuthenticator)) {
            throw new IllegalArgumentException("authenticator must be a certificate authenticator");
        }
        InternalCertAuthenticator internalCertAuthenticator = (InternalCertAuthenticator) listenerAuthenticator;
        if (bArr == null || bArr.length <= 0) {
            Log.w(LogDomain.LISTENER, "Null/empty cert in authentication");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                arrayList.add(CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream));
                byteArrayInputStream.close();
                return internalCertAuthenticator.authenticate(arrayList);
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | CertificateException unused) {
            Log.w(LogDomain.LISTENER, "Failed parsing certificate for: " + this);
            return false;
        }
    }
}
