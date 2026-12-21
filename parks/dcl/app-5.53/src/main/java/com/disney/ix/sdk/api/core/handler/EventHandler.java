package com.disney.ix.sdk.api.core.handler;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: EventHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\f\b\u0001\u0010\u0004 \u0001*\u0004\u0018\u00010\u0003*\n\b\u0002\u0010\u0006 \u0000*\u00020\u00052\u001a\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u00020\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/ix/sdk/api/core/handler/EventHandler;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "R", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "HC", "Lcom/disney/ix/sdk/api/core/handler/Handler;", "Lkotlinx/coroutines/flow/Flow;", "", "dispose", "()V", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class EventHandler<R extends ApiRequestPayload, O extends ApiResponsePayload, HC extends HandlerContext> extends Handler<R, Flow<? extends O>, HC> {
    public final void dispose() {
    }
}
