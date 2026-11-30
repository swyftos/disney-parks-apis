package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class IncludeFragmentContainerBinding implements ViewBinding {
    public final FrameLayout fragmentContainer;
    public final View panelGoBackTouch;
    private final FrameLayout rootView;

    private IncludeFragmentContainerBinding(FrameLayout frameLayout, FrameLayout frameLayout2, View view) {
        this.rootView = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.panelGoBackTouch = view;
    }

    public static IncludeFragmentContainerBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.panel_go_back_touch))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new IncludeFragmentContainerBinding((FrameLayout) view, frameLayout, viewFindChildViewById);
    }

    public static IncludeFragmentContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeFragmentContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_fragment_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
