package com.disney.ix.container.core;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.handler.EventHandler;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: EventTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0004*\u0004\u0018\u00010\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\u00020\u0007B+\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R+\u0010\t\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/ix/container/core/EventTracker;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "Req", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "Res", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "HC", "", "Lcom/disney/ix/sdk/api/core/handler/EventHandler;", "handler", "Lkotlinx/coroutines/Job;", "job", "<init>", "(Lcom/disney/ix/sdk/api/core/handler/EventHandler;Lkotlinx/coroutines/Job;)V", "", "cleanUp", "()V", "Lcom/disney/ix/sdk/api/core/handler/EventHandler;", "getHandler", "()Lcom/disney/ix/sdk/api/core/handler/EventHandler;", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "ix-container-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EventTracker<Req extends ApiRequestPayload, Res extends ApiResponsePayload, HC extends HandlerContext> {
    private final EventHandler<Req, Res, HC> handler;
    private final Job job;

    /* JADX WARN: Multi-variable type inference failed */
    public EventTracker(EventHandler<? super Req, ? extends Res, ? super HC> eventHandler, Job job) {
        Intrinsics.checkNotNullParameter(eventHandler, "handler");
        Intrinsics.checkNotNullParameter(job, "job");
        this.handler = eventHandler;
        this.job = job;
    }

    public final void cleanUp() {
        this.handler.dispose();
        Job.DefaultImpls.cancel$default(this.job, (CancellationException) null, 1, (Object) null);
    }
}
