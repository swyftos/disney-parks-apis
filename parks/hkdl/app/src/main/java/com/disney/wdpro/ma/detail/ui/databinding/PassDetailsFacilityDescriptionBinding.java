package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsFacilityDescriptionBinding implements a {
    public final TextView facilityDetailDescription;
    private final TextView rootView;

    private PassDetailsFacilityDescriptionBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.facilityDetailDescription = textView2;
    }

    public static PassDetailsFacilityDescriptionBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new PassDetailsFacilityDescriptionBinding(textView, textView);
    }

    public static PassDetailsFacilityDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsFacilityDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_facility_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
