package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.view.ViewStub;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d16 extends ec2 implements hx {
    public static final d16 b = new d16();

    public d16() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ViewStub viewStub = (ViewStub) obj;
        vc0.j(viewStub, "$this$null");
        viewStub.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return u92.a;
    }
}
