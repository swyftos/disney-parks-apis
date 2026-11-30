package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountValidator$1", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StoredValueTileView$appliedAmountValidator$1 extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ StoredValueTileView this$0;

    StoredValueTileView$appliedAmountValidator$1(StoredValueTileView storedValueTileView) {
        this.this$0 = storedValueTileView;
    }

    public boolean validate(String input) {
        double dRound;
        DisplayCard displayCard = this.this$0.card;
        if (displayCard != null) {
            displayCard.setTouched(true);
        }
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((com.disney.wdpro.support.input.validation.a) this).errorMessage = PaymentCopyTextKt.paymentCopy(context, "payment_applied_value_hint");
        if (input != null) {
            try {
                dRound = DoubleExtensionsKt.round(Double.parseDouble(input), 2);
            } catch (NumberFormatException unused) {
                dRound = 0.0d;
            }
        } else {
            dRound = 0.0d;
        }
        DisplayCard displayCard2 = this.this$0.card;
        if (displayCard2 == null) {
            return false;
        }
        StoredValueTileView storedValueTileView = this.this$0;
        if (dRound == 0.0d) {
            StoredValueTileView.StoredValueTileViewListener tileViewListener = storedValueTileView.getTileViewListener();
            Context context2 = storedValueTileView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            tileViewListener.onAppliedAmountError(displayCard2, PaymentCopyTextKt.paymentCopy(context2, "payment_value_applied_invalid_error"));
            return false;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.isOrderAmountExceeded(displayCard2)) {
            StoredValueTileView.StoredValueTileViewListener tileViewListener2 = storedValueTileView.getTileViewListener();
            Context context3 = storedValueTileView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            tileViewListener2.onAppliedAmountError(displayCard2, PaymentCopyTextKt.paymentCopy(context3, "payment_value_applied_overage_error"));
            return false;
        }
        if (!cardValidator.isBalanceExceeded(displayCard2)) {
            storedValueTileView.getTileViewListener().onAppliedAmountValidated(displayCard2);
            return true;
        }
        StoredValueTileView.StoredValueTileViewListener tileViewListener3 = storedValueTileView.getTileViewListener();
        Context context4 = storedValueTileView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        tileViewListener3.onAppliedAmountError(displayCard2, PaymentCopyTextKt.paymentCopy(context4, "payment_value_applied_balance_error"));
        return false;
    }
}
