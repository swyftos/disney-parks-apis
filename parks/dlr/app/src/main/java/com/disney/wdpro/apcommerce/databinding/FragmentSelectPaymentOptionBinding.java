package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentSelectPaymentOptionBinding implements a {
    public final Button apSelectPaymentContinueBtn;
    private final RelativeLayout rootView;
    public final RecyclerView selectPaymentOptionRecyclerView;

    private FragmentSelectPaymentOptionBinding(RelativeLayout relativeLayout, Button button, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.apSelectPaymentContinueBtn = button;
        this.selectPaymentOptionRecyclerView = recyclerView;
    }

    public static FragmentSelectPaymentOptionBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.ap_select_payment_continue_btn;
        Button button = (Button) b.a(view, i);
        if (button == null || (recyclerViewA = b.a(view, (i = R.id.select_payment_option_recycler_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentSelectPaymentOptionBinding((RelativeLayout) view, button, recyclerViewA);
    }

    public static FragmentSelectPaymentOptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSelectPaymentOptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_select_payment_option, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
