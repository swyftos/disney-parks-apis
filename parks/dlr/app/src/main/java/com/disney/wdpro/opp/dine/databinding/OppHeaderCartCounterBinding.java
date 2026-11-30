package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppHeaderCartCounterBinding implements a {
    public final TextView oppDineHeaderBlueIcon;
    public final TextView oppDineHeaderBlueTextview;
    public final FrameLayout oppDineHeaderCounterContainer;
    public final ImageView oppDineHeaderPlusTextview;
    private final FrameLayout rootView;

    private OppHeaderCartCounterBinding(FrameLayout frameLayout, TextView textView, TextView textView2, FrameLayout frameLayout2, ImageView imageView) {
        this.rootView = frameLayout;
        this.oppDineHeaderBlueIcon = textView;
        this.oppDineHeaderBlueTextview = textView2;
        this.oppDineHeaderCounterContainer = frameLayout2;
        this.oppDineHeaderPlusTextview = imageView;
    }

    public static OppHeaderCartCounterBinding bind(View view) {
        int i = R.id.opp_dine_header_blue_icon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_header_blue_textview;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_header_counter_container;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    i = R.id.opp_dine_header_plus_textview;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        return new OppHeaderCartCounterBinding((FrameLayout) view, textView, textView2, frameLayout, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppHeaderCartCounterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppHeaderCartCounterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_header_cart_counter, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
