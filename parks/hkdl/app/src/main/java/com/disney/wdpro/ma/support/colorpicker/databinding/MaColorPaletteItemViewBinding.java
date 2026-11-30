package com.disney.wdpro.ma.support.colorpicker.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.ma.support.colorpicker.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MaColorPaletteItemViewBinding implements a {
    public final LinearLayout colorVariantsContainer;
    private final LinearLayout rootView;

    private MaColorPaletteItemViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.colorVariantsContainer = linearLayout2;
    }

    public static MaColorPaletteItemViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new MaColorPaletteItemViewBinding(linearLayout, linearLayout);
    }

    public static MaColorPaletteItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaColorPaletteItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_color_palette_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
