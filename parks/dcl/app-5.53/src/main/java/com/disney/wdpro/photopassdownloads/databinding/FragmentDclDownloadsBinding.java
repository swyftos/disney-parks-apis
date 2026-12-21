package com.disney.wdpro.photopassdownloads.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.photopassdownloads.R$id;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class FragmentDclDownloadsBinding implements ViewBinding {
    public final AppBarLayout appBarLayout;
    public final ImageView cameraIcon;
    public final ConstraintLayout contentFrame;
    public final NestedScrollView contentScroll;
    public final ProgressBar dpiDownloadProgressBar;
    public final TextView dpiDownloadProgressText;
    public final TextView dpiDownloadSubtitle;
    public final TextView dpiDownloadTitle;
    public final HyperionButton dpiPrimaryBtn;
    public final TextView dpiRetriedSubtitle;
    public final TextView dpiRetriedTitle;
    public final HyperionButton dpiSecondaryBtn;
    public final HyperionButton dpiTertiaryBtn;
    public final ImageView errorIcon;
    public final LinearLayout inProgressButtonContainer;
    public final ConstraintLayout main;
    public final PartialDownloadFailureBinding partialFailedContainer;
    public final LinearLayout retriedContainer;
    private final ConstraintLayout rootView;
    public final Toolbar toolbar;

    private FragmentDclDownloadsBinding(ConstraintLayout rootView, AppBarLayout appBarLayout, ImageView cameraIcon, ConstraintLayout contentFrame, NestedScrollView contentScroll, ProgressBar dpiDownloadProgressBar, TextView dpiDownloadProgressText, TextView dpiDownloadSubtitle, TextView dpiDownloadTitle, HyperionButton dpiPrimaryBtn, TextView dpiRetriedSubtitle, TextView dpiRetriedTitle, HyperionButton dpiSecondaryBtn, HyperionButton dpiTertiaryBtn, ImageView errorIcon, LinearLayout inProgressButtonContainer, ConstraintLayout main, PartialDownloadFailureBinding partialFailedContainer, LinearLayout retriedContainer, Toolbar toolbar) {
        this.rootView = rootView;
        this.appBarLayout = appBarLayout;
        this.cameraIcon = cameraIcon;
        this.contentFrame = contentFrame;
        this.contentScroll = contentScroll;
        this.dpiDownloadProgressBar = dpiDownloadProgressBar;
        this.dpiDownloadProgressText = dpiDownloadProgressText;
        this.dpiDownloadSubtitle = dpiDownloadSubtitle;
        this.dpiDownloadTitle = dpiDownloadTitle;
        this.dpiPrimaryBtn = dpiPrimaryBtn;
        this.dpiRetriedSubtitle = dpiRetriedSubtitle;
        this.dpiRetriedTitle = dpiRetriedTitle;
        this.dpiSecondaryBtn = dpiSecondaryBtn;
        this.dpiTertiaryBtn = dpiTertiaryBtn;
        this.errorIcon = errorIcon;
        this.inProgressButtonContainer = inProgressButtonContainer;
        this.main = main;
        this.partialFailedContainer = partialFailedContainer;
        this.retriedContainer = retriedContainer;
        this.toolbar = toolbar;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDclDownloadsBinding bind(View rootView) {
        ConstraintLayout constraintLayoutFindChildViewById;
        NestedScrollView nestedScrollViewFindChildViewById;
        HyperionButton hyperionButtonFindChildViewById;
        HyperionButton hyperionButtonFindChildViewById2;
        HyperionButton hyperionButtonFindChildViewById3;
        Toolbar toolbarFindChildViewById;
        int i = R$id.appBarLayout;
        AppBarLayout appBarLayoutFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (appBarLayoutFindChildViewById != null) {
            i = R$id.cameraIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (constraintLayoutFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.content_frame))) != null && (nestedScrollViewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.contentScroll))) != null) {
                i = R$id.dpiDownloadProgressBar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                if (progressBar != null) {
                    i = R$id.dpiDownloadProgressText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R$id.dpiDownloadSubtitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R$id.dpiDownloadTitle;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null && (hyperionButtonFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.dpiPrimaryBtn))) != null) {
                                i = R$id.dpiRetriedSubtitle;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R$id.dpiRetriedTitle;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView5 != null && (hyperionButtonFindChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R$id.dpiSecondaryBtn))) != null && (hyperionButtonFindChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R$id.dpiTertiaryBtn))) != null) {
                                        i = R$id.errorIcon;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView2 != null) {
                                            i = R$id.inProgressButtonContainer;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                                i = R$id.partialFailedContainer;
                                                View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
                                                if (viewFindChildViewById != null) {
                                                    PartialDownloadFailureBinding partialDownloadFailureBindingBind = PartialDownloadFailureBinding.bind(viewFindChildViewById);
                                                    i = R$id.retriedContainer;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (linearLayout2 != null && (toolbarFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.toolbar))) != null) {
                                                        return new FragmentDclDownloadsBinding(constraintLayout, appBarLayoutFindChildViewById, imageView, constraintLayoutFindChildViewById, nestedScrollViewFindChildViewById, progressBar, textView, textView2, textView3, hyperionButtonFindChildViewById, textView4, textView5, hyperionButtonFindChildViewById2, hyperionButtonFindChildViewById3, imageView2, linearLayout, constraintLayout, partialDownloadFailureBindingBind, linearLayout2, toolbarFindChildViewById);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
