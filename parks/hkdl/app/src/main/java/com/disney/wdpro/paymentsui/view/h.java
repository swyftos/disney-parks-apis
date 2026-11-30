package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np.x;
import r30.DisplayCard;
import t30.f0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/h;", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class h implements TextWatcher {
    final /* synthetic */ StoredValueSummaryView this$0;

    h(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        DisplayCard displayCard = this.this$0.card;
        x xVar = null;
        if ((displayCard != null ? displayCard.getIssuer() : null) == g30.b.SV) {
            g gVar = this.this$0.cvvValidator;
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gVar.setErrorMessage(f0.d(context, "payment_cvv_error"));
            x xVar2 = this.this$0.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            TextView textView = xVar2.cvvErrorMessage;
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(f0.d(context2, "payment_cvv_missing"));
        } else {
            g gVar2 = this.this$0.cvvValidator;
            Context context3 = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            gVar2.setErrorMessage(f0.d(context3, "payment_card_ean_error"));
            x xVar3 = this.this$0.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            TextView textView2 = xVar3.cvvErrorMessage;
            Context context4 = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView2.setText(f0.d(context4, "payment_card_ean_error"));
        }
        if (s != null && s.length() != 0) {
            this.this$0.cvvValidator.validate(s.toString());
            return;
        }
        x xVar4 = this.this$0.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar4;
        }
        xVar.cvvErrorMessage.setVisibility(0);
        this.this$0.cvvValidator.validate(String.valueOf(s));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        com.disney.wdpro.payments.models.c details;
        DisplayCard displayCard = this.this$0.card;
        if (displayCard == null || (details = displayCard.getDetails()) == null) {
            return;
        }
        details.Z(String.valueOf(s));
    }
}
