package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.github.barteksc.pdfviewer.PDFView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityPdfLoadLayoutBinding implements ViewBinding {
    public final AppCompatImageView backIcon;
    public final View backView;
    public final PDFView pdfView;
    private final ConstraintLayout rootView;

    private ActivityPdfLoadLayoutBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view, PDFView pDFView) {
        this.rootView = constraintLayout;
        this.backIcon = appCompatImageView;
        this.backView = view;
        this.pdfView = pDFView;
    }

    public static ActivityPdfLoadLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.backIcon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.backView))) != null) {
            i = R.id.pdfView;
            PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i);
            if (pDFView != null) {
                return new ActivityPdfLoadLayoutBinding((ConstraintLayout) view, appCompatImageView, viewFindChildViewById, pDFView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityPdfLoadLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPdfLoadLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_pdf_load_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
