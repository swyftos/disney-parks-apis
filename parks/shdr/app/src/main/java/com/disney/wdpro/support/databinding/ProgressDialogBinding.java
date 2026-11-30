package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ProgressDialogBinding implements ViewBinding {
    public final Loader deliveryLoader;
    private final Loader rootView;

    private ProgressDialogBinding(Loader loader, Loader loader2) {
        this.rootView = loader;
        this.deliveryLoader = loader2;
    }

    public static ProgressDialogBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Loader loader = (Loader) view;
        return new ProgressDialogBinding(loader, loader);
    }

    public static ProgressDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ProgressDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.progress_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public Loader getRoot() {
        return this.rootView;
    }
}
