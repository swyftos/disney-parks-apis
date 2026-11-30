package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aj5 extends ec2 implements hc {
    public final /* synthetic */ ImageProcessor b;
    public final /* synthetic */ ImageProcessor.c c;
    public final /* synthetic */ Set d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj5(ImageProcessor imageProcessor, ImageProcessor.c cVar, Set set) {
        super(0);
        this.b = imageProcessor;
        this.c = cVar;
        this.d = set;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectOutput(this.c, this.d));
    }
}
