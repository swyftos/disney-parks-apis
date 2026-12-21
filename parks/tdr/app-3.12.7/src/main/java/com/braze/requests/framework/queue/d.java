package com.braze.requests.framework.queue;

import com.braze.requests.n;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(final n destination, com.braze.dispatch.h dispatchDataProvider) {
        super(destination, dispatchDataProvider);
        C4448t.f(destination, "destination");
        C4448t.f(dispatchDataProvider, "dispatchDataProvider");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Y2.c
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.framework.queue.d.a(destination);
            }
        }, 7, (Object) null);
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
    }

    public static final String a(n nVar) {
        return "Default queue created for dest " + nVar;
    }
}
