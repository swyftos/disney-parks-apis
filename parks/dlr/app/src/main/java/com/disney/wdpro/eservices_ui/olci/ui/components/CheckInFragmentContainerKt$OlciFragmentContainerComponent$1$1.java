package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInFragmentContainerKt$OlciFragmentContainerComponent$1$1", f = "CheckInFragmentContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInFragmentContainerKt$OlciFragmentContainerComponent$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $pageKey;
    final /* synthetic */ String $reservationNumber;
    final /* synthetic */ ResortCheckInViewmodel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInFragmentContainerKt$OlciFragmentContainerComponent$1$1(ResortCheckInViewmodel resortCheckInViewmodel, String str, String str2, Continuation<? super CheckInFragmentContainerKt$OlciFragmentContainerComponent$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = resortCheckInViewmodel;
        this.$pageKey = str;
        this.$reservationNumber = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInFragmentContainerKt$OlciFragmentContainerComponent$1$1(this.$viewModel, this.$pageKey, this.$reservationNumber, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$viewModel.onCreate(this.$pageKey, this.$reservationNumber);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
