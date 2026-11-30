package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget;
import z9.a;

/* JADX INFO: loaded from: classes36.dex */
public final class FinderitemRowOlciSectionParentBinding implements a {
    public final OlciWidget finderDetailOlciLayoutParent;
    private final OlciWidget rootView;

    private FinderitemRowOlciSectionParentBinding(OlciWidget olciWidget, OlciWidget olciWidget2) {
        this.rootView = olciWidget;
        this.finderDetailOlciLayoutParent = olciWidget2;
    }

    public static FinderitemRowOlciSectionParentBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        OlciWidget olciWidget = (OlciWidget) view;
        return new FinderitemRowOlciSectionParentBinding(olciWidget, olciWidget);
    }

    public static FinderitemRowOlciSectionParentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowOlciSectionParentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_olci_section_parent, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OlciWidget getRoot() {
        return this.rootView;
    }
}
