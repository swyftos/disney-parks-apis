package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.views.WrapHeightImageView;
import com.disney.wdpro.tangram_ui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewSingleImageViewBinding implements ViewBinding {
    public final WrapHeightImageView imageView;
    private final LinearLayoutCompat rootView;

    private ViewSingleImageViewBinding(LinearLayoutCompat linearLayoutCompat, WrapHeightImageView wrapHeightImageView) {
        this.rootView = linearLayoutCompat;
        this.imageView = wrapHeightImageView;
    }

    public static ViewSingleImageViewBinding bind(View view) {
        int i = R.id.imageView;
        WrapHeightImageView wrapHeightImageView = (WrapHeightImageView) ViewBindings.findChildViewById(view, i);
        if (wrapHeightImageView != null) {
            return new ViewSingleImageViewBinding((LinearLayoutCompat) view, wrapHeightImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewSingleImageViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewSingleImageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_single_image_view, viewGroup, false);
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
