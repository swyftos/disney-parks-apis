package com.couchbase.lite.internal;

import com.couchbase.lite.Endpoint;
import com.couchbase.lite.ReplicatorConfiguration;
import com.couchbase.lite.URLEndpoint;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.replicator.CBLCookieStore;
import com.couchbase.lite.internal.replicator.CBLWebSocket;
import com.couchbase.lite.internal.sockets.CBLSocketException;
import com.couchbase.lite.internal.sockets.OkHttpSocket;
import com.couchbase.lite.internal.sockets.SocketFromCore;
import com.couchbase.lite.internal.sockets.SocketToCore;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractSocketFactory implements BaseSocketFactory {
    private final CBLCookieStore cookieStore;
    protected final Endpoint endpoint;
    private final Fn.Consumer<List<Certificate>> serverCertsListener;
    private Fn.Consumer<SocketFromCore> testListener;

    protected abstract SocketFromCore createPlatformSocket(SocketToCore socketToCore);

    public AbstractSocketFactory(ReplicatorConfiguration replicatorConfiguration, CBLCookieStore cBLCookieStore, Fn.Consumer<List<Certificate>> consumer) {
        this.endpoint = replicatorConfiguration.getTarget();
        this.cookieStore = cBLCookieStore;
        this.serverCertsListener = consumer;
    }

    @Override // com.couchbase.lite.internal.BaseSocketFactory
    public final SocketFromCore createSocket(SocketToCore socketToCore, String str, String str2, int i, String str3, byte[] bArr) {
        SocketFromCore socketFromCoreCreatePlatformSocket;
        if (this.endpoint instanceof URLEndpoint) {
            socketFromCoreCreatePlatformSocket = createCBLWebSocket(socketToCore, str, str2, i, str3, bArr);
        } else {
            socketFromCoreCreatePlatformSocket = createPlatformSocket(socketToCore);
        }
        if (socketFromCoreCreatePlatformSocket == null) {
            throw new CBLSocketException(6, C4Constants.WebSocketError.CANT_FULFILL, "Can't create endpoint: " + this.endpoint);
        }
        Fn.Consumer<SocketFromCore> testListener = getTestListener();
        if (testListener != null) {
            testListener.accept(socketFromCoreCreatePlatformSocket);
        }
        return socketFromCoreCreatePlatformSocket;
    }

    public String toString() {
        return "SocketFactory{@" + this.endpoint + '}';
    }

    public final void setTestListener(Fn.Consumer<SocketFromCore> consumer) {
        synchronized (this.endpoint) {
            this.testListener = consumer;
        }
    }

    private SocketFromCore createCBLWebSocket(SocketToCore socketToCore, String str, String str2, int i, String str3, byte[] bArr) {
        String str4;
        int i2;
        String str5;
        try {
            str4 = str2;
            i2 = i;
            str5 = str3;
            try {
                URI uri = new URI(translateScheme(str), null, str4, i2, str5, null, null);
                OkHttpSocket okHttpSocket = new OkHttpSocket();
                CBLWebSocket cBLWebSocket = new CBLWebSocket(okHttpSocket, socketToCore, uri, bArr, this.cookieStore, this.serverCertsListener);
                okHttpSocket.init(cBLWebSocket);
                return cBLWebSocket;
            } catch (URISyntaxException e) {
                e = e;
                throw new CBLSocketException(5, 4, String.format("Bad URI for socket: %s//%s:%d/%s", str, str4, Integer.valueOf(i2), str5), e);
            }
        } catch (URISyntaxException e2) {
            e = e2;
            str4 = str2;
            i2 = i;
            str5 = str3;
        }
    }

    private String translateScheme(String str) {
        Preconditions.assertNotNull(str, "scheme");
        if (C4Replicator.C4_REPLICATOR_SCHEME_2.equalsIgnoreCase(str)) {
            return C4Replicator.WEBSOCKET_SCHEME;
        }
        return C4Replicator.C4_REPLICATOR_TLS_SCHEME_2.equalsIgnoreCase(str) ? C4Replicator.WEBSOCKET_SECURE_CONNECTION_SCHEME : str;
    }

    private Fn.Consumer<SocketFromCore> getTestListener() {
        Fn.Consumer<SocketFromCore> consumer;
        synchronized (this.endpoint) {
            consumer = this.testListener;
        }
        return consumer;
    }
}
