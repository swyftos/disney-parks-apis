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
public final class ItemScanandgoSectionTitleBinding implements a {
    public final View bottomDivider;
    private final LinearLayout rootView;
    public final TextView sectionTitle;
    public final View topDivider;

    private ItemScanandgoSectionTitleBinding(LinearLayout linearLayout, View view, TextView textView, View view2) {
        this.rootView = linearLayout;
        this.bottomDivider = view;
        this.sectionTitle = textView;
        this.topDivider = view2;
    }

    public static ItemScanandgoSectionTitleBinding bind(View view) {
        View viewA;
        int i = R.id.bottomDivider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            i = R.id.sectionTitle;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA = b.a(view, (i = R.id.topDivider))) != null) {
                return new ItemScanandgoSectionTitleBinding((LinearLayout) view, viewA2, textView, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemScanandgoSectionTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemScanandgoSectionTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_scanandgo_section_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
