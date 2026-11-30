package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.GetOlciCopiesUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel$fetchCheckInDataMain$2$copiesDeferred$1", f = "CheckInViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInViewModel$fetchCheckInDataMain$2$copiesDeferred$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends CheckInStaticCopies>>, Object> {
    int label;
    final /* synthetic */ CheckInViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInViewModel$fetchCheckInDataMain$2$copiesDeferred$1(CheckInViewModel checkInViewModel, Continuation<? super CheckInViewModel$fetchCheckInDataMain$2$copiesDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = checkInViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInViewModel$fetchCheckInDataMain$2$copiesDeferred$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objM241invokeIoAF18A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            GetOlciCopiesUseCase getOlciCopiesUseCase = this.this$0.getOlciCopiesUseCase;
            this.label = 1;
            objM241invokeIoAF18A = getOlciCopiesUseCase.m241invokeIoAF18A(this);
            if (objM241invokeIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM241invokeIoAF18A = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objM241invokeIoAF18A);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<CheckInStaticCopies>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
