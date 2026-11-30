package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class InfoAddressSectionBinding implements a {
    public final AppCompatTextView addAddressBtn;
    public final Button btnEditAddress;
    public final AppCompatTextView requiredAddressFirstLine;
    public final AppCompatTextView requiredAddressSecondLine;
    public final AppCompatTextView requiredAddressThirdLine;
    public final AppCompatTextView requiredAddressTitle;
    public final Group requiredInfoAddressAddAddressContainer;
    public final Group requiredInfoAddressDetailsPanel;
    public final AppCompatTextView requiredInfoAddressNoAddress;
    private final ConstraintLayout rootView;

    private InfoAddressSectionBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, Button button, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, Group group, Group group2, AppCompatTextView appCompatTextView6) {
        this.rootView = constraintLayout;
        this.addAddressBtn = appCompatTextView;
        this.btnEditAddress = button;
        this.requiredAddressFirstLine = appCompatTextView2;
        this.requiredAddressSecondLine = appCompatTextView3;
        this.requiredAddressThirdLine = appCompatTextView4;
        this.requiredAddressTitle = appCompatTextView5;
        this.requiredInfoAddressAddAddressContainer = group;
        this.requiredInfoAddressDetailsPanel = group2;
        this.requiredInfoAddressNoAddress = appCompatTextView6;
    }

    public static InfoAddressSectionBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        AppCompatTextView appCompatTextViewA4;
        Group groupA;
        Group groupA2;
        AppCompatTextView appCompatTextViewA5;
        int i = R.id.add_address_btn;
        AppCompatTextView appCompatTextViewA6 = b.a(view, i);
        if (appCompatTextViewA6 != null) {
            i = R.id.btn_edit_address;
            Button button = (Button) b.a(view, i);
            if (button != null && (appCompatTextViewA = b.a(view, (i = R.id.required_address_first_line))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.required_address_second_line))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.required_address_third_line))) != null && (appCompatTextViewA4 = b.a(view, (i = R.id.required_address_title))) != null && (groupA = b.a(view, (i = R.id.required_info_address_add_address_container))) != null && (groupA2 = b.a(view, (i = R.id.required_info_address_details_panel))) != null && (appCompatTextViewA5 = b.a(view, (i = R.id.required_info_address_no_address))) != null) {
                return new InfoAddressSectionBinding((ConstraintLayout) view, appCompatTextViewA6, button, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, appCompatTextViewA4, groupA, groupA2, appCompatTextViewA5);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static InfoAddressSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static InfoAddressSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.info_address_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
