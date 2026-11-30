package com.disney.wdpro.ma.support.colorpicker.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.view.verticalseekbar.MAVerticalSeekbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MaColorPickerBinding implements a {
    public final RecyclerView colorPickerRecyclerView;
    public final MAVerticalSeekbar colorPickerSlider;
    private final ConstraintLayout rootView;

    private MaColorPickerBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, MAVerticalSeekbar mAVerticalSeekbar) {
        this.rootView = constraintLayout;
        this.colorPickerRecyclerView = recyclerView;
        this.colorPickerSlider = mAVerticalSeekbar;
    }

    public static MaColorPickerBinding bind(View view) {
        int i = R.id.colorPickerRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.colorPickerSlider;
            MAVerticalSeekbar mAVerticalSeekbar = (MAVerticalSeekbar) b.a(view, i);
            if (mAVerticalSeekbar != null) {
                return new MaColorPickerBinding((ConstraintLayout) view, recyclerViewA, mAVerticalSeekbar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaColorPickerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaColorPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_color_picker, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
