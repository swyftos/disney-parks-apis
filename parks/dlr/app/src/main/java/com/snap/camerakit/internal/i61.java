package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class i61 extends ig1 {
    public Object[] a;
    public int b;
    public boolean c;

    public i61(int i) {
        qr3.a(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    public final i61 c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() + this.b;
            Object[] objArr = this.a;
            if (objArr.length < size) {
                this.a = Arrays.copyOf(objArr, ig1.a(objArr.length, size));
                this.c = false;
            } else if (this.c) {
                this.a = (Object[]) objArr.clone();
                this.c = false;
            }
            if (collection instanceof lq1) {
                this.b = ((lq1) collection).a(this.b, this.a);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        return this;
    }

    public final void d(Object obj) {
        obj.getClass();
        int i = this.b + 1;
        Object[] objArr = this.a;
        if (objArr.length < i) {
            this.a = Arrays.copyOf(objArr, ig1.a(objArr.length, i));
            this.c = false;
        } else if (this.c) {
            this.a = (Object[]) objArr.clone();
            this.c = false;
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        objArr2[i2] = obj;
    }

    public void e(Object obj) {
        d(obj);
    }
}
