package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import com.disney.wdpro.eservices_ui.commons.address.ui.AddressFormView;
import com.disney.wdpro.eservices_ui.commons.address.ui.CountryPickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.validation.b;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class OlciAddressFormView extends AddressFormView {

    public interface a {
    }

    public OlciAddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditText getZipCodeEditText() {
        return getBinding().txtZip.getEditText();
    }

    public void setOnCountryChangedListener(a aVar) {
    }

    public void setStaticContent(as.a aVar) {
        CountryPickerTextField countryPickerTextField = getBinding().txtCountry;
        throw null;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.address.ui.AddressFormView
    protected void v(String str) {
        super.v(str);
        getBinding().txtZip.clearValidators();
        getBinding().txtZip.addValidator(new b());
        if (Locale.US.getCountry().equalsIgnoreCase(str)) {
            getBinding().txtAddressLineThird.setVisibility(8);
            FloatLabelTextField floatLabelTextField = getBinding().txtZip;
            throw null;
        }
        if (this.hideAddressLineThreeField) {
            FloatLabelTextField floatLabelTextField2 = getBinding().txtZip;
            throw null;
        }
        getBinding().txtAddressLineThird.setVisibility(0);
        setStaticContent(null);
    }

    public OlciAddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
