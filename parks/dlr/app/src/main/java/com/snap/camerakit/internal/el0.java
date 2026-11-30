package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class el0 implements Closeable {
    public static final Logger f = Logger.getLogger(uf.class.getName());
    public final lk0 a;
    public final ox3 b;
    public int c;
    public boolean d;
    public final cj2 e;

    public el0(lk0 lk0Var) {
        vc0.j(lk0Var, "sink");
        this.a = lk0Var;
        ox3 ox3Var = new ox3();
        this.b = ox3Var;
        this.c = 16384;
        this.e = new cj2(ox3Var);
    }

    public final synchronized void M0(boolean z, int i, ox3 ox3Var, int i2) {
        if (this.d) {
            throw new IOException("closed");
        }
        a(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            lk0 lk0Var = this.a;
            vc0.d(ox3Var);
            lk0Var.Z1(i2, ox3Var);
        }
    }

    public final void a(int i, int i2, int i3, int i4) {
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(uf.a(false, i, i2, i3, i4));
        }
        if (i2 > this.c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.c + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(ue5.a(i, "reserved bit set: ").toString());
        }
        lk0 lk0Var = this.a;
        byte[] bArr = bf3.a;
        vc0.j(lk0Var, "<this>");
        lk0Var.b((i2 >>> 16) & 255);
        lk0Var.b((i2 >>> 8) & 255);
        lk0Var.b(i2 & 255);
        this.a.b(i3 & 255);
        this.a.b(i4 & 255);
        this.a.q(i & IntCompanionObject.MAX_VALUE);
    }

    public final synchronized void b(int i, ql2 ql2Var) {
        vc0.j(ql2Var, "errorCode");
        if (this.d) {
            throw new IOException("closed");
        }
        if (ql2Var.a() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        a(i, 4, 3, 0);
        this.a.q(ql2Var.a());
        this.a.flush();
    }

    public final synchronized void b1(int i, int i2, boolean z) {
        if (this.d) {
            throw new IOException("closed");
        }
        a(0, 8, 6, z ? 1 : 0);
        this.a.q(i);
        this.a.q(i2);
        this.a.flush();
    }

    public final synchronized void c(int i, ql2 ql2Var, byte[] bArr) {
        vc0.j(ql2Var, "errorCode");
        if (this.d) {
            throw new IOException("closed");
        }
        if (ql2Var.a() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        a(0, bArr.length + 8, 7, 0);
        this.a.q(i);
        this.a.q(ql2Var.a());
        if (bArr.length != 0) {
            this.a.c(bArr);
        }
        this.a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.d = true;
        this.a.close();
    }

    public final synchronized void d(int i, long j) {
        if (this.d) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(jx.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ", j).toString());
        }
        a(i, 4, 8, 0);
        this.a.q((int) j);
        this.a.flush();
    }

    public final synchronized void flush() {
        if (this.d) {
            throw new IOException("closed");
        }
        this.a.flush();
    }

    public final synchronized void m(a46 a46Var) {
        try {
            vc0.j(a46Var, "peerSettings");
            if (this.d) {
                throw new IOException("closed");
            }
            int i = this.c;
            int i2 = a46Var.a;
            if ((i2 & 32) != 0) {
                i = a46Var.b[5];
            }
            this.c = i;
            int i3 = i2 & 2;
            if ((i3 != 0 ? a46Var.b[1] : -1) != -1) {
                cj2 cj2Var = this.e;
                int i4 = i3 != 0 ? a46Var.b[1] : -1;
                cj2Var.getClass();
                int iMin = Math.min(i4, 16384);
                int i5 = cj2Var.e;
                if (i5 != iMin) {
                    if (iMin < i5) {
                        cj2Var.c = Math.min(cj2Var.c, iMin);
                    }
                    cj2Var.d = true;
                    cj2Var.e = iMin;
                    int i6 = cj2Var.i;
                    if (iMin < i6) {
                        if (iMin == 0) {
                            v45[] v45VarArr = cj2Var.f;
                            Arrays.fill(v45VarArr, 0, v45VarArr.length, (Object) null);
                            cj2Var.g = cj2Var.f.length - 1;
                            cj2Var.h = 0;
                            cj2Var.i = 0;
                        } else {
                            cj2Var.a(i6 - iMin);
                        }
                    }
                }
            }
            a(0, 0, 4, 1);
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n(a46 a46Var) {
        int i;
        try {
            vc0.j(a46Var, "settings");
            if (this.d) {
                throw new IOException("closed");
            }
            int i2 = 0;
            a(0, Integer.bitCount(a46Var.a) * 6, 4, 0);
            while (i2 < 10) {
                if (((1 << i2) & a46Var.a) != 0) {
                    if (i2 != 4) {
                        i = i2 != 7 ? i2 : 4;
                    } else {
                        i = 3;
                    }
                    this.a.u(i);
                    this.a.q(a46Var.b[i2]);
                }
                i2++;
            }
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    public final synchronized void q(boolean z, int i, ArrayList arrayList) {
        int length;
        int length2;
        try {
            if (this.d) {
                throw new IOException("closed");
            }
            cj2 cj2Var = this.e;
            if (cj2Var.d) {
                int i2 = cj2Var.c;
                if (i2 < cj2Var.e) {
                    cj2Var.b(i2, 31, 32);
                }
                cj2Var.d = false;
                cj2Var.c = IntCompanionObject.MAX_VALUE;
                cj2Var.b(cj2Var.e, 31, 32);
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                v45 v45Var = (v45) arrayList.get(i3);
                yn3 yn3VarK = v45Var.a.k();
                yn3 yn3Var = v45Var.b;
                Integer num = (Integer) k33.b.get(yn3VarK);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        v45[] v45VarArr = k33.a;
                        if (vc0.f(v45VarArr[iIntValue].b, yn3Var)) {
                            length = length2;
                        } else if (vc0.f(v45VarArr[length2].b, yn3Var)) {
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
                    int length3 = cj2Var.f.length;
                    for (int i4 = cj2Var.g + 1; i4 < length3; i4++) {
                        v45 v45Var2 = cj2Var.f[i4];
                        vc0.d(v45Var2);
                        if (vc0.f(v45Var2.a, yn3VarK)) {
                            v45 v45Var3 = cj2Var.f[i4];
                            vc0.d(v45Var3);
                            if (vc0.f(v45Var3.b, yn3Var)) {
                                length2 = (i4 - cj2Var.g) + k33.a.length;
                                break;
                            } else if (length == -1) {
                                length = (i4 - cj2Var.g) + k33.a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    cj2Var.b(length2, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER, n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                } else if (length == -1) {
                    cj2Var.b.b0(64);
                    cj2Var.c(yn3VarK);
                    cj2Var.c(yn3Var);
                    cj2Var.d(v45Var);
                } else {
                    yn3 yn3Var2 = v45.d;
                    yn3VarK.getClass();
                    vc0.j(yn3Var2, "prefix");
                    if (!yn3VarK.g(yn3Var2.h(), yn3Var2) || vc0.f(v45.i, yn3VarK)) {
                        cj2Var.b(length, 63, 64);
                        cj2Var.c(yn3Var);
                        cj2Var.d(v45Var);
                    } else {
                        cj2Var.b(length, 15, 0);
                        cj2Var.c(yn3Var);
                    }
                }
            }
            long j = this.b.b;
            long jMin = Math.min(this.c, j);
            int i5 = j == jMin ? 4 : 0;
            if (z) {
                i5 |= 1;
            }
            a(i, (int) jMin, 1, i5);
            this.a.Z1(jMin, this.b);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.c, j2);
                    j2 -= jMin2;
                    a(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.a.Z1(jMin2, this.b);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
