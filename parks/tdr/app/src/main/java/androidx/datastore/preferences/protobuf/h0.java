package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f8793a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l0<?, ?> f8794b = C();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l0<?, ?> f8795c = new n0();

    static <UT, UB> UB A(Object obj, int i5, List<Integer> list, C0827y.e eVar, UB ub, l0<UT, UB> l0Var) {
        if (eVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.a(iIntValue)) {
                    ub = (UB) J(obj, i5, iIntValue, ub, l0Var);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Integer num = list.get(i7);
            int iIntValue2 = num.intValue();
            if (eVar.a(iIntValue2)) {
                if (i7 != i6) {
                    list.set(i6, num);
                }
                i6++;
            } else {
                ub = (UB) J(obj, i5, iIntValue2, ub, l0Var);
            }
        }
        if (i6 != size) {
            list.subList(i6, size).clear();
        }
        return ub;
    }

    private static Class<?> B() {
        if (b0.f8741d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static l0<?, ?> C() {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (l0) clsD.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        if (b0.f8741d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends C0821s.b<FT>> void E(AbstractC0818o<FT> abstractC0818o, T t5, T t6) {
        C0821s<T> c0821sC = abstractC0818o.c(t6);
        if (c0821sC.n()) {
            return;
        }
        abstractC0818o.d(t5).v(c0821sC);
    }

    static <T> void F(K k5, T t5, T t6, long j5) {
        o0.O(t5, j5, k5.a(o0.z(t5, j5), o0.z(t6, j5)));
    }

    static <T, UT, UB> void G(l0<UT, UB> l0Var, T t5, T t6) {
        l0Var.p(t5, l0Var.k(l0Var.g(t5), l0Var.g(t6)));
    }

    public static void H(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC0825w.class.isAssignableFrom(cls) && !b0.f8741d && (cls2 = f8793a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <UT, UB> UB J(Object obj, int i5, int i6, UB ub, l0<UT, UB> l0Var) {
        if (ub == null) {
            ub = l0Var.f(obj);
        }
        l0Var.e(ub, i5, i6);
        return ub;
    }

    public static l0<?, ?> K() {
        return f8794b;
    }

    public static l0<?, ?> L() {
        return f8795c;
    }

    public static void M(int i5, List<Boolean> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.G(i5, list, z4);
    }

    public static void N(int i5, List<AbstractC0810g> list, r0 r0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.O(i5, list);
    }

    public static void O(int i5, List<Double> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.M(i5, list, z4);
    }

    public static void P(int i5, List<Integer> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.q(i5, list, z4);
    }

    public static void Q(int i5, List<Integer> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.l(i5, list, z4);
    }

    public static void R(int i5, List<Long> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.E(i5, list, z4);
    }

    public static void S(int i5, List<Float> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.a(i5, list, z4);
    }

    public static void T(int i5, List<?> list, r0 r0Var, f0 f0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.e(i5, list, f0Var);
    }

    public static void U(int i5, List<Integer> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.h(i5, list, z4);
    }

    public static void V(int i5, List<Long> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.L(i5, list, z4);
    }

    public static void W(int i5, List<?> list, r0 r0Var, f0 f0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.z(i5, list, f0Var);
    }

    public static void X(int i5, List<Integer> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.F(i5, list, z4);
    }

    public static void Y(int i5, List<Long> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.v(i5, list, z4);
    }

    public static void Z(int i5, List<Integer> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.J(i5, list, z4);
    }

    static int a(int i5, List<?> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(size) : size * CodedOutputStream.d(i5, true);
    }

    public static void a0(int i5, List<Long> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.o(i5, list, z4);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i5, List<String> list, r0 r0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.d(i5, list);
    }

    static int c(int i5, List<AbstractC0810g> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = size * CodedOutputStream.U(i5);
        for (int i6 = 0; i6 < list.size(); i6++) {
            iU += CodedOutputStream.h(list.get(i6));
        }
        return iU;
    }

    public static void c0(int i5, List<Integer> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.n(i5, list, z4);
    }

    static int d(int i5, List<Integer> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iE) : iE + (size * CodedOutputStream.U(i5));
    }

    public static void d0(int i5, List<Long> list, r0 r0Var, boolean z4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r0Var.w(i5, list, z4);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0826x)) {
            int iL = 0;
            while (i5 < size) {
                iL += CodedOutputStream.l(list.get(i5).intValue());
                i5++;
            }
            return iL;
        }
        C0826x c0826x = (C0826x) list;
        int iL2 = 0;
        while (i5 < size) {
            iL2 += CodedOutputStream.l(c0826x.n(i5));
            i5++;
        }
        return iL2;
    }

    static int f(int i5, List<?> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(size * 4) : size * CodedOutputStream.m(i5, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i5, List<?> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(size * 8) : size * CodedOutputStream.o(i5, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i5, List<P> list, f0 f0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iS += CodedOutputStream.s(i5, list.get(i6), f0Var);
        }
        return iS;
    }

    static int k(int i5, List<Integer> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iL) : iL + (size * CodedOutputStream.U(i5));
    }

    static int l(List<Integer> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0826x)) {
            int iW = 0;
            while (i5 < size) {
                iW += CodedOutputStream.w(list.get(i5).intValue());
                i5++;
            }
            return iW;
        }
        C0826x c0826x = (C0826x) list;
        int iW2 = 0;
        while (i5 < size) {
            iW2 += CodedOutputStream.w(c0826x.n(i5));
            i5++;
        }
        return iW2;
    }

    static int m(int i5, List<Long> list, boolean z4) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iN) : iN + (list.size() * CodedOutputStream.U(i5));
    }

    static int n(List<Long> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G)) {
            int iY = 0;
            while (i5 < size) {
                iY += CodedOutputStream.y(list.get(i5).longValue());
                i5++;
            }
            return iY;
        }
        G g5 = (G) list;
        int iY2 = 0;
        while (i5 < size) {
            iY2 += CodedOutputStream.y(g5.n(i5));
            i5++;
        }
        return iY2;
    }

    static int o(int i5, Object obj, f0 f0Var) {
        return obj instanceof B ? CodedOutputStream.A(i5, (B) obj) : CodedOutputStream.F(i5, (P) obj, f0Var);
    }

    static int p(int i5, List<?> list, f0 f0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = CodedOutputStream.U(i5) * size;
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            iU += obj instanceof B ? CodedOutputStream.B((B) obj) : CodedOutputStream.H((P) obj, f0Var);
        }
        return iU;
    }

    static int q(int i5, List<Integer> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iR) : iR + (size * CodedOutputStream.U(i5));
    }

    static int r(List<Integer> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0826x)) {
            int iP = 0;
            while (i5 < size) {
                iP += CodedOutputStream.P(list.get(i5).intValue());
                i5++;
            }
            return iP;
        }
        C0826x c0826x = (C0826x) list;
        int iP2 = 0;
        while (i5 < size) {
            iP2 += CodedOutputStream.P(c0826x.n(i5));
            i5++;
        }
        return iP2;
    }

    static int s(int i5, List<Long> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iT) : iT + (size * CodedOutputStream.U(i5));
    }

    static int t(List<Long> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G)) {
            int iR = 0;
            while (i5 < size) {
                iR += CodedOutputStream.R(list.get(i5).longValue());
                i5++;
            }
            return iR;
        }
        G g5 = (G) list;
        int iR2 = 0;
        while (i5 < size) {
            iR2 += CodedOutputStream.R(g5.n(i5));
            i5++;
        }
        return iR2;
    }

    static int u(int i5, List<?> list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        int iU = CodedOutputStream.U(i5) * size;
        if (!(list instanceof C)) {
            while (i6 < size) {
                Object obj = list.get(i6);
                iU += obj instanceof AbstractC0810g ? CodedOutputStream.h((AbstractC0810g) obj) : CodedOutputStream.T((String) obj);
                i6++;
            }
            return iU;
        }
        C c5 = (C) list;
        while (i6 < size) {
            Object objU = c5.U(i6);
            iU += objU instanceof AbstractC0810g ? CodedOutputStream.h((AbstractC0810g) objU) : CodedOutputStream.T((String) objU);
            i6++;
        }
        return iU;
    }

    static int v(int i5, List<Integer> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iW) : iW + (size * CodedOutputStream.U(i5));
    }

    static int w(List<Integer> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0826x)) {
            int iW = 0;
            while (i5 < size) {
                iW += CodedOutputStream.W(list.get(i5).intValue());
                i5++;
            }
            return iW;
        }
        C0826x c0826x = (C0826x) list;
        int iW2 = 0;
        while (i5 < size) {
            iW2 += CodedOutputStream.W(c0826x.n(i5));
            i5++;
        }
        return iW2;
    }

    static int x(int i5, List<Long> list, boolean z4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z4 ? CodedOutputStream.U(i5) + CodedOutputStream.C(iY) : iY + (size * CodedOutputStream.U(i5));
    }

    static int y(List<Long> list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G)) {
            int iY = 0;
            while (i5 < size) {
                iY += CodedOutputStream.Y(list.get(i5).longValue());
                i5++;
            }
            return iY;
        }
        G g5 = (G) list;
        int iY2 = 0;
        while (i5 < size) {
            iY2 += CodedOutputStream.Y(g5.n(i5));
            i5++;
        }
        return iY2;
    }

    static <UT, UB> UB z(Object obj, int i5, List<Integer> list, C0827y.d<?> dVar, UB ub, l0<UT, UB> l0Var) {
        if (dVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub = (UB) J(obj, i5, iIntValue, ub, l0Var);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Integer num = list.get(i7);
            int iIntValue2 = num.intValue();
            if (dVar.findValueByNumber(iIntValue2) != null) {
                if (i7 != i6) {
                    list.set(i6, num);
                }
                i6++;
            } else {
                ub = (UB) J(obj, i5, iIntValue2, ub, l0Var);
            }
        }
        if (i6 != size) {
            list.subList(i6, size).clear();
        }
        return ub;
    }
}
