package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.dashboard.PillButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewMyPlansQsrCtaBinding implements a {
    public final PillButton btnQsrCta;
    private final ConstraintLayout rootView;

    private ViewMyPlansQsrCtaBinding(ConstraintLayout constraintLayout, PillButton pillButton) {
        this.rootView = constraintLayout;
        this.btnQsrCta = pillButton;
    }

    public static ViewMyPlansQsrCtaBinding bind(View view) {
        int i = R.id.btn_qsr_cta;
        PillButton pillButtonA = b.a(view, i);
        if (pillButtonA != null) {
            return new ViewMyPlansQsrCtaBinding((ConstraintLayout) view, pillButtonA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMyPlansQsrCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMyPlansQsrCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_my_plans_qsr_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
