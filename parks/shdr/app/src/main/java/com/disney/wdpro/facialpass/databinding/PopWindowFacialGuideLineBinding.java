package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.FacialWebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PopWindowFacialGuideLineBinding implements ViewBinding {
    public final ImageView closeImageview;
    public final LinearLayoutCompat contentLayout;
    public final FacialWebView facialWebview;
    public final TextView guidelineTitleTextView;
    private final FrameLayout rootView;
    public final TextView startTextView;
    public final TextView stopTextView;
    public final LinearLayout submitLayout;

    private PopWindowFacialGuideLineBinding(FrameLayout frameLayout, ImageView imageView, LinearLayoutCompat linearLayoutCompat, FacialWebView facialWebView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout) {
        this.rootView = frameLayout;
        this.closeImageview = imageView;
        this.contentLayout = linearLayoutCompat;
        this.facialWebview = facialWebView;
        this.guidelineTitleTextView = textView;
        this.startTextView = textView2;
        this.stopTextView = textView3;
        this.submitLayout = linearLayout;
    }

    public static PopWindowFacialGuideLineBinding bind(View view) {
        int i = R.id.close_imageview;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.content_layout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.facial_webview;
                FacialWebView facialWebView = (FacialWebView) ViewBindings.findChildViewById(view, i);
                if (facialWebView != null) {
                    i = R.id.guideline_title_text_view;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.start_text_view;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.stop_text_view;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.submit_layout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    return new PopWindowFacialGuideLineBinding((FrameLayout) view, imageView, linearLayoutCompat, facialWebView, textView, textView2, textView3, linearLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PopWindowFacialGuideLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PopWindowFacialGuideLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pop_window_facial_guide_line, viewGroup, false);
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
