package com.braze.requests.framework.queue;

import com.braze.requests.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h extends com.braze.requests.framework.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f15023k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(com.braze.dispatch.h hVar) {
        super(n.SDK_DEBUGGER_LOG, hVar);
        t.f(hVar, "dispatchDataProvider");
        this.f15023k = true;
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j5) {
    }

    @Override // com.braze.requests.framework.b
    public final boolean c() {
        return this.f15023k;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j5, com.braze.requests.framework.h hVar, com.braze.models.response.a aVar) throws NoWhenBranchMatchedException {
        t.f(hVar, "requestInfo");
        t.f(aVar, "apiResponse");
        super.a(j5, hVar, aVar);
        hVar.a(j5, com.braze.requests.framework.i.COMPLETE);
    }
}
