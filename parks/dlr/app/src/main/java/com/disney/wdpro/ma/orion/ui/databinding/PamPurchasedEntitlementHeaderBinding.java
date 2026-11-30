package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementHeaderBinding implements a {
    public final ConstraintLayout pamPurchasedEntitlementHeader;
    private final ConstraintLayout rootView;
    public final TextView tvExperienceDate;
    public final TextView tvExperienceTitle;

    private PamPurchasedEntitlementHeaderBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.pamPurchasedEntitlementHeader = constraintLayout2;
        this.tvExperienceDate = textView;
        this.tvExperienceTitle = textView2;
    }

    public static PamPurchasedEntitlementHeaderBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.tvExperienceDate;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tvExperienceTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new PamPurchasedEntitlementHeaderBinding(constraintLayout, constraintLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PamPurchasedEntitlementHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PamPurchasedEntitlementHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pam_purchased_entitlement_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
