package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemSectionBinding implements a {
    public final View fadeView;
    public final View headerBottomLine;
    public final TextView headerTitle;
    private final RelativeLayout rootView;

    private ItemSectionBinding(RelativeLayout relativeLayout, View view, View view2, TextView textView) {
        this.rootView = relativeLayout;
        this.fadeView = view;
        this.headerBottomLine = view2;
        this.headerTitle = textView;
    }

    public static ItemSectionBinding bind(View view) {
        View viewA;
        int i = R.id.fade_view;
        View viewA2 = b.a(view, i);
        if (viewA2 != null && (viewA = b.a(view, (i = R.id.header_bottom_line))) != null) {
            i = R.id.header_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItemSectionBinding((RelativeLayout) view, viewA2, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
