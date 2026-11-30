package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceVoucherInfoItemCheckboxItemBinding implements a {
    public final View checkbox;
    public final LinearLayout container;
    public final View divider;
    private final LinearLayout rootView;
    public final TextView subtitle;
    public final TextView title;

    private CommerceVoucherInfoItemCheckboxItemBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, View view2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.checkbox = view;
        this.container = linearLayout2;
        this.divider = view2;
        this.subtitle = textView;
        this.title = textView2;
    }

    public static CommerceVoucherInfoItemCheckboxItemBinding bind(View view) {
        View viewA;
        int i = R.id.checkbox;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            i = R.id.container;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (viewA = b.a(view, (i = R.id.divider))) != null) {
                i = R.id.subtitle;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new CommerceVoucherInfoItemCheckboxItemBinding((LinearLayout) view, viewA2, linearLayout, viewA, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceVoucherInfoItemCheckboxItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceVoucherInfoItemCheckboxItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_voucher_info_item_checkbox_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
