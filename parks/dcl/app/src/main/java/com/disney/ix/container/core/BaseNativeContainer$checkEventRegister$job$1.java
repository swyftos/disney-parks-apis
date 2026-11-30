package com.disney.ix.container.core;

import com.disney.ix.sdk.api.core.ApiRequest;
import com.disney.ix.sdk.api.core.ApiRequestPayload;
import com.disney.ix.sdk.api.core.ApiResponse;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.disney.ix.sdk.api.core.exception.IxException;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: BaseNativeContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u0004\"\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006*\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "D", "C", "Lcom/disney/ix/container/core/NativeContainerConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1", f = "BaseNativeContainer.kt", i = {}, l = {263, 264}, m = "invokeSuspend", n = {}, s = {})
final class BaseNativeContainer$checkEventRegister$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: Incorrect field signature: THC; */
    final /* synthetic */ HandlerContext $context;
    final /* synthetic */ String $eventCommand;
    final /* synthetic */ ApiRequest<ApiRequestPayload> $request;
    int label;
    final /* synthetic */ BaseNativeContainer<HC, D, C> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lcom/disney/ix/container/core/BaseNativeContainer<THC;TD;TC;>;Ljava/lang/String;Lcom/disney/ix/sdk/api/core/ApiRequest<+Lcom/disney/ix/sdk/api/core/ApiRequestPayload;>;THC;Lkotlin/coroutines/Continuation<-Lcom/disney/ix/container/core/BaseNativeContainer$checkEventRegister$job$1;>;)V */
    BaseNativeContainer$checkEventRegister$job$1(BaseNativeContainer baseNativeContainer, String str, ApiRequest apiRequest, HandlerContext handlerContext, Continuation continuation) {
        super(2, continuation);
        this.this$0 = baseNativeContainer;
        this.$eventCommand = str;
        this.$request = apiRequest;
        this.$context = handlerContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseNativeContainer$checkEventRegister$job$1(this.this$0, this.$eventCommand, this.$request, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseNativeContainer$checkEventRegister$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (((kotlinx.coroutines.flow.Flow) r7).collect(r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IxException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ContainerApiManager containerApiManager = ((BaseNativeContainer) this.this$0).apiManager;
            String str = this.$eventCommand;
            ApiRequestPayload payload = this.$request.getPayload();
            HandlerContext handlerContext = this.$context;
            this.label = 1;
            obj = containerApiManager.handleEvent(str, payload, handlerContext, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$request, this.$eventCommand, this.this$0);
        this.label = 2;
    }

    /* JADX INFO: renamed from: com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseNativeContainer.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u0004\"\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u008a@¢\u0006\u0004\b\t\u0010\n"}, d2 = {"<anonymous>", "", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "D", "C", "Lcom/disney/ix/container/core/NativeContainerConfig;", "eventData", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "emit", "(Lcom/disney/ix/sdk/api/core/ApiResponsePayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @Instrumented
    @SourceDebugExtension({"SMAP\nBaseNativeContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNativeContainer.kt\ncom/disney/ix/container/core/BaseNativeContainer$checkEventRegister$job$1$1\n+ 2 Serializer.kt\ncom/disney/ix/sdk/api/core/serializer/SerializerKt\n*L\n1#1,309:1\n30#2:310\n*S KotlinDebug\n*F\n+ 1 BaseNativeContainer.kt\ncom/disney/ix/container/core/BaseNativeContainer$checkEventRegister$job$1$1\n*L\n272#1:310\n*E\n"})
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ String $eventCommand;
        final /* synthetic */ ApiRequest<ApiRequestPayload> $request;
        final /* synthetic */ BaseNativeContainer<HC, D, C> this$0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(ApiRequest<? extends ApiRequestPayload> apiRequest, String str, BaseNativeContainer<HC, D, C> baseNativeContainer) {
            this.$request = apiRequest;
            this.$eventCommand = str;
            this.this$0 = baseNativeContainer;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1$1, com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1$1<T>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v1, types: [com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1$1] */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v6 */
        public final Object emit(ApiResponsePayload apiResponsePayload, Continuation<? super Unit> continuation) {
            BaseNativeContainer$checkEventRegister$job$1$1$emit$1 baseNativeContainer$checkEventRegister$job$1$1$emit$1;
            if (continuation instanceof BaseNativeContainer$checkEventRegister$job$1$1$emit$1) {
                baseNativeContainer$checkEventRegister$job$1$1$emit$1 = (BaseNativeContainer$checkEventRegister$job$1$1$emit$1) continuation;
                int i = baseNativeContainer$checkEventRegister$job$1$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    baseNativeContainer$checkEventRegister$job$1$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    baseNativeContainer$checkEventRegister$job$1$1$emit$1 = new BaseNativeContainer$checkEventRegister$job$1$1$emit$1(this, continuation);
                }
            } else {
                baseNativeContainer$checkEventRegister$job$1$1$emit$1 = new BaseNativeContainer$checkEventRegister$job$1$1$emit$1(this, continuation);
            }
            Object obj = baseNativeContainer$checkEventRegister$job$1$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = baseNativeContainer$checkEventRegister$job$1$1$emit$1.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String json = this.this$0.serializer.toJson(new ApiResponse.Success(this.$request.getRequestId(), this.$eventCommand, apiResponsePayload), ApiResponse.class);
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C01301 c01301 = new C01301(this.this$0, json, null);
                    baseNativeContainer$checkEventRegister$job$1$1$emit$1.L$0 = this;
                    baseNativeContainer$checkEventRegister$job$1$1$emit$1.label = 1;
                    Object objWithContext = BuildersKt.withContext(main, c01301, baseNativeContainer$checkEventRegister$job$1$1$emit$1);
                    this = objWithContext;
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z = (AnonymousClass1<T>) ((AnonymousClass1) baseNativeContainer$checkEventRegister$job$1$1$emit$1.L$0);
                    ResultKt.throwOnFailure(obj);
                    this = z;
                }
            } catch (Exception unused) {
                LogInstrumentation.e(this.this$0.tag, "Unable to convert response to json");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((ApiResponsePayload) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX INFO: renamed from: com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BaseNativeContainer.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u0004\"\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006*\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "HC", "Lcom/disney/ix/sdk/api/core/handler/HandlerContext;", "D", "C", "Lcom/disney/ix/container/core/NativeContainerConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.ix.container.core.BaseNativeContainer$checkEventRegister$job$1$1$1", f = "BaseNativeContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $json;
            int label;
            final /* synthetic */ BaseNativeContainer<HC, D, C> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01301(BaseNativeContainer<HC, D, C> baseNativeContainer, String str, Continuation<? super C01301> continuation) {
                super(2, continuation);
                this.this$0 = baseNativeContainer;
                this.$json = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01301(this.this$0, this.$json, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.eventToContainer(this.$json);
                return Unit.INSTANCE;
            }
        }
    }
}
