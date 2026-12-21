package com.disney.wdpro.paymentsui.activities;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AddCreditCardActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$4$1$1", f = "AddCreditCardActivity.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
final class AddCreditCardActivity$onCreate$2$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AddCreditCardActivity $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddCreditCardActivity$onCreate$2$4$1$1(AddCreditCardActivity addCreditCardActivity, Continuation<? super AddCreditCardActivity$onCreate$2$4$1$1> continuation) {
        super(2, continuation);
        this.$this_run = addCreditCardActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddCreditCardActivity$onCreate$2$4$1$1(this.$this_run, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddCreditCardActivity$onCreate$2$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws UninitializedPropertyAccessException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CardValidator cardValidator = CardValidator.INSTANCE;
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.$this_run);
            PaymentViewModel paymentViewModel = this.$this_run.payViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel = null;
            }
            this.label = 1;
            if (cardValidator.provideDeviceInfo(lifecycleScope, paymentViewModel.getSessionToken(), new AnonymousClass1(this.$this_run), new FraudParameter[0], this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$4$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AddCreditCardActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<FraudParameter[], Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, AddCreditCardActivity.class, "updateWalletViewModel", "updateWalletViewModel([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FraudParameter[] fraudParameterArr) throws UninitializedPropertyAccessException {
            invoke2(fraudParameterArr);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(FraudParameter[] p0) throws UninitializedPropertyAccessException {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((AddCreditCardActivity) this.receiver).updateWalletViewModel(p0);
        }
    }
}
