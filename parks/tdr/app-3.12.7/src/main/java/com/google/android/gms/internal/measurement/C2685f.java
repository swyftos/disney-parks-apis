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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2685f implements Iterable, InterfaceC2769q, InterfaceC2741m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SortedMap f27408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f27409b;

    public C2685f() {
        this.f27408a = new TreeMap();
        this.f27409b = new TreeMap();
    }

    public final void B(int i10) {
        int iIntValue = ((Integer) this.f27408a.lastKey()).intValue();
        if (i10 > iIntValue || i10 < 0) {
            return;
        }
        this.f27408a.remove(Integer.valueOf(i10));
        if (i10 == iIntValue) {
            SortedMap sortedMap = this.f27408a;
            int i11 = i10 - 1;
            Integer numValueOf = Integer.valueOf(i11);
            if (sortedMap.containsKey(numValueOf) || i11 < 0) {
                return;
            }
            this.f27408a.put(numValueOf, InterfaceC2769q.f27557N);
            return;
        }
        while (true) {
            i10++;
            if (i10 > ((Integer) this.f27408a.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.f27408a;
            Integer numValueOf2 = Integer.valueOf(i10);
            InterfaceC2769q interfaceC2769q = (InterfaceC2769q) sortedMap2.get(numValueOf2);
            if (interfaceC2769q != null) {
                this.f27408a.put(Integer.valueOf(i10 - 1), interfaceC2769q);
                this.f27408a.remove(numValueOf2);
            }
        }
    }

    @RequiresNonNull({"elements"})
    public final void C(int i10, InterfaceC2769q interfaceC2769q) {
        if (i10 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i10);
        }
        if (interfaceC2769q == null) {
            this.f27408a.remove(Integer.valueOf(i10));
        } else {
            this.f27408a.put(Integer.valueOf(i10), interfaceC2769q);
        }
    }

    public final boolean D(int i10) {
        if (i10 >= 0 && i10 <= ((Integer) this.f27408a.lastKey()).intValue()) {
            return this.f27408a.containsKey(Integer.valueOf(i10));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        return u(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        if (this.f27408a.size() == 1) {
            return t(0).b();
        }
        return this.f27408a.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        C2685f c2685f = new C2685f();
        for (Map.Entry entry : this.f27408a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC2741m) {
                c2685f.f27408a.put((Integer) entry.getKey(), (InterfaceC2769q) entry.getValue());
            } else {
                c2685f.f27408a.put((Integer) entry.getKey(), ((InterfaceC2769q) entry.getValue()).d());
            }
        }
        return c2685f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2685f)) {
            return false;
        }
        C2685f c2685f = (C2685f) obj;
        if (s() != c2685f.s()) {
            return false;
        }
        if (this.f27408a.isEmpty()) {
            return c2685f.f27408a.isEmpty();
        }
        for (int iIntValue = ((Integer) this.f27408a.firstKey()).intValue(); iIntValue <= ((Integer) this.f27408a.lastKey()).intValue(); iIntValue++) {
            if (!t(iIntValue).equals(c2685f.t(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final boolean g(String str) {
        return "length".equals(str) || this.f27409b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.f27408a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final void i(String str, InterfaceC2769q interfaceC2769q) {
        Map map = this.f27409b;
        if (interfaceC2769q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC2769q);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2677e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? D.a(str, this, c10, list) : C2725k.a(this, new C2796u(str), c10, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final InterfaceC2769q k(String str) {
        InterfaceC2769q interfaceC2769q;
        if ("length".equals(str)) {
            return new C2709i(Double.valueOf(s()));
        }
        return (!g(str) || (interfaceC2769q = (InterfaceC2769q) this.f27409b.get(str)) == null) ? InterfaceC2769q.f27557N : interfaceC2769q;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return new C2669d(this, this.f27408a.keySet().iterator(), this.f27409b.keySet().iterator());
    }

    public final int r() {
        return this.f27408a.size();
    }

    public final int s() {
        if (this.f27408a.isEmpty()) {
            return 0;
        }
        return ((Integer) this.f27408a.lastKey()).intValue() + 1;
    }

    public final InterfaceC2769q t(int i10) {
        InterfaceC2769q interfaceC2769q;
        if (i10 < s()) {
            return (!D(i10) || (interfaceC2769q = (InterfaceC2769q) this.f27408a.get(Integer.valueOf(i10))) == null) ? InterfaceC2769q.f27557N : interfaceC2769q;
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
        StringBuilder sb2 = new StringBuilder();
        if (!this.f27408a.isEmpty()) {
            for (int i10 = 0; i10 < s(); i10++) {
                InterfaceC2769q interfaceC2769qT = t(i10);
                sb2.append(str);
                if (!(interfaceC2769qT instanceof C2803v) && !(interfaceC2769qT instanceof C2755o)) {
                    sb2.append(interfaceC2769qT.a());
                }
            }
            sb2.delete(0, str.length());
        }
        return sb2.toString();
    }

    public final Iterator v() {
        return this.f27408a.keySet().iterator();
    }

    public final List w() {
        ArrayList arrayList = new ArrayList(s());
        for (int i10 = 0; i10 < s(); i10++) {
            arrayList.add(t(i10));
        }
        return arrayList;
    }

    public final void x() {
        this.f27408a.clear();
    }

    public final void y(int i10, InterfaceC2769q interfaceC2769q) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i10);
        }
        if (i10 >= s()) {
            C(i10, interfaceC2769q);
            return;
        }
        for (int iIntValue = ((Integer) this.f27408a.lastKey()).intValue(); iIntValue >= i10; iIntValue--) {
            SortedMap sortedMap = this.f27408a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            InterfaceC2769q interfaceC2769q2 = (InterfaceC2769q) sortedMap.get(numValueOf);
            if (interfaceC2769q2 != null) {
                C(iIntValue + 1, interfaceC2769q2);
                this.f27408a.remove(numValueOf);
            }
        }
        C(i10, interfaceC2769q);
    }

    public C2685f(List list) {
        this();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                C(i10, (InterfaceC2769q) list.get(i10));
            }
        }
    }
}
