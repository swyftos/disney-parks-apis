package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2779r3 implements InterfaceC2715i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC2773q3 f27598a;

    private C2779r3(AbstractC2773q3 abstractC2773q3) {
        Q3.f(abstractC2773q3, "output");
        this.f27598a = abstractC2773q3;
        abstractC2773q3.f27573a = this;
    }

    public static C2779r3 K(AbstractC2773q3 abstractC2773q3) {
        C2779r3 c2779r3 = abstractC2773q3.f27573a;
        return c2779r3 != null ? c2779r3 : new C2779r3(abstractC2773q3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void A(int i10, int i11) throws IOException {
        this.f27598a.t(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void B(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.m(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.n(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void C(int i10, long j10) throws IOException {
        this.f27598a.m(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void D(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.t(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iA = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iA += AbstractC2773q3.a(((Integer) list.get(i12)).intValue());
        }
        this.f27598a.u(iA);
        while (i11 < list.size()) {
            this.f27598a.u(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void E(int i10, List list) throws IOException {
        int i11 = 0;
        if (!(list instanceof U3)) {
            while (i11 < list.size()) {
                this.f27598a.r(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        U3 u10 = (U3) list;
        while (i11 < list.size()) {
            Object objQ = u10.q(i11);
            if (objQ instanceof String) {
                this.f27598a.r(i10, (String) objQ);
            } else {
                this.f27598a.j(i10, (AbstractC2721j3) objQ);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void F(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                AbstractC2773q3 abstractC2773q3 = this.f27598a;
                int iIntValue = ((Integer) list.get(i11)).intValue();
                abstractC2773q3.t(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iA = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue2 = ((Integer) list.get(i12)).intValue();
            iA += AbstractC2773q3.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.f27598a.u(iA);
        while (i11 < list.size()) {
            AbstractC2773q3 abstractC2773q4 = this.f27598a;
            int iIntValue3 = ((Integer) list.get(i11)).intValue();
            abstractC2773q4.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void G(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.k(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            i12 += 4;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.l(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void H(int i10, long j10) throws IOException {
        this.f27598a.v(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void I(int i10, Object obj, InterfaceC2829y4 interfaceC2829y4) throws IOException {
        Object obj2 = (InterfaceC2753n4) obj;
        C2759o3 c2759o3 = (C2759o3) this.f27598a;
        c2759o3.u((i10 << 3) | 2);
        S2 s10 = (S2) obj2;
        int iA = s10.a();
        if (iA == -1) {
            iA = interfaceC2829y4.c(s10);
            s10.h(iA);
        }
        c2759o3.u(iA);
        interfaceC2829y4.h(obj2, c2759o3.f27573a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void J(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                AbstractC2773q3 abstractC2773q3 = this.f27598a;
                long jLongValue = ((Long) list.get(i11)).longValue();
                abstractC2773q3.v(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iB = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = ((Long) list.get(i12)).longValue();
            iB += AbstractC2773q3.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.f27598a.u(iB);
        while (i11 < list.size()) {
            AbstractC2773q3 abstractC2773q4 = this.f27598a;
            long jLongValue3 = ((Long) list.get(i11)).longValue();
            abstractC2773q4.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void a(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f27598a.j(i10, (AbstractC2721j3) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void b(int i10, boolean z10) throws IOException {
        this.f27598a.i(i10, z10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void c(int i10, long j10) throws IOException {
        this.f27598a.v(i10, j10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void d(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.i(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            i12++;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.h(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void e(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.o(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iZ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZ += AbstractC2773q3.z(((Integer) list.get(i12)).intValue());
        }
        this.f27598a.u(iZ);
        while (i11 < list.size()) {
            this.f27598a.p(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void f(int i10, int i11) throws IOException {
        this.f27598a.o(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void g(int i10, double d10) throws IOException {
        this.f27598a.m(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void h(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.m(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.n(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void i(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.k(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            i12 += 4;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.l(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    @Deprecated
    public final void j(int i10) throws IOException {
        this.f27598a.s(i10, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void k(int i10, int i11) throws IOException {
        this.f27598a.k(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void l(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.k(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            i12 += 4;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.l(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void m(int i10, int i11) throws IOException {
        this.f27598a.o(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void n(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.o(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iZ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZ += AbstractC2773q3.z(((Integer) list.get(i12)).intValue());
        }
        this.f27598a.u(iZ);
        while (i11 < list.size()) {
            this.f27598a.p(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void o(int i10, float f10) throws IOException {
        this.f27598a.k(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void p(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.v(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iB = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iB += AbstractC2773q3.b(((Long) list.get(i12)).longValue());
        }
        this.f27598a.u(iB);
        while (i11 < list.size()) {
            this.f27598a.w(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void q(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.m(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            i12 += 8;
        }
        this.f27598a.u(i12);
        while (i11 < list.size()) {
            this.f27598a.n(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void r(int i10, long j10) throws IOException {
        this.f27598a.m(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void s(int i10, int i11) throws IOException {
        this.f27598a.t(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void t(int i10, String str) throws IOException {
        this.f27598a.r(i10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void u(int i10, AbstractC2721j3 abstractC2721j3) throws IOException {
        this.f27598a.j(i10, abstractC2721j3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void v(int i10, int i11) throws IOException {
        this.f27598a.k(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void w(int i10, Object obj, InterfaceC2829y4 interfaceC2829y4) throws IOException {
        AbstractC2773q3 abstractC2773q3 = this.f27598a;
        abstractC2773q3.s(i10, 3);
        interfaceC2829y4.h((InterfaceC2753n4) obj, abstractC2773q3.f27573a);
        abstractC2773q3.s(i10, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void x(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f27598a.v(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f27598a.s(i10, 2);
        int iB = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iB += AbstractC2773q3.b(((Long) list.get(i12)).longValue());
        }
        this.f27598a.u(iB);
        while (i11 < list.size()) {
            this.f27598a.w(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    @Deprecated
    public final void y(int i10) throws IOException {
        this.f27598a.s(i10, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2715i5
    public final void z(int i10, long j10) throws IOException {
        this.f27598a.v(i10, (j10 >> 63) ^ (j10 + j10));
    }
}
