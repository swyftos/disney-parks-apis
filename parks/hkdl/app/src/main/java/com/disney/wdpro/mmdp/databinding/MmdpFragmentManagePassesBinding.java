package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpFragmentManagePassesBinding implements a {
    public final RecyclerView passesList;
    public final PtrDisneyContainer pullToRefreshContainer;
    private final ConstraintLayout rootView;
    public final Loader transparentLoader;

    private MmdpFragmentManagePassesBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, PtrDisneyContainer ptrDisneyContainer, Loader loader) {
        this.rootView = constraintLayout;
        this.passesList = recyclerView;
        this.pullToRefreshContainer = ptrDisneyContainer;
        this.transparentLoader = loader;
    }

    public static MmdpFragmentManagePassesBinding bind(View view) {
        PtrDisneyContainer ptrDisneyContainerA;
        Loader loaderA;
        int i = R.id.passesList;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA == null || (ptrDisneyContainerA = b.a(view, (i = R.id.pullToRefreshContainer))) == null || (loaderA = b.a(view, (i = R.id.transparentLoader))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MmdpFragmentManagePassesBinding((ConstraintLayout) view, recyclerViewA, ptrDisneyContainerA, loaderA);
    }

    public static MmdpFragmentManagePassesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpFragmentManagePassesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_fragment_manage_passes, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
