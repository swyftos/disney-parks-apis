package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
final class l implements t1 {
    private final k a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s1.b.values().length];
            a = iArr;
            try {
                iArr[s1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[s1.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[s1.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[s1.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[s1.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[s1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[s1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[s1.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[s1.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[s1.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[s1.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[s1.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private l(k kVar) {
        k kVar2 = (k) a0.b(kVar, "output");
        this.a = kVar2;
        kVar2.a = this;
    }

    public static l P(k kVar) {
        l lVar = kVar.a;
        return lVar != null ? lVar : new l(kVar);
    }

    private void Q(int i, f fVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < fVar.size()) {
                this.a.g0(i, fVar.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < fVar.size(); i3++) {
            iE += k.e(fVar.j(i3));
        }
        this.a.N0(iE);
        while (i2 < fVar.size()) {
            this.a.h0(fVar.j(i2));
            i2++;
        }
    }

    private void R(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.g0(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += k.e(list.get(i3).booleanValue());
        }
        this.a.N0(iE);
        while (i2 < list.size()) {
            this.a.h0(list.get(i2).booleanValue());
            i2++;
        }
    }

    private <K, V> void S(int i, l0.a<K, V> aVar, Map<K, V> map) throws IOException {
        int[] iArr = a.a;
        throw null;
    }

    private void T(int i, m mVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < mVar.size()) {
                this.a.j0(i, mVar.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < mVar.size(); i3++) {
            iJ += k.j(mVar.j(i3));
        }
        this.a.N0(iJ);
        while (i2 < mVar.size()) {
            this.a.k0(mVar.j(i2));
            i2++;
        }
    }

    private void U(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.j0(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += k.j(list.get(i3).doubleValue());
        }
        this.a.N0(iJ);
        while (i2 < list.size()) {
            this.a.k0(list.get(i2).doubleValue());
            i2++;
        }
    }

    private void V(int i, z zVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < zVar.size()) {
                this.a.l0(i, zVar.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < zVar.size(); i3++) {
            iL += k.l(zVar.getInt(i3));
        }
        this.a.N0(iL);
        while (i2 < zVar.size()) {
            this.a.m0(zVar.getInt(i2));
            i2++;
        }
    }

    private void W(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += k.l(list.get(i3).intValue());
        }
        this.a.N0(iL);
        while (i2 < list.size()) {
            this.a.m0(list.get(i2).intValue());
            i2++;
        }
    }

    private void X(int i, z zVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < zVar.size()) {
                this.a.n0(i, zVar.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < zVar.size(); i3++) {
            iN += k.n(zVar.getInt(i3));
        }
        this.a.N0(iN);
        while (i2 < zVar.size()) {
            this.a.o0(zVar.getInt(i2));
            i2++;
        }
    }

    private void Y(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.n0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += k.n(list.get(i3).intValue());
        }
        this.a.N0(iN);
        while (i2 < list.size()) {
            this.a.o0(list.get(i2).intValue());
            i2++;
        }
    }

    private void Z(int i, j0 j0Var, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < j0Var.size()) {
                this.a.p0(i, j0Var.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < j0Var.size(); i3++) {
            iP += k.p(j0Var.j(i3));
        }
        this.a.N0(iP);
        while (i2 < j0Var.size()) {
            this.a.q0(j0Var.j(i2));
            i2++;
        }
    }

    private void a0(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.p0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += k.p(list.get(i3).longValue());
        }
        this.a.N0(iP);
        while (i2 < list.size()) {
            this.a.q0(list.get(i2).longValue());
            i2++;
        }
    }

    private void b0(int i, w wVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < wVar.size()) {
                this.a.r0(i, wVar.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < wVar.size(); i3++) {
            iR += k.r(wVar.j(i3));
        }
        this.a.N0(iR);
        while (i2 < wVar.size()) {
            this.a.s0(wVar.j(i2));
            i2++;
        }
    }

    private void c0(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.r0(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += k.r(list.get(i3).floatValue());
        }
        this.a.N0(iR);
        while (i2 < list.size()) {
            this.a.s0(list.get(i2).floatValue());
            i2++;
        }
    }

    private void d0(int i, z zVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < zVar.size()) {
                this.a.v0(i, zVar.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < zVar.size(); i3++) {
            iW += k.w(zVar.getInt(i3));
        }
        this.a.N0(iW);
        while (i2 < zVar.size()) {
            this.a.w0(zVar.getInt(i2));
            i2++;
        }
    }

    private void e0(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += k.w(list.get(i3).intValue());
        }
        this.a.N0(iW);
        while (i2 < list.size()) {
            this.a.w0(list.get(i2).intValue());
            i2++;
        }
    }

    private void f0(int i, j0 j0Var, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < j0Var.size()) {
                this.a.x0(i, j0Var.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < j0Var.size(); i3++) {
            iY += k.y(j0Var.j(i3));
        }
        this.a.N0(iY);
        while (i2 < j0Var.size()) {
            this.a.y0(j0Var.j(i2));
            i2++;
        }
    }

    private void g0(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.x0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += k.y(list.get(i3).longValue());
        }
        this.a.N0(iY);
        while (i2 < list.size()) {
            this.a.y0(list.get(i2).longValue());
            i2++;
        }
    }

    private void h0(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.a.K0(i, (String) obj);
        } else {
            this.a.i0(i, (h) obj);
        }
    }

    private void i0(int i, z zVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < zVar.size()) {
                this.a.C0(i, zVar.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < zVar.size(); i3++) {
            iK += k.K(zVar.getInt(i3));
        }
        this.a.N0(iK);
        while (i2 < zVar.size()) {
            this.a.D0(zVar.getInt(i2));
            i2++;
        }
    }

    private void j0(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.C0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += k.K(list.get(i3).intValue());
        }
        this.a.N0(iK);
        while (i2 < list.size()) {
            this.a.D0(list.get(i2).intValue());
            i2++;
        }
    }

    private void k0(int i, j0 j0Var, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < j0Var.size()) {
                this.a.E0(i, j0Var.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < j0Var.size(); i3++) {
            iM += k.M(j0Var.j(i3));
        }
        this.a.N0(iM);
        while (i2 < j0Var.size()) {
            this.a.F0(j0Var.j(i2));
            i2++;
        }
    }

    private void l0(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.E0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += k.M(list.get(i3).longValue());
        }
        this.a.N0(iM);
        while (i2 < list.size()) {
            this.a.F0(list.get(i2).longValue());
            i2++;
        }
    }

    private void m0(int i, z zVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < zVar.size()) {
                this.a.G0(i, zVar.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < zVar.size(); i3++) {
            iO += k.O(zVar.getInt(i3));
        }
        this.a.N0(iO);
        while (i2 < zVar.size()) {
            this.a.H0(zVar.getInt(i2));
            i2++;
        }
    }

    private void o0(int i, j0 j0Var, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < j0Var.size()) {
                this.a.I0(i, j0Var.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < j0Var.size(); i3++) {
            iQ += k.Q(j0Var.j(i3));
        }
        this.a.N0(iQ);
        while (i2 < j0Var.size()) {
            this.a.J0(j0Var.j(i2));
            i2++;
        }
    }

    private void p0(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.I0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += k.Q(list.get(i3).longValue());
        }
        this.a.N0(iQ);
        while (i2 < list.size()) {
            this.a.J0(list.get(i2).longValue());
            i2++;
        }
    }

    private void q0(int i, z zVar, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < zVar.size()) {
                this.a.M0(i, zVar.getInt(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < zVar.size(); i3++) {
            iV += k.V(zVar.getInt(i3));
        }
        this.a.N0(iV);
        while (i2 < zVar.size()) {
            this.a.N0(zVar.getInt(i2));
            i2++;
        }
    }

    private void s0(int i, j0 j0Var, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < j0Var.size()) {
                this.a.O0(i, j0Var.j(i2));
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iX = 0;
        for (int i3 = 0; i3 < j0Var.size(); i3++) {
            iX += k.X(j0Var.j(i3));
        }
        this.a.N0(iX);
        while (i2 < j0Var.size()) {
            this.a.P0(j0Var.j(i2));
            i2++;
        }
    }

    private void t0(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.O0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iX = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iX += k.X(list.get(i3).longValue());
        }
        this.a.N0(iX);
        while (i2 < list.size()) {
            this.a.P0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void A(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof j0) {
            k0(i, (j0) list, z);
        } else {
            l0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public t1.a B() {
        return t1.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void C(int i, long j) throws IOException {
        this.a.x0(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void D(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof z) {
            i0(i, (z) list, z);
        } else {
            j0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void E(int i, List<Boolean> list, boolean z) throws IOException {
        if (list instanceof f) {
            Q(i, (f) list, z);
        } else {
            R(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void F(int i, float f) throws IOException {
        this.a.r0(i, f);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void G(int i, int i2) throws IOException {
        this.a.l0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void H(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof j0) {
            f0(i, (j0) list, z);
        } else {
            g0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void I(int i, int i2) throws IOException {
        this.a.G0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public <K, V> void J(int i, l0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.a.b0()) {
            S(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.L0(i, 2);
            this.a.N0(l0.b(aVar, entry.getKey(), entry.getValue()));
            l0.d(this.a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void K(int i, Object obj, g1 g1Var) throws IOException {
        this.a.t0(i, (s0) obj, g1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void L(int i, List<?> list, g1 g1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            M(i, list.get(i2), g1Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void M(int i, Object obj, g1 g1Var) throws IOException {
        this.a.z0(i, (s0) obj, g1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void N(int i, List<?> list, g1 g1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            K(i, list.get(i2), g1Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void O(int i, h hVar) throws IOException {
        this.a.i0(i, hVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void a(int i, List<Float> list, boolean z) throws IOException {
        if (list instanceof w) {
            b0(i, (w) list, z);
        } else {
            c0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public final void b(int i, Object obj) throws IOException {
        if (obj instanceof h) {
            this.a.B0(i, (h) obj);
        } else {
            this.a.A0(i, (s0) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void c(int i, int i2) throws IOException {
        this.a.n0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void d(int i, String str) throws IOException {
        this.a.K0(i, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void e(int i, long j) throws IOException {
        this.a.O0(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void f(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof z) {
            d0(i, (z) list, z);
        } else {
            e0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void g(int i, int i2) throws IOException {
        this.a.v0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void h(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof z) {
            X(i, (z) list, z);
        } else {
            Y(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void i(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof z) {
            q0(i, (z) list, z);
        } else {
            r0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void j(int i, long j) throws IOException {
        this.a.I0(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void k(int i, int i2) throws IOException {
        this.a.M0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void l(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof j0) {
            s0(i, (j0) list, z);
        } else {
            t0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void m(int i, long j) throws IOException {
        this.a.p0(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void n(int i, boolean z) throws IOException {
        this.a.g0(i, z);
    }

    public void n0(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.G0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += k.O(list.get(i3).intValue());
        }
        this.a.N0(iO);
        while (i2 < list.size()) {
            this.a.H0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void o(int i, int i2) throws IOException {
        this.a.C0(i, i2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    @Deprecated
    public void p(int i) throws IOException {
        this.a.L0(i, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void q(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof j0) {
            Z(i, (j0) list, z);
        } else {
            a0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    @Deprecated
    public void r(int i) throws IOException {
        this.a.L0(i, 4);
    }

    public void r0(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.M0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.L0(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += k.V(list.get(i3).intValue());
        }
        this.a.N0(iV);
        while (i2 < list.size()) {
            this.a.N0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void s(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof z) {
            m0(i, (z) list, z);
        } else {
            n0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void t(int i, List<Double> list, boolean z) throws IOException {
        if (list instanceof m) {
            T(i, (m) list, z);
        } else {
            U(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void u(int i, List<h> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.i0(i, list.get(i2));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void v(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof f0)) {
            while (i2 < list.size()) {
                this.a.K0(i, list.get(i2));
                i2++;
            }
        } else {
            f0 f0Var = (f0) list;
            while (i2 < list.size()) {
                h0(i, f0Var.getRaw(i2));
                i2++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void w(int i, long j) throws IOException {
        this.a.E0(i, j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void x(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof j0) {
            o0(i, (j0) list, z);
        } else {
            p0(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void y(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof z) {
            V(i, (z) list, z);
        } else {
            W(i, list, z);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t1
    public void z(int i, double d) throws IOException {
        this.a.j0(i, d);
    }
}
