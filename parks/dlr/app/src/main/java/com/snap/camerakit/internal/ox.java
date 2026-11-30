package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.Session;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ox implements Session.Processor {
    public final /* synthetic */ wh0 a;

    public ox(wh0 wh0Var) {
        this.a = wh0Var;
    }

    public final Closeable connectInput(ImageProcessor.Input input) {
        vc0.j(input, "input");
        return this.a.getLenses().getProcessor().connectInput(input);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar) {
        vc0.j(cVar, "output");
        return this.a.getLenses().getProcessor().connectOutput(cVar);
    }

    public final Closeable observe(Consumer consumer) {
        vc0.j(consumer, "onResult");
        return ((com.snap.camerakit.c) ((h11) this.a).I0.get()).observe(consumer);
    }

    public final Closeable observeRequiredCapabilities(Consumer consumer) {
        vc0.j(consumer, "onCapabilitiesRequested");
        return this.a.getLenses().getProcessor().observeRequiredCapabilities(consumer);
    }

    public final void waitFor(com.snap.camerakit.c.a.b bVar, Consumer consumer) {
        vc0.j(bVar, "requestUpdate");
        vc0.j(consumer, "onResult");
        ((com.snap.camerakit.c) ((h11) this.a).I0.get()).waitFor(bVar, consumer);
    }

    public final Closeable connectInput(ImageProcessor.Input input, Set set) {
        vc0.j(input, "input");
        vc0.j(set, "options");
        return this.a.getLenses().getProcessor().connectInput(input, set);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar, Set set) {
        vc0.j(cVar, "output");
        vc0.j(set, "options");
        return this.a.getLenses().getProcessor().connectOutput(cVar, set);
    }

    public final Closeable connectInput(com.snap.camerakit.a.a aVar) {
        vc0.j(aVar, "input");
        return this.a.getLenses().getProcessor().connectInput(aVar);
    }

    public final Closeable connectInput(com.snap.camerakit.h.a aVar) {
        vc0.j(aVar, "input");
        return this.a.getLenses().getProcessor().connectInput(aVar);
    }

    public final Closeable connectInput(com.snap.camerakit.d.a aVar) {
        vc0.j(aVar, "input");
        return this.a.getLenses().getProcessor().connectInput(aVar);
    }

    public final Closeable connectInput(com.snap.camerakit.f.a aVar) {
        vc0.j(aVar, "input");
        return this.a.getLenses().getProcessor().connectInput(aVar);
    }

    public final Closeable connectInput(com.snap.camerakit.e.a aVar) {
        vc0.j(aVar, "input");
        return this.a.getLenses().getProcessor().connectInput(aVar);
    }

    public final Closeable connectInput(com.snap.camerakit.c.a aVar) {
        vc0.j(aVar, "input");
        return ((com.snap.camerakit.c) ((h11) this.a).I0.get()).connectInput(aVar);
    }
}
