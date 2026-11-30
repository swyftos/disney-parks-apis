package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.apcommerce.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemCompareBinding implements a {
    public final Button comparePassesBtn;
    private final Button rootView;

    private ItemCompareBinding(Button button, Button button2) {
        this.rootView = button;
        this.comparePassesBtn = button2;
    }

    public static ItemCompareBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Button button = (Button) view;
        return new ItemCompareBinding(button, button);
    }

    public static ItemCompareBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemCompareBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_compare, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Button getRoot() {
        return this.rootView;
    }
}
