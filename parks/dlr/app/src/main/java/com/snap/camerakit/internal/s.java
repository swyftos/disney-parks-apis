package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s implements pq2 {
    public final /* synthetic */ Consumer a;

    public s(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ImageProcessor imageProcessor = (ImageProcessor) obj;
        vc0.j(imageProcessor, "processor");
        return k93.a(new x26(imageProcessor, this.a), null);
    }
}
