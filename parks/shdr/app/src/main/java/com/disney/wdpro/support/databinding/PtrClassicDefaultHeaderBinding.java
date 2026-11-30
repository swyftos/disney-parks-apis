package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PtrClassicDefaultHeaderBinding implements ViewBinding {
    public final ImageView ptrClassicHeaderRotateView;
    public final TextView ptrClassicHeaderRotateViewHeaderLastUpdate;
    public final LinearLayout ptrClassicHeaderRotateViewHeaderText;
    public final TextView ptrClassicHeaderRotateViewHeaderTitle;
    public final ProgressBar ptrClassicHeaderRotateViewProgressbar;
    private final LinearLayout rootView;

    private PtrClassicDefaultHeaderBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, LinearLayout linearLayout2, TextView textView2, ProgressBar progressBar) {
        this.rootView = linearLayout;
        this.ptrClassicHeaderRotateView = imageView;
        this.ptrClassicHeaderRotateViewHeaderLastUpdate = textView;
        this.ptrClassicHeaderRotateViewHeaderText = linearLayout2;
        this.ptrClassicHeaderRotateViewHeaderTitle = textView2;
        this.ptrClassicHeaderRotateViewProgressbar = progressBar;
    }

    public static PtrClassicDefaultHeaderBinding bind(View view) {
        int i = R.id.ptr_classic_header_rotate_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.ptr_classic_header_rotate_view_header_last_update;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.ptr_classic_header_rotate_view_header_text;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.ptr_classic_header_rotate_view_header_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.ptr_classic_header_rotate_view_progressbar;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                        if (progressBar != null) {
                            return new PtrClassicDefaultHeaderBinding((LinearLayout) view, imageView, textView, linearLayout, textView2, progressBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PtrClassicDefaultHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PtrClassicDefaultHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ptr_classic_default_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
