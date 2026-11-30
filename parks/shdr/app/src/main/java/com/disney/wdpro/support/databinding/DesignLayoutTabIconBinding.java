package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DesignLayoutTabIconBinding implements ViewBinding {
    private final AppCompatImageView rootView;

    private DesignLayoutTabIconBinding(AppCompatImageView appCompatImageView) {
        this.rootView = appCompatImageView;
    }

    public static DesignLayoutTabIconBinding bind(View view) {
        if (view != null) {
            return new DesignLayoutTabIconBinding((AppCompatImageView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static DesignLayoutTabIconBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DesignLayoutTabIconBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.design_layout_tab_icon, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public AppCompatImageView getRoot() {
        return this.rootView;
    }
}
