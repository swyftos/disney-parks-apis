package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import np.x;
import r30.DisplayCard;
import t30.f0;
import t30.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/e;", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class e extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ StoredValueSummaryView this$0;

    e(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    public boolean validate(String input) {
        boolean zB;
        x xVar = this.this$0.binding;
        x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        StoredValueSummaryView storedValueSummaryView = this.this$0;
        if (input == null || StringsKt.isBlank(input)) {
            zB = true;
        } else {
            try {
                zB = k.b(Double.valueOf(Double.parseDouble(input)));
            } catch (NumberFormatException unused) {
                zB = true;
            }
        }
        if (input == null || StringsKt.isBlank(input) || zB) {
            xVar.appliedAmountInputTxt.setBackgroundResource(pm.d.dpay_hyperion_input_box_active);
            Context context = storedValueSummaryView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strD = f0.d(context, "payment_amount_error");
            ((com.disney.wdpro.support.input.validation.a) this).errorMessage = strD;
            TextView textView = xVar.appliedAmountErrorLabel;
            textView.setText(strD);
            textView.setVisibility(0);
            return false;
        }
        DisplayCard displayCard = storedValueSummaryView.card;
        if (displayCard != null) {
            t30.e eVar = t30.e.INSTANCE;
            if (eVar.S(displayCard)) {
                xVar.appliedAmountInputTxt.setBackgroundResource(pm.d.dpay_hyperion_input_box_error);
                Context context2 = storedValueSummaryView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                String strD2 = f0.d(context2, "payment_order_exceeded_error");
                ((com.disney.wdpro.support.input.validation.a) this).errorMessage = strD2;
                TextView textView2 = xVar.appliedAmountErrorLabel;
                textView2.setText(strD2);
                textView2.setVisibility(0);
                storedValueSummaryView.getSummaryViewListener().c(displayCard);
                return false;
            }
            xVar.appliedAmountInputTxt.setBackgroundResource(pm.d.dpay_hyperion_input_box_default);
            storedValueSummaryView.getSummaryViewListener().b(displayCard);
            if (eVar.Q(displayCard)) {
                xVar.appliedAmountInputTxt.setBackgroundResource(pm.d.dpay_hyperion_input_box_error);
                Context context3 = storedValueSummaryView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                String strD3 = f0.d(context3, "payment_balance_exceeded_error");
                ((com.disney.wdpro.support.input.validation.a) this).errorMessage = strD3;
                TextView textView3 = xVar.appliedAmountErrorLabel;
                textView3.setText(strD3);
                textView3.setVisibility(0);
                return false;
            }
            xVar.appliedAmountInputTxt.setBackgroundResource(pm.d.dpay_hyperion_input_box_default);
            storedValueSummaryView.getSummaryViewListener().b(displayCard);
        }
        x xVar3 = this.this$0.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.appliedAmountErrorLabel.setVisibility(8);
        return true;
    }
}
