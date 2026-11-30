package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigationMapCardLayoutBinding implements ViewBinding {
    public final LinearLayout collectLayout;
    public final TextView collectTip;
    public final LottieAnimationView collectView;
    public final LinearLayout middleContent;
    public final TextView navigationDistance;
    public final View navigationDividerView;
    public final TextView navigationLocation;
    public final TextView navigationTxt;
    private final RelativeLayout rootView;

    private NavigationMapCardLayoutBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, LottieAnimationView lottieAnimationView, LinearLayout linearLayout2, TextView textView2, View view, TextView textView3, TextView textView4) {
        this.rootView = relativeLayout;
        this.collectLayout = linearLayout;
        this.collectTip = textView;
        this.collectView = lottieAnimationView;
        this.middleContent = linearLayout2;
        this.navigationDistance = textView2;
        this.navigationDividerView = view;
        this.navigationLocation = textView3;
        this.navigationTxt = textView4;
    }

    public static NavigationMapCardLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.collect_layout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.collect_tip;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.collect_view;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(view, i);
                if (lottieAnimationView != null) {
                    i = R.id.middleContent;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.navigation_distance;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.navigation_divider_view))) != null) {
                            i = R.id.navigation_location;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.navigation_txt;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    return new NavigationMapCardLayoutBinding((RelativeLayout) view, linearLayout, textView, lottieAnimationView, linearLayout2, textView2, viewFindChildViewById, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static NavigationMapCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NavigationMapCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.navigation_map_card_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
