package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class n implements f3 {
    private final m a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e3.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e3.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e3.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e3.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e3.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e3.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e3.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e3.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e3.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private n(m mVar) {
        m mVar2 = (m) m0.b(mVar, "output");
        this.a = mVar2;
        mVar2.a = this;
    }

    public static n T(m mVar) {
        n nVar = mVar.a;
        return nVar != null ? nVar : new n(mVar);
    }

    private <V> void U(int i, boolean z, V v, z0.b<Boolean, V> bVar) throws IOException {
        this.a.Y0(i, 2);
        this.a.a1(z0.b(bVar, Boolean.valueOf(z), v));
        z0.g(this.a, bVar, Boolean.valueOf(z), v);
    }

    private <V> void V(int i, z0.b<Integer, V> bVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            V v = map.get(Integer.valueOf(i4));
            this.a.Y0(i, 2);
            this.a.a1(z0.b(bVar, Integer.valueOf(i4), v));
            z0.g(this.a, bVar, Integer.valueOf(i4), v);
        }
    }

    private <V> void W(int i, z0.b<Long, V> bVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            V v = map.get(Long.valueOf(j));
            this.a.Y0(i, 2);
            this.a.a1(z0.b(bVar, Long.valueOf(j), v));
            z0.g(this.a, bVar, Long.valueOf(j), v);
        }
    }

    private <K, V> void X(int i, z0.b<K, V> bVar, Map<K, V> map) throws IOException {
        switch (a.a[bVar.a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    U(i, false, v, bVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    U(i, true, v2, bVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                V(i, bVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case TYPE_MESSAGE_VALUE:
                W(i, bVar, map);
                return;
            case TYPE_BYTES_VALUE:
                Y(i, bVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + bVar.a);
        }
    }

    private <V> void Y(int i, z0.b<String, V> bVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            V v = map.get(str);
            this.a.Y0(i, 2);
            this.a.a1(z0.b(bVar, str, v));
            z0.g(this.a, bVar, str, v);
        }
    }

    private void Z(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.a.W0(i, (String) obj);
        } else {
            this.a.p0(i, (j) obj);
        }
    }

    @Override // com.google.protobuf.f3
    public void A(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.Q0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += m.P(list.get(i3).longValue());
        }
        this.a.a1(iP);
        while (i2 < list.size()) {
            this.a.R0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public f3.a B() {
        return f3.a.ASCENDING;
    }

    @Override // com.google.protobuf.f3
    public void C(int i, long j) throws IOException {
        this.a.H0(i, j);
    }

    @Override // com.google.protobuf.f3
    public void D(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.O0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += m.N(list.get(i3).intValue());
        }
        this.a.a1(iN);
        while (i2 < list.size()) {
            this.a.P0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void E(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.l0(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += m.f(list.get(i3).booleanValue());
        }
        this.a.a1(iF);
        while (i2 < list.size()) {
            this.a.m0(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void F(int i, float f) throws IOException {
        this.a.z0(i, f);
    }

    @Override // com.google.protobuf.f3
    public void G(int i, int i2) throws IOException {
        this.a.t0(i, i2);
    }

    @Override // com.google.protobuf.f3
    public void H(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.H0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += m.A(list.get(i3).longValue());
        }
        this.a.a1(iA);
        while (i2 < list.size()) {
            this.a.I0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void I(int i, int i2) throws IOException {
        this.a.S0(i, i2);
    }

    @Override // com.google.protobuf.f3
    @Deprecated
    public void J(int i, List<?> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            S(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.f3
    public void K(int i, j jVar) throws IOException {
        this.a.p0(i, jVar);
    }

    @Override // com.google.protobuf.f3
    public void L(int i, List<?> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            R(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.f3
    public <K, V> void M(int i, z0.b<K, V> bVar, Map<K, V> map) throws IOException {
        if (this.a.f0()) {
            X(i, bVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.Y0(i, 2);
            this.a.a1(z0.b(bVar, entry.getKey(), entry.getValue()));
            z0.g(this.a, bVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.f3
    public void N(int i, List<?> list, i2 i2Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            Q(i, list.get(i2), i2Var);
        }
    }

    @Override // com.google.protobuf.f3
    public void O(int i, Object obj, i2 i2Var) throws IOException {
        this.a.C0(i, (k1) obj, i2Var);
    }

    @Override // com.google.protobuf.f3
    public void P(int i, List<?> list, i2 i2Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            O(i, list.get(i2), i2Var);
        }
    }

    @Override // com.google.protobuf.f3
    public void Q(int i, Object obj, i2 i2Var) throws IOException {
        this.a.K0(i, (k1) obj, i2Var);
    }

    @Override // com.google.protobuf.f3
    public void R(int i, Object obj) throws IOException {
        this.a.J0(i, (k1) obj);
    }

    @Override // com.google.protobuf.f3
    @Deprecated
    public void S(int i, Object obj) throws IOException {
        this.a.B0(i, (k1) obj);
    }

    @Override // com.google.protobuf.f3
    public void a(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.z0(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += m.s(list.get(i3).floatValue());
        }
        this.a.a1(iS);
        while (i2 < list.size()) {
            this.a.A0(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public final void b(int i, Object obj) throws IOException {
        if (obj instanceof j) {
            this.a.N0(i, (j) obj);
        } else {
            this.a.M0(i, (k1) obj);
        }
    }

    @Override // com.google.protobuf.f3
    public void c(int i, int i2) throws IOException {
        this.a.v0(i, i2);
    }

    @Override // com.google.protobuf.f3
    public void d(int i, String str) throws IOException {
        this.a.W0(i, str);
    }

    @Override // com.google.protobuf.f3
    public void e(int i, long j) throws IOException {
        this.a.b1(i, j);
    }

    @Override // com.google.protobuf.f3
    public void f(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.F0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += m.y(list.get(i3).intValue());
        }
        this.a.a1(iY);
        while (i2 < list.size()) {
            this.a.G0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void g(int i, int i2) throws IOException {
        this.a.F0(i, i2);
    }

    @Override // com.google.protobuf.f3
    public void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += m.o(list.get(i3).intValue());
        }
        this.a.a1(iO);
        while (i2 < list.size()) {
            this.a.w0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void i(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.Z0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += m.Y(list.get(i3).intValue());
        }
        this.a.a1(iY);
        while (i2 < list.size()) {
            this.a.a1(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void j(int i, long j) throws IOException {
        this.a.U0(i, j);
    }

    @Override // com.google.protobuf.f3
    public void k(int i, int i2) throws IOException {
        this.a.Z0(i, i2);
    }

    @Override // com.google.protobuf.f3
    public void l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.b1(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iA0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA0 += m.a0(list.get(i3).longValue());
        }
        this.a.a1(iA0);
        while (i2 < list.size()) {
            this.a.c1(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void m(int i, long j) throws IOException {
        this.a.x0(i, j);
    }

    @Override // com.google.protobuf.f3
    public void n(int i, boolean z) throws IOException {
        this.a.l0(i, z);
    }

    @Override // com.google.protobuf.f3
    public void o(int i, int i2) throws IOException {
        this.a.O0(i, i2);
    }

    @Override // com.google.protobuf.f3
    @Deprecated
    public void p(int i) throws IOException {
        this.a.Y0(i, 3);
    }

    @Override // com.google.protobuf.f3
    public void q(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.x0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += m.q(list.get(i3).longValue());
        }
        this.a.a1(iQ);
        while (i2 < list.size()) {
            this.a.y0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    @Deprecated
    public void r(int i) throws IOException {
        this.a.Y0(i, 4);
    }

    @Override // com.google.protobuf.f3
    public void s(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.S0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += m.R(list.get(i3).intValue());
        }
        this.a.a1(iR);
        while (i2 < list.size()) {
            this.a.T0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void t(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.r0(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += m.k(list.get(i3).doubleValue());
        }
        this.a.a1(iK);
        while (i2 < list.size()) {
            this.a.s0(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void u(int i, List<j> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.p0(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.f3
    public void v(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof u0)) {
            while (i2 < list.size()) {
                this.a.W0(i, list.get(i2));
                i2++;
            }
        } else {
            u0 u0Var = (u0) list;
            while (i2 < list.size()) {
                Z(i, u0Var.getRaw(i2));
                i2++;
            }
        }
    }

    @Override // com.google.protobuf.f3
    public void w(int i, long j) throws IOException {
        this.a.Q0(i, j);
    }

    @Override // com.google.protobuf.f3
    public void x(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.U0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iT = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iT += m.T(list.get(i3).longValue());
        }
        this.a.a1(iT);
        while (i2 < list.size()) {
            this.a.V0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void y(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.t0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.Y0(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += m.m(list.get(i3).intValue());
        }
        this.a.a1(iM);
        while (i2 < list.size()) {
            this.a.u0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.f3
    public void z(int i, double d) throws IOException {
        this.a.r0(i, d);
    }
}
