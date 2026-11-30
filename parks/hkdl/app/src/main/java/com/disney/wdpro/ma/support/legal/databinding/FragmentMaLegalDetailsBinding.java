package com.disney.wdpro.ma.support.legal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.legal.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class FragmentMaLegalDetailsBinding implements a {
    public final RecyclerView legalItemsRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentMaLegalDetailsBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.legalItemsRecyclerView = recyclerView;
    }

    public static FragmentMaLegalDetailsBinding bind(View view) {
        int i = R.id.legalItemsRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new FragmentMaLegalDetailsBinding((ConstraintLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMaLegalDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMaLegalDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ma_legal_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
