package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"getCreditCardNumberContentDescription", "", "Landroid/view/View;", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityUiHelperKt {
    @NotNull
    public static final String getCreditCardNumberContentDescription(@NotNull View view, @NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        String strReplace = new Regex("[0-9](?!$)").replace(StringsKt.takeLast(displayCard.getDisplayNumber(), 4), "$0 ");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strReplace$default = StringsKt.replace$default(strReplace, "0", PaymentCopyTextKt.paymentCopy(context, "payment_zero"), false, 4, (Object) null);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return PaymentCopyTextKt.paymentCopy(context2, "payment_ending_in") + " " + strReplace$default;
    }
}
