package com.disney.cruise.disneycruise.network.mble;

import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MBleRemoteResourceImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResourceImpl;", "Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResource;", "mBleClient", "Lcom/disney/cruise/disneycruise/network/mble/MBleNASApiClient;", "<init>", "(Lcom/disney/cruise/disneycruise/network/mble/MBleNASApiClient;)V", "_resource", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "resource", "Lkotlinx/coroutines/flow/StateFlow;", "getResource", "()Lkotlinx/coroutines/flow/StateFlow;", "getMBleUiResource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMBleUiResourceWrapper", "", "callback", "Lkotlin/Function1;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MBleRemoteResourceImpl implements MBleRemoteResource {
    private final MutableStateFlow<Resource<Template42>> _resource;
    private final MBleNASApiClient mBleClient;
    private final StateFlow<Resource<Template42>> resource;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.network.mble.MBleRemoteResourceImpl$getMBleUiResource$1, reason: invalid class name */
    /* JADX INFO: compiled from: MBleRemoteResourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.network.mble.MBleRemoteResourceImpl", f = "MBleRemoteResourceImpl.kt", i = {0}, l = {25}, m = "getMBleUiResource", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MBleRemoteResourceImpl.this.getMBleUiResource(this);
        }
    }

    @Inject
    public MBleRemoteResourceImpl(MBleNASApiClient mBleClient) {
        Intrinsics.checkNotNullParameter(mBleClient, "mBleClient");
        this.mBleClient = mBleClient;
        MutableStateFlow<Resource<Template42>> MutableStateFlow = StateFlowKt.MutableStateFlow(new Resource.Loading());
        this._resource = MutableStateFlow;
        this.resource = MutableStateFlow;
    }

    @Override // com.disney.cruise.disneycruise.network.mble.MBleRemoteResource
    public StateFlow<Resource<Template42>> getResource() {
        return this.resource;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:19:0x004b, B:21:0x005b, B:26:0x0063, B:27:0x0076), top: B:43:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object getMBleUiResource(Continuation<? super Resource<Template42>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object error;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object mBleUiResource = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mBleUiResource);
            MBleNASApiClient mBleNASApiClient = this.mBleClient;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            mBleUiResource = mBleNASApiClient.getMBleUiResource(anonymousClass1);
            if (mBleUiResource == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (MBleRemoteResourceImpl) anonymousClass1.L$0;
            ResultKt.throwOnFailure(mBleUiResource);
        }
        Resource resource = (Resource) mBleUiResource;
        if (resource instanceof Resource.Success) {
            try {
                Template templateFromJson = GenericSectionsMapper.getTemplateFromJson(String.valueOf(((Resource.Success) resource).getData()));
                if (templateFromJson != null) {
                    if (!(templateFromJson instanceof Template42)) {
                        templateFromJson = null;
                    }
                    if (templateFromJson != null) {
                        this._resource.setValue(new Resource.Success((Template42) templateFromJson));
                        error = new Resource.Success(templateFromJson);
                    } else {
                        error = new Resource.Error("Template42 is null");
                    }
                } else {
                    error = new Resource.Error("Template42 is null");
                }
                return error;
            } catch (Exception e) {
                return new Resource.Error(e.getLocalizedMessage());
            }
        }
        if (resource instanceof Resource.Error) {
            return new Resource.Error(((Resource.Error) resource).getMessage());
        }
        if (resource instanceof Resource.Loading) {
            return new Resource.Loading();
        }
        return new Resource.Error("Unknown error");
    }

    @Override // com.disney.cruise.disneycruise.network.mble.MBleRemoteResource
    public void getMBleUiResourceWrapper(Function1<? super Resource<Template42>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default(null, 1, null))), null, null, new C11611(callback, null), 3, null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.network.mble.MBleRemoteResourceImpl$getMBleUiResourceWrapper$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MBleRemoteResourceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.network.mble.MBleRemoteResourceImpl$getMBleUiResourceWrapper$1", f = "MBleRemoteResourceImpl.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    static final class C11611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Resource<Template42>, Unit> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11611(Function1<? super Resource<Template42>, Unit> function1, Continuation<? super C11611> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MBleRemoteResourceImpl.this.new C11611(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MBleRemoteResourceImpl mBleRemoteResourceImpl = MBleRemoteResourceImpl.this;
                this.label = 1;
                obj = mBleRemoteResourceImpl.getMBleUiResource(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.invoke((Resource) obj);
            return Unit.INSTANCE;
        }
    }
}
