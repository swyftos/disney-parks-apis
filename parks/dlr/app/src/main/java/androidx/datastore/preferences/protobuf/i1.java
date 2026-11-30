package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f7673a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n1<?, ?> f7674b = C();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n1<?, ?> f7675c = new p1();

    static <UT, UB> UB A(Object obj, int i6, List<Integer> list, z.c cVar, UB ub, n1<UT, UB> n1Var) {
        if (cVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!cVar.a(iIntValue)) {
                    ub = (UB) J(obj, i6, iIntValue, ub, n1Var);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Integer num = list.get(i8);
            int iIntValue2 = num.intValue();
            if (cVar.a(iIntValue2)) {
                if (i8 != i7) {
                    list.set(i7, num);
                }
                i7++;
            } else {
                ub = (UB) J(obj, i6, iIntValue2, ub, n1Var);
            }
        }
        if (i7 != size) {
            list.subList(i7, size).clear();
        }
        return ub;
    }

    private static Class<?> B() {
        if (c1.f7611d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static n1<?, ?> C() {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (n1) clsD.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        if (c1.f7611d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends t.b<FT>> void E(p<FT> pVar, T t5, T t6) {
        t<T> tVarC = pVar.c(t6);
        if (tVarC.n()) {
            return;
        }
        pVar.d(t5).v(tVarC);
    }

    static <T> void F(m0 m0Var, T t5, T t6, long j6) {
        q1.O(t5, j6, m0Var.a(q1.z(t5, j6), q1.z(t6, j6)));
    }

    static <T, UT, UB> void G(n1<UT, UB> n1Var, T t5, T t6) {
        n1Var.p(t5, n1Var.k(n1Var.g(t5), n1Var.g(t6)));
    }

    public static void H(Class<?> cls) {
        Class<?> cls2;
        if (!x.class.isAssignableFrom(cls) && !c1.f7611d && (cls2 = f7673a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <UT, UB> UB J(Object obj, int i6, int i7, UB ub, n1<UT, UB> n1Var) {
        if (ub == null) {
            ub = n1Var.f(obj);
        }
        n1Var.e(ub, i6, i7);
        return ub;
    }

    public static n1<?, ?> K() {
        return f7674b;
    }

    public static n1<?, ?> L() {
        return f7675c;
    }

    public static void M(int i6, List<Boolean> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.E(i6, list, z5);
    }

    public static void N(int i6, List<g> list, t1 t1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.u(i6, list);
    }

    public static void O(int i6, List<Double> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.t(i6, list, z5);
    }

    public static void P(int i6, List<Integer> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.y(i6, list, z5);
    }

    public static void Q(int i6, List<Integer> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.h(i6, list, z5);
    }

    public static void R(int i6, List<Long> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.q(i6, list, z5);
    }

    public static void S(int i6, List<Float> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.a(i6, list, z5);
    }

    public static void T(int i6, List<?> list, t1 t1Var, g1 g1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.M(i6, list, g1Var);
    }

    public static void U(int i6, List<Integer> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.f(i6, list, z5);
    }

    public static void V(int i6, List<Long> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.H(i6, list, z5);
    }

    public static void W(int i6, List<?> list, t1 t1Var, g1 g1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.O(i6, list, g1Var);
    }

    public static void X(int i6, List<Integer> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.D(i6, list, z5);
    }

    public static void Y(int i6, List<Long> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.A(i6, list, z5);
    }

    public static void Z(int i6, List<Integer> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.s(i6, list, z5);
    }

    static int a(int i6, List<?> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z5 ? j.U(i6) + j.C(size) : size * j.d(i6, true);
    }

    public static void a0(int i6, List<Long> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.x(i6, list, z5);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i6, List<String> list, t1 t1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.v(i6, list);
    }

    static int c(int i6, List<g> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = size * j.U(i6);
        for (int i7 = 0; i7 < list.size(); i7++) {
            iU += j.h(list.get(i7));
        }
        return iU;
    }

    public static void c0(int i6, List<Integer> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.i(i6, list, z5);
    }

    static int d(int i6, List<Integer> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z5 ? j.U(i6) + j.C(iE) : iE + (size * j.U(i6));
    }

    public static void d0(int i6, List<Long> list, t1 t1Var, boolean z5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.l(i6, list, z5);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iL = 0;
            while (i6 < size) {
                iL += j.l(list.get(i6).intValue());
                i6++;
            }
            return iL;
        }
        y yVar = (y) list;
        int iL2 = 0;
        while (i6 < size) {
            iL2 += j.l(yVar.getInt(i6));
            i6++;
        }
        return iL2;
    }

    static int f(int i6, List<?> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z5 ? j.U(i6) + j.C(size * 4) : size * j.m(i6, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i6, List<?> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z5 ? j.U(i6) + j.C(size * 8) : size * j.o(i6, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i6, List<r0> list, g1 g1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iS += j.s(i6, list.get(i7), g1Var);
        }
        return iS;
    }

    static int k(int i6, List<Integer> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z5 ? j.U(i6) + j.C(iL) : iL + (size * j.U(i6));
    }

    static int l(List<Integer> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iW = 0;
            while (i6 < size) {
                iW += j.w(list.get(i6).intValue());
                i6++;
            }
            return iW;
        }
        y yVar = (y) list;
        int iW2 = 0;
        while (i6 < size) {
            iW2 += j.w(yVar.getInt(i6));
            i6++;
        }
        return iW2;
    }

    static int m(int i6, List<Long> list, boolean z5) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z5 ? j.U(i6) + j.C(iN) : iN + (list.size() * j.U(i6));
    }

    static int n(List<Long> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i0)) {
            int iY = 0;
            while (i6 < size) {
                iY += j.y(list.get(i6).longValue());
                i6++;
            }
            return iY;
        }
        i0 i0Var = (i0) list;
        int iY2 = 0;
        while (i6 < size) {
            iY2 += j.y(i0Var.j(i6));
            i6++;
        }
        return iY2;
    }

    static int o(int i6, Object obj, g1 g1Var) {
        return obj instanceof d0 ? j.A(i6, (d0) obj) : j.F(i6, (r0) obj, g1Var);
    }

    static int p(int i6, List<?> list, g1 g1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = j.U(i6) * size;
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = list.get(i7);
            iU += obj instanceof d0 ? j.B((d0) obj) : j.H((r0) obj, g1Var);
        }
        return iU;
    }

    static int q(int i6, List<Integer> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z5 ? j.U(i6) + j.C(iR) : iR + (size * j.U(i6));
    }

    static int r(List<Integer> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iP = 0;
            while (i6 < size) {
                iP += j.P(list.get(i6).intValue());
                i6++;
            }
            return iP;
        }
        y yVar = (y) list;
        int iP2 = 0;
        while (i6 < size) {
            iP2 += j.P(yVar.getInt(i6));
            i6++;
        }
        return iP2;
    }

    static int s(int i6, List<Long> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z5 ? j.U(i6) + j.C(iT) : iT + (size * j.U(i6));
    }

    static int t(List<Long> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i0)) {
            int iR = 0;
            while (i6 < size) {
                iR += j.R(list.get(i6).longValue());
                i6++;
            }
            return iR;
        }
        i0 i0Var = (i0) list;
        int iR2 = 0;
        while (i6 < size) {
            iR2 += j.R(i0Var.j(i6));
            i6++;
        }
        return iR2;
    }

    static int u(int i6, List<?> list) {
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        int iU = j.U(i6) * size;
        if (!(list instanceof e0)) {
            while (i7 < size) {
                Object obj = list.get(i7);
                iU += obj instanceof g ? j.h((g) obj) : j.T((String) obj);
                i7++;
            }
            return iU;
        }
        e0 e0Var = (e0) list;
        while (i7 < size) {
            Object raw = e0Var.getRaw(i7);
            iU += raw instanceof g ? j.h((g) raw) : j.T((String) raw);
            i7++;
        }
        return iU;
    }

    static int v(int i6, List<Integer> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z5 ? j.U(i6) + j.C(iW) : iW + (size * j.U(i6));
    }

    static int w(List<Integer> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iW = 0;
            while (i6 < size) {
                iW += j.W(list.get(i6).intValue());
                i6++;
            }
            return iW;
        }
        y yVar = (y) list;
        int iW2 = 0;
        while (i6 < size) {
            iW2 += j.W(yVar.getInt(i6));
            i6++;
        }
        return iW2;
    }

    static int x(int i6, List<Long> list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z5 ? j.U(i6) + j.C(iY) : iY + (size * j.U(i6));
    }

    static int y(List<Long> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i0)) {
            int iY = 0;
            while (i6 < size) {
                iY += j.Y(list.get(i6).longValue());
                i6++;
            }
            return iY;
        }
        i0 i0Var = (i0) list;
        int iY2 = 0;
        while (i6 < size) {
            iY2 += j.Y(i0Var.j(i6));
            i6++;
        }
        return iY2;
    }

    static <UT, UB> UB z(Object obj, int i6, List<Integer> list, z.b<?> bVar, UB ub, n1<UT, UB> n1Var) {
        if (bVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (bVar.findValueByNumber(iIntValue) == null) {
                    ub = (UB) J(obj, i6, iIntValue, ub, n1Var);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Integer num = list.get(i8);
            int iIntValue2 = num.intValue();
            if (bVar.findValueByNumber(iIntValue2) != null) {
                if (i8 != i7) {
                    list.set(i7, num);
                }
                i7++;
            } else {
                ub = (UB) J(obj, i6, iIntValue2, ub, n1Var);
            }
        }
        if (i7 != size) {
            list.subList(i7, size).clear();
        }
        return ub;
    }
}
