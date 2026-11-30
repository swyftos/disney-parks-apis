package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemGenericSectionWithTopBarBinding implements a {
    public final View fadeView;
    public final View headerBottomLine;
    public final TextView headerTitle;
    public final View headerTopLine;
    private final RelativeLayout rootView;

    private ItemGenericSectionWithTopBarBinding(RelativeLayout relativeLayout, View view, View view2, TextView textView, View view3) {
        this.rootView = relativeLayout;
        this.fadeView = view;
        this.headerBottomLine = view2;
        this.headerTitle = textView;
        this.headerTopLine = view3;
    }

    public static ItemGenericSectionWithTopBarBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.fade_view;
        View viewA3 = b.a(view, i);
        if (viewA3 != null && (viewA = b.a(view, (i = R.id.header_bottom_line))) != null) {
            i = R.id.header_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (viewA2 = b.a(view, (i = R.id.header_top_line))) != null) {
                return new ItemGenericSectionWithTopBarBinding((RelativeLayout) view, viewA3, viewA, textView, viewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemGenericSectionWithTopBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemGenericSectionWithTopBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_generic_section_with_top_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
