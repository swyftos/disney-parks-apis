package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PriceCheckerStartFragmentBinding implements a {
    public final FragmentFullscreenLoaderBinding loaderContainer;
    public final ComposeView priceCheckerStartComposeView;
    private final ConstraintLayout rootView;

    private PriceCheckerStartFragmentBinding(ConstraintLayout constraintLayout, FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding, ComposeView composeView) {
        this.rootView = constraintLayout;
        this.loaderContainer = fragmentFullscreenLoaderBinding;
        this.priceCheckerStartComposeView = composeView;
    }

    public static PriceCheckerStartFragmentBinding bind(View view) {
        int i = R.id.loaderContainer;
        View viewA = b.a(view, i);
        if (viewA != null) {
            FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBindingBind = FragmentFullscreenLoaderBinding.bind(viewA);
            int i2 = R.id.priceCheckerStartComposeView;
            ComposeView composeViewA = b.a(view, i2);
            if (composeViewA != null) {
                return new PriceCheckerStartFragmentBinding((ConstraintLayout) view, fragmentFullscreenLoaderBindingBind, composeViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PriceCheckerStartFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PriceCheckerStartFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.price_checker_start_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
