package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DateParkSelectorFragmentBinding implements a {
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    public final ConstraintLayout dateAndParkContainer;
    public final ConstraintLayout dateParkContent;
    public final ScrollView dateParkScrollview;
    public final ConstraintLayout dateParkScrollviewContainer;
    public final CardView dateParkSelectorCardview;
    public final ConstraintLayout dateSegment;
    public final FragmentContainerView dateSelector;
    private final ConstraintLayout rootView;
    public final TextView selectDateDetails;
    public final TextView selectDateTitle;
    public final TextView selectParkDetails;
    public final TextView selectParkTitle;

    private DateParkSelectorFragmentBinding(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, View view, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ScrollView scrollView, ConstraintLayout constraintLayout5, CardView cardView, ConstraintLayout constraintLayout6, FragmentContainerView fragmentContainerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout2;
        this.continueButtonContainerElevationGradient = view;
        this.dateAndParkContainer = constraintLayout3;
        this.dateParkContent = constraintLayout4;
        this.dateParkScrollview = scrollView;
        this.dateParkScrollviewContainer = constraintLayout5;
        this.dateParkSelectorCardview = cardView;
        this.dateSegment = constraintLayout6;
        this.dateSelector = fragmentContainerView;
        this.selectDateDetails = textView;
        this.selectDateTitle = textView2;
        this.selectParkDetails = textView3;
        this.selectParkTitle = textView4;
    }

    public static DateParkSelectorFragmentBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        View viewA;
        ConstraintLayout constraintLayoutA2;
        CardView cardViewA;
        ConstraintLayout constraintLayoutA3;
        FragmentContainerView fragmentContainerViewA;
        int i = R.id.continue_button;
        Button button = (Button) b.a(view, i);
        if (button != null && (constraintLayoutA = b.a(view, (i = R.id.continue_button_container))) != null && (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.date_park_content;
            ConstraintLayout constraintLayoutA4 = b.a(view, i);
            if (constraintLayoutA4 != null) {
                i = R.id.date_park_scrollview;
                ScrollView scrollView = (ScrollView) b.a(view, i);
                if (scrollView != null && (constraintLayoutA2 = b.a(view, (i = R.id.date_park_scrollview_container))) != null && (cardViewA = b.a(view, (i = R.id.date_park_selector_cardview))) != null && (constraintLayoutA3 = b.a(view, (i = R.id.dateSegment))) != null && (fragmentContainerViewA = b.a(view, (i = R.id.dateSelector))) != null) {
                    i = R.id.selectDateDetails;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.selectDateTitle;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.selectParkDetails;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.selectParkTitle;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    return new DateParkSelectorFragmentBinding(constraintLayout, button, constraintLayoutA, viewA, constraintLayout, constraintLayoutA4, scrollView, constraintLayoutA2, cardViewA, constraintLayoutA3, fragmentContainerViewA, textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DateParkSelectorFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DateParkSelectorFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.date_park_selector_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
