package com.disney.wdpro.ma.support.colorpicker.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.colorpicker.R$id;
import com.disney.wdpro.ma.support.colorpicker.R$layout;
import com.disney.wdpro.ma.support.colorpicker.view.verticalseekbar.MAVerticalSeekbar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaColorPickerBinding implements ViewBinding {
    public final RecyclerView colorPickerRecyclerView;
    public final MAVerticalSeekbar colorPickerSlider;
    private final ConstraintLayout rootView;

    private MaColorPickerBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, MAVerticalSeekbar mAVerticalSeekbar) {
        this.rootView = constraintLayout;
        this.colorPickerRecyclerView = recyclerView;
        this.colorPickerSlider = mAVerticalSeekbar;
    }

    public static MaColorPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_color_picker, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaColorPickerBinding bind(View view) {
        int i = R$id.colorPickerRecyclerView;
        RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (recyclerViewFindChildViewById != null) {
            i = R$id.colorPickerSlider;
            MAVerticalSeekbar mAVerticalSeekbar = (MAVerticalSeekbar) ViewBindings.findChildViewById(view, i);
            if (mAVerticalSeekbar != null) {
                return new MaColorPickerBinding((ConstraintLayout) view, recyclerViewFindChildViewById, mAVerticalSeekbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
