package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AnimatedAlertWithFabBinding implements a {
    public final ImageView animatedAlertWithFabFloatingActionButton;
    public final RelativeLayout attractionPreviewWallAlertContainer;
    private final RelativeLayout rootView;

    private AnimatedAlertWithFabBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.animatedAlertWithFabFloatingActionButton = imageView;
        this.attractionPreviewWallAlertContainer = relativeLayout2;
    }

    public static AnimatedAlertWithFabBinding bind(View view) {
        int i = R.id.animated_alert_with_fab_floating_action_button;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new AnimatedAlertWithFabBinding(relativeLayout, imageView, relativeLayout);
    }

    public static AnimatedAlertWithFabBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AnimatedAlertWithFabBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.animated_alert_with_fab, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
