package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.R;
import com.google.android.material.switchmaterial.SwitchMaterial;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaSwitchWithLoaderBinding implements a {
    public final ConstraintLayout maSwitchWithLoaderContainer;
    public final MALoaderLayout maToggleLoader;
    public final SwitchMaterial maToggleSwitch;
    private final ConstraintLayout rootView;

    private MaSwitchWithLoaderBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, MALoaderLayout mALoaderLayout, SwitchMaterial switchMaterial) {
        this.rootView = constraintLayout;
        this.maSwitchWithLoaderContainer = constraintLayout2;
        this.maToggleLoader = mALoaderLayout;
        this.maToggleSwitch = switchMaterial;
    }

    public static MaSwitchWithLoaderBinding bind(View view) {
        SwitchMaterial switchMaterialA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.maToggleLoader;
        MALoaderLayout mALoaderLayout = (MALoaderLayout) b.a(view, i);
        if (mALoaderLayout == null || (switchMaterialA = b.a(view, (i = R.id.maToggleSwitch))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MaSwitchWithLoaderBinding(constraintLayout, constraintLayout, mALoaderLayout, switchMaterialA);
    }

    public static MaSwitchWithLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaSwitchWithLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_switch_with_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
