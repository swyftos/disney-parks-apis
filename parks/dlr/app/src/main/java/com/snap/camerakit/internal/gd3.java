package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gd3 extends lv0 {
    public final hy4 b;
    public Socket c;
    public Socket d;
    public qo1 e;
    public qj0 f;
    public tl4 g;
    public t41 h;
    public lk0 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public gd3(jy3 jy3Var, hy4 hy4Var) {
        vc0.j(jy3Var, "connectionPool");
        vc0.j(hy4Var, "route");
        this.b = hy4Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = LongCompanionObject.MAX_VALUE;
    }

    public static void h(e11 e11Var, hy4 hy4Var, IOException iOException) {
        vc0.j(e11Var, "client");
        vc0.j(hy4Var, "failedRoute");
        vc0.j(iOException, "failure");
        if (hy4Var.b.type() != Proxy.Type.DIRECT) {
            wx2 wx2Var = hy4Var.a;
            wx2Var.g.connectFailed(wx2Var.h.f(), hy4Var.b.address(), iOException);
        }
        g85 g85Var = e11Var.z;
        synchronized (g85Var) {
            g85Var.a.add(hy4Var);
        }
    }

    @Override // com.snap.camerakit.internal.lv0
    public final void a(gb0 gb0Var) {
        gb0Var.d(ql2.REFUSED_STREAM, null);
    }

    @Override // com.snap.camerakit.internal.lv0
    public final synchronized void b(tl4 tl4Var, a46 a46Var) {
        try {
            vc0.j(tl4Var, "connection");
            vc0.j(a46Var, "settings");
            this.o = (a46Var.a & 16) != 0 ? a46Var.b[4] : IntCompanionObject.MAX_VALUE;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final es5 c(e11 e11Var, b94 b94Var) throws SocketException {
        vc0.j(e11Var, "client");
        Socket socket = this.d;
        vc0.d(socket);
        t41 t41Var = this.h;
        vc0.d(t41Var);
        lk0 lk0Var = this.i;
        vc0.d(lk0Var);
        tl4 tl4Var = this.g;
        if (tl4Var != null) {
            return new pv4(e11Var, this, b94Var, tl4Var);
        }
        socket.setSoTimeout(b94Var.g);
        mc3 mc3VarA = t41Var.a.a();
        long j = b94Var.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mc3VarA.c(j, timeUnit);
        lk0Var.a.a().c(b94Var.h, timeUnit);
        return new gf5(e11Var, this, t41Var, lk0Var);
    }

    public final synchronized void d() {
        this.m++;
    }

    public final void e(int i, int i2, int i3, z82 z82Var, di5 di5Var) throws IOException {
        ok2 ok2Var = new ok2();
        g43 g43Var = this.b.a.h;
        vc0.j(g43Var, "url");
        ok2Var.a = g43Var;
        ok2 ok2VarB = ok2Var.b("CONNECT", null);
        String strJ = bf3.j(this.b.a.h, true);
        vc0.j(strJ, "value");
        ok2VarB.c.c("Host", strJ);
        ok2VarB.c.c("Proxy-Connection", "Keep-Alive");
        ok2VarB.c.c("User-Agent", "okhttp/4.12.0");
        w43 w43VarC = ok2VarB.c();
        qo5 qo5Var = new qo5();
        vc0.j(qj0.HTTP_1_1, "protocol");
        qo5Var.c("Proxy-Authenticate", "OkHttp-Preemptive");
        qo5Var.a();
        this.b.a.f.getClass();
        g43 g43Var2 = w43VarC.a;
        g(i, i2, z82Var, di5Var);
        String str = "CONNECT " + bf3.j(g43Var2, true) + " HTTP/1.1";
        t41 t41Var = this.h;
        vc0.d(t41Var);
        lk0 lk0Var = this.i;
        vc0.d(lk0Var);
        gf5 gf5Var = new gf5(null, this, t41Var, lk0Var);
        mc3 mc3VarA = t41Var.a.a();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mc3VarA.c(j, timeUnit);
        lk0Var.a.a().c(i3, timeUnit);
        gf5Var.g(w43VarC.c, str);
        lk0Var.flush();
        ks ksVarA = gf5Var.a(false);
        vc0.d(ksVarA);
        ksVarA.a = w43VarC;
        z20 z20VarA = ksVarA.a();
        long jF = bf3.f(z20VarA);
        if (jF != -1) {
            ml4 ml4VarF = gf5Var.f(jF);
            bf3.r(ml4VarF, IntCompanionObject.MAX_VALUE, timeUnit);
            ml4VarF.close();
        }
        int i4 = z20VarA.d;
        if (i4 == 200) {
            if (!t41Var.b.J0() || !lk0Var.b.J0()) {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        } else {
            if (i4 == 407) {
                this.b.a.f.getClass();
                throw new IOException("Failed to authenticate with proxy");
            }
            throw new IOException("Unexpected response code for CONNECT: " + z20VarA.d);
        }
    }

    public final void f(int i, int i2, int i3, boolean z, z82 z82Var, di5 di5Var) throws Throwable {
        vc0.j(z82Var, "call");
        vc0.j(di5Var, "eventListener");
        if (this.f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.b.a.j;
        g83 g83Var = new g83(list);
        wx2 wx2Var = this.b.a;
        if (wx2Var.c == null) {
            if (!list.contains(fo2.f)) {
                throw new gi5(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.h.d;
            u21 u21Var = u21.a;
            if (!u21.a.h(str)) {
                throw new gi5(new UnknownServiceException(t74.a("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (wx2Var.i.contains(qj0.H2_PRIOR_KNOWLEDGE)) {
            throw new gi5(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        gi5 gi5Var = null;
        while (true) {
            try {
                hy4 hy4Var = this.b;
                if (hy4Var.a.c != null && hy4Var.b.type() == Proxy.Type.HTTP) {
                    e(i, i2, i3, z82Var, di5Var);
                    if (this.c != null) {
                        break;
                    } else {
                        break;
                    }
                }
                g(i, i2, z82Var, di5Var);
                i(g83Var, z82Var, di5Var);
                vc0.j(this.b.c, "inetSocketAddress");
                break;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    bf3.p(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    bf3.p(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                vc0.j(this.b.c, "inetSocketAddress");
                if (gi5Var == null) {
                    gi5Var = new gi5(e);
                } else {
                    lo4.a(gi5Var.a, e);
                    gi5Var.b = e;
                }
                if (!z) {
                    throw gi5Var;
                }
                g83Var.d = true;
                if (!g83Var.c) {
                    throw gi5Var;
                }
                if (e instanceof ProtocolException) {
                    throw gi5Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw gi5Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw gi5Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw gi5Var;
                }
                if (!(e instanceof SSLException)) {
                    throw gi5Var;
                }
            }
        }
        hy4 hy4Var2 = this.b;
        if (hy4Var2.a.c != null && hy4Var2.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new gi5(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void g(int i, int i2, z82 z82Var, di5 di5Var) throws IOException {
        Socket socketCreateSocket;
        hy4 hy4Var = this.b;
        Proxy proxy = hy4Var.b;
        wx2 wx2Var = hy4Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : xi2.a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = wx2Var.b.createSocket();
            vc0.d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.b.c;
        di5Var.getClass();
        vc0.j(z82Var, "call");
        vc0.j(inetSocketAddress, "inetSocketAddress");
        socketCreateSocket.setSoTimeout(i2);
        try {
            u21 u21Var = u21.a;
            u21.a.e(socketCreateSocket, this.b.c, i);
            try {
                this.h = new t41(f70.b(socketCreateSocket));
                this.i = new lk0(f70.a(socketCreateSocket));
            } catch (NullPointerException e) {
                if (vc0.f(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(g83 g83Var, z82 z82Var, di5 di5Var) throws Throwable {
        qj0 qj0VarA;
        wx2 wx2Var = this.b.a;
        if (wx2Var.c == null) {
            List list = wx2Var.i;
            qj0 qj0Var = qj0.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(qj0Var)) {
                this.d = this.c;
                this.f = qj0.HTTP_1_1;
                return;
            } else {
                this.d = this.c;
                this.f = qj0Var;
                m();
                return;
            }
        }
        di5Var.getClass();
        vc0.j(z82Var, "call");
        wx2 wx2Var2 = this.b.a;
        SSLSocketFactory sSLSocketFactory = wx2Var2.c;
        SSLSocket sSLSocket = null;
        String strJ = null;
        try {
            vc0.d(sSLSocketFactory);
            Socket socket = this.c;
            g43 g43Var = wx2Var2.h;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, g43Var.d, g43Var.e, true);
            vc0.g(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                fo2 fo2VarA = g83Var.a(sSLSocket2);
                if (fo2VarA.b) {
                    u21 u21Var = u21.a;
                    u21.a.g(sSLSocket2, wx2Var2.h.d, wx2Var2.i);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                vc0.i(session, "sslSocketSession");
                qo1 qo1VarA = j41.a(session);
                HostnameVerifier hostnameVerifier = wx2Var2.d;
                vc0.d(hostnameVerifier);
                if (hostnameVerifier.verify(wx2Var2.h.d, session)) {
                    er1 er1Var = wx2Var2.e;
                    vc0.d(er1Var);
                    this.e = new qo1(qo1VarA.a, qo1VarA.b, qo1VarA.c, new it2(er1Var, qo1VarA, wx2Var2));
                    vc0.j(wx2Var2.h.d, "hostname");
                    Iterator it = er1Var.a.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    if (fo2VarA.b) {
                        u21 u21Var2 = u21.a;
                        strJ = u21.a.j(sSLSocket2);
                    }
                    this.d = sSLSocket2;
                    this.h = new t41(f70.b(sSLSocket2));
                    this.i = new lk0(f70.a(sSLSocket2));
                    if (strJ != null) {
                        qj0.Companion.getClass();
                        qj0VarA = q90.a(strJ);
                    } else {
                        qj0VarA = qj0.HTTP_1_1;
                    }
                    this.f = qj0VarA;
                    u21 u21Var3 = u21.a;
                    u21.a.f(sSLSocket2);
                    if (this.f == qj0.HTTP_2) {
                        m();
                        return;
                    }
                    return;
                }
                List list2 = (List) qo1VarA.d.getValue();
                if (list2.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + wx2Var2.h.d + " not verified (no certificates)");
                }
                Object obj = list2.get(0);
                vc0.g(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(wx2Var2.h.d);
                sb.append(" not verified:\n              |    certificate: ");
                er1 er1Var2 = er1.c;
                StringBuilder sb2 = new StringBuilder("sha256/");
                yn3 yn3Var = yn3.d;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                vc0.i(encoded, "publicKey.encoded");
                sb2.append(si2.d(encoded).c("SHA-256").d());
                sb.append(sb2.toString());
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(wy4.j(f15.a(x509Certificate, 7), f15.a(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(zi4.a(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    u21 u21Var4 = u21.a;
                    u21.a.f(sSLSocket);
                }
                if (sSLSocket != null) {
                    bf3.p(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean j(wx2 wx2Var, List list) {
        qo1 qo1Var;
        if (bf3.f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.p.size() >= this.o || this.j || !this.b.a.a(wx2Var)) {
            return false;
        }
        if (vc0.f(wx2Var.h.d, this.b.a.h.d)) {
            return true;
        }
        if (this.g != null && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hy4 hy4Var = (hy4) it.next();
                Proxy.Type type = hy4Var.b.type();
                Proxy.Type type2 = Proxy.Type.DIRECT;
                if (type == type2 && this.b.b.type() == type2 && vc0.f(this.b.c, hy4Var.c)) {
                    if (wx2Var.d != f15.a) {
                        return false;
                    }
                    g43 g43Var = wx2Var.h;
                    if (bf3.f && !Thread.holdsLock(this)) {
                        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
                    }
                    g43 g43Var2 = this.b.a.h;
                    if (g43Var.e != g43Var2.e) {
                        break;
                    }
                    if (!vc0.f(g43Var.d, g43Var2.d)) {
                        if (!this.k && (qo1Var = this.e) != null) {
                            List list2 = (List) qo1Var.d.getValue();
                            if (!list2.isEmpty()) {
                                String str = g43Var.d;
                                Object obj = list2.get(0);
                                vc0.g(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                if (!f15.c(str, (X509Certificate) obj)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                            break;
                        }
                    }
                    try {
                        er1 er1Var = wx2Var.e;
                        vc0.d(er1Var);
                        String str2 = wx2Var.h.d;
                        qo1 qo1Var2 = this.e;
                        vc0.d(qo1Var2);
                        List list3 = (List) qo1Var2.d.getValue();
                        vc0.j(str2, "hostname");
                        vc0.j(list3, "peerCertificates");
                        Iterator it2 = er1Var.a.iterator();
                        if (!it2.hasNext()) {
                            return true;
                        }
                        it2.next().getClass();
                        throw new ClassCastException();
                    } catch (SSLPeerUnverifiedException unused) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k(boolean z) {
        long j;
        if (bf3.f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        vc0.d(socket);
        Socket socket2 = this.d;
        vc0.d(socket2);
        t41 t41Var = this.h;
        vc0.d(t41Var);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        tl4 tl4Var = this.g;
        if (tl4Var != null) {
            return tl4Var.u(jNanoTime);
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !t41Var.n();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final synchronized void l() {
        this.j = true;
    }

    public final void m() throws SocketException {
        Socket socket = this.d;
        vc0.d(socket);
        t41 t41Var = this.h;
        vc0.d(t41Var);
        lk0 lk0Var = this.i;
        vc0.d(lk0Var);
        socket.setSoTimeout(0);
        m72 m72Var = m72.h;
        za0 za0Var = new za0(m72Var);
        String str = this.b.a.h.d;
        vc0.j(str, "peerName");
        za0Var.b = socket;
        String str2 = bf3.g + ' ' + str;
        vc0.j(str2, "<set-?>");
        za0Var.c = str2;
        za0Var.d = t41Var;
        za0Var.e = lk0Var;
        za0Var.f = this;
        tl4 tl4Var = new tl4(za0Var);
        this.g = tl4Var;
        a46 a46Var = tl4.z;
        this.o = (a46Var.a & 16) != 0 ? a46Var.b[4] : IntCompanionObject.MAX_VALUE;
        el0 el0Var = tl4Var.w;
        synchronized (el0Var) {
            try {
                if (el0Var.d) {
                    throw new IOException("closed");
                }
                Logger logger = el0.f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(bf3.k(">> CONNECTION " + uf.a.i(), new Object[0]));
                }
                lk0 lk0Var2 = el0Var.a;
                yn3 yn3Var = uf.a;
                lk0Var2.getClass();
                vc0.j(yn3Var, "byteString");
                if (lk0Var2.c) {
                    throw new IllegalStateException("closed");
                }
                ox3 ox3Var = lk0Var2.b;
                byte[] bArr = yn3Var.a;
                ox3Var.W(bArr, 0, bArr.length);
                lk0Var2.n();
                el0Var.a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        tl4Var.w.n(tl4Var.p);
        int iA = tl4Var.p.a();
        if (iA != 65535) {
            tl4Var.w.d(0, iA - 65535);
        }
        m72Var.f().b(new c31(tl4Var.c, tl4Var.x), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.b.a.h.d);
        sb.append(':');
        sb.append(this.b.a.h.e);
        sb.append(", proxy=");
        sb.append(this.b.b);
        sb.append(" hostAddress=");
        sb.append(this.b.c);
        sb.append(" cipherSuite=");
        qo1 qo1Var = this.e;
        if (qo1Var == null || (obj = qo1Var.b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
