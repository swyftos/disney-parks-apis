package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.AnimatingIconView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantIconAnimationWithLabelBinding implements a {
    public final FrameLayout iconLabelContainer;
    public final AnimatingIconView oppDineRestaurantIcon;
    public final TextView oppDineRestaurantIconLabel;
    private final FrameLayout rootView;

    private OppDineRestaurantIconAnimationWithLabelBinding(FrameLayout frameLayout, FrameLayout frameLayout2, AnimatingIconView animatingIconView, TextView textView) {
        this.rootView = frameLayout;
        this.iconLabelContainer = frameLayout2;
        this.oppDineRestaurantIcon = animatingIconView;
        this.oppDineRestaurantIconLabel = textView;
    }

    public static OppDineRestaurantIconAnimationWithLabelBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.opp_dine_restaurant_icon;
        AnimatingIconView animatingIconViewA = b.a(view, i);
        if (animatingIconViewA != null) {
            i = R.id.opp_dine_restaurant_icon_label;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineRestaurantIconAnimationWithLabelBinding(frameLayout, frameLayout, animatingIconViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantIconAnimationWithLabelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantIconAnimationWithLabelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_icon_animation_with_label, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
