package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3019k1 implements O2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC3014j1 f29153a;

    private C3019k1(AbstractC3014j1 abstractC3014j1) {
        byte[] bArr = J1.f28800b;
        this.f29153a = abstractC3014j1;
        abstractC3014j1.f29148a = this;
    }

    public static C3019k1 L(AbstractC3014j1 abstractC3014j1) {
        C3019k1 c3019k1 = abstractC3014j1.f29148a;
        return c3019k1 != null ? c3019k1 : new C3019k1(abstractC3014j1);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void A(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof E1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        E1 e10 = (E1) list;
        if (!z10) {
            while (i11 < e10.size()) {
                this.f29153a.l(i10, e10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < e10.size(); i15++) {
            e10.d(i15);
            i14 += 4;
        }
        abstractC3014j2.y(i14);
        while (i11 < e10.size()) {
            abstractC3014j2.m(e10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void B(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof E1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.x(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iC += AbstractC3014j1.c(((Integer) list.get(i12)).intValue());
            }
            abstractC3014j1.y(iC);
            while (i11 < list.size()) {
                abstractC3014j1.y(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        E1 e10 = (E1) list;
        if (!z10) {
            while (i11 < e10.size()) {
                this.f29153a.x(i10, e10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < e10.size(); i13++) {
            iC2 += AbstractC3014j1.c(e10.d(i13));
        }
        abstractC3014j2.y(iC2);
        while (i11 < e10.size()) {
            abstractC3014j2.y(e10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void C(int i10, long j10) throws IOException {
        this.f29153a.n(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void D(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof E1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC3014j1 abstractC3014j1 = this.f29153a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    abstractC3014j1.x(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j2 = this.f29153a;
            abstractC3014j2.w(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iC += AbstractC3014j1.c((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC3014j2.y(iC);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                abstractC3014j2.y((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        E1 e10 = (E1) list;
        if (!z10) {
            while (i11 < e10.size()) {
                AbstractC3014j1 abstractC3014j3 = this.f29153a;
                int iD = e10.d(i11);
                abstractC3014j3.x(i10, (iD >> 31) ^ (iD + iD));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j4 = this.f29153a;
        abstractC3014j4.w(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < e10.size(); i13++) {
            int iD2 = e10.d(i13);
            iC2 += AbstractC3014j1.c((iD2 >> 31) ^ (iD2 + iD2));
        }
        abstractC3014j4.y(iC2);
        while (i11 < e10.size()) {
            int iD3 = e10.d(i11);
            abstractC3014j4.y((iD3 >> 31) ^ (iD3 + iD3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void E(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC2984d1;
        AbstractC3014j1 abstractC3014j1 = this.f29153a;
        if (z10) {
            abstractC3014j1.u(i10, (AbstractC2984d1) obj);
        } else {
            abstractC3014j1.t(i10, (InterfaceC2995f2) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void F(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof U1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC3014j1 abstractC3014j1 = this.f29153a;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    abstractC3014j1.z(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j2 = this.f29153a;
            abstractC3014j2.w(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iD += AbstractC3014j1.d((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC3014j2.y(iD);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                abstractC3014j2.A((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        U1 u10 = (U1) list;
        if (!z10) {
            while (i11 < u10.size()) {
                AbstractC3014j1 abstractC3014j3 = this.f29153a;
                long jD = u10.d(i11);
                abstractC3014j3.z(i10, (jD >> 63) ^ (jD + jD));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j4 = this.f29153a;
        abstractC3014j4.w(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < u10.size(); i13++) {
            long jD2 = u10.d(i13);
            iD2 += AbstractC3014j1.d((jD2 >> 63) ^ (jD2 + jD2));
        }
        abstractC3014j4.y(iD2);
        while (i11 < u10.size()) {
            long jD3 = u10.d(i11);
            abstractC3014j4.A((jD3 >> 63) ^ (jD3 + jD3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void G(int i10, List list) throws IOException {
        int i11 = 0;
        if (!(list instanceof Q1)) {
            while (i11 < list.size()) {
                this.f29153a.v(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        Q1 q10 = (Q1) list;
        while (i11 < list.size()) {
            Object objZza = q10.zza();
            if (objZza instanceof String) {
                this.f29153a.v(i10, (String) objZza);
            } else {
                this.f29153a.k(i10, (AbstractC2984d1) objZza);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void H(int i10, long j10) throws IOException {
        this.f29153a.z(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void I(int i10, Object obj, InterfaceC3045p2 interfaceC3045p2) throws IOException {
        AbstractC3014j1 abstractC3014j1 = this.f29153a;
        abstractC3014j1.w(i10, 3);
        interfaceC3045p2.h((InterfaceC2995f2) obj, abstractC3014j1.f29148a);
        abstractC3014j1.w(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void J(int i10, AbstractC2984d1 abstractC2984d1) throws IOException {
        this.f29153a.k(i10, abstractC2984d1);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void K(int i10, Object obj, InterfaceC3045p2 interfaceC3045p2) throws IOException {
        this.f29153a.s(i10, (InterfaceC2995f2) obj, interfaceC3045p2);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void a(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f29153a.k(i10, (AbstractC2984d1) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void b(int i10, boolean z10) throws IOException {
        this.f29153a.j(i10, z10);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void c(int i10, long j10) throws IOException {
        this.f29153a.z(i10, j10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.O2
    public final void d(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof S0)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.j(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.i(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        S0 s10 = (S0) list;
        if (!z10) {
            while (i11 < s10.size()) {
                this.f29153a.j(i10, s10.g(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < s10.size(); i15++) {
            s10.g(i15);
            i14++;
        }
        abstractC3014j2.y(i14);
        while (i11 < s10.size()) {
            abstractC3014j2.i(s10.g(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void e(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof E1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.p(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iD += AbstractC3014j1.d(((Integer) list.get(i12)).intValue());
            }
            abstractC3014j1.y(iD);
            while (i11 < list.size()) {
                abstractC3014j1.q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        E1 e10 = (E1) list;
        if (!z10) {
            while (i11 < e10.size()) {
                this.f29153a.p(i10, e10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < e10.size(); i13++) {
            iD2 += AbstractC3014j1.d(e10.d(i13));
        }
        abstractC3014j2.y(iD2);
        while (i11 < e10.size()) {
            abstractC3014j2.q(e10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void f(int i10, int i11) throws IOException {
        this.f29153a.p(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void g(int i10, double d10) throws IOException {
        this.f29153a.n(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void h(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof U1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.n(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.o(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        U1 u10 = (U1) list;
        if (!z10) {
            while (i11 < u10.size()) {
                this.f29153a.n(i10, u10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u10.size(); i15++) {
            u10.d(i15);
            i14 += 8;
        }
        abstractC3014j2.y(i14);
        while (i11 < u10.size()) {
            abstractC3014j2.o(u10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void i(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C3078w1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.l(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.m(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C3078w1 c3078w1 = (C3078w1) list;
        if (!z10) {
            while (i11 < c3078w1.size()) {
                this.f29153a.l(i10, Float.floatToRawIntBits(c3078w1.d(i11)));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c3078w1.size(); i15++) {
            c3078w1.d(i15);
            i14 += 4;
        }
        abstractC3014j2.y(i14);
        while (i11 < c3078w1.size()) {
            abstractC3014j2.m(Float.floatToRawIntBits(c3078w1.d(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    @Deprecated
    public final void j(int i10) throws IOException {
        this.f29153a.w(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void k(int i10, int i11) throws IOException {
        this.f29153a.l(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void l(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof E1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        E1 e10 = (E1) list;
        if (!z10) {
            while (i11 < e10.size()) {
                this.f29153a.l(i10, e10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < e10.size(); i15++) {
            e10.d(i15);
            i14 += 4;
        }
        abstractC3014j2.y(i14);
        while (i11 < e10.size()) {
            abstractC3014j2.m(e10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void m(int i10, int i11) throws IOException {
        this.f29153a.p(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void n(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof E1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.p(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iD += AbstractC3014j1.d(((Integer) list.get(i12)).intValue());
            }
            abstractC3014j1.y(iD);
            while (i11 < list.size()) {
                abstractC3014j1.q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        E1 e10 = (E1) list;
        if (!z10) {
            while (i11 < e10.size()) {
                this.f29153a.p(i10, e10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < e10.size(); i13++) {
            iD2 += AbstractC3014j1.d(e10.d(i13));
        }
        abstractC3014j2.y(iD2);
        while (i11 < e10.size()) {
            abstractC3014j2.q(e10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void o(int i10, float f10) throws IOException {
        this.f29153a.l(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void p(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof U1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.z(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iD += AbstractC3014j1.d(((Long) list.get(i12)).longValue());
            }
            abstractC3014j1.y(iD);
            while (i11 < list.size()) {
                abstractC3014j1.A(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        U1 u10 = (U1) list;
        if (!z10) {
            while (i11 < u10.size()) {
                this.f29153a.z(i10, u10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < u10.size(); i13++) {
            iD2 += AbstractC3014j1.d(u10.d(i13));
        }
        abstractC3014j2.y(iD2);
        while (i11 < u10.size()) {
            abstractC3014j2.A(u10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void q(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C3024l1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.n(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.o(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C3024l1 c3024l1 = (C3024l1) list;
        if (!z10) {
            while (i11 < c3024l1.size()) {
                this.f29153a.n(i10, Double.doubleToRawLongBits(c3024l1.d(i11)));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c3024l1.size(); i15++) {
            c3024l1.d(i15);
            i14 += 8;
        }
        abstractC3014j2.y(i14);
        while (i11 < c3024l1.size()) {
            abstractC3014j2.o(Double.doubleToRawLongBits(c3024l1.d(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void r(int i10, long j10) throws IOException {
        this.f29153a.n(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void s(int i10, String str) throws IOException {
        this.f29153a.v(i10, str);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void t(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof U1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.n(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC3014j1.y(i12);
            while (i11 < list.size()) {
                abstractC3014j1.o(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        U1 u10 = (U1) list;
        if (!z10) {
            while (i11 < u10.size()) {
                this.f29153a.n(i10, u10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u10.size(); i15++) {
            u10.d(i15);
            i14 += 8;
        }
        abstractC3014j2.y(i14);
        while (i11 < u10.size()) {
            abstractC3014j2.o(u10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void u(int i10, long j10) throws IOException {
        AbstractC3014j1 abstractC3014j1 = this.f29153a;
        abstractC3014j1.z(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void v(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof U1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f29153a.z(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC3014j1 abstractC3014j1 = this.f29153a;
            abstractC3014j1.w(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iD += AbstractC3014j1.d(((Long) list.get(i12)).longValue());
            }
            abstractC3014j1.y(iD);
            while (i11 < list.size()) {
                abstractC3014j1.A(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        U1 u10 = (U1) list;
        if (!z10) {
            while (i11 < u10.size()) {
                this.f29153a.z(i10, u10.d(i11));
                i11++;
            }
            return;
        }
        AbstractC3014j1 abstractC3014j2 = this.f29153a;
        abstractC3014j2.w(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < u10.size(); i13++) {
            iD2 += AbstractC3014j1.d(u10.d(i13));
        }
        abstractC3014j2.y(iD2);
        while (i11 < u10.size()) {
            abstractC3014j2.A(u10.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void w(int i10, int i11) throws IOException {
        this.f29153a.l(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void x(int i10, int i11) throws IOException {
        AbstractC3014j1 abstractC3014j1 = this.f29153a;
        abstractC3014j1.x(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    @Deprecated
    public final void y(int i10) throws IOException {
        this.f29153a.w(i10, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void z(int i10, int i11) throws IOException {
        this.f29153a.x(i10, i11);
    }
}
