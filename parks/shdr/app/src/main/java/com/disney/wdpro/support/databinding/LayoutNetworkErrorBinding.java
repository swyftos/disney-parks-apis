package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.CountdownButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class LayoutNetworkErrorBinding implements ViewBinding {
    public final CountdownButton buttonNetworkRetry;
    public final AppCompatImageView randomErrorImageViewId;
    private final RelativeLayout rootView;

    private LayoutNetworkErrorBinding(RelativeLayout relativeLayout, CountdownButton countdownButton, AppCompatImageView appCompatImageView) {
        this.rootView = relativeLayout;
        this.buttonNetworkRetry = countdownButton;
        this.randomErrorImageViewId = appCompatImageView;
    }

    public static LayoutNetworkErrorBinding bind(View view) {
        int i = R.id.button_network_retry;
        CountdownButton countdownButton = (CountdownButton) ViewBindings.findChildViewById(view, i);
        if (countdownButton != null) {
            i = R.id.random_error_image_view_id;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                return new LayoutNetworkErrorBinding((RelativeLayout) view, countdownButton, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutNetworkErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutNetworkErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_network_error, viewGroup, false);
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
