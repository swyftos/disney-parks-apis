package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2748n implements InterfaceC2769q, InterfaceC2741m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f27531a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        return Double.valueOf(Double.NaN);
    }

    public final List c() {
        return new ArrayList(this.f27531a.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        C2748n c2748n = new C2748n();
        for (Map.Entry entry : this.f27531a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC2741m) {
                c2748n.f27531a.put((String) entry.getKey(), (InterfaceC2769q) entry.getValue());
            } else {
                c2748n.f27531a.put((String) entry.getKey(), ((InterfaceC2769q) entry.getValue()).d());
            }
        }
        return c2748n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2748n) {
            return this.f27531a.equals(((C2748n) obj).f27531a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final boolean g(String str) {
        return this.f27531a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.f27531a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final void i(String str, InterfaceC2769q interfaceC2769q) {
        Map map = this.f27531a;
        if (interfaceC2769q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC2769q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public InterfaceC2769q j(String str, C1 c10, List list) {
        return "toString".equals(str) ? new C2796u(toString()) : C2725k.a(this, new C2796u(str), c10, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final InterfaceC2769q k(String str) {
        return this.f27531a.containsKey(str) ? (InterfaceC2769q) this.f27531a.get(str) : InterfaceC2769q.f27557N;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return C2725k.b(this.f27531a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        if (!this.f27531a.isEmpty()) {
            for (String str : this.f27531a.keySet()) {
                sb2.append(String.format("%s: %s,", str, this.f27531a.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }
}
