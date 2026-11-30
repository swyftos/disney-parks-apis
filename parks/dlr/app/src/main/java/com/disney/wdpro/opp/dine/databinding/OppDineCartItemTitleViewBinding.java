package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCartItemTitleViewBinding implements a {
    private final LinearLayout rootView;

    private OppDineCartItemTitleViewBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static OppDineCartItemTitleViewBinding bind(View view) {
        if (view != null) {
            return new OppDineCartItemTitleViewBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineCartItemTitleViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCartItemTitleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_cart_item_title_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
