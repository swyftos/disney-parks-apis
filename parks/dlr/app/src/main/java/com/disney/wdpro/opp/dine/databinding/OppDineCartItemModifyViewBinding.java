package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCartItemModifyViewBinding implements a {
    public final TextView oppDineCartItemModifyDelete;
    public final TextView oppDineCartItemModifyEdit;
    private final LinearLayout rootView;

    private OppDineCartItemModifyViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.oppDineCartItemModifyDelete = textView;
        this.oppDineCartItemModifyEdit = textView2;
    }

    public static OppDineCartItemModifyViewBinding bind(View view) {
        int i = R.id.opp_dine_cart_item_modify_delete;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_cart_item_modify_edit;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineCartItemModifyViewBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineCartItemModifyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCartItemModifyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_cart_item_modify_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
