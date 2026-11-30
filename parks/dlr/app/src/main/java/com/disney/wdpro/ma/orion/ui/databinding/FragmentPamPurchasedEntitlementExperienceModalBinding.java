package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentPamPurchasedEntitlementExperienceModalBinding implements a {
    public final RecyclerView pamPurchasedEntitlementRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentPamPurchasedEntitlementExperienceModalBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.pamPurchasedEntitlementRecyclerView = recyclerView;
    }

    public static FragmentPamPurchasedEntitlementExperienceModalBinding bind(View view) {
        int i = R.id.pamPurchasedEntitlementRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new FragmentPamPurchasedEntitlementExperienceModalBinding((ConstraintLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPamPurchasedEntitlementExperienceModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPamPurchasedEntitlementExperienceModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pam_purchased_entitlement_experience_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
