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
public final class ApCardViewItemFrontBinding implements a {
    public final TextView apAdmissionDaysFront;
    public final TextView apDepositFront;
    public final TextView apDiscountPercentageFront;
    public final TextView apNameFront;
    public final TextView apPaymentDescriptionFront;
    public final TextView apSubtotalPriceFront;
    public final TextView apSubtotalPriceFrontMonth;
    public final LinearLayout layoutApDiscountPercentageFront;
    public final LinearLayout layoutFrontCard;
    public final ImageView moreInformationIconFront;
    public final CardView passInformationCardviewFront;
    private final CardView rootView;
    public final ImageView specialOfferIconFront;

    private ApCardViewItemFrontBinding(CardView cardView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, CardView cardView2, ImageView imageView2) {
        this.rootView = cardView;
        this.apAdmissionDaysFront = textView;
        this.apDepositFront = textView2;
        this.apDiscountPercentageFront = textView3;
        this.apNameFront = textView4;
        this.apPaymentDescriptionFront = textView5;
        this.apSubtotalPriceFront = textView6;
        this.apSubtotalPriceFrontMonth = textView7;
        this.layoutApDiscountPercentageFront = linearLayout;
        this.layoutFrontCard = linearLayout2;
        this.moreInformationIconFront = imageView;
        this.passInformationCardviewFront = cardView2;
        this.specialOfferIconFront = imageView2;
    }

    public static ApCardViewItemFrontBinding bind(View view) {
        int i = R.id.ap_admission_days_front;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.ap_deposit_front;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.ap_discount_percentage_front;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.ap_name_front;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.ap_payment_description_front;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.ap_subtotal_price_front;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null) {
                                i = R.id.ap_subtotal_price_front_month;
                                TextView textView7 = (TextView) b.a(view, i);
                                if (textView7 != null) {
                                    i = R.id.layout_ap_discount_percentage_front;
                                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.layout_front_card;
                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.more_information_icon_front;
                                            ImageView imageView = (ImageView) b.a(view, i);
                                            if (imageView != null) {
                                                CardView cardView = (CardView) view;
                                                i = R.id.special_offer_icon_front;
                                                ImageView imageView2 = (ImageView) b.a(view, i);
                                                if (imageView2 != null) {
                                                    return new ApCardViewItemFrontBinding(cardView, textView, textView2, textView3, textView4, textView5, textView6, textView7, linearLayout, linearLayout2, imageView, cardView, imageView2);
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

    public static ApCardViewItemFrontBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ApCardViewItemFrontBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ap_card_view_item_front, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
