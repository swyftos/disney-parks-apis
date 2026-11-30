package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.widget.AlternateItineraryItemsCarousel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItinerarySubmenuSwapExperiencesPopupDialogBinding implements a {
    public final ConstraintLayout checkAvailabilityContainer;
    public final ConstraintLayout failureContainer;
    public final TextView failureDetails;
    public final TextView failureHeader;
    public final LinearLayout failureHeaderContainer;
    public final Button goBackButton;
    private final ConstraintLayout rootView;
    public final View swapExperiencesBg;
    public final ConstraintLayout swapExperiencesBottomSheet;
    public final AlternateItineraryItemsCarousel swapExperiencesCarousel;
    public final TextView swapExperiencesCounter;
    public final TextView swapExperiencesDetails;
    public final LinearLayout swapExperiencesDetailsContainer;
    public final LinearLayout swapExperiencesHeaderContainer;
    public final TextView swapExperiencesHeaderTitle;
    public final FrameLayout swapLoader;
    public final Button tryAgainButton;

    private ItinerarySubmenuSwapExperiencesPopupDialogBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, LinearLayout linearLayout, Button button, View view, ConstraintLayout constraintLayout4, AlternateItineraryItemsCarousel alternateItineraryItemsCarousel, TextView textView3, TextView textView4, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView5, FrameLayout frameLayout, Button button2) {
        this.rootView = constraintLayout;
        this.checkAvailabilityContainer = constraintLayout2;
        this.failureContainer = constraintLayout3;
        this.failureDetails = textView;
        this.failureHeader = textView2;
        this.failureHeaderContainer = linearLayout;
        this.goBackButton = button;
        this.swapExperiencesBg = view;
        this.swapExperiencesBottomSheet = constraintLayout4;
        this.swapExperiencesCarousel = alternateItineraryItemsCarousel;
        this.swapExperiencesCounter = textView3;
        this.swapExperiencesDetails = textView4;
        this.swapExperiencesDetailsContainer = linearLayout2;
        this.swapExperiencesHeaderContainer = linearLayout3;
        this.swapExperiencesHeaderTitle = textView5;
        this.swapLoader = frameLayout;
        this.tryAgainButton = button2;
    }

    public static ItinerarySubmenuSwapExperiencesPopupDialogBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        int i = R.id.check_availability_container;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null && (constraintLayoutA = b.a(view, (i = R.id.failure_container))) != null) {
            i = R.id.failure_details;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.failure_header;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.failure_header_container;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.go_back_button;
                        Button button = (Button) b.a(view, i);
                        if (button != null && (viewA = b.a(view, (i = R.id.swap_experiences_bg))) != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = R.id.swap_experiences_carousel;
                            AlternateItineraryItemsCarousel alternateItineraryItemsCarouselA = b.a(view, i);
                            if (alternateItineraryItemsCarouselA != null) {
                                i = R.id.swap_experiences_counter;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.swap_experiences_details;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.swap_experiences_details_container;
                                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.swap_experiences_header_container;
                                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.swap_experiences_header_title;
                                                TextView textView5 = (TextView) b.a(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.swap_loader;
                                                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                                                    if (frameLayout != null) {
                                                        i = R.id.try_again_button;
                                                        Button button2 = (Button) b.a(view, i);
                                                        if (button2 != null) {
                                                            return new ItinerarySubmenuSwapExperiencesPopupDialogBinding(constraintLayout, constraintLayoutA2, constraintLayoutA, textView, textView2, linearLayout, button, viewA, constraintLayout, alternateItineraryItemsCarouselA, textView3, textView4, linearLayout2, linearLayout3, textView5, frameLayout, button2);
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

    public static ItinerarySubmenuSwapExperiencesPopupDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItinerarySubmenuSwapExperiencesPopupDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_submenu_swap_experiences_popup_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
