package com.disney.wdpro.photopass_plus.accessibility;

import android.content.Context;
import com.disney.wdpro.base_sales_ui_lib.interfaces.OrderSummaryAccessibilityHelper;
import com.disney.wdpro.photopass_plus.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J8\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopass_plus/accessibility/PhotoPassOrderSummaryAccessibilityHelperImpl;", "Lcom/disney/wdpro/base_sales_ui_lib/interfaces/OrderSummaryAccessibilityHelper;", "<init>", "()V", "getTermsConditionsCheckBoxContentDescription", "", "context", "Landroid/content/Context;", "getEditCreditCardContentDescription", "creditCardType", "creditCardNumber", "expirationMonth", "expirationYear", "getTermsAndConditionsTextContentDescription", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassOrderSummaryAccessibilityHelperImpl implements OrderSummaryAccessibilityHelper {
    @NotNull
    public String getEditCreditCardContentDescription(@NotNull Context context, @Nullable String creditCardType, @Nullable String creditCardNumber, @Nullable String expirationMonth, @Nullable String expirationYear) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.pp_order_summary_edit_credit_card_accessibility, creditCardType, creditCardNumber, expirationMonth, expirationYear);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public String getTermsAndConditionsTextContentDescription(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.pp_commerce_terms_and_conditions_accessibility, context.getString(R.string.ticket_sales_terms_of_conditions_ticket_sales));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Nullable
    public String getTermsConditionsCheckBoxContentDescription(@Nullable Context context) {
        if (context != null) {
            return context.getString(R.string.pp_order_summary_accept_checkbox_accessibility);
        }
        return null;
    }
}
