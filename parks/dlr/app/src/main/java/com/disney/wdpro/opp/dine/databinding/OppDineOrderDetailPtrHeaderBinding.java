package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailPtrHeaderBinding implements a {
    public final TextView loadingMessage;
    public final ProgressWheel progressWheel;
    private final LinearLayout rootView;

    private OppDineOrderDetailPtrHeaderBinding(LinearLayout linearLayout, TextView textView, ProgressWheel progressWheel) {
        this.rootView = linearLayout;
        this.loadingMessage = textView;
        this.progressWheel = progressWheel;
    }

    public static OppDineOrderDetailPtrHeaderBinding bind(View view) {
        ProgressWheel progressWheelA;
        int i = R.id.loadingMessage;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (progressWheelA = b.a(view, (i = R.id.progressWheel))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineOrderDetailPtrHeaderBinding((LinearLayout) view, textView, progressWheelA);
    }

    public static OppDineOrderDetailPtrHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailPtrHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_ptr_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
