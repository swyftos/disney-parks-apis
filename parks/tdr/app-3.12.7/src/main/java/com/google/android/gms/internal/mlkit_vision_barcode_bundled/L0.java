package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L0 implements E2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K0 f27794a;

    private L0(K0 k10) {
        byte[] bArr = C2900m1.f28630b;
        this.f27794a = k10;
        k10.f27791a = this;
    }

    public static L0 L(K0 k10) {
        L0 l10 = k10.f27791a;
        return l10 != null ? l10 : new L0(k10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void A(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2865f1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.j(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.k(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        if (!z10) {
            while (i11 < c2865f1.size()) {
                this.f27794a.j(i10, c2865f1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2865f1.size(); i15++) {
            c2865f1.d(i15);
            i14 += 4;
        }
        this.f27794a.w(i14);
        while (i11 < c2865f1.size()) {
            this.f27794a.k(c2865f1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void B(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2865f1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.v(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iA = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iA += K0.a(((Integer) list.get(i12)).intValue());
            }
            this.f27794a.w(iA);
            while (i11 < list.size()) {
                this.f27794a.w(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        if (!z10) {
            while (i11 < c2865f1.size()) {
                this.f27794a.v(i10, c2865f1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iA2 = 0;
        for (int i13 = 0; i13 < c2865f1.size(); i13++) {
            iA2 += K0.a(c2865f1.d(i13));
        }
        this.f27794a.w(iA2);
        while (i11 < c2865f1.size()) {
            this.f27794a.w(c2865f1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void C(int i10, long j10) throws IOException {
        this.f27794a.l(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void D(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2865f1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    K0 k10 = this.f27794a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    k10.v(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iA = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iA += K0.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.f27794a.w(iA);
            while (i11 < list.size()) {
                K0 k11 = this.f27794a;
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                k11.w((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        if (!z10) {
            while (i11 < c2865f1.size()) {
                K0 k12 = this.f27794a;
                int iD = c2865f1.d(i11);
                k12.v(i10, (iD >> 31) ^ (iD + iD));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iA2 = 0;
        for (int i13 = 0; i13 < c2865f1.size(); i13++) {
            int iD2 = c2865f1.d(i13);
            iA2 += K0.a((iD2 >> 31) ^ (iD2 + iD2));
        }
        this.f27794a.w(iA2);
        while (i11 < c2865f1.size()) {
            K0 k13 = this.f27794a;
            int iD3 = c2865f1.d(i11);
            k13.w((iD3 >> 31) ^ (iD3 + iD3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void E(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof D0;
        K0 k10 = this.f27794a;
        if (z10) {
            k10.s(i10, (D0) obj);
        } else {
            k10.r(i10, (I1) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void F(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2954x1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    K0 k10 = this.f27794a;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    k10.x(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iB += K0.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.f27794a.w(iB);
            while (i11 < list.size()) {
                K0 k11 = this.f27794a;
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                k11.y((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        if (!z10) {
            while (i11 < c2954x1.size()) {
                K0 k12 = this.f27794a;
                long jD = c2954x1.d(i11);
                k12.x(i10, (jD >> 63) ^ (jD + jD));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2954x1.size(); i13++) {
            long jD2 = c2954x1.d(i13);
            iB2 += K0.b((jD2 >> 63) ^ (jD2 + jD2));
        }
        this.f27794a.w(iB2);
        while (i11 < c2954x1.size()) {
            K0 k13 = this.f27794a;
            long jD3 = c2954x1.d(i11);
            k13.y((jD3 >> 63) ^ (jD3 + jD3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void G(int i10, List list) throws IOException {
        int i11 = 0;
        if (!(list instanceof InterfaceC2934t1)) {
            while (i11 < list.size()) {
                this.f27794a.t(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC2934t1 interfaceC2934t1 = (InterfaceC2934t1) list;
        while (i11 < list.size()) {
            Object objZza = interfaceC2934t1.zza();
            if (objZza instanceof String) {
                this.f27794a.t(i10, (String) objZza);
            } else {
                this.f27794a.i(i10, (D0) objZza);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void H(int i10, long j10) throws IOException {
        this.f27794a.x(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void I(int i10, Object obj, InterfaceC2846b2 interfaceC2846b2) throws IOException {
        this.f27794a.q(i10, (I1) obj, interfaceC2846b2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void J(int i10, D0 d10) throws IOException {
        this.f27794a.i(i10, d10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void K(int i10, Object obj, InterfaceC2846b2 interfaceC2846b2) throws IOException {
        K0 k10 = this.f27794a;
        k10.u(i10, 3);
        interfaceC2846b2.h((I1) obj, k10.f27791a);
        k10.u(i10, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void a(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f27794a.i(i10, (D0) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void b(int i10, boolean z10) throws IOException {
        this.f27794a.h(i10, z10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void c(int i10, long j10) throws IOException {
        this.f27794a.x(i10, j10);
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
    public final void d(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2933t0)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.h(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.g(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C2933t0 c2933t0 = (C2933t0) list;
        if (!z10) {
            while (i11 < c2933t0.size()) {
                this.f27794a.h(i10, c2933t0.g(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2933t0.size(); i15++) {
            c2933t0.g(i15);
            i14++;
        }
        this.f27794a.w(i14);
        while (i11 < c2933t0.size()) {
            this.f27794a.g(c2933t0.g(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void e(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2865f1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.n(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += K0.b(((Integer) list.get(i12)).intValue());
            }
            this.f27794a.w(iB);
            while (i11 < list.size()) {
                this.f27794a.o(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        if (!z10) {
            while (i11 < c2865f1.size()) {
                this.f27794a.n(i10, c2865f1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2865f1.size(); i13++) {
            iB2 += K0.b(c2865f1.d(i13));
        }
        this.f27794a.w(iB2);
        while (i11 < c2865f1.size()) {
            this.f27794a.o(c2865f1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void f(int i10, int i11) throws IOException {
        this.f27794a.n(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void g(int i10, double d10) throws IOException {
        this.f27794a.l(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void h(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2954x1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.l(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.m(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        if (!z10) {
            while (i11 < c2954x1.size()) {
                this.f27794a.l(i10, c2954x1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2954x1.size(); i15++) {
            c2954x1.d(i15);
            i14 += 8;
        }
        this.f27794a.w(i14);
        while (i11 < c2954x1.size()) {
            this.f27794a.m(c2954x1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void i(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof W0)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.j(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.k(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        W0 w10 = (W0) list;
        if (!z10) {
            while (i11 < w10.size()) {
                this.f27794a.j(i10, Float.floatToRawIntBits(w10.d(i11)));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < w10.size(); i15++) {
            w10.d(i15);
            i14 += 4;
        }
        this.f27794a.w(i14);
        while (i11 < w10.size()) {
            this.f27794a.k(Float.floatToRawIntBits(w10.d(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    @Deprecated
    public final void j(int i10) throws IOException {
        this.f27794a.u(i10, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void k(int i10, int i11) throws IOException {
        this.f27794a.j(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void l(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2865f1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.j(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.k(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        if (!z10) {
            while (i11 < c2865f1.size()) {
                this.f27794a.j(i10, c2865f1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2865f1.size(); i15++) {
            c2865f1.d(i15);
            i14 += 4;
        }
        this.f27794a.w(i14);
        while (i11 < c2865f1.size()) {
            this.f27794a.k(c2865f1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void m(int i10, int i11) throws IOException {
        this.f27794a.n(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void n(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2865f1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.n(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += K0.b(((Integer) list.get(i12)).intValue());
            }
            this.f27794a.w(iB);
            while (i11 < list.size()) {
                this.f27794a.o(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        if (!z10) {
            while (i11 < c2865f1.size()) {
                this.f27794a.n(i10, c2865f1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2865f1.size(); i13++) {
            iB2 += K0.b(c2865f1.d(i13));
        }
        this.f27794a.w(iB2);
        while (i11 < c2865f1.size()) {
            this.f27794a.o(c2865f1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void o(int i10, float f10) throws IOException {
        this.f27794a.j(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void p(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2954x1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.x(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += K0.b(((Long) list.get(i12)).longValue());
            }
            this.f27794a.w(iB);
            while (i11 < list.size()) {
                this.f27794a.y(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        if (!z10) {
            while (i11 < c2954x1.size()) {
                this.f27794a.x(i10, c2954x1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2954x1.size(); i13++) {
            iB2 += K0.b(c2954x1.d(i13));
        }
        this.f27794a.w(iB2);
        while (i11 < c2954x1.size()) {
            this.f27794a.y(c2954x1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void q(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof M0)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.l(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.m(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        M0 m10 = (M0) list;
        if (!z10) {
            while (i11 < m10.size()) {
                this.f27794a.l(i10, Double.doubleToRawLongBits(m10.d(i11)));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < m10.size(); i15++) {
            m10.d(i15);
            i14 += 8;
        }
        this.f27794a.w(i14);
        while (i11 < m10.size()) {
            this.f27794a.m(Double.doubleToRawLongBits(m10.d(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void r(int i10, long j10) throws IOException {
        this.f27794a.l(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void s(int i10, String str) throws IOException {
        this.f27794a.t(i10, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void t(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2954x1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.l(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            this.f27794a.w(i12);
            while (i11 < list.size()) {
                this.f27794a.m(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        if (!z10) {
            while (i11 < c2954x1.size()) {
                this.f27794a.l(i10, c2954x1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2954x1.size(); i15++) {
            c2954x1.d(i15);
            i14 += 8;
        }
        this.f27794a.w(i14);
        while (i11 < c2954x1.size()) {
            this.f27794a.m(c2954x1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void u(int i10, long j10) throws IOException {
        K0 k10 = this.f27794a;
        k10.x(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void v(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C2954x1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f27794a.x(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.f27794a.u(i10, 2);
            int iB = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iB += K0.b(((Long) list.get(i12)).longValue());
            }
            this.f27794a.w(iB);
            while (i11 < list.size()) {
                this.f27794a.y(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        if (!z10) {
            while (i11 < c2954x1.size()) {
                this.f27794a.x(i10, c2954x1.d(i11));
                i11++;
            }
            return;
        }
        this.f27794a.u(i10, 2);
        int iB2 = 0;
        for (int i13 = 0; i13 < c2954x1.size(); i13++) {
            iB2 += K0.b(c2954x1.d(i13));
        }
        this.f27794a.w(iB2);
        while (i11 < c2954x1.size()) {
            this.f27794a.y(c2954x1.d(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void w(int i10, int i11) throws IOException {
        this.f27794a.j(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void x(int i10, int i11) throws IOException {
        K0 k10 = this.f27794a;
        k10.v(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    @Deprecated
    public final void y(int i10) throws IOException {
        this.f27794a.u(i10, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.E2
    public final void z(int i10, int i11) throws IOException {
        this.f27794a.v(i10, i11);
    }
}
