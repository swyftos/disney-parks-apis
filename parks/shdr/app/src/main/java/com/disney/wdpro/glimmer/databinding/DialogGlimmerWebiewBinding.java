package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.disney.wdpro.glimmer.widget.GlimmerWebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DialogGlimmerWebiewBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final GlimmerWebView webViewLayout;

    private DialogGlimmerWebiewBinding(RelativeLayout relativeLayout, GlimmerWebView glimmerWebView) {
        this.rootView = relativeLayout;
        this.webViewLayout = glimmerWebView;
    }

    public static DialogGlimmerWebiewBinding bind(View view) {
        int i = R$id.webView_layout;
        GlimmerWebView glimmerWebView = (GlimmerWebView) ViewBindings.findChildViewById(view, i);
        if (glimmerWebView != null) {
            return new DialogGlimmerWebiewBinding((RelativeLayout) view, glimmerWebView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DialogGlimmerWebiewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogGlimmerWebiewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_glimmer_webiew, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
