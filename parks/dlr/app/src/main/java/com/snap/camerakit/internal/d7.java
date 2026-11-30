package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d7 implements fk0 {
    public final fk0 a;
    public final View b;

    public d7(fk0 fk0Var, View view) {
        vc0.j(fk0Var, "touchView");
        vc0.j(view, "viewToDispatchTo");
        this.a = fk0Var;
        this.b = view;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        ha0 ha0Var = (ha0) obj;
        vc0.j(ha0Var, "model");
        if (ha0Var instanceof mp) {
            this.a.accept(ha0Var);
        } else if (ha0Var instanceof b00) {
            this.a.accept(new b00(new ha6(((b00) ha0Var).a, this)));
        }
    }
}
