package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProgressIndicatorBinding implements ViewBinding {
    public final View progressIndicatorHorizontal1;
    public final View progressIndicatorHorizontal2;
    public final ImageView progressIndicatorLevel1;
    public final ImageView progressIndicatorLevel2;
    public final ImageView progressIndicatorLevel3;
    private final ConstraintLayout rootView;

    private ProgressIndicatorBinding(ConstraintLayout rootView, View progressIndicatorHorizontal1, View progressIndicatorHorizontal2, ImageView progressIndicatorLevel1, ImageView progressIndicatorLevel2, ImageView progressIndicatorLevel3) {
        this.rootView = rootView;
        this.progressIndicatorHorizontal1 = progressIndicatorHorizontal1;
        this.progressIndicatorHorizontal2 = progressIndicatorHorizontal2;
        this.progressIndicatorLevel1 = progressIndicatorLevel1;
        this.progressIndicatorLevel2 = progressIndicatorLevel2;
        this.progressIndicatorLevel3 = progressIndicatorLevel3;
    }

    public static ProgressIndicatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R$layout.progress_indicator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ProgressIndicatorBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R$id.progress_indicator_horizontal_1;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.progress_indicator_horizontal_2))) != null) {
            i = R$id.progress_indicator_level_1;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R$id.progress_indicator_level_2;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R$id.progress_indicator_level_3;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        return new ProgressIndicatorBinding((ConstraintLayout) rootView, viewFindChildViewById2, viewFindChildViewById, imageView, imageView2, imageView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
