package com.google.android.play.integrity.internal;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class t extends p implements Set {
    private transient s b;

    t() {
    }

    public static t h() {
        return v.f;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            ((t) obj).i();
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

    public final s f() {
        s sVar = this.b;
        if (sVar != null) {
            return sVar;
        }
        s sVarG = g();
        this.b = sVarG;
        return sVarG;
    }

    abstract s g();

    abstract boolean i();
}
