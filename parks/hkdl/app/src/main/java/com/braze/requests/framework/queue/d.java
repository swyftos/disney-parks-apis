package com.braze.requests.framework.queue;

import com.braze.requests.m;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends com.braze.requests.framework.b {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(final m mVar, com.braze.dispatch.h hVar) throws NoWhenBranchMatchedException {
        super(mVar, hVar);
        Intrinsics.checkNotNullParameter(mVar, "destination");
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: tf.c
            public final Object invoke() {
                return com.braze.requests.framework.queue.d.a(mVar);
            }
        }, 7, (Object) null);
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j) {
    }

    public static final String a(m mVar) {
        return "Default queue created for dest " + mVar;
    }
}
