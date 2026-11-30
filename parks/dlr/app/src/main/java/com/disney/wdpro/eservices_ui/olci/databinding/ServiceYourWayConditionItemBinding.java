package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ServiceYourWayConditionItemBinding implements a {
    public final TextView additionalConditions;
    private final TextView rootView;

    private ServiceYourWayConditionItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.additionalConditions = textView2;
    }

    public static ServiceYourWayConditionItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new ServiceYourWayConditionItemBinding(textView, textView);
    }

    public static ServiceYourWayConditionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ServiceYourWayConditionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.service_your_way_condition_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
