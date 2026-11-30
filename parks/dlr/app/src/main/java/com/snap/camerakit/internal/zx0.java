package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensUriDataHandler;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zx0 implements LensUriDataHandler.Container {
    private final b56 a;
    private final Set<hx> b;

    public zx0(b56 b56Var, Set<hx> set) {
        vc0.j(b56Var, "lensRepository");
        vc0.j(set, "uriDataHandlerFactories");
        this.a = b56Var;
        this.b = set;
    }
}
