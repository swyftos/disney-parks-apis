package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanOptionsCartItemTitleViewBinding implements a {
    private final LinearLayout rootView;

    private OppDinePlanOptionsCartItemTitleViewBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static OppDinePlanOptionsCartItemTitleViewBinding bind(View view) {
        if (view != null) {
            return new OppDinePlanOptionsCartItemTitleViewBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDinePlanOptionsCartItemTitleViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOptionsCartItemTitleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_options_cart_item_title_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
