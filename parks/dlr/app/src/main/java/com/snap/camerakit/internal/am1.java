package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class am1 {
    public static final am1 b = new am1(new IdentityHashMap());
    public static final /* synthetic */ boolean c = true;
    public final IdentityHashMap a;

    public am1(IdentityHashMap identityHashMap) {
        if (!c && identityHashMap == null) {
            throw new AssertionError();
        }
        this.a = identityHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || am1.class != obj.getClass()) {
            return false;
        }
        am1 am1Var = (am1) obj;
        if (this.a.size() != am1Var.a.size()) {
            return false;
        }
        for (Map.Entry entry : this.a.entrySet()) {
            if (!am1Var.a.containsKey(entry.getKey()) || !ur3.a(entry.getValue(), am1Var.a.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            iHashCode += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return iHashCode;
    }

    public final String toString() {
        return this.a.toString();
    }
}
