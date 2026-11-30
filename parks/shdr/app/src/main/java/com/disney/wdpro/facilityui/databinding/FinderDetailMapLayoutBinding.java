package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.TodayPlanTagView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailMapLayoutBinding implements ViewBinding {
    public final AppCompatImageView backIcon;
    public final View backView;
    public final DetailMapCardDefaultImageBinding cardDefaultImage;
    public final DetailMapCardDspLabelBinding cardDspLabel;
    public final DetailMapCardStatusBinding cardStatus;
    public final LinearLayout cardView;
    public final LinearLayout couponLayout;
    public final LinearLayout dpaLayout;
    public final AppCompatImageView locationMeIcon;
    public final View locationMeView;
    public final TextView locationTextView;
    public final NavigationMapCardLayoutBinding mapCardLayout;
    public final FrameLayout mapFrameLayout;
    public final TodayPlanTagView planTagView;
    public final TextView poiName;
    private final ConstraintLayout rootView;
    public final LinearLayout showTimeLayout;
    public final TextView showTimeTextView;
    public final TextView titleTextView;

    private FinderDetailMapLayoutBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view, DetailMapCardDefaultImageBinding detailMapCardDefaultImageBinding, DetailMapCardDspLabelBinding detailMapCardDspLabelBinding, DetailMapCardStatusBinding detailMapCardStatusBinding, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, AppCompatImageView appCompatImageView2, View view2, TextView textView, NavigationMapCardLayoutBinding navigationMapCardLayoutBinding, FrameLayout frameLayout, TodayPlanTagView todayPlanTagView, TextView textView2, LinearLayout linearLayout4, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.backIcon = appCompatImageView;
        this.backView = view;
        this.cardDefaultImage = detailMapCardDefaultImageBinding;
        this.cardDspLabel = detailMapCardDspLabelBinding;
        this.cardStatus = detailMapCardStatusBinding;
        this.cardView = linearLayout;
        this.couponLayout = linearLayout2;
        this.dpaLayout = linearLayout3;
        this.locationMeIcon = appCompatImageView2;
        this.locationMeView = view2;
        this.locationTextView = textView;
        this.mapCardLayout = navigationMapCardLayoutBinding;
        this.mapFrameLayout = frameLayout;
        this.planTagView = todayPlanTagView;
        this.poiName = textView2;
        this.showTimeLayout = linearLayout4;
        this.showTimeTextView = textView3;
        this.titleTextView = textView4;
    }

    public static FinderDetailMapLayoutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.backIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.backView))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.card_default_image))) != null) {
            DetailMapCardDefaultImageBinding detailMapCardDefaultImageBindingBind = DetailMapCardDefaultImageBinding.bind(viewFindChildViewById2);
            i = R.id.card_dsp_label;
            View viewFindChildViewById5 = ViewBindings.findChildViewById(view, i);
            if (viewFindChildViewById5 != null) {
                DetailMapCardDspLabelBinding detailMapCardDspLabelBindingBind = DetailMapCardDspLabelBinding.bind(viewFindChildViewById5);
                i = R.id.card_status;
                View viewFindChildViewById6 = ViewBindings.findChildViewById(view, i);
                if (viewFindChildViewById6 != null) {
                    DetailMapCardStatusBinding detailMapCardStatusBindingBind = DetailMapCardStatusBinding.bind(viewFindChildViewById6);
                    i = R.id.cardView;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.couponLayout;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.dpaLayout;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout3 != null) {
                                i = R.id.locationMeIcon;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                if (appCompatImageView2 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.locationMeView))) != null) {
                                    i = R.id.locationTextView;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.map_card_layout))) != null) {
                                        NavigationMapCardLayoutBinding navigationMapCardLayoutBindingBind = NavigationMapCardLayoutBinding.bind(viewFindChildViewById4);
                                        i = R.id.mapFrameLayout;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null) {
                                            i = R.id.plan_tag_view;
                                            TodayPlanTagView todayPlanTagView = (TodayPlanTagView) ViewBindings.findChildViewById(view, i);
                                            if (todayPlanTagView != null) {
                                                i = R.id.poiName;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.showTimeLayout;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.showTimeTextView;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.titleTextView;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView4 != null) {
                                                                return new FinderDetailMapLayoutBinding((ConstraintLayout) view, appCompatImageView, viewFindChildViewById, detailMapCardDefaultImageBindingBind, detailMapCardDspLabelBindingBind, detailMapCardStatusBindingBind, linearLayout, linearLayout2, linearLayout3, appCompatImageView2, viewFindChildViewById3, textView, navigationMapCardLayoutBindingBind, frameLayout, todayPlanTagView, textView2, linearLayout4, textView3, textView4);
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

    public static FinderDetailMapLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailMapLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_map_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
