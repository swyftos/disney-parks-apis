package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c implements tk0, Cloneable {
    public static final c c = new c();
    public final List a;
    public final List b;

    public c() {
        List list = Collections.EMPTY_LIST;
        this.a = list;
        this.b = list;
    }

    @Override // com.snap.camerakit.internal.tk0
    public final va0 a(rk4 rk4Var, np5 np5Var) {
        Class cls = np5Var.a;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = !Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0 && (cls.isAnonymousClass() || cls.isLocalClass());
        if (!z3) {
            Iterator it = this.a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            z2 = false;
        }
        if (z3) {
            z = true;
        } else {
            Iterator it2 = this.b.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw new ClassCastException();
            }
        }
        if (z2 || z) {
            return new ac6(this, z, z2, rk4Var, np5Var);
        }
        return null;
    }

    public final Object clone() {
        try {
            return (c) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
