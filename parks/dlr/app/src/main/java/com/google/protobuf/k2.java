package com.google.protobuf;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class k2 {
    private static final Class<?> a = B();
    private static final w2<?, ?> b = D();
    private static final w2<?, ?> c = new z2();

    static <UT, UB> UB A(Object obj, int i, List<Integer> list, m0.e eVar, UB ub, w2<UT, UB> w2Var) {
        if (eVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.a(iIntValue)) {
                    ub = (UB) K(obj, i, iIntValue, ub, w2Var);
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
                ub = (UB) K(obj, i, iIntValue2, ub, w2Var);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }

    private static Class<?> B() {
        try {
            int i = k0.a;
            return k0.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    static Object C(Class<?> cls, String str) {
        try {
            Field[] declaredFields = Class.forName(cls.getName() + "$" + L(str, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return c3.H(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private static w2<?, ?> D() {
        try {
            Class<?> clsE = E();
            if (clsE == null) {
                return null;
            }
            return (w2) clsE.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> E() {
        try {
            int i = a3.b;
            return a3.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends f0.c<FT>> void F(a0<FT> a0Var, T t, T t2) {
        f0<T> f0VarC = a0Var.c(t2);
        if (f0VarC.z()) {
            return;
        }
        a0Var.d(t).H(f0VarC);
    }

    static <T> void G(d1 d1Var, T t, T t2, long j) {
        c3.X(t, j, d1Var.a(c3.G(t, j), c3.G(t2, j)));
    }

    static <T, UT, UB> void H(w2<UT, UB> w2Var, T t, T t2) {
        w2Var.p(t, w2Var.k(w2Var.g(t), w2Var.g(t2)));
    }

    public static void I(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    static boolean J(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <UT, UB> UB K(Object obj, int i, int i2, UB ub, w2<UT, UB> w2Var) {
        if (ub == null) {
            ub = w2Var.f(obj);
        }
        w2Var.e(ub, i, i2);
        return ub;
    }

    static String L(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb.append(cCharAt);
                    }
                    z = true;
                } else if (i != 0 || z) {
                    sb.append(cCharAt);
                } else {
                    sb.append((char) (cCharAt + SafeJsonPrimitive.NULL_CHAR));
                }
            } else if (z) {
                sb.append((char) (cCharAt - ' '));
            } else {
                sb.append(cCharAt);
            }
            z = false;
        }
        return sb.toString();
    }

    public static w2<?, ?> M() {
        return b;
    }

    public static w2<?, ?> N() {
        return c;
    }

    public static void O(int i, List<Boolean> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.E(i, list, z);
    }

    public static void P(int i, List<j> list, f3 f3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.u(i, list);
    }

    public static void Q(int i, List<Double> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.t(i, list, z);
    }

    public static void R(int i, List<Integer> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.y(i, list, z);
    }

    public static void S(int i, List<Integer> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.h(i, list, z);
    }

    public static void T(int i, List<Long> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.q(i, list, z);
    }

    public static void U(int i, List<Float> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.a(i, list, z);
    }

    public static void V(int i, List<?> list, f3 f3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.J(i, list);
    }

    public static void W(int i, List<?> list, f3 f3Var, i2 i2Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.P(i, list, i2Var);
    }

    public static void X(int i, List<Integer> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.f(i, list, z);
    }

    public static void Y(int i, List<Long> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.H(i, list, z);
    }

    public static void Z(int i, List<?> list, f3 f3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.L(i, list);
    }

    static int a(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? m.W(i) + m.E(size) : size * m.e(i, true);
    }

    public static void a0(int i, List<?> list, f3 f3Var, i2 i2Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.N(i, list, i2Var);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i, List<Integer> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.D(i, list, z);
    }

    static int c(int i, List<j> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = size * m.W(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iW += m.i(list.get(i2));
        }
        return iW;
    }

    public static void c0(int i, List<Long> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.A(i, list, z);
    }

    static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z ? m.W(i) + m.E(iE) : iE + (size * m.W(i));
    }

    public static void d0(int i, List<Integer> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.s(i, list, z);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iM = 0;
            while (i < size) {
                iM += m.m(list.get(i).intValue());
                i++;
            }
            return iM;
        }
        l0 l0Var = (l0) list;
        int iM2 = 0;
        while (i < size) {
            iM2 += m.m(l0Var.getInt(i));
            i++;
        }
        return iM2;
    }

    public static void e0(int i, List<Long> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.x(i, list, z);
    }

    static int f(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? m.W(i) + m.E(size * 4) : size * m.n(i, 0);
    }

    public static void f0(int i, List<String> list, f3 f3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.v(i, list);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    public static void g0(int i, List<Integer> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.i(i, list, z);
    }

    static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? m.W(i) + m.E(size * 8) : size * m.p(i, 0L);
    }

    public static void h0(int i, List<Long> list, f3 f3Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        f3Var.l(i, list, z);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i, List<k1> list, i2 i2Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iU += m.u(i, list.get(i2), i2Var);
        }
        return iU;
    }

    static int k(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z ? m.W(i) + m.E(iL) : iL + (size * m.W(i));
    }

    static int l(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iY = 0;
            while (i < size) {
                iY += m.y(list.get(i).intValue());
                i++;
            }
            return iY;
        }
        l0 l0Var = (l0) list;
        int iY2 = 0;
        while (i < size) {
            iY2 += m.y(l0Var.getInt(i));
            i++;
        }
        return iY2;
    }

    static int m(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z ? m.W(i) + m.E(iN) : iN + (list.size() * m.W(i));
    }

    static int n(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof w0)) {
            int iA = 0;
            while (i < size) {
                iA += m.A(list.get(i).longValue());
                i++;
            }
            return iA;
        }
        w0 w0Var = (w0) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += m.A(w0Var.k(i));
            i++;
        }
        return iA2;
    }

    static int o(int i, Object obj, i2 i2Var) {
        return obj instanceof s0 ? m.C(i, (s0) obj) : m.H(i, (k1) obj, i2Var);
    }

    static int p(int i, List<?> list, i2 i2Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = m.W(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iW += obj instanceof s0 ? m.D((s0) obj) : m.J((k1) obj, i2Var);
        }
        return iW;
    }

    static int q(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z ? m.W(i) + m.E(iR) : iR + (size * m.W(i));
    }

    static int r(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iR = 0;
            while (i < size) {
                iR += m.R(list.get(i).intValue());
                i++;
            }
            return iR;
        }
        l0 l0Var = (l0) list;
        int iR2 = 0;
        while (i < size) {
            iR2 += m.R(l0Var.getInt(i));
            i++;
        }
        return iR2;
    }

    static int s(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z ? m.W(i) + m.E(iT) : iT + (size * m.W(i));
    }

    static int t(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof w0)) {
            int iT = 0;
            while (i < size) {
                iT += m.T(list.get(i).longValue());
                i++;
            }
            return iT;
        }
        w0 w0Var = (w0) list;
        int iT2 = 0;
        while (i < size) {
            iT2 += m.T(w0Var.k(i));
            i++;
        }
        return iT2;
    }

    static int u(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iW = m.W(i) * size;
        if (!(list instanceof u0)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iW += obj instanceof j ? m.i((j) obj) : m.V((String) obj);
                i2++;
            }
            return iW;
        }
        u0 u0Var = (u0) list;
        while (i2 < size) {
            Object raw = u0Var.getRaw(i2);
            iW += raw instanceof j ? m.i((j) raw) : m.V((String) raw);
            i2++;
        }
        return iW;
    }

    static int v(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z ? m.W(i) + m.E(iW) : iW + (size * m.W(i));
    }

    static int w(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iY = 0;
            while (i < size) {
                iY += m.Y(list.get(i).intValue());
                i++;
            }
            return iY;
        }
        l0 l0Var = (l0) list;
        int iY2 = 0;
        while (i < size) {
            iY2 += m.Y(l0Var.getInt(i));
            i++;
        }
        return iY2;
    }

    static int x(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z ? m.W(i) + m.E(iY) : iY + (size * m.W(i));
    }

    static int y(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof w0)) {
            int iA0 = 0;
            while (i < size) {
                iA0 += m.a0(list.get(i).longValue());
                i++;
            }
            return iA0;
        }
        w0 w0Var = (w0) list;
        int iA1 = 0;
        while (i < size) {
            iA1 += m.a0(w0Var.k(i));
            i++;
        }
        return iA1;
    }

    static <UT, UB> UB z(Object obj, int i, List<Integer> list, m0.d<?> dVar, UB ub, w2<UT, UB> w2Var) {
        if (dVar == null) {
            return ub;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub = (UB) K(obj, i, iIntValue, ub, w2Var);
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
                ub = (UB) K(obj, i, iIntValue2, ub, w2Var);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return ub;
    }
}
