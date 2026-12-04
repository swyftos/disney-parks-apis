package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1265r2 {
    private static final B2 a;
    public static final /* synthetic */ int b = 0;

    static {
        int i = C1241m2.d;
        a = new D2();
    }

    public static void A(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.i(i, list, z);
    }

    public static void B(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.e(i, list, z);
    }

    public static void C(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.p(i, list, z);
    }

    public static void D(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.A(i, list, z);
    }

    public static void E(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.t(i, list, z);
    }

    public static void a(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.D(i, list, z);
    }

    public static void b(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.F(i, list, z);
    }

    public static void c(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.B(i, list, z);
    }

    public static void d(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.v(i, list, z);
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
        if (!(list instanceof E1)) {
            int iD = 0;
            while (i < size) {
                iD += AbstractC1225j1.d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iD;
        }
        E1 e1 = (E1) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += AbstractC1225j1.d(e1.d(i));
            i++;
        }
        return iD2;
    }

    static int g(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC1225j1.c(i << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC1225j1.c(i << 3) + 8);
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
        if (!(list instanceof E1)) {
            int iD = 0;
            while (i < size) {
                iD += AbstractC1225j1.d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iD;
        }
        E1 e1 = (E1) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += AbstractC1225j1.d(e1.d(i));
            i++;
        }
        return iD2;
    }

    static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U1)) {
            int iD = 0;
            while (i < size) {
                iD += AbstractC1225j1.d(((Long) list.get(i)).longValue());
                i++;
            }
            return iD;
        }
        U1 u1 = (U1) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += AbstractC1225j1.d(u1.d(i));
            i++;
        }
        return iD2;
    }

    static int m(int i, Object obj, InterfaceC1256p2 interfaceC1256p2) {
        int i2 = i << 3;
        if (!(obj instanceof P1)) {
            return AbstractC1225j1.c(i2) + AbstractC1225j1.a((InterfaceC1206f2) obj, interfaceC1256p2);
        }
        int iC = AbstractC1225j1.c(i2);
        int iA = ((P1) obj).a();
        return iC + AbstractC1225j1.c(iA) + iA;
    }

    static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof E1)) {
            int iC = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iC += AbstractC1225j1.c((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iC;
        }
        E1 e1 = (E1) list;
        int iC2 = 0;
        while (i < size) {
            int iD = e1.d(i);
            iC2 += AbstractC1225j1.c((iD >> 31) ^ (iD + iD));
            i++;
        }
        return iC2;
    }

    static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U1)) {
            int iD = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iD += AbstractC1225j1.d((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iD;
        }
        U1 u1 = (U1) list;
        int iD2 = 0;
        while (i < size) {
            long jD = u1.d(i);
            iD2 += AbstractC1225j1.d((jD >> 63) ^ (jD + jD));
            i++;
        }
        return iD2;
    }

    static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof E1)) {
            int iC = 0;
            while (i < size) {
                iC += AbstractC1225j1.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        E1 e1 = (E1) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += AbstractC1225j1.c(e1.d(i));
            i++;
        }
        return iC2;
    }

    static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U1)) {
            int iD = 0;
            while (i < size) {
                iD += AbstractC1225j1.d(((Long) list.get(i)).longValue());
                i++;
            }
            return iD;
        }
        U1 u1 = (U1) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += AbstractC1225j1.d(u1.d(i));
            i++;
        }
        return iD2;
    }

    public static B2 r() {
        return a;
    }

    static Object s(Object obj, int i, int i2, Object obj2, B2 b2) {
        if (obj2 == null) {
            obj2 = b2.a(obj);
        }
        ((C2) obj2).j(i << 3, Long.valueOf(i2));
        return obj2;
    }

    static void t(AbstractC1255p1 abstractC1255p1, Object obj, Object obj2) {
        if (((A1) obj2).zzb.a.isEmpty()) {
            return;
        }
        throw null;
    }

    static void u(B2 b2, Object obj, Object obj2) {
        D1 d1 = (D1) obj;
        C2 c2E = d1.zzc;
        C2 c2 = ((D1) obj2).zzc;
        if (!C2.c().equals(c2)) {
            if (C2.c().equals(c2E)) {
                c2E = C2.e(c2E, c2);
            } else {
                c2E.d(c2);
            }
        }
        d1.zzc = c2E;
    }

    public static void v(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.d(i, list, z);
    }

    public static void w(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.q(i, list, z);
    }

    public static void x(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.n(i, list, z);
    }

    public static void y(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.l(i, list, z);
    }

    public static void z(int i, List list, O2 o2, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2.h(i, list, z);
    }
}
