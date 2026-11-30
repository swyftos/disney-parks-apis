package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowOlciLoadingBinding implements a {
    public final ConstraintLayout finderDetailOlciLoadingView;
    public final VistaRadialLoader olciCardLoader;
    private final ConstraintLayout rootView;

    private FinderitemRowOlciLoadingBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, VistaRadialLoader vistaRadialLoader) {
        this.rootView = constraintLayout;
        this.finderDetailOlciLoadingView = constraintLayout2;
        this.olciCardLoader = vistaRadialLoader;
    }

    public static FinderitemRowOlciLoadingBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.olci_card_loader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA != null) {
            return new FinderitemRowOlciLoadingBinding(constraintLayout, constraintLayout, vistaRadialLoaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowOlciLoadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciLoadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_loading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
