package com.braze.requests.framework.queue;

import com.braze.requests.m;
import com.braze.requests.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.braze.dispatch.h hVar) {
        super(m.CONTENT_CARD_SYNC, hVar);
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j) throws NoWhenBranchMatchedException {
        c(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j, com.braze.requests.framework.h hVar, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        super.a(j, hVar, gVar);
        Long l = gVar.b;
        if (l != null) {
            hVar.b = l.longValue() + j;
            hVar.a(j, com.braze.requests.framework.i.PENDING_RETRY);
            n nVar = hVar.a;
            com.braze.requests.e eVar = nVar instanceof com.braze.requests.e ? (com.braze.requests.e) nVar : null;
            if (eVar != null) {
                eVar.l = hVar.h;
            }
        }
    }
}
