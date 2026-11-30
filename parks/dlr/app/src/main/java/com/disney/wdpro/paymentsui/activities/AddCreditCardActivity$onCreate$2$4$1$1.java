package com.disney.wdpro.paymentsui.activities;

import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$4$1$1", f = "AddCreditCardActivity.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class AddCreditCardActivity$onCreate$2$4$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AddCreditCardActivity $this_run;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$4$1$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<FraudParameter[], Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, AddCreditCardActivity.class, "updateWalletViewModel", "updateWalletViewModel([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((FraudParameter[]) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(FraudParameter[] fraudParameterArr) {
            Intrinsics.checkNotNullParameter(fraudParameterArr, "p0");
            ((AddCreditCardActivity) ((CallableReference) this).receiver).updateWalletViewModel(fraudParameterArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddCreditCardActivity$onCreate$2$4$1$1(AddCreditCardActivity addCreditCardActivity, Continuation<? super AddCreditCardActivity$onCreate$2$4$1$1> continuation) {
        super(2, continuation);
        this.$this_run = addCreditCardActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddCreditCardActivity$onCreate$2$4$1$1(this.$this_run, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CardValidator cardValidator = CardValidator.INSTANCE;
            x xVarA = f0.a(this.$this_run);
            PaymentViewModel paymentViewModel = this.$this_run.payViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel = null;
            }
            this.label = 1;
            if (cardValidator.provideDeviceInfo(xVarA, paymentViewModel.getSessionToken(), new AnonymousClass1(this.$this_run), new FraudParameter[0], this) == coroutine_suspended) {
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

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
