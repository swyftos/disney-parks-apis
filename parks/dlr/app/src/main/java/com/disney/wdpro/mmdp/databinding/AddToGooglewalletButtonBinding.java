package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class AddToGooglewalletButtonBinding implements a {
    private final RelativeLayout rootView;

    private AddToGooglewalletButtonBinding(RelativeLayout relativeLayout) {
        this.rootView = relativeLayout;
    }

    public static AddToGooglewalletButtonBinding bind(View view) {
        if (view != null) {
            return new AddToGooglewalletButtonBinding((RelativeLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static AddToGooglewalletButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddToGooglewalletButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.add_to_googlewallet_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
