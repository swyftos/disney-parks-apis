package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np.v;
import r30.DisplayCard;
import t30.f0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/b;", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/CreditCardSummaryView$cvvWatcher$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,438:1\n1#2:439\n*E\n"})
public final class b implements TextWatcher {
    final /* synthetic */ CreditCardSummaryView this$0;

    b(CreditCardSummaryView creditCardSummaryView) {
        this.this$0 = creditCardSummaryView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        if (s == null || s.length() == 0) {
            v vVar = this.this$0.binding;
            v vVar2 = null;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar = null;
            }
            LinearLayout linearLayout = vVar.cvvLayout;
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.setContentDescription(f0.d(context, "payment_enter_security_code_content_invalid_empty"));
            a aVar = this.this$0.cvvValidator;
            Context context2 = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            aVar.setErrorMessage(f0.d(context2, "payment_cvv_error"));
            v vVar3 = this.this$0.binding;
            if (vVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar2 = vVar3;
            }
            TextView textView = vVar2.cvvErrorMessage;
            textView.setVisibility(0);
            Context context3 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView.setText(f0.d(context3, "payment_cvv_missing"));
            this.this$0.cvvValidator.validate(String.valueOf(s));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        com.disney.wdpro.payments.models.c details;
        DisplayCard displayCard = this.this$0.card;
        if (displayCard != null && (details = displayCard.getDetails()) != null) {
            details.Z(String.valueOf(s));
        }
        DisplayCard displayCard2 = this.this$0.card;
        if (displayCard2 != null) {
            this.this$0.getSummaryViewListener().a(displayCard2);
        }
    }
}
