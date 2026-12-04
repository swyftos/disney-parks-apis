package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0896f implements Iterable, InterfaceC0980q, InterfaceC0952m {
    final SortedMap a;
    final Map b;

    public C0896f() {
        this.a = new TreeMap();
        this.b = new TreeMap();
    }

    @RequiresNonNull({"elements"})
    public final void C(int i, InterfaceC0980q interfaceC0980q) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        if (interfaceC0980q == null) {
            this.a.remove(Integer.valueOf(i));
        } else {
            this.a.put(Integer.valueOf(i), interfaceC0980q);
        }
    }

    public final boolean D(int i) {
        if (i >= 0 && i <= ((Integer) this.a.lastKey()).intValue()) {
            return this.a.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final String a() {
        return u(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Double b() {
        if (this.a.size() == 1) {
            return t(0).b();
        }
        return this.a.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q d() {
        C0896f c0896f = new C0896f();
        for (Map.Entry entry : this.a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC0952m) {
                c0896f.a.put((Integer) entry.getKey(), (InterfaceC0980q) entry.getValue());
            } else {
                c0896f.a.put((Integer) entry.getKey(), ((InterfaceC0980q) entry.getValue()).d());
            }
        }
        return c0896f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0896f)) {
            return false;
        }
        C0896f c0896f = (C0896f) obj;
        if (s() != c0896f.s()) {
            return false;
        }
        if (this.a.isEmpty()) {
            return c0896f.a.isEmpty();
        }
        for (int iIntValue = ((Integer) this.a.firstKey()).intValue(); iIntValue <= ((Integer) this.a.lastKey()).intValue(); iIntValue++) {
            if (!t(iIntValue).equals(c0896f.t(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final boolean g(String str) {
        return "length".equals(str) || this.b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final void i(String str, InterfaceC0980q interfaceC0980q) {
        Map map = this.b;
        if (interfaceC0980q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC0980q);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0888e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q j(String str, C1 c1, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? D.a(str, this, c1, list) : C0936k.a(this, new C1007u(str), c1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final InterfaceC0980q k(String str) {
        InterfaceC0980q interfaceC0980q;
        if ("length".equals(str)) {
            return new C0920i(Double.valueOf(s()));
        }
        return (!g(str) || (interfaceC0980q = (InterfaceC0980q) this.b.get(str)) == null) ? InterfaceC0980q.N : interfaceC0980q;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Iterator n() {
        return new C0880d(this, this.a.keySet().iterator(), this.b.keySet().iterator());
    }

    public final int r() {
        return this.a.size();
    }

    public final int s() {
        if (this.a.isEmpty()) {
            return 0;
        }
        return ((Integer) this.a.lastKey()).intValue() + 1;
    }

    public final InterfaceC0980q t(int i) {
        InterfaceC0980q interfaceC0980q;
        if (i < s()) {
            return (!D(i) || (interfaceC0980q = (InterfaceC0980q) this.a.get(Integer.valueOf(i))) == null) ? InterfaceC0980q.N : interfaceC0980q;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String toString() {
        return u(",");
    }

    public final String u(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            for (int i = 0; i < s(); i++) {
                InterfaceC0980q interfaceC0980qT = t(i);
                sb.append(str);
                if (!(interfaceC0980qT instanceof C1014v) && !(interfaceC0980qT instanceof C0966o)) {
                    sb.append(interfaceC0980qT.a());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final Iterator v() {
        return this.a.keySet().iterator();
    }

    public final List w() {
        ArrayList arrayList = new ArrayList(s());
        for (int i = 0; i < s(); i++) {
            arrayList.add(t(i));
        }
        return arrayList;
    }

    public final void x() {
        this.a.clear();
    }

    public final void y(int i, InterfaceC0980q interfaceC0980q) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i);
        }
        if (i >= s()) {
            C(i, interfaceC0980q);
            return;
        }
        for (int iIntValue = ((Integer) this.a.lastKey()).intValue(); iIntValue >= i; iIntValue--) {
            SortedMap sortedMap = this.a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            InterfaceC0980q interfaceC0980q2 = (InterfaceC0980q) sortedMap.get(numValueOf);
            if (interfaceC0980q2 != null) {
                C(iIntValue + 1, interfaceC0980q2);
                this.a.remove(numValueOf);
            }
        }
        C(i, interfaceC0980q);
    }

    public final void z(int i) {
        int iIntValue = ((Integer) this.a.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.a.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            SortedMap sortedMap = this.a;
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            this.a.put(numValueOf, InterfaceC0980q.N);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.a.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.a;
            Integer numValueOf2 = Integer.valueOf(i);
            InterfaceC0980q interfaceC0980q = (InterfaceC0980q) sortedMap2.get(numValueOf2);
            if (interfaceC0980q != null) {
                this.a.put(Integer.valueOf(i - 1), interfaceC0980q);
                this.a.remove(numValueOf2);
            }
        }
    }

    public C0896f(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                C(i, (InterfaceC0980q) list.get(i));
            }
        }
    }
}
