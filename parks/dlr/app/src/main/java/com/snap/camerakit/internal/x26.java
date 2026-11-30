package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x26 extends ec2 implements hc {
    public final /* synthetic */ ImageProcessor b;
    public final /* synthetic */ Consumer c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x26(ImageProcessor imageProcessor, Consumer consumer) {
        super(0);
        this.b = imageProcessor;
        this.c = consumer;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.observeRequiredCapabilities(this.c));
    }
}
