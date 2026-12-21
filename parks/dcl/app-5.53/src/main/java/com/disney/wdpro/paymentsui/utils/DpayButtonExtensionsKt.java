package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import com.disney.wdpro.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DpayButtonExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setEnablePaymentButton", "", "Landroid/widget/Button;", "enabled", "", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DpayButtonExtensionsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setEnablePaymentButton(Button button, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(button, "<this>");
        button.setEnabled(z);
        Drawable drawable = null;
        if (z) {
            Context context = button.getContext();
            if (context != null) {
                drawable = context.getDrawable(R.drawable.dpay_blue_round_btn_enabled);
            }
        } else if (!z) {
            Context context2 = button.getContext();
            if (context2 != null) {
                drawable = context2.getDrawable(R.drawable.dpay_blue_round_btn_disabled);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        button.setBackground(drawable);
    }
}
