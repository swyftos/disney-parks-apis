package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np.v;
import r30.DisplayCard;
import t30.f0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/a;", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ CreditCardSummaryView this$0;

    a(CreditCardSummaryView creditCardSummaryView) {
        this.this$0 = creditCardSummaryView;
    }

    public boolean validate(String input) {
        t30.e eVar = t30.e.INSTANCE;
        DisplayCard displayCard = this.this$0.card;
        v vVar = null;
        boolean zF0 = eVar.F0(input, displayCard != null ? displayCard.getIssuer() : null);
        if (!zF0) {
            v vVar2 = this.this$0.binding;
            if (vVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar2 = null;
            }
            LinearLayout linearLayout = vVar2.cvvLayout;
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.setContentDescription(f0.d(context, "payment_enter_security_code_content_invalid_empty"));
            v vVar3 = this.this$0.binding;
            if (vVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar3 = null;
            }
            vVar3.cvvInputLabel.setBackgroundResource(pm.d.dpay_hyperion_input_box_error);
            v vVar4 = this.this$0.binding;
            if (vVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar = vVar4;
            }
            TextView textView = vVar.cvvErrorMessage;
            textView.setVisibility(0);
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(f0.d(context2, "payment_cvv_error"));
            Intrinsics.checkNotNull(textView);
            return zF0;
        }
        v vVar5 = this.this$0.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.cvvInputLabel.setBackgroundResource(pm.d.dpay_hyperion_input_box_default);
        v vVar6 = this.this$0.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        LinearLayout linearLayout2 = vVar6.cvvLayout;
        Context context3 = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        linearLayout2.setContentDescription(f0.d(context3, "payment_enter_security_code_content_valid"));
        v vVar7 = this.this$0.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        vVar7.cvvErrorMessage.setVisibility(4);
        v vVar8 = this.this$0.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar8;
        }
        if (vVar.cvvInputLabel.getDirty()) {
            this.this$0.getSummaryViewListener().d();
        }
        return zF0;
    }
}
