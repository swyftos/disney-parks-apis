package com.disney.wdpro.commercecheckout.ui.fragments;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.disney.wdpro.profile_ui.ui.views.AddressFormView;
import com.disney.wdpro.service.model.Address;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class RegistrationAddressFormView extends AddressFormView {
    private OnCountryChangedListener onCountryChangedListener;

    public interface OnCountryChangedListener {
        void onCountryChanged(String str);
    }

    public RegistrationAddressFormView(Context context) {
        this(context, null, 0);
    }

    private String replaceNullWithEmptyString(String str) {
        return (str == null || str.equals(AbstractJsonLexerKt.NULL)) ? "" : str;
    }

    protected void onCountryChanged(String str) {
        super.onCountryChanged(str);
        if (Locale.US.getCountry().equalsIgnoreCase(str)) {
            ((AddressFormView) this).addressLineThreeField.setVisibility(8);
        } else if (!((AddressFormView) this).hideAddressLineThreeField) {
            ((AddressFormView) this).addressLineThreeField.setVisibility(0);
        }
        OnCountryChangedListener onCountryChangedListener = this.onCountryChangedListener;
        if (onCountryChangedListener != null) {
            onCountryChangedListener.onCountryChanged(str);
        }
    }

    public void populateWithExistingAddress(Address address, String str) {
        super.populateWithExistingAddress(address, str);
        if (address.getCountry() != null) {
            if (address.getStateOrProvince() != null) {
                Locale locale = Locale.US;
                if (locale.getCountry().equalsIgnoreCase(address.getCountry()) || locale.getISO3Country().equalsIgnoreCase(address.getCountry())) {
                    ((AddressFormView) this).statePickerField.setSelectedStateByCode(address.getStateOrProvince());
                } else if (Locale.CANADA.getCountry().equalsIgnoreCase(address.getCountry())) {
                    ((AddressFormView) this).provincePickerField.setSelectedProvinceByCode(address.getStateOrProvince());
                } else if (Locale.UK.getCountry().equalsIgnoreCase(address.getCountry())) {
                    ((AddressFormView) this).countyField.setText(replaceNullWithEmptyString(address.getStateOrProvince()));
                } else {
                    ((AddressFormView) this).stateOrTerritoryField.setText(replaceNullWithEmptyString(address.getStateOrProvince()));
                }
            }
            ((AddressFormView) this).addressCountryPickerField.setSelectedCountryByCode(address.getCountry());
            onCountryChanged(address.getCountry());
        } else if (!TextUtils.isEmpty(str)) {
            ((AddressFormView) this).addressCountryPickerField.setSelectedCountryByCode(str);
            onCountryChanged(str);
        }
        ((AddressFormView) this).addressLineOneField.setText(replaceNullWithEmptyString(address.getLine1()));
        ((AddressFormView) this).addressLineTwoField.setText(replaceNullWithEmptyString(address.getLine2()));
        ((AddressFormView) this).addressLineThreeField.setText(replaceNullWithEmptyString(address.getLine3()));
        ((AddressFormView) this).zipField.setText(replaceNullWithEmptyString(address.getPostalCode()));
        ((AddressFormView) this).cityField.setText(replaceNullWithEmptyString(address.getCity()));
    }

    public void setOnCountryChangedListener(OnCountryChangedListener onCountryChangedListener) {
        this.onCountryChangedListener = onCountryChangedListener;
    }

    public void showAddressNotValid() {
        ((AddressFormView) this).addressLineOneField.showNotValid(false);
    }

    public RegistrationAddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RegistrationAddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
