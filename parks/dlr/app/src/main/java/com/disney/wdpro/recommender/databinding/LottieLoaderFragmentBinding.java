package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class LottieLoaderFragmentBinding implements a {
    public final VistaRadialLoader loader;
    public final TextView loaderText;
    private final ConstraintLayout rootView;

    private LottieLoaderFragmentBinding(ConstraintLayout constraintLayout, VistaRadialLoader vistaRadialLoader, TextView textView) {
        this.rootView = constraintLayout;
        this.loader = vistaRadialLoader;
        this.loaderText = textView;
    }

    public static LottieLoaderFragmentBinding bind(View view) {
        int i = R.id.loader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA != null) {
            i = R.id.loader_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new LottieLoaderFragmentBinding((ConstraintLayout) view, vistaRadialLoaderA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LottieLoaderFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LottieLoaderFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.lottie_loader_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
