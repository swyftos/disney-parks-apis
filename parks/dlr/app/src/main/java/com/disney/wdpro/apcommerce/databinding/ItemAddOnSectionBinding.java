package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemAddOnSectionBinding implements a {
    public final ExpandableView apCommerceAddonGuestSelectionExpandableView;
    public final View headerBottomLine;
    private final LinearLayout rootView;
    public final TextView sectionDescription;
    public final LinearLayout sectionDescriptionLayout;
    public final TextView sectionTitle;

    private ItemAddOnSectionBinding(LinearLayout linearLayout, ExpandableView expandableView, View view, TextView textView, LinearLayout linearLayout2, TextView textView2) {
        this.rootView = linearLayout;
        this.apCommerceAddonGuestSelectionExpandableView = expandableView;
        this.headerBottomLine = view;
        this.sectionDescription = textView;
        this.sectionDescriptionLayout = linearLayout2;
        this.sectionTitle = textView2;
    }

    public static ItemAddOnSectionBinding bind(View view) {
        View viewA;
        int i = R.id.ap_commerce_addon_guest_selection_expandable_view;
        ExpandableView expandableViewA = b.a(view, i);
        if (expandableViewA != null && (viewA = b.a(view, (i = R.id.header_bottom_line))) != null) {
            i = R.id.section_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.section_description_layout;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.section_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new ItemAddOnSectionBinding((LinearLayout) view, expandableViewA, viewA, textView, linearLayout, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAddOnSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAddOnSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_add_on_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
