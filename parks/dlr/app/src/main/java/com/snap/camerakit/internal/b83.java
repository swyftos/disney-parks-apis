package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b83 implements Iterator, y12 {
    public final Iterator a;
    public int b = -1;
    public Object c;
    public final /* synthetic */ cj3 d;

    public b83(cj3 cj3Var) {
        this.d = cj3Var;
        this.a = cj3Var.a.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b == -1) {
            while (true) {
                if (!this.a.hasNext()) {
                    this.b = 0;
                    break;
                }
                Object next = this.a.next();
                this.d.getClass();
                boolean zBooleanValue = ((Boolean) vf3.b.a(next)).booleanValue();
                this.d.getClass();
                if (zBooleanValue) {
                    this.c = next;
                    this.b = 1;
                    break;
                }
            }
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b == -1) {
            while (true) {
                if (!this.a.hasNext()) {
                    this.b = 0;
                    break;
                }
                Object next = this.a.next();
                this.d.getClass();
                boolean zBooleanValue = ((Boolean) vf3.b.a(next)).booleanValue();
                this.d.getClass();
                if (zBooleanValue) {
                    this.c = next;
                    this.b = 1;
                    break;
                }
            }
        }
        if (this.b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.c;
        this.c = null;
        this.b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
