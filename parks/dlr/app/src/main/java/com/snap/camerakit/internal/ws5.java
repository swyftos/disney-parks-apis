package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ws5 implements pq2 {
    public final /* synthetic */ ImageProcessor.c a;
    public final /* synthetic */ Set b;

    public ws5(ImageProcessor.c cVar, Set set) {
        this.a = cVar;
        this.b = set;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ImageProcessor imageProcessor = (ImageProcessor) obj;
        vc0.j(imageProcessor, "processor");
        return k93.a(new aj5(imageProcessor, this.a, this.b), null);
    }
}
