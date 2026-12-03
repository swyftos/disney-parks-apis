package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1067d2 {
    private static final AbstractC1122o2 a;
    public static final /* synthetic */ int b = 0;

    static {
        int i = Q1.d;
        a = new C1132q2();
    }

    public static void A(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.i(i, list, z);
    }

    public static void B(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.e(i, list, z);
    }

    public static void C(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.p(i, list, z);
    }

    public static void D(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.A(i, list, z);
    }

    public static void E(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.t(i, list, z);
    }

    public static void a(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.D(i, list, z);
    }

    public static void b(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.F(i, list, z);
    }

    public static void c(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.B(i, list, z);
    }

    public static void d(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.v(i, list, z);
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1076f1)) {
            int iB = 0;
            while (i < size) {
                iB += K0.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += K0.b(c1076f1.d(i));
            i++;
        }
        return iB2;
    }

    static int g(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (K0.a(i << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (K0.a(i << 3) + 8);
    }

    static int j(List list) {
        return list.size() * 8;
    }

    static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1076f1)) {
            int iB = 0;
            while (i < size) {
                iB += K0.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += K0.b(c1076f1.d(i));
            i++;
        }
        return iB2;
    }

    static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1165x1)) {
            int iB = 0;
            while (i < size) {
                iB += K0.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += K0.b(c1165x1.d(i));
            i++;
        }
        return iB2;
    }

    static int m(int i, Object obj, InterfaceC1057b2 interfaceC1057b2) {
        int i2 = i << 3;
        if (!(obj instanceof C1140s1)) {
            return K0.a(i2) + K0.B((I1) obj, interfaceC1057b2);
        }
        int iA = K0.a(i2);
        int iA2 = ((C1140s1) obj).a();
        return iA + K0.a(iA2) + iA2;
    }

    static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1076f1)) {
            int iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += K0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iA;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        int iA2 = 0;
        while (i < size) {
            int iD = c1076f1.d(i);
            iA2 += K0.a((iD >> 31) ^ (iD + iD));
            i++;
        }
        return iA2;
    }

    static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1165x1)) {
            int iB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iB += K0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iB;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        int iB2 = 0;
        while (i < size) {
            long jD = c1165x1.d(i);
            iB2 += K0.b((jD >> 63) ^ (jD + jD));
            i++;
        }
        return iB2;
    }

    static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1076f1)) {
            int iA = 0;
            while (i < size) {
                iA += K0.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        C1076f1 c1076f1 = (C1076f1) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += K0.a(c1076f1.d(i));
            i++;
        }
        return iA2;
    }

    static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1165x1)) {
            int iB = 0;
            while (i < size) {
                iB += K0.b(((Long) list.get(i)).longValue());
                i++;
            }
            return iB;
        }
        C1165x1 c1165x1 = (C1165x1) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += K0.b(c1165x1.d(i));
            i++;
        }
        return iB2;
    }

    public static AbstractC1122o2 r() {
        return a;
    }

    static Object s(Object obj, int i, int i2, Object obj2, AbstractC1122o2 abstractC1122o2) {
        AbstractC1071e1 abstractC1071e1;
        C1127p2 c1127p2;
        Object obj3 = obj2;
        if (obj2 == null && (c1127p2 = (abstractC1071e1 = (AbstractC1071e1) obj).zzc) == C1127p2.c()) {
            obj3 = c1127p2;
            C1127p2 c1127p2F = C1127p2.f();
            abstractC1071e1.zzc = c1127p2F;
            obj3 = c1127p2F;
        }
        obj3 = c1127p2;
        ((C1127p2) obj3).j(i << 3, Long.valueOf(i2));
        return obj3;
    }

    static void t(Q0 q0, Object obj, Object obj2) {
        U0 u0 = ((AbstractC1056b1) obj2).zzb;
        if (u0.a.isEmpty()) {
            return;
        }
        ((AbstractC1056b1) obj).J().h(u0);
    }

    static void u(AbstractC1122o2 abstractC1122o2, Object obj, Object obj2) {
        AbstractC1071e1 abstractC1071e1 = (AbstractC1071e1) obj;
        C1127p2 c1127p2E = abstractC1071e1.zzc;
        C1127p2 c1127p2 = ((AbstractC1071e1) obj2).zzc;
        if (!C1127p2.c().equals(c1127p2)) {
            if (C1127p2.c().equals(c1127p2E)) {
                c1127p2E = C1127p2.e(c1127p2E, c1127p2);
            } else {
                c1127p2E.d(c1127p2);
            }
        }
        abstractC1071e1.zzc = c1127p2E;
    }

    public static void v(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.d(i, list, z);
    }

    public static void w(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.q(i, list, z);
    }

    public static void x(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.n(i, list, z);
    }

    public static void y(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.l(i, list, z);
    }

    public static void z(int i, List list, E2 e2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e2.h(i, list, z);
    }
}
