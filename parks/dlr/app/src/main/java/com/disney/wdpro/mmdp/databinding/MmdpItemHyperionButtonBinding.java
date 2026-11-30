package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.custom_views.MmdpButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpItemHyperionButtonBinding implements a {
    public final MmdpButton btn;
    private final FrameLayout rootView;

    private MmdpItemHyperionButtonBinding(FrameLayout frameLayout, MmdpButton mmdpButton) {
        this.rootView = frameLayout;
        this.btn = mmdpButton;
    }

    public static MmdpItemHyperionButtonBinding bind(View view) {
        int i = R.id.btn;
        MmdpButton mmdpButton = (MmdpButton) b.a(view, i);
        if (mmdpButton != null) {
            return new MmdpItemHyperionButtonBinding((FrameLayout) view, mmdpButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpItemHyperionButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemHyperionButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_hyperion_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
