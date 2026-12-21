package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class J extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient C f28795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f28796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f28797e;

    J(C c10, Object[] objArr, int i10, int i11) {
        this.f28795c = c10;
        this.f28796d = objArr;
        this.f28797e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    final int a(Object[] objArr, int i10) {
        return h().a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f28795c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    /* JADX INFO: renamed from: i */
    public final O iterator() {
        return h().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return h().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.D
    final AbstractC3091z n() {
        return new I(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f28797e;
    }
}
