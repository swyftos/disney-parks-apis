package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class j9 implements ImageProcessor {
    public final bd4 a;
    public final nj1 b;

    public j9(bd4 bd4Var, nj1 nj1Var) {
        vc0.j(bd4Var, "imageProcessor");
        this.a = bd4Var;
        this.b = nj1Var;
    }

    public final Closeable connectInput(ImageProcessor.Input input) {
        vc0.j(input, "input");
        return connectInput(input, d30.a);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar) {
        vc0.j(cVar, "output");
        return connectOutput(cVar, d30.a);
    }

    public final Closeable observeRequiredCapabilities(Consumer consumer) {
        vc0.j(consumer, "onCapabilitiesRequested");
        return ki1.c(this.a.v0(new s(consumer)).j(oi4.d, this.b));
    }

    public final Closeable connectInput(ImageProcessor.Input input, Set set) {
        vc0.j(input, "input");
        vc0.j(set, "options");
        jm2 jm2Var = (jm2) this.a.v0(new a95(input, set)).i(oi4.d, oi4.e, oi4.c);
        Closeable closeable = ki1.a;
        jy0 jy0Var = new jy0(jm2Var, new z30("ImageProcessor#connectInput", "close", false));
        this.b.a(jy0Var);
        return ki1.c(jy0Var);
    }

    public final Closeable connectOutput(ImageProcessor.c cVar, Set set) {
        vc0.j(cVar, "output");
        vc0.j(set, "options");
        jm2 jm2Var = (jm2) this.a.v0(new ws5(cVar, set)).i(oi4.d, oi4.e, oi4.c);
        Closeable closeable = ki1.a;
        jy0 jy0Var = new jy0(jm2Var, new z30("ImageProcessor#connectOutput", "close", false));
        this.b.a(jy0Var);
        return ki1.c(jy0Var);
    }
}
