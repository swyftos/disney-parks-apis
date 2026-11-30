package com.google.android.play.integrity.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class t extends p implements Set {
    private transient s b;

    t() {
    }

    public static t j() {
        return v.f;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            ((t) obj).k();
            if (obj.hashCode() != 0) {
                return false;
            }
        }
        if (obj == this) {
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

    public final s h() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar;
        }
        s sVarI = i();
        this.b = sVarI;
        return sVarI;
    }

    abstract s i();

    abstract boolean k();
}
