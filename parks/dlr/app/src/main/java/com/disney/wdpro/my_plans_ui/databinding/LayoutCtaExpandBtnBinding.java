package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.RotatingView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class LayoutCtaExpandBtnBinding implements a {
    public final RotatingView ctaCollapseBtn;
    private final RotatingView rootView;

    private LayoutCtaExpandBtnBinding(RotatingView rotatingView, RotatingView rotatingView2) {
        this.rootView = rotatingView;
        this.ctaCollapseBtn = rotatingView2;
    }

    public static LayoutCtaExpandBtnBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RotatingView rotatingView = (RotatingView) view;
        return new LayoutCtaExpandBtnBinding(rotatingView, rotatingView);
    }

    public static LayoutCtaExpandBtnBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutCtaExpandBtnBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_cta_expand_btn, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RotatingView getRoot() {
        return this.rootView;
    }
}
