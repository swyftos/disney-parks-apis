package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nj extends ah5 {
    public final au b;

    public nj(au auVar) {
        this.b = auVar;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        au auVar = this.b;
        auVar.getClass();
        try {
            auVar.f.getClass();
            ArrayList arrayList = new ArrayList();
            synchronized (auVar) {
                try {
                    Collection collection = auVar.j;
                    if (collection == null) {
                        return;
                    }
                    auVar.j = arrayList;
                    jz0 jz0Var = auVar.b;
                    yf3 yf3Var = auVar.c;
                    if (auVar.a.get() == 0 && auVar.a.compareAndSet(0, 1)) {
                        auVar.b.a(collection);
                        if (auVar.a.addAndGet(-1) == 0) {
                            return;
                        }
                    } else {
                        yf3Var.offer(collection);
                        if (auVar.a.getAndIncrement() != 0) {
                            return;
                        }
                    }
                    a00.a(yf3Var, jz0Var, auVar, auVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            auVar.c();
            auVar.b.a(th2);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        au auVar = this.b;
        auVar.c();
        auVar.b.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        this.b.a();
    }
}
