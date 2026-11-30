package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensAnalyticsConfig;
import com.snap.camerakit.lenses.LensAnalyticsEvent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xs implements LensAnalyticsConfig {
    private boolean a;
    private Consumer<LensAnalyticsEvent> b;

    public xs(boolean z, Consumer<LensAnalyticsEvent> consumer) {
        this.a = z;
        this.b = consumer;
    }

    public /* synthetic */ xs(boolean z, Consumer consumer, int i, c4 c4Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : consumer);
    }
}
