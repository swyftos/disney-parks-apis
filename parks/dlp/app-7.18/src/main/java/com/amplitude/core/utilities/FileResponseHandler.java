package com.amplitude.core.utilities;

import ch.qos.logback.core.joran.action.Action;
import com.amplitude.common.Logger;
import com.amplitude.core.Configuration;
import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.platform.EventPipeline;
import com.amplitude.core.utilities.http.BadRequestResponse;
import com.amplitude.core.utilities.http.FailedResponse;
import com.amplitude.core.utilities.http.HttpStatus;
import com.amplitude.core.utilities.http.PayloadTooLargeResponse;
import com.amplitude.core.utilities.http.ResponseHandler;
import com.amplitude.core.utilities.http.SuccessResponse;
import com.amplitude.core.utilities.http.TimeoutResponse;
import com.amplitude.core.utilities.http.TooManyRequestsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J \u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J \u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J \u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J \u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u0002002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J \u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u0002032\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u00104\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$H\u0002J\b\u00105\u001a\u00020\u001eH\u0002J\u0012\u00106\u001a\u00020\u001e2\b\b\u0002\u00107\u001a\u000208H\u0002J&\u00109\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010<\u001a\u00020\u00162\u0006\u0010=\u001a\u00020$H\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0016@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/amplitude/core/utilities/FileResponseHandler;", "Lcom/amplitude/core/utilities/http/ResponseHandler;", "storage", "Lcom/amplitude/core/utilities/EventsFileStorage;", "eventPipeline", "Lcom/amplitude/core/platform/EventPipeline;", "configuration", "Lcom/amplitude/core/Configuration;", Action.SCOPE_ATTRIBUTE, "Lkotlinx/coroutines/CoroutineScope;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "logger", "Lcom/amplitude/common/Logger;", "(Lcom/amplitude/core/utilities/EventsFileStorage;Lcom/amplitude/core/platform/EventPipeline;Lcom/amplitude/core/Configuration;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/amplitude/common/Logger;)V", "backoff", "Ljava/util/concurrent/atomic/AtomicBoolean;", "value", "", "currentFlushInterval", "setCurrentFlushInterval", "(J)V", "", "currentFlushQueueSize", "setCurrentFlushQueueSize", "(I)V", "maxQueueSize", "retries", "Ljava/util/concurrent/atomic/AtomicInteger;", "handleBadRequestResponse", "", "badRequestResponse", "Lcom/amplitude/core/utilities/http/BadRequestResponse;", "events", "", "eventsString", "", "handleFailedResponse", "failedResponse", "Lcom/amplitude/core/utilities/http/FailedResponse;", "handlePayloadTooLargeResponse", "payloadTooLargeResponse", "Lcom/amplitude/core/utilities/http/PayloadTooLargeResponse;", "handleSuccessResponse", "successResponse", "Lcom/amplitude/core/utilities/http/SuccessResponse;", "handleTimeoutResponse", "timeoutResponse", "Lcom/amplitude/core/utilities/http/TimeoutResponse;", "handleTooManyRequestsResponse", "tooManyRequestsResponse", "Lcom/amplitude/core/utilities/http/TooManyRequestsResponse;", "removeCallbackByInsertId", "resetBackOff", "triggerBackOff", "withSizeUpdate", "", "triggerEventsCallback", "", "Lcom/amplitude/core/events/BaseEvent;", "status", "message", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileResponseHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileResponseHandler.kt\ncom/amplitude/core/utilities/FileResponseHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,200:1\n1864#2,3:201\n1855#2,2:204\n1855#2,2:206\n1295#3,2:208\n*S KotlinDebug\n*F\n+ 1 FileResponseHandler.kt\ncom/amplitude/core/utilities/FileResponseHandler\n*L\n84#1:201,3\n92#1:204,2\n150#1:206,2\n165#1:208,2\n*E\n"})
public final class FileResponseHandler implements ResponseHandler {
    private AtomicBoolean backoff;
    private final Configuration configuration;
    private long currentFlushInterval;
    private int currentFlushQueueSize;
    private final CoroutineDispatcher dispatcher;
    private final EventPipeline eventPipeline;
    private final Logger logger;
    private final int maxQueueSize;
    private AtomicInteger retries;
    private final CoroutineScope scope;
    private final EventsFileStorage storage;

    public FileResponseHandler(@NotNull EventsFileStorage eventsFileStorage, @NotNull EventPipeline eventPipeline, @NotNull Configuration configuration, @NotNull CoroutineScope coroutineScope, @NotNull CoroutineDispatcher coroutineDispatcher, @Nullable Logger logger) {
        Intrinsics.checkNotNullParameter(eventsFileStorage, "storage");
        Intrinsics.checkNotNullParameter(eventPipeline, "eventPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(coroutineScope, Action.SCOPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.storage = eventsFileStorage;
        this.eventPipeline = eventPipeline;
        this.configuration = configuration;
        this.scope = coroutineScope;
        this.dispatcher = coroutineDispatcher;
        this.logger = logger;
        this.retries = new AtomicInteger(0);
        this.currentFlushInterval = configuration.getFlushIntervalMillis();
        this.backoff = new AtomicBoolean(false);
        this.currentFlushQueueSize = configuration.getFlushQueueSize();
        this.maxQueueSize = 50;
    }

    private final void setCurrentFlushInterval(long j) {
        this.currentFlushInterval = j;
        this.eventPipeline.setFlushInterval(j);
    }

    private final void setCurrentFlushQueueSize(int i) {
        this.currentFlushQueueSize = i;
        this.eventPipeline.setFlushQueueSize(i);
    }

    @Override // com.amplitude.core.utilities.http.ResponseHandler
    public void handleSuccessResponse(@NotNull SuccessResponse successResponse, @NotNull Object events, @NotNull String eventsString) throws JSONException {
        Intrinsics.checkNotNullParameter(successResponse, "successResponse");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        String str = (String) events;
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Handle response, status: " + successResponse.getStatus());
        }
        try {
            triggerEventsCallback(JSONUtilKt.toEvents(new JSONArray(eventsString)), HttpStatus.SUCCESS.getCode(), "Event sent success.");
            BuildersKt.launch$default(this.scope, this.dispatcher, (CoroutineStart) null, new C01181(str, null), 2, (Object) null);
            resetBackOff();
        } catch (JSONException e) {
            this.storage.removeFile(str);
            removeCallbackByInsertId(eventsString);
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.FileResponseHandler$handleSuccessResponse$1, reason: invalid class name and case insensitive filesystem */
    static final class C01181 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $eventFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01181(String str, Continuation continuation) {
            super(2, continuation);
            this.$eventFilePath = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return FileResponseHandler.this.new C01181(this.$eventFilePath, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FileResponseHandler.this.storage.removeFile(this.$eventFilePath);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.amplitude.core.utilities.http.ResponseHandler
    public void handleBadRequestResponse(@NotNull BadRequestResponse badRequestResponse, @NotNull Object events, @NotNull String eventsString) throws JSONException {
        Intrinsics.checkNotNullParameter(badRequestResponse, "badRequestResponse");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Handle response, status: " + badRequestResponse.getStatus() + ", error: " + badRequestResponse.getError());
        }
        String str = (String) events;
        try {
            List<BaseEvent> events2 = JSONUtilKt.toEvents(new JSONArray(eventsString));
            if (events2.size() == 1 || badRequestResponse.isInvalidApiKeyResponse()) {
                triggerEventsCallback(events2, HttpStatus.BAD_REQUEST.getCode(), badRequestResponse.getError());
                this.storage.removeFile(str);
                return;
            }
            Set<Integer> eventIndicesToDrop = badRequestResponse.getEventIndicesToDrop();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj : events2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                BaseEvent baseEvent = (BaseEvent) obj;
                if (eventIndicesToDrop.contains(Integer.valueOf(i)) || badRequestResponse.isEventSilenced(baseEvent)) {
                    arrayList.add(baseEvent);
                } else {
                    arrayList2.add(baseEvent);
                }
                i = i2;
            }
            triggerEventsCallback(arrayList, HttpStatus.BAD_REQUEST.getCode(), badRequestResponse.getError());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.eventPipeline.put((BaseEvent) it.next());
            }
            BuildersKt.launch$default(this.scope, this.dispatcher, (CoroutineStart) null, new AnonymousClass3(str, null), 2, (Object) null);
            triggerBackOff(false);
        } catch (JSONException e) {
            this.storage.removeFile(str);
            removeCallbackByInsertId(eventsString);
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.FileResponseHandler$handleBadRequestResponse$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $eventFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Continuation continuation) {
            super(2, continuation);
            this.$eventFilePath = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return FileResponseHandler.this.new AnonymousClass3(this.$eventFilePath, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FileResponseHandler.this.storage.removeFile(this.$eventFilePath);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.amplitude.core.utilities.http.ResponseHandler
    public void handlePayloadTooLargeResponse(@NotNull PayloadTooLargeResponse payloadTooLargeResponse, @NotNull Object events, @NotNull String eventsString) throws JSONException {
        Intrinsics.checkNotNullParameter(payloadTooLargeResponse, "payloadTooLargeResponse");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Handle response, status: " + payloadTooLargeResponse.getStatus() + ", error: " + payloadTooLargeResponse.getError());
        }
        String str = (String) events;
        try {
            JSONArray jSONArray = new JSONArray(eventsString);
            if (jSONArray.length() == 1) {
                triggerEventsCallback(JSONUtilKt.toEvents(jSONArray), HttpStatus.PAYLOAD_TOO_LARGE.getCode(), payloadTooLargeResponse.getError());
                BuildersKt.launch$default(this.scope, this.dispatcher, (CoroutineStart) null, new AnonymousClass1(str, null), 2, (Object) null);
            } else {
                BuildersKt.launch$default(this.scope, this.dispatcher, (CoroutineStart) null, new AnonymousClass2(str, jSONArray, null), 2, (Object) null);
                triggerBackOff(false);
            }
        } catch (JSONException e) {
            this.storage.removeFile(str);
            removeCallbackByInsertId(eventsString);
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.FileResponseHandler$handlePayloadTooLargeResponse$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $eventFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$eventFilePath = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return FileResponseHandler.this.new AnonymousClass1(this.$eventFilePath, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FileResponseHandler.this.storage.removeFile(this.$eventFilePath);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.FileResponseHandler$handlePayloadTooLargeResponse$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $eventFilePath;
        final /* synthetic */ JSONArray $rawEvents;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, JSONArray jSONArray, Continuation continuation) {
            super(2, continuation);
            this.$eventFilePath = str;
            this.$rawEvents = jSONArray;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return FileResponseHandler.this.new AnonymousClass2(this.$eventFilePath, this.$rawEvents, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FileResponseHandler.this.storage.splitEventFile(this.$eventFilePath, this.$rawEvents);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.amplitude.core.utilities.http.ResponseHandler
    public void handleTooManyRequestsResponse(@NotNull TooManyRequestsResponse tooManyRequestsResponse, @NotNull Object events, @NotNull String eventsString) {
        Intrinsics.checkNotNullParameter(tooManyRequestsResponse, "tooManyRequestsResponse");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Handle response, status: " + tooManyRequestsResponse.getStatus() + ", error: " + tooManyRequestsResponse.getError());
        }
        this.storage.releaseFile((String) events);
        triggerBackOff(true);
    }

    @Override // com.amplitude.core.utilities.http.ResponseHandler
    public void handleTimeoutResponse(@NotNull TimeoutResponse timeoutResponse, @NotNull Object events, @NotNull String eventsString) {
        Intrinsics.checkNotNullParameter(timeoutResponse, "timeoutResponse");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Handle response, status: " + timeoutResponse.getStatus());
        }
        this.storage.releaseFile((String) events);
        triggerBackOff(true);
    }

    @Override // com.amplitude.core.utilities.http.ResponseHandler
    public void handleFailedResponse(@NotNull FailedResponse failedResponse, @NotNull Object events, @NotNull String eventsString) {
        Intrinsics.checkNotNullParameter(failedResponse, "failedResponse");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(eventsString, "eventsString");
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Handle response, status: " + failedResponse.getStatus() + ", error: " + failedResponse.getError());
        }
        this.storage.releaseFile((String) events);
        triggerBackOff(true);
    }

    private final void removeCallbackByInsertId(String eventsString) {
        Iterator it = Regex.findAll$default(new Regex("\"insert_id\":\"(.{36})\","), eventsString, 0, 2, (Object) null).iterator();
        while (it.hasNext()) {
            this.storage.removeEventCallback((String) ((MatchResult) it.next()).getGroupValues().get(1));
        }
    }

    private final void triggerBackOff(boolean withSizeUpdate) {
        Logger logger = this.logger;
        if (logger != null) {
            logger.debug("Back off to retry sending events later.");
        }
        this.backoff.set(true);
        if (this.retries.incrementAndGet() <= this.configuration.getFlushMaxRetries()) {
            setCurrentFlushInterval(this.currentFlushInterval * ((long) 2));
            if (withSizeUpdate) {
                setCurrentFlushQueueSize(RangesKt.coerceAtMost(this.currentFlushQueueSize * 2, this.maxQueueSize));
                return;
            }
            return;
        }
        this.eventPipeline.setExceededRetries(true);
        Logger logger2 = this.logger;
        if (logger2 != null) {
            logger2.debug("Max retries " + this.configuration.getFlushMaxRetries() + " exceeded, temporarily stop scheduling new events sending out.");
        }
        BuildersKt.launch$default(this.scope, this.dispatcher, (CoroutineStart) null, new C01191(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.FileResponseHandler$triggerBackOff$1, reason: invalid class name and case insensitive filesystem */
    static final class C01191 extends SuspendLambda implements Function2 {
        int label;

        C01191(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return FileResponseHandler.this.new C01191(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = FileResponseHandler.this.currentFlushInterval * ((long) 2);
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FileResponseHandler.this.eventPipeline.setExceededRetries(false);
            Logger logger = FileResponseHandler.this.logger;
            if (logger != null) {
                logger.debug("Enable sending requests again.");
            }
            return Unit.INSTANCE;
        }
    }

    private final void resetBackOff() {
        if (this.backoff.get()) {
            this.backoff.set(false);
            this.retries.getAndSet(0);
            setCurrentFlushInterval(this.configuration.getFlushIntervalMillis());
            setCurrentFlushQueueSize(this.configuration.getFlushQueueSize());
            this.eventPipeline.setExceededRetries(false);
        }
    }

    private final void triggerEventsCallback(List events, int status, String message) {
        Function3<BaseEvent, Integer, String, Unit> eventCallback;
        Iterator it = events.iterator();
        while (it.hasNext()) {
            BaseEvent baseEvent = (BaseEvent) it.next();
            Function3<BaseEvent, Integer, String, Unit> callback = this.configuration.getCallback();
            if (callback != null) {
                callback.invoke(baseEvent, Integer.valueOf(status), message);
            }
            String insertId = baseEvent.getInsertId();
            if (insertId != null && (eventCallback = this.storage.getEventCallback(insertId)) != null) {
                eventCallback.invoke(baseEvent, Integer.valueOf(status), message);
                this.storage.removeEventCallback(insertId);
            }
        }
    }
}
