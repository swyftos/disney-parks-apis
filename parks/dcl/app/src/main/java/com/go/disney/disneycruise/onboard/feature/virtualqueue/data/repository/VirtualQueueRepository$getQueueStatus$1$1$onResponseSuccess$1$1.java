package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository;

import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VirtualQueueRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $it;
    final /* synthetic */ VirtualQueue $virtualQueue;
    int label;
    final /* synthetic */ VirtualQueueRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1(VirtualQueueRepository virtualQueueRepository, String str, VirtualQueue virtualQueue, Continuation<? super VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1> continuation) {
        super(2, continuation);
        this.this$0 = virtualQueueRepository;
        this.$it = str;
        this.$virtualQueue = virtualQueue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1(this.this$0, this.$it, this.$virtualQueue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            VirtualQueue queue = this.this$0.virtualQueueDao.getQueue(this.$it);
            this.$virtualQueue.setSortOrder(queue != null ? queue.getSortOrder() : 0);
            this.$virtualQueue.setId(queue != null ? queue.getId() : 0);
            this.this$0.virtualQueueDao.update(this.$virtualQueue);
            this.this$0.scheduleJob(this.$it);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
