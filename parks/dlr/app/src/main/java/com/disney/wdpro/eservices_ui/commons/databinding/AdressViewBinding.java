package com.disney.wdpro.eservices_ui.commons.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.address.ui.CanadaProvincePickerTextField;
import com.disney.wdpro.eservices_ui.commons.address.ui.CountryPickerTextField;
import com.disney.wdpro.eservices_ui.commons.address.ui.StatePickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AdressViewBinding implements a {
    public final InternationalPhoneNumbersView internationalFormView;
    private final View rootView;
    public final FloatLabelTextField txtAddressLineFirst;
    public final FloatLabelTextField txtAddressLineSecond;
    public final FloatLabelTextField txtAddressLineThird;
    public final CanadaProvincePickerTextField txtCanadaProvince;
    public final FloatLabelTextField txtCity;
    public final CountryPickerTextField txtCountry;
    public final FloatLabelTextField txtCounty;
    public final StatePickerTextField txtState;
    public final FloatLabelTextField txtTerritory;
    public final FloatLabelTextField txtZip;

    private AdressViewBinding(View view, InternationalPhoneNumbersView internationalPhoneNumbersView, FloatLabelTextField floatLabelTextField, FloatLabelTextField floatLabelTextField2, FloatLabelTextField floatLabelTextField3, CanadaProvincePickerTextField canadaProvincePickerTextField, FloatLabelTextField floatLabelTextField4, CountryPickerTextField countryPickerTextField, FloatLabelTextField floatLabelTextField5, StatePickerTextField statePickerTextField, FloatLabelTextField floatLabelTextField6, FloatLabelTextField floatLabelTextField7) {
        this.rootView = view;
        this.internationalFormView = internationalPhoneNumbersView;
        this.txtAddressLineFirst = floatLabelTextField;
        this.txtAddressLineSecond = floatLabelTextField2;
        this.txtAddressLineThird = floatLabelTextField3;
        this.txtCanadaProvince = canadaProvincePickerTextField;
        this.txtCity = floatLabelTextField4;
        this.txtCountry = countryPickerTextField;
        this.txtCounty = floatLabelTextField5;
        this.txtState = statePickerTextField;
        this.txtTerritory = floatLabelTextField6;
        this.txtZip = floatLabelTextField7;
    }

    public static AdressViewBinding bind(View view) {
        FloatLabelTextField floatLabelTextFieldA;
        FloatLabelTextField floatLabelTextFieldA2;
        FloatLabelTextField floatLabelTextFieldA3;
        FloatLabelTextField floatLabelTextFieldA4;
        FloatLabelTextField floatLabelTextFieldA5;
        FloatLabelTextField floatLabelTextFieldA6;
        FloatLabelTextField floatLabelTextFieldA7;
        int i = R.id.international_form_view;
        InternationalPhoneNumbersView internationalPhoneNumbersViewA = b.a(view, i);
        if (internationalPhoneNumbersViewA != null && (floatLabelTextFieldA = b.a(view, (i = R.id.txt_address_line_first))) != null && (floatLabelTextFieldA2 = b.a(view, (i = R.id.txt_address_line_second))) != null && (floatLabelTextFieldA3 = b.a(view, (i = R.id.txt_address_line_third))) != null) {
            i = R.id.txt_canada_province;
            CanadaProvincePickerTextField canadaProvincePickerTextField = (CanadaProvincePickerTextField) b.a(view, i);
            if (canadaProvincePickerTextField != null && (floatLabelTextFieldA4 = b.a(view, (i = R.id.txt_city))) != null) {
                i = R.id.txt_country;
                CountryPickerTextField countryPickerTextField = (CountryPickerTextField) b.a(view, i);
                if (countryPickerTextField != null && (floatLabelTextFieldA5 = b.a(view, (i = R.id.txt_county))) != null) {
                    i = R.id.txt_state;
                    StatePickerTextField statePickerTextField = (StatePickerTextField) b.a(view, i);
                    if (statePickerTextField != null && (floatLabelTextFieldA6 = b.a(view, (i = R.id.txt_territory))) != null && (floatLabelTextFieldA7 = b.a(view, (i = R.id.txt_zip))) != null) {
                        return new AdressViewBinding(view, internationalPhoneNumbersViewA, floatLabelTextFieldA, floatLabelTextFieldA2, floatLabelTextFieldA3, canadaProvincePickerTextField, floatLabelTextFieldA4, countryPickerTextField, floatLabelTextFieldA5, statePickerTextField, floatLabelTextFieldA6, floatLabelTextFieldA7);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AdressViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.adress_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
