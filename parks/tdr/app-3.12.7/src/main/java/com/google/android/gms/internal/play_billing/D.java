package com.google.android.gms.internal.play_billing;

import java.util.Set;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D extends AbstractC3076w implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient AbstractC3091z f28776b;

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

    @Override // com.google.android.gms.internal.play_billing.AbstractC3076w
    public AbstractC3091z h() {
        AbstractC3091z abstractC3091z = this.f28776b;
        if (abstractC3091z != null) {
            return abstractC3091z;
        }
        AbstractC3091z abstractC3091zN = n();
        this.f28776b = abstractC3091zN;
        return abstractC3091zN;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return N.a(this);
    }

    AbstractC3091z n() {
        Object[] array = toArray();
        int i10 = AbstractC3091z.f29289c;
        return AbstractC3091z.r(array, array.length);
    }
}
