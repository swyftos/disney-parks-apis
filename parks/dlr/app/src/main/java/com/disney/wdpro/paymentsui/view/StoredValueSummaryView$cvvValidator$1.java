package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/view/StoredValueSummaryView$cvvValidator$1", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StoredValueSummaryView$cvvValidator$1 extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ StoredValueSummaryView this$0;

    StoredValueSummaryView$cvvValidator$1(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    public boolean validate(String input) {
        TextView textView;
        boolean zValidateStoredCardSecCode = CardValidator.INSTANCE.validateStoredCardSecCode(this.this$0.card);
        rm.x xVar = null;
        if (zValidateStoredCardSecCode) {
            rm.x xVar2 = this.this$0.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            xVar2.cvvInputLabel.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_default);
            rm.x xVar3 = this.this$0.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            xVar3.cvvErrorMessage.setVisibility(4);
            rm.x xVar4 = this.this$0.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar4;
            }
            if (xVar.cvvInputLabel.getDirty()) {
                this.this$0.getSummaryViewListener().onCvvValidated(this.this$0.card);
            }
            return zValidateStoredCardSecCode;
        }
        rm.x xVar5 = this.this$0.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        xVar5.cvvInputLabel.setBackgroundResource(com.disney.wdpro.d.dpay_hyperion_input_box_error);
        DisplayCard displayCard = this.this$0.card;
        if ((displayCard != null ? displayCard.getIssuer() : null) == IssuerNameEnum.SV) {
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((com.disney.wdpro.support.input.validation.a) this).errorMessage = PaymentCopyTextKt.paymentCopy(context, "payment_cvv_error");
            rm.x xVar6 = this.this$0.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar6;
            }
            textView = xVar.cvvErrorMessage;
            textView.setVisibility(0);
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_cvv_missing"));
        } else {
            Context context3 = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ((com.disney.wdpro.support.input.validation.a) this).errorMessage = PaymentCopyTextKt.paymentCopy(context3, "payment_card_ean_error");
            rm.x xVar7 = this.this$0.binding;
            if (xVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar7;
            }
            textView = xVar.cvvErrorMessage;
            textView.setVisibility(0);
            Context context4 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView.setText(PaymentCopyTextKt.paymentCopy(context4, "payment_card_ean_error"));
        }
        Intrinsics.checkNotNull(textView);
        return zValidateStoredCardSecCode;
    }
}
