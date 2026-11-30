package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItinerarySubmenuPopupDialogBinding implements a {
    public final ConstraintLayout confirmContainer;
    public final TextView confirmTitleTextView;
    public final RecyclerView expeditedAccessContent;
    public final RecyclerView geniePlusFeaturesContent;
    public final View hr;
    public final LottieAnimationView loaderAnimationView;
    public final TextView loaderText;
    public final LinearLayout lyContainer;
    public final RecyclerView partyContainer;
    public final ConstraintLayout pickDateContainer;
    public final TextView popupDialogActivitySubtitle;
    public final TextView popupDialogActivityTitle;
    public final LinearLayout popupSubmenuContainer;
    private final LinearLayout rootView;
    public final LinearLayout spinnerAnimationView;
    public final RecyclerView submenuContent;
    public final Button submenuPrimaryCta;
    public final TextView submessageContent;

    private ItinerarySubmenuPopupDialogBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, RecyclerView recyclerView2, View view, LottieAnimationView lottieAnimationView, TextView textView2, LinearLayout linearLayout2, RecyclerView recyclerView3, ConstraintLayout constraintLayout2, TextView textView3, TextView textView4, LinearLayout linearLayout3, LinearLayout linearLayout4, RecyclerView recyclerView4, Button button, TextView textView5) {
        this.rootView = linearLayout;
        this.confirmContainer = constraintLayout;
        this.confirmTitleTextView = textView;
        this.expeditedAccessContent = recyclerView;
        this.geniePlusFeaturesContent = recyclerView2;
        this.hr = view;
        this.loaderAnimationView = lottieAnimationView;
        this.loaderText = textView2;
        this.lyContainer = linearLayout2;
        this.partyContainer = recyclerView3;
        this.pickDateContainer = constraintLayout2;
        this.popupDialogActivitySubtitle = textView3;
        this.popupDialogActivityTitle = textView4;
        this.popupSubmenuContainer = linearLayout3;
        this.spinnerAnimationView = linearLayout4;
        this.submenuContent = recyclerView4;
        this.submenuPrimaryCta = button;
        this.submessageContent = textView5;
    }

    public static ItinerarySubmenuPopupDialogBinding bind(View view) {
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        View viewA;
        LottieAnimationView lottieAnimationViewA;
        RecyclerView recyclerViewA3;
        ConstraintLayout constraintLayoutA;
        RecyclerView recyclerViewA4;
        int i = R.id.confirm_container;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = R.id.confirm_title_text_view;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (recyclerViewA = b.a(view, (i = R.id.expedited_access_content))) != null && (recyclerViewA2 = b.a(view, (i = R.id.genie_plus_features_content))) != null && (viewA = b.a(view, (i = R.id.hr))) != null && (lottieAnimationViewA = b.a(view, (i = R.id.loader_animation_view))) != null) {
                i = R.id.loader_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.ly_container;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null && (recyclerViewA3 = b.a(view, (i = R.id.party_container))) != null && (constraintLayoutA = b.a(view, (i = R.id.pick_date_container))) != null) {
                        i = R.id.popup_dialog_activity_subtitle;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.popup_dialog_activity_title;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                LinearLayout linearLayout2 = (LinearLayout) view;
                                i = R.id.spinner_animation_view;
                                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                if (linearLayout3 != null && (recyclerViewA4 = b.a(view, (i = R.id.submenu_content))) != null) {
                                    i = R.id.submenu_primary_cta;
                                    Button button = (Button) b.a(view, i);
                                    if (button != null) {
                                        i = R.id.submessage_content;
                                        TextView textView5 = (TextView) b.a(view, i);
                                        if (textView5 != null) {
                                            return new ItinerarySubmenuPopupDialogBinding(linearLayout2, constraintLayoutA2, textView, recyclerViewA, recyclerViewA2, viewA, lottieAnimationViewA, textView2, linearLayout, recyclerViewA3, constraintLayoutA, textView3, textView4, linearLayout2, linearLayout3, recyclerViewA4, button, textView5);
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

    public static ItinerarySubmenuPopupDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItinerarySubmenuPopupDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_submenu_popup_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
