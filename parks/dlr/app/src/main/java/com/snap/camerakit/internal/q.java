package com.snap.camerakit.internal;

import com.snap.camerakit.metrics.ExtensionOperationalMetricBinaryEventSource;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q implements ExtensionOperationalMetricBinaryEventSource.Factory {
    private final cs1 a;
    private final Set<String> b;

    public q(cs1 cs1Var) {
        vc0.j(cs1Var, "eventReporter");
        this.a = cs1Var;
        this.b = new LinkedHashSet();
    }
}
