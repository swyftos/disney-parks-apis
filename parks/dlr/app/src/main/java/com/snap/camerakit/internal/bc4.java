package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bc4 extends xi4 {
    public final ArrayList a;
    public final AtomicInteger b;
    public final int c;

    public bc4(ArrayList arrayList, AtomicInteger atomicInteger) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("empty list");
        }
        this.a = arrayList;
        this.b = (AtomicInteger) gt0.a(atomicInteger, "index");
        Iterator it = arrayList.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((xi4) it.next()).hashCode();
        }
        this.c = iHashCode;
    }

    @Override // com.snap.camerakit.internal.xi4
    public final wv3 a(ab3 ab3Var) {
        return ((xi4) this.a.get((this.b.getAndIncrement() & IntCompanionObject.MAX_VALUE) % this.a.size())).a(ab3Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bc4)) {
            return false;
        }
        bc4 bc4Var = (bc4) obj;
        if (bc4Var == this) {
            return true;
        }
        return this.c == bc4Var.c && this.b == bc4Var.b && this.a.size() == bc4Var.a.size() && new HashSet(this.a).containsAll(bc4Var.a);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return new lx0(bc4.class.getSimpleName()).a(this.a, "subchannelPickers").toString();
    }
}
