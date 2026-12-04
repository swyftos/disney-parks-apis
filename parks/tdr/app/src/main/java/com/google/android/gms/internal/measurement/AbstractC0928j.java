package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0928j implements InterfaceC0980q, InterfaceC0952m {
    protected final String a;
    protected final Map b = new HashMap();

    public AbstractC0928j(String str) {
        this.a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Double b() {
        return Double.valueOf(Double.NaN);
    }

    public abstract InterfaceC0980q c(C1 c1, List list);

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0928j)) {
            return false;
        }
        AbstractC0928j abstractC0928j = (AbstractC0928j) obj;
        String str = this.a;
        if (str != null) {
            return str.equals(abstractC0928j.a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final boolean g(String str) {
        return this.b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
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

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q j(String str, C1 c1, List list) {
        return "toString".equals(str) ? new C1007u(this.a) : C0936k.a(this, new C1007u(str), c1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0952m
    public final InterfaceC0980q k(String str) {
        return this.b.containsKey(str) ? (InterfaceC0980q) this.b.get(str) : InterfaceC0980q.N;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Iterator n() {
        return C0936k.b(this.b);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public InterfaceC0980q d() {
        return this;
    }
}
