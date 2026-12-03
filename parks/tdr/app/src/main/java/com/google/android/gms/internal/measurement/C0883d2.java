package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0883d2 {
    public static double a(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return ((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d));
    }

    public static int b(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    public static int c(C1 c1) {
        int iB = b(c1.d("runtime.counter").b().doubleValue() + 1.0d);
        if (iB > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c1.g("runtime.counter", new C0920i(Double.valueOf(iB)));
        return iB;
    }

    public static long d(double d) {
        return ((long) b(d)) & 4294967295L;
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

    public static Object f(InterfaceC0980q interfaceC0980q) {
        if (InterfaceC0980q.O.equals(interfaceC0980q)) {
            return null;
        }
        if (InterfaceC0980q.N.equals(interfaceC0980q)) {
            return "";
        }
        if (interfaceC0980q instanceof C0959n) {
            return g((C0959n) interfaceC0980q);
        }
        if (!(interfaceC0980q instanceof C0896f)) {
            return !interfaceC0980q.b().isNaN() ? interfaceC0980q.b() : interfaceC0980q.a();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C0896f) interfaceC0980q).iterator();
        while (it.hasNext()) {
            Object objF = f((InterfaceC0980q) it.next());
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        return arrayList;
    }

    public static Map g(C0959n c0959n) {
        HashMap map = new HashMap();
        for (String str : c0959n.c()) {
            Object objF = f(c0959n.k(str));
            if (objF != null) {
                map.put(str, objF);
            }
        }
        return map;
    }

    public static void h(String str, int i, List list) {
        if (list.size() != i) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static void i(String str, int i, List list) {
        if (list.size() < i) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static void j(String str, int i, List list) {
        if (list.size() > i) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean k(InterfaceC0980q interfaceC0980q) {
        if (interfaceC0980q == null) {
            return false;
        }
        Double dB = interfaceC0980q.b();
        return !dB.isNaN() && dB.doubleValue() >= 0.0d && dB.equals(Double.valueOf(Math.floor(dB.doubleValue())));
    }

    public static boolean l(InterfaceC0980q interfaceC0980q, InterfaceC0980q interfaceC0980q2) {
        if (!interfaceC0980q.getClass().equals(interfaceC0980q2.getClass())) {
            return false;
        }
        if ((interfaceC0980q instanceof C1014v) || (interfaceC0980q instanceof C0966o)) {
            return true;
        }
        if (interfaceC0980q instanceof C0920i) {
            if (Double.isNaN(interfaceC0980q.b().doubleValue()) || Double.isNaN(interfaceC0980q2.b().doubleValue())) {
                return false;
            }
            return interfaceC0980q.b().equals(interfaceC0980q2.b());
        }
        if (interfaceC0980q instanceof C1007u) {
            return interfaceC0980q.a().equals(interfaceC0980q2.a());
        }
        if (interfaceC0980q instanceof C0904g) {
            return interfaceC0980q.h().equals(interfaceC0980q2.h());
        }
        return interfaceC0980q == interfaceC0980q2;
    }
}
