package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentTcContentBinding implements ViewBinding {
    public final MaterialTextView dialogFragmentTcContent;
    public final LinearLayoutCompat fragmentNavigationSelect;
    public final DialogFragmentTcTitleLayoutBinding headerInclude;
    private final LinearLayoutCompat rootView;

    private FragmentTcContentBinding(LinearLayoutCompat linearLayoutCompat, MaterialTextView materialTextView, LinearLayoutCompat linearLayoutCompat2, DialogFragmentTcTitleLayoutBinding dialogFragmentTcTitleLayoutBinding) {
        this.rootView = linearLayoutCompat;
        this.dialogFragmentTcContent = materialTextView;
        this.fragmentNavigationSelect = linearLayoutCompat2;
        this.headerInclude = dialogFragmentTcTitleLayoutBinding;
    }

    public static FragmentTcContentBinding bind(View view) {
        int i = R.id.dialogFragmentTcContent;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view;
            int i2 = R.id.headerInclude;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById != null) {
                return new FragmentTcContentBinding(linearLayoutCompat, materialTextView, linearLayoutCompat, DialogFragmentTcTitleLayoutBinding.bind(viewFindChildViewById));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTcContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTcContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tc_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
