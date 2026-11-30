package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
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
        k kVar2 = (k) z.b(kVar, "output");
        this.a = kVar2;
        kVar2.a = this;
    }

    public static l P(k kVar) {
        l lVar = kVar.a;
        return lVar != null ? lVar : new l(kVar);
    }

    private <V> void Q(int i, boolean z, V v, j0.a<Boolean, V> aVar) throws IOException {
        this.a.S0(i, 2);
        this.a.U0(j0.b(aVar, Boolean.valueOf(z), v));
        j0.e(this.a, aVar, Boolean.valueOf(z), v);
    }

    private <V> void R(int i, j0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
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
            this.a.S0(i, 2);
            this.a.U0(j0.b(aVar, Integer.valueOf(i4), v));
            j0.e(this.a, aVar, Integer.valueOf(i4), v);
        }
    }

    private <V> void S(int i, j0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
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
            this.a.S0(i, 2);
            this.a.U0(j0.b(aVar, Long.valueOf(j), v));
            j0.e(this.a, aVar, Long.valueOf(j), v);
        }
    }

    private <K, V> void T(int i, j0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.a[aVar.a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    Q(i, false, v, aVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    Q(i, true, v2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i, aVar, map);
                return;
            case 7:
            case Field.PACKED_FIELD_NUMBER /* 8 */:
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                S(i, aVar, map);
                return;
            case 12:
                U(i, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.a);
        }
    }

    private <V> void U(int i, j0.a<String, V> aVar, Map<String, V> map) throws IOException {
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
            this.a.S0(i, 2);
            this.a.U0(j0.b(aVar, str, v));
            j0.e(this.a, aVar, str, v);
        }
    }

    private void V(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.a.Q0(i, (String) obj);
        } else {
            this.a.k0(i, (h) obj);
        }
    }

    @Override // com.google.protobuf.t1
    public void A(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.K0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += k.M(list.get(i3).longValue());
        }
        this.a.U0(iM);
        while (i2 < list.size()) {
            this.a.L0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public t1.a B() {
        return t1.a.ASCENDING;
    }

    @Override // com.google.protobuf.t1
    public void C(int i, long j) throws IOException {
        this.a.C0(i, j);
    }

    @Override // com.google.protobuf.t1
    public void D(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.I0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += k.K(list.get(i3).intValue());
        }
        this.a.U0(iK);
        while (i2 < list.size()) {
            this.a.J0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void E(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.g0(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += k.e(list.get(i3).booleanValue());
        }
        this.a.U0(iE);
        while (i2 < list.size()) {
            this.a.h0(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void F(int i, float f) throws IOException {
        this.a.u0(i, f);
    }

    @Override // com.google.protobuf.t1
    public void G(int i, int i2) throws IOException {
        this.a.o0(i, i2);
    }

    @Override // com.google.protobuf.t1
    public void H(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.C0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += k.y(list.get(i3).longValue());
        }
        this.a.U0(iY);
        while (i2 < list.size()) {
            this.a.D0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void I(int i, int i2) throws IOException {
        this.a.M0(i, i2);
    }

    @Override // com.google.protobuf.t1
    public void J(int i, h hVar) throws IOException {
        this.a.k0(i, hVar);
    }

    @Override // com.google.protobuf.t1
    public <K, V> void K(int i, j0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.a.b0()) {
            T(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.S0(i, 2);
            this.a.U0(j0.b(aVar, entry.getKey(), entry.getValue()));
            j0.e(this.a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.t1
    public void L(int i, List<?> list, f1 f1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            O(i, list.get(i2), f1Var);
        }
    }

    @Override // com.google.protobuf.t1
    public void M(int i, Object obj, f1 f1Var) throws IOException {
        this.a.x0(i, (q0) obj, f1Var);
    }

    @Override // com.google.protobuf.t1
    public void N(int i, List<?> list, f1 f1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            M(i, list.get(i2), f1Var);
        }
    }

    @Override // com.google.protobuf.t1
    public void O(int i, Object obj, f1 f1Var) throws IOException {
        this.a.E0(i, (q0) obj, f1Var);
    }

    @Override // com.google.protobuf.t1
    public void a(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.u0(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += k.r(list.get(i3).floatValue());
        }
        this.a.U0(iR);
        while (i2 < list.size()) {
            this.a.v0(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public final void b(int i, Object obj) throws IOException {
        if (obj instanceof h) {
            this.a.H0(i, (h) obj);
        } else {
            this.a.G0(i, (q0) obj);
        }
    }

    @Override // com.google.protobuf.t1
    public void c(int i, int i2) throws IOException {
        this.a.q0(i, i2);
    }

    @Override // com.google.protobuf.t1
    public void d(int i, String str) throws IOException {
        this.a.Q0(i, str);
    }

    @Override // com.google.protobuf.t1
    public void e(int i, long j) throws IOException {
        this.a.V0(i, j);
    }

    @Override // com.google.protobuf.t1
    public void f(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.A0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += k.w(list.get(i3).intValue());
        }
        this.a.U0(iW);
        while (i2 < list.size()) {
            this.a.B0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void g(int i, int i2) throws IOException {
        this.a.A0(i, i2);
    }

    @Override // com.google.protobuf.t1
    public void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.q0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += k.n(list.get(i3).intValue());
        }
        this.a.U0(iN);
        while (i2 < list.size()) {
            this.a.r0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void i(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.T0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += k.V(list.get(i3).intValue());
        }
        this.a.U0(iV);
        while (i2 < list.size()) {
            this.a.U0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void j(int i, long j) throws IOException {
        this.a.O0(i, j);
    }

    @Override // com.google.protobuf.t1
    public void k(int i, int i2) throws IOException {
        this.a.T0(i, i2);
    }

    @Override // com.google.protobuf.t1
    public void l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.V0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iX = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iX += k.X(list.get(i3).longValue());
        }
        this.a.U0(iX);
        while (i2 < list.size()) {
            this.a.W0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void m(int i, long j) throws IOException {
        this.a.s0(i, j);
    }

    @Override // com.google.protobuf.t1
    public void n(int i, boolean z) throws IOException {
        this.a.g0(i, z);
    }

    @Override // com.google.protobuf.t1
    public void o(int i, int i2) throws IOException {
        this.a.I0(i, i2);
    }

    @Override // com.google.protobuf.t1
    @Deprecated
    public void p(int i) throws IOException {
        this.a.S0(i, 3);
    }

    @Override // com.google.protobuf.t1
    public void q(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.s0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += k.p(list.get(i3).longValue());
        }
        this.a.U0(iP);
        while (i2 < list.size()) {
            this.a.t0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    @Deprecated
    public void r(int i) throws IOException {
        this.a.S0(i, 4);
    }

    @Override // com.google.protobuf.t1
    public void s(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.M0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += k.O(list.get(i3).intValue());
        }
        this.a.U0(iO);
        while (i2 < list.size()) {
            this.a.N0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void t(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m0(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += k.j(list.get(i3).doubleValue());
        }
        this.a.U0(iJ);
        while (i2 < list.size()) {
            this.a.n0(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void u(int i, List<h> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.k0(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.t1
    public void v(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof f0)) {
            while (i2 < list.size()) {
                this.a.Q0(i, list.get(i2));
                i2++;
            }
        } else {
            f0 f0Var = (f0) list;
            while (i2 < list.size()) {
                V(i, f0Var.getRaw(i2));
                i2++;
            }
        }
    }

    @Override // com.google.protobuf.t1
    public void w(int i, long j) throws IOException {
        this.a.K0(i, j);
    }

    @Override // com.google.protobuf.t1
    public void x(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.O0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += k.Q(list.get(i3).longValue());
        }
        this.a.U0(iQ);
        while (i2 < list.size()) {
            this.a.P0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void y(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.S0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += k.l(list.get(i3).intValue());
        }
        this.a.U0(iL);
        while (i2 < list.size()) {
            this.a.p0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.t1
    public void z(int i, double d) throws IOException {
        this.a.m0(i, d);
    }
}
