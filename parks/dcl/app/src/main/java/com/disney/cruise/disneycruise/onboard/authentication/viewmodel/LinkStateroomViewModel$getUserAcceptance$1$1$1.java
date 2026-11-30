package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LinkStateroomViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel$getUserAcceptance$1$1$1", f = "LinkStateroomViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
final class LinkStateroomViewModel$getUserAcceptance$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LinkStateroomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LinkStateroomViewModel$getUserAcceptance$1$1$1(LinkStateroomViewModel linkStateroomViewModel, Continuation<? super LinkStateroomViewModel$getUserAcceptance$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = linkStateroomViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LinkStateroomViewModel$getUserAcceptance$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LinkStateroomViewModel$getUserAcceptance$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LinkStateroomViewModel linkStateroomViewModel = this.this$0;
            this.label = 1;
            if (linkStateroomViewModel.fetchChildPermission(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
