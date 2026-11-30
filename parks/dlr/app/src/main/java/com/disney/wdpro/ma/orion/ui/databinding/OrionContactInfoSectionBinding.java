package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.confirmation.views.OrionContactInfoDetailsView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionContactInfoSectionBinding implements a {
    public final OrionContactInfoDetailsView contactInfoDetailsView;
    private final OrionContactInfoDetailsView rootView;

    private OrionContactInfoSectionBinding(OrionContactInfoDetailsView orionContactInfoDetailsView, OrionContactInfoDetailsView orionContactInfoDetailsView2) {
        this.rootView = orionContactInfoDetailsView;
        this.contactInfoDetailsView = orionContactInfoDetailsView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionContactInfoSectionBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionContactInfoDetailsView orionContactInfoDetailsView = (OrionContactInfoDetailsView) view;
        return new OrionContactInfoSectionBinding(orionContactInfoDetailsView, orionContactInfoDetailsView);
    }

    public static OrionContactInfoSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionContactInfoSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_contact_info_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionContactInfoDetailsView getRoot() {
        return this.rootView;
    }
}
