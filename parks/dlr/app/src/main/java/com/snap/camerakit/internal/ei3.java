package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ei3 implements Iterator {
    public Map.Entry a;
    public final /* synthetic */ Iterator b;
    public final /* synthetic */ wr3 c;

    public ei3(wr3 wr3Var, Iterator it) {
        this.c = wr3Var;
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.b.next();
        this.a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        gt0.f("no calls to next() since the last call to remove()", this.a != null);
        Collection collection = (Collection) this.a.getValue();
        this.b.remove();
        this.c.b.e -= collection.size();
        collection.clear();
        this.a = null;
    }
}
