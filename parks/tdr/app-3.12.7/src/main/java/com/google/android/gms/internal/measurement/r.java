package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class r implements InterfaceC2769q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f27594b;

    public r(String str, List list) {
        this.f27593a = str;
        ArrayList arrayList = new ArrayList();
        this.f27594b = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final String c() {
        return this.f27593a;
    }

    public final ArrayList e() {
        return this.f27594b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        String str = this.f27593a;
        if (str == null ? rVar.f27593a == null : str.equals(rVar.f27593a)) {
            return this.f27594b.equals(rVar.f27594b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final int hashCode() {
        String str = this.f27593a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f27594b.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        return this;
    }
}
