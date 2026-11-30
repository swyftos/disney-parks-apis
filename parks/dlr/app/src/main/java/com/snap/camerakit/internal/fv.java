package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fv extends xz0 {
    public final bd4 a;
    public final AtomicReference b = new AtomicReference();

    public fv(bd4 bd4Var) {
        this.a = bd4Var;
    }

    @Override // com.snap.camerakit.internal.xz0
    public final void C0() {
        pk pkVar = (pk) this.b.get();
        if (pkVar == null || !pkVar.o()) {
            return;
        }
        a0.d1.a(this.b, pkVar, (Object) null);
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        pk pkVar;
        la[] laVarArr;
        la[] laVarArr2;
        while (true) {
            pkVar = (pk) this.b.get();
            if (pkVar != null) {
                break;
            }
            pk pkVar2 = new pk(this.b);
            if (a0.d1.a(this.b, pkVar, pkVar2)) {
                pkVar = pkVar2;
                break;
            }
        }
        la laVar = new la(ik3Var, pkVar);
        ik3Var.c(laVar);
        do {
            laVarArr = (la[]) pkVar.get();
            if (laVarArr == pk.f) {
                Throwable th = pkVar.d;
                if (th != null) {
                    ik3Var.a(th);
                    return;
                } else {
                    ik3Var.a();
                    return;
                }
            }
            int length = laVarArr.length;
            laVarArr2 = new la[length + 1];
            System.arraycopy(laVarArr, 0, laVarArr2, 0, length);
            laVarArr2[length] = laVar;
        } while (!a0.d1.a(pkVar, laVarArr, laVarArr2));
        if (laVar.o()) {
            pkVar.b(laVar);
        }
    }

    @Override // com.snap.camerakit.internal.xz0
    public final void y0(mo2 mo2Var) {
        pk pkVar;
        while (true) {
            pkVar = (pk) this.b.get();
            if (pkVar != null && !pkVar.o()) {
                break;
            }
            pk pkVar2 = new pk(this.b);
            if (a0.d1.a(this.b, pkVar, pkVar2)) {
                pkVar = pkVar2;
                break;
            }
        }
        boolean z = false;
        if (!pkVar.a.get() && pkVar.a.compareAndSet(false, true)) {
            z = true;
        }
        try {
            mo2Var.accept(pkVar);
            if (z) {
                this.a.d(pkVar);
            }
        } catch (Throwable th) {
            lc4.a(th);
            throw z14.b(th);
        }
    }
}
