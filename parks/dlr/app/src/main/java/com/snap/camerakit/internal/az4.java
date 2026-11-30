package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class az4 extends ec2 implements hc {
    public final /* synthetic */ ImageProcessor b;
    public final /* synthetic */ ImageProcessor.Input c;
    public final /* synthetic */ Set d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az4(ImageProcessor imageProcessor, ImageProcessor.Input input, Set set) {
        super(0);
        this.b = imageProcessor;
        this.c = input;
        this.d = set;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return ki1.b(this.b.connectInput(this.c, this.d));
    }
}
