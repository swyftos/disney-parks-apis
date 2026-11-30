package com.snap.camerakit.internal;

import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.android.KeyboardMap;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class nr1 implements f95 {
    public ct5 a;
    public m63 b;
    public nx0 e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    static {
        new x() { // from class: com.snap.camerakit.internal.mr1
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return nr1.b();
            }
        };
    }

    public static /* synthetic */ f95[] b() {
        return new f95[]{new nr1()};
    }

    @Override // com.snap.camerakit.internal.f95
    public final void a(ct5 ct5Var) {
        this.a = ct5Var;
        a84 a84Var = (a84) ct5Var;
        a84Var.getClass();
        this.b = a84Var.e(new an3(0, false));
        a84Var.o();
    }

    @Override // com.snap.camerakit.internal.f95
    public final boolean c(h23 h23Var) {
        return nl2.b(h23Var);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0188  */
    @Override // com.snap.camerakit.internal.f95
    public final int d(fj5 fj5Var, rd rdVar) throws z11, EOFException, InterruptedIOException {
        byte[] bArr;
        int i;
        if (this.b == null) {
            throw new IllegalStateException();
        }
        int i2 = up3.a;
        int i3 = this.c;
        int iA = 4;
        if (i3 == 0) {
            h23 h23Var = (h23) fj5Var;
            if (h23Var.d != 0) {
                throw new IllegalStateException();
            }
            int i4 = this.f;
            if (i4 != -1) {
                h23Var.h(i4);
                this.c = 4;
            } else {
                if (!nl2.b(fj5Var)) {
                    throw new z11("Unsupported or unrecognized wav file type.", null, true, 1);
                }
                long j = h23Var.d;
                h23Var.h((int) ((((long) h23Var.f) + j) - j));
                this.c = 1;
            }
            return 0;
        }
        long jG = -1;
        if (i3 == 1) {
            t70 t70Var = new t70(8);
            nb2 nb2VarA = nb2.a(fj5Var, t70Var);
            if (nb2VarA.a != 1685272116) {
                ((h23) fj5Var).f = 0;
            } else {
                h23 h23Var2 = (h23) fj5Var;
                h23Var2.f(8, false);
                t70Var.l(0);
                h23Var2.g(t70Var.a, 0, 8, false);
                jG = t70Var.g();
                h23Var2.h(((int) nb2VarA.b) + 8);
            }
            this.d = jG;
            this.c = 2;
            return 0;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException();
                }
                long j2 = this.g;
                if (j2 == -1) {
                    throw new IllegalStateException();
                }
                long j3 = j2 - ((h23) fj5Var).d;
                nx0 nx0Var = this.e;
                nx0Var.getClass();
                return nx0Var.e(fj5Var, j3) ? -1 : 0;
            }
            h23 h23Var3 = (h23) fj5Var;
            h23Var3.f = 0;
            nb2 nb2VarA2 = nl2.a(1684108385, fj5Var, new t70(8));
            h23Var3.h(8);
            Pair pairCreate = Pair.create(Long.valueOf(h23Var3.d), Long.valueOf(nb2VarA2.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j4 = this.d;
            if (j4 != -1 && jLongValue == KeyboardMap.kValueMask) {
                jLongValue = j4;
            }
            long j5 = ((long) this.f) + jLongValue;
            this.g = j5;
            long j6 = h23Var3.c;
            if (j6 != -1 && j5 > j6) {
                LogInstrumentation.w("WavExtractor", "Data exceeds input length: " + this.g + ", " + j6);
                this.g = j6;
            }
            nx0 nx0Var2 = this.e;
            nx0Var2.getClass();
            nx0Var2.d(this.f, this.g);
            this.c = 4;
            return 0;
        }
        t70 t70Var2 = new t70(16);
        nb2 nb2VarA3 = nl2.a(1718449184, fj5Var, t70Var2);
        if (nb2VarA3.b < 16) {
            throw new IllegalStateException();
        }
        h23 h23Var4 = (h23) fj5Var;
        h23Var4.g(t70Var2.a, 0, 16, false);
        t70Var2.l(0);
        int iK = t70Var2.k();
        int iK2 = t70Var2.k();
        int iE = t70Var2.e();
        if (iE < 0) {
            throw new IllegalStateException(ue5.a(iE, "Top bit not zero: "));
        }
        int iE2 = t70Var2.e();
        if (iE2 < 0) {
            throw new IllegalStateException(ue5.a(iE2, "Top bit not zero: "));
        }
        int iK3 = t70Var2.k();
        int iK4 = t70Var2.k();
        int i5 = ((int) nb2VarA3.b) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            h23Var4.g(bArr, 0, i5, false);
        } else {
            bArr = up3.f;
        }
        byte[] bArr2 = bArr;
        long j7 = h23Var4.d;
        h23Var4.h((int) ((((long) h23Var4.f) + j7) - j7));
        m12 m12Var = new m12(iK, iK2, iE, iK3, iK4, bArr2);
        if (iK == 17) {
            this.e = new gn0(this.a, this.b, m12Var);
        } else if (iK == 6) {
            this.e = new gh1(this.a, this.b, m12Var, "audio/g711-alaw", -1);
        } else if (iK == 7) {
            this.e = new gh1(this.a, this.b, m12Var, "audio/g711-mlaw", -1);
        } else {
            if (iK == 1) {
                iA = up3.a(iK4);
                i = iA;
            } else {
                if (iK != 3) {
                    if (iK == 65534) {
                        iA = up3.a(iK4);
                        i = iA;
                    }
                } else if (iK4 == 32) {
                    i = iA;
                }
                i = 0;
            }
            if (i == 0) {
                throw new z11(ue5.a(iK, "Unsupported WAV format type: "), null, false, 1);
            }
            this.e = new gh1(this.a, this.b, m12Var, "audio/raw", i);
        }
        this.c = 3;
        return 0;
    }

    @Override // com.snap.camerakit.internal.f95
    public final void e(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        nx0 nx0Var = this.e;
        if (nx0Var != null) {
            nx0Var.a(j2);
        }
    }
}
