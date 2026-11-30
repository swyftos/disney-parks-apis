package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceVoucherInfoItemBinding implements a {
    public final RecyclerView checkboxRecyclerView;
    public final ImageView icon;
    public final TextView label;
    private final LinearLayout rootView;
    public final TextView title;
    public final LinearLayout voucherHeaderContainer;

    private CommerceVoucherInfoItemBinding(LinearLayout linearLayout, RecyclerView recyclerView, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.checkboxRecyclerView = recyclerView;
        this.icon = imageView;
        this.label = textView;
        this.title = textView2;
        this.voucherHeaderContainer = linearLayout2;
    }

    public static CommerceVoucherInfoItemBinding bind(View view) {
        int i = R.id.checkboxRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.label;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.voucherHeaderContainer;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            return new CommerceVoucherInfoItemBinding((LinearLayout) view, recyclerViewA, imageView, textView, textView2, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceVoucherInfoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceVoucherInfoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_voucher_info_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
