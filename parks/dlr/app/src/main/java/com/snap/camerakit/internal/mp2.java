package com.snap.camerakit.internal;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.CountDownLatch;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mp2 implements Runnable {
    public final /* synthetic */ CountDownLatch a;
    public final /* synthetic */ ah4 b;
    public final /* synthetic */ qk3 c;

    public mp2(qk3 qk3Var, CountDownLatch countDownLatch, ah4 ah4Var) {
        this.c = qk3Var;
        this.a = countDownLatch;
        this.b = ah4Var;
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
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        t41 t41Var;
        Socket socketH;
        SSLSession session;
        Socket socket;
        try {
            this.a.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        t41 t41Var2 = new t41(new hf2());
        try {
            try {
                qk3 qk3Var = this.c;
                wv0 wv0Var = qk3Var.N;
                if (wv0Var == null) {
                    socketH = qk3Var.A.createSocket(qk3Var.a.getAddress(), this.c.a.getPort());
                } else {
                    SocketAddress socketAddress = wv0Var.a;
                    if (!(socketAddress instanceof InetSocketAddress)) {
                        throw new yq2(lg2.n.e("Unsupported SocketAddress implementation " + this.c.N.a.getClass()));
                    }
                    socketH = qk3.h(qk3Var, wv0Var.b, (InetSocketAddress) socketAddress, wv0Var.c, wv0Var.d);
                }
                qk3 qk3Var2 = this.c;
                SSLSocketFactory sSLSocketFactory = qk3Var2.B;
                if (sSLSocketFactory != null) {
                    SSLSocket sSLSocketA = vb.a(sSLSocketFactory, socketH, qk3Var2.q(), this.c.r(), this.c.E);
                    session = sSLSocketA.getSession();
                    socket = sSLSocketA;
                } else {
                    session = null;
                    socket = socketH;
                }
                socket.setTcpNoDelay(true);
                t41Var = new t41(f70.b(socket));
                try {
                    this.b.b(f70.a(socket), socket);
                    qk3 qk3Var3 = this.c;
                    am1 am1Var = qk3Var3.u;
                    am1Var.getClass();
                    qk3Var3.u = new u11(am1Var).a(vn5.a, socket.getRemoteSocketAddress()).a(vn5.b, socket.getLocalSocketAddress()).a(vn5.c, session).a(ay5.a, session == null ? z81.NONE : z81.PRIVACY_AND_INTEGRITY).b();
                    qk3 qk3Var4 = this.c;
                    ((iq) qk3Var4.g).getClass();
                    qk3Var4.t = new s93(qk3Var4, new b96(t41Var));
                    synchronized (this.c.k) {
                        try {
                            this.c.getClass();
                            if (session != null) {
                                qk3 qk3Var5 = this.c;
                                new l7(session);
                                qk3Var5.getClass();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (yq2 e) {
                    e = e;
                    t41Var2 = t41Var;
                    this.c.j(0, aw2.INTERNAL_ERROR, e.a);
                    qk3 qk3Var6 = this.c;
                    ((iq) qk3Var6.g).getClass();
                    qk3Var6.t = new s93(qk3Var6, new b96(t41Var2));
                } catch (Exception e2) {
                    e = e2;
                    t41Var2 = t41Var;
                    this.c.m(e);
                    qk3 qk3Var7 = this.c;
                    ((iq) qk3Var7.g).getClass();
                    qk3Var7.t = new s93(qk3Var7, new b96(t41Var2));
                } catch (Throwable th2) {
                    th = th2;
                    qk3 qk3Var8 = this.c;
                    ((iq) qk3Var8.g).getClass();
                    qk3Var8.t = new s93(qk3Var8, new b96(t41Var));
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                t41Var = t41Var2;
            }
        } catch (yq2 e3) {
            e = e3;
        } catch (Exception e4) {
            e = e4;
        }
    }
}
