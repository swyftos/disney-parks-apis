package com.disney.wdpro.photopassdownloads.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.photopassdownloads.R$id;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PartialDownloadFailureBinding implements ViewBinding {
    public final View bottomDivider;
    public final ImageView imageView;
    public final TextView partialFailedProgressMain;
    public final TextView partialFailedProgressSecondaryBtn;
    private final ConstraintLayout rootView;
    public final View topDivider;

    private PartialDownloadFailureBinding(ConstraintLayout rootView, View bottomDivider, ImageView imageView, TextView partialFailedProgressMain, TextView partialFailedProgressSecondaryBtn, View topDivider) {
        this.rootView = rootView;
        this.bottomDivider = bottomDivider;
        this.imageView = imageView;
        this.partialFailedProgressMain = partialFailedProgressMain;
        this.partialFailedProgressSecondaryBtn = partialFailedProgressSecondaryBtn;
        this.topDivider = topDivider;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static PartialDownloadFailureBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R$id.bottomDivider;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById2 != null) {
            i = R$id.imageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R$id.partialFailedProgressMain;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R$id.partialFailedProgressSecondaryBtn;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.topDivider))) != null) {
                        return new PartialDownloadFailureBinding((ConstraintLayout) rootView, viewFindChildViewById2, imageView, textView, textView2, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
