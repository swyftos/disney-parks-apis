package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1230k1 implements O2 {
    private final AbstractC1225j1 a;

    private C1230k1(AbstractC1225j1 abstractC1225j1) {
        byte[] bArr = J1.b;
        this.a = abstractC1225j1;
        abstractC1225j1.a = this;
    }

    public static C1230k1 L(AbstractC1225j1 abstractC1225j1) {
        C1230k1 c1230k1 = abstractC1225j1.a;
        return c1230k1 != null ? c1230k1 : new C1230k1(abstractC1225j1);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void A(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof E1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        E1 e1 = (E1) list;
        if (!z) {
            while (i2 < e1.size()) {
                this.a.l(i, e1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < e1.size(); i10++) {
            e1.d(i10);
            i9 += 4;
        }
        abstractC1225j2.y(i9);
        while (i2 < e1.size()) {
            abstractC1225j2.m(e1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void B(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof E1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.x(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += AbstractC1225j1.c(((Integer) list.get(i3)).intValue());
            }
            abstractC1225j1.y(iC);
            while (i2 < list.size()) {
                abstractC1225j1.y(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        E1 e1 = (E1) list;
        if (!z) {
            while (i2 < e1.size()) {
                this.a.x(i, e1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < e1.size(); i4++) {
            iC2 += AbstractC1225j1.c(e1.d(i4));
        }
        abstractC1225j2.y(iC2);
        while (i2 < e1.size()) {
            abstractC1225j2.y(e1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void C(int i, long j) throws IOException {
        this.a.n(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void D(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof E1)) {
            if (!z) {
                while (i2 < list.size()) {
                    AbstractC1225j1 abstractC1225j1 = this.a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    abstractC1225j1.x(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j2 = this.a;
            abstractC1225j2.w(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iC += AbstractC1225j1.c((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC1225j2.y(iC);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                abstractC1225j2.y((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        E1 e1 = (E1) list;
        if (!z) {
            while (i2 < e1.size()) {
                AbstractC1225j1 abstractC1225j3 = this.a;
                int iD = e1.d(i2);
                abstractC1225j3.x(i, (iD >> 31) ^ (iD + iD));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j4 = this.a;
        abstractC1225j4.w(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < e1.size(); i4++) {
            int iD2 = e1.d(i4);
            iC2 += AbstractC1225j1.c((iD2 >> 31) ^ (iD2 + iD2));
        }
        abstractC1225j4.y(iC2);
        while (i2 < e1.size()) {
            int iD3 = e1.d(i2);
            abstractC1225j4.y((iD3 >> 31) ^ (iD3 + iD3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void E(int i, Object obj) throws IOException {
        boolean z = obj instanceof AbstractC1195d1;
        AbstractC1225j1 abstractC1225j1 = this.a;
        if (z) {
            abstractC1225j1.u(i, (AbstractC1195d1) obj);
        } else {
            abstractC1225j1.t(i, (InterfaceC1206f2) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void F(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof U1)) {
            if (!z) {
                while (i2 < list.size()) {
                    AbstractC1225j1 abstractC1225j1 = this.a;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    abstractC1225j1.z(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j2 = this.a;
            abstractC1225j2.w(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iD += AbstractC1225j1.d((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC1225j2.y(iD);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                abstractC1225j2.A((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        U1 u1 = (U1) list;
        if (!z) {
            while (i2 < u1.size()) {
                AbstractC1225j1 abstractC1225j3 = this.a;
                long jD = u1.d(i2);
                abstractC1225j3.z(i, (jD >> 63) ^ (jD + jD));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j4 = this.a;
        abstractC1225j4.w(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < u1.size(); i4++) {
            long jD2 = u1.d(i4);
            iD2 += AbstractC1225j1.d((jD2 >> 63) ^ (jD2 + jD2));
        }
        abstractC1225j4.y(iD2);
        while (i2 < u1.size()) {
            long jD3 = u1.d(i2);
            abstractC1225j4.A((jD3 >> 63) ^ (jD3 + jD3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void G(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof Q1)) {
            while (i2 < list.size()) {
                this.a.v(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        Q1 q1 = (Q1) list;
        while (i2 < list.size()) {
            Object objZza = q1.zza();
            if (objZza instanceof String) {
                this.a.v(i, (String) objZza);
            } else {
                this.a.k(i, (AbstractC1195d1) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void H(int i, long j) throws IOException {
        this.a.z(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void I(int i, Object obj, InterfaceC1256p2 interfaceC1256p2) throws IOException {
        AbstractC1225j1 abstractC1225j1 = this.a;
        abstractC1225j1.w(i, 3);
        interfaceC1256p2.h((InterfaceC1206f2) obj, abstractC1225j1.a);
        abstractC1225j1.w(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void J(int i, AbstractC1195d1 abstractC1195d1) throws IOException {
        this.a.k(i, abstractC1195d1);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void K(int i, Object obj, InterfaceC1256p2 interfaceC1256p2) throws IOException {
        this.a.s(i, (InterfaceC1206f2) obj, interfaceC1256p2);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void a(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.k(i, (AbstractC1195d1) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void b(int i, boolean z) throws IOException {
        this.a.j(i, z);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void c(int i, long j) throws IOException {
        this.a.z(i, j);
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
    public final void d(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof S0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.i(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        S0 s0 = (S0) list;
        if (!z) {
            while (i2 < s0.size()) {
                this.a.j(i, s0.g(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < s0.size(); i10++) {
            s0.g(i10);
            i9++;
        }
        abstractC1225j2.y(i9);
        while (i2 < s0.size()) {
            abstractC1225j2.i(s0.g(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void e(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof E1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.p(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += AbstractC1225j1.d(((Integer) list.get(i3)).intValue());
            }
            abstractC1225j1.y(iD);
            while (i2 < list.size()) {
                abstractC1225j1.q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        E1 e1 = (E1) list;
        if (!z) {
            while (i2 < e1.size()) {
                this.a.p(i, e1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < e1.size(); i4++) {
            iD2 += AbstractC1225j1.d(e1.d(i4));
        }
        abstractC1225j2.y(iD2);
        while (i2 < e1.size()) {
            abstractC1225j2.q(e1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void f(int i, int i2) throws IOException {
        this.a.p(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void g(int i, double d) throws IOException {
        this.a.n(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void h(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof U1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        U1 u1 = (U1) list;
        if (!z) {
            while (i2 < u1.size()) {
                this.a.n(i, u1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < u1.size(); i10++) {
            u1.d(i10);
            i9 += 8;
        }
        abstractC1225j2.y(i9);
        while (i2 < u1.size()) {
            abstractC1225j2.o(u1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void i(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1289w1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.m(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        C1289w1 c1289w1 = (C1289w1) list;
        if (!z) {
            while (i2 < c1289w1.size()) {
                this.a.l(i, Float.floatToRawIntBits(c1289w1.d(i2)));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1289w1.size(); i10++) {
            c1289w1.d(i10);
            i9 += 4;
        }
        abstractC1225j2.y(i9);
        while (i2 < c1289w1.size()) {
            abstractC1225j2.m(Float.floatToRawIntBits(c1289w1.d(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    @Deprecated
    public final void j(int i) throws IOException {
        this.a.w(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void k(int i, int i2) throws IOException {
        this.a.l(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void l(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof E1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        E1 e1 = (E1) list;
        if (!z) {
            while (i2 < e1.size()) {
                this.a.l(i, e1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < e1.size(); i10++) {
            e1.d(i10);
            i9 += 4;
        }
        abstractC1225j2.y(i9);
        while (i2 < e1.size()) {
            abstractC1225j2.m(e1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void m(int i, int i2) throws IOException {
        this.a.p(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void n(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof E1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.p(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += AbstractC1225j1.d(((Integer) list.get(i3)).intValue());
            }
            abstractC1225j1.y(iD);
            while (i2 < list.size()) {
                abstractC1225j1.q(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        E1 e1 = (E1) list;
        if (!z) {
            while (i2 < e1.size()) {
                this.a.p(i, e1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < e1.size(); i4++) {
            iD2 += AbstractC1225j1.d(e1.d(i4));
        }
        abstractC1225j2.y(iD2);
        while (i2 < e1.size()) {
            abstractC1225j2.q(e1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void o(int i, float f) throws IOException {
        this.a.l(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void p(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof U1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.z(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += AbstractC1225j1.d(((Long) list.get(i3)).longValue());
            }
            abstractC1225j1.y(iD);
            while (i2 < list.size()) {
                abstractC1225j1.A(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        U1 u1 = (U1) list;
        if (!z) {
            while (i2 < u1.size()) {
                this.a.z(i, u1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < u1.size(); i4++) {
            iD2 += AbstractC1225j1.d(u1.d(i4));
        }
        abstractC1225j2.y(iD2);
        while (i2 < u1.size()) {
            abstractC1225j2.A(u1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void q(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1235l1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.o(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        C1235l1 c1235l1 = (C1235l1) list;
        if (!z) {
            while (i2 < c1235l1.size()) {
                this.a.n(i, Double.doubleToRawLongBits(c1235l1.d(i2)));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1235l1.size(); i10++) {
            c1235l1.d(i10);
            i9 += 8;
        }
        abstractC1225j2.y(i9);
        while (i2 < c1235l1.size()) {
            abstractC1225j2.o(Double.doubleToRawLongBits(c1235l1.d(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void r(int i, long j) throws IOException {
        this.a.n(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void s(int i, String str) throws IOException {
        this.a.v(i, str);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void t(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof U1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            abstractC1225j1.y(i3);
            while (i2 < list.size()) {
                abstractC1225j1.o(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        U1 u1 = (U1) list;
        if (!z) {
            while (i2 < u1.size()) {
                this.a.n(i, u1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < u1.size(); i10++) {
            u1.d(i10);
            i9 += 8;
        }
        abstractC1225j2.y(i9);
        while (i2 < u1.size()) {
            abstractC1225j2.o(u1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void u(int i, long j) throws IOException {
        AbstractC1225j1 abstractC1225j1 = this.a;
        abstractC1225j1.z(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void v(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof U1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.z(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            AbstractC1225j1 abstractC1225j1 = this.a;
            abstractC1225j1.w(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iD += AbstractC1225j1.d(((Long) list.get(i3)).longValue());
            }
            abstractC1225j1.y(iD);
            while (i2 < list.size()) {
                abstractC1225j1.A(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        U1 u1 = (U1) list;
        if (!z) {
            while (i2 < u1.size()) {
                this.a.z(i, u1.d(i2));
                i2++;
            }
            return;
        }
        AbstractC1225j1 abstractC1225j2 = this.a;
        abstractC1225j2.w(i, 2);
        int iD2 = 0;
        for (int i4 = 0; i4 < u1.size(); i4++) {
            iD2 += AbstractC1225j1.d(u1.d(i4));
        }
        abstractC1225j2.y(iD2);
        while (i2 < u1.size()) {
            abstractC1225j2.A(u1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void w(int i, int i2) throws IOException {
        this.a.l(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void x(int i, int i2) throws IOException {
        AbstractC1225j1 abstractC1225j1 = this.a;
        abstractC1225j1.x(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    @Deprecated
    public final void y(int i) throws IOException {
        this.a.w(i, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.O2
    public final void z(int i, int i2) throws IOException {
        this.a.x(i, i2);
    }
}
