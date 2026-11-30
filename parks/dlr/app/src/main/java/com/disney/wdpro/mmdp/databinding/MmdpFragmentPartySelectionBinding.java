package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpFragmentPartySelectionBinding implements a {
    public final Loader allScreenLoader;
    public final LottieAnimationView easterLottie;
    public final RecyclerView guestListRecycler;
    private final ConstraintLayout rootView;

    private MmdpFragmentPartySelectionBinding(ConstraintLayout constraintLayout, Loader loader, LottieAnimationView lottieAnimationView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.allScreenLoader = loader;
        this.easterLottie = lottieAnimationView;
        this.guestListRecycler = recyclerView;
    }

    public static MmdpFragmentPartySelectionBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        RecyclerView recyclerViewA;
        int i = R.id.allScreenLoader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (lottieAnimationViewA = b.a(view, (i = R.id.easterLottie))) == null || (recyclerViewA = b.a(view, (i = R.id.guestListRecycler))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MmdpFragmentPartySelectionBinding((ConstraintLayout) view, loaderA, lottieAnimationViewA, recyclerViewA);
    }

    public static MmdpFragmentPartySelectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpFragmentPartySelectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_fragment_party_selection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
