package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.R$id;
import com.disney.wdpro.ma.ui.R$layout;
import com.google.android.material.switchmaterial.SwitchMaterial;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaSwitchWithLoaderBinding implements ViewBinding {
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

    public static MaSwitchWithLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_switch_with_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaSwitchWithLoaderBinding bind(View view) {
        SwitchMaterial switchMaterialFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R$id.maToggleLoader;
        MALoaderLayout mALoaderLayout = (MALoaderLayout) ViewBindings.findChildViewById(view, i);
        if (mALoaderLayout != null && (switchMaterialFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.maToggleSwitch))) != null) {
            return new MaSwitchWithLoaderBinding(constraintLayout, constraintLayout, mALoaderLayout, switchMaterialFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
