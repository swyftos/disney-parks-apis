package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class A4 {
    private static final Class a;
    private static final P4 b;
    private static final P4 c;
    private static final P4 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = C(false);
        c = C(true);
        d = new R4();
    }

    static int A(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC0984q3.a(i << 3) + 1);
    }

    static void B(C0925i4 c0925i4, Object obj, Object obj2, long j) {
        Z4.x(obj, j, C0925i4.b(Z4.k(obj, j), Z4.k(obj2, j)));
    }

    private static P4 C(boolean z) {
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
            return (P4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int D(List list) {
        return list.size();
    }

    static int E(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = size * AbstractC0984q3.D(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iD += AbstractC0984q3.x((AbstractC0932j3) list.get(i2));
        }
        return iD;
    }

    static int F(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * AbstractC0984q3.D(i));
    }

    static int G(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iZ = 0;
            while (i < size) {
                iZ += AbstractC0984q3.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZ;
        }
        K3 k3 = (K3) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += AbstractC0984q3.z(k3.d(i));
            i++;
        }
        return iZ2;
    }

    static int H(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC0984q3.a(i << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC0984q3.a(i << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i, List list, InterfaceC1040y4 interfaceC1040y4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iY += AbstractC0984q3.y(i, (InterfaceC0964n4) list.get(i2), interfaceC1040y4);
        }
        return iY;
    }

    static int M(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * AbstractC0984q3.D(i));
    }

    static int N(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iZ = 0;
            while (i < size) {
                iZ += AbstractC0984q3.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZ;
        }
        K3 k3 = (K3) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += AbstractC0984q3.z(k3.d(i));
            i++;
        }
        return iZ2;
    }

    static int O(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * AbstractC0984q3.D(i));
    }

    static int P(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0877c4)) {
            int iB = 0;
            while (i < size) {
                iB += AbstractC0984q3.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        C0877c4 c0877c4 = (C0877c4) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += AbstractC0984q3.b(c0877c4.l(i));
            i++;
        }
        return iB2;
    }

    static int Q(int i, Object obj, InterfaceC1040y4 interfaceC1040y4) {
        if (!(obj instanceof S3)) {
            return AbstractC0984q3.a(i << 3) + AbstractC0984q3.B((InterfaceC0964n4) obj, interfaceC1040y4);
        }
        int iA = AbstractC0984q3.a(i << 3);
        int iA2 = ((S3) obj).a();
        return iA + AbstractC0984q3.a(iA2) + iA2;
    }

    static int R(int i, List list, InterfaceC1040y4 interfaceC1040y4) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = AbstractC0984q3.D(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iD += obj instanceof S3 ? AbstractC0984q3.A((S3) obj) : AbstractC0984q3.B((InterfaceC0964n4) obj, interfaceC1040y4);
        }
        return iD;
    }

    static int S(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * AbstractC0984q3.D(i));
    }

    static int T(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += AbstractC0984q3.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iA;
        }
        K3 k3 = (K3) list;
        int iA2 = 0;
        while (i < size) {
            int iD = k3.d(i);
            iA2 += AbstractC0984q3.a((iD >> 31) ^ (iD + iD));
            i++;
        }
        return iA2;
    }

    static int U(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * AbstractC0984q3.D(i));
    }

    static int V(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0877c4)) {
            int iB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iB += AbstractC0984q3.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iB;
        }
        C0877c4 c0877c4 = (C0877c4) list;
        int iB2 = 0;
        while (i < size) {
            long jL = c0877c4.l(i);
            iB2 += AbstractC0984q3.b((jL >> 63) ^ (jL + jL));
            i++;
        }
        return iB2;
    }

    static int W(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = AbstractC0984q3.D(i) * size;
        if (!(list instanceof U3)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iD += obj instanceof AbstractC0932j3 ? AbstractC0984q3.x((AbstractC0932j3) obj) : AbstractC0984q3.C((String) obj);
                i2++;
            }
            return iD;
        }
        U3 u3 = (U3) list;
        while (i2 < size) {
            Object objQ = u3.q(i2);
            iD += objQ instanceof AbstractC0932j3 ? AbstractC0984q3.x((AbstractC0932j3) objQ) : AbstractC0984q3.C((String) objQ);
            i2++;
        }
        return iD;
    }

    static int X(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * AbstractC0984q3.D(i));
    }

    static int Y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K3)) {
            int iA = 0;
            while (i < size) {
                iA += AbstractC0984q3.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        K3 k3 = (K3) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += AbstractC0984q3.a(k3.d(i));
            i++;
        }
        return iA2;
    }

    static int Z(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * AbstractC0984q3.D(i));
    }

    public static P4 a() {
        return c;
    }

    static int a0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0877c4)) {
            int iB = 0;
            while (i < size) {
                iB += AbstractC0984q3.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        C0877c4 c0877c4 = (C0877c4) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += AbstractC0984q3.b(c0877c4.l(i));
            i++;
        }
        return iB2;
    }

    public static P4 b() {
        return d;
    }

    public static P4 b0() {
        return b;
    }

    static Object c(int i, List list, M3 m3, Object obj, P4 p4) {
        if (m3 == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!m3.l(iIntValue)) {
                    obj = d(i, iIntValue, obj, p4);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (m3.l(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj = d(i, iIntValue2, obj, p4);
            }
        }
        if (i2 == size) {
            return obj;
        }
        list.subList(i2, size).clear();
        return obj;
    }

    static Object d(int i, int i2, Object obj, P4 p4) {
        if (obj == null) {
            obj = p4.e();
        }
        p4.f(obj, i, i2);
        return obj;
    }

    static void e(AbstractC1025w3 abstractC1025w3, Object obj, Object obj2) {
        abstractC1025w3.a(obj2);
        throw null;
    }

    static void f(P4 p4, Object obj, Object obj2) {
        p4.h(obj, p4.d(p4.c(obj), p4.c(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!J3.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.d(i, list, z);
    }

    public static void i(int i, List list, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.a(i, list);
    }

    public static void j(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.q(i, list, z);
    }

    public static void k(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.n(i, list, z);
    }

    public static void l(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.l(i, list, z);
    }

    public static void m(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.h(i, list, z);
    }

    public static void n(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.i(i, list, z);
    }

    public static void o(int i, List list, InterfaceC0926i5 interfaceC0926i5, InterfaceC1040y4 interfaceC1040y4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C0990r3) interfaceC0926i5).w(i, list.get(i2), interfaceC1040y4);
        }
    }

    public static void p(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.e(i, list, z);
    }

    public static void q(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.p(i, list, z);
    }

    public static void r(int i, List list, InterfaceC0926i5 interfaceC0926i5, InterfaceC1040y4 interfaceC1040y4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C0990r3) interfaceC0926i5).I(i, list.get(i2), interfaceC1040y4);
        }
    }

    public static void s(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.G(i, list, z);
    }

    public static void t(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.B(i, list, z);
    }

    public static void u(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.F(i, list, z);
    }

    public static void v(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.J(i, list, z);
    }

    public static void w(int i, List list, InterfaceC0926i5 interfaceC0926i5) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.E(i, list);
    }

    public static void x(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.D(i, list, z);
    }

    public static void y(int i, List list, InterfaceC0926i5 interfaceC0926i5, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC0926i5.x(i, list, z);
    }

    static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
