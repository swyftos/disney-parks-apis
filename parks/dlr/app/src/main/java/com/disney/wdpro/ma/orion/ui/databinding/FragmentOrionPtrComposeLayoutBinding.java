package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionPtrComposeLayoutBinding implements a {
    public final FrameLayout composeViewContainer;
    public final ConstraintLayout container;
    public final PtrDisneyContainer ptrContainer;
    private final ConstraintLayout rootView;

    private FragmentOrionPtrComposeLayoutBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout2, PtrDisneyContainer ptrDisneyContainer) {
        this.rootView = constraintLayout;
        this.composeViewContainer = frameLayout;
        this.container = constraintLayout2;
        this.ptrContainer = ptrDisneyContainer;
    }

    public static FragmentOrionPtrComposeLayoutBinding bind(View view) {
        int i = R.id.composeViewContainer;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.ptrContainer;
            PtrDisneyContainer ptrDisneyContainerA = b.a(view, i2);
            if (ptrDisneyContainerA != null) {
                return new FragmentOrionPtrComposeLayoutBinding(constraintLayout, frameLayout, constraintLayout, ptrDisneyContainerA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionPtrComposeLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionPtrComposeLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_ptr_compose_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
