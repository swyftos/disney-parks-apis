package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f63 extends ec2 implements hx {
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float[] d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f63(int i, float f, float[] fArr) {
        super(1);
        this.b = i;
        this.c = f;
        this.d = fArr;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$post");
        int i = this.b;
        float f = this.c;
        float[] fArr = this.d;
        lSCoreManagerWrapper.processRotateGesture(i, f, fArr[0], fArr[1]);
        return u92.a;
    }
}
