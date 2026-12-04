package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0813j implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f8819a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$a */
    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8820a;

        static {
            int[] iArr = new int[q0.b.values().length];
            f8820a = iArr;
            try {
                iArr[q0.b.f8882j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8820a[q0.b.f8881i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8820a[q0.b.f8879g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8820a[q0.b.f8889q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8820a[q0.b.f8891s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8820a[q0.b.f8887o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8820a[q0.b.f8880h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8820a[q0.b.f8877e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8820a[q0.b.f8890r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8820a[q0.b.f8892t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8820a[q0.b.f8878f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8820a[q0.b.f8883k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private C0813j(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) C0827y.b(codedOutputStream, "output");
        this.f8819a = codedOutputStream2;
        codedOutputStream2.f8675a = this;
    }

    public static C0813j P(CodedOutputStream codedOutputStream) {
        C0813j c0813j = codedOutputStream.f8675a;
        return c0813j != null ? c0813j : new C0813j(codedOutputStream);
    }

    private void Q(int i5, C0808e c0808e, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0808e.size()) {
                this.f8819a.j0(i5, c0808e.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iE = 0;
        for (int i7 = 0; i7 < c0808e.size(); i7++) {
            iE += CodedOutputStream.e(c0808e.n(i7));
        }
        this.f8819a.X0(iE);
        while (i6 < c0808e.size()) {
            this.f8819a.k0(c0808e.n(i6));
            i6++;
        }
    }

    private void R(int i5, List<Boolean> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.j0(i5, list.get(i6).booleanValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iE = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iE += CodedOutputStream.e(list.get(i7).booleanValue());
        }
        this.f8819a.X0(iE);
        while (i6 < list.size()) {
            this.f8819a.k0(list.get(i6).booleanValue());
            i6++;
        }
    }

    private <V> void S(int i5, boolean z4, V v4, I.a<Boolean, V> aVar) throws IOException {
        this.f8819a.V0(i5, 2);
        this.f8819a.X0(I.b(aVar, Boolean.valueOf(z4), v4));
        I.e(this.f8819a, aVar, Boolean.valueOf(z4), v4);
    }

    private <V> void T(int i5, I.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            iArr[i6] = it.next().intValue();
            i6++;
        }
        Arrays.sort(iArr);
        for (int i7 = 0; i7 < size; i7++) {
            int i8 = iArr[i7];
            V v4 = map.get(Integer.valueOf(i8));
            this.f8819a.V0(i5, 2);
            this.f8819a.X0(I.b(aVar, Integer.valueOf(i8), v4));
            I.e(this.f8819a, aVar, Integer.valueOf(i8), v4);
        }
    }

    private <V> void U(int i5, I.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            jArr[i6] = it.next().longValue();
            i6++;
        }
        Arrays.sort(jArr);
        for (int i7 = 0; i7 < size; i7++) {
            long j5 = jArr[i7];
            V v4 = map.get(Long.valueOf(j5));
            this.f8819a.V0(i5, 2);
            this.f8819a.X0(I.b(aVar, Long.valueOf(j5), v4));
            I.e(this.f8819a, aVar, Long.valueOf(j5), v4);
        }
    }

    private <K, V> void V(int i5, I.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f8820a[aVar.f8698a.ordinal()]) {
            case 1:
                V v4 = map.get(Boolean.FALSE);
                if (v4 != null) {
                    S(i5, false, v4, aVar);
                }
                V v5 = map.get(Boolean.TRUE);
                if (v5 != null) {
                    S(i5, true, v5, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                T(i5, aVar, map);
                return;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
                U(i5, aVar, map);
                return;
            case 12:
                W(i5, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f8698a);
        }
    }

    private <V> void W(int i5, I.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i6 = 0;
        while (it.hasNext()) {
            strArr[i6] = it.next();
            i6++;
        }
        Arrays.sort(strArr);
        for (int i7 = 0; i7 < size; i7++) {
            String str = strArr[i7];
            V v4 = map.get(str);
            this.f8819a.V0(i5, 2);
            this.f8819a.X0(I.b(aVar, str, v4));
            I.e(this.f8819a, aVar, str, v4);
        }
    }

    private void X(int i5, C0814k c0814k, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0814k.size()) {
                this.f8819a.p0(i5, c0814k.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iJ = 0;
        for (int i7 = 0; i7 < c0814k.size(); i7++) {
            iJ += CodedOutputStream.j(c0814k.n(i7));
        }
        this.f8819a.X0(iJ);
        while (i6 < c0814k.size()) {
            this.f8819a.q0(c0814k.n(i6));
            i6++;
        }
    }

    private void Y(int i5, List<Double> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.p0(i5, list.get(i6).doubleValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iJ = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iJ += CodedOutputStream.j(list.get(i7).doubleValue());
        }
        this.f8819a.X0(iJ);
        while (i6 < list.size()) {
            this.f8819a.q0(list.get(i6).doubleValue());
            i6++;
        }
    }

    private void Z(int i5, C0826x c0826x, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0826x.size()) {
                this.f8819a.r0(i5, c0826x.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iL = 0;
        for (int i7 = 0; i7 < c0826x.size(); i7++) {
            iL += CodedOutputStream.l(c0826x.n(i7));
        }
        this.f8819a.X0(iL);
        while (i6 < c0826x.size()) {
            this.f8819a.s0(c0826x.n(i6));
            i6++;
        }
    }

    private void a0(int i5, List<Integer> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.r0(i5, list.get(i6).intValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iL = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iL += CodedOutputStream.l(list.get(i7).intValue());
        }
        this.f8819a.X0(iL);
        while (i6 < list.size()) {
            this.f8819a.s0(list.get(i6).intValue());
            i6++;
        }
    }

    private void b0(int i5, C0826x c0826x, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0826x.size()) {
                this.f8819a.t0(i5, c0826x.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iN = 0;
        for (int i7 = 0; i7 < c0826x.size(); i7++) {
            iN += CodedOutputStream.n(c0826x.n(i7));
        }
        this.f8819a.X0(iN);
        while (i6 < c0826x.size()) {
            this.f8819a.u0(c0826x.n(i6));
            i6++;
        }
    }

    private void c0(int i5, List<Integer> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.t0(i5, list.get(i6).intValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iN = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iN += CodedOutputStream.n(list.get(i7).intValue());
        }
        this.f8819a.X0(iN);
        while (i6 < list.size()) {
            this.f8819a.u0(list.get(i6).intValue());
            i6++;
        }
    }

    private void d0(int i5, G g5, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < g5.size()) {
                this.f8819a.v0(i5, g5.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iP = 0;
        for (int i7 = 0; i7 < g5.size(); i7++) {
            iP += CodedOutputStream.p(g5.n(i7));
        }
        this.f8819a.X0(iP);
        while (i6 < g5.size()) {
            this.f8819a.w0(g5.n(i6));
            i6++;
        }
    }

    private void e0(int i5, List<Long> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.v0(i5, list.get(i6).longValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iP = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iP += CodedOutputStream.p(list.get(i7).longValue());
        }
        this.f8819a.X0(iP);
        while (i6 < list.size()) {
            this.f8819a.w0(list.get(i6).longValue());
            i6++;
        }
    }

    private void f0(int i5, C0823u c0823u, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0823u.size()) {
                this.f8819a.x0(i5, c0823u.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iR = 0;
        for (int i7 = 0; i7 < c0823u.size(); i7++) {
            iR += CodedOutputStream.r(c0823u.n(i7));
        }
        this.f8819a.X0(iR);
        while (i6 < c0823u.size()) {
            this.f8819a.y0(c0823u.n(i6));
            i6++;
        }
    }

    private void g0(int i5, List<Float> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.x0(i5, list.get(i6).floatValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iR = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iR += CodedOutputStream.r(list.get(i7).floatValue());
        }
        this.f8819a.X0(iR);
        while (i6 < list.size()) {
            this.f8819a.y0(list.get(i6).floatValue());
            i6++;
        }
    }

    private void h0(int i5, C0826x c0826x, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0826x.size()) {
                this.f8819a.D0(i5, c0826x.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iW = 0;
        for (int i7 = 0; i7 < c0826x.size(); i7++) {
            iW += CodedOutputStream.w(c0826x.n(i7));
        }
        this.f8819a.X0(iW);
        while (i6 < c0826x.size()) {
            this.f8819a.E0(c0826x.n(i6));
            i6++;
        }
    }

    private void i0(int i5, List<Integer> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.D0(i5, list.get(i6).intValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iW = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iW += CodedOutputStream.w(list.get(i7).intValue());
        }
        this.f8819a.X0(iW);
        while (i6 < list.size()) {
            this.f8819a.E0(list.get(i6).intValue());
            i6++;
        }
    }

    private void j0(int i5, G g5, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < g5.size()) {
                this.f8819a.F0(i5, g5.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iY = 0;
        for (int i7 = 0; i7 < g5.size(); i7++) {
            iY += CodedOutputStream.y(g5.n(i7));
        }
        this.f8819a.X0(iY);
        while (i6 < g5.size()) {
            this.f8819a.G0(g5.n(i6));
            i6++;
        }
    }

    private void k0(int i5, List<Long> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.F0(i5, list.get(i6).longValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iY = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iY += CodedOutputStream.y(list.get(i7).longValue());
        }
        this.f8819a.X0(iY);
        while (i6 < list.size()) {
            this.f8819a.G0(list.get(i6).longValue());
            i6++;
        }
    }

    private void l0(int i5, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f8819a.T0(i5, (String) obj);
        } else {
            this.f8819a.n0(i5, (AbstractC0810g) obj);
        }
    }

    private void m0(int i5, C0826x c0826x, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0826x.size()) {
                this.f8819a.L0(i5, c0826x.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iL = 0;
        for (int i7 = 0; i7 < c0826x.size(); i7++) {
            iL += CodedOutputStream.L(c0826x.n(i7));
        }
        this.f8819a.X0(iL);
        while (i6 < c0826x.size()) {
            this.f8819a.M0(c0826x.n(i6));
            i6++;
        }
    }

    private void n0(int i5, List<Integer> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.L0(i5, list.get(i6).intValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iL = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iL += CodedOutputStream.L(list.get(i7).intValue());
        }
        this.f8819a.X0(iL);
        while (i6 < list.size()) {
            this.f8819a.M0(list.get(i6).intValue());
            i6++;
        }
    }

    private void o0(int i5, G g5, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < g5.size()) {
                this.f8819a.N0(i5, g5.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iN = 0;
        for (int i7 = 0; i7 < g5.size(); i7++) {
            iN += CodedOutputStream.N(g5.n(i7));
        }
        this.f8819a.X0(iN);
        while (i6 < g5.size()) {
            this.f8819a.O0(g5.n(i6));
            i6++;
        }
    }

    private void p0(int i5, List<Long> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.N0(i5, list.get(i6).longValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iN = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iN += CodedOutputStream.N(list.get(i7).longValue());
        }
        this.f8819a.X0(iN);
        while (i6 < list.size()) {
            this.f8819a.O0(list.get(i6).longValue());
            i6++;
        }
    }

    private void q0(int i5, C0826x c0826x, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0826x.size()) {
                this.f8819a.P0(i5, c0826x.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iP = 0;
        for (int i7 = 0; i7 < c0826x.size(); i7++) {
            iP += CodedOutputStream.P(c0826x.n(i7));
        }
        this.f8819a.X0(iP);
        while (i6 < c0826x.size()) {
            this.f8819a.Q0(c0826x.n(i6));
            i6++;
        }
    }

    private void s0(int i5, G g5, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < g5.size()) {
                this.f8819a.R0(i5, g5.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iR = 0;
        for (int i7 = 0; i7 < g5.size(); i7++) {
            iR += CodedOutputStream.R(g5.n(i7));
        }
        this.f8819a.X0(iR);
        while (i6 < g5.size()) {
            this.f8819a.S0(g5.n(i6));
            i6++;
        }
    }

    private void t0(int i5, List<Long> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.R0(i5, list.get(i6).longValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iR = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iR += CodedOutputStream.R(list.get(i7).longValue());
        }
        this.f8819a.X0(iR);
        while (i6 < list.size()) {
            this.f8819a.S0(list.get(i6).longValue());
            i6++;
        }
    }

    private void u0(int i5, C0826x c0826x, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < c0826x.size()) {
                this.f8819a.W0(i5, c0826x.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iW = 0;
        for (int i7 = 0; i7 < c0826x.size(); i7++) {
            iW += CodedOutputStream.W(c0826x.n(i7));
        }
        this.f8819a.X0(iW);
        while (i6 < c0826x.size()) {
            this.f8819a.X0(c0826x.n(i6));
            i6++;
        }
    }

    private void w0(int i5, G g5, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < g5.size()) {
                this.f8819a.Y0(i5, g5.n(i6));
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iY = 0;
        for (int i7 = 0; i7 < g5.size(); i7++) {
            iY += CodedOutputStream.Y(g5.n(i7));
        }
        this.f8819a.X0(iY);
        while (i6 < g5.size()) {
            this.f8819a.Z0(g5.n(i6));
            i6++;
        }
    }

    private void x0(int i5, List<Long> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.Y0(i5, list.get(i6).longValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iY = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iY += CodedOutputStream.Y(list.get(i7).longValue());
        }
        this.f8819a.X0(iY);
        while (i6 < list.size()) {
            this.f8819a.Z0(list.get(i6).longValue());
            i6++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void A(int i5, long j5) throws IOException {
        this.f8819a.F0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void B(int i5, boolean z4) throws IOException {
        this.f8819a.j0(i5, z4);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void C(int i5, int i6) throws IOException {
        this.f8819a.L0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    @Deprecated
    public void D(int i5) throws IOException {
        this.f8819a.V0(i5, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void E(int i5, List<Long> list, boolean z4) throws IOException {
        if (list instanceof G) {
            d0(i5, (G) list, z4);
        } else {
            e0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void F(int i5, List<Integer> list, boolean z4) throws IOException {
        if (list instanceof C0826x) {
            m0(i5, (C0826x) list, z4);
        } else {
            n0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void G(int i5, List<Boolean> list, boolean z4) throws IOException {
        if (list instanceof C0808e) {
            Q(i5, (C0808e) list, z4);
        } else {
            R(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void H(int i5, float f5) throws IOException {
        this.f8819a.x0(i5, f5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    @Deprecated
    public void I(int i5) throws IOException {
        this.f8819a.V0(i5, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void J(int i5, List<Integer> list, boolean z4) throws IOException {
        if (list instanceof C0826x) {
            q0(i5, (C0826x) list, z4);
        } else {
            r0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void K(int i5, int i6) throws IOException {
        this.f8819a.r0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void L(int i5, List<Long> list, boolean z4) throws IOException {
        if (list instanceof G) {
            j0(i5, (G) list, z4);
        } else {
            k0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void M(int i5, List<Double> list, boolean z4) throws IOException {
        if (list instanceof C0814k) {
            X(i5, (C0814k) list, z4);
        } else {
            Y(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void N(int i5, int i6) throws IOException {
        this.f8819a.P0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void O(int i5, List<AbstractC0810g> list) throws IOException {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f8819a.n0(i5, list.get(i6));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void a(int i5, List<Float> list, boolean z4) throws IOException {
        if (list instanceof C0823u) {
            f0(i5, (C0823u) list, z4);
        } else {
            g0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public final void b(int i5, Object obj) throws IOException {
        if (obj instanceof AbstractC0810g) {
            this.f8819a.K0(i5, (AbstractC0810g) obj);
        } else {
            this.f8819a.J0(i5, (P) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void c(int i5, int i6) throws IOException {
        this.f8819a.t0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void d(int i5, List<String> list) throws IOException {
        int i6 = 0;
        if (!(list instanceof C)) {
            while (i6 < list.size()) {
                this.f8819a.T0(i5, list.get(i6));
                i6++;
            }
        } else {
            C c5 = (C) list;
            while (i6 < list.size()) {
                l0(i5, c5.U(i6));
                i6++;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void e(int i5, List<?> list, f0 f0Var) throws IOException {
        for (int i6 = 0; i6 < list.size(); i6++) {
            s(i5, list.get(i6), f0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void f(int i5, String str) throws IOException {
        this.f8819a.T0(i5, str);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void g(int i5, long j5) throws IOException {
        this.f8819a.Y0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void h(int i5, List<Integer> list, boolean z4) throws IOException {
        if (list instanceof C0826x) {
            h0(i5, (C0826x) list, z4);
        } else {
            i0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void i(int i5, int i6) throws IOException {
        this.f8819a.D0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void j(int i5, AbstractC0810g abstractC0810g) throws IOException {
        this.f8819a.n0(i5, abstractC0810g);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void k(int i5, long j5) throws IOException {
        this.f8819a.N0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void l(int i5, List<Integer> list, boolean z4) throws IOException {
        if (list instanceof C0826x) {
            b0(i5, (C0826x) list, z4);
        } else {
            c0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void m(int i5, Object obj, f0 f0Var) throws IOException {
        this.f8819a.H0(i5, (P) obj, f0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void n(int i5, List<Integer> list, boolean z4) throws IOException {
        if (list instanceof C0826x) {
            u0(i5, (C0826x) list, z4);
        } else {
            v0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void o(int i5, List<Long> list, boolean z4) throws IOException {
        if (list instanceof G) {
            s0(i5, (G) list, z4);
        } else {
            t0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void p(int i5, long j5) throws IOException {
        this.f8819a.R0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void q(int i5, List<Integer> list, boolean z4) throws IOException {
        if (list instanceof C0826x) {
            Z(i5, (C0826x) list, z4);
        } else {
            a0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public <K, V> void r(int i5, I.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f8819a.d0()) {
            V(i5, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f8819a.V0(i5, 2);
            this.f8819a.X0(I.b(aVar, entry.getKey(), entry.getValue()));
            I.e(this.f8819a, aVar, entry.getKey(), entry.getValue());
        }
    }

    public void r0(int i5, List<Integer> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.P0(i5, list.get(i6).intValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iP = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iP += CodedOutputStream.P(list.get(i7).intValue());
        }
        this.f8819a.X0(iP);
        while (i6 < list.size()) {
            this.f8819a.Q0(list.get(i6).intValue());
            i6++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void s(int i5, Object obj, f0 f0Var) throws IOException {
        this.f8819a.A0(i5, (P) obj, f0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void t(int i5, int i6) throws IOException {
        this.f8819a.W0(i5, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void u(int i5, double d5) throws IOException {
        this.f8819a.p0(i5, d5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void v(int i5, List<Long> list, boolean z4) throws IOException {
        if (list instanceof G) {
            o0(i5, (G) list, z4);
        } else {
            p0(i5, list, z4);
        }
    }

    public void v0(int i5, List<Integer> list, boolean z4) throws IOException {
        int i6 = 0;
        if (!z4) {
            while (i6 < list.size()) {
                this.f8819a.W0(i5, list.get(i6).intValue());
                i6++;
            }
            return;
        }
        this.f8819a.V0(i5, 2);
        int iW = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            iW += CodedOutputStream.W(list.get(i7).intValue());
        }
        this.f8819a.X0(iW);
        while (i6 < list.size()) {
            this.f8819a.X0(list.get(i6).intValue());
            i6++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void w(int i5, List<Long> list, boolean z4) throws IOException {
        if (list instanceof G) {
            w0(i5, (G) list, z4);
        } else {
            x0(i5, list, z4);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void x(int i5, long j5) throws IOException {
        this.f8819a.v0(i5, j5);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public r0.a y() {
        return r0.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void z(int i5, List<?> list, f0 f0Var) throws IOException {
        for (int i6 = 0; i6 < list.size(); i6++) {
            m(i5, list.get(i6), f0Var);
        }
    }
}
