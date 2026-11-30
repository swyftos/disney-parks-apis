package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gb implements p1 {
    public final p1 a;
    public final /* synthetic */ sl b;

    public gb(sl slVar, p1 p1Var) {
        this.b = slVar;
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.p1
    public final void a(Throwable th) {
        Object objA;
        sl slVar = this.b;
        pq2 pq2Var = slVar.b;
        if (pq2Var != null) {
            try {
                objA = pq2Var.a(th);
            } catch (Throwable th2) {
                lc4.a(th2);
                this.a.a(new xx2(Arrays.asList(th, th2)));
                return;
            }
        } else {
            objA = slVar.c;
        }
        if (objA != null) {
            this.a.b(objA);
            return;
        }
        NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
        nullPointerException.initCause(th);
        this.a.a(nullPointerException);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void b(Object obj) {
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.p1
    public final void c(gc0 gc0Var) {
        this.a.c(gc0Var);
    }
}
