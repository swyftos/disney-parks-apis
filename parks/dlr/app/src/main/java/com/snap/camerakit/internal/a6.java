package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a6 implements Closeable {
    public static final Logger d;
    public final t41 a;
    public final i96 b;
    public final cz1 c;

    static {
        Logger logger = Logger.getLogger(uf.class.getName());
        vc0.i(logger, "getLogger(Http2::class.java.name)");
        d = logger;
    }

    public a6(t41 t41Var) {
        vc0.j(t41Var, "source");
        this.a = t41Var;
        i96 i96Var = new i96(t41Var);
        this.b = i96Var;
        this.c = new cz1(i96Var);
    }

    public final List a(int i, int i2, int i3, int i4) throws IOException {
        i96 i96Var = this.b;
        i96Var.e = i;
        i96Var.b = i;
        i96Var.f = i2;
        i96Var.c = i3;
        i96Var.d = i4;
        cz1 cz1Var = this.c;
        while (!cz1Var.c.n()) {
            t41 t41Var = cz1Var.c;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            byte[] bArr = bf3.a;
            int i5 = bK0 & UByte.MAX_VALUE;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((bK0 & ByteCompanionObject.MIN_VALUE) == 128) {
                int iB = cz1Var.b(i5, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER);
                int i6 = iB - 1;
                if (i6 >= 0) {
                    v45[] v45VarArr = k33.a;
                    if (i6 <= v45VarArr.length - 1) {
                        cz1Var.b.add(v45VarArr[i6]);
                    }
                }
                int length = cz1Var.e + 1 + (i6 - k33.a.length);
                if (length >= 0) {
                    v45[] v45VarArr2 = cz1Var.d;
                    if (length < v45VarArr2.length) {
                        ArrayList arrayList = cz1Var.b;
                        v45 v45Var = v45VarArr2[length];
                        vc0.d(v45Var);
                        arrayList.add(v45Var);
                    }
                }
                throw new IOException(ue5.a(iB, "Header index too large "));
            }
            int i7 = 0;
            if (i5 == 64) {
                v45[] v45VarArr3 = k33.a;
                yn3 yn3VarC = cz1Var.c();
                vc0.j(yn3VarC, "name");
                int iH = yn3VarC.h();
                while (i7 < iH) {
                    byte bA = yn3VarC.a(i7);
                    if (65 <= bA && bA < 91) {
                        throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(yn3VarC.o()));
                    }
                    i7++;
                }
                cz1Var.d(new v45(yn3VarC, cz1Var.c()));
            } else if ((bK0 & 64) == 64) {
                cz1Var.d(new v45(cz1Var.e(cz1Var.b(i5, 63) - 1), cz1Var.c()));
            } else if ((bK0 & 32) == 32) {
                int iB2 = cz1Var.b(i5, 31);
                cz1Var.a = iB2;
                if (iB2 < 0 || iB2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + cz1Var.a);
                }
                int i8 = cz1Var.g;
                if (iB2 < i8) {
                    if (iB2 == 0) {
                        v45[] v45VarArr4 = cz1Var.d;
                        Arrays.fill(v45VarArr4, 0, v45VarArr4.length, (Object) null);
                        cz1Var.e = cz1Var.d.length - 1;
                        cz1Var.f = 0;
                        cz1Var.g = 0;
                    } else {
                        cz1Var.a(i8 - iB2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                v45[] v45VarArr5 = k33.a;
                yn3 yn3VarC2 = cz1Var.c();
                vc0.j(yn3VarC2, "name");
                int iH2 = yn3VarC2.h();
                while (i7 < iH2) {
                    byte bA2 = yn3VarC2.a(i7);
                    if (65 <= bA2 && bA2 < 91) {
                        throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(yn3VarC2.o()));
                    }
                    i7++;
                }
                cz1Var.b.add(new v45(yn3VarC2, cz1Var.c()));
            } else {
                cz1Var.b.add(new v45(cz1Var.e(cz1Var.b(i5, 15) - 1), cz1Var.c()));
            }
        }
        cz1 cz1Var2 = this.c;
        List listM = wy4.m(cz1Var2.b);
        cz1Var2.b.clear();
        return listM;
    }

    public final void b(l92 l92Var, int i, int i2) throws IOException {
        ql2 ql2Var;
        Object[] array;
        if (i < 8) {
            throw new IOException(ue5.a(i, "TYPE_GOAWAY length < 8: "));
        }
        if (i2 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        t41 t41Var = this.a;
        t41Var.w(4L);
        int iN0 = t41Var.b.N0();
        t41 t41Var2 = this.a;
        t41Var2.w(4L);
        int iN1 = t41Var2.b.N0();
        int i3 = i - 8;
        ql2.Companion.getClass();
        ql2[] ql2VarArrValues = ql2.values();
        int length = ql2VarArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                ql2Var = null;
                break;
            }
            ql2Var = ql2VarArrValues[i4];
            if (ql2Var.a() == iN1) {
                break;
            } else {
                i4++;
            }
        }
        if (ql2Var == null) {
            throw new IOException(ue5.a(iN1, "TYPE_GOAWAY unexpected error code: "));
        }
        yn3 yn3VarJ0 = yn3.d;
        if (i3 > 0) {
            t41 t41Var3 = this.a;
            long j = i3;
            t41Var3.w(j);
            yn3VarJ0 = t41Var3.b.j0(j);
        }
        l92Var.getClass();
        vc0.j(yn3VarJ0, "debugData");
        yn3VarJ0.h();
        tl4 tl4Var = l92Var.b;
        synchronized (tl4Var) {
            array = tl4Var.b.values().toArray(new gb0[0]);
            tl4Var.f = true;
        }
        for (gb0 gb0Var : (gb0[]) array) {
            if (gb0Var.a > iN0 && gb0Var.i()) {
                gb0Var.c(ql2.REFUSED_STREAM);
                l92Var.b.q(gb0Var.a);
            }
        }
    }

    public final void c(l92 l92Var, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z4 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i2 & 8) != 0) {
            t41 t41Var = this.a;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            byte[] bArr = bf3.a;
            i4 = bK0 & UByte.MAX_VALUE;
        } else {
            i4 = 0;
        }
        int iA = qz5.a(i, i2, i4);
        t41 t41Var2 = this.a;
        l92Var.getClass();
        vc0.j(t41Var2, "source");
        l92Var.b.getClass();
        long j2 = 0;
        if (i3 == 0 || (i3 & 1) != 0) {
            gb0 gb0VarA = l92Var.b.a(i3);
            if (gb0VarA == null) {
                l92Var.b.b(i3, ql2.PROTOCOL_ERROR);
                long j3 = iA;
                l92Var.b.w(j3);
                t41Var2.D(j3);
            } else {
                boolean z5 = bf3.f;
                if (z5 && Thread.holdsLock(gb0VarA)) {
                    throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0VarA);
                }
                qq qqVar = gb0VarA.i;
                long j4 = iA;
                qqVar.getClass();
                gb0 gb0Var = qqVar.f;
                if (z5 && Thread.holdsLock(gb0Var)) {
                    throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0Var);
                }
                long j5 = j4;
                while (true) {
                    if (j5 <= j2) {
                        z = z4;
                        gb0 gb0Var2 = qqVar.f;
                        if (!bf3.f || !Thread.holdsLock(gb0Var2)) {
                            qqVar.f.b.w(j4);
                            break;
                        }
                        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gb0Var2);
                    }
                    synchronized (qqVar.f) {
                        z2 = qqVar.b;
                        j = j2;
                        z = z4;
                        z3 = qqVar.d.b + j5 > qqVar.a;
                    }
                    if (z3) {
                        t41Var2.D(j5);
                        gb0 gb0Var3 = qqVar.f;
                        ql2 ql2Var = ql2.FLOW_CONTROL_ERROR;
                        gb0Var3.getClass();
                        vc0.j(ql2Var, "errorCode");
                        if (!gb0Var3.f(ql2Var, null)) {
                            break;
                        }
                        gb0Var3.b.b(gb0Var3.a, ql2Var);
                        break;
                    }
                    if (z2) {
                        t41Var2.D(j5);
                        break;
                    }
                    long jC2 = t41Var2.c2(j5, qqVar.c);
                    if (jC2 == -1) {
                        throw new EOFException();
                    }
                    j5 -= jC2;
                    gb0 gb0Var4 = qqVar.f;
                    synchronized (gb0Var4) {
                        try {
                            if (qqVar.e) {
                                ox3 ox3Var = qqVar.c;
                                ox3Var.v0(ox3Var.b);
                            } else {
                                ox3 ox3Var2 = qqVar.d;
                                boolean z6 = ox3Var2.b == j;
                                ox3Var2.O(qqVar.c);
                                if (z6) {
                                    gb0Var4.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    j2 = j;
                    z4 = z;
                }
                if (z) {
                    gb0VarA.b(bf3.b, true);
                }
            }
        } else {
            tl4 tl4Var = l92Var.b;
            tl4Var.getClass();
            ox3 ox3Var3 = new ox3();
            long j6 = iA;
            t41Var2.w(j6);
            t41Var2.c2(j6, ox3Var3);
            tl4Var.i.b(new jj2(tl4Var.c + '[' + i3 + "] onData", tl4Var, i3, ox3Var3, iA, z4), 0L);
        }
        this.a.D(i4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final boolean m(boolean z, l92 l92Var) throws IOException {
        int iN0;
        vc0.j(l92Var, "handler");
        try {
            this.a.w(9L);
            t41 t41Var = this.a;
            byte[] bArr = bf3.a;
            vc0.j(t41Var, "<this>");
            t41Var.w(1L);
            int iK0 = (t41Var.b.K0() & UByte.MAX_VALUE) << 16;
            t41Var.w(1L);
            int iK1 = iK0 | ((t41Var.b.K0() & UByte.MAX_VALUE) << 8);
            t41Var.w(1L);
            int iK2 = (t41Var.b.K0() & UByte.MAX_VALUE) | iK1;
            if (iK2 > 16384) {
                throw new IOException(ue5.a(iK2, "FRAME_SIZE_ERROR: "));
            }
            t41 t41Var2 = this.a;
            t41Var2.w(1L);
            int iK3 = t41Var2.b.K0() & UByte.MAX_VALUE;
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            byte bK0 = t41Var3.b.K0();
            int i = bK0 & UByte.MAX_VALUE;
            t41 t41Var4 = this.a;
            t41Var4.w(4L);
            int iN1 = t41Var4.b.N0() & IntCompanionObject.MAX_VALUE;
            Logger logger = d;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(uf.a(true, iN1, iK2, iK3, i));
            }
            if (z && iK3 != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = uf.b;
                sb.append(iK3 < strArr.length ? strArr[iK3] : bf3.k("0x%02x", Integer.valueOf(iK3)));
                throw new IOException(sb.toString());
            }
            switch (iK3) {
                case 0:
                    c(l92Var, iK2, i, iN1);
                    return true;
                case 1:
                    q(l92Var, iK2, i, iN1);
                    return true;
                case 2:
                    if (iK2 != 5) {
                        throw new IOException(ax3.a("TYPE_PRIORITY length: ", iK2, " != 5"));
                    }
                    if (iN1 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    t41 t41Var5 = this.a;
                    t41Var5.w(4L);
                    t41Var5.b.N0();
                    t41 t41Var6 = this.a;
                    t41Var6.w(1L);
                    t41Var6.b.K0();
                    return true;
                case 3:
                    n(l92Var, iK2, iN1);
                    return true;
                case 4:
                    if (iN1 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bK0 & 1) == 0) {
                        if (iK2 % 6 != 0) {
                            throw new IOException(ue5.a(iK2, "TYPE_SETTINGS length % 6 != 0: "));
                        }
                        a46 a46Var = new a46();
                        ua2 ua2VarA = qy1.a(qy1.b(0, iK2), 6);
                        int i2 = ua2VarA.a;
                        int i3 = ua2VarA.b;
                        int i4 = ua2VarA.c;
                        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
                            while (true) {
                                t41 t41Var7 = this.a;
                                t41Var7.w(2L);
                                short sP0 = t41Var7.b.P0();
                                byte[] bArr2 = bf3.a;
                                int i5 = sP0 & UShort.MAX_VALUE;
                                t41 t41Var8 = this.a;
                                t41Var8.w(4L);
                                iN0 = t41Var8.b.N0();
                                if (i5 != 2) {
                                    if (i5 == 3) {
                                        i5 = 4;
                                    } else if (i5 == 4) {
                                        if (iN0 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i5 = 7;
                                    } else if (i5 == 5 && (iN0 < 16384 || iN0 > 16777215)) {
                                    }
                                } else if (iN0 != 0 && iN0 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                a46Var.b(i5, iN0);
                                if (i2 != i3) {
                                    i2 += i4;
                                }
                            }
                            throw new IOException(ue5.a(iN0, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        }
                        l92Var.b.h.b(new jz1(ej1.a(new StringBuilder(), l92Var.b.c, " applyAndAckSettings"), l92Var, a46Var), 0L);
                    } else if (iK2 != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    return true;
                case 5:
                    w(l92Var, iK2, i, iN1);
                    return true;
                case 6:
                    u(l92Var, iK2, i, iN1);
                    return true;
                case 7:
                    b(l92Var, iK2, iN1);
                    return true;
                case 8:
                    if (iK2 != 4) {
                        throw new IOException(ue5.a(iK2, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    t41 t41Var9 = this.a;
                    t41Var9.w(4L);
                    long jN0 = 2147483647L & ((long) t41Var9.b.N0());
                    if (jN0 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (iN1 != 0) {
                        gb0 gb0VarA = l92Var.b.a(iN1);
                        if (gb0VarA != null) {
                            synchronized (gb0VarA) {
                                gb0VarA.f += jN0;
                                if (jN0 > 0) {
                                    gb0VarA.notifyAll();
                                }
                            }
                        }
                        break;
                    } else {
                        tl4 tl4Var = l92Var.b;
                        synchronized (tl4Var) {
                            tl4Var.u += jN0;
                            tl4Var.notifyAll();
                        }
                    }
                    return true;
                default:
                    this.a.D(iK2);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void n(l92 l92Var, int i, int i2) throws IOException {
        ql2 ql2Var;
        if (i != 4) {
            throw new IOException(ax3.a("TYPE_RST_STREAM length: ", i, " != 4"));
        }
        if (i2 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        t41 t41Var = this.a;
        t41Var.w(4L);
        int iN0 = t41Var.b.N0();
        ql2.Companion.getClass();
        ql2[] ql2VarArrValues = ql2.values();
        int length = ql2VarArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                ql2Var = null;
                break;
            }
            ql2Var = ql2VarArrValues[i3];
            if (ql2Var.a() == iN0) {
                break;
            } else {
                i3++;
            }
        }
        if (ql2Var == null) {
            throw new IOException(ue5.a(iN0, "TYPE_RST_STREAM unexpected error code: "));
        }
        l92Var.getClass();
        l92Var.b.getClass();
        if (i2 == 0 || (i2 & 1) != 0) {
            gb0 gb0VarQ = l92Var.b.q(i2);
            if (gb0VarQ != null) {
                synchronized (gb0VarQ) {
                    if (gb0VarQ.m == null) {
                        gb0VarQ.m = ql2Var;
                        gb0VarQ.notifyAll();
                    }
                }
                return;
            }
            return;
        }
        tl4 tl4Var = l92Var.b;
        tl4Var.getClass();
        tl4Var.i.b(new sd3(tl4Var.c + '[' + i2 + "] onReset", tl4Var, i2, ql2Var), 0L);
    }

    public final void q(l92 l92Var, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        int i4 = 0;
        boolean z = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            t41 t41Var = this.a;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            byte[] bArr = bf3.a;
            i4 = bK0 & UByte.MAX_VALUE;
        }
        if ((i2 & 32) != 0) {
            t41 t41Var2 = this.a;
            t41Var2.w(4L);
            t41Var2.b.N0();
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            t41Var3.b.K0();
            byte[] bArr2 = bf3.a;
            l92Var.getClass();
            i -= 5;
        }
        List listA = a(qz5.a(i, i2, i4), i4, i2, i3);
        l92Var.getClass();
        l92Var.b.getClass();
        if (i3 != 0 && (i3 & 1) == 0) {
            tl4 tl4Var = l92Var.b;
            tl4Var.getClass();
            tl4Var.i.b(new ut2(tl4Var.c + '[' + i3 + "] onHeaders", tl4Var, i3, listA, z), 0L);
            return;
        }
        tl4 tl4Var2 = l92Var.b;
        synchronized (tl4Var2) {
            gb0 gb0VarA = tl4Var2.a(i3);
            if (gb0VarA != null) {
                gb0VarA.b(bf3.g(listA), z);
                return;
            }
            if (tl4Var2.f) {
                return;
            }
            if (i3 <= tl4Var2.d) {
                return;
            }
            if (i3 % 2 == tl4Var2.e % 2) {
                return;
            }
            gb0 gb0Var = new gb0(i3, tl4Var2, false, z, bf3.g(listA));
            tl4Var2.d = i3;
            tl4Var2.b.put(Integer.valueOf(i3), gb0Var);
            tl4Var2.g.f().b(new ff1(tl4Var2.c + '[' + i3 + "] onStream", tl4Var2, gb0Var), 0L);
        }
    }

    public final void u(l92 l92Var, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            throw new IOException(ue5.a(i, "TYPE_PING length != 8: "));
        }
        if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        t41 t41Var = this.a;
        t41Var.w(4L);
        int iN0 = t41Var.b.N0();
        t41 t41Var2 = this.a;
        t41Var2.w(4L);
        int iN1 = t41Var2.b.N0();
        if ((i2 & 1) == 0) {
            l92Var.b.h.b(new lp1(ej1.a(new StringBuilder(), l92Var.b.c, " ping"), l92Var.b, iN0, iN1), 0L);
            return;
        }
        tl4 tl4Var = l92Var.b;
        synchronized (tl4Var) {
            try {
                if (iN0 == 1) {
                    tl4Var.l++;
                } else if (iN0 == 2) {
                    tl4Var.n++;
                } else if (iN0 == 3) {
                    tl4Var.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(l92 l92Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            t41 t41Var = this.a;
            t41Var.w(1L);
            byte bK0 = t41Var.b.K0();
            byte[] bArr = bf3.a;
            i4 = bK0 & UByte.MAX_VALUE;
        } else {
            i4 = 0;
        }
        t41 t41Var2 = this.a;
        t41Var2.w(4L);
        int iN0 = t41Var2.b.N0() & IntCompanionObject.MAX_VALUE;
        List listA = a(qz5.a(i - 4, i2, i4), i4, i2, i3);
        l92Var.getClass();
        tl4 tl4Var = l92Var.b;
        tl4Var.getClass();
        synchronized (tl4Var) {
            if (tl4Var.y.contains(Integer.valueOf(iN0))) {
                tl4Var.b(iN0, ql2.PROTOCOL_ERROR);
                return;
            }
            tl4Var.y.add(Integer.valueOf(iN0));
            tl4Var.i.b(new r33(tl4Var.c + '[' + iN0 + "] onRequest", tl4Var, iN0, listA), 0L);
        }
    }
}
