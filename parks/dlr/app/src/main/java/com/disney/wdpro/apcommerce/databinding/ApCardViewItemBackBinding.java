package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ApCardViewItemBackBinding implements a {
    public final TextView apAdmissionDaysBack;
    public final TextView apDepositBack;
    public final TextView apDisclaimersPoliciesBack;
    public final TextView apDiscountPercentageBack;
    public final LinearLayout apMonthlyPaymentLayoutBack;
    public final TextView apNameBack;
    public final TextView apPaymentDescriptionBack;
    public final TextView apSubtotalPriceBack;
    public final TextView apSubtotalPriceBackMonth;
    public final TextView backBrickSelectButton;
    public final ImageView buyAnnualPassIcon;
    public final LinearLayout layoutApDiscountPercentageBack;
    public final LinearLayout layoutBackCardView;
    public final LinearLayout layoutSelectButton;
    public final ImageView moreInformationIconBack;
    public final CardView passInformationCardviewBack;
    private final CardView rootView;
    public final ImageView specialOfferIconBack;

    private ApCardViewItemBackBinding(CardView cardView, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ImageView imageView2, CardView cardView2, ImageView imageView3) {
        this.rootView = cardView;
        this.apAdmissionDaysBack = textView;
        this.apDepositBack = textView2;
        this.apDisclaimersPoliciesBack = textView3;
        this.apDiscountPercentageBack = textView4;
        this.apMonthlyPaymentLayoutBack = linearLayout;
        this.apNameBack = textView5;
        this.apPaymentDescriptionBack = textView6;
        this.apSubtotalPriceBack = textView7;
        this.apSubtotalPriceBackMonth = textView8;
        this.backBrickSelectButton = textView9;
        this.buyAnnualPassIcon = imageView;
        this.layoutApDiscountPercentageBack = linearLayout2;
        this.layoutBackCardView = linearLayout3;
        this.layoutSelectButton = linearLayout4;
        this.moreInformationIconBack = imageView2;
        this.passInformationCardviewBack = cardView2;
        this.specialOfferIconBack = imageView3;
    }

    public static ApCardViewItemBackBinding bind(View view) {
        int i = R.id.ap_admission_days_back;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.ap_deposit_back;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.ap_disclaimers_policies_back;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.ap_discount_percentage_back;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.ap_monthly_payment_layout_back;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.ap_name_back;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                i = R.id.ap_payment_description_back;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    i = R.id.ap_subtotal_price_back;
                                    TextView textView7 = (TextView) b.a(view, i);
                                    if (textView7 != null) {
                                        i = R.id.ap_subtotal_price_back_month;
                                        TextView textView8 = (TextView) b.a(view, i);
                                        if (textView8 != null) {
                                            i = R.id.back_brick_select_button;
                                            TextView textView9 = (TextView) b.a(view, i);
                                            if (textView9 != null) {
                                                i = R.id.buy_annual_pass_icon;
                                                ImageView imageView = (ImageView) b.a(view, i);
                                                if (imageView != null) {
                                                    i = R.id.layout_ap_discount_percentage_back;
                                                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.layout_back_card_view;
                                                        LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.layout_select_button;
                                                            LinearLayout linearLayout4 = (LinearLayout) b.a(view, i);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.more_information_icon_back;
                                                                ImageView imageView2 = (ImageView) b.a(view, i);
                                                                if (imageView2 != null) {
                                                                    CardView cardView = (CardView) view;
                                                                    i = R.id.special_offer_icon_back;
                                                                    ImageView imageView3 = (ImageView) b.a(view, i);
                                                                    if (imageView3 != null) {
                                                                        return new ApCardViewItemBackBinding(cardView, textView, textView2, textView3, textView4, linearLayout, textView5, textView6, textView7, textView8, textView9, imageView, linearLayout2, linearLayout3, linearLayout4, imageView2, cardView, imageView3);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ApCardViewItemBackBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ApCardViewItemBackBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ap_card_view_item_back, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
