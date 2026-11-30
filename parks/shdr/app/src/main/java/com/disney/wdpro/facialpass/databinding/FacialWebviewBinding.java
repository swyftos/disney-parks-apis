package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialWebviewBinding implements ViewBinding {
    public final Loader loader;
    private final LinearLayout rootView;
    public final LinearLayout webContainerLinearlayout;

    private FacialWebviewBinding(LinearLayout linearLayout, Loader loader, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.loader = loader;
        this.webContainerLinearlayout = linearLayout2;
    }

    public static FacialWebviewBinding bind(View view) {
        int i = R.id.loader;
        Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
        if (loader != null) {
            i = R.id.web_container_linearlayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                return new FacialWebviewBinding((LinearLayout) view, loader, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FacialWebviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FacialWebviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.facial_webview, viewGroup, false);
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
