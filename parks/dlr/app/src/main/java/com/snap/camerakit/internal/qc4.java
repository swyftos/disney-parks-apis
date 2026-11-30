package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qc4 {
    public final jr3 a;
    public int b;
    public int c;
    public int d = 0;

    public qc4(jr3 jr3Var) {
        Charset charset = bh5.a;
        this.a = jr3Var;
        jr3Var.c = this;
    }

    public static void l(int i) throws hr1 {
        if ((i & 3) != 0) {
            throw new hr1("Failed to parse the message.");
        }
    }

    public static void n(int i) throws hr1 {
        if ((i & 7) != 0) {
            throw new hr1("Failed to parse the message.");
        }
    }

    public final int a() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.x();
        }
        int i2 = this.b;
        return (i2 == 0 || i2 == this.c) ? IntCompanionObject.MAX_VALUE : i2 >>> 3;
    }

    public final Object b(a85 a85Var, Class cls, lj ljVar) throws hr1 {
        switch (e24.a[a85Var.ordinal()]) {
            case 1:
                h(0);
                return Boolean.valueOf(this.a.g());
            case 2:
                h(2);
                return this.a.i();
            case 3:
                h(1);
                return Double.valueOf(this.a.j());
            case 4:
                h(0);
                return Integer.valueOf(this.a.l());
            case 5:
                h(5);
                return Integer.valueOf(this.a.m());
            case 6:
                h(1);
                return Long.valueOf(this.a.n());
            case 7:
                h(5);
                return Float.valueOf(this.a.o());
            case 8:
                h(0);
                return Integer.valueOf(this.a.p());
            case 9:
                h(0);
                return Long.valueOf(this.a.q());
            case 10:
                h(2);
                f32 f32VarA = xo.c.a(cls);
                sm1 sm1VarA = f32VarA.a();
                i(sm1VarA, f32VarA, ljVar);
                f32VarA.b(sm1VarA);
                return sm1VarA;
            case 11:
                h(5);
                return Integer.valueOf(this.a.r());
            case 12:
                h(1);
                return Long.valueOf(this.a.s());
            case 13:
                h(0);
                return Integer.valueOf(this.a.t());
            case 14:
                h(0);
                return Long.valueOf(this.a.u());
            case 15:
                h(2);
                return this.a.w();
            case 16:
                h(0);
                return Integer.valueOf(this.a.y());
            case 17:
                h(0);
                return Long.valueOf(this.a.z());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void c(int i) throws hr1 {
        if (this.a.a() != i) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final void d(t40 t40Var, f32 f32Var, lj ljVar) throws dh1 {
        h(3);
        e(t40Var, f32Var, ljVar);
    }

    public final void e(Object obj, f32 f32Var, lj ljVar) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            f32Var.d(obj, this, ljVar);
            if (this.b != this.c) {
                throw new hr1("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public final void f(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof gu0)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.g()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Boolean.valueOf(this.a.g()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        gu0 gu0Var = (gu0) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                gu0Var.e(this.a.g());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            gu0Var.e(this.a.g());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void g(List list, boolean z) throws dh1 {
        String strV;
        int iX;
        int iX2;
        if ((this.b & 7) != 2) {
            int i = hr1.b;
            throw new dh1();
        }
        if ((list instanceof ap4) && !z) {
            ap4 ap4Var = (ap4) list;
            do {
                h(2);
                ap4Var.J0(this.a.i());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        do {
            if (z) {
                h(2);
                strV = this.a.w();
            } else {
                h(2);
                strV = this.a.v();
            }
            list.add(strV);
            if (this.a.e()) {
                return;
            } else {
                iX = this.a.x();
            }
        } while (iX == this.b);
        this.d = iX;
    }

    public final void h(int i) throws dh1 {
        if ((this.b & 7) == i) {
            return;
        }
        int i2 = hr1.b;
        throw new dh1();
    }

    public final void i(Object obj, f32 f32Var, lj ljVar) throws hr1 {
        int iY = this.a.y();
        jr3 jr3Var = this.a;
        if (jr3Var.a >= jr3Var.b) {
            throw new hr1("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iH = jr3Var.h(iY);
        this.a.a++;
        f32Var.d(obj, this, ljVar);
        this.a.c(0);
        jr3 jr3Var2 = this.a;
        jr3Var2.a--;
        jr3Var2.f(iH);
    }

    public final void j(List list) throws dh1 {
        int iX;
        if ((this.b & 7) != 2) {
            int i = hr1.b;
            throw new dh1();
        }
        do {
            h(2);
            list.add(this.a.i());
            if (this.a.e()) {
                return;
            } else {
                iX = this.a.x();
            }
        } while (iX == this.b);
        this.d = iX;
    }

    public final boolean k() {
        int i;
        if (this.a.e() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.k(i);
    }

    public final void m(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof xq1)) {
            int i = this.b & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(this.a.j()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iY = this.a.y();
            n(iY);
            int iA = this.a.a() + iY;
            do {
                list.add(Double.valueOf(this.a.j()));
            } while (this.a.a() < iA);
            return;
        }
        xq1 xq1Var = (xq1) list;
        int i3 = this.b & 7;
        if (i3 == 1) {
            do {
                xq1Var.e(this.a.j());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iY2 = this.a.y();
        n(iY2);
        int iA2 = this.a.a() + iY2;
        do {
            xq1Var.e(this.a.j());
        } while (this.a.a() < iA2);
    }

    public final void o(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof q61)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.l()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Integer.valueOf(this.a.l()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        q61 q61Var = (q61) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                q61Var.e(this.a.l());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            q61Var.e(this.a.l());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void p(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof q61)) {
            int i = this.b & 7;
            if (i == 2) {
                int iY = this.a.y();
                l(iY);
                int iA = this.a.a() + iY;
                do {
                    list.add(Integer.valueOf(this.a.m()));
                } while (this.a.a() < iA);
                return;
            }
            if (i != 5) {
                int i2 = hr1.b;
                throw new dh1();
            }
            do {
                list.add(Integer.valueOf(this.a.m()));
                if (this.a.e()) {
                    return;
                } else {
                    iX = this.a.x();
                }
            } while (iX == this.b);
            this.d = iX;
            return;
        }
        q61 q61Var = (q61) list;
        int i3 = this.b & 7;
        if (i3 == 2) {
            int iY2 = this.a.y();
            l(iY2);
            int iA2 = this.a.a() + iY2;
            do {
                q61Var.e(this.a.m());
            } while (this.a.a() < iA2);
            return;
        }
        if (i3 != 5) {
            int i4 = hr1.b;
            throw new dh1();
        }
        do {
            q61Var.e(this.a.m());
            if (this.a.e()) {
                return;
            } else {
                iX2 = this.a.x();
            }
        } while (iX2 == this.b);
        this.d = iX2;
    }

    public final void q(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof a31)) {
            int i = this.b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.a.n()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iY = this.a.y();
            n(iY);
            int iA = this.a.a() + iY;
            do {
                list.add(Long.valueOf(this.a.n()));
            } while (this.a.a() < iA);
            return;
        }
        a31 a31Var = (a31) list;
        int i3 = this.b & 7;
        if (i3 == 1) {
            do {
                a31Var.e(this.a.n());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iY2 = this.a.y();
        n(iY2);
        int iA2 = this.a.a() + iY2;
        do {
            a31Var.e(this.a.n());
        } while (this.a.a() < iA2);
    }

    public final void r(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof ck1)) {
            int i = this.b & 7;
            if (i == 2) {
                int iY = this.a.y();
                l(iY);
                int iA = this.a.a() + iY;
                do {
                    list.add(Float.valueOf(this.a.o()));
                } while (this.a.a() < iA);
                return;
            }
            if (i != 5) {
                int i2 = hr1.b;
                throw new dh1();
            }
            do {
                list.add(Float.valueOf(this.a.o()));
                if (this.a.e()) {
                    return;
                } else {
                    iX = this.a.x();
                }
            } while (iX == this.b);
            this.d = iX;
            return;
        }
        ck1 ck1Var = (ck1) list;
        int i3 = this.b & 7;
        if (i3 == 2) {
            int iY2 = this.a.y();
            l(iY2);
            int iA2 = this.a.a() + iY2;
            do {
                ck1Var.e(this.a.o());
            } while (this.a.a() < iA2);
            return;
        }
        if (i3 != 5) {
            int i4 = hr1.b;
            throw new dh1();
        }
        do {
            ck1Var.e(this.a.o());
            if (this.a.e()) {
                return;
            } else {
                iX2 = this.a.x();
            }
        } while (iX2 == this.b);
        this.d = iX2;
    }

    public final void s(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof q61)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.p()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Integer.valueOf(this.a.p()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        q61 q61Var = (q61) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                q61Var.e(this.a.p());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            q61Var.e(this.a.p());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void t(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof a31)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.a.q()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Long.valueOf(this.a.q()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        a31 a31Var = (a31) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                a31Var.e(this.a.q());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            a31Var.e(this.a.q());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void u(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof q61)) {
            int i = this.b & 7;
            if (i == 2) {
                int iY = this.a.y();
                l(iY);
                int iA = this.a.a() + iY;
                do {
                    list.add(Integer.valueOf(this.a.r()));
                } while (this.a.a() < iA);
                return;
            }
            if (i != 5) {
                int i2 = hr1.b;
                throw new dh1();
            }
            do {
                list.add(Integer.valueOf(this.a.r()));
                if (this.a.e()) {
                    return;
                } else {
                    iX = this.a.x();
                }
            } while (iX == this.b);
            this.d = iX;
            return;
        }
        q61 q61Var = (q61) list;
        int i3 = this.b & 7;
        if (i3 == 2) {
            int iY2 = this.a.y();
            l(iY2);
            int iA2 = this.a.a() + iY2;
            do {
                q61Var.e(this.a.r());
            } while (this.a.a() < iA2);
            return;
        }
        if (i3 != 5) {
            int i4 = hr1.b;
            throw new dh1();
        }
        do {
            q61Var.e(this.a.r());
            if (this.a.e()) {
                return;
            } else {
                iX2 = this.a.x();
            }
        } while (iX2 == this.b);
        this.d = iX2;
    }

    public final void v(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof a31)) {
            int i = this.b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.a.s()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iY = this.a.y();
            n(iY);
            int iA = this.a.a() + iY;
            do {
                list.add(Long.valueOf(this.a.s()));
            } while (this.a.a() < iA);
            return;
        }
        a31 a31Var = (a31) list;
        int i3 = this.b & 7;
        if (i3 == 1) {
            do {
                a31Var.e(this.a.s());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iY2 = this.a.y();
        n(iY2);
        int iA2 = this.a.a() + iY2;
        do {
            a31Var.e(this.a.s());
        } while (this.a.a() < iA2);
    }

    public final void w(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof q61)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.t()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Integer.valueOf(this.a.t()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        q61 q61Var = (q61) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                q61Var.e(this.a.t());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            q61Var.e(this.a.t());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void x(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof a31)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.a.u()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Long.valueOf(this.a.u()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        a31 a31Var = (a31) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                a31Var.e(this.a.u());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            a31Var.e(this.a.u());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void y(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof q61)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.a.y()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Integer.valueOf(this.a.y()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        q61 q61Var = (q61) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                q61Var.e(this.a.y());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            q61Var.e(this.a.y());
        } while (this.a.a() < iA2);
        c(iA2);
    }

    public final void z(List list) throws hr1 {
        int iX;
        int iX2;
        if (!(list instanceof a31)) {
            int i = this.b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.a.z()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iX = this.a.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i != 2) {
                int i2 = hr1.b;
                throw new dh1();
            }
            int iA = this.a.a() + this.a.y();
            do {
                list.add(Long.valueOf(this.a.z()));
            } while (this.a.a() < iA);
            c(iA);
            return;
        }
        a31 a31Var = (a31) list;
        int i3 = this.b & 7;
        if (i3 == 0) {
            do {
                a31Var.e(this.a.z());
                if (this.a.e()) {
                    return;
                } else {
                    iX2 = this.a.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i3 != 2) {
            int i4 = hr1.b;
            throw new dh1();
        }
        int iA2 = this.a.a() + this.a.y();
        do {
            a31Var.e(this.a.z());
        } while (this.a.a() < iA2);
        c(iA2);
    }
}
