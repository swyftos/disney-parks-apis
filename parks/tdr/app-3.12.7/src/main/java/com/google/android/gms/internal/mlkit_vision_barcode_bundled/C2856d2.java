package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2856d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC2911o2 f28601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f28602b = 0;

    static {
        int i10 = Q1.f27831d;
        f28601a = new C2921q2();
    }

    public static void A(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.i(i10, list, z10);
    }

    public static void B(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.e(i10, list, z10);
    }

    public static void C(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.p(i10, list, z10);
    }

    public static void D(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.A(i10, list, z10);
    }

    public static void E(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.t(i10, list, z10);
    }

    public static void a(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.D(i10, list, z10);
    }

    public static void b(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.F(i10, list, z10);
    }

    public static void c(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.B(i10, list, z10);
    }

    public static void d(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.v(i10, list, z10);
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
        if (!(list instanceof C2865f1)) {
            int iB = 0;
            while (i10 < size) {
                iB += K0.b(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iB;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += K0.b(c2865f1.d(i10));
            i10++;
        }
        return iB2;
    }

    static int g(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (K0.a(i10 << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (K0.a(i10 << 3) + 8);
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
        if (!(list instanceof C2865f1)) {
            int iB = 0;
            while (i10 < size) {
                iB += K0.b(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iB;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += K0.b(c2865f1.d(i10));
            i10++;
        }
        return iB2;
    }

    static int l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2954x1)) {
            int iB = 0;
            while (i10 < size) {
                iB += K0.b(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iB;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += K0.b(c2954x1.d(i10));
            i10++;
        }
        return iB2;
    }

    static int m(int i10, Object obj, InterfaceC2846b2 interfaceC2846b2) {
        int i11 = i10 << 3;
        if (!(obj instanceof C2929s1)) {
            return K0.a(i11) + K0.B((I1) obj, interfaceC2846b2);
        }
        int iA = K0.a(i11);
        int iA2 = ((C2929s1) obj).a();
        return iA + K0.a(iA2) + iA2;
    }

    static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2865f1)) {
            int iA = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iA += K0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iA;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        int iA2 = 0;
        while (i10 < size) {
            int iD = c2865f1.d(i10);
            iA2 += K0.a((iD >> 31) ^ (iD + iD));
            i10++;
        }
        return iA2;
    }

    static int o(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2954x1)) {
            int iB = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iB += K0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iB;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        int iB2 = 0;
        while (i10 < size) {
            long jD = c2954x1.d(i10);
            iB2 += K0.b((jD >> 63) ^ (jD + jD));
            i10++;
        }
        return iB2;
    }

    static int p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2865f1)) {
            int iA = 0;
            while (i10 < size) {
                iA += K0.a(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iA;
        }
        C2865f1 c2865f1 = (C2865f1) list;
        int iA2 = 0;
        while (i10 < size) {
            iA2 += K0.a(c2865f1.d(i10));
            i10++;
        }
        return iA2;
    }

    static int q(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2954x1)) {
            int iB = 0;
            while (i10 < size) {
                iB += K0.b(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iB;
        }
        C2954x1 c2954x1 = (C2954x1) list;
        int iB2 = 0;
        while (i10 < size) {
            iB2 += K0.b(c2954x1.d(i10));
            i10++;
        }
        return iB2;
    }

    public static AbstractC2911o2 r() {
        return f28601a;
    }

    static Object s(Object obj, int i10, int i11, Object obj2, AbstractC2911o2 abstractC2911o2) {
        AbstractC2860e1 abstractC2860e1;
        C2916p2 c2916p2;
        Object obj3 = obj2;
        if (obj2 == null && (c2916p2 = (abstractC2860e1 = (AbstractC2860e1) obj).zzc) == C2916p2.c()) {
            obj3 = c2916p2;
            C2916p2 c2916p2F = C2916p2.f();
            abstractC2860e1.zzc = c2916p2F;
            obj3 = c2916p2F;
        }
        obj3 = c2916p2;
        ((C2916p2) obj3).j(i10 << 3, Long.valueOf(i11));
        return obj3;
    }

    static void t(Q0 q10, Object obj, Object obj2) {
        U0 u10 = ((AbstractC2845b1) obj2).zzb;
        if (u10.f27847a.isEmpty()) {
            return;
        }
        ((AbstractC2845b1) obj).J().h(u10);
    }

    static void u(AbstractC2911o2 abstractC2911o2, Object obj, Object obj2) {
        AbstractC2860e1 abstractC2860e1 = (AbstractC2860e1) obj;
        C2916p2 c2916p2E = abstractC2860e1.zzc;
        C2916p2 c2916p2 = ((AbstractC2860e1) obj2).zzc;
        if (!C2916p2.c().equals(c2916p2)) {
            if (C2916p2.c().equals(c2916p2E)) {
                c2916p2E = C2916p2.e(c2916p2E, c2916p2);
            } else {
                c2916p2E.d(c2916p2);
            }
        }
        abstractC2860e1.zzc = c2916p2E;
    }

    public static void v(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.d(i10, list, z10);
    }

    public static void w(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.q(i10, list, z10);
    }

    public static void x(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.n(i10, list, z10);
    }

    public static void y(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.l(i10, list, z10);
    }

    public static void z(int i10, List list, E2 e10, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        e10.h(i10, list, z10);
    }
}
