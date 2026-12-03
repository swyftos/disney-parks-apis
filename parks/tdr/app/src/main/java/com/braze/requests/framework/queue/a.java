package com.braze.requests.framework.queue;

import com.braze.requests.n;
import com.braze.requests.o;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.braze.dispatch.h hVar) {
        super(n.CONTENT_CARD_SYNC, hVar);
        t.f(hVar, "dispatchDataProvider");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j5) throws NoWhenBranchMatchedException {
        c(j5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j5, com.braze.requests.framework.h hVar, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        t.f(hVar, "requestInfo");
        t.f(gVar, "apiResponse");
        super.a(j5, hVar, gVar);
        Long l5 = gVar.f14841b;
        if (l5 != null) {
            hVar.f15008b = l5.longValue() + j5;
            hVar.a(j5, com.braze.requests.framework.i.PENDING_RETRY);
            o oVar = hVar.f15007a;
            com.braze.requests.f fVar = oVar instanceof com.braze.requests.f ? (com.braze.requests.f) oVar : null;
            if (fVar != null) {
                fVar.f14973m = hVar.f15014h;
            }
        }
    }
}
