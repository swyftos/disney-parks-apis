package com.disney.ix.container.core;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.container.core.NativeContainerConfig;
import com.disney.ix.sdk.api.account.SerializersKt;
import com.disney.ix.sdk.api.common.model.UnregisterEventRequest;
import com.disney.ix.sdk.api.common.model.response.CloseResponse;
import com.disney.ix.sdk.api.core.ApiRequest;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponse;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.disney.ix.sdk.api.core.exception.IxException;
import com.disney.ix.sdk.api.core.exception.IxExceptionKt;
import com.disney.ix.sdk.api.core.exception.IxExceptionResponse;
import com.disney.ix.sdk.api.core.handler.EventHandler;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.disney.ix.sdk.api.core.serializer.KotlinxSerializer;
import com.disney.ix.sdk.api.core.serializer.MalformedDataException;
import com.disney.ix.sdk.api.core.serializer.SerializationException;
import com.disney.ix.sdk.api.core.serializer.Serializer;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseNativeContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u0003*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ.\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00142\u0012\u0010\u001d\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0014¢\u0006\u0004\b \u0010!J \u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00028\u0000H\u0084@¢\u0006\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010&R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010(R\u0014\u0010*\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010+\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010(R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R,\u00100\u001a\u001a\u0012\u0004\u0012\u00020\"\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/disney/ix/container/core/BaseNativeContainer;", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "HC", "D", "Lcom/disney/ix/container/core/NativeContainerConfig;", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "Lcom/disney/ix/container/core/BaseContainer;", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "apiManager", "<init>", "(Lcom/disney/ix/sdk/api/core/ContainerApiManager;)V", "Lcom/disney/ix/sdk/api/core/ApiRequest;", "Lcom/disney/ix/sdk/api/core/ApiRequestPayload;", "request", "handlerContext", "Lcom/disney/ix/sdk/api/core/ApiResponse;", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "processRequest", "(Lcom/disney/ix/sdk/api/core/ApiRequest;Lcom/disney/ix/sdk/api/core/handler/HandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "", "checkClose", "(Lcom/disney/ix/sdk/api/core/ApiResponsePayload;)V", "context", "checkEventRegister", "(Lcom/disney/ix/sdk/api/core/ApiRequest;Lcom/disney/ix/sdk/api/core/handler/HandlerContext;)V", "checkEventUnregister", "(Lcom/disney/ix/sdk/api/core/ApiRequest;)V", "Lcom/disney/ix/container/core/EventTracker;", "tracker", "cleanUpEvent", "(Lcom/disney/ix/container/core/EventTracker;)V", "onCloseExperience", "()V", "", Guest.DATA, "handleRequest", "(Ljava/lang/String;Lcom/disney/ix/sdk/api/core/handler/HandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "unknownValue", "Ljava/lang/String;", "commandValue", "requestIdValue", "tag", "Lcom/disney/ix/sdk/api/core/serializer/Serializer;", "serializer", "Lcom/disney/ix/sdk/api/core/serializer/Serializer;", "", "trackedEvents", "Ljava/util/Map;", "ix-container-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nBaseNativeContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNativeContainer.kt\ncom/disney/ix/container/core/BaseNativeContainer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Serializer.kt\ncom/disney/ix/sdk/api/core/serializer/SerializerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,309:1\n1855#2,2:310\n36#3:312\n30#3:314\n1#4:313\n*S KotlinDebug\n*F\n+ 1 BaseNativeContainer.kt\ncom/disney/ix/container/core/BaseNativeContainer\n*L\n96#1:310,2\n113#1:312\n187#1:314\n*E\n"})
public abstract class BaseNativeContainer<HC extends HandlerContext, D, C extends NativeContainerConfig<HC, D>> extends BaseContainer<D, C> {
    private final ContainerApiManager apiManager;
    private final String commandValue;
    private final String requestIdValue;
    private final Serializer serializer;
    private final String tag;
    private final Map<String, EventTracker<?, ?, ?>> trackedEvents;
    private final String unknownValue;

    /* JADX INFO: renamed from: com.disney.ix.container.core.BaseNativeContainer$handleRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseNativeContainer.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.container.core.BaseNativeContainer", f = "BaseNativeContainer.kt", i = {0, 0}, l = {114}, m = "handleRequest", n = {"this", Guest.DATA}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseNativeContainer<HC, D, C> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseNativeContainer<HC, D, C> baseNativeContainer, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseNativeContainer;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.handleRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.ix.container.core.BaseNativeContainer$processRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseNativeContainer.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.container.core.BaseNativeContainer", f = "BaseNativeContainer.kt", i = {0, 0, 0}, l = {201}, m = "processRequest", n = {"this", "request", "handlerContext"}, s = {"L$0", "L$1", "L$2"})
    static final class C03221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseNativeContainer<HC, D, C> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03221(BaseNativeContainer<HC, D, C> baseNativeContainer, Continuation<? super C03221> continuation) {
            super(continuation);
            this.this$0 = baseNativeContainer;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.processRequest(null, null, this);
        }
    }

    public BaseNativeContainer(ContainerApiManager containerApiManager) {
        Intrinsics.checkNotNullParameter(containerApiManager, "apiManager");
        this.apiManager = containerApiManager;
        this.unknownValue = "UNKNOWN";
        this.commandValue = "command";
        this.requestIdValue = "requestId";
        this.tag = "ContainerBase";
        this.serializer = new KotlinxSerializer(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(SerializersKt.getAccountRequestSerializers(), com.disney.ix.sdk.api.analytics.SerializersKt.getAnalyticsRequestSerializers()), com.disney.ix.sdk.api.assets.SerializersKt.getAssetRequestSerializers()), com.disney.ix.sdk.api.avatar.SerializersKt.getAvatarRequestSerializers()), com.disney.ix.sdk.api.common.SerializersKt.getCommonRequestSerializers()), com.disney.ix.sdk.api.config.SerializersKt.getConfigRequestSerializers()), com.disney.ix.sdk.api.magicband.model.SerializersKt.getMagicBandRequestSerializers()), com.disney.ix.sdk.api.quest.SerializersKt.getQuestRequestSerializers()), com.disney.ix.sdk.api.state.SerializersKt.getStateRequestSerializers()), MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(SerializersKt.getAccountResponseSerializers(), com.disney.ix.sdk.api.analytics.SerializersKt.getAnalyticsResponseSerializers()), com.disney.ix.sdk.api.assets.SerializersKt.getAssetResponseSerializers()), com.disney.ix.sdk.api.avatar.SerializersKt.getAvatarResponseSerializers()), com.disney.ix.sdk.api.common.SerializersKt.getCommonResponseSerializers()), com.disney.ix.sdk.api.config.SerializersKt.getConfigResponseSerializers()), com.disney.ix.sdk.api.magicband.model.SerializersKt.getMagicBandResponseSerializers()), com.disney.ix.sdk.api.quest.SerializersKt.getQuestResponseSerializers()), com.disney.ix.sdk.api.state.SerializersKt.getStateResponseSerializers()));
        this.trackedEvents = new LinkedHashMap();
    }

    protected void onCloseExperience() {
        Iterator<T> it = this.trackedEvents.values().iterator();
        while (it.hasNext()) {
            cleanUpEvent((EventTracker) it.next());
        }
        this.trackedEvents.clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    protected final Object handleRequest(String str, HC hc, Continuation<? super Unit> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        Object objM1381constructorimpl;
        Object fail;
        String str2;
        Object objM1381constructorimpl2;
        Object fail2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objProcessRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objProcessRequest);
                ApiRequest<? extends ApiRequestPayload> apiRequest = (ApiRequest) this.serializer.fromJson(str, ApiRequest.class);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = str;
                anonymousClass1.label = 1;
                objProcessRequest = processRequest(apiRequest, hc, anonymousClass1);
                if (objProcessRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$1;
                this = (BaseNativeContainer) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objProcessRequest);
            }
            fail = (ApiResponse) objProcessRequest;
        } catch (MalformedDataException e) {
            LogInstrumentation.e(this.tag, e.getMessage());
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1381constructorimpl2 = Result.m1381constructorimpl(new JSONObject(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1381constructorimpl2 = Result.m1381constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1387isFailureimpl(objM1381constructorimpl2)) {
                String str3 = this.unknownValue;
                fail = new ApiResponse.Fail(str3, str3, new IxExceptionResponse(3, "Request data is malformed. Unable to pull any details. This will hang.", "Validate the request data is in the correct format coming from the Container."));
            } else {
                if (Result.m1384exceptionOrNullimpl(objM1381constructorimpl2) != null) {
                    objM1381constructorimpl2 = new JSONObject();
                }
                JSONObject jSONObject = (JSONObject) objM1381constructorimpl2;
                if (jSONObject.opt(this.requestIdValue) == null) {
                    String str4 = this.unknownValue;
                    Object obj = jSONObject.get(this.commandValue);
                    str2 = obj instanceof String ? (String) obj : null;
                    if (str2 == null) {
                        str2 = this.unknownValue;
                    }
                    fail2 = new ApiResponse.Fail(str4, str2, new IxExceptionResponse(2, "Request data is missing requestId. This will hang.", "Validate the request data is in the correct format coming from the Container."));
                } else if (jSONObject.opt(this.commandValue) == null) {
                    Object obj2 = jSONObject.get(this.requestIdValue);
                    str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = this.unknownValue;
                    }
                    fail2 = new ApiResponse.Fail(str2, this.unknownValue, new IxExceptionResponse(1, "Request data is missing command.", "Validate the request data is in the correct format coming from the Container."));
                } else {
                    Object obj3 = jSONObject.get(this.requestIdValue);
                    String str5 = obj3 instanceof String ? (String) obj3 : null;
                    if (str5 == null) {
                        str5 = this.unknownValue;
                    }
                    Object obj4 = jSONObject.get(this.commandValue);
                    str2 = obj4 instanceof String ? (String) obj4 : null;
                    if (str2 == null) {
                        str2 = this.unknownValue;
                    }
                    fail2 = new ApiResponse.Fail(str5, str2, new IxExceptionResponse(3, "Request data has a requestId and command, but payload is malformed.", "Validate the request data is in the correct format coming from the Container."));
                }
                fail = fail2;
            }
        } catch (SerializationException e2) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM1381constructorimpl = Result.m1381constructorimpl(new JSONObject(str));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m1387isFailureimpl(objM1381constructorimpl)) {
                objM1381constructorimpl = null;
            }
            JSONObject jSONObject2 = (JSONObject) objM1381constructorimpl;
            Object objOpt = jSONObject2 != null ? jSONObject2.opt(this.requestIdValue) : null;
            String str6 = objOpt instanceof String ? (String) objOpt : null;
            if (str6 == null) {
                str6 = this.unknownValue;
            }
            Object objOpt2 = jSONObject2 != null ? jSONObject2.opt(this.commandValue) : null;
            str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
            if (str2 == null) {
                str2 = this.unknownValue;
            }
            fail = new ApiResponse.Fail(str6, str2, new IxExceptionResponse(7, "Unable to serialize request", e2.getMessage()));
        }
        try {
            this.respondToContainer(this.serializer.toJson(fail, ApiResponse.class));
        } catch (Exception e3) {
            String str7 = this.tag;
            String message = e3.getMessage();
            if (message == null) {
                message = "Failed to convert to json";
            }
            LogInstrumentation.e(str7, message);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processRequest(ApiRequest<? extends ApiRequestPayload> apiRequest, HC hc, Continuation<? super ApiResponse<? extends ApiResponsePayload>> continuation) {
        C03221 c03221;
        if (continuation instanceof C03221) {
            c03221 = (C03221) continuation;
            int i = c03221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03221.label = i - Integer.MIN_VALUE;
            } else {
                c03221 = new C03221(this, continuation);
            }
        } else {
            c03221 = new C03221(this, continuation);
        }
        Object objHandleRequest = c03221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03221.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objHandleRequest);
                ContainerApiManager containerApiManager = this.apiManager;
                String command = apiRequest.getCommand();
                ApiRequestPayload payload = apiRequest.getPayload();
                c03221.L$0 = this;
                c03221.L$1 = apiRequest;
                c03221.L$2 = hc;
                c03221.label = 1;
                objHandleRequest = containerApiManager.handleRequest(command, payload, hc, c03221);
                if (objHandleRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hc = (HC) c03221.L$2;
                apiRequest = (ApiRequest) c03221.L$1;
                this = (BaseNativeContainer) c03221.L$0;
                ResultKt.throwOnFailure(objHandleRequest);
            }
            ApiResponsePayload apiResponsePayload = (ApiResponsePayload) objHandleRequest;
            this.checkClose(apiResponsePayload);
            this.checkEventRegister(apiRequest, hc);
            this.checkEventUnregister(apiRequest);
            return new ApiResponse.Success(apiRequest.getRequestId(), apiRequest.getCommand(), apiResponsePayload);
        } catch (IxException e) {
            return new ApiResponse.Fail(apiRequest.getRequestId(), apiRequest.getCommand(), IxExceptionKt.toResponse(e));
        } catch (Exception e2) {
            return new ApiResponse.Fail(apiRequest.getRequestId(), apiRequest.getCommand(), IxExceptionKt.toResponse(IxExceptionKt.toIxException(e2)));
        }
    }

    private final void checkClose(ApiResponsePayload response) {
        if (response instanceof CloseResponse) {
            onCloseExperience();
        }
    }

    private final void checkEventRegister(ApiRequest<? extends ApiRequestPayload> request, HC context) {
        String eventCommand = request.getEventCommand();
        if (eventCommand != null) {
            Job jobLaunch$default = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new BaseNativeContainer$checkEventRegister$job$1(this, eventCommand, request, context, null), 3, (Object) null);
            EventHandler eventHandler = this.apiManager.getEventHandler(eventCommand);
            if (eventHandler == null) {
                return;
            }
            this.trackedEvents.put(request.getRequestId(), new EventTracker<>(eventHandler, jobLaunch$default));
        }
    }

    private final void checkEventUnregister(ApiRequest<? extends ApiRequestPayload> request) {
        EventTracker<?, ?, ?> eventTracker;
        ApiRequestPayload payload = request.getPayload();
        UnregisterEventRequest unregisterEventRequest = payload instanceof UnregisterEventRequest ? (UnregisterEventRequest) payload : null;
        if (unregisterEventRequest == null || (eventTracker = this.trackedEvents.get(unregisterEventRequest.getRequestId())) == null) {
            return;
        }
        cleanUpEvent(eventTracker);
        this.trackedEvents.remove(unregisterEventRequest.getRequestId());
    }

    private final void cleanUpEvent(EventTracker<?, ?, ?> tracker) {
        tracker.cleanUp();
    }
}
