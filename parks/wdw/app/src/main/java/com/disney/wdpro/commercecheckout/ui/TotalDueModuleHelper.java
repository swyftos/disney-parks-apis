package com.disney.wdpro.commercecheckout.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.ReviewAndPurchaseListener;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.listeners.TotalDueModuleDelegate;
import com.disney.wdpro.commercecheckout.util.PriceUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.support.font.URLSpanNoUnderline;
import com.disney.wdpro.support.util.f0;
import com.google.common.base.y;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes35.dex */
public class TotalDueModuleHelper {
    public static Spannable createSpannablePriceForAnnualPasses(PriceHelper priceHelper, Price price) {
        if (price != null) {
            return PriceUtils.buildPriceSpannableForAnnualPasses(priceHelper.getDisplayPrice(price));
        }
        return null;
    }

    public static SpannableString getTermsAndConditionsString(final TotalDueModuleDelegate totalDueModuleDelegate, String str, String str2, ReviewAndPurchaseListener reviewAndPurchaseListener, CheckoutNavigationHandler checkoutNavigationHandler, String str3) {
        if (y.b(str) || y.b(str2)) {
            return new SpannableString("");
        }
        int iIndexOf = str.indexOf(str2);
        int length = str2.length() + iIndexOf;
        if (iIndexOf < 0) {
            iIndexOf = 0;
            length = 0;
        }
        final SpannableString spannableString = new SpannableString(f0.n(StringUtils.addBaseUrlToLinksRegex(str, str3)));
        StringUtils.removeUnderlines(spannableString, reviewAndPurchaseListener, checkoutNavigationHandler);
        spannableString.setSpan(new URLSpanNoUnderline(str2) { // from class: com.disney.wdpro.commercecheckout.ui.TotalDueModuleHelper.1
            public void onClick(View view) {
                SpannableString spannableString2 = spannableString;
                if (((URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)).length > 1) {
                    totalDueModuleDelegate.navigateToTermsAndConditions();
                }
            }
        }, iIndexOf, length, 33);
        return spannableString;
    }

    public static boolean isSubtotalOrTaxEqualToZero(Pricing pricing) {
        BigDecimal value = pricing.getSubtotal().getValue();
        BigDecimal bigDecimal = BigDecimal.ZERO;
        return (value.compareTo(bigDecimal) == 0) || (pricing.getTax().getValue().compareTo(bigDecimal) == 0);
    }

    public static boolean isWDWDestination(n nVar) {
        return nVar.h().equals("Walt Disney World") || nVar.h().equals(CommerceHybridConstants.WDW_DESTINATION_CODE);
    }
}
