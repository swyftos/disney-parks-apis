package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineCartLoaderFragmentBinding implements a {
    public final OppDineCartInterstitialBinding oppDineInterstitial;
    public final Loader oppLoader;
    private final FrameLayout rootView;

    private OppDineCartLoaderFragmentBinding(FrameLayout frameLayout, OppDineCartInterstitialBinding oppDineCartInterstitialBinding, Loader loader) {
        this.rootView = frameLayout;
        this.oppDineInterstitial = oppDineCartInterstitialBinding;
        this.oppLoader = loader;
    }

    public static OppDineCartLoaderFragmentBinding bind(View view) {
        int i = R.id.opp_dine_interstitial;
        View viewA = b.a(view, i);
        if (viewA != null) {
            OppDineCartInterstitialBinding oppDineCartInterstitialBindingBind = OppDineCartInterstitialBinding.bind(viewA);
            int i2 = R.id.opp_loader;
            Loader loaderA = b.a(view, i2);
            if (loaderA != null) {
                return new OppDineCartLoaderFragmentBinding((FrameLayout) view, oppDineCartInterstitialBindingBind, loaderA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineCartLoaderFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineCartLoaderFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_cart_loader_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
