package androidx.datastore.preferences.protobuf;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class k implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f7711a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7712a;

        static {
            int[] iArr = new int[s1.b.values().length];
            f7712a = iArr;
            try {
                iArr[s1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7712a[s1.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7712a[s1.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7712a[s1.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7712a[s1.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7712a[s1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7712a[s1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7712a[s1.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7712a[s1.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7712a[s1.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7712a[s1.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7712a[s1.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private k(j jVar) {
        j jVar2 = (j) z.b(jVar, "output");
        this.f7711a = jVar2;
        jVar2.f7678a = this;
    }

    public static k P(j jVar) {
        k kVar = jVar.f7678a;
        return kVar != null ? kVar : new k(jVar);
    }

    private void Q(int i6, e eVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < eVar.size()) {
                this.f7711a.j0(i6, eVar.e(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iE = 0;
        for (int i8 = 0; i8 < eVar.size(); i8++) {
            iE += j.e(eVar.e(i8));
        }
        this.f7711a.X0(iE);
        while (i7 < eVar.size()) {
            this.f7711a.k0(eVar.e(i7));
            i7++;
        }
    }

    private void R(int i6, List<Boolean> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.j0(i6, list.get(i7).booleanValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iE = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iE += j.e(list.get(i8).booleanValue());
        }
        this.f7711a.X0(iE);
        while (i7 < list.size()) {
            this.f7711a.k0(list.get(i7).booleanValue());
            i7++;
        }
    }

    private <V> void S(int i6, boolean z5, V v5, k0.a<Boolean, V> aVar) throws IOException {
        this.f7711a.V0(i6, 2);
        this.f7711a.X0(k0.b(aVar, Boolean.valueOf(z5), v5));
        k0.e(this.f7711a, aVar, Boolean.valueOf(z5), v5);
    }

    private <V> void T(int i6, k0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = it.next().intValue();
            i7++;
        }
        Arrays.sort(iArr);
        for (int i8 = 0; i8 < size; i8++) {
            int i9 = iArr[i8];
            V v5 = map.get(Integer.valueOf(i9));
            this.f7711a.V0(i6, 2);
            this.f7711a.X0(k0.b(aVar, Integer.valueOf(i9), v5));
            k0.e(this.f7711a, aVar, Integer.valueOf(i9), v5);
        }
    }

    private <V> void U(int i6, k0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            jArr[i7] = it.next().longValue();
            i7++;
        }
        Arrays.sort(jArr);
        for (int i8 = 0; i8 < size; i8++) {
            long j6 = jArr[i8];
            V v5 = map.get(Long.valueOf(j6));
            this.f7711a.V0(i6, 2);
            this.f7711a.X0(k0.b(aVar, Long.valueOf(j6), v5));
            k0.e(this.f7711a, aVar, Long.valueOf(j6), v5);
        }
    }

    private <K, V> void V(int i6, k0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f7712a[aVar.f7716a.ordinal()]) {
            case 1:
                V v5 = map.get(Boolean.FALSE);
                if (v5 != null) {
                    S(i6, false, v5, aVar);
                }
                V v6 = map.get(Boolean.TRUE);
                if (v6 != null) {
                    S(i6, true, v6, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                T(i6, aVar, map);
                return;
            case 7:
            case 8:
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
            case 10:
            case 11:
                U(i6, aVar, map);
                return;
            case 12:
                W(i6, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f7716a);
        }
    }

    private <V> void W(int i6, k0.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            strArr[i7] = it.next();
            i7++;
        }
        Arrays.sort(strArr);
        for (int i8 = 0; i8 < size; i8++) {
            String str = strArr[i8];
            V v5 = map.get(str);
            this.f7711a.V0(i6, 2);
            this.f7711a.X0(k0.b(aVar, str, v5));
            k0.e(this.f7711a, aVar, str, v5);
        }
    }

    private void X(int i6, l lVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < lVar.size()) {
                this.f7711a.p0(i6, lVar.e(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iJ = 0;
        for (int i8 = 0; i8 < lVar.size(); i8++) {
            iJ += j.j(lVar.e(i8));
        }
        this.f7711a.X0(iJ);
        while (i7 < lVar.size()) {
            this.f7711a.q0(lVar.e(i7));
            i7++;
        }
    }

    private void Y(int i6, List<Double> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.p0(i6, list.get(i7).doubleValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iJ = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iJ += j.j(list.get(i8).doubleValue());
        }
        this.f7711a.X0(iJ);
        while (i7 < list.size()) {
            this.f7711a.q0(list.get(i7).doubleValue());
            i7++;
        }
    }

    private void Z(int i6, y yVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < yVar.size()) {
                this.f7711a.r0(i6, yVar.getInt(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iL = 0;
        for (int i8 = 0; i8 < yVar.size(); i8++) {
            iL += j.l(yVar.getInt(i8));
        }
        this.f7711a.X0(iL);
        while (i7 < yVar.size()) {
            this.f7711a.s0(yVar.getInt(i7));
            i7++;
        }
    }

    private void a0(int i6, List<Integer> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.r0(i6, list.get(i7).intValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iL = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iL += j.l(list.get(i8).intValue());
        }
        this.f7711a.X0(iL);
        while (i7 < list.size()) {
            this.f7711a.s0(list.get(i7).intValue());
            i7++;
        }
    }

    private void b0(int i6, y yVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < yVar.size()) {
                this.f7711a.t0(i6, yVar.getInt(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iN = 0;
        for (int i8 = 0; i8 < yVar.size(); i8++) {
            iN += j.n(yVar.getInt(i8));
        }
        this.f7711a.X0(iN);
        while (i7 < yVar.size()) {
            this.f7711a.u0(yVar.getInt(i7));
            i7++;
        }
    }

    private void c0(int i6, List<Integer> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.t0(i6, list.get(i7).intValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iN = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iN += j.n(list.get(i8).intValue());
        }
        this.f7711a.X0(iN);
        while (i7 < list.size()) {
            this.f7711a.u0(list.get(i7).intValue());
            i7++;
        }
    }

    private void d0(int i6, i0 i0Var, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < i0Var.size()) {
                this.f7711a.v0(i6, i0Var.j(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iP = 0;
        for (int i8 = 0; i8 < i0Var.size(); i8++) {
            iP += j.p(i0Var.j(i8));
        }
        this.f7711a.X0(iP);
        while (i7 < i0Var.size()) {
            this.f7711a.w0(i0Var.j(i7));
            i7++;
        }
    }

    private void e0(int i6, List<Long> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.v0(i6, list.get(i7).longValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iP = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iP += j.p(list.get(i8).longValue());
        }
        this.f7711a.X0(iP);
        while (i7 < list.size()) {
            this.f7711a.w0(list.get(i7).longValue());
            i7++;
        }
    }

    private void f0(int i6, v vVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < vVar.size()) {
                this.f7711a.x0(i6, vVar.e(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iR = 0;
        for (int i8 = 0; i8 < vVar.size(); i8++) {
            iR += j.r(vVar.e(i8));
        }
        this.f7711a.X0(iR);
        while (i7 < vVar.size()) {
            this.f7711a.y0(vVar.e(i7));
            i7++;
        }
    }

    private void g0(int i6, List<Float> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.x0(i6, list.get(i7).floatValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iR = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iR += j.r(list.get(i8).floatValue());
        }
        this.f7711a.X0(iR);
        while (i7 < list.size()) {
            this.f7711a.y0(list.get(i7).floatValue());
            i7++;
        }
    }

    private void h0(int i6, y yVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < yVar.size()) {
                this.f7711a.D0(i6, yVar.getInt(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iW = 0;
        for (int i8 = 0; i8 < yVar.size(); i8++) {
            iW += j.w(yVar.getInt(i8));
        }
        this.f7711a.X0(iW);
        while (i7 < yVar.size()) {
            this.f7711a.E0(yVar.getInt(i7));
            i7++;
        }
    }

    private void i0(int i6, List<Integer> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.D0(i6, list.get(i7).intValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iW = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iW += j.w(list.get(i8).intValue());
        }
        this.f7711a.X0(iW);
        while (i7 < list.size()) {
            this.f7711a.E0(list.get(i7).intValue());
            i7++;
        }
    }

    private void j0(int i6, i0 i0Var, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < i0Var.size()) {
                this.f7711a.F0(i6, i0Var.j(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iY = 0;
        for (int i8 = 0; i8 < i0Var.size(); i8++) {
            iY += j.y(i0Var.j(i8));
        }
        this.f7711a.X0(iY);
        while (i7 < i0Var.size()) {
            this.f7711a.G0(i0Var.j(i7));
            i7++;
        }
    }

    private void k0(int i6, List<Long> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.F0(i6, list.get(i7).longValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iY = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iY += j.y(list.get(i8).longValue());
        }
        this.f7711a.X0(iY);
        while (i7 < list.size()) {
            this.f7711a.G0(list.get(i7).longValue());
            i7++;
        }
    }

    private void l0(int i6, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f7711a.T0(i6, (String) obj);
        } else {
            this.f7711a.n0(i6, (g) obj);
        }
    }

    private void m0(int i6, y yVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < yVar.size()) {
                this.f7711a.L0(i6, yVar.getInt(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iL = 0;
        for (int i8 = 0; i8 < yVar.size(); i8++) {
            iL += j.L(yVar.getInt(i8));
        }
        this.f7711a.X0(iL);
        while (i7 < yVar.size()) {
            this.f7711a.M0(yVar.getInt(i7));
            i7++;
        }
    }

    private void n0(int i6, List<Integer> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.L0(i6, list.get(i7).intValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iL = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iL += j.L(list.get(i8).intValue());
        }
        this.f7711a.X0(iL);
        while (i7 < list.size()) {
            this.f7711a.M0(list.get(i7).intValue());
            i7++;
        }
    }

    private void o0(int i6, i0 i0Var, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < i0Var.size()) {
                this.f7711a.N0(i6, i0Var.j(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iN = 0;
        for (int i8 = 0; i8 < i0Var.size(); i8++) {
            iN += j.N(i0Var.j(i8));
        }
        this.f7711a.X0(iN);
        while (i7 < i0Var.size()) {
            this.f7711a.O0(i0Var.j(i7));
            i7++;
        }
    }

    private void p0(int i6, List<Long> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.N0(i6, list.get(i7).longValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iN = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iN += j.N(list.get(i8).longValue());
        }
        this.f7711a.X0(iN);
        while (i7 < list.size()) {
            this.f7711a.O0(list.get(i7).longValue());
            i7++;
        }
    }

    private void q0(int i6, y yVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < yVar.size()) {
                this.f7711a.P0(i6, yVar.getInt(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iP = 0;
        for (int i8 = 0; i8 < yVar.size(); i8++) {
            iP += j.P(yVar.getInt(i8));
        }
        this.f7711a.X0(iP);
        while (i7 < yVar.size()) {
            this.f7711a.Q0(yVar.getInt(i7));
            i7++;
        }
    }

    private void s0(int i6, i0 i0Var, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < i0Var.size()) {
                this.f7711a.R0(i6, i0Var.j(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iR = 0;
        for (int i8 = 0; i8 < i0Var.size(); i8++) {
            iR += j.R(i0Var.j(i8));
        }
        this.f7711a.X0(iR);
        while (i7 < i0Var.size()) {
            this.f7711a.S0(i0Var.j(i7));
            i7++;
        }
    }

    private void t0(int i6, List<Long> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.R0(i6, list.get(i7).longValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iR = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iR += j.R(list.get(i8).longValue());
        }
        this.f7711a.X0(iR);
        while (i7 < list.size()) {
            this.f7711a.S0(list.get(i7).longValue());
            i7++;
        }
    }

    private void u0(int i6, y yVar, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < yVar.size()) {
                this.f7711a.W0(i6, yVar.getInt(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iW = 0;
        for (int i8 = 0; i8 < yVar.size(); i8++) {
            iW += j.W(yVar.getInt(i8));
        }
        this.f7711a.X0(iW);
        while (i7 < yVar.size()) {
            this.f7711a.X0(yVar.getInt(i7));
            i7++;
        }
    }

    private void w0(int i6, i0 i0Var, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < i0Var.size()) {
                this.f7711a.Y0(i6, i0Var.j(i7));
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iY = 0;
        for (int i8 = 0; i8 < i0Var.size(); i8++) {
            iY += j.Y(i0Var.j(i8));
        }
        this.f7711a.X0(iY);
        while (i7 < i0Var.size()) {
            this.f7711a.Z0(i0Var.j(i7));
            i7++;
        }
    }

    private void x0(int i6, List<Long> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.Y0(i6, list.get(i7).longValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iY = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iY += j.Y(list.get(i8).longValue());
        }
        this.f7711a.X0(iY);
        while (i7 < list.size()) {
            this.f7711a.Z0(list.get(i7).longValue());
            i7++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void A(int i6, List<Long> list, boolean z5) throws IOException {
        if (list instanceof i0) {
            o0(i6, (i0) list, z5);
        } else {
            p0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public t1.a B() {
        return t1.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void C(int i6, long j6) throws IOException {
        this.f7711a.F0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void D(int i6, List<Integer> list, boolean z5) throws IOException {
        if (list instanceof y) {
            m0(i6, (y) list, z5);
        } else {
            n0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void E(int i6, List<Boolean> list, boolean z5) throws IOException {
        if (list instanceof e) {
            Q(i6, (e) list, z5);
        } else {
            R(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void F(int i6, float f6) throws IOException {
        this.f7711a.x0(i6, f6);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void G(int i6, int i7) throws IOException {
        this.f7711a.r0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void H(int i6, List<Long> list, boolean z5) throws IOException {
        if (list instanceof i0) {
            j0(i6, (i0) list, z5);
        } else {
            k0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void I(int i6, int i7) throws IOException {
        this.f7711a.P0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void J(int i6, g gVar) throws IOException {
        this.f7711a.n0(i6, gVar);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void K(int i6, Object obj, g1 g1Var) throws IOException {
        this.f7711a.H0(i6, (r0) obj, g1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public <K, V> void L(int i6, k0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f7711a.d0()) {
            V(i6, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f7711a.V0(i6, 2);
            this.f7711a.X0(k0.b(aVar, entry.getKey(), entry.getValue()));
            k0.e(this.f7711a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void M(int i6, List<?> list, g1 g1Var) throws IOException {
        for (int i7 = 0; i7 < list.size(); i7++) {
            N(i6, list.get(i7), g1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void N(int i6, Object obj, g1 g1Var) throws IOException {
        this.f7711a.A0(i6, (r0) obj, g1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void O(int i6, List<?> list, g1 g1Var) throws IOException {
        for (int i7 = 0; i7 < list.size(); i7++) {
            K(i6, list.get(i7), g1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void a(int i6, List<Float> list, boolean z5) throws IOException {
        if (list instanceof v) {
            f0(i6, (v) list, z5);
        } else {
            g0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public final void b(int i6, Object obj) throws IOException {
        if (obj instanceof g) {
            this.f7711a.K0(i6, (g) obj);
        } else {
            this.f7711a.J0(i6, (r0) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void c(int i6, int i7) throws IOException {
        this.f7711a.t0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void d(int i6, String str) throws IOException {
        this.f7711a.T0(i6, str);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void e(int i6, long j6) throws IOException {
        this.f7711a.Y0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void f(int i6, List<Integer> list, boolean z5) throws IOException {
        if (list instanceof y) {
            h0(i6, (y) list, z5);
        } else {
            i0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void g(int i6, int i7) throws IOException {
        this.f7711a.D0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void h(int i6, List<Integer> list, boolean z5) throws IOException {
        if (list instanceof y) {
            b0(i6, (y) list, z5);
        } else {
            c0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void i(int i6, List<Integer> list, boolean z5) throws IOException {
        if (list instanceof y) {
            u0(i6, (y) list, z5);
        } else {
            v0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void j(int i6, long j6) throws IOException {
        this.f7711a.R0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void k(int i6, int i7) throws IOException {
        this.f7711a.W0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void l(int i6, List<Long> list, boolean z5) throws IOException {
        if (list instanceof i0) {
            w0(i6, (i0) list, z5);
        } else {
            x0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void m(int i6, long j6) throws IOException {
        this.f7711a.v0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void n(int i6, boolean z5) throws IOException {
        this.f7711a.j0(i6, z5);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void o(int i6, int i7) throws IOException {
        this.f7711a.L0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    @Deprecated
    public void p(int i6) throws IOException {
        this.f7711a.V0(i6, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void q(int i6, List<Long> list, boolean z5) throws IOException {
        if (list instanceof i0) {
            d0(i6, (i0) list, z5);
        } else {
            e0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    @Deprecated
    public void r(int i6) throws IOException {
        this.f7711a.V0(i6, 4);
    }

    public void r0(int i6, List<Integer> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.P0(i6, list.get(i7).intValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iP = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iP += j.P(list.get(i8).intValue());
        }
        this.f7711a.X0(iP);
        while (i7 < list.size()) {
            this.f7711a.Q0(list.get(i7).intValue());
            i7++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void s(int i6, List<Integer> list, boolean z5) throws IOException {
        if (list instanceof y) {
            q0(i6, (y) list, z5);
        } else {
            r0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void t(int i6, List<Double> list, boolean z5) throws IOException {
        if (list instanceof l) {
            X(i6, (l) list, z5);
        } else {
            Y(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void u(int i6, List<g> list) throws IOException {
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f7711a.n0(i6, list.get(i7));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void v(int i6, List<String> list) throws IOException {
        int i7 = 0;
        if (!(list instanceof e0)) {
            while (i7 < list.size()) {
                this.f7711a.T0(i6, list.get(i7));
                i7++;
            }
        } else {
            e0 e0Var = (e0) list;
            while (i7 < list.size()) {
                l0(i6, e0Var.getRaw(i7));
                i7++;
            }
        }
    }

    public void v0(int i6, List<Integer> list, boolean z5) throws IOException {
        int i7 = 0;
        if (!z5) {
            while (i7 < list.size()) {
                this.f7711a.W0(i6, list.get(i7).intValue());
                i7++;
            }
            return;
        }
        this.f7711a.V0(i6, 2);
        int iW = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iW += j.W(list.get(i8).intValue());
        }
        this.f7711a.X0(iW);
        while (i7 < list.size()) {
            this.f7711a.X0(list.get(i7).intValue());
            i7++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void w(int i6, long j6) throws IOException {
        this.f7711a.N0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void x(int i6, List<Long> list, boolean z5) throws IOException {
        if (list instanceof i0) {
            s0(i6, (i0) list, z5);
        } else {
            t0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void y(int i6, List<Integer> list, boolean z5) throws IOException {
        if (list instanceof y) {
            Z(i6, (y) list, z5);
        } else {
            a0(i6, list, z5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t1
    public void z(int i6, double d6) throws IOException {
        this.f7711a.p0(i6, d6);
    }
}
