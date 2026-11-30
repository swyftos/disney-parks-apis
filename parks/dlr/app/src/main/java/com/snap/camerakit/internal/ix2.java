package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ix2 implements Iterator {
    public final Iterator a;
    public Collection b;
    public final /* synthetic */ b73 c;

    public ix2(b73 b73Var) {
        this.c = b73Var;
        this.a = b73Var.c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.a.next();
        this.b = (Collection) entry.getValue();
        return this.c.b(entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        gt0.f("no calls to next() since the last call to remove()", this.b != null);
        this.a.remove();
        this.c.d.e -= this.b.size();
        this.b.clear();
        this.b = null;
    }
}
