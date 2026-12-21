package com.disney.ix.sdk.api.core.handler;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u0001*\n\b\u0002\u0010\u0003 \u0000*\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0002H¦@¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/disney/ix/sdk/api/core/handler/Handler;", "R", BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "", "command", "", "(Ljava/lang/String;)V", "getCommand", "()Ljava/lang/String;", "handle", Guest.DATA, "context", "(Ljava/lang/Object;Lcom/disney/ix/sdk/api/core/handler/HandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class Handler<R, O, HC extends HandlerContext> {
    private final String command;

    public abstract Object handle(R r, HC hc, Continuation<? super O> continuation);

    public Handler(String str) {
        Intrinsics.checkNotNullParameter(str, "command");
        this.command = str;
    }

    public final String getCommand() {
        return this.command;
    }
}
