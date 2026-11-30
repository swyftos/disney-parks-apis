package com.disney.wdpro.commercecheckout.ui.mvp.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.util.CardPaymentMethodUtils;
import com.disney.wdpro.commercecheckout.util.PriceUtils;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.disney.wdpro.support.util.r;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CreditCardInformation extends FrameLayout {
    private TextView cardConfirmationTextView;
    private ImageView cardTypeImageView;

    public CreditCardInformation(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.commerce_checkout_credit_card_info, (ViewGroup) this, true);
        this.cardTypeImageView = (ImageView) viewInflate.findViewById(R.id.credit_card_type_img_view);
        this.cardConfirmationTextView = (TextView) viewInflate.findViewById(R.id.credit_card_confirmation_text_view);
    }

    public void setCreditCardInfo(String str, String str2, CreditCardUtils.CreditCardType creditCardType, String str3, String str4, boolean z) {
        int iIndexOf;
        r.h(this.cardTypeImageView.getContext(), str, this.cardTypeImageView, Integer.valueOf(CreditCardLogos.getFromCreditCardType(creditCardType, z).getIconResId()), (Drawable) null, false);
        Spannable spannableBuildPriceSpannable = PriceUtils.buildPriceSpannable(str3, getContext().getResources().getString(R.string.commerce_checkout_price_regex));
        String string = spannableBuildPriceSpannable.toString();
        if (str2 == null) {
            str2 = "";
        }
        String strReplace = String.format(str2, spannableBuildPriceSpannable, str4 != null ? str4 : "").replace("[total]", string);
        if (str4 == null) {
            str4 = "";
        }
        String strReplace2 = strReplace.replace("[cardNumber]", str4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace2);
        if (spannableStringBuilder.length() > 0 && (iIndexOf = strReplace2.indexOf(string)) >= 0 && string.length() + iIndexOf <= spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf, string.length() + iIndexOf, 33);
        }
        this.cardConfirmationTextView.setText(spannableStringBuilder);
    }

    public void setCreditCardInfoNotAvailable(String str) {
        this.cardTypeImageView.setVisibility(8);
        this.cardConfirmationTextView.setText(str);
    }

    public void setMonthlyPaymentInfo(String str, String str2, CreditCardUtils.CreditCardType creditCardType, String str3, String str4, String str5, boolean z) {
        r.h(this.cardTypeImageView.getContext(), str, this.cardTypeImageView, Integer.valueOf(CreditCardLogos.getFromCreditCardType(creditCardType, z).getIconResId()), (Drawable) null, false);
        Spannable spannableBuildPriceSpannable = PriceUtils.buildPriceSpannable(str4, getContext().getResources().getString(R.string.commerce_checkout_price_regex));
        this.cardConfirmationTextView.setText(String.format(str2, spannableBuildPriceSpannable, CardPaymentMethodUtils.getCardNameFromCardType(str3), str5).replace("[total]", spannableBuildPriceSpannable).replace("[issuerName]", CardPaymentMethodUtils.getCardNameFromCardType(str3)).replace("[cardNumber]", str5));
    }

    public CreditCardInformation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public CreditCardInformation(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    @TargetApi(21)
    public CreditCardInformation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }
}
