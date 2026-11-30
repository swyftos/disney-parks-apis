package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemSelectedGuestSectionBinding implements a {
    public final View headerBottomLine;
    public final TextView headerTitle;
    private final LinearLayout rootView;

    private ItemSelectedGuestSectionBinding(LinearLayout linearLayout, View view, TextView textView) {
        this.rootView = linearLayout;
        this.headerBottomLine = view;
        this.headerTitle = textView;
    }

    public static ItemSelectedGuestSectionBinding bind(View view) {
        int i = R.id.header_bottom_line;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.header_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new ItemSelectedGuestSectionBinding((LinearLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemSelectedGuestSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSelectedGuestSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_selected_guest_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
