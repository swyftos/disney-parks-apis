package com.disney.wdpro.base_sales_ui_lib.interfaces;

import android.content.Context;
import java.io.Serializable;

/* JADX INFO: loaded from: classes34.dex */
public interface OrderSummaryAccessibilityHelper extends Serializable {
    String getEditCreditCardContentDescription(Context context, String str, String str2, String str3, String str4);

    String getTermsAndConditionsTextContentDescription(Context context);

    String getTermsConditionsCheckBoxContentDescription(Context context);
}
