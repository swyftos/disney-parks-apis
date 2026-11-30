package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import com.disney.wdpro.eservices_ui.commons.address.ui.AddressFormView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressModalSection;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class OlciAddressFormView extends AddressFormView {
    private OnCountryChangedListener onCountryChangedListener;
    private ReservationAddressModalSection reservationAddressModalSection;

    public interface OnCountryChangedListener {
        void onCountryChanged(String str);
    }

    public OlciAddressFormView(Context context) {
        this(context, null, 0);
    }

    public EditText getZipCodeEditText() {
        return getBinding().txtZip.getEditText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCountryChanged(String str) {
        com.disney.wdpro.support.input.validation.d dVar;
        super.onCountryChanged(str);
        getBinding().txtZip.clearValidators();
        getBinding().txtZip.addValidator(new com.disney.wdpro.support.input.validation.b());
        if (Locale.US.getCountry().equalsIgnoreCase(str)) {
            getBinding().txtAddressLineThird.setVisibility(8);
            getBinding().txtZip.setLabel(this.reservationAddressModalSection.getZipCodeLabel());
            getBinding().txtZip.getEditText().setHint(this.reservationAddressModalSection.getZipCodeLabel());
            getBinding().txtZip.setErrorMessage(this.reservationAddressModalSection.getEnterZipCode());
            dVar = new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_us_ca_postalcode));
            dVar.setErrorMessage(this.reservationAddressModalSection.getZipCodeError());
        } else if (((AddressFormView) this).hideAddressLineThreeField) {
            getBinding().txtZip.setLabel(this.reservationAddressModalSection.getPostalCodeLabel());
            getBinding().txtZip.getEditText().setHint(this.reservationAddressModalSection.getPostalCodeLabel());
            getBinding().txtZip.setErrorMessage(this.reservationAddressModalSection.getEnterPostalCode());
            if (Locale.CANADA.getCountry().equalsIgnoreCase(str)) {
                dVar = new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_us_ca_postalcode));
            } else {
                dVar = Locale.UK.getCountry().equalsIgnoreCase(str) ? new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_uk_postalcode)) : new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_worldwide_postalcode));
            }
            dVar.setErrorMessage(this.reservationAddressModalSection.getEnterPostalCode());
        } else {
            getBinding().txtAddressLineThird.setVisibility(0);
            dVar = null;
        }
        if (dVar != null) {
            getBinding().txtZip.addValidator(dVar);
        }
        OnCountryChangedListener onCountryChangedListener = this.onCountryChangedListener;
        if (onCountryChangedListener != null) {
            onCountryChangedListener.onCountryChanged(str);
        }
        setStaticContent(this.reservationAddressModalSection);
    }

    public void setOnCountryChangedListener(OnCountryChangedListener onCountryChangedListener) {
        this.onCountryChangedListener = onCountryChangedListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStaticContent(ReservationAddressModalSection reservationAddressModalSection) {
        this.reservationAddressModalSection = reservationAddressModalSection;
        getBinding().txtCountry.setLabel(reservationAddressModalSection.getCountryLabel());
        getBinding().txtAddressLineFirst.setLabel(reservationAddressModalSection.getAddressLineOneLabel());
        getBinding().txtAddressLineFirst.setErrorMessage(reservationAddressModalSection.getEnterAddress());
        getBinding().txtAddressLineSecond.setLabel(reservationAddressModalSection.getAddressLineTwoLabel());
        getBinding().txtCounty.setLabel(reservationAddressModalSection.getCountyLabel());
        getBinding().txtCity.setLabel(reservationAddressModalSection.getCityLabel());
        getBinding().txtCity.setErrorMessage(reservationAddressModalSection.getEnterCity());
        getBinding().txtState.setLabel(reservationAddressModalSection.getStateLabel());
        getBinding().txtState.setErrorMessage(reservationAddressModalSection.getEnterState());
        getBinding().txtCanadaProvince.setLabel(reservationAddressModalSection.getProvinceLabel());
        getBinding().txtTerritory.setLabel(reservationAddressModalSection.getTerritoryLabel());
        getBinding().txtZip.refreshFloatingLabel();
        getBinding().txtAddressLineFirst.clearValidators();
        getBinding().txtAddressLineFirst.addValidator(new com.disney.wdpro.support.input.validation.b());
        com.disney.wdpro.support.input.validation.d dVar = new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_empty_or_at_least_one_letter));
        dVar.setErrorMessage(reservationAddressModalSection.getAddressError());
        getBinding().txtAddressLineFirst.addValidator(dVar);
        getBinding().txtAddressLineSecond.clearValidators();
        getBinding().txtAddressLineSecond.addValidator(dVar);
        com.disney.wdpro.support.input.validation.d dVar2 = new com.disney.wdpro.support.input.validation.d(getContext().getString(R.string.regex_city_valid_char));
        dVar2.setErrorMessage(reservationAddressModalSection.getCityError());
        getBinding().txtCity.addValidator(dVar2);
    }

    public void showAddressNotValid() {
        getBinding().txtAddressLineFirst.showNotValid(false);
    }

    public OlciAddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OlciAddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
