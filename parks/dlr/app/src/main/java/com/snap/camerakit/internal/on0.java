package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import io.flutter.embedding.android.KeyboardMap;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.UShort;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class on0 implements Closeable {
    public final t41 a;
    public final n5 b;
    public final boolean c;
    public final boolean d;
    public boolean e;
    public int f;
    public long g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final ox3 k;
    public final ox3 l;
    public qm4 m;
    public final byte[] n;

    public on0(t41 t41Var, n5 n5Var, boolean z, boolean z2) {
        vc0.j(t41Var, "source");
        this.a = t41Var;
        this.b = n5Var;
        this.c = z;
        this.d = z2;
        this.k = new ox3();
        this.l = new ox3();
        this.n = null;
    }

    public final void b() throws ProtocolException, EOFException {
        String strW;
        short sP0;
        String strA;
        long j = this.g;
        if (j > 0) {
            this.a.q(j, this.k);
        }
        switch (this.f) {
            case 8:
                ox3 ox3Var = this.k;
                long j2 = ox3Var.b;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    sP0 = ox3Var.P0();
                    ox3 ox3Var2 = this.k;
                    strW = ox3Var2.w(ox3Var2.b, hn0.a);
                    if (sP0 < 1000 || sP0 >= 5000) {
                        strA = ue5.a(sP0, "Code must be in range [1000,5000): ");
                    } else {
                        strA = ((1004 > sP0 || sP0 >= 1007) && (1015 > sP0 || sP0 >= 3000)) ? null : ax3.a("Code ", sP0, " is reserved and may not be used.");
                    }
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    strW = Utils.Str.EMPTY_STRING;
                    sP0 = 1005;
                }
                this.b.i(sP0, strW);
                this.e = true;
                return;
            case 9:
                n5 n5Var = this.b;
                ox3 ox3Var3 = this.k;
                n5Var.d(ox3Var3.j0(ox3Var3.b));
                return;
            case 10:
                n5 n5Var2 = this.b;
                ox3 ox3Var4 = this.k;
                yn3 yn3VarJ0 = ox3Var4.j0(ox3Var4.b);
                synchronized (n5Var2) {
                    vc0.j(yn3VarJ0, "payload");
                    n5Var2.v = false;
                }
                return;
            default:
                int i = this.f;
                byte[] bArr = bf3.a;
                String hexString = Integer.toHexString(i);
                vc0.i(hexString, "toHexString(this)");
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        qm4 qm4Var = this.m;
        if (qm4Var != null) {
            qm4Var.d.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb A[RETURN] */
    public final void n() throws IOException {
        boolean z;
        boolean z2;
        long jN0;
        t41 t41Var;
        byte[] bArr;
        if (this.e) {
            throw new IOException("closed");
        }
        long jH = this.a.a.a().h();
        this.a.a.a().d();
        try {
            t41 t41Var2 = this.a;
            t41Var2.w(1L);
            byte bK0 = t41Var2.b.K0();
            byte[] bArr2 = bf3.a;
            this.a.a.a().c(jH, TimeUnit.NANOSECONDS);
            int i = bK0 & 15;
            this.f = i;
            int i2 = 0;
            boolean z3 = (bK0 & ByteCompanionObject.MIN_VALUE) != 0;
            this.h = z3;
            boolean z4 = (bK0 & 8) != 0;
            this.i = z4;
            if (z4 && !z3) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z5 = (bK0 & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z5) {
                    z = false;
                } else {
                    if (!this.c) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.j = z;
            } else if (z5) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((bK0 & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((bK0 & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            t41 t41Var3 = this.a;
            t41Var3.w(1L);
            byte bK1 = t41Var3.b.K0();
            boolean z6 = (bK1 & ByteCompanionObject.MIN_VALUE) != 0;
            if (z6) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = bK1 & ByteCompanionObject.MAX_VALUE;
            this.g = j;
            if (j == 126) {
                t41 t41Var4 = this.a;
                t41Var4.w(2L);
                this.g = t41Var4.b.P0() & UShort.MAX_VALUE;
            } else {
                if (j == 127) {
                    t41 t41Var5 = this.a;
                    t41Var5.w(8L);
                    ox3 ox3Var = t41Var5.b;
                    if (ox3Var.b < 8) {
                        throw new EOFException();
                    }
                    kd4 kd4Var = ox3Var.a;
                    vc0.d(kd4Var);
                    int i3 = kd4Var.b;
                    int i4 = kd4Var.c;
                    if (i4 - i3 < 8) {
                        jN0 = ((((long) ox3Var.N0()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) ox3Var.N0()));
                        z2 = z6;
                    } else {
                        byte[] bArr3 = kd4Var.a;
                        z2 = z6;
                        int i5 = i3 + 7;
                        long j2 = ((((long) bArr3[i3]) & 255) << 56) | ((((long) bArr3[i3 + 1]) & 255) << 48) | ((((long) bArr3[i3 + 2]) & 255) << 40) | ((((long) bArr3[i3 + 3]) & 255) << 32) | ((((long) bArr3[i3 + 4]) & 255) << 24) | ((((long) bArr3[i3 + 5]) & 255) << 16) | ((((long) bArr3[i3 + 6]) & 255) << 8);
                        int i6 = i3 + 8;
                        jN0 = (((long) bArr3[i5]) & 255) | j2;
                        ox3Var.b -= 8;
                        if (i6 == i4) {
                            ox3Var.a = kd4Var.a();
                            jp4.b(kd4Var);
                        } else {
                            kd4Var.b = i6;
                        }
                    }
                    this.g = jN0;
                    if (jN0 < 0) {
                        StringBuilder sb = new StringBuilder("Frame length 0x");
                        String hexString = Long.toHexString(this.g);
                        vc0.i(hexString, "toHexString(this)");
                        sb.append(hexString);
                        sb.append(" > 0x7FFFFFFFFFFFFFFF");
                        throw new ProtocolException(sb.toString());
                    }
                }
                if (!this.i && this.g > 125) {
                    throw new ProtocolException("Control frame must be less than 125B.");
                }
                if (!z2) {
                }
                t41Var = this.a;
                bArr = this.n;
                vc0.d(bArr);
                t41Var.getClass();
                try {
                    t41Var.w(bArr.length);
                    t41Var.b.P(bArr);
                } catch (EOFException e) {
                    while (true) {
                        ox3 ox3Var2 = t41Var.b;
                        long j3 = ox3Var2.b;
                        if (j3 <= 0) {
                            throw e;
                        }
                        int iA = ox3Var2.a(bArr, i2, (int) j3);
                        if (iA == -1) {
                            throw new AssertionError();
                        }
                        i2 += iA;
                    }
                }
            }
            z2 = z6;
            if (!this.i) {
            }
            if (!z2) {
                t41Var = this.a;
                bArr = this.n;
                vc0.d(bArr);
                t41Var.getClass();
                t41Var.w(bArr.length);
                t41Var.b.P(bArr);
            }
        } catch (Throwable th) {
            this.a.a.a().c(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }
}
