package com.disney.wdpro.paymentsui.fragments;

import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment$openWallet$1", f = "PaymentCheckoutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class PaymentCheckoutFragment$openWallet$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $open;
    int label;
    final /* synthetic */ PaymentCheckoutFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentCheckoutFragment$openWallet$1(PaymentCheckoutFragment paymentCheckoutFragment, boolean z, Continuation<? super PaymentCheckoutFragment$openWallet$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentCheckoutFragment;
        this.$open = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentCheckoutFragment$openWallet$1(this.this$0, this.$open, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        LinearLayout linearLayout;
        String creditContentByKey;
        rm.l lVar;
        TextView textView;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        Button button;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        rm.l lVar2 = this.this$0.get_binding();
        int i = 8;
        if (lVar2 != null && (linearLayout5 = lVar2.walletErrorLayout) != null) {
            linearLayout5.setVisibility(CardValidator.INSTANCE.getWalletLookupError() ? 0 : 8);
        }
        rm.l lVar3 = this.this$0.get_binding();
        if (lVar3 != null && (linearLayout4 = lVar3.walletReloadIndicator) != null) {
            linearLayout4.setVisibility(CardValidator.INSTANCE.getWalletMergeFlowCompleted() ? 0 : 8);
        }
        rm.l lVar4 = this.this$0.get_binding();
        if (lVar4 != null && (button = lVar4.addCreditCardToWalletButton) != null) {
            button.setVisibility(this.this$0.showAddCreditButton() ? 0 : 8);
        }
        rm.l lVar5 = this.this$0.get_binding();
        if (lVar5 != null && (linearLayout3 = lVar5.displayCreditCardLayout) != null) {
            linearLayout3.setVisibility(this.$open ? 8 : 0);
        }
        rm.l lVar6 = this.this$0.get_binding();
        if (lVar6 != null && (linearLayout2 = lVar6.displayWalletCardsLayout) != null) {
            linearLayout2.setVisibility(this.$open ? 0 : 8);
        }
        rm.l lVar7 = this.this$0.get_binding();
        if (lVar7 != null && (linearLayout = lVar7.walletPartialFailureLayout) != null) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (cardValidator.getWalletPartialError()) {
                ContentCopyData contentCopyData = cardValidator.getContentCopyData();
                if (contentCopyData != null && (creditContentByKey = ContentCopyHelperKt.getCreditContentByKey(contentCopyData, PaymentsConstants.WALLET_RELOAD_PARTIAL_ERROR)) != null && (lVar = this.this$0.get_binding()) != null && (textView = lVar.walletPartialFailureLabel) != null) {
                    textView.setText(creditContentByKey);
                }
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
        if (this.$open) {
            PaymentCheckoutFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onReadyToProcess(false, CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
