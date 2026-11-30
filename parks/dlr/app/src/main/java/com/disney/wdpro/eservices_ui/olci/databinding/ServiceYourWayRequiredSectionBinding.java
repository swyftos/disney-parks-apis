package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ServiceYourWayRequiredSectionBinding implements a {
    public final ExpandableView additionalDetailsHeader;
    public final RadioButton buttonNoHouseKeeping;
    public final RadioButton buttonStandardServices;
    public final RadioGroup radioGroupServices;
    private final LinearLayout rootView;
    public final TextView txtNoHouseKeepingDescription;
    public final TextView txtServiceYourWayDescription;
    public final TextView txtServiceYourWayHeader;
    public final TextView txtStandardServicesDescription;

    private ServiceYourWayRequiredSectionBinding(LinearLayout linearLayout, ExpandableView expandableView, RadioButton radioButton, RadioButton radioButton2, RadioGroup radioGroup, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.additionalDetailsHeader = expandableView;
        this.buttonNoHouseKeeping = radioButton;
        this.buttonStandardServices = radioButton2;
        this.radioGroupServices = radioGroup;
        this.txtNoHouseKeepingDescription = textView;
        this.txtServiceYourWayDescription = textView2;
        this.txtServiceYourWayHeader = textView3;
        this.txtStandardServicesDescription = textView4;
    }

    public static ServiceYourWayRequiredSectionBinding bind(View view) {
        int i = R.id.additional_details_header;
        ExpandableView expandableViewA = b.a(view, i);
        if (expandableViewA != null) {
            i = R.id.button_no_house_keeping;
            RadioButton radioButton = (RadioButton) b.a(view, i);
            if (radioButton != null) {
                i = R.id.button_standard_services;
                RadioButton radioButton2 = (RadioButton) b.a(view, i);
                if (radioButton2 != null) {
                    i = R.id.radio_group_services;
                    RadioGroup radioGroup = (RadioGroup) b.a(view, i);
                    if (radioGroup != null) {
                        i = R.id.txt_no_house_keeping_description;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.txt_service_your_way_description;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.txt_service_your_way_header;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.txt_standard_services_description;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        return new ServiceYourWayRequiredSectionBinding((LinearLayout) view, expandableViewA, radioButton, radioButton2, radioGroup, textView, textView2, textView3, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ServiceYourWayRequiredSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ServiceYourWayRequiredSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.service_your_way_required_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
