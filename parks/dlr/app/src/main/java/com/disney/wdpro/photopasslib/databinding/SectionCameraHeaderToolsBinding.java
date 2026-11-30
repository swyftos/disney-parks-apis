package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class SectionCameraHeaderToolsBinding implements a {
    public final ImageView arPlusCameraIcon;
    public final ImageView arPlusCloseIcon;
    public final ImageView arPlusFlashIcon;
    public final ImageView arPlusGridIcon;
    public final ImageView arPlusHelpIcon;
    public final ConstraintLayout arPlusToolsContainer;
    private final ConstraintLayout rootView;

    private SectionCameraHeaderToolsBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.arPlusCameraIcon = imageView;
        this.arPlusCloseIcon = imageView2;
        this.arPlusFlashIcon = imageView3;
        this.arPlusGridIcon = imageView4;
        this.arPlusHelpIcon = imageView5;
        this.arPlusToolsContainer = constraintLayout2;
    }

    public static SectionCameraHeaderToolsBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.ar_plus_camera_icon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.ar_plus_close_icon;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.ar_plus_flash_icon;
                ImageView imageView3 = (ImageView) b.a(view, i);
                if (imageView3 != null) {
                    i = R.id.ar_plus_grid_icon;
                    ImageView imageView4 = (ImageView) b.a(view, i);
                    if (imageView4 != null) {
                        i = R.id.ar_plus_help_icon;
                        ImageView imageView5 = (ImageView) b.a(view, i);
                        if (imageView5 != null && (constraintLayoutA = b.a(view, (i = R.id.ar_plus_tools_container))) != null) {
                            return new SectionCameraHeaderToolsBinding((ConstraintLayout) view, imageView, imageView2, imageView3, imageView4, imageView5, constraintLayoutA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SectionCameraHeaderToolsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SectionCameraHeaderToolsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.section_camera_header_tools, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
