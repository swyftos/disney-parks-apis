package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.disney.wdpro.sag.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PriceCheckerDialogLayoutBinding implements a {
    public final ComposeView priceCheckerComposeView;
    private final ComposeView rootView;

    private PriceCheckerDialogLayoutBinding(ComposeView composeView, ComposeView composeView2) {
        this.rootView = composeView;
        this.priceCheckerComposeView = composeView2;
    }

    public static PriceCheckerDialogLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) view;
        return new PriceCheckerDialogLayoutBinding(composeView, composeView);
    }

    public static PriceCheckerDialogLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PriceCheckerDialogLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.price_checker_dialog_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ComposeView getRoot() {
        return this.rootView;
    }
}
