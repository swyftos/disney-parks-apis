package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s5 implements g03 {
    public final lk0 a;
    public final ox3 b;
    public final nt2 c;
    public int d;
    public boolean e;

    public s5(lk0 lk0Var) {
        this.a = lk0Var;
        ox3 ox3Var = new ox3();
        this.b = ox3Var;
        this.c = new nt2(ox3Var);
        this.d = 16384;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    @Override // com.snap.camerakit.internal.g03
    public final synchronized void B(boolean z, int i, ArrayList arrayList) {
        int length;
        int length2;
        try {
            boolean z2 = this.e;
            if (z2) {
                throw new IOException("closed");
            }
            if (z2) {
                throw new IOException("closed");
            }
            nt2 nt2Var = this.c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                se5 se5Var = (se5) arrayList.get(i2);
                yn3 yn3VarK = se5Var.a.k();
                yn3 yn3Var = se5Var.b;
                Integer num = (Integer) ld3.c.get(yn3VarK);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 < 2 || length2 > 7) {
                        length = length2;
                        length2 = -1;
                    } else {
                        se5[] se5VarArr = ld3.b;
                        if (se5VarArr[iIntValue].b.equals(yn3Var)) {
                            length = length2;
                        } else if (se5VarArr[length2].b.equals(yn3Var)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        } else {
                            length = length2;
                            length2 = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i3 = nt2Var.d + 1;
                    while (true) {
                        se5[] se5VarArr2 = nt2Var.b;
                        if (i3 >= se5VarArr2.length) {
                            break;
                        }
                        if (se5VarArr2[i3].a.equals(yn3VarK)) {
                            if (nt2Var.b[i3].b.equals(yn3Var)) {
                                length2 = (i3 - nt2Var.d) + ld3.b.length;
                                break;
                            } else if (length == -1) {
                                length = (i3 - nt2Var.d) + ld3.b.length;
                            }
                        }
                        i3++;
                    }
                }
                if (length2 != -1) {
                    nt2Var.a(length2, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER, n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                } else if (length == -1) {
                    nt2Var.a.b0(64);
                    nt2Var.b(yn3VarK);
                    nt2Var.b(yn3Var);
                    nt2Var.c(se5Var);
                } else {
                    yn3 yn3Var2 = ld3.a;
                    yn3VarK.getClass();
                    vc0.j(yn3Var2, "prefix");
                    if (!yn3VarK.g(yn3Var2.h(), yn3Var2) || se5.h.equals(yn3VarK)) {
                        nt2Var.a(length, 63, 64);
                        nt2Var.b(yn3Var);
                        nt2Var.c(se5Var);
                    } else {
                        nt2Var.a(length, 15, 0);
                        nt2Var.b(yn3Var);
                    }
                }
            }
            long j = this.b.b;
            int iMin = (int) Math.min(this.d, j);
            long j2 = iMin;
            byte b = j == j2 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            a(i, iMin, (byte) 1, b);
            this.a.Z1(j2, this.b);
            if (j > j2) {
                long j3 = j - j2;
                while (j3 > 0) {
                    int iMin2 = (int) Math.min(this.d, j3);
                    long j4 = iMin2;
                    j3 -= j4;
                    a(i, iMin2, (byte) 9, j3 == 0 ? (byte) 4 : (byte) 0);
                    this.a.Z1(j4, this.b);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void L0(aw2 aw2Var, byte[] bArr) {
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            if (aw2Var.httpCode == -1) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.a.q(0);
            this.a.q(aw2Var.httpCode);
            if (bArr.length > 0) {
                this.a.c(bArr);
            }
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void M0(boolean z, int i, ox3 ox3Var, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        a(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
        if (i2 > 0) {
            this.a.Z1(i2, ox3Var);
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void Y1(int i, aw2 aw2Var) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (aw2Var.httpCode == -1) {
            throw new IllegalArgumentException();
        }
        a(i, 4, (byte) 3, (byte) 0);
        this.a.q(aw2Var.httpCode);
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void Z(v0 v0Var) {
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            int i = this.d;
            if ((v0Var.a & 32) != 0) {
                i = v0Var.b[5];
            }
            this.d = i;
            a(0, 0, (byte) 4, (byte) 1);
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(int i, int i2, byte b, byte b2) {
        Logger logger = iq.a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(jz5.a(false, i, i2, b, b2));
        }
        int i3 = this.d;
        if (i2 > i3) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("FRAME_SIZE_ERROR length > " + i3 + ": " + i2);
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("reserved bit set: " + i);
        }
        lk0 lk0Var = this.a;
        lk0Var.b((i2 >>> 16) & 255);
        lk0Var.b((i2 >>> 8) & 255);
        lk0Var.b(i2 & 255);
        this.a.b(b & UByte.MAX_VALUE);
        this.a.b(b2 & UByte.MAX_VALUE);
        this.a.q(i & IntCompanionObject.MAX_VALUE);
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void b1(int i, int i2, boolean z) {
        if (this.e) {
            throw new IOException("closed");
        }
        a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.a.q(i);
        this.a.q(i2);
        this.a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.a.close();
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void d(int i, long j) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j);
        }
        a(i, 4, (byte) 8, (byte) 0);
        this.a.q((int) j);
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void flush() {
        if (this.e) {
            throw new IOException("closed");
        }
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.g03
    public final int g() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void j() {
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            Logger logger = iq.a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(">> CONNECTION " + iq.b.i());
            }
            this.a.c(iq.b.l());
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.g03
    public final synchronized void j1(v0 v0Var) {
        int i;
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            int i2 = 0;
            a(0, Integer.bitCount(v0Var.a) * 6, (byte) 4, (byte) 0);
            while (i2 < 10) {
                if (v0Var.b(i2)) {
                    if (i2 == 4) {
                        i = 3;
                    } else {
                        i = i2 == 7 ? 4 : i2;
                    }
                    this.a.u(i);
                    this.a.q(v0Var.b[i2]);
                }
                i2++;
            }
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }
}
