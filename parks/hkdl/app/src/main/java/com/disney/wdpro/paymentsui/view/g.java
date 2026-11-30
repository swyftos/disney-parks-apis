package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np.x;
import r30.DisplayCard;
import t30.f0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/g;", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class g extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ StoredValueSummaryView this$0;

    g(StoredValueSummaryView storedValueSummaryView) {
        this.this$0 = storedValueSummaryView;
    }

    public boolean validate(String input) {
        TextView textView;
        boolean zH0 = t30.e.INSTANCE.H0(this.this$0.card);
        x xVar = null;
        if (zH0) {
            x xVar2 = this.this$0.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            xVar2.cvvInputLabel.setBackgroundResource(pm.d.dpay_hyperion_input_box_default);
            x xVar3 = this.this$0.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            xVar3.cvvErrorMessage.setVisibility(4);
            x xVar4 = this.this$0.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar4;
            }
            if (xVar.cvvInputLabel.getDirty()) {
                this.this$0.getSummaryViewListener().d(this.this$0.card);
            }
            return zH0;
        }
        x xVar5 = this.this$0.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        xVar5.cvvInputLabel.setBackgroundResource(pm.d.dpay_hyperion_input_box_error);
        DisplayCard displayCard = this.this$0.card;
        if ((displayCard != null ? displayCard.getIssuer() : null) == g30.b.SV) {
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((com.disney.wdpro.support.input.validation.a) this).errorMessage = f0.d(context, "payment_cvv_error");
            x xVar6 = this.this$0.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar6;
            }
            textView = xVar.cvvErrorMessage;
            textView.setVisibility(0);
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(f0.d(context2, "payment_cvv_missing"));
        } else {
            Context context3 = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ((com.disney.wdpro.support.input.validation.a) this).errorMessage = f0.d(context3, "payment_card_ean_error");
            x xVar7 = this.this$0.binding;
            if (xVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar7;
            }
            textView = xVar.cvvErrorMessage;
            textView.setVisibility(0);
            Context context4 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView.setText(f0.d(context4, "payment_card_ean_error"));
        }
        Intrinsics.checkNotNull(textView);
        return zH0;
    }
}
