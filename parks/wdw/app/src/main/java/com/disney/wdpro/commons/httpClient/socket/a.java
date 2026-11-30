package com.disney.wdpro.commons.httpClient.socket;

import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.SocketChannel;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J!\u0010\u001c\u001a\u00020\b2\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u0011\u0010'\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010,J\u000f\u00101\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010.J\u0017\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010,J\u000f\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010.J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010,J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010.J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ!\u0010@\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\b@\u0010DJ\u0019\u0010F\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bF\u0010AJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020GH\u0016¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u00020BH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020BH\u0016¢\u0006\u0004\bM\u0010LJ\u0011\u0010N\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bN\u0010OJ\u0011\u0010P\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bP\u0010OJ\u0011\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u0004H\u0016¢\u0006\u0004\bU\u0010,J\u000f\u0010V\u001a\u00020\u0004H\u0016¢\u0006\u0004\bV\u0010.J\u001f\u0010X\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u00042\u0006\u0010W\u001a\u00020BH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020BH\u0016¢\u0006\u0004\bZ\u0010LJ\u0017\u0010\\\u001a\u00020\b2\u0006\u0010[\u001a\u00020BH\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u0004H\u0016¢\u0006\u0004\b^\u0010,J\u000f\u0010_\u001a\u00020\u0004H\u0016¢\u0006\u0004\b_\u0010.J\u0017\u0010`\u001a\u00020\b2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\b`\u0010]J\u000f\u0010a\u001a\u00020BH\u0016¢\u0006\u0004\ba\u0010LJ\u0017\u0010c\u001a\u00020\b2\u0006\u0010b\u001a\u00020BH\u0016¢\u0006\u0004\bc\u0010]J\u000f\u0010d\u001a\u00020BH\u0016¢\u0006\u0004\bd\u0010LJ\u0017\u0010e\u001a\u00020\b2\u0006\u0010b\u001a\u00020BH\u0016¢\u0006\u0004\be\u0010]J\u000f\u0010f\u001a\u00020BH\u0016¢\u0006\u0004\bf\u0010LJ\u0017\u0010g\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u0004H\u0016¢\u0006\u0004\bg\u0010,J\u000f\u0010h\u001a\u00020\u0004H\u0016¢\u0006\u0004\bh\u0010.J\u0017\u0010j\u001a\u00020\b2\u0006\u0010i\u001a\u00020BH\u0016¢\u0006\u0004\bj\u0010]J\u000f\u0010k\u001a\u00020BH\u0016¢\u0006\u0004\bk\u0010LJ\u0017\u0010l\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u0004H\u0016¢\u0006\u0004\bl\u0010,J\u000f\u0010m\u001a\u00020\u0004H\u0016¢\u0006\u0004\bm\u0010.J\u000f\u0010n\u001a\u00020\bH\u0016¢\u0006\u0004\bn\u0010\nJ\u000f\u0010o\u001a\u00020\bH\u0016¢\u0006\u0004\bo\u0010\nJ\u000f\u0010p\u001a\u00020\bH\u0016¢\u0006\u0004\bp\u0010\nJ\u000f\u0010q\u001a\u00020\u0012H\u0016¢\u0006\u0004\bq\u0010(J\u000f\u0010r\u001a\u00020\u0004H\u0016¢\u0006\u0004\br\u0010.J\u000f\u0010s\u001a\u00020\u0004H\u0016¢\u0006\u0004\bs\u0010.J\u000f\u0010t\u001a\u00020\u0004H\u0016¢\u0006\u0004\bt\u0010.J\u000f\u0010u\u001a\u00020\u0004H\u0016¢\u0006\u0004\bu\u0010.J\u000f\u0010v\u001a\u00020\u0004H\u0016¢\u0006\u0004\bv\u0010.R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010wR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010x¨\u0006y"}, d2 = {"Lcom/disney/wdpro/commons/httpClient/socket/a;", "Ljavax/net/ssl/SSLSocket;", "delegate", "Lkotlin/Function0;", "", "isNetworkAvailable", "<init>", "(Ljavax/net/ssl/SSLSocket;Lkotlin/jvm/functions/Function0;)V", "", "b", "()V", "Ljava/io/OutputStream;", "getOutputStream", "()Ljava/io/OutputStream;", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "", "", "getSupportedCipherSuites", "()[Ljava/lang/String;", "getEnabledCipherSuites", "suites", "setEnabledCipherSuites", "([Ljava/lang/String;)V", "getSupportedProtocols", "getEnabledProtocols", "protocols", "setEnabledProtocols", "Ljavax/net/ssl/SSLSession;", "getSession", "()Ljavax/net/ssl/SSLSession;", "getHandshakeSession", "Ljavax/net/ssl/HandshakeCompletedListener;", "listener", "addHandshakeCompletedListener", "(Ljavax/net/ssl/HandshakeCompletedListener;)V", "removeHandshakeCompletedListener", "startHandshake", "getApplicationProtocol", "()Ljava/lang/String;", "getHandshakeApplicationProtocol", "mode", "setUseClientMode", "(Z)V", "getUseClientMode", "()Z", "need", "setNeedClientAuth", "getNeedClientAuth", "want", "setWantClientAuth", "getWantClientAuth", "flag", "setEnableSessionCreation", "getEnableSessionCreation", "Ljavax/net/ssl/SSLParameters;", "getSSLParameters", "()Ljavax/net/ssl/SSLParameters;", "params", "setSSLParameters", "(Ljavax/net/ssl/SSLParameters;)V", "Ljava/net/SocketAddress;", AdmissionOverviewConstants.ANALYTICS_ENDPOINT, "connect", "(Ljava/net/SocketAddress;)V", "", TrackStates.FAST_PASS_TIMEOUT_STEM, "(Ljava/net/SocketAddress;I)V", "bindpoint", "bind", "Ljava/net/InetAddress;", "getInetAddress", "()Ljava/net/InetAddress;", "getLocalAddress", "getPort", "()I", "getLocalPort", "getRemoteSocketAddress", "()Ljava/net/SocketAddress;", "getLocalSocketAddress", "Ljava/nio/channels/SocketChannel;", "getChannel", "()Ljava/nio/channels/SocketChannel;", "on", "setTcpNoDelay", "getTcpNoDelay", "linger", "setSoLinger", "(ZI)V", "getSoLinger", "data", "sendUrgentData", "(I)V", "setOOBInline", "getOOBInline", "setSoTimeout", "getSoTimeout", "size", "setSendBufferSize", "getSendBufferSize", "setReceiveBufferSize", "getReceiveBufferSize", "setKeepAlive", "getKeepAlive", "tc", "setTrafficClass", "getTrafficClass", "setReuseAddress", "getReuseAddress", "close", "shutdownInput", "shutdownOutput", "toString", "isConnected", "isBound", "isClosed", "isInputShutdown", "isOutputShutdown", "Ljavax/net/ssl/SSLSocket;", "Lkotlin/jvm/functions/Function0;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends SSLSocket {

    @NotNull
    private final SSLSocket delegate;

    @NotNull
    private final Function0<Boolean> isNetworkAvailable;

    public a(@NotNull SSLSocket sSLSocket, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(sSLSocket, "delegate");
        Intrinsics.checkNotNullParameter(function0, "isNetworkAvailable");
        this.delegate = sSLSocket;
        this.isNetworkAvailable = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() throws d {
        if (((Boolean) this.isNetworkAvailable.invoke()).booleanValue()) {
            return;
        }
        InetAddress inetAddress = this.delegate.getInetAddress();
        throw new d(inetAddress != null ? inetAddress.getHostName() : null, this.delegate.getPort());
    }

    @Override // javax.net.ssl.SSLSocket
    public void addHandshakeCompletedListener(@Nullable HandshakeCompletedListener listener) {
        this.delegate.addHandshakeCompletedListener(listener);
    }

    @Override // java.net.Socket
    public void bind(@Nullable SocketAddress bindpoint) throws IOException {
        this.delegate.bind(bindpoint);
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // java.net.Socket
    public void connect(@Nullable SocketAddress endpoint) throws IOException {
        this.delegate.connect(endpoint);
    }

    @Override // javax.net.ssl.SSLSocket
    @Nullable
    public String getApplicationProtocol() {
        return this.delegate.getApplicationProtocol();
    }

    @Override // java.net.Socket
    @Nullable
    public SocketChannel getChannel() {
        return this.delegate.getChannel();
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getEnableSessionCreation() {
        return this.delegate.getEnableSessionCreation();
    }

    @Override // javax.net.ssl.SSLSocket
    @NotNull
    public String[] getEnabledCipherSuites() {
        String[] enabledCipherSuites = this.delegate.getEnabledCipherSuites();
        Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "getEnabledCipherSuites(...)");
        return enabledCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocket
    @NotNull
    public String[] getEnabledProtocols() {
        String[] enabledProtocols = this.delegate.getEnabledProtocols();
        Intrinsics.checkNotNullExpressionValue(enabledProtocols, "getEnabledProtocols(...)");
        return enabledProtocols;
    }

    @Override // javax.net.ssl.SSLSocket
    @Nullable
    public String getHandshakeApplicationProtocol() {
        return this.delegate.getHandshakeApplicationProtocol();
    }

    @Override // javax.net.ssl.SSLSocket
    @Nullable
    public SSLSession getHandshakeSession() {
        return this.delegate.getHandshakeSession();
    }

    @Override // java.net.Socket
    @Nullable
    public InetAddress getInetAddress() {
        return this.delegate.getInetAddress();
    }

    @Override // java.net.Socket
    @NotNull
    public InputStream getInputStream() throws d {
        b();
        return new C0005a(this.delegate.getInputStream());
    }

    @Override // java.net.Socket
    public boolean getKeepAlive() {
        return this.delegate.getKeepAlive();
    }

    @Override // java.net.Socket
    @NotNull
    public InetAddress getLocalAddress() {
        InetAddress localAddress = this.delegate.getLocalAddress();
        Intrinsics.checkNotNullExpressionValue(localAddress, "getLocalAddress(...)");
        return localAddress;
    }

    @Override // java.net.Socket
    public int getLocalPort() {
        return this.delegate.getLocalPort();
    }

    @Override // java.net.Socket
    @Nullable
    public SocketAddress getLocalSocketAddress() {
        return this.delegate.getLocalSocketAddress();
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getNeedClientAuth() {
        return this.delegate.getNeedClientAuth();
    }

    @Override // java.net.Socket
    public boolean getOOBInline() {
        return this.delegate.getOOBInline();
    }

    @Override // java.net.Socket
    @NotNull
    public OutputStream getOutputStream() throws d {
        b();
        return new b(this.delegate.getOutputStream());
    }

    @Override // java.net.Socket
    public int getPort() {
        return this.delegate.getPort();
    }

    @Override // java.net.Socket
    public int getReceiveBufferSize() {
        return this.delegate.getReceiveBufferSize();
    }

    @Override // java.net.Socket
    @Nullable
    public SocketAddress getRemoteSocketAddress() {
        return this.delegate.getRemoteSocketAddress();
    }

    @Override // java.net.Socket
    public boolean getReuseAddress() {
        return this.delegate.getReuseAddress();
    }

    @Override // javax.net.ssl.SSLSocket
    @NotNull
    public SSLParameters getSSLParameters() {
        SSLParameters sSLParameters = this.delegate.getSSLParameters();
        Intrinsics.checkNotNullExpressionValue(sSLParameters, "getSSLParameters(...)");
        return sSLParameters;
    }

    @Override // java.net.Socket
    public int getSendBufferSize() {
        return this.delegate.getSendBufferSize();
    }

    @Override // javax.net.ssl.SSLSocket
    @NotNull
    public SSLSession getSession() {
        SSLSession session = this.delegate.getSession();
        Intrinsics.checkNotNullExpressionValue(session, "getSession(...)");
        return session;
    }

    @Override // java.net.Socket
    public int getSoLinger() {
        return this.delegate.getSoLinger();
    }

    @Override // java.net.Socket
    public int getSoTimeout() {
        return this.delegate.getSoTimeout();
    }

    @Override // javax.net.ssl.SSLSocket
    @NotNull
    public String[] getSupportedCipherSuites() {
        String[] supportedCipherSuites = this.delegate.getSupportedCipherSuites();
        Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "getSupportedCipherSuites(...)");
        return supportedCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocket
    @NotNull
    public String[] getSupportedProtocols() {
        String[] supportedProtocols = this.delegate.getSupportedProtocols();
        Intrinsics.checkNotNullExpressionValue(supportedProtocols, "getSupportedProtocols(...)");
        return supportedProtocols;
    }

    @Override // java.net.Socket
    public boolean getTcpNoDelay() {
        return this.delegate.getTcpNoDelay();
    }

    @Override // java.net.Socket
    public int getTrafficClass() {
        return this.delegate.getTrafficClass();
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getUseClientMode() {
        return this.delegate.getUseClientMode();
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getWantClientAuth() {
        return this.delegate.getWantClientAuth();
    }

    @Override // java.net.Socket
    public boolean isBound() {
        return this.delegate.isBound();
    }

    @Override // java.net.Socket
    public boolean isClosed() {
        return this.delegate.isClosed();
    }

    @Override // java.net.Socket
    public boolean isConnected() {
        return this.delegate.isConnected();
    }

    @Override // java.net.Socket
    public boolean isInputShutdown() {
        return this.delegate.isInputShutdown();
    }

    @Override // java.net.Socket
    public boolean isOutputShutdown() {
        return this.delegate.isOutputShutdown();
    }

    @Override // javax.net.ssl.SSLSocket
    public void removeHandshakeCompletedListener(@Nullable HandshakeCompletedListener listener) {
        this.delegate.removeHandshakeCompletedListener(listener);
    }

    @Override // java.net.Socket
    public void sendUrgentData(int data) throws IOException {
        this.delegate.sendUrgentData(data);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setEnableSessionCreation(boolean flag) {
        this.delegate.setEnableSessionCreation(flag);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setEnabledCipherSuites(@Nullable String[] suites) {
        this.delegate.setEnabledCipherSuites(suites);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setEnabledProtocols(@Nullable String[] protocols) {
        this.delegate.setEnabledProtocols(protocols);
    }

    @Override // java.net.Socket
    public void setKeepAlive(boolean on) throws SocketException {
        this.delegate.setKeepAlive(on);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setNeedClientAuth(boolean need) {
        this.delegate.setNeedClientAuth(need);
    }

    @Override // java.net.Socket
    public void setOOBInline(boolean on) throws SocketException {
        this.delegate.setOOBInline(on);
    }

    @Override // java.net.Socket
    public void setReceiveBufferSize(int size) throws SocketException {
        this.delegate.setReceiveBufferSize(size);
    }

    @Override // java.net.Socket
    public void setReuseAddress(boolean on) throws SocketException {
        this.delegate.setReuseAddress(on);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setSSLParameters(@Nullable SSLParameters params) {
        this.delegate.setSSLParameters(params);
    }

    @Override // java.net.Socket
    public void setSendBufferSize(int size) throws SocketException {
        this.delegate.setSendBufferSize(size);
    }

    @Override // java.net.Socket
    public void setSoLinger(boolean on, int linger) throws SocketException {
        this.delegate.setSoLinger(on, linger);
    }

    @Override // java.net.Socket
    public void setSoTimeout(int timeout) throws SocketException {
        this.delegate.setSoTimeout(timeout);
    }

    @Override // java.net.Socket
    public void setTcpNoDelay(boolean on) throws SocketException {
        this.delegate.setTcpNoDelay(on);
    }

    @Override // java.net.Socket
    public void setTrafficClass(int tc) throws SocketException {
        this.delegate.setTrafficClass(tc);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setUseClientMode(boolean mode) {
        this.delegate.setUseClientMode(mode);
    }

    @Override // javax.net.ssl.SSLSocket
    public void setWantClientAuth(boolean want) {
        this.delegate.setWantClientAuth(want);
    }

    @Override // java.net.Socket
    public void shutdownInput() throws IOException {
        this.delegate.shutdownInput();
    }

    @Override // java.net.Socket
    public void shutdownOutput() throws IOException {
        this.delegate.shutdownOutput();
    }

    @Override // javax.net.ssl.SSLSocket
    public void startHandshake() throws IOException {
        this.delegate.startHandshake();
    }

    @Override // javax.net.ssl.SSLSocket, java.net.Socket
    @NotNull
    public String toString() {
        return "BlockingSSLSocket[" + this.delegate + "]";
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.httpClient.socket.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/commons/httpClient/socket/a$a", "Ljava/io/FilterInputStream;", "", "read", "()I", "", "b", "off", "len", "([BII)I", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0005a extends FilterInputStream {
        C0005a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws d {
            a.this.b();
            return super.read();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] b, int off, int len) throws d {
            Intrinsics.checkNotNullParameter(b, "b");
            a.this.b();
            return super.read(b, off, len);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/commons/httpClient/socket/a$b", "Ljava/io/FilterOutputStream;", "", "b", "", "write", "(I)V", "", "off", "len", "([BII)V", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends FilterOutputStream {
        b(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int b) throws IOException {
            a.this.b();
            super.write(b);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] b, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(b, "b");
            a.this.b();
            super.write(b, off, len);
        }
    }

    @Override // java.net.Socket
    public void connect(@Nullable SocketAddress endpoint, int timeout) throws IOException {
        this.delegate.connect(endpoint, timeout);
    }
}
