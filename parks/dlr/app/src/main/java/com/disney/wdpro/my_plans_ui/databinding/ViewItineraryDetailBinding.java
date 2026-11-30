package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.AnimatedImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewItineraryDetailBinding implements a {
    public final LinearLayout containerItineraryCardAttributes;
    public final LinearLayout containerItineraryCardView;
    public final CardView imageViewContainer;
    public final AnimatedImageView itineraryAnimatedImageView;
    private final LinearLayout rootView;
    public final TextView tvCardHeader;
    public final TextView tvItineraryDasTitle;
    public final TextView tvItineraryLandName;
    public final TextView tvItineraryName;
    public final TextView tvItineraryParkName;
    public final View viewItineraryCardAttributesSeparator;
    public final View viewItineraryCardExtraViewSeparator;

    private ViewItineraryDetailBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, CardView cardView, AnimatedImageView animatedImageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view, View view2) {
        this.rootView = linearLayout;
        this.containerItineraryCardAttributes = linearLayout2;
        this.containerItineraryCardView = linearLayout3;
        this.imageViewContainer = cardView;
        this.itineraryAnimatedImageView = animatedImageView;
        this.tvCardHeader = textView;
        this.tvItineraryDasTitle = textView2;
        this.tvItineraryLandName = textView3;
        this.tvItineraryName = textView4;
        this.tvItineraryParkName = textView5;
        this.viewItineraryCardAttributesSeparator = view;
        this.viewItineraryCardExtraViewSeparator = view2;
    }

    public static ViewItineraryDetailBinding bind(View view) {
        CardView cardViewA;
        AnimatedImageView animatedImageViewA;
        View viewA;
        View viewA2;
        int i = R.id.container_itinerary_card_attributes;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.container_itinerary_card_view;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null && (cardViewA = b.a(view, (i = R.id.image_view_container))) != null && (animatedImageViewA = b.a(view, (i = R.id.itinerary_animated_image_view))) != null) {
                i = R.id.tv_card_header;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_itinerary_das_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_itinerary_land_name;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tv_itinerary_name;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.tv_itinerary_park_name;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null && (viewA = b.a(view, (i = R.id.view_itinerary_card_attributes_separator))) != null && (viewA2 = b.a(view, (i = R.id.view_itinerary_card_extra_view_separator))) != null) {
                                    return new ViewItineraryDetailBinding((LinearLayout) view, linearLayout, linearLayout2, cardViewA, animatedImageViewA, textView, textView2, textView3, textView4, textView5, viewA, viewA2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewItineraryDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewItineraryDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_itinerary_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
