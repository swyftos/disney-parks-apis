package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C0975p1;
import com.google.android.gms.internal.measurement.C0982q1;
import com.google.android.gms.internal.measurement.C0988r1;
import com.google.android.gms.internal.measurement.C0995s1;
import com.google.android.gms.internal.measurement.I5;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B4 {
    private String a;
    private boolean b;
    private com.google.android.gms.internal.measurement.K1 c;
    private BitSet d;
    private BitSet e;
    private Map f;
    private Map g;
    final /* synthetic */ C1319b h;

    /* synthetic */ B4(C1319b c1319b, String str, T4.B b) {
        this.h = c1319b;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new S.a();
        this.g = new S.a();
    }

    final C0982q1 a(int i) {
        ArrayList arrayList;
        List list;
        C0975p1 c0975p1X = C0982q1.x();
        c0975p1X.v(i);
        c0975p1X.x(this.b);
        com.google.android.gms.internal.measurement.K1 k1 = this.c;
        if (k1 != null) {
            c0975p1X.y(k1);
        }
        com.google.android.gms.internal.measurement.J1 j1B = com.google.android.gms.internal.measurement.K1.B();
        j1B.w(o4.H(this.d));
        j1B.y(o4.H(this.e));
        Map map = this.f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f.keySet()) {
                int iIntValue = num.intValue();
                Long l = (Long) this.f.get(num);
                if (l != null) {
                    C0988r1 c0988r1Y = C0995s1.y();
                    c0988r1Y.w(iIntValue);
                    c0988r1Y.v(l.longValue());
                    arrayList2.add((C0995s1) c0988r1Y.s());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            j1B.v(arrayList);
        }
        Map map2 = this.g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.g.keySet()) {
                com.google.android.gms.internal.measurement.L1 l1Z = com.google.android.gms.internal.measurement.M1.z();
                l1Z.w(num2.intValue());
                List list2 = (List) this.g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    l1Z.v(list2);
                }
                arrayList3.add((com.google.android.gms.internal.measurement.M1) l1Z.s());
            }
            list = arrayList3;
        }
        j1B.x(list);
        c0975p1X.w(j1B);
        return (C0982q1) c0975p1X.s();
    }

    final void c(E4 e4) {
        int iA = e4.a();
        Boolean bool = e4.c;
        if (bool != null) {
            this.e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = e4.d;
        if (bool2 != null) {
            this.d.set(iA, bool2.booleanValue());
        }
        if (e4.e != null) {
            Map map = this.f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l = (Long) map.get(numValueOf);
            long jLongValue = e4.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (e4.f != null) {
            Map map2 = this.g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.g.put(numValueOf2, arrayList);
            }
            if (e4.c()) {
                arrayList.clear();
            }
            I5.b();
            C1354h c1354hZ = this.h.a.z();
            String str = this.a;
            C1361i1 c1361i1 = C1366j1.Y;
            if (c1354hZ.B(str, c1361i1) && e4.b()) {
                arrayList.clear();
            }
            I5.b();
            if (!this.h.a.z().B(this.a, c1361i1)) {
                arrayList.add(Long.valueOf(e4.f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(e4.f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* synthetic */ B4(C1319b c1319b, String str, com.google.android.gms.internal.measurement.K1 k1, BitSet bitSet, BitSet bitSet2, Map map, Map map2, T4.B b) {
        this.h = c1319b;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new S.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = k1;
    }
}
