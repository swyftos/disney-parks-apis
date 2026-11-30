package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.LoadFailedView;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityDisneyLoadPdfLayoutBinding implements ViewBinding {
    public final AppCompatImageView backIv;
    public final LoadFailedView loadFailedLayout;
    public final PDFView pdfView;
    private final FrameLayout rootView;
    public final AppCompatImageView shareIv;
    public final MaterialTextView titleTv;

    private ActivityDisneyLoadPdfLayoutBinding(FrameLayout frameLayout, AppCompatImageView appCompatImageView, LoadFailedView loadFailedView, PDFView pDFView, AppCompatImageView appCompatImageView2, MaterialTextView materialTextView) {
        this.rootView = frameLayout;
        this.backIv = appCompatImageView;
        this.loadFailedLayout = loadFailedView;
        this.pdfView = pDFView;
        this.shareIv = appCompatImageView2;
        this.titleTv = materialTextView;
    }

    public static ActivityDisneyLoadPdfLayoutBinding bind(View view) {
        int i = R.id.back_iv;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R.id.load_failed_layout;
            LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
            if (loadFailedView != null) {
                i = R.id.pdfView;
                PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i);
                if (pDFView != null) {
                    i = R.id.share_iv;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView2 != null) {
                        i = R.id.title_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            return new ActivityDisneyLoadPdfLayoutBinding((FrameLayout) view, appCompatImageView, loadFailedView, pDFView, appCompatImageView2, materialTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityDisneyLoadPdfLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDisneyLoadPdfLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_disney_load_pdf_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
