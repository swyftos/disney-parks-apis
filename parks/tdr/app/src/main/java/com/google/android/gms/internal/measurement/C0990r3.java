package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0990r3 implements InterfaceC0926i5 {
    private final AbstractC0984q3 a;

    private C0990r3(AbstractC0984q3 abstractC0984q3) {
        Q3.f(abstractC0984q3, "output");
        this.a = abstractC0984q3;
        abstractC0984q3.a = this;
    }

    public static C0990r3 K(AbstractC0984q3 abstractC0984q3) {
        C0990r3 c0990r3 = abstractC0984q3.a;
        return c0990r3 != null ? c0990r3 : new C0990r3(abstractC0984q3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void A(int i, int i2) throws IOException {
        this.a.t(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void B(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void C(int i, long j) throws IOException {
        this.a.m(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void D(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.t(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += AbstractC0984q3.a(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iA);
        while (i2 < list.size()) {
            this.a.u(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void E(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof U3)) {
            while (i2 < list.size()) {
                this.a.r(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        U3 u3 = (U3) list;
        while (i2 < list.size()) {
            Object objQ = u3.q(i2);
            if (objQ instanceof String) {
                this.a.r(i, (String) objQ);
            } else {
                this.a.j(i, (AbstractC0932j3) objQ);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void F(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                AbstractC0984q3 abstractC0984q3 = this.a;
                int iIntValue = ((Integer) list.get(i2)).intValue();
                abstractC0984q3.t(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iA += AbstractC0984q3.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.a.u(iA);
        while (i2 < list.size()) {
            AbstractC0984q3 abstractC0984q4 = this.a;
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            abstractC0984q4.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void G(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void H(int i, long j) throws IOException {
        this.a.v(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void I(int i, Object obj, InterfaceC1040y4 interfaceC1040y4) throws IOException {
        Object obj2 = (InterfaceC0964n4) obj;
        C0970o3 c0970o3 = (C0970o3) this.a;
        c0970o3.u((i << 3) | 2);
        S2 s2 = (S2) obj2;
        int iA = s2.a();
        if (iA == -1) {
            iA = interfaceC1040y4.c(s2);
            s2.h(iA);
        }
        c0970o3.u(iA);
        interfaceC1040y4.h(obj2, c0970o3.a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void J(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                AbstractC0984q3 abstractC0984q3 = this.a;
                long jLongValue = ((Long) list.get(i2)).longValue();
                abstractC0984q3.v(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iB += AbstractC0984q3.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            AbstractC0984q3 abstractC0984q4 = this.a;
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            abstractC0984q4.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void a(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.j(i, (AbstractC0932j3) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void b(int i, boolean z) throws IOException {
        this.a.i(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void c(int i, long j) throws IOException {
        this.a.v(i, j);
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
    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void d(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.h(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void e(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += AbstractC0984q3.z(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iZ);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void f(int i, int i2) throws IOException {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void g(int i, double d) throws IOException {
        this.a.m(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void h(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void i(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    @Deprecated
    public final void j(int i) throws IOException {
        this.a.s(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void k(int i, int i2) throws IOException {
        this.a.k(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void l(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void m(int i, int i2) throws IOException {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void n(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += AbstractC0984q3.z(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iZ);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void o(int i, float f) throws IOException {
        this.a.k(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void p(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += AbstractC0984q3.b(((Long) list.get(i3)).longValue());
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void q(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void r(int i, long j) throws IOException {
        this.a.m(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void s(int i, int i2) throws IOException {
        this.a.t(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void t(int i, String str) throws IOException {
        this.a.r(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void u(int i, AbstractC0932j3 abstractC0932j3) throws IOException {
        this.a.j(i, abstractC0932j3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void v(int i, int i2) throws IOException {
        this.a.k(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void w(int i, Object obj, InterfaceC1040y4 interfaceC1040y4) throws IOException {
        AbstractC0984q3 abstractC0984q3 = this.a;
        abstractC0984q3.s(i, 3);
        interfaceC1040y4.h((InterfaceC0964n4) obj, abstractC0984q3.a);
        abstractC0984q3.s(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void x(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += AbstractC0984q3.b(((Long) list.get(i3)).longValue());
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    @Deprecated
    public final void y(int i) throws IOException {
        this.a.s(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926i5
    public final void z(int i, long j) throws IOException {
        this.a.v(i, (j >> 63) ^ (j + j));
    }
}
