package com.disney.cruise.disneycruise.repositories.mble;

import com.disney.cruise.disneycruise.network.mble.MBleRemoteResource;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MBleNASRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepositoryImpl;", "Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;", "remote", "Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResource;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "<init>", "(Lcom/disney/cruise/disneycruise/network/mble/MBleRemoteResource;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;)V", "getMBlContents", "Lkotlinx/coroutines/flow/Flow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MBleNASRepositoryImpl implements MBleNASRepository {
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final MBleRemoteResource remote;

    @Inject
    public MBleNASRepositoryImpl(MBleRemoteResource remote, CoroutineDispatcherProvider dispatcherProvider) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.remote = remote;
        this.dispatcherProvider = dispatcherProvider;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.mble.MBleNASRepositoryImpl$getMBlContents$2, reason: invalid class name */
    /* JADX INFO: compiled from: MBleNASRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.mble.MBleNASRepositoryImpl$getMBlContents$2", f = "MBleNASRepositoryImpl.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Resource<? extends Template42>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = MBleNASRepositoryImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Resource<? extends Template42>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Resource<Template42>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Resource<Template42>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final FlowCollector flowCollector = (FlowCollector) this.L$0;
                StateFlow<Resource<Template42>> resource = MBleNASRepositoryImpl.this.remote.getResource();
                FlowCollector<? super Resource<Template42>> flowCollector2 = new FlowCollector() { // from class: com.disney.cruise.disneycruise.repositories.mble.MBleNASRepositoryImpl.getMBlContents.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Resource<Template42>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Resource<Template42> resource2, Continuation<? super Unit> continuation) {
                        Object objEmit = flowCollector.emit(resource2, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (resource.collect(flowCollector2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.disney.cruise.disneycruise.repositories.mble.MBleNASRepository
    public Object getMBlContents(Continuation<? super Flow<? extends Resource<Template42>>> continuation) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(null)), this.dispatcherProvider.getIo());
    }
}
