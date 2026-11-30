package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemUnavailableSectionBinding implements a {
    public final View fadeView;
    public final View headerBottomLine;
    public final View headerShadow;
    public final TextView headerTitle;
    public final View headerTopLine;
    private final LinearLayout rootView;
    public final TextView unavailableDescription;

    private ItemUnavailableSectionBinding(LinearLayout linearLayout, View view, View view2, View view3, TextView textView, View view4, TextView textView2) {
        this.rootView = linearLayout;
        this.fadeView = view;
        this.headerBottomLine = view2;
        this.headerShadow = view3;
        this.headerTitle = textView;
        this.headerTopLine = view4;
        this.unavailableDescription = textView2;
    }

    public static ItemUnavailableSectionBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i = R.id.fade_view;
        View viewA4 = b.a(view, i);
        if (viewA4 != null && (viewA = b.a(view, (i = R.id.header_bottom_line))) != null && (viewA2 = b.a(view, (i = R.id.header_shadow))) != null) {
            i = R.id.header_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA3 = b.a(view, (i = R.id.header_top_line))) != null) {
                i = R.id.unavailable_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new ItemUnavailableSectionBinding((LinearLayout) view, viewA4, viewA, viewA2, textView, viewA3, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemUnavailableSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemUnavailableSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_unavailable_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
