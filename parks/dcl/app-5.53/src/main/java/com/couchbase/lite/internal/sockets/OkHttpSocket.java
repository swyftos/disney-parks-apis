package com.couchbase.lite.internal.sockets;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Fn;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public final class OkHttpSocket extends WebSocketListener implements SocketToRemote {
    private static final OkHttpClient BASE_HTTP_CLIENT;
    private static final LogDomain LOG_DOMAIN = LogDomain.NETWORK;
    private static final WebSocket NULL_WS;
    private final SocketFactory socketFactory;
    private final AtomicReference<SocketFromRemote> toCore;
    private final AtomicReference<WebSocket> toRemote;

    /* JADX INFO: Access modifiers changed from: private */
    interface SocketFactory {
        WebSocket create(OkHttpClient okHttpClient, Request request, WebSocketListener webSocketListener);
    }

    static {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        BASE_HTTP_CLIENT = builder.connectTimeout(0L, timeUnit).readTimeout(0L, timeUnit).writeTimeout(0L, timeUnit).followRedirects(true).followSslRedirects(true).build();
        NULL_WS = new WebSocket() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket.1
            public Request request() {
                throw new UnsupportedOperationException();
            }

            public long queueSize() {
                throw new UnsupportedOperationException();
            }

            public boolean send(String str) {
                throw new UnsupportedOperationException();
            }

            public boolean send(ByteString byteString) {
                throw new UnsupportedOperationException();
            }

            public boolean close(int i, String str) {
                throw new UnsupportedOperationException();
            }

            public void cancel() {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static List<Cookie> parseCookies(HttpUrl httpUrl, String str) {
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        while (stringTokenizer.hasMoreTokens()) {
            Cookie cookie = Cookie.parse(httpUrl, stringTokenizer.nextToken().trim());
            if (cookie != null) {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    public OkHttpSocket() {
        this(new SocketFactory() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.sockets.OkHttpSocket.SocketFactory
            public final WebSocket create(OkHttpClient okHttpClient, Request request, WebSocketListener webSocketListener) {
                return okHttpClient.newWebSocket(request, webSocketListener);
            }
        });
    }

    OkHttpSocket(SocketFactory socketFactory) {
        this.toRemote = new AtomicReference<>();
        this.toCore = new AtomicReference<>(SocketFromRemote.Constants.NULL);
        this.socketFactory = socketFactory;
    }

    public String toString() {
        return "OkHttpSocket" + ClassUtils.objId(this);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        CloseStatus closeStatus = new CloseStatus(6, C4Constants.WebSocketError.GOING_AWAY, "Closed by client");
        SocketFromRemote andSet = this.toCore.getAndSet(null);
        WebSocket andSet2 = this.toRemote.getAndSet(null);
        if (andSet2 != null) {
            andSet2.close(closeStatus.code, closeStatus.message);
        }
        if (andSet == null || SocketFromRemote.Constants.NULL.equals(andSet)) {
            return;
        }
        andSet.remoteClosed(closeStatus);
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToRemote
    public void init(SocketFromRemote socketFromRemote) {
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "%s.init: %s", this, socketFromRemote);
        if (this.toCore.compareAndSet(SocketFromRemote.Constants.NULL, socketFromRemote)) {
            return;
        }
        SocketFromRemote socketFromRemote2 = this.toCore.get();
        if (socketFromRemote2 == null) {
            Log.w(logDomain, "Ignoring attempt to initialize a closed socket socket: %s", this);
            return;
        }
        if (socketFromRemote.equals(socketFromRemote2)) {
            Log.w(logDomain, "Ignoring socket re-initialization: %s", this);
            return;
        }
        throw new CBLSocketException(5, 16, "Attempt to re-initialize socket(" + socketFromRemote2 + "): " + socketFromRemote);
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToRemote
    public boolean openRemote(URI uri, Map<String, Object> map) {
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "%s.open: %s", this, uri);
        SocketFromRemote openCore = getOpenCore();
        if (openCore == null) {
            return false;
        }
        AtomicReference<WebSocket> atomicReference = this.toRemote;
        WebSocket webSocket = NULL_WS;
        if (!atomicReference.compareAndSet(null, webSocket)) {
            Log.d(logDomain, "Attempt to re-open open socket: %s", this);
            return false;
        }
        OkHttpClient.Builder builderNewBuilder = BASE_HTTP_CLIENT.newBuilder();
        openCore.setupRemoteSocketFactory(builderNewBuilder);
        if (this.toRemote.compareAndSet(webSocket, this.socketFactory.create(builderNewBuilder.build(), newRequest(uri, map), this))) {
            return true;
        }
        throw new CBLSocketException(5, 13, "Failed setting remote web socket");
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToRemote
    public boolean writeToRemote(final byte[] bArr) {
        int length = bArr == null ? -1 : bArr.length;
        Log.d(LOG_DOMAIN, "%s.write(%d)", this, Integer.valueOf(length));
        if (length <= 0) {
            return true;
        }
        getOpenCore();
        return withRemote(new Fn.Function() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.Function
            public final Object apply(Object obj) {
                byte[] bArr2 = bArr;
                return Boolean.valueOf(((WebSocket) obj).send(ByteString.of(bArr2, 0, bArr2.length)));
            }
        });
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToRemote
    public boolean closeRemote(final CloseStatus closeStatus) {
        Log.d(LOG_DOMAIN, "%s.close: %s", this, closeStatus);
        getOpenCore();
        return withRemote(new Fn.Function() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.Function
            public final Object apply(Object obj) {
                CloseStatus closeStatus2 = closeStatus;
                return Boolean.valueOf(((WebSocket) obj).close(closeStatus2.code, closeStatus2.message));
            }
        });
    }

    @Override // com.couchbase.lite.internal.sockets.SocketToRemote
    public void cancelRemote() {
        Log.d(LOG_DOMAIN, "%s.cancel", this);
        final WebSocket webSocket = this.toRemote.get();
        closeSocket(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                OkHttpSocket.$r8$lambda$2VZ7wY3mXfTsiqf659GD0bVuNek(webSocket, (SocketFromRemote) obj);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$2VZ7wY3mXfTsiqf659GD0bVuNek(WebSocket webSocket, SocketFromRemote socketFromRemote) {
        if (webSocket != null) {
            webSocket.cancel();
        }
    }

    public void onOpen(WebSocket webSocket, Response response) {
        HashMap map;
        Log.d(LOG_DOMAIN, "%s.onOpen: %s", this, response);
        SocketFromRemote openCore = getOpenCore();
        if (openCore == null || !verifyRemote(webSocket)) {
            return;
        }
        Headers headers = response.headers();
        if (headers == null || headers.size() <= 0) {
            map = null;
        } else {
            map = new HashMap();
            for (int i = 0; i < headers.size(); i++) {
                map.put(headers.name(i), headers.value(i));
            }
        }
        openCore.remoteOpened(response.code(), map);
    }

    public void onMessage(WebSocket webSocket, final String str) {
        int length = str == null ? -1 : str.length();
        Log.d(LOG_DOMAIN, "%s.onText(%d)", this, Integer.valueOf(length));
        if (length <= 0) {
            return;
        }
        withCore(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda8
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((SocketFromRemote) obj).remoteWrites(str.getBytes(StandardCharsets.UTF_8));
            }
        });
    }

    public void onMessage(WebSocket webSocket, final ByteString byteString) {
        int size = byteString == null ? -1 : byteString.size();
        Log.d(LOG_DOMAIN, "%s.onBytes(%d)", this, Integer.valueOf(size));
        if (size <= 0) {
            return;
        }
        withCore(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((SocketFromRemote) obj).remoteWrites(byteString.toByteArray());
            }
        });
    }

    public void onClosing(WebSocket webSocket, int i, String str) {
        Log.d(LOG_DOMAIN, "%s.onClosing(%d): '%s'", this, Integer.valueOf(i), str);
        final CloseStatus closeStatus = new CloseStatus(i, str);
        withCore(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda7
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((SocketFromRemote) obj).remoteRequestsClose(closeStatus);
            }
        });
    }

    public void onClosed(WebSocket webSocket, final int i, final String str) {
        Log.d(LOG_DOMAIN, "%s.onClosed(%d): '%s'", this, Integer.valueOf(i), str);
        getOpenCore();
        closeSocket(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda9
            @Override // com.couchbase.lite.internal.utils.Fn.Consumer
            public final void accept(Object obj) {
                ((SocketFromRemote) obj).remoteClosed(new CloseStatus(6, i, str));
            }
        });
    }

    public void onFailure(WebSocket webSocket, final Throwable th, final Response response) {
        Log.d(LOG_DOMAIN, "%s.onFailure: %s", th, this, response);
        getOpenCore();
        if (response == null) {
            closeSocket(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda3
                @Override // com.couchbase.lite.internal.utils.Fn.Consumer
                public final void accept(Object obj) {
                    ((SocketFromRemote) obj).remoteFailed(th);
                }
            });
        } else {
            closeSocket(webSocket, new Fn.Consumer() { // from class: com.couchbase.lite.internal.sockets.OkHttpSocket$$ExternalSyntheticLambda4
                @Override // com.couchbase.lite.internal.utils.Fn.Consumer
                public final void accept(Object obj) {
                    Response response2 = response;
                    ((SocketFromRemote) obj).remoteClosed(new CloseStatus(6, response2.code(), response2.message()));
                }
            });
        }
    }

    SocketFromRemote getCore() {
        return this.toCore.get();
    }

    WebSocket getRemote() {
        return this.toRemote.get();
    }

    private Request newRequest(URI uri, Map<String, Object> map) {
        Request.Builder builder = new Request.Builder();
        builder.url(uri.toString());
        String host = uri.getHost();
        if (uri.getPort() >= 0) {
            host = host + ":" + uri.getPort();
        }
        builder.header("Host", host);
        if (map != null) {
            Object obj = map.get(C4Replicator.REPLICATOR_OPTION_EXTRA_HEADERS);
            if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    builder.header(entry.getKey().toString(), entry.getValue().toString());
                }
            }
            Object obj2 = map.get(C4Replicator.SOCKET_OPTION_WS_PROTOCOLS);
            if (obj2 instanceof String) {
                builder.header("Sec-WebSocket-Protocol", (String) obj2);
            }
        }
        return OkHttp3Instrumentation.build(builder);
    }

    private boolean withRemote(Fn.Function<WebSocket, Boolean> function) {
        Boolean boolApply;
        WebSocket webSocket = this.toRemote.get();
        return (webSocket == null || (boolApply = function.apply(webSocket)) == null || !boolApply.booleanValue()) ? false : true;
    }

    private void withCore(WebSocket webSocket, Fn.Consumer<SocketFromRemote> consumer) {
        SocketFromRemote openCore = getOpenCore();
        if (openCore == null || !verifyRemote(webSocket)) {
            return;
        }
        consumer.accept(openCore);
    }

    private void closeSocket(WebSocket webSocket, Fn.Consumer<SocketFromRemote> consumer) {
        WebSocket webSocket2;
        if (!this.toRemote.compareAndSet(webSocket, null) && (webSocket2 = this.toRemote.get()) != null) {
            Log.w(LOG_DOMAIN, "Ignoring attempt to close the wrong socket: %s, %s", webSocket, webSocket2);
            return;
        }
        SocketFromRemote andSet = this.toCore.getAndSet(null);
        if (andSet == null || SocketFromRemote.Constants.NULL.equals(andSet)) {
            return;
        }
        consumer.accept(andSet);
    }

    private SocketFromRemote getOpenCore() {
        SocketFromRemote socketFromRemote = this.toCore.get();
        if (SocketFromRemote.Constants.NULL.equals(socketFromRemote)) {
            throw new CouchbaseLiteError("Attempt to use socket before initialization");
        }
        return socketFromRemote;
    }

    private boolean verifyRemote(WebSocket webSocket) {
        WebSocket webSocket2 = this.toRemote.get();
        if (Objects.equals(webSocket, webSocket2)) {
            return true;
        }
        if (webSocket2 == null) {
            Log.d(LOG_DOMAIN, "Ignoring operation on closed socket: %s", webSocket);
            return false;
        }
        Log.w(LOG_DOMAIN, "Ignoring operation on the wrong socket(%s): %s", webSocket2, webSocket);
        return false;
    }
}
