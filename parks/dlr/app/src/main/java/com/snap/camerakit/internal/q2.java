package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q2 extends ec2 implements hx {
    public final /* synthetic */ int b;
    public final /* synthetic */ float[] c;
    public final /* synthetic */ float[] d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(int i, float[] fArr, float[] fArr2, int i2) {
        super(1);
        this.b = i;
        this.c = fArr;
        this.d = fArr2;
        this.e = i2;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$post");
        int i = this.b;
        float[] fArr = this.c;
        float f = -1;
        float f2 = fArr[0] * f;
        float f3 = fArr[1] * f;
        float[] fArr2 = this.d;
        lSCoreManagerWrapper.processPanGesture(i, f2, f3, fArr2[0], fArr2[1], this.e);
        return u92.a;
    }
}
