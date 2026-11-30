package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceVoucherInfoBinding implements a {
    public final HyperionButton confirmButton;
    public final View emptyView;
    public final LinearLayout emptyViewContainer;
    public final TextView label;
    public final RecyclerView notEligibleVoucherRecyclerView;
    public final TextView notEligibleVoucherSubtitle;
    public final TextView notEligibleVoucherTitle;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final LinearLayout stickyBottomContainer;
    public final View stickyBottomDivider;
    public final View systemErrorView;
    public final LinearLayout systemErrorViewContainer;
    public final HKDLToolbar toolBar;

    private CommerceVoucherInfoBinding(LinearLayout linearLayout, HyperionButton hyperionButton, View view, LinearLayout linearLayout2, TextView textView, RecyclerView recyclerView, TextView textView2, TextView textView3, RecyclerView recyclerView2, LinearLayout linearLayout3, View view2, View view3, LinearLayout linearLayout4, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.confirmButton = hyperionButton;
        this.emptyView = view;
        this.emptyViewContainer = linearLayout2;
        this.label = textView;
        this.notEligibleVoucherRecyclerView = recyclerView;
        this.notEligibleVoucherSubtitle = textView2;
        this.notEligibleVoucherTitle = textView3;
        this.recyclerView = recyclerView2;
        this.stickyBottomContainer = linearLayout3;
        this.stickyBottomDivider = view2;
        this.systemErrorView = view3;
        this.systemErrorViewContainer = linearLayout4;
        this.toolBar = hKDLToolbar;
    }

    public static CommerceVoucherInfoBinding bind(View view) {
        View viewA;
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        View viewA2;
        View viewA3;
        int i = R.id.confirmButton;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null && (viewA = b.a(view, (i = R.id.emptyView))) != null) {
            i = R.id.emptyViewContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.label;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (recyclerViewA = b.a(view, (i = R.id.notEligibleVoucherRecyclerView))) != null) {
                    i = R.id.notEligibleVoucherSubtitle;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.notEligibleVoucherTitle;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null && (recyclerViewA2 = b.a(view, (i = R.id.recyclerView))) != null) {
                            i = R.id.stickyBottomContainer;
                            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                            if (linearLayout2 != null && (viewA2 = b.a(view, (i = R.id.stickyBottomDivider))) != null && (viewA3 = b.a(view, (i = R.id.systemErrorView))) != null) {
                                i = R.id.systemErrorViewContainer;
                                LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                                if (linearLayout3 != null) {
                                    i = R.id.toolBar;
                                    HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                                    if (hKDLToolbar != null) {
                                        return new CommerceVoucherInfoBinding((LinearLayout) view, hyperionButtonA, viewA, linearLayout, textView, recyclerViewA, textView2, textView3, recyclerViewA2, linearLayout2, viewA2, viewA3, linearLayout3, hKDLToolbar);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceVoucherInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceVoucherInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_voucher_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
