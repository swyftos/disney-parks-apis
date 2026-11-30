package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class or0 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ lb1 d;

    public or0(lb1 lb1Var) {
        this.d = lb1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a + 1 >= this.d.b.size()) {
            if (this.d.c.isEmpty()) {
                return false;
            }
            if (this.c == null) {
                this.c = this.d.c.entrySet().iterator();
            }
            if (!this.c.hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        if (i < this.d.b.size()) {
            return (Map.Entry) this.d.b.get(this.a);
        }
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return (Map.Entry) this.c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        lb1 lb1Var = this.d;
        int i = lb1.g;
        lb1Var.d();
        if (this.a >= this.d.b.size()) {
            if (this.c == null) {
                this.c = this.d.c.entrySet().iterator();
            }
            this.c.remove();
            return;
        }
        lb1 lb1Var2 = this.d;
        int i2 = this.a;
        this.a = i2 - 1;
        lb1Var2.d();
        Object obj = ((bh0) lb1Var2.b.remove(i2)).b;
        if (lb1Var2.c.isEmpty()) {
            return;
        }
        Iterator it = lb1Var2.h().entrySet().iterator();
        lb1Var2.b.add(new bh0(lb1Var2, (Map.Entry) it.next()));
        it.remove();
    }
}
