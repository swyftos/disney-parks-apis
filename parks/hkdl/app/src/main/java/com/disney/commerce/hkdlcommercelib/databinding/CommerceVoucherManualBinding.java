package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceVoucherManualBinding implements a {
    public final LinearLayout helpLinkContainer;
    public final TextView helpLinkLabel;
    public final LinearLayout manualInputContainer;
    public final RecyclerView recyclerView;
    private final NestedScrollView rootView;
    public final TextView subtitle;
    public final TextView title;

    private CommerceVoucherManualBinding(NestedScrollView nestedScrollView, LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView2, TextView textView3) {
        this.rootView = nestedScrollView;
        this.helpLinkContainer = linearLayout;
        this.helpLinkLabel = textView;
        this.manualInputContainer = linearLayout2;
        this.recyclerView = recyclerView;
        this.subtitle = textView2;
        this.title = textView3;
    }

    public static CommerceVoucherManualBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.helpLinkContainer;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.helpLinkLabel;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.manualInputContainer;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null) {
                    i = R.id.subtitle;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new CommerceVoucherManualBinding((NestedScrollView) view, linearLayout, textView, linearLayout2, recyclerViewA, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceVoucherManualBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceVoucherManualBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_voucher_manual, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
