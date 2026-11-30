package com.snap.camerakit.internal;

import com.looksery.sdk.DeviceClass;
import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ug1 extends ec2 implements hx {
    public final /* synthetic */ DeviceClass b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug1(DeviceClass deviceClass) {
        super(1);
        this.b = deviceClass;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        lSCoreManagerWrapper.setDeviceClass(this.b);
        return u92.a;
    }
}
