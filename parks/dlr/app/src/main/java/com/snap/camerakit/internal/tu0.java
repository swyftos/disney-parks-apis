package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tu0 extends ec2 implements hx {
    public final /* synthetic */ fk0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu0(fk0 fk0Var) {
        super(1);
        this.b = fk0Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        View view = (View) obj;
        fk0 fk0Var = this.b;
        vc0.d(view);
        return new d7(fk0Var, view);
    }
}
