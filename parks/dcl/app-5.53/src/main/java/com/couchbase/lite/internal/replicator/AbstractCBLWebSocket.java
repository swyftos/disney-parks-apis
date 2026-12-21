package com.couchbase.lite.internal.replicator;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.sockets.CBLSocketException;
import com.couchbase.lite.internal.sockets.CloseStatus;
import com.couchbase.lite.internal.sockets.OkHttpSocket;
import com.couchbase.lite.internal.sockets.SocketFromCore;
import com.couchbase.lite.internal.sockets.SocketFromRemote;
import com.couchbase.lite.internal.sockets.SocketState;
import com.couchbase.lite.internal.sockets.SocketToCore;
import com.couchbase.lite.internal.sockets.SocketToRemote;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.StateMachine;
import com.couchbase.lite.internal.utils.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Credentials;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public abstract class AbstractCBLWebSocket implements SocketFromCore, SocketFromRemote, AutoCloseable {
    private static final String CHALLENGE_BASIC = "Basic";
    public static final int DEFAULT_HEARTBEAT_SEC = 300;
    public static final String HEADER_AUTH = "Authorization";
    public static final String HEADER_COOKIES = "Cookies";
    public static final String HEADER_PROXY_AUTH = "Proxy-Authorization";
    public static final String HEADER_USER_AGENT = "User-Agent";
    public static final int MAX_AUTH_RETRIES = 3;
    private final CBLCookieStore cookieStore;
    private final Map<String, Object> options;
    private final Fn.Consumer<List<Certificate>> serverCertsListener;
    private final StateMachine<SocketState> state = SocketState.getSocketStateMachine();
    private final SocketToCore toCore;
    private final SocketToRemote toRemote;
    private final URI uri;
    private static final LogDomain LOG_DOMAIN = LogDomain.NETWORK;
    private static final TaggedWeakPeerBinding<KeyManager> KEY_MANAGERS = new TaggedWeakPeerBinding<>();

    protected abstract CloseStatus handleClose(Throwable th);

    protected abstract int handleCloseCause(Throwable th);

    private static final class ConstrainedAddressSocketFactory extends SSLSocketFactory {
        private final SSLSocketFactory delegate;
        private final InetAddress localAddress;

        private ConstrainedAddressSocketFactory(InetAddress inetAddress, SSLSocketFactory sSLSocketFactory) {
            this.localAddress = inetAddress;
            this.delegate = sSLSocketFactory;
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.delegate.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.delegate.getSupportedCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
            return this.delegate.createSocket(socket, str, i, z);
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
            return createSocket(inetAddress, i, this.localAddress, 0);
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
            return this.delegate.createSocket(inetAddress, i, inetAddress2, i2);
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i) throws IOException {
            return this.delegate.createSocket(str, i, this.localAddress, 0);
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
            return this.delegate.createSocket(str, i, inetAddress, i2);
        }
    }

    private class WebSocketCookieJar implements CookieJar {
        private final boolean acceptParentDomain;

        WebSocketCookieJar(boolean z) {
            this.acceptParentDomain = z;
        }

        public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
            AbstractCBLWebSocket.this.cookieStore.setCookies(httpUrl.uri(), Fn.mapToList(list, new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.replicator.AbstractCBLWebSocket$WebSocketCookieJar$$ExternalSyntheticLambda0
                @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
                public final Object apply(Object obj) {
                    return ((Cookie) obj).toString();
                }
            }), this.acceptParentDomain);
        }

        public List<Cookie> loadForRequest(HttpUrl httpUrl) {
            ArrayList arrayList = new ArrayList();
            if (AbstractCBLWebSocket.this.state.assertState(SocketState.UNOPENED, SocketState.OPENING)) {
                if (AbstractCBLWebSocket.this.options != null) {
                    Object obj = AbstractCBLWebSocket.this.options.get(C4Replicator.REPLICATOR_OPTION_COOKIES);
                    if (obj instanceof String) {
                        arrayList.addAll(OkHttpSocket.parseCookies(httpUrl, (String) obj));
                    }
                }
                String cookies = AbstractCBLWebSocket.this.cookieStore.getCookies(httpUrl.uri());
                if (cookies != null) {
                    arrayList.addAll(OkHttpSocket.parseCookies(httpUrl, cookies));
                }
            }
            return arrayList;
        }
    }

    public static long addKeyManager(KeyManager keyManager) {
        TaggedWeakPeerBinding<KeyManager> taggedWeakPeerBinding = KEY_MANAGERS;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        taggedWeakPeerBinding.bind(jReserveKey, keyManager);
        return jReserveKey;
    }

    protected AbstractCBLWebSocket(SocketToRemote socketToRemote, SocketToCore socketToCore, URI uri, byte[] bArr, CBLCookieStore cBLCookieStore, Fn.Consumer<List<Certificate>> consumer) {
        this.toCore = socketToCore;
        this.toRemote = socketToRemote;
        this.uri = uri;
        this.cookieStore = cBLCookieStore;
        this.serverCertsListener = consumer;
        this.options = bArr == null ? null : Collections.unmodifiableMap(FLValue.fromData(bArr).asDict());
    }

    public String toString() {
        return "CBLWebSocket@" + ClassUtils.objId(this) + "{" + this.toCore + " <=> " + this.toRemote + "(" + this.uri + ")}";
    }

    public Map<String, Object> getOptions() {
        return this.options;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Log.d(LOG_DOMAIN, "%s.close: %s", this, this.uri);
        this.toCore.requestCoreClose(new CloseStatus(C4Constants.WebSocketError.GOING_AWAY, "Closed by client"));
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public final void coreRequestsOpen() {
        Log.d(LOG_DOMAIN, "%s.coreRequestedOpen", this);
        if (changeState(SocketState.OPENING)) {
            this.toRemote.openRemote(this.uri, this.options);
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public final void coreWrites(byte[] bArr) {
        int length = bArr.length;
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "%s.coreWrites: %d", this, Integer.valueOf(length));
        if (assertState(SocketState.OPEN, SocketState.CLOSING)) {
            if (this.toRemote.writeToRemote(bArr)) {
                this.toCore.ackWriteToCore(length);
                return;
            }
            Log.i(logDomain, "CBLWebSocket failed to send data of length: " + length);
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public void coreAcksWrite(long j) {
        Log.d(LOG_DOMAIN, "%s.coreAckReceive: %d", this, Long.valueOf(j));
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public final void coreRequestsClose(CloseStatus closeStatus) {
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "%s.coreRequestsClose: %s", this, closeStatus);
        if (assertState(SocketState.OPENING, SocketState.OPEN, SocketState.CLOSING)) {
            int i = closeStatus.code;
            if (i > 100 && i < 600) {
                closeStatus = new CloseStatus(6, C4Constants.WebSocketError.POLICY_ERROR, closeStatus.message);
            }
            if (this.toRemote.closeRemote(closeStatus)) {
                return;
            }
            Log.d(logDomain, "%s.coreRequestsClose: Could not close remote", this);
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromCore
    public final void coreClosed() {
        Log.w(LOG_DOMAIN, "%s.coreClosed: ignoring unexpected call", this);
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public Object getLock() {
        return this.toCore.getLock();
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public void setupRemoteSocketFactory(OkHttpClient.Builder builder) {
        Map<String, Object> map = this.options;
        Map<?, ?> map2 = null;
        boolean zBooleanValue = false;
        if (map != null) {
            Object obj = map.get(C4Replicator.REPLICATOR_OPTION_AUTHENTICATION);
            map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = this.options.get(C4Replicator.REPLICATOR_HEARTBEAT_INTERVAL);
            builder.pingInterval(obj2 instanceof Number ? ((Long) obj2).longValue() : 300L, TimeUnit.SECONDS);
            Object obj3 = this.options.get(C4Replicator.REPLICATOR_OPTION_ACCEPT_PARENT_COOKIES);
            if (obj3 instanceof Boolean) {
                zBooleanValue = ((Boolean) obj3).booleanValue();
            }
        }
        if (map2 != null) {
            setupAuthentication(builder, map2);
        }
        builder.cookieJar(new WebSocketCookieJar(zBooleanValue));
        setupSSLSocketFactory(builder, map2);
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public void remoteOpened(int i, Map<String, Object> map) {
        Log.d(LOG_DOMAIN, "%s.remoteOpened: %s", this, map);
        if (changeState(SocketState.OPEN)) {
            this.toCore.ackOpenToCore(i, encodeHeaders(map));
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public void remoteWrites(byte[] bArr) {
        Log.d(LOG_DOMAIN, "%s.remoteWrites: %d", this, Integer.valueOf(bArr.length));
        if (assertState(SocketState.OPEN, SocketState.CLOSING)) {
            this.toCore.writeToCore(bArr);
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public void remoteRequestsClose(CloseStatus closeStatus) {
        Log.d(LOG_DOMAIN, "%s.remoteRequestsClose: %s", this, closeStatus);
        if (changeState(SocketState.CLOSING)) {
            this.toCore.requestCoreClose(closeStatus);
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public void remoteClosed(CloseStatus closeStatus) {
        Log.d(LOG_DOMAIN, "%s.remoteClosed: %s", this, closeStatus);
        if (changeState(SocketState.CLOSED)) {
            if (closeStatus.code == 1000) {
                closeStatus = new CloseStatus(1, 0, closeStatus.message);
            }
            this.toCore.closeCore(closeStatus);
        }
    }

    @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
    public void remoteFailed(Throwable th) {
        Log.d(LOG_DOMAIN, "%s.remoteFailed", th, this);
        if (changeState(SocketState.CLOSED)) {
            this.toCore.closeCore(getStatusForError(th));
        }
    }

    SocketState getSocketState() {
        return (SocketState) this.state.getCurrentState();
    }

    private boolean changeState(SocketState socketState) {
        boolean state;
        synchronized (getLock()) {
            state = this.state.setState(socketState);
        }
        return state;
    }

    private boolean assertState(SocketState... socketStateArr) {
        boolean zAssertState;
        synchronized (getLock()) {
            zAssertState = this.state.assertState(socketStateArr);
        }
        return zAssertState;
    }

    private byte[] encodeHeaders(Map<String, Object> map) {
        try {
            FLEncoder managedEncoder = FLEncoder.getManagedEncoder();
            try {
                managedEncoder.write(map);
                byte[] bArrFinish = managedEncoder.finish();
                managedEncoder.close();
                return bArrFinish;
            } catch (Throwable th) {
                if (managedEncoder != null) {
                    try {
                        managedEncoder.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (LiteCoreException e) {
            LogDomain logDomain = LOG_DOMAIN;
            Log.w(logDomain, "CBLWebSocket failed to encode response headers", e);
            Log.d(logDomain, StringUtils.toString(map));
            return null;
        }
    }

    private CloseStatus getStatusForError(Throwable th) {
        Log.i(LOG_DOMAIN, "WebSocket CLOSED with error", th);
        int i = 6;
        if (th == null) {
            return new CloseStatus(6, 0, null);
        }
        CloseStatus closeStatusHandleClose = handleClose(th);
        if (closeStatusHandleClose != null) {
            return closeStatusHandleClose;
        }
        int codeForError = getCodeForError(th);
        if (th instanceof SocketTimeoutException) {
            i = 3;
        } else if ((th instanceof NoRouteToHostException) || (th instanceof PortUnreachableException)) {
            i = 24;
        } else {
            if (!(th instanceof SocketException) && !(th instanceof EOFException)) {
                if (codeForError > 0) {
                    i = 5;
                } else if (th instanceof UnknownHostException) {
                    i = 2;
                } else if (!(th instanceof SSLHandshakeException)) {
                    if ((th instanceof SSLKeyException) || (th instanceof SSLPeerUnverifiedException)) {
                        i = 8;
                    } else if (th instanceof SSLProtocolException) {
                        codeForError = C4Constants.WebSocketError.PROTOCOL_ERROR;
                    } else if (th instanceof SSLException) {
                        i = 18;
                    } else {
                        codeForError = C4Constants.WebSocketError.POLICY_ERROR;
                    }
                }
                return new CloseStatus(i, codeForError, th.toString());
            }
            i = 22;
        }
        codeForError = i;
        i = 5;
        return new CloseStatus(i, codeForError, th.toString());
    }

    private int getCodeForError(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null) {
            return -1;
        }
        int iHandleCloseCause = handleCloseCause(cause);
        if (iHandleCloseCause > 0) {
            return iHandleCloseCause;
        }
        if (cause instanceof CertificateExpiredException) {
            return 14;
        }
        return cause instanceof CertificateException ? 8 : 0;
    }

    private void setupAuthentication(OkHttpClient.Builder builder, Map<?, ?> map) {
        Object obj = map.get(C4Replicator.REPLICATOR_OPTION_PROXY_USER);
        Object obj2 = map.get(C4Replicator.REPLICATOR_OPTION_PROXY_PASS);
        if ((obj instanceof String) && (obj2 instanceof String)) {
            final String strBasic = Credentials.basic((String) obj, (String) obj2);
            builder.proxyAuthenticator(new Authenticator() { // from class: com.couchbase.lite.internal.replicator.AbstractCBLWebSocket$$ExternalSyntheticLambda2
                public final Request authenticate(Route route, Response response) {
                    return this.f$0.authenticate(response, AbstractCBLWebSocket.HEADER_PROXY_AUTH, strBasic);
                }
            });
        }
        if ("Basic".equals(map.get("type"))) {
            Object obj3 = map.get(C4Replicator.REPLICATOR_AUTH_USER_NAME);
            Object obj4 = map.get(C4Replicator.REPLICATOR_AUTH_PASSWORD);
            if ((obj3 instanceof String) && (obj4 instanceof String)) {
                final String strBasic2 = Credentials.basic((String) obj3, (String) obj4);
                builder.authenticator(new Authenticator() { // from class: com.couchbase.lite.internal.replicator.AbstractCBLWebSocket$$ExternalSyntheticLambda3
                    public final Request authenticate(Route route, Response response) {
                        return this.f$0.authenticate(response, AbstractCBLWebSocket.HEADER_AUTH, strBasic2);
                    }
                });
                forcePreAuth(builder, strBasic2);
            }
        }
    }

    private void forcePreAuth(OkHttpClient.Builder builder, final String str) {
        builder.addInterceptor(new Interceptor() { // from class: com.couchbase.lite.internal.replicator.AbstractCBLWebSocket$$ExternalSyntheticLambda1
            public final Response intercept(Interceptor.Chain chain) {
                return AbstractCBLWebSocket.m484$r8$lambda$MJN8jEmZj83bImQc1TzFFuCaRY(str, chain);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$MJN8jEmZj83bImQc1TzFFu-CaRY, reason: not valid java name */
    public static /* synthetic */ Response m484$r8$lambda$MJN8jEmZj83bImQc1TzFFuCaRY(String str, Interceptor.Chain chain) throws IOException {
        Request requestBuild;
        Request request = chain.request();
        try {
            if (chain.connection() != null) {
                requestBuild = request;
            } else {
                Request.Builder builderMethod = request.newBuilder().header(HEADER_AUTH, str).method(request.method(), request.body());
                requestBuild = builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
            }
            return chain.proceed(requestBuild);
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            throw new IOException("Unexpected interceptor failure @" + Thread.currentThread() + ": " + request.method() + " \"" + request.body() + "\"", e2);
        }
    }

    private void setupSSLSocketFactory(OkHttpClient.Builder builder, Map<?, ?> map) {
        InetAddress selectedInterface;
        X509Certificate x509Certificate;
        KeyManager[] keyManagerArr;
        boolean zBooleanValue;
        Map<String, Object> map2 = this.options;
        if (map2 != null) {
            Object obj = map2.get(C4Replicator.REPLICATOR_OPTION_PINNED_SERVER_CERT);
            if (obj instanceof byte[]) {
                try {
                    x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream((byte[]) obj));
                } catch (CertificateException e) {
                    Log.w(LOG_DOMAIN, "Can't parse pinned certificate.  Ignored", e);
                    x509Certificate = null;
                }
            } else {
                x509Certificate = null;
            }
            Object obj2 = this.options.get(C4Replicator.REPLICATOR_OPTION_SELF_SIGNED_SERVER_CERT);
            zBooleanValue = obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false;
            KeyManager keyManager = getKeyManager(map);
            keyManagerArr = keyManager != null ? new KeyManager[]{keyManager} : null;
            Object obj3 = this.options.get(C4Replicator.SOCKET_OPTIONS_NETWORK_INTERFACE);
            selectedInterface = obj3 instanceof String ? getSelectedInterface((String) obj3) : null;
        } else {
            selectedInterface = null;
            x509Certificate = null;
            keyManagerArr = null;
            zBooleanValue = false;
        }
        CBLTrustManager cBLTrustManager = new CBLTrustManager(x509Certificate, zBooleanValue, this.serverCertsListener);
        try {
            SSLContext sSLContext = SSLContext.getInstance(C4Constants.LogDomain.TLS);
            sSLContext.init(keyManagerArr, new TrustManager[]{cBLTrustManager}, null);
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            if (selectedInterface != null) {
                socketFactory = new ConstrainedAddressSocketFactory(selectedInterface, socketFactory);
            }
            builder.sslSocketFactory(socketFactory, cBLTrustManager);
            if (x509Certificate != null || zBooleanValue) {
                builder.hostnameVerifier(new HostnameVerifier() { // from class: com.couchbase.lite.internal.replicator.AbstractCBLWebSocket$$ExternalSyntheticLambda0
                    @Override // javax.net.ssl.HostnameVerifier
                    public final boolean verify(String str, SSLSession sSLSession) {
                        return AbstractCBLWebSocket.$r8$lambda$zhswFtDAF_e_s3KQwWN2OYCV9xk(str, sSLSession);
                    }
                });
            }
        } catch (KeyManagementException | NoSuchAlgorithmException e2) {
            throw new CBLSocketException(6, C4Constants.WebSocketError.CANT_FULFILL, "Failed getting SSL context", e2);
        }
    }

    public static /* synthetic */ boolean $r8$lambda$zhswFtDAF_e_s3KQwWN2OYCV9xk(String str, SSLSession sSLSession) {
        return true;
    }

    private KeyManager getKeyManager(Map<?, ?> map) {
        KeyManager binding = null;
        if (map != null && C4Replicator.AUTH_TYPE_CLIENT_CERT.equals(map.get("type"))) {
            Object obj = map.get(C4Replicator.REPLICATOR_AUTH_CLIENT_CERT_KEY);
            binding = obj instanceof Long ? KEY_MANAGERS.getBinding(((Long) obj).longValue()) : null;
            if (binding == null) {
                Log.i(LOG_DOMAIN, "CBLWebSocket: No key manager configured for client certificate authentication");
            }
        }
        return binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressFBWarnings({"RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE"})
    public Request authenticate(Response response, String str, String str2) {
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "%s.authenticate: %s", this, response);
        if (responseCount(response) >= 3) {
            return null;
        }
        List listChallenges = response.challenges();
        Log.d(logDomain, "challenges: %s", listChallenges);
        if (listChallenges == null) {
            return null;
        }
        Iterator it = listChallenges.iterator();
        while (it.hasNext()) {
            if ("Basic".equalsIgnoreCase(((Challenge) it.next()).scheme())) {
                Request.Builder builderHeader = response.request().newBuilder().header(str, str2);
                return builderHeader == null ? builderHeader.build() : OkHttp3Instrumentation.build(builderHeader);
            }
        }
        return null;
    }

    private InetAddress getSelectedInterface(String str) {
        List<InterfaceAddress> interfaceAddresses;
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str.equals(networkInterface.getName()) && (interfaceAddresses = networkInterface.getInterfaceAddresses()) != null && !interfaceAddresses.isEmpty()) {
                    return interfaceAddresses.get(0).getAddress();
                }
            }
            try {
                return InetAddress.getByName(str);
            } catch (UnknownHostException e) {
                throw new CBLSocketException(5, 27, "Could not resolve specified interface: " + str, e);
            }
        } catch (SocketException e2) {
            throw new CBLSocketException(5, 20, "Could not get device interfaces", e2);
        }
    }

    private int responseCount(Response response) {
        int i = 1;
        while (true) {
            response = response.priorResponse();
            if (response == null) {
                return i;
            }
            i++;
        }
    }
}
