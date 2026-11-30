package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ToggleButton;
import com.disney.wdpro.apcommerce.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemBlockOutCalendarFilterButtonBinding implements a {
    private final ToggleButton rootView;

    private ItemBlockOutCalendarFilterButtonBinding(ToggleButton toggleButton) {
        this.rootView = toggleButton;
    }

    public static ItemBlockOutCalendarFilterButtonBinding bind(View view) {
        if (view != null) {
            return new ItemBlockOutCalendarFilterButtonBinding((ToggleButton) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemBlockOutCalendarFilterButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemBlockOutCalendarFilterButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_block_out_calendar_filter_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ToggleButton getRoot() {
        return this.rootView;
    }
}
