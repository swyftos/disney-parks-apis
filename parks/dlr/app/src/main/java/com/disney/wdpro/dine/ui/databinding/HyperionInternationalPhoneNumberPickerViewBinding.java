package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.HyperionFloatLabelTextField;
import com.disney.wdpro.dine.view.HyperionInternationalPhoneNumberPicker;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class HyperionInternationalPhoneNumberPickerViewBinding implements a {
    public final LinearLayout containerHomePhoneNumber;
    public final LinearLayout containerMobilePhoneNumber;
    public final TextView dslPhoneNumbersTitle;
    public final HyperionFloatLabelTextField fltfHomePhoneNumber;
    public final HyperionFloatLabelTextField fltfMobilePhoneNumber;
    public final HyperionInternationalPhoneNumberPicker pickerHomePhoneNumber;
    public final HyperionInternationalPhoneNumberPicker pickerMobilePhoneNumber;
    private final LinearLayout rootView;

    private HyperionInternationalPhoneNumberPickerViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, HyperionFloatLabelTextField hyperionFloatLabelTextField, HyperionFloatLabelTextField hyperionFloatLabelTextField2, HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker2) {
        this.rootView = linearLayout;
        this.containerHomePhoneNumber = linearLayout2;
        this.containerMobilePhoneNumber = linearLayout3;
        this.dslPhoneNumbersTitle = textView;
        this.fltfHomePhoneNumber = hyperionFloatLabelTextField;
        this.fltfMobilePhoneNumber = hyperionFloatLabelTextField2;
        this.pickerHomePhoneNumber = hyperionInternationalPhoneNumberPicker;
        this.pickerMobilePhoneNumber = hyperionInternationalPhoneNumberPicker2;
    }

    public static HyperionInternationalPhoneNumberPickerViewBinding bind(View view) {
        int i = R.id.container_home_phone_number;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.container_mobile_phone_number;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null) {
                i = R.id.dsl_phone_numbers_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.fltf_home_phone_number;
                    HyperionFloatLabelTextField hyperionFloatLabelTextField = (HyperionFloatLabelTextField) b.a(view, i);
                    if (hyperionFloatLabelTextField != null) {
                        i = R.id.fltf_mobile_phone_number;
                        HyperionFloatLabelTextField hyperionFloatLabelTextField2 = (HyperionFloatLabelTextField) b.a(view, i);
                        if (hyperionFloatLabelTextField2 != null) {
                            i = R.id.picker_home_phone_number;
                            HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker = (HyperionInternationalPhoneNumberPicker) b.a(view, i);
                            if (hyperionInternationalPhoneNumberPicker != null) {
                                i = R.id.picker_mobile_phone_number;
                                HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker2 = (HyperionInternationalPhoneNumberPicker) b.a(view, i);
                                if (hyperionInternationalPhoneNumberPicker2 != null) {
                                    return new HyperionInternationalPhoneNumberPickerViewBinding((LinearLayout) view, linearLayout, linearLayout2, textView, hyperionFloatLabelTextField, hyperionFloatLabelTextField2, hyperionInternationalPhoneNumberPicker, hyperionInternationalPhoneNumberPicker2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static HyperionInternationalPhoneNumberPickerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HyperionInternationalPhoneNumberPickerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hyperion_international_phone_number_picker_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
