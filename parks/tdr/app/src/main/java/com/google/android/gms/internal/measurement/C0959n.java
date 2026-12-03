package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0959n implements InterfaceC0980q, InterfaceC0952m {
    final Map a = new HashMap();

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final String a() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Double b() {
        return Double.valueOf(Double.NaN);
    }

    public final List c() {
        return new ArrayList(this.a.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q d() {
        C0959n c0959n = new C0959n();
        for (Map.Entry entry : this.a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC0952m) {
                c0959n.a.put((String) entry.getKey(), (InterfaceC0980q) entry.getValue());
            } else {
                c0959n.a.put((String) entry.getKey(), ((InterfaceC0980q) entry.getValue()).d());
            }
        }
        return c0959n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0959n) {
            return this.a.equals(((C0959n) obj).a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final boolean g(String str) {
        return this.a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final void i(String str, InterfaceC0980q interfaceC0980q) {
        Map map = this.a;
        if (interfaceC0980q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC0980q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public InterfaceC0980q j(String str, C1 c1, List list) {
        return "toString".equals(str) ? new C1007u(toString()) : C0936k.a(this, new C1007u(str), c1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final InterfaceC0980q k(String str) {
        return this.a.containsKey(str) ? (InterfaceC0980q) this.a.get(str) : InterfaceC0980q.N;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Iterator n() {
        return C0936k.b(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.a.isEmpty()) {
            for (String str : this.a.keySet()) {
                sb.append(String.format("%s: %s,", str, this.a.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
