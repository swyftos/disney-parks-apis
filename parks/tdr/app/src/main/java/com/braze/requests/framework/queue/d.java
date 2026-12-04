package com.braze.requests.framework.queue;

import com.braze.requests.n;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends com.braze.requests.framework.b {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(final n nVar, com.braze.dispatch.h hVar) throws NoWhenBranchMatchedException {
        super(nVar, hVar);
        t.f(nVar, "destination");
        t.f(hVar, "dispatchDataProvider");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.c
            public final Object invoke() {
                return com.braze.requests.framework.queue.d.a(nVar);
            }
        }, 7, (Object) null);
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j5) {
    }

    public static final String a(n nVar) {
        return "Default queue created for dest " + nVar;
    }
}
