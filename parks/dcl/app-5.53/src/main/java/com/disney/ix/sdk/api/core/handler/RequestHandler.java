package com.disney.ix.sdk.api.core.handler;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000*\n\b\u0000\u0010\u0001 \u0000*\u00020\u0002*\f\b\u0001\u0010\u0003 \u0001*\u0004\u0018\u00010\u0004*\n\b\u0002\u0010\u0005 \u0000*\u00020\u00062\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00050\u0007B\r\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/ix/sdk/api/core/handler/RequestHandler;", "R", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "Lcom/disney/ix/sdk/api/core/handler/Handler;", "command", "", "(Ljava/lang/String;)V", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class RequestHandler<R extends ApiRequestPayload, O extends ApiResponsePayload, HC extends HandlerContext> extends Handler<R, O, HC> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestHandler(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "command");
    }
}
