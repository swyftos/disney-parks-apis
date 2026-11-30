package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.support.widget.Loader;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class FragmentPassDetailsBinding implements a {
    public final ConstraintLayout detailsContainer;
    public final Loader fullscreenLoader;
    private final ConstraintLayout rootView;
    public final RecyclerView rvDetails;

    private FragmentPassDetailsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Loader loader, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.detailsContainer = constraintLayout2;
        this.fullscreenLoader = loader;
        this.rvDetails = recyclerView;
    }

    public static FragmentPassDetailsBinding bind(View view) {
        RecyclerView recyclerViewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.fullscreenLoader;
        Loader loaderA = b.a(view, i);
        if (loaderA == null || (recyclerViewA = b.a(view, (i = R.id.rvDetails))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentPassDetailsBinding(constraintLayout, constraintLayout, loaderA, recyclerViewA);
    }

    public static FragmentPassDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPassDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_pass_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
