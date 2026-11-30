package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceTimeslotChipBinding implements a {
    public final HyperionButton btnTimeslot;
    private final FrameLayout rootView;

    private CommerceTimeslotChipBinding(FrameLayout frameLayout, HyperionButton hyperionButton) {
        this.rootView = frameLayout;
        this.btnTimeslot = hyperionButton;
    }

    public static CommerceTimeslotChipBinding bind(View view) {
        int i = R.id.btnTimeslot;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            return new CommerceTimeslotChipBinding((FrameLayout) view, hyperionButtonA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceTimeslotChipBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceTimeslotChipBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_timeslot_chip, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
