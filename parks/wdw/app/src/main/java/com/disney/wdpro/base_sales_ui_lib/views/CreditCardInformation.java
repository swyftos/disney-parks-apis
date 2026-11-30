package com.disney.wdpro.base_sales_ui_lib.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils;

/* JADX INFO: loaded from: classes34.dex */
public class CreditCardInformation extends BaseCreditCardInformation {
    public CreditCardInformation(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation
    protected String getContentDescriptionText(BookingStatus bookingStatus) {
        return getResources().getString(bookingStatus == BookingStatus.BOOKED ? R.string.ticket_sales_cd_price_and_payment_summary : R.string.ticket_sales_cd_price_and_payment_summary_pending, DisplayPriceFormatter.formatAccessibilityPrice(getAmountPaid(), getContext()), getCCName(), StringUtils.separate(getCCNumber(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE));
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation
    protected CharSequence getContentText(BookingStatus bookingStatus) {
        int i = bookingStatus == BookingStatus.BOOKED ? R.string.ticket_sales_order_confirmation_card_information : R.string.ticket_sales_order_confirmation_card_information_pended;
        SpannableString displayPrice = DisplayPriceFormatter.formatDisplayPrice(getAmountPaid());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) displayPrice);
        spannableStringBuilder.append((CharSequence) TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE);
        spannableStringBuilder.append((CharSequence) getAmountPaid().getCurrency().getName());
        spannableStringBuilder.append((CharSequence) getContext().getString(i, getCCNumber()));
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, displayPrice.length(), 33);
        return spannableStringBuilder;
    }

    public CreditCardInformation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CreditCardInformation(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public CreditCardInformation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
