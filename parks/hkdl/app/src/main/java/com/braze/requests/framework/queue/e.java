package com.braze.requests.framework.queue;

import com.braze.requests.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.braze.dispatch.h hVar) {
        super(m.DUST_CONFIG, hVar);
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j) throws NoWhenBranchMatchedException {
        c(j);
    }
}
