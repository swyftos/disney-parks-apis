package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g26 {
    public final jy3 a;
    public final wx2 b;
    public final z82 c;
    public final di5 d;
    public bs5 e;
    public d26 f;
    public int g;
    public int h;
    public int i;
    public hy4 j;

    public g26(jy3 jy3Var, wx2 wx2Var, z82 z82Var, di5 di5Var) {
        vc0.j(jy3Var, "connectionPool");
        vc0.j(z82Var, "call");
        vc0.j(di5Var, "eventListener");
        this.a = jy3Var;
        this.b = wx2Var;
        this.c = z82Var;
        this.d = di5Var;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:7:0x000e, B:9:0x0012, B:11:0x0027, B:16:0x0036), top: B:100:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final gd3 a(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        hy4 hy4Var;
        bs5 bs5Var;
        d26 d26Var;
        bs5 bs5VarA;
        ArrayList arrayList;
        gd3 gd3Var;
        bs5 bs5Var2;
        d26 d26Var2;
        Socket socketI;
        while (!this.c.p) {
            gd3 gd3Var2 = this.c.j;
            if (gd3Var2 != null) {
                synchronized (gd3Var2) {
                    try {
                        if (gd3Var2.j) {
                            socketI = this.c.i();
                        } else {
                            g43 g43Var = gd3Var2.b.a.h;
                            vc0.j(g43Var, "url");
                            g43 g43Var2 = this.b.h;
                            if (g43Var.e == g43Var2.e && vc0.f(g43Var.d, g43Var2.d)) {
                                socketI = null;
                            } else {
                                socketI = this.c.i();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.j == null) {
                    if (socketI != null) {
                        bf3.p(socketI);
                    }
                    di5 di5Var = this.d;
                    z82 z82Var = this.c;
                    di5Var.getClass();
                    vc0.j(z82Var, "call");
                    this.g = 0;
                    this.h = 0;
                    this.i = 0;
                    if (this.a.c(this.b, this.c, null, false)) {
                        gd3Var2 = this.c.j;
                        vc0.d(gd3Var2);
                        di5 di5Var2 = this.d;
                        z82 z82Var2 = this.c;
                        di5Var2.getClass();
                        vc0.j(z82Var2, "call");
                    } else {
                        hy4Var = this.j;
                        try {
                            if (hy4Var != null) {
                                this.j = null;
                            } else {
                                bs5Var = this.e;
                                if (bs5Var != null || bs5Var.b >= bs5Var.a.size()) {
                                    d26Var = this.f;
                                    if (d26Var == null) {
                                        wx2 wx2Var = this.b;
                                        z82 z82Var3 = this.c;
                                        d26Var = new d26(wx2Var, z82Var3.a.z, z82Var3, this.d);
                                        this.f = d26Var;
                                    }
                                    bs5VarA = d26Var.a();
                                    this.e = bs5VarA;
                                    arrayList = bs5VarA.a;
                                    if (!this.c.p) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.a.c(this.b, this.c, arrayList, false)) {
                                        gd3Var2 = this.c.j;
                                        vc0.d(gd3Var2);
                                        di5 di5Var3 = this.d;
                                        z82 z82Var4 = this.c;
                                        di5Var3.getClass();
                                        vc0.j(z82Var4, "call");
                                    } else {
                                        if (bs5VarA.b < bs5VarA.a.size()) {
                                            throw new NoSuchElementException();
                                        }
                                        ArrayList arrayList2 = bs5VarA.a;
                                        int i4 = bs5VarA.b;
                                        bs5VarA.b = i4 + 1;
                                        hy4Var = (hy4) arrayList2.get(i4);
                                        gd3Var = new gd3(this.a, hy4Var);
                                        this.c.r = gd3Var;
                                        gd3Var.f(i, i2, i3, z, this.c, this.d);
                                        this.c.r = null;
                                        this.c.a.z.a(hy4Var);
                                        if (this.a.c(this.b, this.c, arrayList, true)) {
                                            gd3 gd3Var3 = this.c.j;
                                            vc0.d(gd3Var3);
                                            this.j = hy4Var;
                                            Socket socket = gd3Var.d;
                                            vc0.d(socket);
                                            bf3.p(socket);
                                            di5 di5Var4 = this.d;
                                            z82 z82Var5 = this.c;
                                            di5Var4.getClass();
                                            vc0.j(z82Var5, "call");
                                            gd3Var2 = gd3Var3;
                                        } else {
                                            synchronized (gd3Var) {
                                                this.a.b(gd3Var);
                                                this.c.e(gd3Var);
                                            }
                                            di5 di5Var5 = this.d;
                                            z82 z82Var6 = this.c;
                                            di5Var5.getClass();
                                            vc0.j(z82Var6, "call");
                                            gd3Var2 = gd3Var;
                                        }
                                    }
                                } else {
                                    bs5 bs5Var3 = this.e;
                                    vc0.d(bs5Var3);
                                    if (bs5Var3.b >= bs5Var3.a.size()) {
                                        throw new NoSuchElementException();
                                    }
                                    ArrayList arrayList3 = bs5Var3.a;
                                    int i5 = bs5Var3.b;
                                    bs5Var3.b = i5 + 1;
                                    hy4Var = (hy4) arrayList3.get(i5);
                                }
                            }
                            gd3Var.f(i, i2, i3, z, this.c, this.d);
                            this.c.r = null;
                            this.c.a.z.a(hy4Var);
                            if (this.a.c(this.b, this.c, arrayList, true)) {
                                gd3 gd3Var4 = this.c.j;
                                vc0.d(gd3Var4);
                                this.j = hy4Var;
                                Socket socket2 = gd3Var.d;
                                vc0.d(socket2);
                                bf3.p(socket2);
                                di5 di5Var6 = this.d;
                                z82 z82Var7 = this.c;
                                di5Var6.getClass();
                                vc0.j(z82Var7, "call");
                                gd3Var2 = gd3Var4;
                            } else {
                                synchronized (gd3Var) {
                                    this.a.b(gd3Var);
                                    this.c.e(gd3Var);
                                    di5 di5Var7 = this.d;
                                    z82 z82Var8 = this.c;
                                    di5Var7.getClass();
                                    vc0.j(z82Var8, "call");
                                    gd3Var2 = gd3Var;
                                }
                            }
                        } catch (Throwable th2) {
                            this.c.r = null;
                            throw th2;
                        }
                        arrayList = null;
                        gd3Var = new gd3(this.a, hy4Var);
                        this.c.r = gd3Var;
                    }
                } else if (socketI != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.g = 0;
                this.h = 0;
                this.i = 0;
                if (this.a.c(this.b, this.c, null, false)) {
                    gd3Var2 = this.c.j;
                    vc0.d(gd3Var2);
                    di5 di5Var8 = this.d;
                    z82 z82Var9 = this.c;
                    di5Var8.getClass();
                    vc0.j(z82Var9, "call");
                } else {
                    hy4Var = this.j;
                    if (hy4Var != null) {
                        this.j = null;
                    } else {
                        bs5Var = this.e;
                        if (bs5Var != null) {
                        }
                        d26Var = this.f;
                        if (d26Var == null) {
                            wx2 wx2Var2 = this.b;
                            z82 z82Var10 = this.c;
                            d26Var = new d26(wx2Var2, z82Var10.a.z, z82Var10, this.d);
                            this.f = d26Var;
                        }
                        bs5VarA = d26Var.a();
                        this.e = bs5VarA;
                        arrayList = bs5VarA.a;
                        if (!this.c.p) {
                            throw new IOException("Canceled");
                        }
                        if (this.a.c(this.b, this.c, arrayList, false)) {
                            gd3Var2 = this.c.j;
                            vc0.d(gd3Var2);
                            di5 di5Var9 = this.d;
                            z82 z82Var11 = this.c;
                            di5Var9.getClass();
                            vc0.j(z82Var11, "call");
                        } else {
                            if (bs5VarA.b < bs5VarA.a.size()) {
                                throw new NoSuchElementException();
                            }
                            ArrayList arrayList4 = bs5VarA.a;
                            int i6 = bs5VarA.b;
                            bs5VarA.b = i6 + 1;
                            hy4Var = (hy4) arrayList4.get(i6);
                            gd3Var = new gd3(this.a, hy4Var);
                            this.c.r = gd3Var;
                            gd3Var.f(i, i2, i3, z, this.c, this.d);
                            this.c.r = null;
                            this.c.a.z.a(hy4Var);
                            if (this.a.c(this.b, this.c, arrayList, true)) {
                                gd3 gd3Var5 = this.c.j;
                                vc0.d(gd3Var5);
                                this.j = hy4Var;
                                Socket socket3 = gd3Var.d;
                                vc0.d(socket3);
                                bf3.p(socket3);
                                di5 di5Var10 = this.d;
                                z82 z82Var12 = this.c;
                                di5Var10.getClass();
                                vc0.j(z82Var12, "call");
                                gd3Var2 = gd3Var5;
                            } else {
                                synchronized (gd3Var) {
                                    this.a.b(gd3Var);
                                    this.c.e(gd3Var);
                                    di5 di5Var11 = this.d;
                                    z82 z82Var13 = this.c;
                                    di5Var11.getClass();
                                    vc0.j(z82Var13, "call");
                                    gd3Var2 = gd3Var;
                                }
                            }
                        }
                    }
                    arrayList = null;
                    gd3Var = new gd3(this.a, hy4Var);
                    this.c.r = gd3Var;
                    gd3Var.f(i, i2, i3, z, this.c, this.d);
                    this.c.r = null;
                    this.c.a.z.a(hy4Var);
                    if (this.a.c(this.b, this.c, arrayList, true)) {
                        gd3 gd3Var6 = this.c.j;
                        vc0.d(gd3Var6);
                        this.j = hy4Var;
                        Socket socket4 = gd3Var.d;
                        vc0.d(socket4);
                        bf3.p(socket4);
                        di5 di5Var12 = this.d;
                        z82 z82Var14 = this.c;
                        di5Var12.getClass();
                        vc0.j(z82Var14, "call");
                        gd3Var2 = gd3Var6;
                    } else {
                        synchronized (gd3Var) {
                            this.a.b(gd3Var);
                            this.c.e(gd3Var);
                            di5 di5Var13 = this.d;
                            z82 z82Var15 = this.c;
                            di5Var13.getClass();
                            vc0.j(z82Var15, "call");
                            gd3Var2 = gd3Var;
                        }
                    }
                }
            }
            if (gd3Var2.k(z2)) {
                return gd3Var2;
            }
            gd3Var2.l();
            if (this.j == null && (bs5Var2 = this.e) != null && bs5Var2.b >= bs5Var2.a.size() && (d26Var2 = this.f) != null && d26Var2.f >= d26Var2.e.size() && d26Var2.h.isEmpty()) {
                throw new IOException("exhausted all routes");
            }
        }
        throw new IOException("Canceled");
    }

    public final void b(IOException iOException) {
        vc0.j(iOException, "e");
        this.j = null;
        if ((iOException instanceof tw1) && ((tw1) iOException).a == ql2.REFUSED_STREAM) {
            this.g++;
        } else if (iOException instanceof xt1) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
