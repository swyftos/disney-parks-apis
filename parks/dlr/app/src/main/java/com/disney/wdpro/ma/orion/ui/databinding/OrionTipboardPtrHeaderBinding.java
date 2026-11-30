package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardPtrHeaderBinding implements a {
    public final TextView loaderTextView;
    public final ConstraintLayout orionPtrContainer;
    public final VistaRadialLoader ptrLoader;
    private final ConstraintLayout rootView;

    private OrionTipboardPtrHeaderBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, VistaRadialLoader vistaRadialLoader) {
        this.rootView = constraintLayout;
        this.loaderTextView = textView;
        this.orionPtrContainer = constraintLayout2;
        this.ptrLoader = vistaRadialLoader;
    }

    public static OrionTipboardPtrHeaderBinding bind(View view) {
        int i = R.id.loaderTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.ptrLoader;
            VistaRadialLoader vistaRadialLoaderA = b.a(view, i2);
            if (vistaRadialLoaderA != null) {
                return new OrionTipboardPtrHeaderBinding(constraintLayout, textView, constraintLayout, vistaRadialLoaderA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionTipboardPtrHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardPtrHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_ptr_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
