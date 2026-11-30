package com.disney.wdpro.dlr.fastpass_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShdrChooseAnExperienceFragmentBinding implements ViewBinding {
    public final PtrDisneyContainer refreshLayout;
    private final ConstraintLayout rootView;
    public final RecyclerView scrollableChild;

    private ShdrChooseAnExperienceFragmentBinding(ConstraintLayout constraintLayout, PtrDisneyContainer ptrDisneyContainer, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.refreshLayout = ptrDisneyContainer;
        this.scrollableChild = recyclerView;
    }

    public static ShdrChooseAnExperienceFragmentBinding bind(View view) {
        int i = R.id.refreshLayout;
        PtrDisneyContainer ptrDisneyContainer = (PtrDisneyContainer) ViewBindings.findChildViewById(view, i);
        if (ptrDisneyContainer != null) {
            i = R.id.scrollable_child;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                return new ShdrChooseAnExperienceFragmentBinding((ConstraintLayout) view, ptrDisneyContainer, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ShdrChooseAnExperienceFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ShdrChooseAnExperienceFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.shdr_choose_an_experience_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
