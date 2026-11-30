package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class LayoutScanngoBarcodeScanGuideBinding implements a {
    private final ConstraintLayout rootView;
    public final View spaceBoxCenter;

    private LayoutScanngoBarcodeScanGuideBinding(ConstraintLayout constraintLayout, View view) {
        this.rootView = constraintLayout;
        this.spaceBoxCenter = view;
    }

    public static LayoutScanngoBarcodeScanGuideBinding bind(View view) {
        int i = R.id.spaceBoxCenter;
        View viewA = b.a(view, i);
        if (viewA != null) {
            return new LayoutScanngoBarcodeScanGuideBinding((ConstraintLayout) view, viewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutScanngoBarcodeScanGuideBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutScanngoBarcodeScanGuideBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_scanngo_barcode_scan_guide, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
