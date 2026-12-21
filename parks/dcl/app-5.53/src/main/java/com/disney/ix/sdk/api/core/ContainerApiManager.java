package com.disney.ix.sdk.api.core;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.sdk.api.core.exception.IxException;
import com.disney.ix.sdk.api.core.handler.EventHandler;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.disney.ix.sdk.api.core.handler.RequestHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ContainerApiManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B9\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0003¢\u0006\u0002\u0010\u0007JB\u0010\b\u001a\u0016\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u000b\u0018\u00010\u0006\"\b\b\u0000\u0010\t*\u00020\f\"\n\b\u0001\u0010\n*\u0004\u0018\u00010\r\"\b\b\u0002\u0010\u000b*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010JL\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\n0\u0012\"\b\b\u0000\u0010\t*\u00020\f\"\n\b\u0001\u0010\n*\u0004\u0018\u00010\r\"\b\b\u0002\u0010\u000b*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u0002H\t2\u0006\u0010\u0014\u001a\u0002H\u000bH\u0086@¢\u0006\u0002\u0010\u0015JH\u0010\u0016\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\t*\u00020\f\"\n\b\u0001\u0010\n*\u0004\u0018\u00010\r\"\b\b\u0002\u0010\u000b*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u0002H\t2\u0006\u0010\u0014\u001a\u0002H\u000bH\u0086@¢\u0006\u0002\u0010\u0015R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "", "requests", "", "Lcom/disney/ix/sdk/api/core/handler/RequestHandler;", "events", "Lcom/disney/ix/sdk/api/core/handler/EventHandler;", "(Ljava/util/List;Ljava/util/List;)V", "getEventHandler", "Req", "Res", "HC", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "command", "", "handleEvent", "Lkotlinx/coroutines/flow/Flow;", "payload", "context", "(Ljava/lang/String;Lcom/disney/ix/sdk/api/core/ApiRequestPayload;Lcom/disney/ix/sdk/api/core/handler/HandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRequest", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nContainerApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContainerApiManager.kt\ncom/disney/ix/sdk/api/core/ContainerApiManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n288#2,2:65\n288#2,2:67\n*S KotlinDebug\n*F\n+ 1 ContainerApiManager.kt\ncom/disney/ix/sdk/api/core/ContainerApiManager\n*L\n28#1:65,2\n62#1:67,2\n*E\n"})
public final class ContainerApiManager {
    private final List<EventHandler<?, ?, ?>> events;
    private final List<RequestHandler<?, ?, ?>> requests;

    /* JADX WARN: Multi-variable type inference failed */
    public ContainerApiManager(List<? extends RequestHandler<?, ?, ?>> list, List<? extends EventHandler<?, ?, ?>> list2) {
        Intrinsics.checkNotNullParameter(list, "requests");
        Intrinsics.checkNotNullParameter(list2, "events");
        this.requests = list;
        this.events = list2;
    }

    public final <Req extends ApiRequestPayload, Res extends ApiResponsePayload, HC extends HandlerContext> Object handleRequest(String str, Req req, HC hc, Continuation<? super Res> continuation) {
        Object next;
        Iterator<T> it = this.requests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((RequestHandler) next).getCommand(), str));
        RequestHandler requestHandler = next instanceof RequestHandler ? (RequestHandler) next : null;
        if (requestHandler == null) {
            throw new IxException(0, "Command " + str + " has not been implemented", null, 4, null);
        }
        return requestHandler.handle(req, hc, continuation);
    }

    public final <Req extends ApiRequestPayload, Res extends ApiResponsePayload, HC extends HandlerContext> Object handleEvent(String str, Req req, HC hc, Continuation<? super Flow<? extends Res>> continuation) throws IxException {
        EventHandler<Req, Res, HC> eventHandler = getEventHandler(str);
        if (eventHandler == null) {
            throw new IxException(0, "Command " + str + " has not been implemented", null, 4, null);
        }
        return eventHandler.handle(req, hc, continuation);
    }

    public final <Req extends ApiRequestPayload, Res extends ApiResponsePayload, HC extends HandlerContext> EventHandler<Req, Res, HC> getEventHandler(String command) {
        Object next;
        Intrinsics.checkNotNullParameter(command, "command");
        Iterator<T> it = this.events.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((EventHandler) next).getCommand(), command));
        if (next instanceof EventHandler) {
            return (EventHandler) next;
        }
        return null;
    }
}
