package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.widget.CustomItemPicker;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemTicketQuantitySelectorBinding implements a {
    public final CustomItemPicker customNumberTicketsPicker;
    private final FrameLayout rootView;

    private ItemTicketQuantitySelectorBinding(FrameLayout frameLayout, CustomItemPicker customItemPicker) {
        this.rootView = frameLayout;
        this.customNumberTicketsPicker = customItemPicker;
    }

    public static ItemTicketQuantitySelectorBinding bind(View view) {
        int i = R.id.customNumberTicketsPicker;
        CustomItemPicker customItemPickerA = b.a(view, i);
        if (customItemPickerA != null) {
            return new ItemTicketQuantitySelectorBinding((FrameLayout) view, customItemPickerA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemTicketQuantitySelectorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemTicketQuantitySelectorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ticket_quantity_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
