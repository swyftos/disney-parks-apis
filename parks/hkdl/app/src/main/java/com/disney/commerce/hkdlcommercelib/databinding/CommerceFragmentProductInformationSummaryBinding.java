package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceFragmentProductInformationSummaryBinding implements a {
    public final NestedScrollView nsv;
    public final LinearLayout pageContainer;
    public final RecyclerView recyclerViewSummaryItem;
    public final TextView remark;
    private final LinearLayout rootView;
    public final TextView subtitle;
    public final TextView title;
    public final HKDLToolbar toolbar;

    private CommerceFragmentProductInformationSummaryBinding(LinearLayout linearLayout, NestedScrollView nestedScrollView, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, HKDLToolbar hKDLToolbar) {
        this.rootView = linearLayout;
        this.nsv = nestedScrollView;
        this.pageContainer = linearLayout2;
        this.recyclerViewSummaryItem = recyclerView;
        this.remark = textView;
        this.subtitle = textView2;
        this.title = textView3;
        this.toolbar = hKDLToolbar;
    }

    public static CommerceFragmentProductInformationSummaryBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.nsv;
        NestedScrollView nestedScrollViewA = b.a(view, i);
        if (nestedScrollViewA != null) {
            i = R.id.pageContainer;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (recyclerViewA = b.a(view, (i = R.id.recyclerViewSummaryItem))) != null) {
                i = R.id.remark;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.subtitle;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.toolbar;
                            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                            if (hKDLToolbar != null) {
                                return new CommerceFragmentProductInformationSummaryBinding((LinearLayout) view, nestedScrollViewA, linearLayout, recyclerViewA, textView, textView2, textView3, hKDLToolbar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceFragmentProductInformationSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceFragmentProductInformationSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_fragment_product_information_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
