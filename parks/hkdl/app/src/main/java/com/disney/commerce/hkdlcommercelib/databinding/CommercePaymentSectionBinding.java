package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommercePaymentSectionBinding implements a {
    private final LinearLayout rootView;
    public final RecyclerView rvPayments;
    public final View topSeparator;
    public final TextView tvName;

    private CommercePaymentSectionBinding(LinearLayout linearLayout, RecyclerView recyclerView, View view, TextView textView) {
        this.rootView = linearLayout;
        this.rvPayments = recyclerView;
        this.topSeparator = view;
        this.tvName = textView;
    }

    public static CommercePaymentSectionBinding bind(View view) {
        View viewA;
        int i = R.id.rvPayments;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null && (viewA = b.a(view, (i = R.id.topSeparator))) != null) {
            i = R.id.tvName;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new CommercePaymentSectionBinding((LinearLayout) view, recyclerViewA, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommercePaymentSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommercePaymentSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_payment_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
