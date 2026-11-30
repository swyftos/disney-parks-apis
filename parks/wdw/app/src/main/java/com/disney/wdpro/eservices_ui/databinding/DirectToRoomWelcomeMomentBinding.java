package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomWelcomeMomentBinding implements a {
    public final LottieAnimationView lottieView;
    private final RelativeLayout rootView;
    public final TextView welcomeMomentDescription;
    public final TextView welcomeMomentTitle;

    private DirectToRoomWelcomeMomentBinding(RelativeLayout relativeLayout, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.lottieView = lottieAnimationView;
        this.welcomeMomentDescription = textView;
        this.welcomeMomentTitle = textView2;
    }

    public static DirectToRoomWelcomeMomentBinding bind(View view) {
        int i = R.id.lottie_view;
        LottieAnimationView lottieAnimationViewA = b.a(view, i);
        if (lottieAnimationViewA != null) {
            i = R.id.welcome_moment_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.welcome_moment_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new DirectToRoomWelcomeMomentBinding((RelativeLayout) view, lottieAnimationViewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DirectToRoomWelcomeMomentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomWelcomeMomentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_welcome_moment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
