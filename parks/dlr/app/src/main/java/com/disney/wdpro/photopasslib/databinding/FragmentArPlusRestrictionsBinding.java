package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragmentArPlusRestrictionsBinding implements a {
    public final ConstraintLayout arPlusExploreLensesGenieContainer;
    public final ArPlusHeaderBinding arPlusRestrictionHeader;
    public final TextView arPlusRestrictionsDetails;
    private final ConstraintLayout rootView;

    private FragmentArPlusRestrictionsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ArPlusHeaderBinding arPlusHeaderBinding, TextView textView) {
        this.rootView = constraintLayout;
        this.arPlusExploreLensesGenieContainer = constraintLayout2;
        this.arPlusRestrictionHeader = arPlusHeaderBinding;
        this.arPlusRestrictionsDetails = textView;
    }

    public static FragmentArPlusRestrictionsBinding bind(View view) {
        View viewA;
        int i = R.id.ar_plus_explore_lenses_genie_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null && (viewA = b.a(view, (i = R.id.ar_plus_restriction_header))) != null) {
            ArPlusHeaderBinding arPlusHeaderBindingBind = ArPlusHeaderBinding.bind(viewA);
            int i2 = R.id.ar_plus_restrictions_details;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new FragmentArPlusRestrictionsBinding((ConstraintLayout) view, constraintLayoutA, arPlusHeaderBindingBind, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentArPlusRestrictionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentArPlusRestrictionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ar_plus_restrictions, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
