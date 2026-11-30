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
public final class CommerceExpandableSectionBinding implements a {
    public final LinearLayout loCollapsed;
    public final LinearLayout loExpanded;
    public final RecyclerView recyclerView;
    private final LinearLayout rootView;
    public final TextView tvCollapsedTitle;
    public final TextView tvDescription;
    public final TextView tvExpandedTitle;
    public final TextView tvRemarks;
    public final View vSeparatorLarge;
    public final View vSeparatorSmall;

    private CommerceExpandableSectionBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, View view2) {
        this.rootView = linearLayout;
        this.loCollapsed = linearLayout2;
        this.loExpanded = linearLayout3;
        this.recyclerView = recyclerView;
        this.tvCollapsedTitle = textView;
        this.tvDescription = textView2;
        this.tvExpandedTitle = textView3;
        this.tvRemarks = textView4;
        this.vSeparatorLarge = view;
        this.vSeparatorSmall = view2;
    }

    public static CommerceExpandableSectionBinding bind(View view) {
        RecyclerView recyclerViewA;
        View viewA;
        View viewA2;
        int i = R.id.loCollapsed;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.loExpanded;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null && (recyclerViewA = b.a(view, (i = R.id.recyclerView))) != null) {
                i = R.id.tvCollapsedTitle;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tvDescription;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.tvExpandedTitle;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.tvRemarks;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null && (viewA = b.a(view, (i = R.id.vSeparatorLarge))) != null && (viewA2 = b.a(view, (i = R.id.vSeparatorSmall))) != null) {
                                return new CommerceExpandableSectionBinding((LinearLayout) view, linearLayout, linearLayout2, recyclerViewA, textView, textView2, textView3, textView4, viewA, viewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceExpandableSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceExpandableSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_expandable_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
