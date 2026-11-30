package com.disney.wdpro.paymentsui.view;

import com.disney.wdpro.R$drawable;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$string;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.xdatavalidation.packet.ValidateElement;

/* JADX INFO: compiled from: StoredValueSummaryView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/view/StoredValueSummaryView$appliedAmountValidator$1", "Lcom/disney/wdpro/support/input/validation/AbstractValidator;", "", "input", "", ValidateElement.ELEMENT, "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StoredValueSummaryView$appliedAmountValidator$1 extends AbstractValidator {
    final /* synthetic */ StoredValueSummaryView this$0;

    StoredValueSummaryView$appliedAmountValidator$1(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) {
        boolean zIsNotPositive = (input == null || StringsKt.isBlank(input)) ? true : DoubleExtensionsKt.isNotPositive(Double.valueOf(Double.parseDouble(input)));
        if (input != null && !StringsKt.isBlank(input) && !zIsNotPositive) {
            DisplayCard displayCard = this.this$0.card;
            if (displayCard != null) {
                StoredValueSummaryView storedValueSummaryView = this.this$0;
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (!cardValidator.isOrderAmountExceeded(displayCard)) {
                    ((DisneyEditText) storedValueSummaryView._$_findCachedViewById(R$id.appliedAmountInputTxt)).setBackgroundResource(R$drawable.white_box_gray_border);
                    storedValueSummaryView.getSummaryViewListener().onAppliedAmountValidated(displayCard);
                    if (!cardValidator.isBalanceExceeded(displayCard)) {
                        ((DisneyEditText) storedValueSummaryView._$_findCachedViewById(R$id.appliedAmountInputTxt)).setBackgroundResource(R$drawable.white_box_gray_border);
                        storedValueSummaryView.getSummaryViewListener().onAppliedAmountValidated(displayCard);
                    } else {
                        ((DisneyEditText) storedValueSummaryView._$_findCachedViewById(R$id.appliedAmountInputTxt)).setBackgroundResource(R$drawable.white_box_blue_border);
                        this.errorMessage = storedValueSummaryView.getResources().getString(R$string.payment_balance_exceeded_error);
                        return false;
                    }
                } else {
                    ((DisneyEditText) storedValueSummaryView._$_findCachedViewById(R$id.appliedAmountInputTxt)).setBackgroundResource(R$drawable.white_box_blue_border);
                    this.errorMessage = storedValueSummaryView.getResources().getString(R$string.payment_order_exceeded_error);
                    return false;
                }
            }
            return true;
        }
        ((DisneyEditText) this.this$0._$_findCachedViewById(R$id.appliedAmountInputTxt)).setBackgroundResource(R$drawable.white_box_blue_border);
        this.errorMessage = this.this$0.getResources().getString(R$string.payment_amount_error);
        return false;
    }
}
