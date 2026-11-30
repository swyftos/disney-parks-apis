package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItemScanngoPastOrderNoticeBinding implements a {
    public final TextView notice;
    private final LinearLayout rootView;

    private ItemScanngoPastOrderNoticeBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.notice = textView;
    }

    public static ItemScanngoPastOrderNoticeBinding bind(View view) {
        int i = R.id.notice;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ItemScanngoPastOrderNoticeBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemScanngoPastOrderNoticeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemScanngoPastOrderNoticeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_scanngo_past_order_notice, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
