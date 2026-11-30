package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ServiceYourWayConditionsDescriptionSectionBinding implements a {
    private final LinearLayout rootView;

    private ServiceYourWayConditionsDescriptionSectionBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public static ServiceYourWayConditionsDescriptionSectionBinding bind(View view) {
        if (view != null) {
            return new ServiceYourWayConditionsDescriptionSectionBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ServiceYourWayConditionsDescriptionSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ServiceYourWayConditionsDescriptionSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.service_your_way_conditions_description_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
