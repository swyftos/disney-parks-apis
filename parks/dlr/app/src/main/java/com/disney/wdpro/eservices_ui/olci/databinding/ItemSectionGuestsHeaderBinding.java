package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ItemSectionGuestsHeaderBinding implements a {
    private final TextView rootView;
    public final TextView txtPinsGuestHeader;

    private ItemSectionGuestsHeaderBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.txtPinsGuestHeader = textView2;
    }

    public static ItemSectionGuestsHeaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new ItemSectionGuestsHeaderBinding(textView, textView);
    }

    public static ItemSectionGuestsHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSectionGuestsHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_section_guests_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
