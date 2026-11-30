package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuTabViewBinding implements a {
    public final View oppDineMenuTabBottomBlueLine;
    public final LottieAnimationView oppDineMenuTabIcon;
    public final TextView oppDineMenuTabTitle;
    private final ConstraintLayout rootView;

    private OppDineMenuTabViewBinding(ConstraintLayout constraintLayout, View view, LottieAnimationView lottieAnimationView, TextView textView) {
        this.rootView = constraintLayout;
        this.oppDineMenuTabBottomBlueLine = view;
        this.oppDineMenuTabIcon = lottieAnimationView;
        this.oppDineMenuTabTitle = textView;
    }

    public static OppDineMenuTabViewBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = R.id.opp_dine_menu_tab_bottom_blue_line;
        View viewA = b.a(view, i);
        if (viewA != null && (lottieAnimationViewA = b.a(view, (i = R.id.opp_dine_menu_tab_icon))) != null) {
            i = R.id.opp_dine_menu_tab_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineMenuTabViewBinding((ConstraintLayout) view, viewA, lottieAnimationViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuTabViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuTabViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_tab_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
