package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityWebviewBinding implements ViewBinding {
    public final IncludeBaseTitleBinding includeBaseTitle;
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final WebView webviewMain;

    private ActivityWebviewBinding(ConstraintLayout constraintLayout, IncludeBaseTitleBinding includeBaseTitleBinding, ProgressBar progressBar, WebView webView) {
        this.rootView = constraintLayout;
        this.includeBaseTitle = includeBaseTitleBinding;
        this.progressBar = progressBar;
        this.webviewMain = webView;
    }

    public static ActivityWebviewBinding bind(View view) {
        int i = R.id.include_base_title;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            IncludeBaseTitleBinding includeBaseTitleBindingBind = IncludeBaseTitleBinding.bind(viewFindChildViewById);
            int i2 = R.id.progress_bar;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
            if (progressBar != null) {
                i2 = R.id.webview_main;
                WebView webView = (WebView) ViewBindings.findChildViewById(view, i2);
                if (webView != null) {
                    return new ActivityWebviewBinding((ConstraintLayout) view, includeBaseTitleBindingBind, progressBar, webView);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityWebviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_webview, viewGroup, false);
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
