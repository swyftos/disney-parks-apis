package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t41 implements lu4 {
    public final f25 a;
    public final ox3 b;
    public boolean c;

    public t41(f25 f25Var) {
        vc0.j(f25Var, "source");
        this.a = f25Var;
        this.b = new ox3();
    }

    public final void D(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            ox3 ox3Var = this.b;
            if (ox3Var.b == 0 && this.a.c2(8192L, ox3Var) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.b.b);
            this.b.v0(jMin);
            j -= jMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0097 A[LOOP:2: B:22:0x0071->B:37:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4 A[SYNTHETIC] */
    public final long H() throws EOFException {
        byte b;
        int i;
        int i2;
        w(1L);
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            b = 65;
            if (!u(i4)) {
                break;
            }
            byte bQ = this.b.Q(i3);
            if ((bQ < 48 || bQ > 57) && ((bQ < 97 || bQ > 102) && (bQ < 65 || bQ > 70))) {
                if (i3 != 0) {
                    break;
                }
                String string = Integer.toString(bQ, zc0.a(zc0.a(16)));
                vc0.i(string, "toString(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i3 = i4;
        }
        ox3 ox3Var = this.b;
        long j = 0;
        if (ox3Var.b == 0) {
            throw new EOFException();
        }
        long j2 = 0;
        int i5 = 0;
        boolean z = false;
        while (true) {
            kd4 kd4Var = ox3Var.a;
            vc0.d(kd4Var);
            byte[] bArr = kd4Var.a;
            long j3 = j;
            int i6 = kd4Var.b;
            int i7 = kd4Var.c;
            while (i6 < i7) {
                byte b2 = bArr[i6];
                if (b2 < 48 || b2 > 57) {
                    if (b2 >= 97 && b2 <= 102) {
                        i2 = b2 - 87;
                    } else {
                        if (b2 < b || b2 > 70) {
                            z = true;
                            if (i5 != 0) {
                                break;
                            }
                            char[] cArr = br0.a;
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b2 >> 4) & 15], cArr[b2 & 15]})));
                        }
                        i = b2 - 55;
                    }
                    if ((j2 & (-1152921504606846976L)) == j3) {
                        ox3 ox3VarB0 = new ox3().z0(j2).b0(b2);
                        throw new NumberFormatException("Number too large: ".concat(ox3VarB0.w(ox3VarB0.b, hn0.a)));
                    }
                    j2 = (j2 << 4) | ((long) i);
                    i6++;
                    i5++;
                    b = 65;
                } else {
                    i2 = b2 - 48;
                }
                i = i2;
                if ((j2 & (-1152921504606846976L)) == j3) {
                    ox3 ox3VarB1 = new ox3().z0(j2).b0(b2);
                    throw new NumberFormatException("Number too large: ".concat(ox3VarB1.w(ox3VarB1.b, hn0.a)));
                }
                j2 = (j2 << 4) | ((long) i);
                i6++;
                i5++;
                b = 65;
            }
            if (i6 == i7) {
                ox3Var.a = kd4Var.a();
                jp4.b(kd4Var);
            } else {
                kd4Var.b = i6;
            }
            if (z || ox3Var.a == null) {
                ox3Var.b -= (long) i5;
                return j2;
            }
            j = j3;
            b = 65;
        }
    }

    public final long a(byte b, long j, long j2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j2) {
            throw new IllegalArgumentException(jx.a("fromIndex=0 toIndex=", j2).toString());
        }
        long jMax = 0;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jB = this.b.b(b2, jMax, j3);
            if (jB != -1) {
                return jB;
            }
            ox3 ox3Var = this.b;
            long j4 = ox3Var.b;
            if (j4 >= j3 || this.a.c2(8192L, ox3Var) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    public final String b(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("limit < 0: ", j).toString());
        }
        long j2 = j == LongCompanionObject.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return og0.a(jA, this.b);
        }
        if (j2 < LongCompanionObject.MAX_VALUE && u(j2) && this.b.Q(j2 - 1) == 13 && u(j2 + 1) && this.b.Q(j2) == 10) {
            return og0.a(j2, this.b);
        }
        ox3 ox3Var = new ox3();
        ox3 ox3Var2 = this.b;
        ox3Var2.K(ox3Var, 0L, Math.min(32, ox3Var2.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b.b, j) + " content=" + ox3Var.j0(ox3Var.b).i() + (char) 8230);
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) {
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        ox3 ox3Var2 = this.b;
        if (ox3Var2.b == 0 && this.a.c2(8192L, ox3Var2) == -1) {
            return -1L;
        }
        return this.b.c2(Math.min(j, this.b.b), ox3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        ox3 ox3Var = this.b;
        ox3Var.v0(ox3Var.b);
    }

    @Override // com.snap.camerakit.internal.lu4
    public final byte[] h() {
        this.b.O(this.a);
        ox3 ox3Var = this.b;
        return ox3Var.d0(ox3Var.b);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // com.snap.camerakit.internal.lu4
    public final InputStream m() {
        return new zu0(this);
    }

    public final boolean n() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.b.J0() && this.a.c2(8192L, this.b) == -1;
    }

    public final void q(long j, ox3 ox3Var) throws EOFException {
        try {
            w(j);
            ox3 ox3Var2 = this.b;
            long j2 = ox3Var2.b;
            if (j2 >= j) {
                ox3Var.Z1(j, ox3Var2);
            } else {
                ox3Var.Z1(j2, ox3Var2);
                throw new EOFException();
            }
        } catch (EOFException e) {
            ox3Var.O(this.b);
            throw e;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        vc0.j(byteBuffer, "sink");
        ox3 ox3Var = this.b;
        if (ox3Var.b == 0 && this.a.c2(8192L, ox3Var) == -1) {
            return -1;
        }
        return this.b.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    public final boolean u(long j) {
        ox3 ox3Var;
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            ox3Var = this.b;
            if (ox3Var.b >= j) {
                return true;
            }
        } while (this.a.c2(8192L, ox3Var) != -1);
        return false;
    }

    public final void w(long j) {
        if (!u(j)) {
            throw new EOFException();
        }
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.a.a();
    }
}
