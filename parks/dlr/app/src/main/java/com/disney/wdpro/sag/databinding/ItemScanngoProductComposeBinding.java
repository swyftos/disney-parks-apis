package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.sag.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItemScanngoProductComposeBinding implements a {
    public final ComposeView composeViewProduct;
    private final ComposeView rootView;

    private ItemScanngoProductComposeBinding(ComposeView composeView, ComposeView composeView2) {
        this.rootView = composeView;
        this.composeViewProduct = composeView2;
    }

    public static ItemScanngoProductComposeBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) view;
        return new ItemScanngoProductComposeBinding(composeView, composeView);
    }

    public static ItemScanngoProductComposeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemScanngoProductComposeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_scanngo_product_compose, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ComposeView getRoot() {
        return this.rootView;
    }
}
