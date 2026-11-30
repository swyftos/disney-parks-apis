package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.UShort;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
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

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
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
            this.b.w(10L);
            byte bQ = this.b.b.Q(3L);
            boolean z = ((bQ >> 1) & 1) == 1;
            if (z) {
                b(this.b.b, 0L, 10L);
            }
            t41 t41Var = this.b;
            t41Var.w(2L);
            short sP0 = t41Var.b.P0();
            if (sP0 != 8075) {
                throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{"ID1ID2", Integer.valueOf(sP0), 8075}, 3)));
            }
            this.b.D(8L);
            if (((bQ >> 2) & 1) == 1) {
                this.b.w(2L);
                if (z) {
                    j3 = 2;
                    j2 = -1;
                    b(this.b.b, 0L, 2L);
                } else {
                    j3 = 2;
                    j2 = -1;
                }
                short sP1 = this.b.b.P0();
                long j4 = ((short) (((sP1 & 255) << 8) | ((sP1 & 65280) >>> 8))) & UShort.MAX_VALUE;
                this.b.w(j4);
                if (z) {
                    b(this.b.b, 0L, j4);
                }
                this.b.D(j4);
            } else {
                j3 = 2;
                j2 = -1;
            }
            if (((bQ >> 3) & 1) == 1) {
                long jA = this.b.a((byte) 0, 0L, LongCompanionObject.MAX_VALUE);
                if (jA == j2) {
                    throw new EOFException();
                }
                if (z) {
                    b(this.b.b, 0L, jA + 1);
                }
                this.b.D(jA + 1);
            }
            if (((bQ >> 4) & 1) == 1) {
                long jA2 = this.b.a((byte) 0, 0L, LongCompanionObject.MAX_VALUE);
                if (jA2 == j2) {
                    throw new EOFException();
                }
                if (z) {
                    b(this.b.b, 0L, jA2 + 1);
                }
                this.b.D(jA2 + 1);
            }
            if (z) {
                t41 t41Var2 = this.b;
                t41Var2.w(j3);
                short sP2 = t41Var2.b.P0();
                short s = (short) (((sP2 & 255) << 8) | ((sP2 & 65280) >>> 8));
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
            long jC2 = this.d.c2(j, ox3Var);
            if (jC2 != j2) {
                b(ox3Var, j5, jC2);
                return jC2;
            }
            this.a = (byte) 2;
        }
        if (this.a == 2) {
            t41 t41Var3 = this.b;
            t41Var3.w(4L);
            int iN0 = t41Var3.b.N0();
            int i = ((iN0 & 255) << 24) | ((iN0 & (-16777216)) >>> 24) | ((iN0 & 16711680) >>> 8) | ((iN0 & 65280) << 8);
            int value2 = (int) this.e.getValue();
            if (value2 != i) {
                throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{"CRC", Integer.valueOf(value2), Integer.valueOf(i)}, 3)));
            }
            t41 t41Var4 = this.b;
            t41Var4.w(4L);
            int iN1 = t41Var4.b.N0();
            int i2 = ((iN1 & 255) << 24) | ((iN1 & (-16777216)) >>> 24) | ((iN1 & 16711680) >>> 8) | ((iN1 & 65280) << 8);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }
}
