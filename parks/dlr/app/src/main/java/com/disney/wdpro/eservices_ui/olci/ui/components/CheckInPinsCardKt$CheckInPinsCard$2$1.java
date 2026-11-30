package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsValidationInput;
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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInPinsCardKt$CheckInPinsCard$2$1", f = "CheckInPinsCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInPinsCardKt$CheckInPinsCard$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ m0.a $pinSectionBringIntoViewRequester;
    final /* synthetic */ PinsValidationInput $resultLabel;
    final /* synthetic */ kotlinx.coroutines.p0 $scope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInPinsCardKt$CheckInPinsCard$2$1(PinsValidationInput pinsValidationInput, kotlinx.coroutines.p0 p0Var, m0.a aVar, Continuation<? super CheckInPinsCardKt$CheckInPinsCard$2$1> continuation) {
        super(2, continuation);
        this.$resultLabel = pinsValidationInput;
        this.$scope = p0Var;
        this.$pinSectionBringIntoViewRequester = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInPinsCardKt$CheckInPinsCard$2$1(this.$resultLabel, this.$scope, this.$pinSectionBringIntoViewRequester, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PinsValidationInput pinsValidationInput = this.$resultLabel;
        if ((pinsValidationInput instanceof PinsValidationInput.ErrorPin) || (pinsValidationInput instanceof PinsValidationInput.SuccessPin)) {
            CheckInPinsCardKt.CheckInPinsCard$scrollPinSectionIntoView(this.$scope, this.$pinSectionBringIntoViewRequester);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
