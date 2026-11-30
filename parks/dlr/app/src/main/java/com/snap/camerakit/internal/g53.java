package com.snap.camerakit.internal;

import com.looksery.sdk.DeviceMotionTracker;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g53 extends ec2 implements hc {
    public final /* synthetic */ af1 b;
    public final /* synthetic */ vv0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g53(af1 af1Var, vv0 vv0Var) {
        super(0);
        this.b = af1Var;
        this.c = vv0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        DeviceMotionTracker deviceMotionTracker = (DeviceMotionTracker) this.b.a;
        if (deviceMotionTracker != null) {
            return deviceMotionTracker;
        }
        DeviceMotionTracker deviceMotionTrackerA = this.c.a();
        this.b.a = deviceMotionTrackerA;
        return deviceMotionTrackerA;
    }
}
