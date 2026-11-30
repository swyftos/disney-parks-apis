package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragQrcodeGeneratorBinding implements a {
    public final View divider;
    public final GlueTextView errorMessageLoadingCode;
    public final VistaRadialLoader loadingProgress;
    public final GlueTextView qrCodeGeneratorMessage;
    public final ImageView qrCodeImage;
    public final TextView qrCodeText;
    private final NestedScrollView rootView;

    private FragQrcodeGeneratorBinding(NestedScrollView nestedScrollView, View view, GlueTextView glueTextView, VistaRadialLoader vistaRadialLoader, GlueTextView glueTextView2, ImageView imageView, TextView textView) {
        this.rootView = nestedScrollView;
        this.divider = view;
        this.errorMessageLoadingCode = glueTextView;
        this.loadingProgress = vistaRadialLoader;
        this.qrCodeGeneratorMessage = glueTextView2;
        this.qrCodeImage = imageView;
        this.qrCodeText = textView;
    }

    public static FragQrcodeGeneratorBinding bind(View view) {
        GlueTextView glueTextViewA;
        VistaRadialLoader vistaRadialLoaderA;
        GlueTextView glueTextViewA2;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA != null && (glueTextViewA = b.a(view, (i = R.id.errorMessageLoadingCode))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.loadingProgress))) != null && (glueTextViewA2 = b.a(view, (i = R.id.qrCodeGeneratorMessage))) != null) {
            i = R.id.qrCodeImage;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.qrCodeText;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new FragQrcodeGeneratorBinding((NestedScrollView) view, viewA, glueTextViewA, vistaRadialLoaderA, glueTextViewA2, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragQrcodeGeneratorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragQrcodeGeneratorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.frag_qrcode_generator, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
