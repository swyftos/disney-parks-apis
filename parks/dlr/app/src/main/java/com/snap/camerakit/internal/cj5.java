package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class cj5 implements Iterator {
    public final Iterator a;
    public final Collection b;
    public final /* synthetic */ z26 c;

    public cj5(z26 z26Var) {
        this.c = z26Var;
        Collection collection = z26Var.b;
        this.b = collection;
        this.a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        this.c.d();
        if (this.c.b == this.b) {
            return this.a.hasNext();
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.c.d();
        if (this.c.b == this.b) {
            return this.a.next();
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
        z26 z26Var = this.c;
        z26Var.e.e--;
        z26Var.e();
    }

    public cj5(z26 z26Var, ListIterator listIterator) {
        this.c = z26Var;
        this.b = z26Var.b;
        this.a = listIterator;
    }
}
