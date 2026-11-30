package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.ui.view.ConfirmCancelView;
import com.disney.wdpro.support.views.AnimatedImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FragmentEecDetailScreenBinding implements a {
    public final ConstraintLayout containerCCG;
    public final LinearLayout containerItineraryCardAttributes;
    public final CardView imageViewContainer;
    public final ConfirmCancelView itineraryDetailCtaCancel;
    public final ViewPartySectionBinding itineraryEecDetailViewPartySection;
    public final AnimatedImageView ivItineraryDetailImg;
    public final LinearLayout llItineraryDetailRoot;
    private final ScrollView rootView;
    public final TextView tvCancelReservation;
    public final TextView tvCcgBody;
    public final TextView tvCcgHeader;
    public final TextView tvItineraryDetailName;
    public final TextView tvItineraryDetailPlanDate;
    public final TextView tvItineraryDetailPlanLand;
    public final TextView tvItineraryDetailPlanPark;
    public final View view;

    private FragmentEecDetailScreenBinding(ScrollView scrollView, ConstraintLayout constraintLayout, LinearLayout linearLayout, CardView cardView, ConfirmCancelView confirmCancelView, ViewPartySectionBinding viewPartySectionBinding, AnimatedImageView animatedImageView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view) {
        this.rootView = scrollView;
        this.containerCCG = constraintLayout;
        this.containerItineraryCardAttributes = linearLayout;
        this.imageViewContainer = cardView;
        this.itineraryDetailCtaCancel = confirmCancelView;
        this.itineraryEecDetailViewPartySection = viewPartySectionBinding;
        this.ivItineraryDetailImg = animatedImageView;
        this.llItineraryDetailRoot = linearLayout2;
        this.tvCancelReservation = textView;
        this.tvCcgBody = textView2;
        this.tvCcgHeader = textView3;
        this.tvItineraryDetailName = textView4;
        this.tvItineraryDetailPlanDate = textView5;
        this.tvItineraryDetailPlanLand = textView6;
        this.tvItineraryDetailPlanPark = textView7;
        this.view = view;
    }

    public static FragmentEecDetailScreenBinding bind(View view) {
        CardView cardViewA;
        View viewA;
        View viewA2;
        int i = R.id.container_CCG;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.container_itinerary_card_attributes;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (cardViewA = b.a(view, (i = R.id.image_view_container))) != null) {
                i = R.id.itinerary_detail_cta_cancel;
                ConfirmCancelView confirmCancelView = (ConfirmCancelView) b.a(view, i);
                if (confirmCancelView != null && (viewA = b.a(view, (i = R.id.itinerary_eec_detail_view_party_section))) != null) {
                    ViewPartySectionBinding viewPartySectionBindingBind = ViewPartySectionBinding.bind(viewA);
                    i = R.id.iv_itinerary_detail_img;
                    AnimatedImageView animatedImageViewA = b.a(view, i);
                    if (animatedImageViewA != null) {
                        i = R.id.ll_itinerary_detail_root;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.tv_cancel_reservation;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null) {
                                i = R.id.tv_ccg_body;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    i = R.id.tv_ccg_header;
                                    TextView textView3 = (TextView) b.a(view, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_itinerary_detail_name;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.tv_itinerary_detail_plan_date;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                i = R.id.tv_itinerary_detail_plan_land;
                                                TextView textView6 = (TextView) b.a(view, i);
                                                if (textView6 != null) {
                                                    i = R.id.tv_itinerary_detail_plan_park;
                                                    TextView textView7 = (TextView) b.a(view, i);
                                                    if (textView7 != null && (viewA2 = b.a(view, (i = R.id.view))) != null) {
                                                        return new FragmentEecDetailScreenBinding((ScrollView) view, constraintLayoutA, linearLayout, cardViewA, confirmCancelView, viewPartySectionBindingBind, animatedImageViewA, linearLayout2, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewA2);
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

    public static FragmentEecDetailScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentEecDetailScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_eec_detail_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
