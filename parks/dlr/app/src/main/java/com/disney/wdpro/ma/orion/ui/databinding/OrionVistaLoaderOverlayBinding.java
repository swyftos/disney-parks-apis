package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionVistaLoaderOverlayBinding implements a {
    public final LinearLayout orionLoaderContent;
    public final TextView orionLoaderLabel;
    public final VistaRadialLoader orionLoaderSpinner;
    private final View rootView;

    private OrionVistaLoaderOverlayBinding(View view, LinearLayout linearLayout, TextView textView, VistaRadialLoader vistaRadialLoader) {
        this.rootView = view;
        this.orionLoaderContent = linearLayout;
        this.orionLoaderLabel = textView;
        this.orionLoaderSpinner = vistaRadialLoader;
    }

    public static OrionVistaLoaderOverlayBinding bind(View view) {
        VistaRadialLoader vistaRadialLoaderA;
        int i = R.id.orionLoaderContent;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.orionLoaderLabel;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (vistaRadialLoaderA = b.a(view, (i = R.id.orionLoaderSpinner))) != null) {
                return new OrionVistaLoaderOverlayBinding(view, linearLayout, textView, vistaRadialLoaderA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionVistaLoaderOverlayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.orion_vista_loader_overlay, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
