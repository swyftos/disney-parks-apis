package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemGenericSectionWithTopBarAndShadowBinding implements a {
    public final View fadeView;
    public final View headerBottomLine;
    public final RelativeLayout headerContainer;
    public final View headerShadow;
    public final TextView headerTitle;
    public final View headerTopLine;
    private final LinearLayout rootView;

    private ItemGenericSectionWithTopBarAndShadowBinding(LinearLayout linearLayout, View view, View view2, RelativeLayout relativeLayout, View view3, TextView textView, View view4) {
        this.rootView = linearLayout;
        this.fadeView = view;
        this.headerBottomLine = view2;
        this.headerContainer = relativeLayout;
        this.headerShadow = view3;
        this.headerTitle = textView;
        this.headerTopLine = view4;
    }

    public static ItemGenericSectionWithTopBarAndShadowBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        int i = R.id.fade_view;
        View viewA4 = b.a(view, i);
        if (viewA4 != null && (viewA = b.a(view, (i = R.id.header_bottom_line))) != null) {
            i = R.id.header_container;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null && (viewA2 = b.a(view, (i = R.id.header_shadow))) != null) {
                i = R.id.header_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (viewA3 = b.a(view, (i = R.id.header_top_line))) != null) {
                    return new ItemGenericSectionWithTopBarAndShadowBinding((LinearLayout) view, viewA4, viewA, relativeLayout, viewA2, textView, viewA3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemGenericSectionWithTopBarAndShadowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemGenericSectionWithTopBarAndShadowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_generic_section_with_top_bar_and_shadow, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
