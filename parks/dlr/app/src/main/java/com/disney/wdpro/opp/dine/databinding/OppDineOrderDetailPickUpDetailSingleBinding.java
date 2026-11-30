package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailPickUpDetailSingleBinding implements a {
    public final TextView oppDinePickUpDetailContent;
    public final TextView oppDinePickUpDetailTitle;
    private final ConstraintLayout rootView;

    private OppDineOrderDetailPickUpDetailSingleBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.oppDinePickUpDetailContent = textView;
        this.oppDinePickUpDetailTitle = textView2;
    }

    public static OppDineOrderDetailPickUpDetailSingleBinding bind(View view) {
        int i = R.id.opp_dine_pick_up_detail_content;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_pick_up_detail_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OppDineOrderDetailPickUpDetailSingleBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailPickUpDetailSingleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailPickUpDetailSingleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_pick_up_detail_single, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
