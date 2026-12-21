package com.braze.requests.framework.queue;

import com.braze.requests.n;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.braze.dispatch.h dispatchDataProvider) {
        super(n.FEATURE_FLAG_SYNC, dispatchDataProvider);
        C4448t.f(dispatchDataProvider, "dispatchDataProvider");
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
        c(j10);
    }
}
