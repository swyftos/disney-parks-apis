package sr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.eservices_ui.commons.address.ui.CanadaProvincePickerTextField;
import com.disney.wdpro.eservices_ui.commons.address.ui.CountryPickerTextField;
import com.disney.wdpro.eservices_ui.commons.address.ui.StatePickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
import kr.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a implements s9.a {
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

    private a(View view, InternationalPhoneNumbersView internationalPhoneNumbersView, FloatLabelTextField floatLabelTextField, FloatLabelTextField floatLabelTextField2, FloatLabelTextField floatLabelTextField3, CanadaProvincePickerTextField canadaProvincePickerTextField, FloatLabelTextField floatLabelTextField4, CountryPickerTextField countryPickerTextField, FloatLabelTextField floatLabelTextField5, StatePickerTextField statePickerTextField, FloatLabelTextField floatLabelTextField6, FloatLabelTextField floatLabelTextField7) {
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

    public static a a(View view) {
        FloatLabelTextField floatLabelTextFieldA;
        FloatLabelTextField floatLabelTextFieldA2;
        FloatLabelTextField floatLabelTextFieldA3;
        FloatLabelTextField floatLabelTextFieldA4;
        FloatLabelTextField floatLabelTextFieldA5;
        FloatLabelTextField floatLabelTextFieldA6;
        FloatLabelTextField floatLabelTextFieldA7;
        int i = kr.b.international_form_view;
        InternationalPhoneNumbersView internationalPhoneNumbersViewA = s9.b.a(view, i);
        if (internationalPhoneNumbersViewA != null && (floatLabelTextFieldA = s9.b.a(view, (i = kr.b.txt_address_line_first))) != null && (floatLabelTextFieldA2 = s9.b.a(view, (i = kr.b.txt_address_line_second))) != null && (floatLabelTextFieldA3 = s9.b.a(view, (i = kr.b.txt_address_line_third))) != null) {
            i = kr.b.txt_canada_province;
            CanadaProvincePickerTextField canadaProvincePickerTextField = (CanadaProvincePickerTextField) s9.b.a(view, i);
            if (canadaProvincePickerTextField != null && (floatLabelTextFieldA4 = s9.b.a(view, (i = kr.b.txt_city))) != null) {
                i = kr.b.txt_country;
                CountryPickerTextField countryPickerTextField = (CountryPickerTextField) s9.b.a(view, i);
                if (countryPickerTextField != null && (floatLabelTextFieldA5 = s9.b.a(view, (i = kr.b.txt_county))) != null) {
                    i = kr.b.txt_state;
                    StatePickerTextField statePickerTextField = (StatePickerTextField) s9.b.a(view, i);
                    if (statePickerTextField != null && (floatLabelTextFieldA6 = s9.b.a(view, (i = kr.b.txt_territory))) != null && (floatLabelTextFieldA7 = s9.b.a(view, (i = kr.b.txt_zip))) != null) {
                        return new a(view, internationalPhoneNumbersViewA, floatLabelTextFieldA, floatLabelTextFieldA2, floatLabelTextFieldA3, canadaProvincePickerTextField, floatLabelTextFieldA4, countryPickerTextField, floatLabelTextFieldA5, statePickerTextField, floatLabelTextFieldA6, floatLabelTextFieldA7);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(d.adress_view, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
