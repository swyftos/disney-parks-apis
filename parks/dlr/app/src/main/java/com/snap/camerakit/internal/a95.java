package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a95 implements pq2 {
    public final /* synthetic */ ImageProcessor.Input a;
    public final /* synthetic */ Set b;

    public a95(ImageProcessor.Input input, Set set) {
        this.a = input;
        this.b = set;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ImageProcessor imageProcessor = (ImageProcessor) obj;
        vc0.j(imageProcessor, "processor");
        return k93.a(new az4(imageProcessor, this.a, this.b), null);
    }
}
