package com.braze.requests.framework.queue;

import com.braze.requests.n;
import com.braze.requests.o;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a extends com.braze.requests.framework.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.braze.dispatch.h dispatchDataProvider) {
        super(n.CONTENT_CARD_SYNC, dispatchDataProvider);
        C4448t.f(dispatchDataProvider, "dispatchDataProvider");
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
        c(j10);
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10, com.braze.requests.framework.h requestInfo, com.braze.models.response.g apiResponse) {
        C4448t.f(requestInfo, "requestInfo");
        C4448t.f(apiResponse, "apiResponse");
        super.a(j10, requestInfo, apiResponse);
        Long l10 = apiResponse.f24319b;
        if (l10 != null) {
            requestInfo.f24486b = l10.longValue() + j10;
            requestInfo.a(j10, com.braze.requests.framework.i.PENDING_RETRY);
            o oVar = requestInfo.f24485a;
            com.braze.requests.f fVar = oVar instanceof com.braze.requests.f ? (com.braze.requests.f) oVar : null;
            if (fVar != null) {
                fVar.f24451m = requestInfo.f24492h;
            }
        }
    }
}
