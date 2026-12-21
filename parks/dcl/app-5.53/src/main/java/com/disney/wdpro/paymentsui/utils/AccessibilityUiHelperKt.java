package com.disney.wdpro.paymentsui.utils;

import android.view.View;
import com.disney.wdpro.R;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AccessibilityUiHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"getCreditCardNumberContentDescription", "", "Landroid/view/View;", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AccessibilityUiHelperKt {
    public static final String getCreditCardNumberContentDescription(View view, DisplayCard card) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(card, "card");
        String strReplace = new Regex("[0-9](?!$)").replace(StringsKt.takeLast(card.getDisplayNumber(), 4), "$0 ");
        String string = view.getContext().getString(R.string.payment_zero);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(com.di…ro.R.string.payment_zero)");
        return view.getResources().getString(R.string.payment_ending_in) + ' ' + StringsKt.replace$default(strReplace, "0", string, false, 4, (Object) null);
    }
}
