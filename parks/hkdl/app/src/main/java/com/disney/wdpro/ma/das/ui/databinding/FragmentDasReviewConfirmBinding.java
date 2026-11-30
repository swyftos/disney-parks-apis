package com.disney.wdpro.ma.das.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.das.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class FragmentDasReviewConfirmBinding implements a {
    public final RecyclerView dasReviewConfirmRecyclerContainer;
    private final ConstraintLayout rootView;

    private FragmentDasReviewConfirmBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.dasReviewConfirmRecyclerContainer = recyclerView;
    }

    public static FragmentDasReviewConfirmBinding bind(View view) {
        int i = R.id.dasReviewConfirmRecyclerContainer;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new FragmentDasReviewConfirmBinding((ConstraintLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDasReviewConfirmBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDasReviewConfirmBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_das_review_confirm, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
