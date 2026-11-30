package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.Session;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t85 implements Session.Processor {
    public static final t85 a = new t85();

    public final Closeable connectInput(com.snap.camerakit.a.a aVar) {
        vc0.j(aVar, "input");
        return ki1.a;
    }

    public final Closeable connectOutput(ImageProcessor.c cVar) {
        vc0.j(cVar, "output");
        return ki1.a;
    }

    public final Closeable observe(Consumer consumer) {
        vc0.j(consumer, "onResult");
        return ki1.a;
    }

    public final Closeable observeRequiredCapabilities(Consumer consumer) {
        vc0.j(consumer, "onCapabilitiesRequested");
        return ki1.a;
    }

    public final void waitFor(com.snap.camerakit.c.a.b bVar, Consumer consumer) {
        vc0.j(bVar, "requestUpdate");
        vc0.j(consumer, "onResult");
    }

    public final Closeable connectInput(ImageProcessor.Input input) {
        vc0.j(input, "input");
        return ki1.a;
    }

    public final Closeable connectOutput(ImageProcessor.c cVar, Set set) {
        return Session.Processor.a.b(this, cVar, set);
    }

    public final Closeable connectInput(com.snap.camerakit.c.a aVar) {
        vc0.j(aVar, "input");
        return ki1.a;
    }

    public final Closeable connectInput(com.snap.camerakit.d.a aVar) {
        vc0.j(aVar, "input");
        return ki1.a;
    }

    public final Closeable connectInput(com.snap.camerakit.e.a aVar) {
        vc0.j(aVar, "input");
        return ki1.a;
    }

    public final Closeable connectInput(com.snap.camerakit.f.a aVar) {
        vc0.j(aVar, "input");
        return ki1.a;
    }

    public final Closeable connectInput(com.snap.camerakit.h.a aVar) {
        vc0.j(aVar, "input");
        return ki1.a;
    }

    public final Closeable connectInput(ImageProcessor.Input input, Set set) {
        return Session.Processor.a.a(this, input, set);
    }
}
