package com.disney.wdpro.commons.httpClient.socket;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J3\u0010\u0016\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0018J5\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u001cJ#\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u001dJ5\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010 R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010!R\u0011\u0010$\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commons/httpClient/socket/c;", "Ljavax/net/ssl/SSLSocketFactory;", "delegate", "<init>", "(Ljavax/net/ssl/SSLSocketFactory;)V", "", "host", "", "port", "", "b", "(Ljava/lang/String;I)Ljava/lang/Void;", "Ljava/net/Socket;", "d", "(Ljava/net/Socket;)Ljava/net/Socket;", "", "getDefaultCipherSuites", "()[Ljava/lang/String;", "getSupportedCipherSuites", "s", "", "autoClose", "createSocket", "(Ljava/net/Socket;Ljava/lang/String;IZ)Ljava/net/Socket;", "(Ljava/lang/String;I)Ljava/net/Socket;", "Ljava/net/InetAddress;", "localHost", "localPort", "(Ljava/lang/String;ILjava/net/InetAddress;I)Ljava/net/Socket;", "(Ljava/net/InetAddress;I)Ljava/net/Socket;", "address", "localAddress", "(Ljava/net/InetAddress;ILjava/net/InetAddress;I)Ljava/net/Socket;", "Ljavax/net/ssl/SSLSocketFactory;", "c", "()Z", "isNetworkAvailable", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends SSLSocketFactory {

    @NotNull
    private final SSLSocketFactory delegate;

    public c(@NotNull SSLSocketFactory sSLSocketFactory) {
        Intrinsics.checkNotNullParameter(sSLSocketFactory, "delegate");
        this.delegate = sSLSocketFactory;
    }

    private final Void b(String host, int port) throws d {
        throw new d(host, port);
    }

    private final Socket d(Socket socket) {
        SSLSocket sSLSocket = socket instanceof SSLSocket ? (SSLSocket) socket : null;
        return sSLSocket != null ? new a(sSLSocket, new Function0() { // from class: com.disney.wdpro.commons.httpClient.socket.b
            public final Object invoke() {
                return Boolean.valueOf(c.e(this.a));
            }
        }) : socket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(c cVar) {
        return cVar.c();
    }

    public final boolean c() {
        return e.INSTANCE.e();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @NotNull
    public Socket createSocket(@Nullable Socket s, @Nullable String host, int port, boolean autoClose) throws d {
        if (!c()) {
            throw new d(host, port);
        }
        Socket socketD = d(this.delegate.createSocket(s, host, port, autoClose));
        Intrinsics.checkNotNull(socketD);
        return socketD;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @Nullable
    public String[] getDefaultCipherSuites() {
        return this.delegate.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @Nullable
    public String[] getSupportedCipherSuites() {
        return this.delegate.getSupportedCipherSuites();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@Nullable String host, int port) throws d, KotlinNothingValueException {
        if (c()) {
            return d(this.delegate.createSocket(host, port));
        }
        b(host, port);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@Nullable String host, int port, @Nullable InetAddress localHost, int localPort) throws d, KotlinNothingValueException {
        if (c()) {
            return d(this.delegate.createSocket(host, port, localHost, localPort));
        }
        b(host, port);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@Nullable InetAddress host, int port) throws d, KotlinNothingValueException {
        if (!c()) {
            b(host != null ? host.getHostName() : null, port);
            throw new KotlinNothingValueException();
        }
        return d(this.delegate.createSocket(host, port));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(@Nullable InetAddress address, int port, @Nullable InetAddress localAddress, int localPort) throws d, KotlinNothingValueException {
        if (!c()) {
            b(address != null ? address.getHostName() : null, port);
            throw new KotlinNothingValueException();
        }
        return d(this.delegate.createSocket(address, port, localAddress, localPort));
    }
}
