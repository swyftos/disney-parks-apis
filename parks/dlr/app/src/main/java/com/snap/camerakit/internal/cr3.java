package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cr3 extends p30 {
    public final lw2 a;
    public Object b;
    public boolean c = false;

    public cr3(lw2 lw2Var) {
        this.a = lw2Var;
    }

    @Override // com.snap.camerakit.internal.p30
    public final void b(jg1 jg1Var) {
    }

    @Override // com.snap.camerakit.internal.p30
    public final void c(lg2 lg2Var, jg1 jg1Var) {
        if (!lg2Var.f()) {
            lw2 lw2Var = this.a;
            if (je0.f.e(lw2Var, null, new rs5(new rv3(lg2Var, jg1Var)))) {
                je0.d(lw2Var);
                return;
            }
            return;
        }
        if (!this.c) {
            lw2 lw2Var2 = this.a;
            if (je0.f.e(lw2Var2, null, new rs5(new rv3(lg2.n.e("No value received for unary call"), jg1Var)))) {
                je0.d(lw2Var2);
            }
        }
        lw2 lw2Var3 = this.a;
        Object obj = this.b;
        if (obj == null) {
            obj = je0.g;
        }
        if (je0.f.e(lw2Var3, null, obj)) {
            je0.d(lw2Var3);
        }
    }

    @Override // com.snap.camerakit.internal.p30
    public final void d(Object obj) {
        if (this.c) {
            throw lg2.n.e("More than one value received for unary call").d();
        }
        this.b = obj;
        this.c = true;
    }
}
