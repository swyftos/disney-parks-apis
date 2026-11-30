package com.snap.camerakit.internal;

import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b96 implements Closeable {
    public final t41 a;
    public final dp5 b;
    public final e92 c;

    public b96(t41 t41Var) {
        this.a = t41Var;
        dp5 dp5Var = new dp5(t41Var);
        this.b = dp5Var;
        this.c = new e92(dp5Var);
    }

    public final ArrayList a(int i, short s, byte b, int i2) throws IOException {
        dp5 dp5Var = this.b;
        dp5Var.e = i;
        dp5Var.b = i;
        dp5Var.f = s;
        dp5Var.c = b;
        dp5Var.d = i2;
        e92 e92Var = this.c;
        while (!e92Var.b.n()) {
            t41 t41Var = e92Var.b;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            int i3 = bK0 & UByte.MAX_VALUE;
            if (i3 == 128) {
                throw new IOException("index == 0");
            }
            if ((bK0 & ByteCompanionObject.MIN_VALUE) == 128) {
                int iB = e92Var.b(i3, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER);
                int i4 = iB - 1;
                if (i4 >= 0) {
                    se5[] se5VarArr = ld3.b;
                    if (i4 <= se5VarArr.length - 1) {
                        e92Var.a.add(se5VarArr[i4]);
                    }
                }
                int length = e92Var.f + 1 + (i4 - ld3.b.length);
                if (length >= 0) {
                    se5[] se5VarArr2 = e92Var.e;
                    if (length <= se5VarArr2.length - 1) {
                        e92Var.a.add(se5VarArr2[length]);
                    }
                }
                throw new IOException(ue5.a(iB, "Header index too large "));
            }
            int i5 = 0;
            if (i3 == 64) {
                yn3 yn3VarC = e92Var.c();
                yn3 yn3Var = ld3.a;
                int iH = yn3VarC.h();
                while (i5 < iH) {
                    byte bA = yn3VarC.a(i5);
                    if (bA >= 65 && bA <= 90) {
                        throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(yn3VarC.o()));
                    }
                    i5++;
                }
                e92Var.d(new se5(yn3VarC, e92Var.c()));
            } else if ((bK0 & 64) == 64) {
                e92Var.d(new se5(e92Var.e(e92Var.b(i3, 63) - 1), e92Var.c()));
            } else if ((bK0 & 32) == 32) {
                int iB2 = e92Var.b(i3, 31);
                e92Var.d = iB2;
                if (iB2 < 0 || iB2 > e92Var.c) {
                    throw new IOException("Invalid dynamic table size update " + e92Var.d);
                }
                int i6 = e92Var.h;
                if (iB2 < i6) {
                    if (iB2 == 0) {
                        Arrays.fill(e92Var.e, (Object) null);
                        e92Var.f = e92Var.e.length - 1;
                        e92Var.g = 0;
                        e92Var.h = 0;
                    } else {
                        e92Var.a(i6 - iB2);
                    }
                }
            } else if (i3 == 16 || i3 == 0) {
                yn3 yn3VarC2 = e92Var.c();
                yn3 yn3Var2 = ld3.a;
                int iH2 = yn3VarC2.h();
                while (i5 < iH2) {
                    byte bA2 = yn3VarC2.a(i5);
                    if (bA2 >= 65 && bA2 <= 90) {
                        throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(yn3VarC2.o()));
                    }
                    i5++;
                }
                e92Var.a.add(new se5(yn3VarC2, e92Var.c()));
            } else {
                e92Var.a.add(new se5(e92Var.e(e92Var.b(i3, 15) - 1), e92Var.c()));
            }
        }
        e92 e92Var2 = this.c;
        e92Var2.getClass();
        ArrayList arrayList = new ArrayList(e92Var2.a);
        e92Var2.a.clear();
        return arrayList;
    }

    public final void b(s93 s93Var, int i, byte b, int i2) throws IOException {
        short sK0;
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            iq.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        if ((b & 8) != 0) {
            t41 t41Var = this.a;
            t41Var.w(1L);
            sK0 = (short) (t41Var.b.K0() & UByte.MAX_VALUE);
        } else {
            sK0 = 0;
        }
        int iA = iq.a(i, b, sK0);
        t41 t41Var2 = this.a;
        s93Var.a.b(mu3.INBOUND, i2, t41Var2.b, iA, z);
        fv1 fv1VarE = s93Var.d.e(i2);
        if (fv1VarE == null) {
            if (s93Var.d.o(i2)) {
                synchronized (s93Var.d.k) {
                    s93Var.d.i.Y1(i2, aw2.STREAM_CLOSED);
                }
                t41Var2.D(iA);
            } else {
                qk3 qk3Var = s93Var.d;
                aw2 aw2Var = aw2.PROTOCOL_ERROR;
                String str = "Received data for unknown stream: " + i2;
                qk3Var.getClass();
                lg2 lg2VarE = (lg2) qk3.P.get(aw2Var);
                if (lg2VarE == null) {
                    lg2VarE = lg2.g.e("Unknown http2 error code: " + aw2Var.httpCode);
                }
                qk3Var.j(0, aw2Var, lg2VarE.a(str));
            }
            this.a.D(sK0);
        }
        long j = iA;
        t41Var2.w(j);
        ox3 ox3Var = new ox3();
        ox3Var.Z1(j, t41Var2.b);
        yn ynVar = fv1VarE.l.I;
        l25.a.getClass();
        synchronized (s93Var.d.k) {
            fv1VarE.l.h(i - iA, ox3Var, z);
        }
        qk3 qk3Var2 = s93Var.d;
        int i3 = qk3Var2.s + i;
        qk3Var2.s = i3;
        if (i3 >= qk3Var2.f * 0.5f) {
            synchronized (qk3Var2.k) {
                qk3 qk3Var3 = s93Var.d;
                qk3Var3.i.d(0, qk3Var3.s);
            }
            s93Var.d.s = 0;
        }
        this.a.D(sK0);
    }

    public final void c(s93 s93Var, int i, int i2) throws IOException {
        aw2 aw2Var;
        if (i != 4) {
            iq.b("TYPE_RST_STREAM length: %d != 4", new Object[]{Integer.valueOf(i)});
            throw null;
        }
        if (i2 == 0) {
            iq.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        t41 t41Var = this.a;
        t41Var.w(4L);
        int iN0 = t41Var.b.N0();
        aw2[] aw2VarArrValues = aw2.values();
        int length = aw2VarArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                aw2Var = null;
                break;
            }
            aw2Var = aw2VarArrValues[i3];
            if (aw2Var.httpCode == iN0) {
                break;
            } else {
                i3++;
            }
        }
        if (aw2Var == null) {
            iq.b("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(iN0)});
            throw null;
        }
        oh4 oh4Var = s93Var.a;
        mu3 mu3Var = mu3.INBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " RST_STREAM: streamId=" + i2 + " errorCode=" + aw2Var);
        }
        lg2 lg2VarE = (lg2) qk3.P.get(aw2Var);
        if (lg2VarE == null) {
            lg2VarE = lg2.g.e("Unknown http2 error code: " + aw2Var.httpCode);
        }
        lg2 lg2VarA = lg2VarE.a("Rst Stream");
        om1 om1Var = lg2VarA.a;
        boolean z = om1Var == om1.CANCELLED || om1Var == om1.DEADLINE_EXCEEDED;
        synchronized (s93Var.d.k) {
            try {
                fv1 fv1Var = (fv1) s93Var.d.n.get(Integer.valueOf(i2));
                if (fv1Var != null) {
                    yn ynVar = fv1Var.l.I;
                    l25.a.getClass();
                    s93Var.d.i(i2, lg2VarA, aw2Var == aw2.REFUSED_STREAM ? ug3.REFUSED : ug3.PROCESSED, z, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x019f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x019f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x01bf, please report this as an issue */
    public final boolean m(s93 s93Var) throws IOException {
        aw2 aw2Var;
        boolean z;
        aw2 aw2Var2;
        lg2 lg2VarE;
        int i = 0;
        try {
            this.a.w(9L);
            t41 t41Var = this.a;
            t41Var.w(1L);
            int iK0 = (t41Var.b.K0() & UByte.MAX_VALUE) << 16;
            t41Var.w(1L);
            int iK1 = iK0 | ((t41Var.b.K0() & UByte.MAX_VALUE) << 8);
            t41Var.w(1L);
            int iK2 = (t41Var.b.K0() & UByte.MAX_VALUE) | iK1;
            if (iK2 < 0 || iK2 > 16384) {
                iq.b("FRAME_SIZE_ERROR: %s", new Object[]{Integer.valueOf(iK2)});
                throw null;
            }
            t41 t41Var2 = this.a;
            t41Var2.w(1L);
            byte bK0 = (byte) (t41Var2.b.K0() & UByte.MAX_VALUE);
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            byte bK1 = (byte) (t41Var3.b.K0() & UByte.MAX_VALUE);
            t41 t41Var4 = this.a;
            t41Var4.w(4L);
            int iN0 = t41Var4.b.N0() & IntCompanionObject.MAX_VALUE;
            Logger logger = iq.a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(jz5.a(true, iN0, iK2, bK0, bK1));
            }
            switch (bK0) {
                case 0:
                    b(s93Var, iK2, bK1, iN0);
                    return true;
                case 1:
                    n(s93Var, iK2, bK1, iN0);
                    return true;
                case 2:
                    if (iK2 != 5) {
                        iq.b("TYPE_PRIORITY length: %d != 5", new Object[]{Integer.valueOf(iK2)});
                        throw null;
                    }
                    if (iN0 == 0) {
                        iq.b("TYPE_PRIORITY streamId == 0", new Object[0]);
                        throw null;
                    }
                    t41 t41Var5 = this.a;
                    t41Var5.w(4L);
                    t41Var5.b.N0();
                    t41 t41Var6 = this.a;
                    t41Var6.w(1L);
                    t41Var6.b.K0();
                    s93Var.getClass();
                    return true;
                case 3:
                    c(s93Var, iK2, iN0);
                    return true;
                case 4:
                    w(s93Var, iK2, bK1, iN0);
                    return true;
                case 5:
                    u(s93Var, iK2, bK1, iN0);
                    return true;
                case 6:
                    q(s93Var, iK2, bK1, iN0);
                    return true;
                case 7:
                    if (iK2 < 8) {
                        iq.b("TYPE_GOAWAY length < 8: %s", new Object[]{Integer.valueOf(iK2)});
                        throw null;
                    }
                    if (iN0 != 0) {
                        iq.b("TYPE_GOAWAY streamId != 0", new Object[0]);
                        throw null;
                    }
                    t41 t41Var7 = this.a;
                    t41Var7.w(4L);
                    int iN1 = t41Var7.b.N0();
                    t41 t41Var8 = this.a;
                    t41Var8.w(4L);
                    int iN2 = t41Var8.b.N0();
                    int i2 = iK2 - 8;
                    aw2[] aw2VarArrValues = aw2.values();
                    int length = aw2VarArrValues.length;
                    while (true) {
                        if (i < length) {
                            aw2Var = aw2VarArrValues[i];
                            if (aw2Var.httpCode != iN2) {
                                i++;
                            }
                        } else {
                            aw2Var = null;
                        }
                    }
                    if (aw2Var == null) {
                        iq.b("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(iN2)});
                        throw null;
                    }
                    yn3 yn3VarJ0 = yn3.d;
                    if (i2 > 0) {
                        t41 t41Var9 = this.a;
                        long j = i2;
                        t41Var9.w(j);
                        yn3VarJ0 = t41Var9.b.j0(j);
                    }
                    s93Var.a.a(mu3.INBOUND, iN1, aw2Var, yn3VarJ0);
                    if (aw2Var == aw2.ENHANCE_YOUR_CALM) {
                        String strO = yn3VarJ0.o();
                        qk3.Q.log(Level.WARNING, s93Var + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + strO);
                        if ("too_many_pings".equals(strO)) {
                            s93Var.d.J.run();
                        }
                    }
                    lg2 lg2VarA = hy1.a(aw2Var.httpCode).a("Received Goaway");
                    if (yn3VarJ0.h() > 0) {
                        lg2VarA = lg2VarA.a(yn3VarJ0.o());
                    }
                    qk3 qk3Var = s93Var.d;
                    Map map = qk3.P;
                    qk3Var.j(iN1, null, lg2VarA);
                    return true;
                case 8:
                    if (iK2 != 4) {
                        iq.b("TYPE_WINDOW_UPDATE length !=4: %s", new Object[]{Integer.valueOf(iK2)});
                        throw null;
                    }
                    t41 t41Var10 = this.a;
                    t41Var10.w(4L);
                    long jN0 = ((long) t41Var10.b.N0()) & 2147483647L;
                    if (jN0 == 0) {
                        iq.b("windowSizeIncrement was 0", new Object[0]);
                        throw null;
                    }
                    oh4 oh4Var = s93Var.a;
                    mu3 mu3Var = mu3.INBOUND;
                    if (oh4Var.a.isLoggable(oh4Var.b)) {
                        oh4Var.a.log(oh4Var.b, mu3Var + " WINDOW_UPDATE: streamId=" + iN0 + " windowSizeIncrement=" + jN0);
                    }
                    if (jN0 != 0) {
                        synchronized (s93Var.d.k) {
                            try {
                                if (iN0 == 0) {
                                    bs4 bs4Var = s93Var.d.j;
                                    bs4Var.d.a((int) jN0);
                                    bs4Var.a();
                                    return true;
                                }
                                fv1 fv1Var = (fv1) s93Var.d.n.get(Integer.valueOf(iN0));
                                if (fv1Var == null) {
                                    z = s93Var.d.o(iN0) ? false : true;
                                    if (z) {
                                        return true;
                                    }
                                    qk3 qk3Var2 = s93Var.d;
                                    aw2Var2 = aw2.PROTOCOL_ERROR;
                                    String str = "Received window_update for unknown stream: " + iN0;
                                    qk3Var2.getClass();
                                    lg2VarE = (lg2) qk3.P.get(aw2Var2);
                                    if (lg2VarE == null) {
                                        lg2VarE = lg2.g.e("Unknown http2 error code: " + aw2Var2.httpCode);
                                    }
                                    qk3Var2.j(0, aw2Var2, lg2VarE.a(str));
                                    return true;
                                }
                                bs4 bs4Var2 = s93Var.d.j;
                                av3 av3VarP = fv1Var.l.p();
                                int i3 = (int) jN0;
                                if (av3VarP == null) {
                                    bs4Var2.d.a(i3);
                                    bs4Var2.a();
                                } else {
                                    bs4Var2.getClass();
                                    av3VarP.a(i3);
                                    ci4 ci4Var = new ci4();
                                    av3VarP.c(Math.min(av3VarP.c, av3VarP.g.d.c), ci4Var);
                                    if (ci4Var.a > 0) {
                                        try {
                                            bs4Var2.b.flush();
                                        } catch (IOException e) {
                                            throw new RuntimeException(e);
                                        }
                                    }
                                }
                                break;
                                if (z) {
                                    return true;
                                }
                                qk3 qk3Var3 = s93Var.d;
                                aw2Var2 = aw2.PROTOCOL_ERROR;
                                String str2 = "Received window_update for unknown stream: " + iN0;
                                qk3Var3.getClass();
                                lg2VarE = (lg2) qk3.P.get(aw2Var2);
                                if (lg2VarE == null) {
                                    lg2VarE = lg2.g.e("Unknown http2 error code: " + aw2Var2.httpCode);
                                }
                                qk3Var3.j(0, aw2Var2, lg2VarE.a(str2));
                                return true;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (iN0 != 0) {
                        s93Var.d.i(iN0, lg2.n.e("Received 0 flow control window increment."), ug3.PROCESSED, false, aw2.PROTOCOL_ERROR, null);
                        return true;
                    }
                    qk3 qk3Var4 = s93Var.d;
                    aw2 aw2Var3 = aw2.PROTOCOL_ERROR;
                    Map map2 = qk3.P;
                    qk3Var4.getClass();
                    lg2 lg2VarE2 = (lg2) qk3.P.get(aw2Var3);
                    if (lg2VarE2 == null) {
                        lg2VarE2 = lg2.g.e("Unknown http2 error code: " + aw2Var3.httpCode);
                    }
                    qk3Var4.j(0, aw2Var3, lg2VarE2.a("Received 0 flow control window increment."));
                    break;
                    break;
                default:
                    this.a.D(iK2);
                    break;
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public final void n(s93 s93Var, int i, byte b, int i2) throws IOException {
        short sK0;
        lg2 lg2VarE = null;
        if (i2 == 0) {
            iq.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z = true;
        boolean z2 = (b & 1) != 0;
        if ((b & 8) != 0) {
            t41 t41Var = this.a;
            t41Var.w(1L);
            sK0 = (short) (t41Var.b.K0() & UByte.MAX_VALUE);
        } else {
            sK0 = 0;
        }
        if ((b & 32) != 0) {
            t41 t41Var2 = this.a;
            t41Var2.w(4L);
            t41Var2.b.N0();
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            t41Var3.b.K0();
            s93Var.getClass();
            i -= 5;
        }
        ArrayList arrayListA = a(iq.a(i, b, sK0), sK0, b, i2);
        oh4 oh4Var = s93Var.a;
        mu3 mu3Var = mu3.INBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " HEADERS: streamId=" + i2 + " headers=" + arrayListA + " endStream=" + z2);
        }
        if (s93Var.d.K != Integer.MAX_VALUE) {
            long jH = 0;
            for (int i3 = 0; i3 < arrayListA.size(); i3++) {
                se5 se5Var = (se5) arrayListA.get(i3);
                jH += (long) (se5Var.b.h() + se5Var.a.h() + 32);
            }
            int iMin = (int) Math.min(jH, 2147483647L);
            int i4 = s93Var.d.K;
            if (iMin > i4) {
                lg2 lg2Var = lg2.l;
                Locale locale = Locale.US;
                lg2VarE = lg2Var.e("Response " + (z2 ? "trailer" : "header") + " metadata larger than " + i4 + ": " + iMin);
            }
        }
        synchronized (s93Var.d.k) {
            try {
                fv1 fv1Var = (fv1) s93Var.d.n.get(Integer.valueOf(i2));
                if (fv1Var == null) {
                    if (s93Var.d.o(i2)) {
                        s93Var.d.i.Y1(i2, aw2.STREAM_CLOSED);
                    }
                } else if (lg2VarE == null) {
                    yn ynVar = fv1Var.l.I;
                    l25.a.getClass();
                    fv1Var.l.m(arrayListA, z2);
                } else {
                    if (!z2) {
                        s93Var.d.i.Y1(i2, aw2.CANCEL);
                    }
                    fv1Var.l.d(lg2VarE, ug3.PROCESSED, false, new jg1());
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            qk3 qk3Var = s93Var.d;
            aw2 aw2Var = aw2.PROTOCOL_ERROR;
            String str = "Received header for unknown stream: " + i2;
            qk3Var.getClass();
            lg2 lg2VarE2 = (lg2) qk3.P.get(aw2Var);
            if (lg2VarE2 == null) {
                lg2VarE2 = lg2.g.e("Unknown http2 error code: " + aw2Var.httpCode);
            }
            qk3Var.j(0, aw2Var, lg2VarE2.a(str));
        }
    }

    public final void q(s93 s93Var, int i, byte b, int i2) throws IOException {
        kp5 kp5Var = null;
        if (i != 8) {
            iq.b("TYPE_PING length != 8: %s", new Object[]{Integer.valueOf(i)});
            throw null;
        }
        if (i2 != 0) {
            iq.b("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        t41 t41Var = this.a;
        t41Var.w(4L);
        int iN0 = t41Var.b.N0();
        t41 t41Var2 = this.a;
        t41Var2.w(4L);
        int iN1 = t41Var2.b.N0();
        boolean z = (b & 1) != 0;
        long j = (((long) iN0) << 32) | (((long) iN1) & KeyboardMap.kValueMask);
        oh4 oh4Var = s93Var.a;
        mu3 mu3Var = mu3.INBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " PING: ack=false bytes=" + j);
        }
        if (!z) {
            synchronized (s93Var.d.k) {
                s93Var.d.i.b1(iN0, iN1, true);
            }
            return;
        }
        synchronized (s93Var.d.k) {
            try {
                qk3 qk3Var = s93Var.d;
                kp5 kp5Var2 = qk3Var.x;
                if (kp5Var2 != null) {
                    long j2 = kp5Var2.a;
                    if (j2 == j) {
                        qk3Var.x = null;
                        kp5Var = kp5Var2;
                    } else {
                        Logger logger = qk3.Q;
                        Level level = Level.WARNING;
                        Locale locale = Locale.US;
                        logger.log(level, "Received unexpected ping ack. Expecting " + j2 + ", got " + j);
                    }
                } else {
                    qk3.Q.warning("Received unexpected ping ack. No ping outstanding");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (kp5Var != null) {
            kp5Var.a();
        }
    }

    public final void u(s93 s93Var, int i, byte b, int i2) throws IOException {
        short sK0 = 0;
        if (i2 == 0) {
            iq.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        if ((b & 8) != 0) {
            t41 t41Var = this.a;
            t41Var.w(1L);
            sK0 = (short) (t41Var.b.K0() & UByte.MAX_VALUE);
        }
        t41 t41Var2 = this.a;
        t41Var2.w(4L);
        int iN0 = t41Var2.b.N0() & IntCompanionObject.MAX_VALUE;
        ArrayList arrayListA = a(iq.a(i - 4, b, sK0), sK0, b, i2);
        oh4 oh4Var = s93Var.a;
        mu3 mu3Var = mu3.INBOUND;
        if (oh4Var.a.isLoggable(oh4Var.b)) {
            oh4Var.a.log(oh4Var.b, mu3Var + " PUSH_PROMISE: streamId=" + i2 + " promisedStreamId=" + iN0 + " headers=" + arrayListA);
        }
        synchronized (s93Var.d.k) {
            s93Var.d.i.Y1(i2, aw2.PROTOCOL_ERROR);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
    public final void w(s93 s93Var, int i, byte b, int i2) throws IOException {
        boolean z;
        if (i2 != 0) {
            iq.b("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b & 1) != 0) {
            if (i == 0) {
                s93Var.getClass();
                return;
            } else {
                iq.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                throw null;
            }
        }
        if (i % 6 != 0) {
            iq.b("TYPE_SETTINGS length %% 6 != 0: %s", new Object[]{Integer.valueOf(i)});
            throw null;
        }
        v0 v0Var = new v0();
        int i3 = 0;
        while (true) {
            short s = 4;
            if (i3 >= i) {
                s93Var.a.c(mu3.INBOUND, v0Var);
                synchronized (s93Var.d.k) {
                    try {
                        if (v0Var.b(4)) {
                            s93Var.d.C = v0Var.b[4];
                        }
                        if (v0Var.b(7)) {
                            int i4 = v0Var.b[7];
                            bs4 bs4Var = s93Var.d.j;
                            if (i4 < 0) {
                                bs4Var.getClass();
                                throw new IllegalArgumentException(ue5.a(i4, "Invalid initial window size: "));
                            }
                            int i5 = i4 - bs4Var.c;
                            bs4Var.c = i4;
                            for (av3 av3Var : ((qk3) bs4Var.a).p()) {
                                av3Var.a(i5);
                            }
                            if (i5 > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (s93Var.c) {
                            qk3 qk3Var = s93Var.d;
                            qk3Var.u = qk3Var.h.b(qk3Var.u);
                            s93Var.d.h.b();
                            s93Var.c = false;
                        }
                        s93Var.d.i.Z(v0Var);
                        if (z) {
                            s93Var.d.j.a();
                        }
                        s93Var.d.u();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i6 = v0Var.a & 2;
                if ((i6 != 0 ? v0Var.b[1] : -1) >= 0) {
                    e92 e92Var = this.c;
                    int i7 = i6 != 0 ? v0Var.b[1] : -1;
                    e92Var.c = i7;
                    e92Var.d = i7;
                    int i8 = e92Var.h;
                    if (i7 < i8) {
                        if (i7 != 0) {
                            e92Var.a(i8 - i7);
                            return;
                        }
                        Arrays.fill(e92Var.e, (Object) null);
                        e92Var.f = e92Var.e.length - 1;
                        e92Var.g = 0;
                        e92Var.h = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            t41 t41Var = this.a;
            t41Var.w(2L);
            short sP0 = t41Var.b.P0();
            t41 t41Var2 = this.a;
            t41Var2.w(4L);
            int iN0 = t41Var2.b.N0();
            switch (sP0) {
                case 1:
                case 6:
                    s = sP0;
                    break;
                case 2:
                    if (iN0 != 0 && iN0 != 1) {
                        iq.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        throw null;
                    }
                    s = sP0;
                    break;
                    break;
                case 3:
                    break;
                case 4:
                    if (iN0 < 0) {
                        iq.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        throw null;
                    }
                    s = 7;
                    break;
                    break;
                case 5:
                    if (iN0 < 16384 || iN0 > 16777215) {
                        iq.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", new Object[]{Integer.valueOf(iN0)});
                        throw null;
                    }
                    s = sP0;
                    break;
                    break;
                default:
                    continue;
                    i3 += 6;
                    break;
            }
            v0Var.a(s, iN0);
            i3 += 6;
        }
    }
}
