package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.ui.widget.AnimatingIconView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n implements s9.a {
    public final FrameLayout iconLabelContainer;
    public final AnimatingIconView oppDineRestaurantIcon;
    public final TextView oppDineRestaurantIconLabel;
    private final FrameLayout rootView;

    private n(FrameLayout frameLayout, FrameLayout frameLayout2, AnimatingIconView animatingIconView, TextView textView) {
        this.rootView = frameLayout;
        this.iconLabelContainer = frameLayout2;
        this.oppDineRestaurantIcon = animatingIconView;
        this.oppDineRestaurantIconLabel = textView;
    }

    public static n a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = rx.f.opp_dine_restaurant_icon;
        AnimatingIconView animatingIconView = (AnimatingIconView) s9.b.a(view, i);
        if (animatingIconView != null) {
            i = rx.f.opp_dine_restaurant_icon_label;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                return new n(frameLayout, frameLayout, animatingIconView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static n c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_restaurant_icon_animation_with_label, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
