package com.disney.wdpro.ma.support.colorpicker.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.ma.support.colorpicker.view.MAColorCustomizeView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MaCustomizeColorItemViewBinding implements a {
    public final MAColorCustomizeView customizeColorView;
    private final ConstraintLayout rootView;

    private MaCustomizeColorItemViewBinding(ConstraintLayout constraintLayout, MAColorCustomizeView mAColorCustomizeView) {
        this.rootView = constraintLayout;
        this.customizeColorView = mAColorCustomizeView;
    }

    public static MaCustomizeColorItemViewBinding bind(View view) {
        int i = R.id.customizeColorView;
        MAColorCustomizeView mAColorCustomizeView = (MAColorCustomizeView) b.a(view, i);
        if (mAColorCustomizeView != null) {
            return new MaCustomizeColorItemViewBinding((ConstraintLayout) view, mAColorCustomizeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaCustomizeColorItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaCustomizeColorItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_customize_color_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
