package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2672d2 {
    public static double a(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == 0.0d) {
            return d10;
        }
        return ((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10));
    }

    public static int b(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10))) % 4.294967296E9d);
    }

    public static int c(C1 c10) {
        int iB = b(c10.d("runtime.counter").b().doubleValue() + 1.0d);
        if (iB > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c10.g("runtime.counter", new C2709i(Double.valueOf(iB)));
        return iB;
    }

    public static long d(double d10) {
        return ((long) b(d10)) & 4294967295L;
    }

    public static N e(String str) {
        N nA = null;
        if (str != null && !str.isEmpty()) {
            nA = N.a(Integer.parseInt(str));
        }
        if (nA != null) {
            return nA;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object f(InterfaceC2769q interfaceC2769q) {
        if (InterfaceC2769q.f27558O.equals(interfaceC2769q)) {
            return null;
        }
        if (InterfaceC2769q.f27557N.equals(interfaceC2769q)) {
            return "";
        }
        if (interfaceC2769q instanceof C2748n) {
            return g((C2748n) interfaceC2769q);
        }
        if (!(interfaceC2769q instanceof C2685f)) {
            return !interfaceC2769q.b().isNaN() ? interfaceC2769q.b() : interfaceC2769q.a();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C2685f) interfaceC2769q).iterator();
        while (it.hasNext()) {
            Object objF = f((InterfaceC2769q) it.next());
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        return arrayList;
    }

    public static Map g(C2748n c2748n) {
        HashMap map = new HashMap();
        for (String str : c2748n.c()) {
            Object objF = f(c2748n.k(str));
            if (objF != null) {
                map.put(str, objF);
            }
        }
        return map;
    }

    public static void h(String str, int i10, List list) {
        if (list.size() != i10) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    public static void i(String str, int i10, List list) {
        if (list.size() < i10) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    public static void j(String str, int i10, List list) {
        if (list.size() > i10) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    public static boolean k(InterfaceC2769q interfaceC2769q) {
        if (interfaceC2769q == null) {
            return false;
        }
        Double dB = interfaceC2769q.b();
        return !dB.isNaN() && dB.doubleValue() >= 0.0d && dB.equals(Double.valueOf(Math.floor(dB.doubleValue())));
    }

    public static boolean l(InterfaceC2769q interfaceC2769q, InterfaceC2769q interfaceC2769q2) {
        if (!interfaceC2769q.getClass().equals(interfaceC2769q2.getClass())) {
            return false;
        }
        if ((interfaceC2769q instanceof C2803v) || (interfaceC2769q instanceof C2755o)) {
            return true;
        }
        if (interfaceC2769q instanceof C2709i) {
            if (Double.isNaN(interfaceC2769q.b().doubleValue()) || Double.isNaN(interfaceC2769q2.b().doubleValue())) {
                return false;
            }
            return interfaceC2769q.b().equals(interfaceC2769q2.b());
        }
        if (interfaceC2769q instanceof C2796u) {
            return interfaceC2769q.a().equals(interfaceC2769q2.a());
        }
        if (interfaceC2769q instanceof C2693g) {
            return interfaceC2769q.h().equals(interfaceC2769q2.h());
        }
        return interfaceC2769q == interfaceC2769q2;
    }
}
