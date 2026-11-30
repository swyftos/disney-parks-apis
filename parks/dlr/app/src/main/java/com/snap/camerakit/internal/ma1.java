package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ma1 extends e13 {
    public Iterator a;
    public volatile boolean b;
    public boolean c;

    public ma1(Iterator it) {
        this.a = it;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        return 1;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b = true;
    }

    public abstract void c();

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.a = null;
    }

    public abstract void d(long j);

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        Iterator it = this.a;
        if (it == null) {
            return true;
        }
        if (!this.c || it.hasNext()) {
            return false;
        }
        this.a = null;
        return true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        Iterator it = this.a;
        if (it == null) {
            return null;
        }
        if (!this.c) {
            this.c = true;
        } else if (!it.hasNext()) {
            return null;
        }
        Object next = this.a.next();
        Objects.requireNonNull(next, "Iterator.next() returned a null value");
        return next;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j) && vl3.b(this, j) == 0) {
            if (j == LongCompanionObject.MAX_VALUE) {
                c();
            } else {
                d(j);
            }
        }
    }
}
