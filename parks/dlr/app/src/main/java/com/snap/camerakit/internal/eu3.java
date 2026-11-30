package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eu3 implements f95 {
    public ct5 a;
    public vm1 b;
    public boolean c;

    static {
        new x() { // from class: com.snap.camerakit.internal.du3
            @Override // com.snap.camerakit.internal.x
            public final f95[] a() {
                return eu3.f();
            }
        };
    }

    public static /* synthetic */ f95[] f() {
        return new f95[]{new eu3()};
    }

    @Override // com.snap.camerakit.internal.f95
    public final void a(ct5 ct5Var) {
        this.a = ct5Var;
    }

    public final boolean b(fj5 fj5Var) {
        boolean zC;
        boolean zEquals;
        fh4 fh4Var = new fh4();
        if (fh4Var.b(fj5Var, true) && (fh4Var.a & 2) == 2) {
            int iMin = Math.min(fh4Var.e, 8);
            t70 t70Var = new t70(iMin);
            ((h23) fj5Var).g(t70Var.a, 0, iMin, false);
            t70Var.l(0);
            if (t70Var.c - t70Var.b >= 5 && t70Var.p() == 127 && t70Var.q() == 1179402563) {
                this.b = new dv();
            } else {
                t70Var.l(0);
                try {
                    zC = ls.c(1, t70Var, true);
                } catch (z11 unused) {
                    zC = false;
                }
                if (zC) {
                    this.b = new k16();
                } else {
                    t70Var.l(0);
                    int i = t70Var.c - t70Var.b;
                    byte[] bArr = d62.o;
                    if (i < 8) {
                        zEquals = false;
                    } else {
                        byte[] bArr2 = new byte[8];
                        t70Var.d(bArr2, 0, 8);
                        zEquals = Arrays.equals(bArr2, bArr);
                    }
                    if (zEquals) {
                        this.b = new d62();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.f95
    public final boolean c(h23 h23Var) {
        try {
            return b(h23Var);
        } catch (z11 unused) {
            return false;
        }
    }

    @Override // com.snap.camerakit.internal.f95
    public final int d(fj5 fj5Var, rd rdVar) throws z11, EOFException, InterruptedIOException {
        if (this.a == null) {
            throw new IllegalStateException();
        }
        if (this.b == null) {
            if (!b(fj5Var)) {
                throw new z11("Failed to determine bitstream type", null, true, 1);
            }
            ((h23) fj5Var).f = 0;
        }
        if (!this.c) {
            a84 a84Var = (a84) this.a;
            a84Var.getClass();
            m63 m63VarE = a84Var.e(new an3(0, false));
            ((a84) this.a).o();
            vm1 vm1Var = this.b;
            vm1Var.c = this.a;
            vm1Var.b = m63VarE;
            vm1Var.c(true);
            this.c = true;
        }
        vm1 vm1Var2 = this.b;
        if (vm1Var2.b == null) {
            throw new IllegalStateException();
        }
        int i = up3.a;
        int i2 = vm1Var2.h;
        if (i2 == 0) {
            while (vm1Var2.a.b(fj5Var)) {
                h23 h23Var = (h23) fj5Var;
                long j = h23Var.d;
                long j2 = vm1Var2.f;
                vm1Var2.k = j - j2;
                if (!vm1Var2.d(vm1Var2.a.b, j2, vm1Var2.j)) {
                    th4 th4Var = vm1Var2.j.a;
                    vm1Var2.i = th4Var.z;
                    if (!vm1Var2.m) {
                        vm1Var2.b.a(th4Var);
                        vm1Var2.m = true;
                    }
                    nk nkVar = vm1Var2.j.b;
                    if (nkVar == null) {
                        long j3 = h23Var.c;
                        if (j3 == -1) {
                            vm1Var2.d = new qc1();
                        } else {
                            fh4 fh4Var = vm1Var2.a.a;
                            vm1Var2.d = new ol(vm1Var2, vm1Var2.f, j3, fh4Var.d + fh4Var.e, fh4Var.b, (fh4Var.a & 4) != 0);
                        }
                        vm1Var2.h = 2;
                        vm1Var2.a.a();
                        return 0;
                    }
                    vm1Var2.d = nkVar;
                    vm1Var2.h = 2;
                    vm1Var2.a.a();
                    return 0;
                }
                vm1Var2.f = h23Var.d;
            }
            vm1Var2.h = 3;
        } else {
            if (i2 == 1) {
                ((h23) fj5Var).h((int) vm1Var2.f);
                vm1Var2.h = 2;
                return 0;
            }
            if (i2 == 2) {
                long jA = vm1Var2.d.a(fj5Var);
                if (jA >= 0) {
                    rdVar.a = jA;
                    return 1;
                }
                if (jA < -1) {
                    vm1Var2.b(-(jA + 2));
                }
                if (!vm1Var2.l) {
                    bd2 bd2VarA = vm1Var2.d.a();
                    if (bd2VarA == null) {
                        throw new IllegalStateException();
                    }
                    ((a84) vm1Var2.c).m(bd2VarA);
                    vm1Var2.l = true;
                }
                if (vm1Var2.k <= 0 && !vm1Var2.a.b(fj5Var)) {
                    vm1Var2.h = 3;
                    return -1;
                }
                vm1Var2.k = 0L;
                t70 t70Var = vm1Var2.a.b;
                long jA2 = vm1Var2.a(t70Var);
                if (jA2 >= 0) {
                    long j4 = vm1Var2.g;
                    if (j4 + jA2 >= vm1Var2.e) {
                        long j5 = (j4 * 1000000) / ((long) vm1Var2.i);
                        vm1Var2.b.g(t70Var.c, t70Var);
                        vm1Var2.b.c(j5, 1, t70Var.c, 0, null);
                        vm1Var2.e = -1L;
                    }
                }
                vm1Var2.g += jA2;
                return 0;
            }
            if (i2 != 3) {
                throw new IllegalStateException();
            }
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.f95
    public final void e(long j, long j2) {
        vm1 vm1Var = this.b;
        if (vm1Var != null) {
            f54 f54Var = vm1Var.a;
            fh4 fh4Var = f54Var.a;
            fh4Var.a = 0;
            fh4Var.b = 0L;
            fh4Var.c = 0;
            fh4Var.d = 0;
            fh4Var.e = 0;
            f54Var.b.h(0);
            f54Var.c = -1;
            f54Var.e = false;
            if (j == 0) {
                vm1Var.c(!vm1Var.l);
                return;
            }
            if (vm1Var.h != 0) {
                long j3 = (((long) vm1Var.i) * j2) / 1000000;
                vm1Var.e = j3;
                fr4 fr4Var = vm1Var.d;
                int i = up3.a;
                fr4Var.a(j3);
                vm1Var.h = 2;
            }
        }
    }
}
