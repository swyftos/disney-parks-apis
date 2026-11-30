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
public final class OppDineMenuCategoryGridItemViewBinding implements a {
    public final LottieAnimationView oppMenuGridLottie;
    public final TextView oppMenuGridTitle;
    private final ConstraintLayout rootView;

    private OppDineMenuCategoryGridItemViewBinding(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, TextView textView) {
        this.rootView = constraintLayout;
        this.oppMenuGridLottie = lottieAnimationView;
        this.oppMenuGridTitle = textView;
    }

    public static OppDineMenuCategoryGridItemViewBinding bind(View view) {
        int i = R.id.oppMenuGridLottie;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            i = R.id.oppMenuGridTitle;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineMenuCategoryGridItemViewBinding((ConstraintLayout) view, lottieAnimationViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuCategoryGridItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuCategoryGridItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_category_grid_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
