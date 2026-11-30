package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/view/StoredValueSummaryView$appliedAmountValidator$1", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StoredValueSummaryView$appliedAmountValidator$1 extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ StoredValueSummaryView this$0;

    StoredValueSummaryView$appliedAmountValidator$1(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    public boolean validate(String input) {
        boolean zIsNotPositive;
        rm.x xVar = this.this$0.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        StoredValueSummaryView storedValueSummaryView = this.this$0;
        if (input == null || StringsKt.isBlank(input)) {
            zIsNotPositive = true;
        } else {
            try {
                zIsNotPositive = DoubleExtensionsKt.isNotPositive(Double.valueOf(Double.parseDouble(input)));
            } catch (NumberFormatException unused) {
                zIsNotPositive = true;
            }
        }
        if (input == null || StringsKt.isBlank(input) || zIsNotPositive) {
            xVar.appliedAmountInputTxt.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_active);
            Context context = storedValueSummaryView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strPaymentCopy = PaymentCopyTextKt.paymentCopy(context, "payment_amount_error");
            ((com.disney.wdpro.support.input.validation.a) this).errorMessage = strPaymentCopy;
            TextView textView = xVar.appliedAmountErrorLabel;
            textView.setText(strPaymentCopy);
            textView.setVisibility(0);
            return false;
        }
        DisplayCard displayCard = storedValueSummaryView.card;
        if (displayCard != null) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (cardValidator.isOrderAmountExceeded(displayCard)) {
                xVar.appliedAmountInputTxt.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_error);
                Context context2 = storedValueSummaryView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy(context2, "payment_order_exceeded_error");
                ((com.disney.wdpro.support.input.validation.a) this).errorMessage = strPaymentCopy2;
                TextView textView2 = xVar.appliedAmountErrorLabel;
                textView2.setText(strPaymentCopy2);
                textView2.setVisibility(0);
                storedValueSummaryView.getSummaryViewListener().onAppliedAmountError(displayCard);
                return false;
            }
            xVar.appliedAmountInputTxt.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_default);
            storedValueSummaryView.getSummaryViewListener().onAppliedAmountValidated(displayCard);
            if (cardValidator.isBalanceExceeded(displayCard)) {
                xVar.appliedAmountInputTxt.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_error);
                Context context3 = storedValueSummaryView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                String strPaymentCopy3 = PaymentCopyTextKt.paymentCopy(context3, "payment_balance_exceeded_error");
                ((com.disney.wdpro.support.input.validation.a) this).errorMessage = strPaymentCopy3;
                TextView textView3 = xVar.appliedAmountErrorLabel;
                textView3.setText(strPaymentCopy3);
                textView3.setVisibility(0);
                return false;
            }
            xVar.appliedAmountInputTxt.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_default);
            storedValueSummaryView.getSummaryViewListener().onAppliedAmountValidated(displayCard);
        }
        rm.x xVar3 = this.this$0.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.appliedAmountErrorLabel.setVisibility(8);
        return true;
    }
}
