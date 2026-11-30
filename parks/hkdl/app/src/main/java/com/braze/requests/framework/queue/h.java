package com.braze.requests.framework.queue;

import com.braze.requests.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h extends com.braze.requests.framework.b {
    public final boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(com.braze.dispatch.h hVar) {
        super(m.SDK_DEBUGGER_LOG, hVar);
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
        this.k = true;
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j) {
    }

    @Override // com.braze.requests.framework.b
    public final boolean c() {
        return this.k;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j, com.braze.requests.framework.h hVar, com.braze.models.response.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(aVar, "apiResponse");
        super.a(j, hVar, aVar);
        hVar.a(j, com.braze.requests.framework.i.COMPLETE);
    }
}
