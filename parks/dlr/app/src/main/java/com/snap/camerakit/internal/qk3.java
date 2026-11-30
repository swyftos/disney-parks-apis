package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qk3 implements v91, i63, b64 {
    public static final Map P;
    public static final Logger Q;
    public final SocketFactory A;
    public final SSLSocketFactory B;
    public int C;
    public final LinkedList D;
    public final ny2 E;
    public e85 F;
    public boolean G;
    public long H;
    public long I;
    public final Runnable J;
    public final int K;
    public final fz5 L;
    public final q52 M;
    public final wv0 N;
    public final int O;
    public final InetSocketAddress a;
    public final String b;
    public final String c;
    public final Random d;
    public final zg2 e;
    public final int f;
    public final zm4 g;
    public au4 h;
    public qg3 i;
    public bs4 j;
    public final Object k;
    public final w61 l;
    public int m;
    public final HashMap n;
    public final Executor o;
    public final vx2 p;
    public final ScheduledExecutorService q;
    public final int r;
    public int s;
    public s93 t;
    public am1 u;
    public lg2 v;
    public boolean w;
    public kp5 x;
    public boolean y;
    public boolean z;

    static {
        EnumMap enumMap = new EnumMap(aw2.class);
        aw2 aw2Var = aw2.NO_ERROR;
        lg2 lg2Var = lg2.n;
        enumMap.put(aw2Var, lg2Var.e("No error: A GRPC status of OK should have been sent"));
        enumMap.put(aw2.PROTOCOL_ERROR, lg2Var.e("Protocol error"));
        enumMap.put(aw2.INTERNAL_ERROR, lg2Var.e("Internal error"));
        enumMap.put(aw2.FLOW_CONTROL_ERROR, lg2Var.e("Flow control error"));
        enumMap.put(aw2.STREAM_CLOSED, lg2Var.e("Stream closed"));
        enumMap.put(aw2.FRAME_TOO_LARGE, lg2Var.e("Frame too large"));
        enumMap.put(aw2.REFUSED_STREAM, lg2.o.e("Refused stream"));
        enumMap.put(aw2.CANCEL, lg2.f.e("Cancelled"));
        enumMap.put(aw2.COMPRESSION_ERROR, lg2Var.e("Compression error"));
        enumMap.put(aw2.CONNECT_ERROR, lg2Var.e("Connect error"));
        enumMap.put(aw2.ENHANCE_YOUR_CALM, lg2.l.e("Enhance your calm"));
        enumMap.put(aw2.INADEQUATE_SECURITY, lg2.j.e("Inadequate security"));
        P = Collections.unmodifiableMap(enumMap);
        Q = Logger.getLogger(qk3.class.getName());
    }

    public qk3(ow owVar, InetSocketAddress inetSocketAddress, String str, String str2, am1 am1Var, wv0 wv0Var, zl zlVar) {
        de1 de1Var = hi2.r;
        iq iqVar = new iq();
        this.d = new Random();
        Object obj = new Object();
        this.k = obj;
        this.n = new HashMap();
        this.C = 0;
        this.D = new LinkedList();
        this.M = new q52(this);
        this.O = 30000;
        this.a = (InetSocketAddress) gt0.a(inetSocketAddress, "address");
        this.b = str;
        this.r = owVar.h;
        this.f = owVar.l;
        this.o = (Executor) gt0.a(owVar.b, "executor");
        this.p = new vx2(owVar.b);
        this.q = (ScheduledExecutorService) gt0.a(owVar.d, "scheduledExecutorService");
        this.m = 3;
        this.A = SocketFactory.getDefault();
        this.B = owVar.f;
        this.E = (ny2) gt0.a(owVar.g, "connectionSpec");
        this.e = (zg2) gt0.a(de1Var, "stopwatchFactory");
        this.g = iqVar;
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-okhttp/1.66.0");
        this.c = sb.toString();
        this.N = wv0Var;
        this.J = zlVar;
        this.K = owVar.m;
        owVar.e.getClass();
        this.L = new fz5();
        this.l = w61.a(qk3.class, inetSocketAddress.toString());
        am1 am1Var2 = am1.b;
        if (!u11.c && am1Var2 == null) {
            throw new AssertionError();
        }
        ub1 ub1Var = ay5.b;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(ub1Var, am1Var);
        for (Map.Entry entry : am1Var2.a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((ub1) entry.getKey(), entry.getValue());
            }
        }
        this.u = new am1(identityHashMap);
        synchronized (obj) {
        }
    }

    public static String g(zk5 zk5Var) throws EOFException {
        ox3 ox3Var = new ox3();
        while (zk5Var.c2(1L, ox3Var) != -1) {
            if (ox3Var.Q(ox3Var.b - 1) == 10) {
                long jB = ox3Var.b((byte) 10, 0L, LongCompanionObject.MAX_VALUE);
                if (jB != -1) {
                    return og0.a(jB, ox3Var);
                }
                if (LongCompanionObject.MAX_VALUE < ox3Var.b && ox3Var.Q(9223372036854775806L) == 13 && ox3Var.Q(LongCompanionObject.MAX_VALUE) == 10) {
                    return og0.a(LongCompanionObject.MAX_VALUE, ox3Var);
                }
                ox3 ox3Var2 = new ox3();
                ox3Var.K(ox3Var2, 0L, Math.min(32, ox3Var.b));
                throw new EOFException("\\n not found: limit=" + Math.min(ox3Var.b, LongCompanionObject.MAX_VALUE) + " content=" + ox3Var2.j0(ox3Var2.b).i() + (char) 8230);
            }
        }
        throw new EOFException("\\n not found: " + ox3Var.j0(ox3Var.b).i());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a6 A[Catch: IOException -> 0x008c, TryCatch #3 {IOException -> 0x008c, blocks: (B:10:0x002f, B:12:0x007d, B:14:0x0083, B:22:0x0094, B:24:0x00a6, B:30:0x00b3, B:27:0x00ac, B:28:0x00af, B:17:0x0089, B:20:0x0090, B:31:0x00bf, B:32:0x00cd, B:35:0x00da, B:39:0x00e4, B:41:0x00e8, B:47:0x011b, B:48:0x0155, B:45:0x00f7, B:42:0x00ed), top: B:59:0x002f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac A[Catch: IOException -> 0x008c, TryCatch #3 {IOException -> 0x008c, blocks: (B:10:0x002f, B:12:0x007d, B:14:0x0083, B:22:0x0094, B:24:0x00a6, B:30:0x00b3, B:27:0x00ac, B:28:0x00af, B:17:0x0089, B:20:0x0090, B:31:0x00bf, B:32:0x00cd, B:35:0x00da, B:39:0x00e4, B:41:0x00e8, B:47:0x011b, B:48:0x0155, B:45:0x00f7, B:42:0x00ed), top: B:59:0x002f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00af A[Catch: IOException -> 0x008c, TryCatch #3 {IOException -> 0x008c, blocks: (B:10:0x002f, B:12:0x007d, B:14:0x0083, B:22:0x0094, B:24:0x00a6, B:30:0x00b3, B:27:0x00ac, B:28:0x00af, B:17:0x0089, B:20:0x0090, B:31:0x00bf, B:32:0x00cd, B:35:0x00da, B:39:0x00e4, B:41:0x00e8, B:47:0x011b, B:48:0x0155, B:45:0x00f7, B:42:0x00ed), top: B:59:0x002f, inners: #0 }] */
    public static Socket h(qk3 qk3Var, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws yq2 {
        String str3;
        f5 f5Var;
        int i;
        String str4;
        String[] strArr;
        qk3Var.getClass();
        Socket socket = null;
        try {
            Socket socketCreateSocket = inetSocketAddress2.getAddress() != null ? qk3Var.A.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : qk3Var.A.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(qk3Var.O);
                zk5 zk5VarB = f70.b(socketCreateSocket);
                lk0 lk0Var = new lk0(f70.a(socketCreateSocket));
                ye3 ye3VarF = qk3Var.f(inetSocketAddress, str, str2);
                je3 je3Var = ye3VarF.a;
                Locale locale = Locale.US;
                ((lk0) lk0Var.a("CONNECT " + je3Var.a + ":" + je3Var.b + " HTTP/1.1")).a("\r\n");
                int length = ye3VarF.b.a.length / 2;
                for (int i2 = 0; i2 < length; i2++) {
                    f5 f5Var2 = ye3VarF.b;
                    int i3 = i2 * 2;
                    if (i3 >= 0) {
                        String[] strArr2 = f5Var2.a;
                        if (i3 < strArr2.length) {
                            str3 = strArr2[i3];
                        }
                        ok4 ok4VarA = ((lk0) lk0Var.a(str3)).a(": ");
                        f5Var = ye3VarF.b;
                        i = i3 + 1;
                        if (i >= 0) {
                            strArr = f5Var.a;
                            if (i >= strArr.length) {
                                str4 = strArr[i];
                            }
                            ((lk0) ok4VarA).a(str4).a("\r\n");
                        } else {
                            f5Var.getClass();
                        }
                        str4 = null;
                        ((lk0) ok4VarA).a(str4).a("\r\n");
                    } else {
                        f5Var2.getClass();
                    }
                    str3 = null;
                    ok4 ok4VarA2 = ((lk0) lk0Var.a(str3)).a(": ");
                    f5Var = ye3VarF.b;
                    i = i3 + 1;
                    if (i >= 0) {
                        strArr = f5Var.a;
                        if (i >= strArr.length) {
                            str4 = strArr[i];
                        }
                        ((lk0) ok4VarA2).a(str4).a("\r\n");
                    } else {
                        f5Var.getClass();
                    }
                    str4 = null;
                    ((lk0) ok4VarA2).a(str4).a("\r\n");
                }
                lk0Var.a("\r\n");
                lk0Var.flush();
                ul3 ul3VarA = ul3.a(g(zk5VarB));
                while (!g(zk5VarB).equals(Utils.Str.EMPTY_STRING)) {
                }
                int i4 = ul3VarA.b;
                if (i4 >= 200 && i4 < 300) {
                    socketCreateSocket.setSoTimeout(0);
                    return socketCreateSocket;
                }
                ox3 ox3Var = new ox3();
                try {
                    socketCreateSocket.shutdownOutput();
                    zk5VarB.c2(1024L, ox3Var);
                } catch (IOException e) {
                    String str5 = "Unable to read body: " + e.toString();
                    vc0.j(str5, "string");
                    ox3Var.u(str5, 0, str5.length());
                }
                try {
                    socketCreateSocket.close();
                } catch (IOException unused) {
                }
                Locale locale2 = Locale.US;
                throw new yq2(lg2.o.e("Response returned from proxy was not successful (expected 2xx, got " + ul3VarA.b + Constants.SINGLE_SPACE + ul3VarA.c + "). Response body:\n" + ox3Var.w(ox3Var.b, hn0.a)));
            } catch (IOException e2) {
                e = e2;
                socket = socketCreateSocket;
                if (socket != null) {
                    hi2.e(socket);
                }
                throw new yq2(lg2.o.e("Failed trying to connect with proxy").b(e));
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    @Override // com.snap.camerakit.internal.b45
    public final Runnable a(au4 au4Var) {
        this.h = au4Var;
        if (this.G) {
            e85 e85Var = new e85(new go4(this), this.q, this.H, this.I);
            this.F = e85Var;
            e85Var.c();
        }
        ah4 ah4Var = new ah4(this.p, this);
        zm4 zm4Var = this.g;
        lk0 lk0Var = new lk0(ah4Var);
        ((iq) zm4Var).getClass();
        xt3 xt3Var = new xt3(ah4Var, new s5(lk0Var));
        synchronized (this.k) {
            qg3 qg3Var = new qg3(this, xt3Var);
            this.i = qg3Var;
            this.j = new bs4(this, qg3Var);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.p.execute(new mp2(this, countDownLatch, ah4Var));
        try {
            t();
            countDownLatch.countDown();
            this.p.execute(new uz2(this));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.b45
    public final void b(lg2 lg2Var) {
        d(lg2Var);
        synchronized (this.k) {
            try {
                Iterator it = this.n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((fv1) entry.getValue()).l.d(lg2Var, ug3.PROCESSED, false, new jg1());
                    k((fv1) entry.getValue());
                }
                for (fv1 fv1Var : this.D) {
                    fv1Var.l.d(lg2Var, ug3.MISCARRIED, true, new jg1());
                    k(fv1Var);
                }
                this.D.clear();
                v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.oy4
    public final n63 c(rp3 rp3Var, jg1 jg1Var, v41 v41Var, d24[] d24VarArr) {
        fv1 fv1Var;
        gt0.a(rp3Var, "method");
        gt0.a(jg1Var, "headers");
        hc1 hc1Var = new hc1(d24VarArr);
        for (d24 d24Var : d24VarArr) {
            d24Var.getClass();
        }
        synchronized (this.k) {
            fv1Var = new fv1(rp3Var, jg1Var, this.i, this, this.j, this.k, this.r, this.f, this.b, this.c, hc1Var, this.L, v41Var);
        }
        return fv1Var;
    }

    @Override // com.snap.camerakit.internal.b45
    public final void d(lg2 lg2Var) {
        synchronized (this.k) {
            try {
                if (this.v != null) {
                    return;
                }
                this.v = lg2Var;
                this.h.d(lg2Var);
                v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final fv1 e(int i) {
        fv1 fv1Var;
        synchronized (this.k) {
            fv1Var = (fv1) this.n.get(Integer.valueOf(i));
        }
        return fv1Var;
    }

    public final ye3 f(InetSocketAddress inetSocketAddress, String str, String str2) throws EOFException {
        yj2 yj2Var = new yj2();
        yj2Var.a = Constants.HTTPS_SCHEME;
        yj2 yj2VarA = yj2Var.a(inetSocketAddress.getHostName());
        int port = inetSocketAddress.getPort();
        if (port <= 0 || port > 65535) {
            throw new IllegalArgumentException(ue5.a(port, "unexpected port: "));
        }
        yj2VarA.c = port;
        if (yj2VarA.a == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (yj2VarA.b == null) {
            throw new IllegalStateException("host == null");
        }
        je3 je3Var = new je3(yj2VarA);
        yu2 yu2Var = new yu2();
        yu2Var.a = je3Var;
        yu2Var.b.a("Host", je3Var.a + ":" + je3Var.b);
        yu2Var.b.a("User-Agent", this.c);
        if (str != null && str2 != null) {
            try {
                byte[] bytes = (str + ":" + str2).getBytes("ISO-8859-1");
                yn3 yn3Var = yn3.d;
                yu2Var.b.a("Proxy-Authorization", "Basic " + si2.b(bytes).d());
            } catch (UnsupportedEncodingException unused) {
                throw new AssertionError();
            }
        }
        if (yu2Var.a != null) {
            return new ye3(yu2Var);
        }
        throw new IllegalStateException("url == null");
    }

    public final void i(int i, lg2 lg2Var, ug3 ug3Var, boolean z, aw2 aw2Var, jg1 jg1Var) {
        synchronized (this.k) {
            try {
                fv1 fv1Var = (fv1) this.n.remove(Integer.valueOf(i));
                if (fv1Var != null) {
                    if (aw2Var != null) {
                        this.i.Y1(i, aw2.CANCEL);
                    }
                    if (lg2Var != null) {
                        kl1 kl1Var = fv1Var.l;
                        if (jg1Var == null) {
                            jg1Var = new jg1();
                        }
                        kl1Var.d(lg2Var, ug3Var, z, jg1Var);
                    }
                    if (!u()) {
                        v();
                    }
                    k(fv1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(int i, aw2 aw2Var, lg2 lg2Var) {
        synchronized (this.k) {
            try {
                if (this.v == null) {
                    this.v = lg2Var;
                    this.h.d(lg2Var);
                }
                if (aw2Var != null && !this.w) {
                    this.w = true;
                    this.i.L0(aw2Var, new byte[0]);
                }
                Iterator it = this.n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i) {
                        it.remove();
                        ((fv1) entry.getValue()).l.d(lg2Var, ug3.REFUSED, false, new jg1());
                        k((fv1) entry.getValue());
                    }
                }
                for (fv1 fv1Var : this.D) {
                    fv1Var.l.d(lg2Var, ug3.MISCARRIED, true, new jg1());
                    k(fv1Var);
                }
                this.D.clear();
                v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(fv1 fv1Var) {
        if (this.z && this.D.isEmpty() && this.n.isEmpty()) {
            this.z = false;
            e85 e85Var = this.F;
            if (e85Var != null) {
                synchronized (e85Var) {
                    try {
                        fy4 fy4Var = e85Var.d;
                        if (fy4Var == fy4.PING_SCHEDULED || fy4Var == fy4.PING_DELAYED) {
                            e85Var.d = fy4.IDLE;
                        }
                        if (e85Var.d == fy4.PING_SENT) {
                            e85Var.d = fy4.IDLE_AND_PING_SENT;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (fv1Var.c) {
            this.M.b(fv1Var, false);
        }
    }

    public final void l(zb4 zb4Var, wc0 wc0Var) {
        long jNextLong;
        kp5 kp5Var;
        boolean z;
        synchronized (this.k) {
            try {
                if (this.i == null) {
                    throw new IllegalStateException();
                }
                if (this.y) {
                    yq2 yq2VarS = s();
                    Logger logger = kp5.g;
                    try {
                        wc0Var.execute(new nf5(zb4Var, yq2VarS));
                    } catch (Throwable th) {
                        kp5.g.log(Level.SEVERE, "Failed to execute PingCallback", th);
                    }
                    return;
                }
                kp5 kp5Var2 = this.x;
                if (kp5Var2 != null) {
                    jNextLong = 0;
                    kp5Var = kp5Var2;
                    z = false;
                } else {
                    jNextLong = this.d.nextLong();
                    si4 si4Var = (si4) this.e.get();
                    si4Var.b();
                    kp5Var = new kp5(jNextLong, si4Var);
                    this.x = kp5Var;
                    this.L.getClass();
                    z = true;
                }
                if (z) {
                    this.i.b1((int) (jNextLong >>> 32), (int) jNextLong, false);
                }
                kp5Var.c(zb4Var, wc0Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void m(Exception exc) {
        j(0, aw2.INTERNAL_ERROR, lg2.o.b(exc));
    }

    public final void n(fv1 fv1Var) {
        gt0.f("StreamId already assigned", fv1Var.l.K == -1);
        this.n.put(Integer.valueOf(this.m), fv1Var);
        if (!this.z) {
            this.z = true;
            e85 e85Var = this.F;
            if (e85Var != null) {
                e85Var.b();
            }
        }
        if (fv1Var.c) {
            this.M.b(fv1Var, true);
        }
        kl1 kl1Var = fv1Var.l;
        int i = this.m;
        if (!(kl1Var.K == -1)) {
            throw new IllegalStateException(yv3.a("the stream has been started with id %s", Integer.valueOf(i)));
        }
        kl1Var.K = i;
        bs4 bs4Var = kl1Var.F;
        kl1Var.J = new av3(bs4Var, i, bs4Var.c, kl1Var);
        kl1 kl1Var2 = kl1Var.L.l;
        if (kl1Var2.k == null) {
            throw new IllegalStateException();
        }
        synchronized (kl1Var2.b) {
            gt0.f("Already allocated", !kl1Var2.f);
            kl1Var2.f = true;
        }
        kl1Var2.g();
        fz5 fz5Var = kl1Var2.c;
        fz5Var.getClass();
        fz5Var.a.getClass();
        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (kl1Var.H) {
            kl1Var.E.B(kl1Var.L.o, kl1Var.K, kl1Var.x);
            for (d24 d24Var : kl1Var.L.j.a) {
                d24Var.getClass();
            }
            kl1Var.x = null;
            ox3 ox3Var = kl1Var.y;
            if (ox3Var.b > 0) {
                kl1Var.F.b(kl1Var.z, kl1Var.J, ox3Var, kl1Var.A);
            }
            kl1Var.H = false;
        }
        xe3 xe3Var = fv1Var.h.a;
        if ((xe3Var != xe3.UNARY && xe3Var != xe3.SERVER_STREAMING) || fv1Var.o) {
            this.i.flush();
        }
        int i2 = this.m;
        if (i2 < 2147483645) {
            this.m = i2 + 2;
        } else {
            this.m = IntCompanionObject.MAX_VALUE;
            j(IntCompanionObject.MAX_VALUE, aw2.NO_ERROR, lg2.o.e("Stream ids exhausted"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000c  */
    public final boolean o(int i) {
        boolean z;
        synchronized (this.k) {
            if (i < this.m) {
                z = true;
                if ((i & 1) != 1) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }

    public final av3[] p() {
        av3[] av3VarArr;
        synchronized (this.k) {
            try {
                av3VarArr = new av3[this.n.size()];
                Iterator it = this.n.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    av3VarArr[i] = ((fv1) it.next()).l.p();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return av3VarArr;
    }

    public final String q() {
        URI uriD = hi2.d(this.b);
        return uriD.getHost() != null ? uriD.getHost() : this.b;
    }

    public final int r() {
        URI uriD = hi2.d(this.b);
        return uriD.getPort() != -1 ? uriD.getPort() : this.a.getPort();
    }

    public final yq2 s() {
        synchronized (this.k) {
            try {
                lg2 lg2Var = this.v;
                if (lg2Var != null) {
                    return new yq2(lg2Var);
                }
                return new yq2(lg2.o.e("Connection closed"));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        synchronized (this.k) {
            try {
                this.i.j();
                v0 v0Var = new v0();
                v0Var.a(7, this.f);
                this.i.j1(v0Var);
                int i = this.f;
                if (i > 65535) {
                    this.i.d(0, i - 65535);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        return new lx0(qk3.class.getSimpleName()).a(String.valueOf(this.l.c), "logId").a(this.a, "address").toString();
    }

    public final boolean u() {
        boolean z = false;
        while (!this.D.isEmpty() && this.n.size() < this.C) {
            n((fv1) this.D.poll());
            z = true;
        }
        return z;
    }

    public final void v() {
        if (this.v == null || !this.n.isEmpty() || !this.D.isEmpty() || this.y) {
            return;
        }
        this.y = true;
        e85 e85Var = this.F;
        if (e85Var != null) {
            synchronized (e85Var) {
                try {
                    fy4 fy4Var = e85Var.d;
                    fy4 fy4Var2 = fy4.DISCONNECTED;
                    if (fy4Var != fy4Var2) {
                        e85Var.d = fy4Var2;
                        ScheduledFuture scheduledFuture = e85Var.e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledFuture scheduledFuture2 = e85Var.f;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            e85Var.f = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        kp5 kp5Var = this.x;
        if (kp5Var != null) {
            kp5Var.b(s());
            this.x = null;
        }
        if (!this.w) {
            this.w = true;
            this.i.L0(aw2.NO_ERROR, new byte[0]);
        }
        this.i.close();
    }

    @Override // com.snap.camerakit.internal.v91
    public final am1 b() {
        return this.u;
    }

    @Override // com.snap.camerakit.internal.dx0
    public final w61 a() {
        return this.l;
    }
}
