package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class TabMenuItemViewBinding implements a {
    public final View menuTabBottomSelectionLine;
    public final LottieAnimationView menuTabIcon;
    public final TextView menuTabTitle;
    private final ConstraintLayout rootView;

    private TabMenuItemViewBinding(ConstraintLayout constraintLayout, View view, LottieAnimationView lottieAnimationView, TextView textView) {
        this.rootView = constraintLayout;
        this.menuTabBottomSelectionLine = view;
        this.menuTabIcon = lottieAnimationView;
        this.menuTabTitle = textView;
    }

    public static TabMenuItemViewBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = R.id.menu_tab_bottom_selection_line;
        View viewA = b.a(view, i);
        if (viewA != null && (lottieAnimationViewA = b.a(view, (i = R.id.menu_tab_icon))) != null) {
            i = R.id.menu_tab_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new TabMenuItemViewBinding((ConstraintLayout) view, viewA, lottieAnimationViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TabMenuItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TabMenuItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.tab_menu_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
