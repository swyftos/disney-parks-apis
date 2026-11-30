package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r30.DisplayCard;
import t30.f0;
import t30.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/i;", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class i extends com.disney.wdpro.support.input.validation.a {
    final /* synthetic */ StoredValueTileView this$0;

    i(StoredValueTileView storedValueTileView) {
        this.this$0 = storedValueTileView;
    }

    public boolean validate(String input) {
        double dC;
        DisplayCard displayCard = this.this$0.card;
        if (displayCard != null) {
            displayCard.A(true);
        }
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((com.disney.wdpro.support.input.validation.a) this).errorMessage = f0.d(context, "payment_applied_value_hint");
        if (input != null) {
            try {
                dC = k.c(Double.parseDouble(input), 2);
            } catch (NumberFormatException unused) {
                dC = 0.0d;
            }
        } else {
            dC = 0.0d;
        }
        DisplayCard displayCard2 = this.this$0.card;
        if (displayCard2 == null) {
            return false;
        }
        StoredValueTileView storedValueTileView = this.this$0;
        if (dC == 0.0d) {
            StoredValueTileView.a tileViewListener = storedValueTileView.getTileViewListener();
            Context context2 = storedValueTileView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            tileViewListener.c(displayCard2, f0.d(context2, "payment_value_applied_invalid_error"));
            return false;
        }
        t30.e eVar = t30.e.INSTANCE;
        if (eVar.S(displayCard2)) {
            StoredValueTileView.a tileViewListener2 = storedValueTileView.getTileViewListener();
            Context context3 = storedValueTileView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            tileViewListener2.c(displayCard2, f0.d(context3, "payment_value_applied_overage_error"));
            return false;
        }
        if (!eVar.Q(displayCard2)) {
            storedValueTileView.getTileViewListener().b(displayCard2);
            return true;
        }
        StoredValueTileView.a tileViewListener3 = storedValueTileView.getTileViewListener();
        Context context4 = storedValueTileView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        tileViewListener3.c(displayCard2, f0.d(context4, "payment_value_applied_balance_error"));
        return false;
    }
}
