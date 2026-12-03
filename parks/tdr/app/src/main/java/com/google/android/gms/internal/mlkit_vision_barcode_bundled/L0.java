package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class L0 implements E2 {
    private final K0 a;

    private L0(K0 k0) {
        byte[] bArr = C1111m1.b;
        this.a = k0;
        k0.a = this;
    }

    public static L0 L(K0 k0) {
        L0 l0 = k0.a;
        return l0 != null ? l0 : new L0(k0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void A(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1076f1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        if (!z) {
            while (i2 < c1076f1.size()) {
                this.a.j(i, c1076f1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1076f1.size(); i10++) {
            c1076f1.d(i10);
            i9 += 4;
        }
        this.a.w(i9);
        while (i2 < c1076f1.size()) {
            this.a.k(c1076f1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void B(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1076f1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.v(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += K0.a(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iA);
            while (i2 < list.size()) {
                this.a.w(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        if (!z) {
            while (i2 < c1076f1.size()) {
                this.a.v(i, c1076f1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < c1076f1.size(); i4++) {
            iA2 += K0.a(c1076f1.d(i4));
        }
        this.a.w(iA2);
        while (i2 < c1076f1.size()) {
            this.a.w(c1076f1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void C(int i, long j) throws IOException {
        this.a.l(i, j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void D(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1076f1)) {
            if (!z) {
                while (i2 < list.size()) {
                    K0 k0 = this.a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    k0.v(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iA += K0.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.a.w(iA);
            while (i2 < list.size()) {
                K0 k1 = this.a;
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                k1.w((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        if (!z) {
            while (i2 < c1076f1.size()) {
                K0 k2 = this.a;
                int iD = c1076f1.d(i2);
                k2.v(i, (iD >> 31) ^ (iD + iD));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < c1076f1.size(); i4++) {
            int iD2 = c1076f1.d(i4);
            iA2 += K0.a((iD2 >> 31) ^ (iD2 + iD2));
        }
        this.a.w(iA2);
        while (i2 < c1076f1.size()) {
            K0 k3 = this.a;
            int iD3 = c1076f1.d(i2);
            k3.w((iD3 >> 31) ^ (iD3 + iD3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void E(int i, Object obj) throws IOException {
        boolean z = obj instanceof D0;
        K0 k0 = this.a;
        if (z) {
            k0.s(i, (D0) obj);
        } else {
            k0.r(i, (I1) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void F(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1165x1)) {
            if (!z) {
                while (i2 < list.size()) {
                    K0 k0 = this.a;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    k0.x(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iB += K0.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                K0 k1 = this.a;
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                k1.y((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        if (!z) {
            while (i2 < c1165x1.size()) {
                K0 k2 = this.a;
                long jD = c1165x1.d(i2);
                k2.x(i, (jD >> 63) ^ (jD + jD));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < c1165x1.size(); i4++) {
            long jD2 = c1165x1.d(i4);
            iB2 += K0.b((jD2 >> 63) ^ (jD2 + jD2));
        }
        this.a.w(iB2);
        while (i2 < c1165x1.size()) {
            K0 k3 = this.a;
            long jD3 = c1165x1.d(i2);
            k3.y((jD3 >> 63) ^ (jD3 + jD3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void G(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof InterfaceC1145t1)) {
            while (i2 < list.size()) {
                this.a.t(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        InterfaceC1145t1 interfaceC1145t1 = (InterfaceC1145t1) list;
        while (i2 < list.size()) {
            Object objZza = interfaceC1145t1.zza();
            if (objZza instanceof String) {
                this.a.t(i, (String) objZza);
            } else {
                this.a.i(i, (D0) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void H(int i, long j) throws IOException {
        this.a.x(i, j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void I(int i, Object obj, InterfaceC1057b2 interfaceC1057b2) throws IOException {
        this.a.q(i, (I1) obj, interfaceC1057b2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void J(int i, D0 d0) throws IOException {
        this.a.i(i, d0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void K(int i, Object obj, InterfaceC1057b2 interfaceC1057b2) throws IOException {
        K0 k0 = this.a;
        k0.u(i, 3);
        interfaceC1057b2.h((I1) obj, k0.a);
        k0.u(i, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void a(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.i(i, (D0) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void b(int i, boolean z) throws IOException {
        this.a.h(i, z);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void c(int i, long j) throws IOException {
        this.a.x(i, j);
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
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void d(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1144t0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.h(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.g(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        C1144t0 c1144t0 = (C1144t0) list;
        if (!z) {
            while (i2 < c1144t0.size()) {
                this.a.h(i, c1144t0.g(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1144t0.size(); i10++) {
            c1144t0.g(i10);
            i9++;
        }
        this.a.w(i9);
        while (i2 < c1144t0.size()) {
            this.a.g(c1144t0.g(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void e(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1076f1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += K0.b(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        if (!z) {
            while (i2 < c1076f1.size()) {
                this.a.n(i, c1076f1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < c1076f1.size(); i4++) {
            iB2 += K0.b(c1076f1.d(i4));
        }
        this.a.w(iB2);
        while (i2 < c1076f1.size()) {
            this.a.o(c1076f1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void f(int i, int i2) throws IOException {
        this.a.n(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void g(int i, double d) throws IOException {
        this.a.l(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void h(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1165x1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        if (!z) {
            while (i2 < c1165x1.size()) {
                this.a.l(i, c1165x1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1165x1.size(); i10++) {
            c1165x1.d(i10);
            i9 += 8;
        }
        this.a.w(i9);
        while (i2 < c1165x1.size()) {
            this.a.m(c1165x1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void i(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof W0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        W0 w0 = (W0) list;
        if (!z) {
            while (i2 < w0.size()) {
                this.a.j(i, Float.floatToRawIntBits(w0.d(i2)));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < w0.size(); i10++) {
            w0.d(i10);
            i9 += 4;
        }
        this.a.w(i9);
        while (i2 < w0.size()) {
            this.a.k(Float.floatToRawIntBits(w0.d(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    @Deprecated
    public final void j(int i) throws IOException {
        this.a.u(i, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void k(int i, int i2) throws IOException {
        this.a.j(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void l(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1076f1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        if (!z) {
            while (i2 < c1076f1.size()) {
                this.a.j(i, c1076f1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1076f1.size(); i10++) {
            c1076f1.d(i10);
            i9 += 4;
        }
        this.a.w(i9);
        while (i2 < c1076f1.size()) {
            this.a.k(c1076f1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void m(int i, int i2) throws IOException {
        this.a.n(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void n(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1076f1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += K0.b(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        if (!z) {
            while (i2 < c1076f1.size()) {
                this.a.n(i, c1076f1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < c1076f1.size(); i4++) {
            iB2 += K0.b(c1076f1.d(i4));
        }
        this.a.w(iB2);
        while (i2 < c1076f1.size()) {
            this.a.o(c1076f1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void o(int i, float f) throws IOException {
        this.a.j(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void p(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1165x1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.x(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += K0.b(((Long) list.get(i3)).longValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        if (!z) {
            while (i2 < c1165x1.size()) {
                this.a.x(i, c1165x1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < c1165x1.size(); i4++) {
            iB2 += K0.b(c1165x1.d(i4));
        }
        this.a.w(iB2);
        while (i2 < c1165x1.size()) {
            this.a.y(c1165x1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void q(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof M0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.m(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        M0 m0 = (M0) list;
        if (!z) {
            while (i2 < m0.size()) {
                this.a.l(i, Double.doubleToRawLongBits(m0.d(i2)));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < m0.size(); i10++) {
            m0.d(i10);
            i9 += 8;
        }
        this.a.w(i9);
        while (i2 < m0.size()) {
            this.a.m(Double.doubleToRawLongBits(m0.d(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void r(int i, long j) throws IOException {
        this.a.l(i, j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void s(int i, String str) throws IOException {
        this.a.t(i, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void t(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1165x1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        if (!z) {
            while (i2 < c1165x1.size()) {
                this.a.l(i, c1165x1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1165x1.size(); i10++) {
            c1165x1.d(i10);
            i9 += 8;
        }
        this.a.w(i9);
        while (i2 < c1165x1.size()) {
            this.a.m(c1165x1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void u(int i, long j) throws IOException {
        K0 k0 = this.a;
        k0.x(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void v(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof C1165x1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.x(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += K0.b(((Long) list.get(i3)).longValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        if (!z) {
            while (i2 < c1165x1.size()) {
                this.a.x(i, c1165x1.d(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < c1165x1.size(); i4++) {
            iB2 += K0.b(c1165x1.d(i4));
        }
        this.a.w(iB2);
        while (i2 < c1165x1.size()) {
            this.a.y(c1165x1.d(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void w(int i, int i2) throws IOException {
        this.a.j(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void x(int i, int i2) throws IOException {
        K0 k0 = this.a;
        k0.v(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    @Deprecated
    public final void y(int i) throws IOException {
        this.a.u(i, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void z(int i, int i2) throws IOException {
        this.a.v(i, i2);
    }
}
