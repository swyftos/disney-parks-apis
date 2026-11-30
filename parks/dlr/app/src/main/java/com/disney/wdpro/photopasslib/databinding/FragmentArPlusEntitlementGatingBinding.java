package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragmentArPlusEntitlementGatingBinding implements a {
    public final Button arPlusEntitlementGatingCloseButton;
    public final Button arPlusEntitlementGatingGetPlusButton;
    private final ConstraintLayout rootView;

    private FragmentArPlusEntitlementGatingBinding(ConstraintLayout constraintLayout, Button button, Button button2) {
        this.rootView = constraintLayout;
        this.arPlusEntitlementGatingCloseButton = button;
        this.arPlusEntitlementGatingGetPlusButton = button2;
    }

    public static FragmentArPlusEntitlementGatingBinding bind(View view) {
        int i = R.id.ar_plus_entitlement_gating_close_button;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.ar_plus_entitlement_gating_get_plus_button;
            Button button2 = (Button) b.a(view, i);
            if (button2 != null) {
                return new FragmentArPlusEntitlementGatingBinding((ConstraintLayout) view, button, button2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentArPlusEntitlementGatingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentArPlusEntitlementGatingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ar_plus_entitlement_gating, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
