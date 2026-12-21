package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3054r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final B2 f29189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f29190b = 0;

    static {
        int i10 = C3030m2.f29161d;
        f29189a = new D2();
    }

    public static void A(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.i(i10, list, z10);
    }

    public static void B(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.e(i10, list, z10);
    }

    public static void C(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.p(i10, list, z10);
    }

    public static void D(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.A(i10, list, z10);
    }

    public static void E(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.t(i10, list, z10);
    }

    public static void a(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.D(i10, list, z10);
    }

    public static void b(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.F(i10, list, z10);
    }

    public static void c(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.B(i10, list, z10);
    }

    public static void d(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.v(i10, list, z10);
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int f(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof E1)) {
            int iD = 0;
            while (i10 < size) {
                iD += AbstractC3014j1.d(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iD;
        }
        E1 e10 = (E1) list;
        int iD2 = 0;
        while (i10 < size) {
            iD2 += AbstractC3014j1.d(e10.d(i10));
            i10++;
        }
        return iD2;
    }

    static int g(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC3014j1.c(i10 << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC3014j1.c(i10 << 3) + 8);
    }

    static int j(List list) {
        return list.size() * 8;
    }

    static int k(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof E1)) {
            int iD = 0;
            while (i10 < size) {
                iD += AbstractC3014j1.d(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iD;
        }
        E1 e10 = (E1) list;
        int iD2 = 0;
        while (i10 < size) {
            iD2 += AbstractC3014j1.d(e10.d(i10));
            i10++;
        }
        return iD2;
    }

    static int l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U1)) {
            int iD = 0;
            while (i10 < size) {
                iD += AbstractC3014j1.d(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iD;
        }
        U1 u10 = (U1) list;
        int iD2 = 0;
        while (i10 < size) {
            iD2 += AbstractC3014j1.d(u10.d(i10));
            i10++;
        }
        return iD2;
    }

    static int m(int i10, Object obj, InterfaceC3045p2 interfaceC3045p2) {
        int i11 = i10 << 3;
        if (!(obj instanceof P1)) {
            return AbstractC3014j1.c(i11) + AbstractC3014j1.a((InterfaceC2995f2) obj, interfaceC3045p2);
        }
        int iC = AbstractC3014j1.c(i11);
        int iA = ((P1) obj).a();
        return iC + AbstractC3014j1.c(iA) + iA;
    }

    static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof E1)) {
            int iC = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iC += AbstractC3014j1.c((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iC;
        }
        E1 e10 = (E1) list;
        int iC2 = 0;
        while (i10 < size) {
            int iD = e10.d(i10);
            iC2 += AbstractC3014j1.c((iD >> 31) ^ (iD + iD));
            i10++;
        }
        return iC2;
    }

    static int o(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U1)) {
            int iD = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iD += AbstractC3014j1.d((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iD;
        }
        U1 u10 = (U1) list;
        int iD2 = 0;
        while (i10 < size) {
            long jD = u10.d(i10);
            iD2 += AbstractC3014j1.d((jD >> 63) ^ (jD + jD));
            i10++;
        }
        return iD2;
    }

    static int p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof E1)) {
            int iC = 0;
            while (i10 < size) {
                iC += AbstractC3014j1.c(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iC;
        }
        E1 e10 = (E1) list;
        int iC2 = 0;
        while (i10 < size) {
            iC2 += AbstractC3014j1.c(e10.d(i10));
            i10++;
        }
        return iC2;
    }

    static int q(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U1)) {
            int iD = 0;
            while (i10 < size) {
                iD += AbstractC3014j1.d(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iD;
        }
        U1 u10 = (U1) list;
        int iD2 = 0;
        while (i10 < size) {
            iD2 += AbstractC3014j1.d(u10.d(i10));
            i10++;
        }
        return iD2;
    }

    public static B2 r() {
        return f29189a;
    }

    static Object s(Object obj, int i10, int i11, Object obj2, B2 b10) {
        if (obj2 == null) {
            obj2 = b10.a(obj);
        }
        ((C2) obj2).j(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    static void t(AbstractC3044p1 abstractC3044p1, Object obj, Object obj2) {
        if (((A1) obj2).zzb.f29195a.isEmpty()) {
            return;
        }
        throw null;
    }

    static void u(B2 b10, Object obj, Object obj2) {
        D1 d10 = (D1) obj;
        C2 c2E = d10.zzc;
        C2 c10 = ((D1) obj2).zzc;
        if (!C2.c().equals(c10)) {
            if (C2.c().equals(c2E)) {
                c2E = C2.e(c2E, c10);
            } else {
                c2E.d(c10);
            }
        }
        d10.zzc = c2E;
    }

    public static void v(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.d(i10, list, z10);
    }

    public static void w(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.q(i10, list, z10);
    }

    public static void x(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.n(i10, list, z10);
    }

    public static void y(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.l(i10, list, z10);
    }

    public static void z(int i10, List list, O2 o10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        o10.h(i10, list, z10);
    }
}
