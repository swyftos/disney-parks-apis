package com.disney.wdpro.base_sales_ui_lib.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;

/* JADX INFO: loaded from: classes34.dex */
public abstract class BaseCreditCardInformation extends FrameLayout {
    private static final int CREDIT_CARD_LAST_DIGITS_TO_KEEP = 4;
    private Price amountPaid;
    private ImageView cardTypeImageView;
    private String ccNumber;
    private CreditCardUtils.CreditCardType ccType;
    private TextView confirmationTextView;

    public BaseCreditCardInformation(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ticket_sales_credit_card_information, (ViewGroup) this, true);
        this.confirmationTextView = (TextView) viewInflate.findViewById(R.id.credit_card_confirmation_text_view);
        this.cardTypeImageView = (ImageView) viewInflate.findViewById(R.id.credit_card_type_img_view);
    }

    private void setCreditCardLegends(PaymentUsed paymentUsed) {
        CreditCardUtils.CreditCardType fromShortName = CreditCardUtils.CreditCardType.getFromShortName(paymentUsed.getCardSubType());
        this.ccType = fromShortName;
        if (fromShortName == null) {
            this.ccType = CreditCardUtils.CreditCardType.getFromName(paymentUsed.getCardType());
        }
        String maskedCardNumber = paymentUsed.getMaskedCardNumber();
        if (maskedCardNumber == null || maskedCardNumber.length() <= 4) {
            this.ccNumber = "xxxx";
        } else {
            this.ccNumber = maskedCardNumber.substring(maskedCardNumber.length() - 4);
        }
    }

    protected Price getAmountPaid() {
        return this.amountPaid;
    }

    protected String getCCName() {
        CreditCardUtils.CreditCardType creditCardType = this.ccType;
        return creditCardType != null ? creditCardType.getName() : TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_BREAKING_SPACE;
    }

    protected String getCCNumber() {
        return this.ccNumber;
    }

    protected abstract String getContentDescriptionText(BookingStatus bookingStatus);

    protected abstract CharSequence getContentText(BookingStatus bookingStatus);

    public void updateCCInfo(PaymentUsed paymentUsed, Price price, BookingStatus bookingStatus, boolean z) {
        if (paymentUsed == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        setCreditCardLegends(paymentUsed);
        this.amountPaid = price;
        this.confirmationTextView.setText(getContentText(bookingStatus));
        setContentDescription(getContentDescriptionText(bookingStatus));
        CreditCardUtils.CreditCardType creditCardType = this.ccType;
        if (creditCardType == null || CreditCardLogos.getFromCreditCardType(creditCardType, z).getIconResId() <= 0) {
            return;
        }
        this.cardTypeImageView.setImageResource(CreditCardLogos.getFromCreditCardType(this.ccType, z).getIconResId());
    }

    public BaseCreditCardInformation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public BaseCreditCardInformation(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    @TargetApi(21)
    public BaseCreditCardInformation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }
}
