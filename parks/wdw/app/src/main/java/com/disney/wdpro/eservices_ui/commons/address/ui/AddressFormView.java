package com.disney.wdpro.eservices_ui.commons.address.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.address.config.AddressCountryConfig;
import com.disney.wdpro.eservices_ui.commons.address.config.AddressCountryConfigProvider;
import com.disney.wdpro.eservices_ui.commons.address.config.DefaultAddressCountryConfigProvider;
import com.disney.wdpro.eservices_ui.commons.address.util.AbstractPostalCodeTextWatcher;
import com.disney.wdpro.eservices_ui.commons.address.util.CanadaZipCodeFormattingTextWatcher;
import com.disney.wdpro.eservices_ui.commons.address.util.PhoneNumberValidatorFactory;
import com.disney.wdpro.eservices_ui.commons.address.util.PhoneUtils;
import com.disney.wdpro.eservices_ui.commons.address.util.PostalCodeInputFilter;
import com.disney.wdpro.eservices_ui.commons.address.util.ProfileRegexInputFilter;
import com.disney.wdpro.eservices_ui.commons.address.util.UkPostalCodeFormattingTextWatcher;
import com.disney.wdpro.eservices_ui.commons.databinding.AdressViewBinding;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.commons.dto.Country;
import com.disney.wdpro.eservices_ui.commons.dto.State;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import com.disney.wdpro.support.input.validation.d;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
import com.disney.wdpro.support.international_phone_numbers.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 a2\u00020\u0001:\u0003bcaB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020\n*\u00020 2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\fJ\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b,\u0010\u001fJ!\u0010-\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001d2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\fJ\u0015\u00100\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b0\u0010+J\u0015\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020$05¢\u0006\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010:R&\u0010=\u001a\u0012\u0012\u0004\u0012\u00020$0;j\b\u0012\u0004\u0012\u00020$`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\u00060ER\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bO\u0010PR$\u0010R\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0016\u0010/\u001a\u00020K8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b/\u0010MR\u001a\u0010X\u001a\u00020 8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010\\\u001a\u00020K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0013\u0010!\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\b,\u0010^R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`¨\u0006d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "clearFields", "()V", "", "countryCode", "Ljava/util/Locale;", "getLocaleByCountryCode", "(Ljava/lang/String;)Ljava/util/Locale;", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig;", "countryConfig", "applyAddressCountryConfig", "(Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfig;)V", "applyCountryConfigToStateField", "applyCountryConfigToProvinceField", "applyCountryConfigToCountyField", "applyCountryConfigToTerritoryField", "applyCountryConfigToZipField", "clearFilters", "type", "Lcom/disney/wdpro/service/model/Address;", "getCurrentAddressInput", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Address;", "Lcom/disney/wdpro/eservices_ui/commons/databinding/AdressViewBinding;", "address", "extracted", "(Lcom/disney/wdpro/eservices_ui/commons/databinding/AdressViewBinding;Lcom/disney/wdpro/service/model/Address;)V", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "floatLabelTextField", "setFloatLabelTextFieldStyle", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "notifyChangeListener", "displayErrors", "onCountryChanged", "(Ljava/lang/String;)V", "getAddress", "populateWithExistingAddress", "(Lcom/disney/wdpro/service/model/Address;Ljava/lang/String;)V", "hideAddressLineThreeField", "setCountryField", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressFormChangeListener;", "changeListener", "setAddressChangeListener", "(Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressFormChangeListener;)V", "", "getFieldsToValidate", "()Ljava/util/Collection;", "existingAddress", "Lcom/disney/wdpro/service/model/Address;", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressFormChangeListener;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "fieldsToValidate", "Ljava/util/LinkedHashSet;", "Lcom/disney/wdpro/eservices_ui/commons/address/util/AbstractPostalCodeTextWatcher;", "postalCodeTextWatcher", "Lcom/disney/wdpro/eservices_ui/commons/address/util/AbstractPostalCodeTextWatcher;", "Landroid/text/TextWatcher;", "validationTextWatcher", "Landroid/text/TextWatcher;", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressChangeListener;", "addressChangeListener", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressChangeListener;", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfigProvider;", "addressCountryConfigProvider", "Lcom/disney/wdpro/eservices_ui/commons/address/config/AddressCountryConfigProvider;", "", "afterUsAddressError", "Z", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "internationalPhoneNumbersView", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "binding", "Lcom/disney/wdpro/eservices_ui/commons/databinding/AdressViewBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/commons/databinding/AdressViewBinding;", "isFormValid", "()Z", "()Lcom/disney/wdpro/service/model/Address;", "getCountryCode", "()Ljava/lang/String;", "Companion", "AddressFormChangeListener", "AddressChangeListener", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressFormView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n2756#2:575\n1740#2,3:577\n1#3:576\n*S KotlinDebug\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView\n*L\n176#1:575\n68#1:577,3\n176#1:576\n*E\n"})
public class AddressFormView extends LinearLayout {

    @NotNull
    public static final String BILLING_TYPE = "BILLING";
    public static final int MINIMUM_LENGTH_TO_VALIDATE = 3;

    @NotNull
    private AddressChangeListener addressChangeListener;

    @NotNull
    private AddressCountryConfigProvider addressCountryConfigProvider;
    private boolean afterUsAddressError;

    @Nullable
    private k analyticsHelper;

    @NotNull
    private final AdressViewBinding binding;

    @Nullable
    private AddressFormChangeListener changeListener;

    @Nullable
    private Address existingAddress;

    @NotNull
    private LinkedHashSet<AbstractFloatLabelTextField> fieldsToValidate;

    @JvmField
    protected boolean hideAddressLineThreeField;

    @JvmField
    @NotNull
    protected InternationalPhoneNumbersView internationalPhoneNumbersView;

    @Nullable
    private AbstractPostalCodeTextWatcher postalCodeTextWatcher;

    @Nullable
    private TextWatcher validationTextWatcher;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressChangeListener;", "Landroid/text/TextWatcher;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView;)V", "beforeTextChanged", "", "s", "", "start", "", CheckInServiceConstantsKt.PROPERTY_COUNT, "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class AddressChangeListener implements TextWatcher {
        public AddressChangeListener() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkNotNullParameter(s, "s");
            AddressFormView.this.displayErrors();
            AddressFormView.this.notifyChangeListener();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$AddressFormChangeListener;", "", "onAddressChanged", "", "valid", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddressFormChangeListener {
        void onAddressChanged(boolean valid);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddressFormView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void applyAddressCountryConfig(AddressCountryConfig countryConfig) {
        String countryCode;
        clearFilters();
        String string = getContext().getString(R.string.regex_address_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AdressViewBinding adressViewBinding = this.binding;
        FloatLabelTextField floatLabelTextField = adressViewBinding.txtAddressLineFirst;
        floatLabelTextField.addFilter(new ProfileRegexInputFilter(string));
        floatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineOneLimit()));
        FloatLabelTextField floatLabelTextField2 = adressViewBinding.txtAddressLineSecond;
        floatLabelTextField2.addFilter(new ProfileRegexInputFilter(string));
        floatLabelTextField2.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineTwoLimit()));
        FloatLabelTextField floatLabelTextField3 = adressViewBinding.txtAddressLineThird;
        floatLabelTextField3.addFilter(new ProfileRegexInputFilter(string));
        floatLabelTextField3.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineThreeLimit()));
        FloatLabelTextField floatLabelTextField4 = adressViewBinding.txtCity;
        String string2 = floatLabelTextField4.getContext().getString(R.string.regex_city_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        floatLabelTextField4.addFilter(new ProfileRegexInputFilter(string2));
        floatLabelTextField4.addFilter(new InputFilter.LengthFilter(countryConfig.getCityLimit()));
        applyCountryConfigToStateField(countryConfig);
        applyCountryConfigToProvinceField(countryConfig);
        applyCountryConfigToCountyField(countryConfig);
        applyCountryConfigToTerritoryField(countryConfig);
        applyCountryConfigToZipField(countryConfig);
        InternationalPhoneNumbersView internationalPhoneNumbersView = this.internationalPhoneNumbersView;
        FloatLabelTextField mobileNumberField = internationalPhoneNumbersView.getMobileNumberField();
        mobileNumberField.addFilter(new InputFilter.LengthFilter(countryConfig.getPhoneLimit()));
        mobileNumberField.clearValidators();
        Context context = mobileNumberField.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        e mobileNumberCountry = internationalPhoneNumbersView.getMobileNumberCountry();
        if (mobileNumberCountry == null || (countryCode = mobileNumberCountry.a()) == null) {
            countryCode = countryConfig.getCountryCode().getCountryCode();
        }
        mobileNumberField.addValidator(PhoneNumberValidatorFactory.getValidator(context, countryCode));
        AddressFormChangeListener addressFormChangeListener = this.changeListener;
        if (addressFormChangeListener != null) {
            addressFormChangeListener.onAddressChanged(isFormValid());
        }
    }

    private final void applyCountryConfigToCountyField(AddressCountryConfig countryConfig) {
        FloatLabelTextField floatLabelTextField = this.binding.txtCounty;
        String string = floatLabelTextField.getContext().getString(R.string.regex_state_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        floatLabelTextField.addFilter(new ProfileRegexInputFilter(string));
        floatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getStateProvidenceCountyLimit()));
        if (!countryConfig.getIsCountyFieldVisible()) {
            floatLabelTextField.setVisibility(8);
        } else {
            floatLabelTextField.setVisibility(0);
            floatLabelTextField.setIsNotValidShownOnFocus(false);
        }
    }

    private final void applyCountryConfigToProvinceField(AddressCountryConfig countryConfig) {
        this.binding.txtCanadaProvince.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (!countryConfig.getIsProvincePickerFieldVisible()) {
            this.binding.txtCanadaProvince.setVisibility(8);
            this.fieldsToValidate.remove(this.binding.txtCanadaProvince);
            return;
        }
        this.binding.txtCanadaProvince.setVisibility(0);
        this.fieldsToValidate.add(this.binding.txtCanadaProvince);
        final CanadaProvincePickerTextField canadaProvincePickerTextField = this.binding.txtCanadaProvince;
        canadaProvincePickerTextField.getEditText().addTextChangedListener(this.addressChangeListener);
        canadaProvincePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        canadaProvincePickerTextField.setIsNotValidShownOnFocus(true);
        canadaProvincePickerTextField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.commons.address.ui.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                canadaProvincePickerTextField.displayValidationStatus();
            }
        });
        Intrinsics.checkNotNull(canadaProvincePickerTextField);
    }

    private final void applyCountryConfigToStateField(AddressCountryConfig countryConfig) {
        this.binding.txtState.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (countryConfig.getIsStateFieldVisible()) {
            this.binding.txtState.setVisibility(0);
            this.fieldsToValidate.add(this.binding.txtState);
            this.binding.txtState.getEditText().addTextChangedListener(this.addressChangeListener);
        } else {
            this.binding.txtState.setVisibility(8);
            this.fieldsToValidate.remove(this.binding.txtState);
        }
        if (Intrinsics.areEqual(getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode()), Locale.US)) {
            final AbstractFloatLabelTextField abstractFloatLabelTextField = this.binding.txtState;
            abstractFloatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
            abstractFloatLabelTextField.setErrorMessage(GlueTextUtilKt.asEServicesGlueText(abstractFloatLabelTextField.getContext().getString(R.string.us_state_code_validation_error)));
            abstractFloatLabelTextField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.commons.address.ui.a
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddressFormView.applyCountryConfigToStateField$lambda$0$0(abstractFloatLabelTextField, view, z);
                }
            });
        }
        this.binding.txtState.refreshFloatingLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCountryConfigToStateField$lambda$0$0(StatePickerTextField statePickerTextField, View view, boolean z) {
        statePickerTextField.displayValidationStatus();
        statePickerTextField.setIsNotValidShownOnFocus(z);
    }

    private final void applyCountryConfigToTerritoryField(AddressCountryConfig countryConfig) {
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.binding.txtTerritory;
        abstractFloatLabelTextField.addFilter(new com.disney.wdpro.support.input.filter.e());
        abstractFloatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getStateProvidenceCountyLimit()));
        abstractFloatLabelTextField.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (countryConfig.getIsStateOrTerritoryFieldVisible()) {
            abstractFloatLabelTextField.setVisibility(0);
            this.fieldsToValidate.add(abstractFloatLabelTextField);
            abstractFloatLabelTextField.getEditText().addTextChangedListener(this.addressChangeListener);
        } else {
            abstractFloatLabelTextField.setVisibility(8);
            this.fieldsToValidate.remove(abstractFloatLabelTextField);
        }
        if (Intrinsics.areEqual(getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode()), Locale.US)) {
            return;
        }
        abstractFloatLabelTextField.setEmptyAllowed(true);
        abstractFloatLabelTextField.validate();
    }

    private final void applyCountryConfigToZipField(AddressCountryConfig countryConfig) {
        FloatLabelTextField floatLabelTextField = this.binding.txtZip;
        floatLabelTextField.addFilter(new PostalCodeInputFilter());
        floatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getZipCodeLength()));
        floatLabelTextField.clearValidators();
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        floatLabelTextField.getEditText().removeTextChangedListener(this.postalCodeTextWatcher);
        floatLabelTextField.getEditText().removeTextChangedListener(this.validationTextWatcher);
        Locale localeByCountryCode = getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode());
        if (Intrinsics.areEqual(localeByCountryCode, Locale.US)) {
            this.fieldsToValidate.remove(this.binding.txtZip);
            this.fieldsToValidate.add(this.binding.txtZip);
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(R.string.regex_us_ca_postalcode)));
            floatLabelTextField.getEditText().setHint(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.title_zip)));
            floatLabelTextField.setLabel(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.title_zip)));
            floatLabelTextField.setErrorMessage(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.zip_validation_error)));
        } else if (Intrinsics.areEqual(localeByCountryCode, Locale.CANADA)) {
            floatLabelTextField.getEditText().setInputType(1);
            floatLabelTextField.getEditText().setHint(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_req)));
            floatLabelTextField.setLabel(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_req)));
            floatLabelTextField.setErrorMessage(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_validation_error)));
            floatLabelTextField.addFilter(new InputFilter.AllCaps());
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(R.string.regex_ca_postalcode)));
            EditText editText = floatLabelTextField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            this.postalCodeTextWatcher = new CanadaZipCodeFormattingTextWatcher(editText, floatLabelTextField.getResources().getInteger(R.integer.max_postalcode_canada));
            floatLabelTextField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else if (Intrinsics.areEqual(localeByCountryCode, Locale.UK)) {
            floatLabelTextField.getEditText().setInputType(1);
            floatLabelTextField.getEditText().setHint(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_req)));
            floatLabelTextField.setLabel(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_req)));
            floatLabelTextField.setErrorMessage(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_validation_error)));
            floatLabelTextField.addFilter(new InputFilter.AllCaps());
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(R.string.regex_uk_postalcode)));
            EditText editText2 = floatLabelTextField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            this.postalCodeTextWatcher = new UkPostalCodeFormattingTextWatcher(editText2, floatLabelTextField.getResources().getInteger(R.integer.max_postalcode_uk));
            floatLabelTextField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else {
            floatLabelTextField.getEditText().setInputType(1);
            floatLabelTextField.getEditText().setHint(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_req)));
            floatLabelTextField.setLabel(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_req)));
            floatLabelTextField.setErrorMessage(GlueTextUtilKt.asEServicesGlueText(floatLabelTextField.getContext().getString(R.string.postal_code_validation_error)));
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(R.string.regex_worldwide_postalcode)));
            floatLabelTextField.getEditText().addTextChangedListener(this.validationTextWatcher);
        }
        floatLabelTextField.refreshFloatingLabel();
    }

    public static void b(AddressFormView addressFormView, Object obj) {
        if (obj instanceof Country) {
            addressFormView.onCountryChanged(((Country) obj).getCode());
        }
        addressFormView.clearFields();
    }

    private final void clearFields() {
        AdressViewBinding adressViewBinding = this.binding;
        adressViewBinding.txtCounty.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtCanadaProvince.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtAddressLineFirst.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtAddressLineSecond.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtAddressLineThird.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtCity.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtState.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtTerritory.clearWithoutAnnouncingAccessibilityError();
        adressViewBinding.txtZip.clearWithoutAnnouncingAccessibilityError();
        this.internationalPhoneNumbersView.getMobileNumberField().clearWithoutAnnouncingAccessibilityError();
    }

    private final void clearFilters() {
        AdressViewBinding adressViewBinding = this.binding;
        adressViewBinding.txtAddressLineFirst.clearFilters();
        adressViewBinding.txtAddressLineSecond.clearFilters();
        adressViewBinding.txtAddressLineThird.clearFilters();
        adressViewBinding.txtZip.clearFilters();
        adressViewBinding.txtCity.clearFilters();
        adressViewBinding.txtTerritory.clearFilters();
        this.internationalPhoneNumbersView.getMobileNumberField().clearFilters();
        adressViewBinding.txtCounty.clearFilters();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayErrors() {
        if (this.afterUsAddressError) {
            this.afterUsAddressError = false;
            AdressViewBinding adressViewBinding = this.binding;
            adressViewBinding.txtCity.displayValidationStatus();
            adressViewBinding.txtState.displayValidationStatus();
            adressViewBinding.txtZip.displayValidationStatus();
        }
    }

    private final void extracted(AdressViewBinding adressViewBinding, Address address) {
        if (address.getStateOrProvince() != null) {
            Locale locale = Locale.US;
            if (StringsKt.equals(locale.getCountry(), address.getCountry(), true) || StringsKt.equals(locale.getISO3Country(), address.getCountry(), true)) {
                StatePickerTextField statePickerTextField = adressViewBinding.txtState;
                String stateOrProvince = address.getStateOrProvince();
                Intrinsics.checkNotNull(stateOrProvince);
                statePickerTextField.setSelectedStateByCode(stateOrProvince);
            } else if (StringsKt.equals(Locale.CANADA.getCountry(), address.getCountry(), true)) {
                CanadaProvincePickerTextField canadaProvincePickerTextField = adressViewBinding.txtCanadaProvince;
                String stateOrProvince2 = address.getStateOrProvince();
                Intrinsics.checkNotNull(stateOrProvince2);
                canadaProvincePickerTextField.setSelectedProvinceByCode(stateOrProvince2);
            } else if (StringsKt.equals(Locale.UK.getCountry(), address.getCountry(), true)) {
                FloatLabelTextField floatLabelTextField = adressViewBinding.txtCounty;
                String stateOrProvince3 = address.getStateOrProvince();
                if (stateOrProvince3 == null) {
                    stateOrProvince3 = "";
                }
                floatLabelTextField.setText(stateOrProvince3);
            } else {
                adressViewBinding.txtTerritory.setText(address.getStateOrProvince());
            }
        }
        CountryPickerTextField countryPickerTextField = adressViewBinding.txtCountry;
        String country = address.getCountry();
        Intrinsics.checkNotNull(country);
        countryPickerTextField.setSelectedCountryByCode(country);
        String country2 = address.getCountry();
        Intrinsics.checkNotNull(country2);
        onCountryChanged(country2);
    }

    private final Address getCurrentAddressInput(String type) {
        Country country = (Country) this.binding.txtCountry.getSelectedEntry();
        if (country == null) {
            return null;
        }
        String code = country.getCode();
        Address.AddressBuilder addressBuilder = new Address.AddressBuilder();
        Address address = this.existingAddress;
        addressBuilder.setAddressId(address != null ? address.getId() : null);
        addressBuilder.setPostalCode(this.binding.txtZip.getText());
        String text = this.binding.txtAddressLineFirst.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        addressBuilder.setLine1(StringsKt.trim(text).toString());
        String text2 = this.binding.txtAddressLineSecond.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        addressBuilder.setLine2(StringsKt.trim(text2).toString());
        String text3 = this.binding.txtAddressLineThird.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        addressBuilder.setLine3(StringsKt.trim(text3).toString());
        addressBuilder.setType(type);
        addressBuilder.setCountry(code);
        String text4 = this.binding.txtCity.getText();
        Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
        addressBuilder.setCity(StringsKt.trim(text4).toString());
        if (StringsKt.equals(Locale.US.getCountry(), code, true)) {
            State state = (State) this.binding.txtState.getSelectedEntry();
            addressBuilder.setStateOrProvince(state != null ? state.getCode() : null);
        } else if (StringsKt.equals(Locale.CANADA.getCountry(), code, true)) {
            com.disney.wdpro.profile_ui.model.State state2 = (com.disney.wdpro.profile_ui.model.State) this.binding.txtCanadaProvince.getSelectedEntry();
            addressBuilder.setStateOrProvince(state2 != null ? state2.getCode() : null);
        } else if (StringsKt.equals(Locale.UK.getCountry(), code, true)) {
            String text5 = this.binding.txtCounty.getText();
            Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
            addressBuilder.setStateOrProvince(StringsKt.trim(text5).toString());
        } else {
            String text6 = this.binding.txtTerritory.getText();
            Intrinsics.checkNotNullExpressionValue(text6, "getText(...)");
            addressBuilder.setStateOrProvince(StringsKt.trim(text6).toString());
        }
        return addressBuilder.build();
    }

    private final Locale getLocaleByCountryCode(String countryCode) {
        Locale locale = Locale.US;
        if (StringsKt.equals(locale.getCountry(), countryCode, true)) {
            return locale;
        }
        Locale locale2 = Locale.CANADA;
        if (StringsKt.equals(locale2.getCountry(), countryCode, true)) {
            return locale2;
        }
        Locale locale3 = Locale.UK;
        if (StringsKt.equals(locale3.getCountry(), countryCode, true) || StringsKt.equals(Constants.ISO_CODE_UK, countryCode, true)) {
            return locale3;
        }
        return null;
    }

    private final boolean isFormValid() {
        LinkedHashSet<AbstractFloatLabelTextField> linkedHashSet = this.fieldsToValidate;
        if (linkedHashSet != null && linkedHashSet.isEmpty()) {
            return true;
        }
        Iterator<T> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (!((AbstractFloatLabelTextField) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyChangeListener() {
        AddressFormChangeListener addressFormChangeListener = this.changeListener;
        if (addressFormChangeListener != null) {
            addressFormChangeListener.onAddressChanged(isFormValid());
        }
    }

    private final void setFloatLabelTextFieldStyle(AbstractFloatLabelTextField floatLabelTextField) {
        floatLabelTextField.setEditTextStyle(R.style.TWDCFont_Light_B2_D);
        floatLabelTextField.setLabelStyle(R.style.TWDCFont_Light_C2_L);
    }

    @Nullable
    public final Address getAddress() {
        return getAddress(BILLING_TYPE);
    }

    @Nullable
    public final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    protected final AdressViewBinding getBinding() {
        return this.binding;
    }

    @Nullable
    public String getCountryCode() {
        Country country = (Country) this.binding.txtCountry.getSelectedEntry();
        if (country != null) {
            return country.getCode();
        }
        return null;
    }

    @NotNull
    public final Collection<AbstractFloatLabelTextField> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    public final void hideAddressLineThreeField() {
        this.hideAddressLineThreeField = true;
    }

    protected void onCountryChanged(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        applyAddressCountryConfig(this.addressCountryConfigProvider.getCountryConfigByCode(countryCode));
    }

    public void populateWithExistingAddress(@NotNull Address address, @Nullable String countryCode) {
        Intrinsics.checkNotNullParameter(address, "address");
        AdressViewBinding adressViewBinding = this.binding;
        this.existingAddress = address;
        if (address.getCountry() != null) {
            extracted(adressViewBinding, address);
        } else if (!TextUtils.isEmpty(countryCode)) {
            CountryPickerTextField countryPickerTextField = adressViewBinding.txtCountry;
            Intrinsics.checkNotNull(countryCode);
            countryPickerTextField.setSelectedCountryByCode(countryCode);
            onCountryChanged(countryCode);
        }
        FloatLabelTextField floatLabelTextField = adressViewBinding.txtAddressLineFirst;
        String line1 = address.getLine1();
        if (line1 == null) {
            line1 = "";
        }
        floatLabelTextField.setText(line1);
        FloatLabelTextField floatLabelTextField2 = adressViewBinding.txtAddressLineSecond;
        String line2 = address.getLine2();
        if (line2 == null) {
            line2 = "";
        }
        floatLabelTextField2.setText(line2);
        FloatLabelTextField floatLabelTextField3 = adressViewBinding.txtAddressLineThird;
        String line3 = address.getLine3();
        if (line3 == null) {
            line3 = "";
        }
        floatLabelTextField3.setText(line3);
        FloatLabelTextField floatLabelTextField4 = adressViewBinding.txtZip;
        String postalCode = address.getPostalCode();
        if (postalCode == null) {
            postalCode = "";
        }
        floatLabelTextField4.setText(postalCode);
        FloatLabelTextField floatLabelTextField5 = adressViewBinding.txtCity;
        String city = address.getCity();
        floatLabelTextField5.setText(city != null ? city : "");
    }

    public final void setAddressChangeListener(@NotNull AddressFormChangeListener changeListener) {
        Intrinsics.checkNotNullParameter(changeListener, "changeListener");
        this.changeListener = changeListener;
    }

    public final void setAnalyticsHelper(@Nullable k kVar) {
        this.analyticsHelper = kVar;
    }

    public final void setCountryField(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.binding.txtCountry.setSelectedCountryByCode(countryCode);
        onCountryChanged(countryCode);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddressFormView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Address getAddress(@Nullable String type) {
        if (isFormValid()) {
            return getCurrentAddressInput(type);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AddressFormView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        AdressViewBinding adressViewBindingInflate = AdressViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(adressViewBindingInflate, "inflate(...)");
        this.binding = adressViewBindingInflate;
        setOrientation(1);
        this.addressChangeListener = new AddressChangeListener();
        CountryPickerTextField countryPickerTextField = adressViewBindingInflate.txtCountry;
        countryPickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        countryPickerTextField.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.eservices_ui.commons.address.ui.c
            public final void onSelectionChanged(Object obj) {
                AddressFormView.b(this.a, obj);
            }
        });
        Intrinsics.checkNotNull(countryPickerTextField);
        setFloatLabelTextFieldStyle(countryPickerTextField);
        FloatLabelTextField floatLabelTextField = adressViewBindingInflate.txtAddressLineFirst;
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        floatLabelTextField.addValidator(new d(context.getString(R.string.regex_empty_or_at_least_one_letter)));
        floatLabelTextField.getEditText().setInputType(8193);
        Intrinsics.checkNotNull(floatLabelTextField);
        setFloatLabelTextFieldStyle(floatLabelTextField);
        FloatLabelTextField floatLabelTextField2 = adressViewBindingInflate.txtAddressLineSecond;
        floatLabelTextField2.addValidator(new d(context.getString(R.string.regex_empty_or_at_least_one_letter)));
        Intrinsics.checkNotNull(floatLabelTextField2);
        setFloatLabelTextFieldStyle(floatLabelTextField2);
        FloatLabelTextField floatLabelTextField3 = adressViewBindingInflate.txtAddressLineThird;
        Intrinsics.checkNotNull(floatLabelTextField3);
        setFloatLabelTextFieldStyle(floatLabelTextField3);
        FloatLabelTextField floatLabelTextField4 = adressViewBindingInflate.txtCity;
        floatLabelTextField4.addValidator(new com.disney.wdpro.support.input.validation.b());
        d dVar = new d(context.getString(R.string.regex_city_min_char));
        dVar.setErrorMessage(GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.reg_city_name_min_char)));
        floatLabelTextField4.addValidator(dVar);
        Intrinsics.checkNotNull(floatLabelTextField4);
        setFloatLabelTextFieldStyle(floatLabelTextField4);
        StatePickerTextField statePickerTextField = adressViewBindingInflate.txtState;
        statePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        statePickerTextField.setEditTextStyle(R.style.TWDCFont_Light_B2_D);
        statePickerTextField.setLabelStyle(R.style.TWDCFont_Light_C2_L);
        CanadaProvincePickerTextField canadaProvincePickerTextField = adressViewBindingInflate.txtCanadaProvince;
        canadaProvincePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        Intrinsics.checkNotNull(canadaProvincePickerTextField);
        setFloatLabelTextFieldStyle(canadaProvincePickerTextField);
        FloatLabelTextField floatLabelTextField5 = adressViewBindingInflate.txtCounty;
        Intrinsics.checkNotNull(floatLabelTextField5);
        setFloatLabelTextFieldStyle(floatLabelTextField5);
        FloatLabelTextField floatLabelTextField6 = adressViewBindingInflate.txtTerritory;
        Intrinsics.checkNotNull(floatLabelTextField6);
        setFloatLabelTextFieldStyle(floatLabelTextField6);
        FloatLabelTextField floatLabelTextField7 = adressViewBindingInflate.txtZip;
        floatLabelTextField7.getEditText().setInputType(3);
        floatLabelTextField7.getEditText().setFilters(new InputFilter[]{new PostalCodeInputFilter()});
        Intrinsics.checkNotNull(floatLabelTextField7);
        setFloatLabelTextFieldStyle(floatLabelTextField7);
        InternationalPhoneNumbersView internationalPhoneNumbersView = adressViewBindingInflate.internationalFormView;
        Intrinsics.checkNotNullExpressionValue(internationalPhoneNumbersView, "internationalFormView");
        internationalPhoneNumbersView.g(false);
        internationalPhoneNumbersView.f(false);
        internationalPhoneNumbersView.h(false);
        Resources resources = internationalPhoneNumbersView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        internationalPhoneNumbersView.e(PhoneUtils.getCountriesWithDialCodes(resources), context.getString(R.string.country_code));
        internationalPhoneNumbersView.a(this.addressChangeListener);
        this.internationalPhoneNumbersView = internationalPhoneNumbersView;
        this.validationTextWatcher = new TextWatcher() { // from class: com.disney.wdpro.eservices_ui.commons.address.ui.AddressFormView.12
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
                AddressFormView.this.getBinding().txtZip.setIsNotValidShownOnFocus(false);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
                AddressFormView.this.getBinding().txtZip.setIsNotValidShownOnFocus(count >= 3);
            }
        };
        AbstractFloatLabelTextField abstractFloatLabelTextField = adressViewBindingInflate.txtCountry;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField, "txtCountry");
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = adressViewBindingInflate.txtAddressLineFirst;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField2, "txtAddressLineFirst");
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = adressViewBindingInflate.txtAddressLineSecond;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField3, "txtAddressLineSecond");
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = adressViewBindingInflate.txtAddressLineThird;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField4, "txtAddressLineThird");
        AbstractFloatLabelTextField abstractFloatLabelTextField5 = adressViewBindingInflate.txtCity;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField5, "txtCity");
        AbstractFloatLabelTextField abstractFloatLabelTextField6 = adressViewBindingInflate.txtZip;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField6, "txtZip");
        AbstractFloatLabelTextField abstractFloatLabelTextField7 = adressViewBindingInflate.txtState;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField7, "txtState");
        LinkedHashSet<AbstractFloatLabelTextField> linkedHashSetLinkedSetOf = SetsKt.linkedSetOf(new AbstractFloatLabelTextField[]{abstractFloatLabelTextField, abstractFloatLabelTextField2, abstractFloatLabelTextField3, abstractFloatLabelTextField4, abstractFloatLabelTextField5, abstractFloatLabelTextField6, abstractFloatLabelTextField7});
        Iterator<T> it = linkedHashSetLinkedSetOf.iterator();
        while (it.hasNext()) {
            ((AbstractFloatLabelTextField) it.next()).getEditText().addTextChangedListener(this.addressChangeListener);
        }
        this.fieldsToValidate = linkedHashSetLinkedSetOf;
        this.addressCountryConfigProvider = new DefaultAddressCountryConfigProvider();
    }

    public /* synthetic */ AddressFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
