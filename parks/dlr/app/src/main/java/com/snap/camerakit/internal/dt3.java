package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dt3 extends v21 implements ku3 {
    public final ku3 h;
    public final mx3[] i;
    public final AtomicInteger j = new AtomicInteger();
    public int k;
    public long l;

    public dt3(mx3[] mx3VarArr, ku3 ku3Var) {
        this.h = ku3Var;
        this.i = mx3VarArr;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.l++;
        this.h.a(obj);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.h.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.j.getAndIncrement() == 0) {
            mx3[] mx3VarArr = this.i;
            int length = mx3VarArr.length;
            int i = this.k;
            while (i != length) {
                mx3 mx3Var = mx3VarArr[i];
                if (mx3Var == null) {
                    this.h.a((Throwable) new NullPointerException("A Publisher entry is null"));
                    return;
                }
                long j = this.l;
                if (j != 0) {
                    this.l = 0L;
                    c(j);
                }
                mx3Var.b(this);
                i++;
                this.k = i;
                if (this.j.decrementAndGet() == 0) {
                    return;
                }
            }
            this.h.a();
        }
    }
}
