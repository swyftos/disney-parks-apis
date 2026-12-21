package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2717j implements InterfaceC2769q, InterfaceC2741m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f27479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map f27480b = new HashMap();

    public AbstractC2717j(String str) {
        this.f27479a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        return this.f27479a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        return Double.valueOf(Double.NaN);
    }

    public abstract InterfaceC2769q c(C1 c10, List list);

    public final String e() {
        return this.f27479a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2717j)) {
            return false;
        }
        AbstractC2717j abstractC2717j = (AbstractC2717j) obj;
        String str = this.f27479a;
        if (str != null) {
            return str.equals(abstractC2717j.f27479a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final boolean g(String str) {
        return this.f27480b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        String str = this.f27479a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final void i(String str, InterfaceC2769q interfaceC2769q) {
        Map map = this.f27480b;
        if (interfaceC2769q == null) {
            map.remove(str);
        } else {
            map.put(str, interfaceC2769q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        return "toString".equals(str) ? new C2796u(this.f27479a) : C2725k.a(this, new C2796u(str), c10, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2741m
    public final InterfaceC2769q k(String str) {
        return this.f27480b.containsKey(str) ? (InterfaceC2769q) this.f27480b.get(str) : InterfaceC2769q.f27557N;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return C2725k.b(this.f27480b);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public InterfaceC2769q d() {
        return this;
    }
}
