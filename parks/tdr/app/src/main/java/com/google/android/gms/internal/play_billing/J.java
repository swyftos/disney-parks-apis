package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class J extends D {
    private final transient C c;
    private final transient Object[] d;
    private final transient int e;

    J(C c, Object[] objArr, int i, int i2) {
        this.c = c;
        this.d = objArr;
        this.e = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    final int a(Object[] objArr, int i) {
        return h().a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    /* JADX INFO: renamed from: i */
    public final O iterator() {
        return h().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return h().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.D
    final AbstractC1302z n() {
        return new I(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.e;
    }
}
