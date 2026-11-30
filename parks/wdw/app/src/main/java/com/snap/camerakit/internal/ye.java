package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.UShort;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes31.dex */
public final class ye implements f25 {
    public byte a;
    public final t41 b;
    public final Inflater c;
    public final e7 d;
    public final CRC32 e;

    public ye(f25 f25Var) {
        vc0.j(f25Var, "source");
        t41 t41Var = new t41(f25Var);
        this.b = t41Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new e7(t41Var, inflater);
        this.e = new CRC32();
    }

    @Override // com.snap.camerakit.internal.f25
    public final long W1(long j, ox3 ox3Var) throws IOException {
        long j2;
        long j3;
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            this.b.F(10L);
            byte bU = this.b.b.U(3L);
            boolean z = ((bU >> 1) & 1) == 1;
            if (z) {
                b(this.b.b, 0L, 10L);
            }
            t41 t41Var = this.b;
            t41Var.F(2L);
            short sI0 = t41Var.b.I0();
            if (sI0 != 8075) {
                throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{"ID1ID2", Integer.valueOf(sI0), 8075}, 3)));
            }
            this.b.H(8L);
            if (((bU >> 2) & 1) == 1) {
                this.b.F(2L);
                if (z) {
                    j3 = 2;
                    j2 = -1;
                    b(this.b.b, 0L, 2L);
                } else {
                    j3 = 2;
                    j2 = -1;
                }
                short sI1 = this.b.b.I0();
                long j4 = ((short) (((sI1 & 255) << 8) | ((sI1 & 65280) >>> 8))) & UShort.MAX_VALUE;
                this.b.F(j4);
                if (z) {
                    b(this.b.b, 0L, j4);
                }
                this.b.H(j4);
            } else {
                j3 = 2;
                j2 = -1;
            }
            if (((bU >> 3) & 1) == 1) {
                long jA = this.b.a((byte) 0, 0L, LongCompanionObject.MAX_VALUE);
                if (jA == j2) {
                    throw new EOFException();
                }
                if (z) {
                    b(this.b.b, 0L, jA + 1);
                }
                this.b.H(jA + 1);
            }
            if (((bU >> 4) & 1) == 1) {
                long jA2 = this.b.a((byte) 0, 0L, LongCompanionObject.MAX_VALUE);
                if (jA2 == j2) {
                    throw new EOFException();
                }
                if (z) {
                    b(this.b.b, 0L, jA2 + 1);
                }
                this.b.H(jA2 + 1);
            }
            if (z) {
                t41 t41Var2 = this.b;
                t41Var2.F(j3);
                short sI2 = t41Var2.b.I0();
                short s = (short) (((sI2 & 255) << 8) | ((sI2 & 65280) >>> 8));
                short value = (short) this.e.getValue();
                if (value != s) {
                    throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{"FHCRC", Integer.valueOf(value), Integer.valueOf(s)}, 3)));
                }
                this.e.reset();
            }
            this.a = (byte) 1;
        } else {
            j2 = -1;
        }
        if (this.a == 1) {
            long j5 = ox3Var.b;
            long jW1 = this.d.W1(j, ox3Var);
            if (jW1 != j2) {
                b(ox3Var, j5, jW1);
                return jW1;
            }
            this.a = (byte) 2;
        }
        if (this.a == 2) {
            t41 t41Var3 = this.b;
            t41Var3.F(4L);
            int iH0 = t41Var3.b.H0();
            int i = ((iH0 & 255) << 24) | ((iH0 & (-16777216)) >>> 24) | ((iH0 & 16711680) >>> 8) | ((iH0 & 65280) << 8);
            int value2 = (int) this.e.getValue();
            if (value2 != i) {
                throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{"CRC", Integer.valueOf(value2), Integer.valueOf(i)}, 3)));
            }
            t41 t41Var4 = this.b;
            t41Var4.F(4L);
            int iH1 = t41Var4.b.H0();
            int i2 = ((iH1 & 255) << 24) | ((iH1 & (-16777216)) >>> 24) | ((iH1 & 16711680) >>> 8) | ((iH1 & 65280) << 8);
            int bytesWritten = (int) this.c.getBytesWritten();
            if (bytesWritten != i2) {
                throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{"ISIZE", Integer.valueOf(bytesWritten), Integer.valueOf(i2)}, 3)));
            }
            this.a = (byte) 3;
            if (!this.b.n()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return j2;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return this.b.a.a();
    }

    public final void b(ox3 ox3Var, long j, long j2) {
        kd4 kd4Var = ox3Var.a;
        vc0.d(kd4Var);
        while (true) {
            long j3 = kd4Var.c - kd4Var.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            kd4Var = kd4Var.f;
            vc0.d(kd4Var);
        }
        while (j2 > 0) {
            int i = (int) (((long) kd4Var.b) + j);
            int iMin = (int) Math.min(kd4Var.c - i, j2);
            this.e.update(kd4Var.a, i, iMin);
            j2 -= (long) iMin;
            kd4Var = kd4Var.f;
            vc0.d(kd4Var);
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }
}
