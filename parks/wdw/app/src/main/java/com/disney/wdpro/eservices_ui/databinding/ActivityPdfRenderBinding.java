package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ActivityPdfRenderBinding implements a {
    public final GlueTextView backPageButton;
    public final GlueTextView nextPageButton;
    public final GlueTextView pdfErrorText;
    public final VistaRadialLoader pdfLoader;
    public final ImageView pdfView;
    private final ConstraintLayout rootView;

    private ActivityPdfRenderBinding(ConstraintLayout constraintLayout, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3, VistaRadialLoader vistaRadialLoader, ImageView imageView) {
        this.rootView = constraintLayout;
        this.backPageButton = glueTextView;
        this.nextPageButton = glueTextView2;
        this.pdfErrorText = glueTextView3;
        this.pdfLoader = vistaRadialLoader;
        this.pdfView = imageView;
    }

    public static ActivityPdfRenderBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.backPageButton;
        GlueTextView glueTextViewA3 = b.a(view, i);
        if (glueTextViewA3 != null && (glueTextViewA = b.a(view, (i = R.id.nextPageButton))) != null && (glueTextViewA2 = b.a(view, (i = R.id.pdfErrorText))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.pdfLoader))) != null) {
            i = R.id.pdfView;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                return new ActivityPdfRenderBinding((ConstraintLayout) view, glueTextViewA3, glueTextViewA, glueTextViewA2, vistaRadialLoaderA, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityPdfRenderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPdfRenderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_pdf_render, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
