package com.snap.camerakit.internal;

import com.looksery.sdk.DeviceClass;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wq1 implements mo2 {
    public final /* synthetic */ gb2 a;

    public wq1(gb2 gb2Var) {
        this.a = gb2Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        DeviceClass deviceClass = (DeviceClass) obj;
        vc0.j(deviceClass, "deviceClass");
        gb2 gb2Var = this.a;
        gb2Var.d.a(gb2Var.b(new ug1(deviceClass)));
    }
}
