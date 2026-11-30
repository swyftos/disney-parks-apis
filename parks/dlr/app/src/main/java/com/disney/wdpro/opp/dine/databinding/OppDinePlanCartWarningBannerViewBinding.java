package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCartWarningBannerViewBinding implements a {
    public final Button addItemBtn;
    public final LottieAnimationView animationView;
    public final TextView dontMissOutDescriptionView;
    public final TextView dontMissOutTextView;
    public final RelativeLayout oppDineDontMissOutBannerContainer;
    private final LinearLayout rootView;

    private OppDinePlanCartWarningBannerViewBinding(LinearLayout linearLayout, Button button, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, RelativeLayout relativeLayout) {
        this.rootView = linearLayout;
        this.addItemBtn = button;
        this.animationView = lottieAnimationView;
        this.dontMissOutDescriptionView = textView;
        this.dontMissOutTextView = textView2;
        this.oppDineDontMissOutBannerContainer = relativeLayout;
    }

    public static OppDinePlanCartWarningBannerViewBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = R.id.add_item_btn;
        Button button = (Button) b.a(view, i);
        if (button != null && (lottieAnimationViewA = b.a(view, (i = R.id.animation_view))) != null) {
            i = R.id.dont_miss_out_description_view;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.dont_miss_out_text_view;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.opp_dine_dont_miss_out_banner_container;
                    RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                    if (relativeLayout != null) {
                        return new OppDinePlanCartWarningBannerViewBinding((LinearLayout) view, button, lottieAnimationViewA, textView, textView2, relativeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanCartWarningBannerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCartWarningBannerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_cart_warning_banner_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
