package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpFragmentWholeScreenLoaderBinding implements a {
    public final Loader allScreenLoader;
    private final ConstraintLayout rootView;

    private MmdpFragmentWholeScreenLoaderBinding(ConstraintLayout constraintLayout, Loader loader) {
        this.rootView = constraintLayout;
        this.allScreenLoader = loader;
    }

    public static MmdpFragmentWholeScreenLoaderBinding bind(View view) {
        int i = R.id.allScreenLoader;
        Loader loaderA = b.a(view, i);
        if (loaderA != null) {
            return new MmdpFragmentWholeScreenLoaderBinding((ConstraintLayout) view, loaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpFragmentWholeScreenLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpFragmentWholeScreenLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_fragment_whole_screen_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
