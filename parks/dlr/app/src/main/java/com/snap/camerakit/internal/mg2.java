package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensRepositoryInjector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mg2 implements LensRepositoryInjector {
    private final LensRepositoryInjector a;
    private final AtomicBoolean b;
    private final List<String> c;

    public mg2(LensRepositoryInjector lensRepositoryInjector) {
        vc0.j(lensRepositoryInjector, "delegate");
        this.a = lensRepositoryInjector;
        this.b = new AtomicBoolean(false);
        this.c = new ArrayList();
    }
}
