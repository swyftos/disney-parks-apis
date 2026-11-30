package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderAtwTimeUpFragmentBinding implements a {
    public final ComposeView composeTimeUpWindow;
    private final ConstraintLayout rootView;

    private MobileOrderAtwTimeUpFragmentBinding(ConstraintLayout constraintLayout, ComposeView composeView) {
        this.rootView = constraintLayout;
        this.composeTimeUpWindow = composeView;
    }

    public static MobileOrderAtwTimeUpFragmentBinding bind(View view) {
        int i = R.id.composeTimeUpWindow;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null) {
            return new MobileOrderAtwTimeUpFragmentBinding((ConstraintLayout) view, composeViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MobileOrderAtwTimeUpFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MobileOrderAtwTimeUpFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mobile_order_atw_time_up_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
