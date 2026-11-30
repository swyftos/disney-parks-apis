package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInArguments;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CheckInViewModel;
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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt$CheckInScreen$1$1", f = "CheckInScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInScreenKt$CheckInScreen$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ CheckInArguments $checkInArguments;
    final /* synthetic */ CheckInViewModel $checkInViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInScreenKt$CheckInScreen$1$1(CheckInViewModel checkInViewModel, CheckInArguments checkInArguments, Continuation<? super CheckInScreenKt$CheckInScreen$1$1> continuation) {
        super(2, continuation);
        this.$checkInViewModel = checkInViewModel;
        this.$checkInArguments = checkInArguments;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInScreenKt$CheckInScreen$1$1(this.$checkInViewModel, this.$checkInArguments, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CheckInViewModel.fetchCheckInDataMain$default(this.$checkInViewModel, this.$checkInArguments, false, false, 6, null);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
