package com.google.android.gms.internal.play_billing;

import java.util.Set;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D extends AbstractC1287w implements Set {
    private transient AbstractC1302z b;

    D() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1287w
    public AbstractC1302z h() {
        AbstractC1302z abstractC1302z = this.b;
        if (abstractC1302z != null) {
            return abstractC1302z;
        }
        AbstractC1302z abstractC1302zN = n();
        this.b = abstractC1302zN;
        return abstractC1302zN;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return N.a(this);
    }

    AbstractC1302z n() {
        Object[] array = toArray();
        int i = AbstractC1302z.c;
        return AbstractC1302z.r(array, array.length);
    }
}
