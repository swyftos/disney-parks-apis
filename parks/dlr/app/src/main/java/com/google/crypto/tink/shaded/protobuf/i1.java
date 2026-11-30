package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
final class i1 {
    private static final Class<?> a = B();
    private static final n1<?, ?> b = C();
    private static final n1<?, ?> c = new p1();

    static <UT, UB> UB A(Object obj, int i, List<Integer> list, a0.e eVar, UB ub, n1<UT, UB> n1Var) {
        if (eVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.a(iIntValue)) {
                    ub = (UB) J(obj, i, iIntValue, ub, n1Var);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = list.get(i3);
            int iIntValue2 = num.intValue();
            if (eVar.a(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                ub = (UB) J(obj, i, iIntValue2, ub, n1Var);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }

    private static Class<?> B() {
        if (c1.d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessage");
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
        if (c1.d) {
            return null;
        }
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends u.b<FT>> void E(q<FT> qVar, T t, T t2) {
        u<T> uVarC = qVar.c(t2);
        if (uVarC.m()) {
            return;
        }
        qVar.d(t).u(uVarC);
    }

    static <T> void F(n0 n0Var, T t, T t2, long j) {
        q1.R(t, j, n0Var.a(q1.C(t, j), q1.C(t2, j)));
    }

    static <T, UT, UB> void G(n1<UT, UB> n1Var, T t, T t2) {
        n1Var.p(t, n1Var.k(n1Var.g(t), n1Var.g(t2)));
    }

    public static void H(Class<?> cls) {
        Class<?> cls2;
        if (!y.class.isAssignableFrom(cls) && !c1.d && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <UT, UB> UB J(Object obj, int i, int i2, UB ub, n1<UT, UB> n1Var) {
        if (ub == null) {
            ub = n1Var.f(obj);
        }
        n1Var.e(ub, i, i2);
        return ub;
    }

    public static n1<?, ?> K() {
        return b;
    }

    public static n1<?, ?> L() {
        return c;
    }

    public static void M(int i, List<Boolean> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.E(i, list, z);
    }

    public static void N(int i, List<h> list, t1 t1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.u(i, list);
    }

    public static void O(int i, List<Double> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.t(i, list, z);
    }

    public static void P(int i, List<Integer> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.y(i, list, z);
    }

    public static void Q(int i, List<Integer> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.h(i, list, z);
    }

    public static void R(int i, List<Long> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.q(i, list, z);
    }

    public static void S(int i, List<Float> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.a(i, list, z);
    }

    public static void T(int i, List<?> list, t1 t1Var, g1 g1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.N(i, list, g1Var);
    }

    public static void U(int i, List<Integer> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.f(i, list, z);
    }

    public static void V(int i, List<Long> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.H(i, list, z);
    }

    public static void W(int i, List<?> list, t1 t1Var, g1 g1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.L(i, list, g1Var);
    }

    public static void X(int i, List<Integer> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.D(i, list, z);
    }

    public static void Y(int i, List<Long> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.A(i, list, z);
    }

    public static void Z(int i, List<Integer> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.s(i, list, z);
    }

    static int a(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? k.T(i) + k.C(size) : size * k.d(i, true);
    }

    public static void a0(int i, List<Long> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.x(i, list, z);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i, List<String> list, t1 t1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.v(i, list);
    }

    static int c(int i, List<h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = size * k.T(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iT += k.h(list.get(i2));
        }
        return iT;
    }

    public static void c0(int i, List<Integer> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.i(i, list, z);
    }

    static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z ? k.T(i) + k.C(iE) : iE + (size * k.T(i));
    }

    public static void d0(int i, List<Long> list, t1 t1Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        t1Var.l(i, list, z);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int iL = 0;
            while (i < size) {
                iL += k.l(list.get(i).intValue());
                i++;
            }
            return iL;
        }
        z zVar = (z) list;
        int iL2 = 0;
        while (i < size) {
            iL2 += k.l(zVar.getInt(i));
            i++;
        }
        return iL2;
    }

    static int f(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? k.T(i) + k.C(size * 4) : size * k.m(i, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? k.T(i) + k.C(size * 8) : size * k.o(i, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i, List<s0> list, g1 g1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iS += k.s(i, list.get(i2), g1Var);
        }
        return iS;
    }

    static int k(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z ? k.T(i) + k.C(iL) : iL + (size * k.T(i));
    }

    static int l(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int iW = 0;
            while (i < size) {
                iW += k.w(list.get(i).intValue());
                i++;
            }
            return iW;
        }
        z zVar = (z) list;
        int iW2 = 0;
        while (i < size) {
            iW2 += k.w(zVar.getInt(i));
            i++;
        }
        return iW2;
    }

    static int m(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z ? k.T(i) + k.C(iN) : iN + (list.size() * k.T(i));
    }

    static int n(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j0)) {
            int iY = 0;
            while (i < size) {
                iY += k.y(list.get(i).longValue());
                i++;
            }
            return iY;
        }
        j0 j0Var = (j0) list;
        int iY2 = 0;
        while (i < size) {
            iY2 += k.y(j0Var.j(i));
            i++;
        }
        return iY2;
    }

    static int o(int i, Object obj, g1 g1Var) {
        return obj instanceof e0 ? k.A(i, (e0) obj) : k.F(i, (s0) obj, g1Var);
    }

    static int p(int i, List<?> list, g1 g1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = k.T(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iT += obj instanceof e0 ? k.B((e0) obj) : k.H((s0) obj, g1Var);
        }
        return iT;
    }

    static int q(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z ? k.T(i) + k.C(iR) : iR + (size * k.T(i));
    }

    static int r(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int iO = 0;
            while (i < size) {
                iO += k.O(list.get(i).intValue());
                i++;
            }
            return iO;
        }
        z zVar = (z) list;
        int iO2 = 0;
        while (i < size) {
            iO2 += k.O(zVar.getInt(i));
            i++;
        }
        return iO2;
    }

    static int s(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z ? k.T(i) + k.C(iT) : iT + (size * k.T(i));
    }

    static int t(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j0)) {
            int iQ = 0;
            while (i < size) {
                iQ += k.Q(list.get(i).longValue());
                i++;
            }
            return iQ;
        }
        j0 j0Var = (j0) list;
        int iQ2 = 0;
        while (i < size) {
            iQ2 += k.Q(j0Var.j(i));
            i++;
        }
        return iQ2;
    }

    static int u(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iT = k.T(i) * size;
        if (!(list instanceof f0)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iT += obj instanceof h ? k.h((h) obj) : k.S((String) obj);
                i2++;
            }
            return iT;
        }
        f0 f0Var = (f0) list;
        while (i2 < size) {
            Object raw = f0Var.getRaw(i2);
            iT += raw instanceof h ? k.h((h) raw) : k.S((String) raw);
            i2++;
        }
        return iT;
    }

    static int v(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z ? k.T(i) + k.C(iW) : iW + (size * k.T(i));
    }

    static int w(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof z)) {
            int iV = 0;
            while (i < size) {
                iV += k.V(list.get(i).intValue());
                i++;
            }
            return iV;
        }
        z zVar = (z) list;
        int iV2 = 0;
        while (i < size) {
            iV2 += k.V(zVar.getInt(i));
            i++;
        }
        return iV2;
    }

    static int x(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z ? k.T(i) + k.C(iY) : iY + (size * k.T(i));
    }

    static int y(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j0)) {
            int iX = 0;
            while (i < size) {
                iX += k.X(list.get(i).longValue());
                i++;
            }
            return iX;
        }
        j0 j0Var = (j0) list;
        int iX2 = 0;
        while (i < size) {
            iX2 += k.X(j0Var.j(i));
            i++;
        }
        return iX2;
    }

    static <UT, UB> UB z(Object obj, int i, List<Integer> list, a0.d<?> dVar, UB ub, n1<UT, UB> n1Var) {
        if (dVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub = (UB) J(obj, i, iIntValue, ub, n1Var);
                    it.remove();
                }
            }
            return ub;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = list.get(i3);
            int iIntValue2 = num.intValue();
            if (dVar.findValueByNumber(iIntValue2) != null) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                ub = (UB) J(obj, i, iIntValue2, ub, n1Var);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }
}
