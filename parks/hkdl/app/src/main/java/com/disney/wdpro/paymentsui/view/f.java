package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import np.x;
import r30.DisplayCard;
import t30.f0;
import t30.k;
import t30.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\t\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/f;", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "chars", "before", "onTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class f implements TextWatcher {
    final /* synthetic */ StoredValueSummaryView this$0;

    f(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        x xVar = this.this$0.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.u();
        x xVar2 = this.this$0.binding;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar2 = null;
        }
        TextView textView = xVar2.appliedAmountErrorLabel;
        x xVar3 = this.this$0.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        int i = 0;
        if (xVar3.appliedAmountInputTxt.C()) {
            x xVar4 = this.this$0.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar4 = null;
            }
            DpayHyperionCheckBox dpayHyperionCheckBox = xVar4.giftCardSelectCardChkBx;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox, "giftCardSelectCardChkBx");
            u.f(dpayHyperionCheckBox, true, false, 2, null);
            i = 8;
        } else {
            if (s == null || StringsKt.isBlank(s)) {
                x xVar5 = this.this$0.binding;
                if (xVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar5 = null;
                }
                TextView textView2 = xVar5.appliedAmountErrorLabel;
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView2.setText(f0.d(context, "payment_amount_error"));
            }
            x xVar6 = this.this$0.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar6 = null;
            }
            DpayHyperionCheckBox dpayHyperionCheckBox2 = xVar6.giftCardSelectCardChkBx;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox2, "giftCardSelectCardChkBx");
            u.f(dpayHyperionCheckBox2, false, false, 2, null);
        }
        textView.setVisibility(i);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence chars, int start, int before, int count) {
        DisplayCard displayCard;
        double dC;
        if (chars != null) {
            StoredValueSummaryView storedValueSummaryView = this.this$0;
            if (chars.length() <= 0 || (displayCard = storedValueSummaryView.card) == null) {
                return;
            }
            displayCard.A(true);
            displayCard.x(displayCard.getAppliedAmount());
            try {
                dC = k.c(Double.parseDouble(chars.toString()), 2);
            } catch (NumberFormatException unused) {
                dC = 0.0d;
            }
            displayCard.t(dC);
            displayCard.s(true);
        }
    }
}
