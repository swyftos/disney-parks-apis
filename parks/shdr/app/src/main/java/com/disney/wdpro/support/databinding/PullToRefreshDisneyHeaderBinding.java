package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PullToRefreshDisneyHeaderBinding implements ViewBinding {
    public final Loader ptrLoader;
    private final LinearLayout rootView;
    public final TextView textviewPtrMessage;

    private PullToRefreshDisneyHeaderBinding(LinearLayout linearLayout, Loader loader, TextView textView) {
        this.rootView = linearLayout;
        this.ptrLoader = loader;
        this.textviewPtrMessage = textView;
    }

    public static PullToRefreshDisneyHeaderBinding bind(View view) {
        int i = R.id.ptr_loader;
        Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
        if (loader != null) {
            i = R.id.textview_ptr_message;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new PullToRefreshDisneyHeaderBinding((LinearLayout) view, loader, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PullToRefreshDisneyHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PullToRefreshDisneyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pull_to_refresh_disney_header, viewGroup, false);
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
