package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sf3 {
    public static final y56 a;
    public static final y56 b;

    static {
        yg1 yg1Var = yg1.c;
        cr1 cr1Var = cr1.c;
        a = new y56(yg1Var, cr1Var);
        b = new y56(cr1Var, y61.c);
    }

    public static final int a(List list, gp0 gp0Var, gp0 gp0Var2) {
        vc0.j(list, "$visibleLenses");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (vc0.f((tb0) it.next(), gp0Var.a)) {
                break;
            }
            i++;
        }
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i2 = -1;
                break;
            }
            if (vc0.f((tb0) it2.next(), gp0Var2.a)) {
                break;
            }
            i2++;
        }
        if (i < 0 && i2 < 0) {
            return 0;
        }
        if (i < 0) {
            return 1;
        }
        if (i2 < 0) {
            return -1;
        }
        return i - i2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0109 A[PHI: r3
  0x0109: PHI (r3v11 long) = (r3v8 long), (r3v9 long) binds: [B:47:0x0107, B:50:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    public static final List b(List list, lv2 lv2Var, hx hxVar) {
        final List listM;
        int i;
        int i2;
        if (lv2Var instanceof cl2) {
            cl2 cl2Var = (cl2) lv2Var;
            ArrayList arrayList = new ArrayList(new sv(new tb0[]{cl2Var.a}, true));
            arrayList.addAll(cl2Var.b);
            listM = wy4.m(new LinkedHashSet(arrayList));
        } else {
            listM = y7.a;
        }
        List listN = wy4.n(list, new Comparator() { // from class: com.snap.camerakit.internal.rf3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return sf3.a(listM, (gp0) obj, (gp0) obj2);
            }
        });
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listN.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            gp0 gp0Var = (gp0) it.next();
            Object objA = hxVar.a(gp0Var);
            boolean zContains = listM.contains(gp0Var.a);
            if (objA instanceof p60) {
                xm0 xm0Var = ((p60) objA).a;
                if (xm0Var != null) {
                    linkedHashSet.add(new ym4(xm0Var, zContains, 0));
                }
            } else if (objA instanceof sl2) {
                ArrayList<xm0> arrayList2 = ((sl2) objA).a;
                if (!arrayList2.isEmpty()) {
                    int i3 = 0;
                    for (xm0 xm0Var2 : arrayList2) {
                        if (!(xm0Var2 instanceof n7) || ((n7) xm0Var2).a.d == gg0.REQUIRED || i - i3 <= 0) {
                            i2 = i + 1;
                        } else {
                            i2 = i + 1;
                            i3++;
                            i -= i3;
                        }
                        linkedHashSet.add(new ym4(xm0Var2, zContains, i));
                        i = i2;
                    }
                }
            }
        }
        if (linkedHashSet.isEmpty()) {
            return y7.a;
        }
        if (linkedHashSet.size() <= 1) {
            if (linkedHashSet.size() != 1) {
                return y7.a;
            }
            ym4 ym4Var = (ym4) wy4.h(linkedHashSet);
            xm0 xm0Var3 = ym4Var.a;
            boolean z = ym4Var.b;
            List listSingletonList = Collections.singletonList(xm0.a(xm0Var3, new gx0(((db2) (z ? b : a).b).c(), z)));
            vc0.i(listSingletonList, "singletonList(element)");
            return listSingletonList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : linkedHashSet) {
            int i4 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            ym4 ym4Var2 = (ym4) obj;
            xm0 xm0Var4 = ym4Var2.a;
            boolean z2 = ym4Var2.b;
            int i5 = ym4Var2.c;
            y56 y56Var = z2 ? b : a;
            db2 db2Var = (db2) y56Var.a;
            db2 db2Var2 = (db2) y56Var.b;
            long jC = db2Var2.c() - (((long) (i - i5)) * ((db2Var2.c() - db2Var.c()) / ((long) (linkedHashSet.size() - 1))));
            long j = 0;
            if (jC < 0) {
                jC = j;
            } else {
                j = 1000;
                if (jC > 1000) {
                    jC = j;
                }
            }
            fl2 fl2VarA = xm0.a(xm0Var4, new gx0(jC, z2));
            fl2 fl2Var = (fl2) linkedHashMap.get(fl2VarA.a);
            if (fl2Var == null || fl2VarA.b.compareTo(fl2Var.b) == 1) {
                linkedHashMap.put(fl2VarA.a, fl2VarA);
            }
            i = i4;
        }
        return wy4.m(linkedHashMap.values());
    }
}
