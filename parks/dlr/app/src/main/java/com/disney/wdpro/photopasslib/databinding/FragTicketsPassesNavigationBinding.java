package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragTicketsPassesNavigationBinding implements a {
    private final ConstraintLayout rootView;

    private FragTicketsPassesNavigationBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    public static FragTicketsPassesNavigationBinding bind(View view) {
        if (view != null) {
            return new FragTicketsPassesNavigationBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static FragTicketsPassesNavigationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragTicketsPassesNavigationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.frag_tickets_passes_navigation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
