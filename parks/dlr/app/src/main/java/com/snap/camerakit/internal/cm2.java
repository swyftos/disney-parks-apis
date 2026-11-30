package com.snap.camerakit.internal;

import com.snap.camerakit.extension.profiling.Profiler;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cm2 implements Profiler.Configuration {
    private boolean a;
    private Set<? extends Class<? extends Profiler.Event>> b = bu5.c(Profiler.Event.class);

    public boolean a() {
        return this.a;
    }
}
