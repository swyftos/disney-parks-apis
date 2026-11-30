package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.view.ViewStub;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cr5 extends ec2 implements hx {
    public static final cr5 b = new cr5();

    public cr5() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ViewStub viewStub = (ViewStub) obj;
        vc0.j(viewStub, "$this$attachToViewGroup");
        viewStub.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return u92.a;
    }
}
