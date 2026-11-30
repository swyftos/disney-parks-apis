package com.disney.wdpro.ap_commerce_checkout.views;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.profile_ui.ui.views.AddressFormView;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class APRegistrationAddressFormView extends RegistrationAddressFormView {
    public APRegistrationAddressFormView(Context context) {
        this(context, null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateViewsForAccessibility(boolean z) {
        clearFocus();
        ((AddressFormView) this).addressCountryPickerField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).addressLineOneField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).addressLineTwoField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).addressLineThreeField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).cityField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).statePickerField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).stateOrTerritoryField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).countyField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).provincePickerField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).zipField.setImportantForAccessibility(z ? 2 : 1);
        ((AddressFormView) this).internationalPhoneNumbersView.setImportantForAccessibility(z ? 2 : 1);
    }

    public APRegistrationAddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public APRegistrationAddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
