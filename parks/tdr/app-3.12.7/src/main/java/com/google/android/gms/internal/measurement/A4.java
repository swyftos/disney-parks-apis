package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f26986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final P4 f26987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final P4 f26988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final P4 f26989d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f26986a = cls;
        f26987b = C(false);
        f26988c = C(true);
        f26989d = new R4();
    }

    static int A(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2773q3.a(i10 << 3) + 1);
    }

    static void B(C2714i4 c2714i4, Object obj, Object obj2, long j10) {
        Z4.x(obj, j10, C2714i4.b(Z4.k(obj, j10), Z4.k(obj2, j10)));
    }

    private static P4 C(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (P4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int D(List list) {
        return list.size();
    }

    static int E(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = size * AbstractC2773q3.D(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iD += AbstractC2773q3.x((AbstractC2721j3) list.get(i11));
        }
        return iD;
    }

    static int F(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * AbstractC2773q3.D(i10));
    }

    static int G(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iZ = 0;
            while (i10 < size) {
                iZ += AbstractC2773q3.z(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZ;
        }
        K3 k10 = (K3) list;
        int iZ2 = 0;
        while (i10 < size) {
            iZ2 += AbstractC2773q3.z(k10.d(i10));
            i10++;
        }
        return iZ2;
    }

    static int H(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2773q3.a(i10 << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC2773q3.a(i10 << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i10, List list, InterfaceC2829y4 interfaceC2829y4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iY += AbstractC2773q3.y(i10, (InterfaceC2753n4) list.get(i11), interfaceC2829y4);
        }
        return iY;
    }

    static int M(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * AbstractC2773q3.D(i10));
    }

    static int N(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iZ = 0;
            while (i10 < size) {
                iZ += AbstractC2773q3.z(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZ;
        }
        K3 k10 = (K3) list;
        int iZ2 = 0;
        while (i10 < size) {
            iZ2 += AbstractC2773q3.z(k10.d(i10));
            i10++;
        }
        return iZ2;
    }

    static int O(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * AbstractC2773q3.D(i10));
    }

    static int P(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2666c4)) {
            int iB = 0;
            while (i10 < size) {
                iB += AbstractC2773q3.b(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iB;
        }
        C2666c4 c2666c4 = (C2666c4) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += AbstractC2773q3.b(c2666c4.l(i10));
            i10++;
        }
        return iB2;
    }

    static int Q(int i10, Object obj, InterfaceC2829y4 interfaceC2829y4) {
        if (!(obj instanceof S3)) {
            return AbstractC2773q3.a(i10 << 3) + AbstractC2773q3.B((InterfaceC2753n4) obj, interfaceC2829y4);
        }
        int iA = AbstractC2773q3.a(i10 << 3);
        int iA2 = ((S3) obj).a();
        return iA + AbstractC2773q3.a(iA2) + iA2;
    }

    static int R(int i10, List list, InterfaceC2829y4 interfaceC2829y4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = AbstractC2773q3.D(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iD += obj instanceof S3 ? AbstractC2773q3.A((S3) obj) : AbstractC2773q3.B((InterfaceC2753n4) obj, interfaceC2829y4);
        }
        return iD;
    }

    static int S(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * AbstractC2773q3.D(i10));
    }

    static int T(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iA = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iA += AbstractC2773q3.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iA;
        }
        K3 k10 = (K3) list;
        int iA2 = 0;
        while (i10 < size) {
            int iD = k10.d(i10);
            iA2 += AbstractC2773q3.a((iD >> 31) ^ (iD + iD));
            i10++;
        }
        return iA2;
    }

    static int U(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * AbstractC2773q3.D(i10));
    }

    static int V(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2666c4)) {
            int iB = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iB += AbstractC2773q3.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iB;
        }
        C2666c4 c2666c4 = (C2666c4) list;
        int iB2 = 0;
        while (i10 < size) {
            long jL = c2666c4.l(i10);
            iB2 += AbstractC2773q3.b((jL >> 63) ^ (jL + jL));
            i10++;
        }
        return iB2;
    }

    static int W(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = AbstractC2773q3.D(i10) * size;
        if (!(list instanceof U3)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                iD += obj instanceof AbstractC2721j3 ? AbstractC2773q3.x((AbstractC2721j3) obj) : AbstractC2773q3.C((String) obj);
                i11++;
            }
            return iD;
        }
        U3 u10 = (U3) list;
        while (i11 < size) {
            Object objQ = u10.q(i11);
            iD += objQ instanceof AbstractC2721j3 ? AbstractC2773q3.x((AbstractC2721j3) objQ) : AbstractC2773q3.C((String) objQ);
            i11++;
        }
        return iD;
    }

    static int X(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * AbstractC2773q3.D(i10));
    }

    static int Y(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iA = 0;
            while (i10 < size) {
                iA += AbstractC2773q3.a(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iA;
        }
        K3 k10 = (K3) list;
        int iA2 = 0;
        while (i10 < size) {
            iA2 += AbstractC2773q3.a(k10.d(i10));
            i10++;
        }
        return iA2;
    }

    static int Z(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * AbstractC2773q3.D(i10));
    }

    public static P4 a() {
        return f26988c;
    }

    static int a0(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2666c4)) {
            int iB = 0;
            while (i10 < size) {
                iB += AbstractC2773q3.b(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iB;
        }
        C2666c4 c2666c4 = (C2666c4) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += AbstractC2773q3.b(c2666c4.l(i10));
            i10++;
        }
        return iB2;
    }

    public static P4 b() {
        return f26989d;
    }

    public static P4 b0() {
        return f26987b;
    }

    static Object c(int i10, List list, M3 m10, Object obj, P4 p10) {
        if (m10 == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!m10.l(iIntValue)) {
                    obj = d(i10, iIntValue, obj, p10);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (m10.l(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj = d(i10, iIntValue2, obj, p10);
            }
        }
        if (i11 == size) {
            return obj;
        }
        list.subList(i11, size).clear();
        return obj;
    }

    static Object d(int i10, int i11, Object obj, P4 p10) {
        if (obj == null) {
            obj = p10.e();
        }
        p10.f(obj, i10, i11);
        return obj;
    }

    static void e(AbstractC2814w3 abstractC2814w3, Object obj, Object obj2) {
        abstractC2814w3.a(obj2);
        throw null;
    }

    static void f(P4 p10, Object obj, Object obj2) {
        p10.h(obj, p10.d(p10.c(obj), p10.c(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!J3.class.isAssignableFrom(cls) && (cls2 = f26986a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.d(i10, list, z10);
    }

    public static void i(int i10, List list, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.a(i10, list);
    }

    public static void j(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.q(i10, list, z10);
    }

    public static void k(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.n(i10, list, z10);
    }

    public static void l(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.l(i10, list, z10);
    }

    public static void m(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.h(i10, list, z10);
    }

    public static void n(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.i(i10, list, z10);
    }

    public static void o(int i10, List list, InterfaceC2715i5 interfaceC2715i5, InterfaceC2829y4 interfaceC2829y4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((C2779r3) interfaceC2715i5).w(i10, list.get(i11), interfaceC2829y4);
        }
    }

    public static void p(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.e(i10, list, z10);
    }

    public static void q(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.p(i10, list, z10);
    }

    public static void r(int i10, List list, InterfaceC2715i5 interfaceC2715i5, InterfaceC2829y4 interfaceC2829y4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((C2779r3) interfaceC2715i5).I(i10, list.get(i11), interfaceC2829y4);
        }
    }

    public static void s(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.G(i10, list, z10);
    }

    public static void t(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.B(i10, list, z10);
    }

    public static void u(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.F(i10, list, z10);
    }

    public static void v(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.J(i10, list, z10);
    }

    public static void w(int i10, List list, InterfaceC2715i5 interfaceC2715i5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.E(i10, list);
    }

    public static void x(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.D(i10, list, z10);
    }

    public static void y(int i10, List list, InterfaceC2715i5 interfaceC2715i5, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC2715i5.x(i10, list, z10);
    }

    static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
