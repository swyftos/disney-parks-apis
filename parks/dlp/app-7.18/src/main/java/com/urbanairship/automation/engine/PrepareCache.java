package com.urbanairship.automation.engine;

import com.urbanairship.deferred.DeferredResult;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class PrepareCache {
    private DeferredResult deferredResult;

    public PrepareCache(DeferredResult deferredResult) {
        this.deferredResult = deferredResult;
    }

    public /* synthetic */ PrepareCache(DeferredResult deferredResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : deferredResult);
    }

    public final DeferredResult getDeferredResult() {
        return this.deferredResult;
    }

    public final void setDeferredResult(DeferredResult deferredResult) {
        this.deferredResult = deferredResult;
    }
}
