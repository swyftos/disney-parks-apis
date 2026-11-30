package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FragmentMyPlansLandingBinding implements a {
    public final PtrDisneyContainer ptrContainer;
    public final RecyclerView recyclerViewMyPlansLanding;
    private final LinearLayout rootView;

    private FragmentMyPlansLandingBinding(LinearLayout linearLayout, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.ptrContainer = ptrDisneyContainer;
        this.recyclerViewMyPlansLanding = recyclerView;
    }

    public static FragmentMyPlansLandingBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.ptr_container;
        PtrDisneyContainer ptrDisneyContainerA = b.a(view, i);
        if (ptrDisneyContainerA == null || (recyclerViewA = b.a(view, (i = R.id.recycler_view_my_plans_landing))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentMyPlansLandingBinding((LinearLayout) view, ptrDisneyContainerA, recyclerViewA);
    }

    public static FragmentMyPlansLandingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyPlansLandingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_my_plans_landing, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
