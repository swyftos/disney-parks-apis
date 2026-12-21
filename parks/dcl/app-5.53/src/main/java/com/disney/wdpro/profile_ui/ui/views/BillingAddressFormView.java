package com.disney.wdpro.profile_ui.ui.views;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.R$integer;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BillingAddressFormView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0011\u0010 \u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010\"\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b!\u0010\u0012R\u0011\u0010$\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0012R\u0011\u0010&\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b%\u0010\u0012R\u0013\u0010(\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b'\u0010\u0012¨\u0006)"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/BillingAddressFormView;", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "init", "()V", "", "countryCode", "onCountryChanged", "(Ljava/lang/String;)V", "getPrefix", "()Ljava/lang/String;", "prefix", "getPhone", "phone", "Lcom/disney/wdpro/service/model/BillingAddress;", "getBillingAddress", "()Lcom/disney/wdpro/service/model/BillingAddress;", "billingAddress", "Lcom/disney/wdpro/service/model/Phone;", "getBillingPhone", "()Lcom/disney/wdpro/service/model/Phone;", "billingPhone", "getCountryCode", "getAddressLine1", "addressLine1", "getAddressLine2", "addressLine2", "getCity", "city", "getPostalCode", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "getStateOrProvince", "stateOrProvince", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BillingAddressFormView extends AddressFormView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BillingAddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BillingAddressFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BillingAddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    private final void init() {
        this.cityField.addFilter(new InputFilter.LengthFilter(getResources().getInteger(R$integer.max_length_city_and_territory)));
        this.stateOrTerritoryField.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R$integer.max_length_city_and_territory))});
        setAddressesMaxLength(getResources().getInteger(R$integer.max_length_billing_address));
    }

    public final BillingAddress getBillingAddress() {
        Address address = getAddress();
        if (address != null) {
            return new BillingAddress(address.getCountry(), address.getLine1(), address.getLine2(), address.getCity(), address.getPostalCode(), address.getStateOrProvince());
        }
        return null;
    }

    private final String getPrefix() {
        UICountry selectedCountry = this.internationalPhoneNumbersView.getMobileNumberPicker().getSelectedCountry();
        String dialCode = selectedCountry != null ? selectedCountry.getDialCode() : null;
        return dialCode == null ? "" : dialCode;
    }

    private final String getPhone() {
        String text = this.internationalPhoneNumbersView.getMobileNumberField().getText();
        Intrinsics.checkNotNullExpressionValue(text, "internationalPhoneNumber…ew.mobileNumberField.text");
        return text;
    }

    public final Phone getBillingPhone() {
        Phone phone = new Phone(null, getPhone(), Phone.TYPE_MOBILE, Boolean.TRUE);
        phone.setInternationalPrefix(getPrefix());
        phone.setCountryCode(getCountryCode());
        return phone;
    }

    @Override // com.disney.wdpro.profile_ui.ui.views.AddressFormView
    public String getCountryCode() {
        return this.addressCountryPickerField.getSelectedEntry().getCode();
    }

    public final String getAddressLine1() {
        String text = this.addressLineOneField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "addressLineOneField.text");
        return text;
    }

    public final String getAddressLine2() {
        String text = this.addressLineTwoField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "addressLineTwoField.text");
        return text;
    }

    public final String getCity() {
        String text = this.cityField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "cityField.text");
        return text;
    }

    public final String getPostalCode() {
        String text = this.zipField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "zipField.text");
        return text;
    }

    public final String getStateOrProvince() {
        String text = this.statePickerField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "statePickerField.text");
        boolean z = text.length() > 0;
        String text2 = this.statePickerField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "statePickerField.text");
        if (z == (text2.length() > 0)) {
            return this.statePickerField.getText();
        }
        String text3 = this.provincePickerField.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "provincePickerField.text");
        if (z == (text3.length() > 0)) {
            return this.provincePickerField.getText();
        }
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.views.AddressFormView
    protected void onCountryChanged(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        super.onCountryChanged(countryCode);
        this.addressLineThreeField.setVisibility(StringsKt.equals(countryCode, Locale.US.getCountry(), true) ? 8 : 0);
    }
}
