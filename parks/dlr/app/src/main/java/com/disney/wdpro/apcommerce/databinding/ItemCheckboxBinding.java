package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemCheckboxBinding implements a {
    public final DisneyCheckBox checkboxSelect;
    public final View headerTopLine;
    private final LinearLayout rootView;

    private ItemCheckboxBinding(LinearLayout linearLayout, DisneyCheckBox disneyCheckBox, View view) {
        this.rootView = linearLayout;
        this.checkboxSelect = disneyCheckBox;
        this.headerTopLine = view;
    }

    public static ItemCheckboxBinding bind(View view) {
        View viewA;
        int i = R.id.checkbox_select;
        DisneyCheckBox disneyCheckBoxA = b.a(view, i);
        if (disneyCheckBoxA == null || (viewA = b.a(view, (i = R.id.header_top_line))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemCheckboxBinding((LinearLayout) view, disneyCheckBoxA, viewA);
    }

    public static ItemCheckboxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemCheckboxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_checkbox, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
