package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DesignLayoutTabTextBinding implements ViewBinding {
    private final MaterialTextView rootView;

    private DesignLayoutTabTextBinding(MaterialTextView materialTextView) {
        this.rootView = materialTextView;
    }

    public static DesignLayoutTabTextBinding bind(View view) {
        if (view != null) {
            return new DesignLayoutTabTextBinding((MaterialTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DesignLayoutTabTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DesignLayoutTabTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.design_layout_tab_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialTextView getRoot() {
        return this.rootView;
    }
}
