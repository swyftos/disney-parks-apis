package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setEnablePaymentButton", "", "Landroid/widget/Button;", "enabled", "", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DpayButtonExtensionsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setEnablePaymentButton(@NotNull Button button, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(button, "<this>");
        button.setEnabled(z);
        Drawable drawable = null;
        if (z) {
            Context context = button.getContext();
            if (context != null) {
                drawable = context.getDrawable(com.disney.wdpro.d.dpay_blue_round_btn_enabled);
            }
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            Context context2 = button.getContext();
            if (context2 != null) {
                drawable = context2.getDrawable(com.disney.wdpro.d.dpay_blue_round_btn_disabled);
            }
        }
        button.setBackground(drawable);
    }
}
