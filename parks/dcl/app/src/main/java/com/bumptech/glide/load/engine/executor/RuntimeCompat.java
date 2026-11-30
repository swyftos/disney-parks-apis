package com.bumptech.glide.load.engine.executor;

import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
final class RuntimeCompat {
    private RuntimeCompat() {
    }

    static int availableProcessors() {
        return Runtime.getRuntime().availableProcessors();
    }
}
