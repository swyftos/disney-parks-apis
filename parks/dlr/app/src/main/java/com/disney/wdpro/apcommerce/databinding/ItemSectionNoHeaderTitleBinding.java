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
public final class ItemSectionNoHeaderTitleBinding implements a {
    public final View fadeView;
    public final View headerBottomLine;
    public final TextView headerTitle;
    private final RelativeLayout rootView;

    private ItemSectionNoHeaderTitleBinding(RelativeLayout relativeLayout, View view, View view2, TextView textView) {
        this.rootView = relativeLayout;
        this.fadeView = view;
        this.headerBottomLine = view2;
        this.headerTitle = textView;
    }

    public static ItemSectionNoHeaderTitleBinding bind(View view) {
        View viewA;
        int i = R.id.fade_view;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (viewA = b.a(view, (i = R.id.header_bottom_line))) != null) {
            i = R.id.header_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItemSectionNoHeaderTitleBinding((RelativeLayout) view, viewA2, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemSectionNoHeaderTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSectionNoHeaderTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_section_no_header_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
