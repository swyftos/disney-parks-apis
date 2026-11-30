package com.disney.wdpro.profile_ui.ui.views;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.Country;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.BillingAddress;
import com.disney.wdpro.service.model.Phone;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u001d\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u001f\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0011\u0010!\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0015R\u0011\u0010#\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b$\u0010\u0015R\u0013\u0010%\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b&\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/BillingAddressFormView;", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "billingAddress", "Lcom/disney/wdpro/service/model/BillingAddress;", "getBillingAddress", "()Lcom/disney/wdpro/service/model/BillingAddress;", "populateWithExistingBillingAddress", "countryCode", "", "prefix", "getPrefix", "()Ljava/lang/String;", "phone", "getPhone", "billingPhone", "Lcom/disney/wdpro/service/model/Phone;", "getBillingPhone", "()Lcom/disney/wdpro/service/model/Phone;", "getCountryCode", "addressLine1", "getAddressLine1", "addressLine2", "getAddressLine2", "city", "getCity", "postalCode", "getPostalCode", "stateOrProvince", "getStateOrProvince", "onCountryChanged", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BillingAddressFormView extends AddressFormView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BillingAddressFormView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String getPhone() {
        String text = this.internationalPhoneNumbersView.getMobileNumberField().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    private final String getPrefix() {
        String strB;
        com.disney.wdpro.support.international_phone_numbers.e selectedCountry = this.internationalPhoneNumbersView.getMobileNumberPicker().getSelectedCountry();
        return (selectedCountry == null || (strB = selectedCountry.b()) == null) ? "" : strB;
    }

    private final void init() {
        this.cityField.addFilter(new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_city_and_territory)));
        this.stateOrTerritoryField.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(getResources().getInteger(R.integer.max_length_city_and_territory))});
        setAddressesMaxLength(getResources().getInteger(R.integer.max_length_billing_address));
    }

    @NotNull
    public final String getAddressLine1() {
        String text = this.addressLineOneField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @NotNull
    public final String getAddressLine2() {
        String text = this.addressLineTwoField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Nullable
    public final BillingAddress getBillingAddress() {
        Address address = getAddress();
        if (address != null) {
            return new BillingAddress(address.getCountry(), address.getLine1(), address.getLine2(), address.getCity(), address.getPostalCode(), address.getStateOrProvince());
        }
        return null;
    }

    @NotNull
    public final Phone getBillingPhone() {
        Phone phone = new Phone((String) null, getPhone(), "MOBILE", Boolean.TRUE);
        phone.setInternationalPrefix(getPrefix());
        phone.setCountryCode(getCountryCode());
        return phone;
    }

    @NotNull
    public final String getCity() {
        String text = this.cityField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // com.disney.wdpro.profile_ui.ui.views.AddressFormView
    @NotNull
    public String getCountryCode() {
        return ((Country) this.addressCountryPickerField.getSelectedEntry()).getCode();
    }

    @NotNull
    public final String getPostalCode() {
        String text = this.zipField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Nullable
    public final String getStateOrProvince() {
        String text = this.statePickerField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        boolean z = text.length() > 0;
        String text2 = this.statePickerField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        if (z == (text2.length() > 0)) {
            return this.statePickerField.getText();
        }
        String text3 = this.provincePickerField.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (z == (text3.length() > 0)) {
            return this.provincePickerField.getText();
        }
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.views.AddressFormView
    protected void onCountryChanged(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        super.onCountryChanged(countryCode);
        this.addressLineThreeField.setVisibility(StringsKt.equals(countryCode, Locale.US.getCountry(), true) ? 8 : 0);
    }

    public final void populateWithExistingBillingAddress(@NotNull BillingAddress billingAddress, @Nullable String countryCode) {
        Intrinsics.checkNotNullParameter(billingAddress, "billingAddress");
        super.populateWithExistingAddress(new Address("", billingAddress.getPostalCode(), billingAddress.getState(), billingAddress.getAddressLine1(), billingAddress.getAddressLine2(), "", AddressFormView.BILLING_TYPE, billingAddress.getCountry(), billingAddress.getCity()), countryCode);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BillingAddressFormView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BillingAddressFormView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    public /* synthetic */ BillingAddressFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
