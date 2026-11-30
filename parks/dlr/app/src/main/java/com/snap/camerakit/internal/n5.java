package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n5 implements q16 {
    public static final List w;
    public final ml5 a;
    public final Random b;
    public final long c;
    public jb6 d;
    public final long e;
    public final String f;
    public z82 g;
    public bf5 h;
    public on0 i;
    public z53 j;
    public final dd1 k;
    public String l;
    public f33 m;
    public final ArrayDeque n;
    public final ArrayDeque o;
    public long p;
    public boolean q;
    public int r;
    public String s;
    public boolean t;
    public int u;
    public boolean v;

    static {
        List listSingletonList = Collections.singletonList(qj0.HTTP_1_1);
        vc0.i(listSingletonList, "singletonList(element)");
        w = listSingletonList;
    }

    public n5(m72 m72Var, w43 w43Var, ml5 ml5Var, Random random, long j, long j2) {
        vc0.j(m72Var, "taskRunner");
        this.a = ml5Var;
        this.b = random;
        this.c = j;
        this.d = null;
        this.e = j2;
        this.k = m72Var.f();
        this.n = new ArrayDeque();
        this.o = new ArrayDeque();
        this.r = -1;
        if (!HybridContentServer.WebRequestMethodType.GET.equals(w43Var.b)) {
            throw new IllegalArgumentException(("Request must be GET: " + w43Var.b).toString());
        }
        yn3 yn3Var = yn3.d;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f = si2.d(bArr).d();
    }

    public final void a() throws IOException {
        Consumer consumer;
        while (this.r == -1) {
            on0 on0Var = this.i;
            vc0.d(on0Var);
            on0Var.n();
            if (on0Var.i) {
                on0Var.b();
            } else {
                int i = on0Var.f;
                if (i != 1 && i != 2) {
                    byte[] bArr = bf3.a;
                    String hexString = Integer.toHexString(i);
                    vc0.i(hexString, "toHexString(this)");
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (true) {
                    if (!on0Var.e) {
                        long j = on0Var.g;
                        if (j > 0) {
                            on0Var.a.q(j, on0Var.l);
                        }
                        if (on0Var.h) {
                            if (on0Var.j) {
                                qm4 qm4Var = on0Var.m;
                                if (qm4Var == null) {
                                    qm4Var = new qm4(on0Var.d);
                                    on0Var.m = qm4Var;
                                }
                                ox3 ox3Var = on0Var.l;
                                if (qm4Var.b.b != 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (qm4Var.a) {
                                    qm4Var.c.reset();
                                }
                                qm4Var.b.O(ox3Var);
                                qm4Var.b.p0(65535);
                                long bytesRead = qm4Var.c.getBytesRead() + qm4Var.b.b;
                                do {
                                    qm4Var.d.b(LongCompanionObject.MAX_VALUE, ox3Var);
                                } while (qm4Var.c.getBytesRead() < bytesRead);
                            }
                            if (i != 1) {
                                n5 n5Var = on0Var.b;
                                ox3 ox3Var2 = on0Var.l;
                                yn3 yn3VarJ0 = ox3Var2.j0(ox3Var2.b);
                                vc0.j(yn3VarJ0, "bytes");
                                ew2 ew2VarA = n5Var.a.a(n5Var);
                                if (ew2VarA != null && (consumer = ew2VarA.d) != null) {
                                    consumer.accept(new fi(ew2VarA.b, 1, "WebSocket Message", bi.a, yn3VarJ0.l(), "application/octet-stream"));
                                    break;
                                }
                                break;
                            }
                            n5 n5Var2 = on0Var.b;
                            ox3 ox3Var3 = on0Var.l;
                            n5Var2.a.c(n5Var2, ox3Var3.w(ox3Var3.b, hn0.a));
                            break;
                        }
                        while (!on0Var.e) {
                            on0Var.n();
                            if (!on0Var.i) {
                                break;
                            } else {
                                on0Var.b();
                            }
                        }
                        if (on0Var.f != 0) {
                            int i2 = on0Var.f;
                            byte[] bArr2 = bf3.a;
                            String hexString2 = Integer.toHexString(i2);
                            vc0.i(hexString2, "toHexString(this)");
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    } else {
                        throw new IOException("closed");
                    }
                }
            }
        }
    }

    public final void b(int i, String str) {
        String str2;
        synchronized (this) {
            yn3 yn3Var = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    byte[] bytes = str.getBytes(hn0.a);
                    vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
                    yn3Var = new yn3(bytes);
                    yn3Var.c = str;
                    if (bytes.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.t && !this.q) {
                    this.q = true;
                    this.o.add(new dv4(i, yn3Var));
                    h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(z20 z20Var, ki5 ki5Var) throws ProtocolException {
        if (z20Var.d != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(z20Var.d);
            sb.append(' ');
            throw new ProtocolException(vd5.a(sb, z20Var.c, '\''));
        }
        String strA = z20.a(z20Var, "Connection");
        if (!"Upgrade".equalsIgnoreCase(strA)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strA + '\'');
        }
        String strA2 = z20.a(z20Var, "Upgrade");
        if (!"websocket".equalsIgnoreCase(strA2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strA2 + '\'');
        }
        String strA3 = z20.a(z20Var, "Sec-WebSocket-Accept");
        yn3 yn3Var = yn3.d;
        String strD = si2.c(this.f + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c("SHA-1").d();
        if (vc0.f(strD, strA3)) {
            if (ki5Var == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strD + "' but was '" + strA3 + '\'');
    }

    public final synchronized void d(yn3 yn3Var) {
        try {
            vc0.j(yn3Var, "payload");
            if (!this.t && (!this.q || !this.o.isEmpty())) {
                this.n.add(yn3Var);
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void e(Exception exc, z20 z20Var) {
        Consumer consumer;
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            f33 f33Var = this.m;
            this.m = null;
            on0 on0Var = this.i;
            this.i = null;
            z53 z53Var = this.j;
            this.j = null;
            this.k.e();
            try {
                ew2 ew2VarA = this.a.a(this);
                if (ew2VarA != null && (consumer = ew2VarA.d) != null) {
                    consumer.accept(new fi(ew2VarA.b, 2, "WebSocket Error", bi.a, x84.a, "application/json"));
                }
            } finally {
                if (f33Var != null) {
                    bf3.o(f33Var);
                }
                if (on0Var != null) {
                    bf3.o(on0Var);
                }
                if (z53Var != null) {
                    bf3.o(z53Var);
                }
            }
        }
    }

    public final void f(String str, f33 f33Var) {
        vc0.j(str, "name");
        jb6 jb6Var = this.d;
        vc0.d(jb6Var);
        synchronized (this) {
            try {
                this.l = str;
                this.m = f33Var;
                this.j = new z53(f33Var.b, this.b, jb6Var.a, jb6Var.c, this.e);
                this.h = new bf5(this);
                long j = this.c;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.k.b(new ez5(str.concat(" ping"), this, nanos), nanos);
                }
                if (!this.o.isEmpty()) {
                    h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = new on0(f33Var.a, this, jb6Var.a, jb6Var.e);
    }

    public final synchronized boolean g(int i, yn3 yn3Var) {
        if (!this.t && !this.q) {
            long j = this.p;
            byte[] bArr = yn3Var.a;
            if (((long) bArr.length) + j > 16777216) {
                b(Constants.LOGIN_CALLED_FOR_RESULT, null);
                return false;
            }
            this.p = j + ((long) bArr.length);
            this.o.add(new e55(i, yn3Var));
            h();
            return true;
        }
        return false;
    }

    public final void h() {
        if (!bf3.f || Thread.holdsLock(this)) {
            bf5 bf5Var = this.h;
            if (bf5Var != null) {
                this.k.b(bf5Var, 0L);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public final void i(int i, String str) {
        f33 f33Var;
        on0 on0Var;
        z53 z53Var;
        if (i == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            if (this.r != -1) {
                throw new IllegalStateException("already closed");
            }
            this.r = i;
            this.s = str;
            f33Var = null;
            if (this.q && this.o.isEmpty()) {
                f33 f33Var2 = this.m;
                this.m = null;
                on0Var = this.i;
                this.i = null;
                z53Var = this.j;
                this.j = null;
                this.k.e();
                f33Var = f33Var2;
            } else {
                on0Var = null;
                z53Var = null;
            }
        }
        try {
            this.a.j(this, i, str);
            if (f33Var != null) {
                this.a.b(this, i, str);
            }
        } finally {
            if (f33Var != null) {
                bf3.o(f33Var);
            }
            if (on0Var != null) {
                bf3.o(on0Var);
            }
            if (z53Var != null) {
                bf3.o(z53Var);
            }
        }
    }

    public final boolean j() {
        String str;
        on0 on0Var;
        z53 z53Var;
        int i;
        f33 f33Var;
        synchronized (this) {
            try {
                if (this.t) {
                    return false;
                }
                z53 z53Var2 = this.j;
                Object objPoll = this.n.poll();
                Object obj = null;
                if (objPoll == null) {
                    Object objPoll2 = this.o.poll();
                    if (objPoll2 instanceof dv4) {
                        i = this.r;
                        str = this.s;
                        if (i != -1) {
                            f33Var = this.m;
                            this.m = null;
                            on0Var = this.i;
                            this.i = null;
                            z53Var = this.j;
                            this.j = null;
                            this.k.e();
                        } else {
                            this.k.b(new w86(this, this.l + " cancel"), TimeUnit.MILLISECONDS.toNanos(60000L));
                            f33Var = null;
                            on0Var = null;
                            z53Var = null;
                        }
                    } else {
                        if (objPoll2 == null) {
                            return false;
                        }
                        str = null;
                        on0Var = null;
                        z53Var = null;
                        i = -1;
                        f33Var = null;
                    }
                    obj = objPoll2;
                } else {
                    str = null;
                    on0Var = null;
                    z53Var = null;
                    i = -1;
                    f33Var = null;
                }
                try {
                    if (objPoll != null) {
                        vc0.d(z53Var2);
                        z53Var2.b(10, (yn3) objPoll);
                    } else if (obj instanceof e55) {
                        e55 e55Var = (e55) obj;
                        vc0.d(z53Var2);
                        z53Var2.c(e55Var.a, e55Var.b);
                        synchronized (this) {
                            this.p -= (long) e55Var.b.a.length;
                        }
                    } else {
                        if (!(obj instanceof dv4)) {
                            throw new AssertionError();
                        }
                        dv4 dv4Var = (dv4) obj;
                        vc0.d(z53Var2);
                        z53Var2.a(dv4Var.a, dv4Var.b);
                        if (f33Var != null) {
                            ml5 ml5Var = this.a;
                            vc0.d(str);
                            ml5Var.b(this, i, str);
                        }
                    }
                    if (f33Var != null) {
                        bf3.o(f33Var);
                    }
                    if (on0Var != null) {
                        bf3.o(on0Var);
                    }
                    if (z53Var != null) {
                        bf3.o(z53Var);
                    }
                    return true;
                } catch (Throwable th) {
                    if (f33Var != null) {
                        bf3.o(f33Var);
                    }
                    if (on0Var != null) {
                        bf3.o(on0Var);
                    }
                    if (z53Var != null) {
                        bf3.o(z53Var);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
