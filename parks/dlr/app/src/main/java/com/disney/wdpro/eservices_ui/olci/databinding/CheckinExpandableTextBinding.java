package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckinExpandableTextBinding implements a {
    private final ExpandableView rootView;
    public final ExpandableView skipFrontDeskExpandableView;

    private CheckinExpandableTextBinding(ExpandableView expandableView, ExpandableView expandableView2) {
        this.rootView = expandableView;
        this.skipFrontDeskExpandableView = expandableView2;
    }

    public static CheckinExpandableTextBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ExpandableView expandableView = (ExpandableView) view;
        return new CheckinExpandableTextBinding(expandableView, expandableView);
    }

    public static CheckinExpandableTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CheckinExpandableTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.checkin_expandable_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ExpandableView getRoot() {
        return this.rootView;
    }
}
