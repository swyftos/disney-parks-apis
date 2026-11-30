package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemApSaleAddonBinding implements a {
    public final LinearLayout addonItemHeaderGroup;
    public final CheckBox checkboxSelectAddonItem;
    private final LinearLayout rootView;
    public final TextView textViewMobileDescription;
    public final TextView textviewAddonPriceValue;

    private ItemApSaleAddonBinding(LinearLayout linearLayout, LinearLayout linearLayout2, CheckBox checkBox, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.addonItemHeaderGroup = linearLayout2;
        this.checkboxSelectAddonItem = checkBox;
        this.textViewMobileDescription = textView;
        this.textviewAddonPriceValue = textView2;
    }

    public static ItemApSaleAddonBinding bind(View view) {
        int i = R.id.addon_item_header_group;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.checkbox_select_addon_item;
            CheckBox checkBox = (CheckBox) b.a(view, i);
            if (checkBox != null) {
                i = R.id.text_view_mobile_description;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.textview_addon_price_value;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new ItemApSaleAddonBinding((LinearLayout) view, linearLayout, checkBox, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemApSaleAddonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemApSaleAddonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ap_sale_addon, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
