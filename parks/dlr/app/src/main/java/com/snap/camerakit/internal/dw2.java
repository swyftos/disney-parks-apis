package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dw2 {
    public final boolean a;
    public final List b;
    public final Collection c;
    public final Collection d;
    public final int e;
    public final zh5 f;
    public final boolean g;
    public final boolean h;

    public dw2(List list, Collection collection, Collection collection2, zh5 zh5Var, boolean z, boolean z2, boolean z3, int i) {
        this.b = list;
        this.c = (Collection) gt0.a(collection, "drainedSubstreams");
        this.f = zh5Var;
        this.d = collection2;
        this.g = z;
        this.a = z2;
        this.h = z3;
        this.e = i;
        gt0.f("passThrough should imply buffer is null", !z2 || list == null);
        gt0.f("passThrough should imply winningSubstream != null", (z2 && zh5Var == null) ? false : true);
        gt0.f("passThrough should imply winningSubstream is drained", !z2 || (collection.size() == 1 && collection.contains(zh5Var)) || (collection.size() == 0 && zh5Var.b));
        gt0.f("cancelled should imply committed", (z && zh5Var == null) ? false : true);
    }

    public final dw2 a(zh5 zh5Var) {
        Collection collectionUnmodifiableCollection;
        gt0.f("hedging frozen", !this.h);
        gt0.f("already committed", this.f == null);
        if (this.d == null) {
            collectionUnmodifiableCollection = Collections.singleton(zh5Var);
        } else {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.add(zh5Var);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new dw2(this.b, this.c, collectionUnmodifiableCollection, this.f, this.g, this.a, this.h, this.e + 1);
    }

    public final dw2 b(zh5 zh5Var, zh5 zh5Var2) {
        ArrayList arrayList = new ArrayList(this.d);
        arrayList.remove(zh5Var);
        arrayList.add(zh5Var2);
        return new dw2(this.b, this.c, Collections.unmodifiableCollection(arrayList), this.f, this.g, this.a, this.h, this.e);
    }

    public final dw2 c(zh5 zh5Var) {
        ArrayList arrayList = new ArrayList(this.d);
        arrayList.remove(zh5Var);
        return new dw2(this.b, this.c, Collections.unmodifiableCollection(arrayList), this.f, this.g, this.a, this.h, this.e);
    }

    public final dw2 d(zh5 zh5Var) {
        zh5Var.b = true;
        if (!this.c.contains(zh5Var)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(this.c);
        arrayList.remove(zh5Var);
        return new dw2(this.b, Collections.unmodifiableCollection(arrayList), this.d, this.f, this.g, this.a, this.h, this.e);
    }

    public final dw2 e(zh5 zh5Var) {
        Collection collectionUnmodifiableCollection;
        gt0.f("Already passThrough", !this.a);
        if (zh5Var.b) {
            collectionUnmodifiableCollection = this.c;
        } else if (this.c.isEmpty()) {
            collectionUnmodifiableCollection = Collections.singletonList(zh5Var);
        } else {
            ArrayList arrayList = new ArrayList(this.c);
            arrayList.add(zh5Var);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        Collection collection = collectionUnmodifiableCollection;
        zh5 zh5Var2 = this.f;
        boolean z = zh5Var2 != null;
        List list = this.b;
        if (z) {
            gt0.f("Another RPC attempt has already committed", zh5Var2 == zh5Var);
            list = null;
        }
        return new dw2(list, collection, this.d, this.f, this.g, z, this.h, this.e);
    }
}
