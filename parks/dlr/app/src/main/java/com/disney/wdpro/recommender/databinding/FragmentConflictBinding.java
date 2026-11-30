package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentConflictBinding implements a {
    public final CardView conflictCardview;
    public final ConstraintLayout conflictContent;
    public final TextView conflictDescription;
    public final TextView conflictHeader;
    public final ScrollView conflictScrollview;
    public final ConstraintLayout conflictScrollviewContainer;
    public final Button continueButton;
    public final ConstraintLayout continueButtonContainer;
    public final View continueButtonContainerElevationGradient;
    private final ConstraintLayout rootView;

    private FragmentConflictBinding(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, ScrollView scrollView, ConstraintLayout constraintLayout3, Button button, ConstraintLayout constraintLayout4, View view) {
        this.rootView = constraintLayout;
        this.conflictCardview = cardView;
        this.conflictContent = constraintLayout2;
        this.conflictDescription = textView;
        this.conflictHeader = textView2;
        this.conflictScrollview = scrollView;
        this.conflictScrollviewContainer = constraintLayout3;
        this.continueButton = button;
        this.continueButtonContainer = constraintLayout4;
        this.continueButtonContainerElevationGradient = view;
    }

    public static FragmentConflictBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        View viewA;
        int i = R.id.conflict_cardview;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null && (constraintLayoutA = b.a(view, (i = R.id.conflict_content))) != null) {
            i = R.id.conflict_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.conflict_header;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.conflict_scrollview;
                    ScrollView scrollView = (ScrollView) b.a(view, i);
                    if (scrollView != null && (constraintLayoutA2 = b.a(view, (i = R.id.conflict_scrollview_container))) != null) {
                        i = R.id.continue_button;
                        Button button = (Button) b.a(view, i);
                        if (button != null && (constraintLayoutA3 = b.a(view, (i = R.id.continue_button_container))) != null && (viewA = b.a(view, (i = R.id.continue_button_container_elevation_gradient))) != null) {
                            return new FragmentConflictBinding((ConstraintLayout) view, cardViewA, constraintLayoutA, textView, textView2, scrollView, constraintLayoutA2, button, constraintLayoutA3, viewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentConflictBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentConflictBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_conflict, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
