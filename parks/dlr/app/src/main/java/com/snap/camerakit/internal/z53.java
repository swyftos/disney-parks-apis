package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z53 implements Closeable {
    public final lk0 a;
    public final Random b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final ox3 f;
    public final ox3 g;
    public boolean h;
    public lw0 i;
    public final byte[] j;
    public final nc3 k;

    public z53(lk0 lk0Var, Random random, boolean z, boolean z2, long j) {
        vc0.j(lk0Var, "sink");
        this.a = lk0Var;
        this.b = random;
        this.c = z;
        this.d = z2;
        this.e = j;
        this.f = new ox3();
        this.g = lk0Var.b;
        this.j = new byte[4];
        this.k = new nc3();
    }

    public final void a(int i, yn3 yn3Var) throws EOFException {
        String strA;
        yn3 yn3VarJ0 = yn3.d;
        if (i != 0 || yn3Var != null) {
            if (i != 0) {
                if (i < 1000 || i >= 5000) {
                    strA = ue5.a(i, "Code must be in range [1000,5000): ");
                } else {
                    strA = ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) ? null : ax3.a("Code ", i, " is reserved and may not be used.");
                }
                if (strA != null) {
                    throw new IllegalArgumentException(strA.toString());
                }
            }
            ox3 ox3Var = new ox3();
            ox3Var.r0(i);
            if (yn3Var != null) {
                yn3Var.e(ox3Var, yn3Var.h());
            }
            yn3VarJ0 = ox3Var.j0(ox3Var.b);
        }
        try {
            b(8, yn3VarJ0);
        } finally {
            this.h = true;
        }
    }

    public final void b(int i, yn3 yn3Var) {
        if (this.h) {
            throw new IOException("closed");
        }
        int iH = yn3Var.h();
        if (iH > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.g.b0(i | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
        this.g.b0(iH | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
        Random random = this.b;
        byte[] bArr = this.j;
        vc0.d(bArr);
        random.nextBytes(bArr);
        ox3 ox3Var = this.g;
        byte[] bArr2 = this.j;
        ox3Var.getClass();
        vc0.j(bArr2, "source");
        ox3Var.W(bArr2, 0, bArr2.length);
        if (iH > 0) {
            ox3 ox3Var2 = this.g;
            long j = ox3Var2.b;
            yn3Var.e(ox3Var2, yn3Var.h());
            ox3 ox3Var3 = this.g;
            nc3 nc3Var = this.k;
            vc0.d(nc3Var);
            ox3Var3.c(nc3Var);
            this.k.c(j);
            fd0.a(this.k, this.j);
            this.k.close();
        }
        this.a.flush();
    }

    public final void c(int i, yn3 yn3Var) throws IllegalAccessException, IOException, InvocationTargetException {
        long j;
        if (this.h) {
            throw new IOException("closed");
        }
        ox3 ox3Var = this.f;
        byte[] bArr = yn3Var.a;
        ox3Var.W(bArr, 0, bArr.length);
        int i2 = i | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
        if (!this.c || yn3Var.a.length < this.e) {
            j = 0;
        } else {
            lw0 lw0Var = this.i;
            if (lw0Var == null) {
                lw0Var = new lw0(this.d);
                this.i = lw0Var;
            }
            ox3 ox3Var2 = this.f;
            if (lw0Var.b.b != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (lw0Var.a) {
                lw0Var.c.reset();
            }
            lw0Var.d.Z1(ox3Var2.b, ox3Var2);
            mf mfVar = lw0Var.d;
            mfVar.b(true);
            mfVar.a.flush();
            ox3 ox3Var3 = lw0Var.b;
            yn3 yn3Var2 = c61.a;
            long j2 = ox3Var3.b;
            byte[] bArr2 = yn3Var2.a;
            long length = j2 - ((long) bArr2.length);
            int length2 = bArr2.length;
            if (length < 0 || length2 < 0) {
                j = 0;
            } else {
                j = 0;
                if (j2 - length >= length2 && bArr2.length >= length2) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            ox3 ox3Var4 = lw0Var.b;
                            long j3 = ox3Var4.b - ((long) 4);
                            nc3 nc3VarC = ox3Var4.c(ya1.a);
                            try {
                                nc3VarC.b(j3);
                                wd0.a(nc3VarC, null);
                                break;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    wd0.a(nc3VarC, th);
                                    throw th2;
                                }
                            }
                        }
                        if (ox3Var3.Q(((long) i3) + length) == yn3Var2.a[i3]) {
                            i3++;
                        }
                    }
                }
                ox3 ox3Var5 = lw0Var.b;
                ox3Var2.Z1(ox3Var5.b, ox3Var5);
                i2 = i | n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER;
            }
            lw0Var.b.b0(0);
            ox3 ox3Var6 = lw0Var.b;
            ox3Var2.Z1(ox3Var6.b, ox3Var6);
            i2 = i | n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER;
        }
        long j4 = this.f.b;
        this.g.b0(i2);
        if (j4 <= 125) {
            this.g.b0(((int) j4) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
        } else if (j4 <= 65535) {
            this.g.b0(n36.LENSSTUDIO_MATERIALNODE_FAVORITE_FIELD_NUMBER);
            this.g.r0((int) j4);
        } else {
            this.g.b0(255);
            ox3 ox3Var7 = this.g;
            kd4 kd4VarY = ox3Var7.Y(8);
            byte[] bArr3 = kd4VarY.a;
            int i4 = kd4VarY.c;
            bArr3[i4] = (byte) ((j4 >>> 56) & 255);
            bArr3[i4 + 1] = (byte) ((j4 >>> 48) & 255);
            bArr3[i4 + 2] = (byte) ((j4 >>> 40) & 255);
            bArr3[i4 + 3] = (byte) ((j4 >>> 32) & 255);
            bArr3[i4 + 4] = (byte) ((j4 >>> 24) & 255);
            bArr3[i4 + 5] = (byte) ((j4 >>> 16) & 255);
            bArr3[i4 + 6] = (byte) ((j4 >>> 8) & 255);
            bArr3[i4 + 7] = (byte) (j4 & 255);
            kd4VarY.c = i4 + 8;
            ox3Var7.b += 8;
        }
        Random random = this.b;
        byte[] bArr4 = this.j;
        vc0.d(bArr4);
        random.nextBytes(bArr4);
        ox3 ox3Var8 = this.g;
        byte[] bArr5 = this.j;
        ox3Var8.getClass();
        vc0.j(bArr5, "source");
        ox3Var8.W(bArr5, 0, bArr5.length);
        if (j4 > j) {
            ox3 ox3Var9 = this.f;
            nc3 nc3Var = this.k;
            vc0.d(nc3Var);
            ox3Var9.c(nc3Var);
            this.k.c(j);
            fd0.a(this.k, this.j);
            this.k.close();
        }
        this.g.Z1(j4, this.f);
        lk0 lk0Var = this.a;
        if (lk0Var.c) {
            throw new IllegalStateException("closed");
        }
        ox3 ox3Var10 = lk0Var.b;
        long j5 = ox3Var10.b;
        if (j5 > 0) {
            lk0Var.a.Z1(j5, ox3Var10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        lw0 lw0Var = this.i;
        if (lw0Var != null) {
            lw0Var.d.close();
        }
    }
}
