package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.disney.wdpro.tangram_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewGravityHeaderBinding implements ViewBinding {
    public final SimpleBanner headerBanner;
    private final ConstraintLayout rootView;

    private ViewGravityHeaderBinding(ConstraintLayout constraintLayout, SimpleBanner simpleBanner) {
        this.rootView = constraintLayout;
        this.headerBanner = simpleBanner;
    }

    public static ViewGravityHeaderBinding bind(View view) {
        int i = R.id.header_banner;
        SimpleBanner simpleBanner = (SimpleBanner) ViewBindings.findChildViewById(view, i);
        if (simpleBanner != null) {
            return new ViewGravityHeaderBinding((ConstraintLayout) view, simpleBanner);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewGravityHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewGravityHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_gravity_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
