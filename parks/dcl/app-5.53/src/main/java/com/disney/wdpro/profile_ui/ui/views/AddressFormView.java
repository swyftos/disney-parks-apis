package com.disney.wdpro.profile_ui.ui.views;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$integer;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.R$style;
import com.disney.wdpro.profile_ui.model.Country;
import com.disney.wdpro.profile_ui.model.State;
import com.disney.wdpro.profile_ui.model.address_form.AddressCountryConfig;
import com.disney.wdpro.profile_ui.model.address_form.AddressCountryConfigProvider;
import com.disney.wdpro.profile_ui.model.address_form.DefaultAddressCountryConfigProvider;
import com.disney.wdpro.profile_ui.ui.input.CanadaProvincePickerTextField;
import com.disney.wdpro.profile_ui.ui.input.CountryPickerTextField;
import com.disney.wdpro.profile_ui.ui.input.StatePickerTextField;
import com.disney.wdpro.profile_ui.ui.input.filter.ProfileRegexInputFilter;
import com.disney.wdpro.profile_ui.ui.validation.PhoneNumberValidatorFactory;
import com.disney.wdpro.profile_ui.ui.validation.PostalCodeInputFilter;
import com.disney.wdpro.profile_ui.utils.AbstractPostalCodeTextWatcher;
import com.disney.wdpro.profile_ui.utils.CanadaZipCodeFormattingTextWatcher;
import com.disney.wdpro.profile_ui.utils.PhoneUtils;
import com.disney.wdpro.profile_ui.utils.UkPostalCodeFormattingTextWatcher;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import com.disney.wdpro.support.input.filter.SpecialCharacterInputFilter;
import com.disney.wdpro.support.input.validation.EmptyValidator;
import com.disney.wdpro.support.input.validation.RegExpValidator;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import com.google.common.base.Strings;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddressFormView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 ~2\u00020\u0001:\u0004\u007f\u0080\u0001~B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b(\u0010'J\u0015\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b.\u0010#J\u0017\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b3\u0010#J\u0017\u00106\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0006¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0006¢\u0006\u0004\b;\u0010:J\u0015\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0006¢\u0006\u0004\b<\u0010:J\u0015\u0010=\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0006¢\u0006\u0004\b=\u0010:J\u001b\u0010@\u001a\u00020\n2\f\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001c0B¢\u0006\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR&\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\u001c0Gj\b\u0012\u0004\u0012\u00020\u001c`H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010R\u001a\u00060QR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0016\u0010\\\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010]\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b]\u0010ZR\u0016\u0010^\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0016\u0010`\u001a\u00020_8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bh\u0010ZR\u0016\u0010i\u001a\u00020X8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bi\u0010ZR\u0016\u0010k\u001a\u00020j8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bk\u0010lR$\u0010n\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0011\u0010t\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0011\u0010x\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0013\u0010z\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b&\u0010yR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010wR\u0011\u0010}\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b|\u0010w¨\u0006\u0081\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "clearFields", "()V", "", "countryCode", "Ljava/util/Locale;", "getLocaleByCountryCode", "(Ljava/lang/String;)Ljava/util/Locale;", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "countryConfig", "applyAddressCountryConfig", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;)V", "applyCountryConfigToStateField", "applyCountryConfigToProvinceField", "applyCountryConfigToCountyField", "applyCountryConfigToTerritoryField", "applyCountryConfigToZipField", "clearFilters", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "floatLabelTextField", "setFloatLabelTextFieldStyle", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "notifyChangeListener", "displayErrors", "onCountryChanged", "(Ljava/lang/String;)V", "type", "Lcom/disney/wdpro/service/model/Address;", "getAddress", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Address;", "getCurrentAddressInput", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;", "addressCountryConfigProvider", "setAddressCountryConfigProvider", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;)V", "billingPhone", "setBillingPhone", "Lcom/disney/wdpro/service/model/Phone;", "phone", "setMobilePhone", "(Lcom/disney/wdpro/service/model/Phone;)V", "setCountryField", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;", "changeListener", "setAddressChangeListener", "(Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;)V", "length", "setAddressOneMaxLength", "(I)V", "setAddressTwoMaxLength", "setAddressThreeMaxLength", "setAddressesMaxLength", "Lcom/disney/wdpro/support/input/PickerTextField$OnSelectionChangeListener;", "listener", "setStateChangeListener", "(Lcom/disney/wdpro/support/input/PickerTextField$OnSelectionChangeListener;)V", "", "getFieldsToValidate", "()Ljava/util/Collection;", "existingAddress", "Lcom/disney/wdpro/service/model/Address;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "fieldsToValidate", "Ljava/util/LinkedHashSet;", "Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "postalCodeTextWatcher", "Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "Landroid/text/TextWatcher;", "validationTextWatcher", "Landroid/text/TextWatcher;", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressChangeListener;", "addressChangeListener", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressChangeListener;", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;", "", "afterUsAddressError", "Z", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "addressLineOneField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "addressLineTwoField", "addressLineThreeField", "cityField", "zipField", "Lcom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField;", "addressCountryPickerField", "Lcom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField;", "Lcom/disney/wdpro/profile_ui/ui/input/StatePickerTextField;", "statePickerField", "Lcom/disney/wdpro/profile_ui/ui/input/StatePickerTextField;", "Lcom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField;", "provincePickerField", "Lcom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField;", "countyField", "stateOrTerritoryField", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "internationalPhoneNumbersView", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "isFormValid", "()Z", "getContentDescriptionForErrorMessages", "()Ljava/lang/String;", "contentDescriptionForErrorMessages", "()Lcom/disney/wdpro/service/model/Address;", "address", "getCountryCode", "getPhoneCountryCode", "phoneCountryCode", "Companion", "AddressChangeListener", "AddressFormChangeListener", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAddressFormView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/profile_ui/ui/views/AddressFormView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,753:1\n2634#2:754\n1726#2,3:756\n1855#2,2:759\n1#3:755\n*S KotlinDebug\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/profile_ui/ui/views/AddressFormView\n*L\n189#1:754\n430#1:756,3\n438#1:759,2\n189#1:755\n*E\n"})
public class AddressFormView extends LinearLayout {
    private AddressChangeListener addressChangeListener;
    private AddressCountryConfigProvider addressCountryConfigProvider;

    @JvmField
    protected CountryPickerTextField addressCountryPickerField;

    @JvmField
    protected FloatLabelTextField addressLineOneField;

    @JvmField
    protected FloatLabelTextField addressLineThreeField;

    @JvmField
    protected FloatLabelTextField addressLineTwoField;
    private boolean afterUsAddressError;
    private AnalyticsHelper analyticsHelper;

    @JvmField
    protected FloatLabelTextField cityField;

    @JvmField
    protected FloatLabelTextField countyField;
    private Address existingAddress;
    private LinkedHashSet<AbstractFloatLabelTextField> fieldsToValidate;

    @JvmField
    protected InternationalPhoneNumbersView internationalPhoneNumbersView;
    private AbstractPostalCodeTextWatcher postalCodeTextWatcher;

    @JvmField
    protected CanadaProvincePickerTextField provincePickerField;

    @JvmField
    protected FloatLabelTextField stateOrTerritoryField;

    @JvmField
    protected StatePickerTextField statePickerField;
    private TextWatcher validationTextWatcher;

    @JvmField
    protected FloatLabelTextField zipField;

    /* JADX INFO: compiled from: AddressFormView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface AddressFormChangeListener {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyChangeListener() {
    }

    public final void setAddressChangeListener(AddressFormChangeListener changeListener) {
    }

    public /* synthetic */ AddressFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R$layout.form_address, (ViewGroup) this, true);
        this.addressChangeListener = new AddressChangeListener();
        View viewFindViewById = findViewById(R$id.txt_country);
        CountryPickerTextField countryPickerTextField = (CountryPickerTextField) viewFindViewById;
        countryPickerTextField.addValidator(new EmptyValidator());
        countryPickerTextField.addOnEntryChangeListener(new PickerTextField.OnSelectionChangeListener() { // from class: com.disney.wdpro.profile_ui.ui.views.AddressFormView$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.support.input.PickerTextField.OnSelectionChangeListener
            public final void onSelectionChanged(Object obj) {
                AddressFormView.m1159$r8$lambda$9wN11F2tgcriqKvMqWKltyJPD0(this.f$0, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(countryPickerTextField, "this");
        setFloatLabelTextFieldStyle(countryPickerTextField);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById<CountryPick…ieldStyle(this)\n        }");
        this.addressCountryPickerField = countryPickerTextField;
        View viewFindViewById2 = findViewById(R$id.txt_address_line_first);
        FloatLabelTextField floatLabelTextField = (FloatLabelTextField) viewFindViewById2;
        floatLabelTextField.addValidator(new EmptyValidator());
        floatLabelTextField.addValidator(new RegExpValidator(context.getString(R$string.regex_empty_or_at_least_one_letter)));
        floatLabelTextField.getEditText().setInputType(8193);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.addressLineOneField = floatLabelTextField;
        View viewFindViewById3 = findViewById(R$id.txt_address_line_second);
        FloatLabelTextField floatLabelTextField2 = (FloatLabelTextField) viewFindViewById3;
        floatLabelTextField2.addValidator(new RegExpValidator(context.getString(R$string.regex_empty_or_at_least_one_letter)));
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField2, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.addressLineTwoField = floatLabelTextField2;
        View viewFindViewById4 = findViewById(R$id.txt_address_line_third);
        FloatLabelTextField floatLabelTextField3 = (FloatLabelTextField) viewFindViewById4;
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField3, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.addressLineThreeField = floatLabelTextField3;
        View viewFindViewById5 = findViewById(R$id.txt_city);
        FloatLabelTextField floatLabelTextField4 = (FloatLabelTextField) viewFindViewById5;
        floatLabelTextField4.addValidator(new EmptyValidator());
        RegExpValidator regExpValidator = new RegExpValidator(context.getString(R$string.regex_city_min_char));
        regExpValidator.setErrorMessage(context.getString(R$string.reg_city_name_min_char));
        floatLabelTextField4.addValidator(regExpValidator);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField4, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.cityField = floatLabelTextField4;
        View viewFindViewById6 = findViewById(R$id.txt_state);
        StatePickerTextField statePickerTextField = (StatePickerTextField) viewFindViewById6;
        statePickerTextField.addValidator(new EmptyValidator());
        statePickerTextField.setEditTextStyle(R$style.TWDCFont_Light_B2_D);
        statePickerTextField.setLabelStyle(R$style.TWDCFont_Light_C2_L);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById<StatePicker…ont_Light_C2_L)\n        }");
        this.statePickerField = statePickerTextField;
        View viewFindViewById7 = findViewById(R$id.txt_canada_province);
        CanadaProvincePickerTextField canadaProvincePickerTextField = (CanadaProvincePickerTextField) viewFindViewById7;
        canadaProvincePickerTextField.addValidator(new EmptyValidator());
        Intrinsics.checkNotNullExpressionValue(canadaProvincePickerTextField, "this");
        setFloatLabelTextFieldStyle(canadaProvincePickerTextField);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById<CanadaProvi…ieldStyle(this)\n        }");
        this.provincePickerField = canadaProvincePickerTextField;
        View viewFindViewById8 = findViewById(R$id.txt_county);
        FloatLabelTextField floatLabelTextField5 = (FloatLabelTextField) viewFindViewById8;
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField5, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.countyField = floatLabelTextField5;
        View viewFindViewById9 = findViewById(R$id.txt_territory);
        FloatLabelTextField floatLabelTextField6 = (FloatLabelTextField) viewFindViewById9;
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField6, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.stateOrTerritoryField = floatLabelTextField6;
        View viewFindViewById10 = findViewById(R$id.txt_zip);
        FloatLabelTextField floatLabelTextField7 = (FloatLabelTextField) viewFindViewById10;
        floatLabelTextField7.getEditText().setInputType(3);
        floatLabelTextField7.getEditText().setFilters(new InputFilter[]{new PostalCodeInputFilter()});
        Intrinsics.checkNotNullExpressionValue(floatLabelTextField7, "this");
        setFloatLabelTextFieldStyle(floatLabelTextField7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById<FloatLabelT…ieldStyle(this)\n        }");
        this.zipField = floatLabelTextField7;
        View viewFindViewById11 = findViewById(R$id.international_form_view);
        InternationalPhoneNumbersView internationalPhoneNumbersView = (InternationalPhoneNumbersView) viewFindViewById11;
        internationalPhoneNumbersView.showMobileNumber(false);
        internationalPhoneNumbersView.showHomeNumber(false);
        internationalPhoneNumbersView.showTitle(false);
        Resources resources = internationalPhoneNumbersView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        internationalPhoneNumbersView.setMobileNumbersList(PhoneUtils.getCountriesWithDialCodes(resources), context.getString(R$string.country_code));
        internationalPhoneNumbersView.addTextChangedListenerToMobileNumber(this.addressChangeListener);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById<Internation…stener)\n                }");
        this.internationalPhoneNumbersView = internationalPhoneNumbersView;
        this.validationTextWatcher = new TextWatcher() { // from class: com.disney.wdpro.profile_ui.ui.views.AddressFormView.12
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                AddressFormView.this.zipField.setIsNotValidShownOnFocus(false);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                AddressFormView.this.zipField.setIsNotValidShownOnFocus(count >= 3);
            }
        };
        LinkedHashSet<AbstractFloatLabelTextField> linkedHashSetLinkedSetOf = SetsKt.linkedSetOf(new AbstractFloatLabelTextField[]{this.addressCountryPickerField, this.addressLineOneField, this.addressLineTwoField, this.addressLineThreeField, this.cityField, this.zipField, this.statePickerField});
        Iterator<T> it = linkedHashSetLinkedSetOf.iterator();
        while (it.hasNext()) {
            ((AbstractFloatLabelTextField) it.next()).getEditText().addTextChangedListener(this.addressChangeListener);
        }
        this.fieldsToValidate = linkedHashSetLinkedSetOf;
        this.addressCountryConfigProvider = new DefaultAddressCountryConfigProvider();
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    /* JADX INFO: renamed from: $r8$lambda$9wN11F2tgcriqKvMqW-KltyJPD0, reason: not valid java name */
    public static void m1159$r8$lambda$9wN11F2tgcriqKvMqWKltyJPD0(AddressFormView addressFormView, Object obj) {
        Intrinsics.checkNotNullParameter(addressFormView, "this$0");
        if (obj instanceof Country) {
            addressFormView.onCountryChanged(((Country) obj).getCode());
        }
        addressFormView.clearFields();
    }

    private final void clearFields() {
        this.countyField.clearWithoutAnnouncingAccessibilityError();
        this.provincePickerField.clearWithoutAnnouncingAccessibilityError();
        this.addressLineOneField.clearWithoutAnnouncingAccessibilityError();
        this.addressLineTwoField.clearWithoutAnnouncingAccessibilityError();
        this.addressLineThreeField.clearWithoutAnnouncingAccessibilityError();
        this.cityField.clearWithoutAnnouncingAccessibilityError();
        this.statePickerField.clearWithoutAnnouncingAccessibilityError();
        this.stateOrTerritoryField.clearWithoutAnnouncingAccessibilityError();
        this.zipField.clearWithoutAnnouncingAccessibilityError();
        this.internationalPhoneNumbersView.getMobileNumberField().clearWithoutAnnouncingAccessibilityError();
    }

    protected void onCountryChanged(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        applyAddressCountryConfig(this.addressCountryConfigProvider.getCountryConfigByCode(countryCode));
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
        if (StringsKt.equals(locale3.getCountry(), countryCode, true) || StringsKt.equals("UK", countryCode, true)) {
            return locale3;
        }
        return null;
    }

    private final void applyAddressCountryConfig(AddressCountryConfig countryConfig) {
        clearFilters();
        String string = getContext().getString(R$string.regex_address_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…egex_address_valid_chars)");
        this.addressLineOneField.addFilter(new ProfileRegexInputFilter(string));
        this.addressLineOneField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineOneLimit()));
        this.addressLineTwoField.addFilter(new ProfileRegexInputFilter(string));
        this.addressLineTwoField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineTwoLimit()));
        this.addressLineThreeField.addFilter(new ProfileRegexInputFilter(string));
        this.addressLineThreeField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineThreeLimit()));
        FloatLabelTextField floatLabelTextField = this.cityField;
        String string2 = getContext().getString(R$string.regex_city_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.string.regex_city_valid_chars)");
        floatLabelTextField.addFilter(new ProfileRegexInputFilter(string2));
        this.cityField.addFilter(new InputFilter.LengthFilter(countryConfig.getCityLimit()));
        applyCountryConfigToStateField(countryConfig);
        applyCountryConfigToProvinceField(countryConfig);
        applyCountryConfigToCountyField(countryConfig);
        applyCountryConfigToTerritoryField(countryConfig);
        applyCountryConfigToZipField(countryConfig);
        InternationalPhoneNumbersView internationalPhoneNumbersView = this.internationalPhoneNumbersView;
        internationalPhoneNumbersView.getMobileNumberField().addFilter(new InputFilter.LengthFilter(countryConfig.getPhoneLimit()));
        internationalPhoneNumbersView.getMobileNumberField().clearValidators();
        FloatLabelTextField mobileNumberField = internationalPhoneNumbersView.getMobileNumberField();
        Context context = internationalPhoneNumbersView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        UICountry mobileNumberCountry = internationalPhoneNumbersView.getMobileNumberCountry();
        String code = mobileNumberCountry != null ? mobileNumberCountry.getCode() : null;
        if (code == null) {
            code = countryConfig.getCountryCode().getCountryCode();
        } else {
            Intrinsics.checkNotNullExpressionValue(code, "mobileNumberCountry?.cod…ig.countryCode.toString()");
        }
        mobileNumberField.addValidator(PhoneNumberValidatorFactory.getValidator(context, code));
    }

    private final void applyCountryConfigToStateField(AddressCountryConfig countryConfig) {
        this.statePickerField.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (countryConfig.getIsStateFieldVisible()) {
            this.statePickerField.setVisibility(0);
            this.fieldsToValidate.add(this.statePickerField);
            this.statePickerField.getEditText().addTextChangedListener(this.addressChangeListener);
        } else {
            this.statePickerField.setVisibility(8);
            this.fieldsToValidate.remove(this.statePickerField);
        }
        if (Intrinsics.areEqual(getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode()), Locale.US)) {
            this.statePickerField.addValidator(new EmptyValidator());
            this.statePickerField.setErrorMessage(getContext().getString(R$string.us_state_code_validation_error));
            this.statePickerField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.profile_ui.ui.views.AddressFormView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddressFormView.applyCountryConfigToStateField$lambda$15(this.f$0, view, z);
                }
            });
        }
        this.statePickerField.refreshFloatingLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCountryConfigToStateField$lambda$15(AddressFormView addressFormView, View view, boolean z) {
        Intrinsics.checkNotNullParameter(addressFormView, "this$0");
        addressFormView.statePickerField.displayValidationStatus();
        addressFormView.statePickerField.setIsNotValidShownOnFocus(z);
    }

    private final void applyCountryConfigToProvinceField(AddressCountryConfig countryConfig) {
        this.provincePickerField.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (countryConfig.getIsProvincePickerFieldVisible()) {
            this.provincePickerField.setVisibility(0);
            this.fieldsToValidate.add(this.provincePickerField);
            this.provincePickerField.getEditText().addTextChangedListener(this.addressChangeListener);
            this.provincePickerField.addValidator(new EmptyValidator());
            this.provincePickerField.setIsNotValidShownOnFocus(true);
            this.provincePickerField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.profile_ui.ui.views.AddressFormView$$ExternalSyntheticLambda2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddressFormView.applyCountryConfigToProvinceField$lambda$16(this.f$0, view, z);
                }
            });
            return;
        }
        this.provincePickerField.setVisibility(8);
        this.fieldsToValidate.remove(this.provincePickerField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCountryConfigToProvinceField$lambda$16(AddressFormView addressFormView, View view, boolean z) {
        Intrinsics.checkNotNullParameter(addressFormView, "this$0");
        addressFormView.provincePickerField.displayValidationStatus();
    }

    private final void applyCountryConfigToCountyField(AddressCountryConfig countryConfig) {
        FloatLabelTextField floatLabelTextField = this.countyField;
        String string = getContext().getString(R$string.regex_state_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri….regex_state_valid_chars)");
        floatLabelTextField.addFilter(new ProfileRegexInputFilter(string));
        this.countyField.addFilter(new InputFilter.LengthFilter(countryConfig.getStateProvidenceCountyLimit()));
        if (countryConfig.getIsCountyFieldVisible()) {
            this.countyField.setVisibility(0);
            this.countyField.setIsNotValidShownOnFocus(false);
        } else {
            this.countyField.setVisibility(8);
        }
    }

    private final void applyCountryConfigToTerritoryField(AddressCountryConfig countryConfig) {
        this.stateOrTerritoryField.addFilter(new SpecialCharacterInputFilter());
        this.stateOrTerritoryField.addFilter(new InputFilter.LengthFilter(countryConfig.getStateProvidenceCountyLimit()));
        this.stateOrTerritoryField.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (countryConfig.getIsStateOrTerritoryFieldVisible()) {
            this.stateOrTerritoryField.setVisibility(0);
            this.fieldsToValidate.add(this.stateOrTerritoryField);
            this.stateOrTerritoryField.getEditText().addTextChangedListener(this.addressChangeListener);
        } else {
            this.stateOrTerritoryField.setVisibility(8);
            this.fieldsToValidate.remove(this.stateOrTerritoryField);
        }
        if (Intrinsics.areEqual(getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode()), Locale.US)) {
            return;
        }
        this.stateOrTerritoryField.setEmptyAllowed(true);
        this.stateOrTerritoryField.validate();
    }

    private final void applyCountryConfigToZipField(AddressCountryConfig countryConfig) {
        this.zipField.addFilter(new PostalCodeInputFilter());
        this.zipField.addFilter(new InputFilter.LengthFilter(countryConfig.getZipCodeLength()));
        this.zipField.clearValidators();
        this.zipField.addValidator(new EmptyValidator());
        this.zipField.getEditText().removeTextChangedListener(this.postalCodeTextWatcher);
        this.zipField.getEditText().removeTextChangedListener(this.validationTextWatcher);
        Locale localeByCountryCode = getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode());
        if (Intrinsics.areEqual(localeByCountryCode, Locale.US)) {
            this.fieldsToValidate.remove(this.zipField);
            this.fieldsToValidate.add(this.zipField);
            this.zipField.addValidator(new RegExpValidator(getResources().getString(R$string.regex_us_ca_postalcode)));
            this.zipField.getEditText().setHint(getContext().getString(R$string.title_zip));
            this.zipField.setLabel(getContext().getString(R$string.title_zip));
            this.zipField.setErrorMessage(getContext().getString(R$string.zip_validation_error));
        } else if (Intrinsics.areEqual(localeByCountryCode, Locale.CANADA)) {
            this.zipField.getEditText().setInputType(1);
            this.zipField.getEditText().setHint(getContext().getString(R$string.postal_code_req));
            this.zipField.setLabel(getContext().getString(R$string.postal_code_req));
            this.zipField.setErrorMessage(getContext().getString(R$string.postal_code_validation_error));
            this.zipField.addFilter(new InputFilter.AllCaps());
            this.zipField.addValidator(new RegExpValidator(getResources().getString(R$string.regex_ca_postalcode)));
            EditText editText = this.zipField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "zipField.editText");
            this.postalCodeTextWatcher = new CanadaZipCodeFormattingTextWatcher(editText, getResources().getInteger(R$integer.max_postalcode_canada));
            this.zipField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else if (Intrinsics.areEqual(localeByCountryCode, Locale.UK)) {
            this.zipField.getEditText().setInputType(1);
            this.zipField.getEditText().setHint(getContext().getString(R$string.postal_code_req));
            this.zipField.setLabel(getContext().getString(R$string.postal_code_req));
            this.zipField.setErrorMessage(getContext().getString(R$string.postal_code_validation_error));
            this.zipField.addFilter(new InputFilter.AllCaps());
            this.zipField.addValidator(new RegExpValidator(getResources().getString(R$string.regex_uk_postalcode)));
            EditText editText2 = this.zipField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "zipField.editText");
            this.postalCodeTextWatcher = new UkPostalCodeFormattingTextWatcher(editText2, getResources().getInteger(R$integer.max_postalcode_uk));
            this.zipField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else {
            this.zipField.getEditText().setInputType(1);
            this.zipField.getEditText().setHint(getContext().getString(R$string.postal_code_req));
            this.zipField.setLabel(getContext().getString(R$string.postal_code_req));
            this.zipField.setErrorMessage(getContext().getString(R$string.postal_code_validation_error));
            this.zipField.addValidator(new RegExpValidator(getResources().getString(R$string.regex_worldwide_postalcode)));
            this.zipField.getEditText().addTextChangedListener(this.validationTextWatcher);
        }
        this.zipField.refreshFloatingLabel();
    }

    private final void clearFilters() {
        this.addressLineOneField.clearFilters();
        this.addressLineTwoField.clearFilters();
        this.addressLineThreeField.clearFilters();
        this.zipField.clearFilters();
        this.cityField.clearFilters();
        this.stateOrTerritoryField.clearFilters();
        this.internationalPhoneNumbersView.getMobileNumberField().clearFilters();
        this.countyField.clearFilters();
    }

    public final boolean isFormValid() {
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

    public final String getContentDescriptionForErrorMessages() {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(getContext());
        for (AbstractFloatLabelTextField abstractFloatLabelTextField : this.fieldsToValidate) {
            if (!abstractFloatLabelTextField.isValid()) {
                contentDescriptionBuilder.append(R$string.accessibility_alert_prefix);
                contentDescriptionBuilder.append(abstractFloatLabelTextField.getErrorMessage());
            }
        }
        String string = contentDescriptionBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ContentDescriptionBuilde…   }\n        }.toString()");
        return string;
    }

    public final Address getAddress() {
        return getAddress(Address.BILLING_TYPE);
    }

    public final Address getAddress(String type) {
        if (isFormValid()) {
            return getCurrentAddressInput(type);
        }
        return null;
    }

    public final Address getCurrentAddressInput(String type) {
        Country selectedEntry = this.addressCountryPickerField.getSelectedEntry();
        if (selectedEntry == null) {
            return null;
        }
        String code = selectedEntry.getCode();
        Address.AddressBuilder addressBuilder = new Address.AddressBuilder();
        Address address = this.existingAddress;
        addressBuilder.setAddressId(address != null ? address.getId() : null);
        addressBuilder.setPostalCode(this.zipField.getText());
        String text = this.addressLineOneField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "addressLineOneField.text");
        addressBuilder.setLine1(StringsKt.trim(text).toString());
        String text2 = this.addressLineTwoField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "addressLineTwoField.text");
        addressBuilder.setLine2(StringsKt.trim(text2).toString());
        String text3 = this.addressLineThreeField.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "addressLineThreeField.text");
        addressBuilder.setLine3(StringsKt.trim(text3).toString());
        addressBuilder.setType(type);
        addressBuilder.setCountry(code);
        String text4 = this.cityField.getText();
        Intrinsics.checkNotNullExpressionValue(text4, "cityField.text");
        addressBuilder.setCity(StringsKt.trim(text4).toString());
        if (StringsKt.equals(Locale.US.getCountry(), code, true)) {
            State selectedEntry2 = this.statePickerField.getSelectedEntry();
            addressBuilder.setStateOrProvince(selectedEntry2 != null ? selectedEntry2.getCode() : null);
        } else if (StringsKt.equals(Locale.CANADA.getCountry(), code, true)) {
            State selectedEntry3 = this.provincePickerField.getSelectedEntry();
            addressBuilder.setStateOrProvince(selectedEntry3 != null ? selectedEntry3.getCode() : null);
        } else if (StringsKt.equals(Locale.UK.getCountry(), code, true)) {
            String text5 = this.countyField.getText();
            Intrinsics.checkNotNullExpressionValue(text5, "countyField.text");
            addressBuilder.setStateOrProvince(StringsKt.trim(text5).toString());
        } else {
            String text6 = this.stateOrTerritoryField.getText();
            Intrinsics.checkNotNullExpressionValue(text6, "stateOrTerritoryField.text");
            addressBuilder.setStateOrProvince(StringsKt.trim(text6).toString());
        }
        return addressBuilder.build();
    }

    public final void setAddressCountryConfigProvider(AddressCountryConfigProvider addressCountryConfigProvider) {
        Intrinsics.checkNotNullParameter(addressCountryConfigProvider, "addressCountryConfigProvider");
        this.addressCountryConfigProvider = addressCountryConfigProvider;
    }

    @Deprecated(message = "")
    public final void setBillingPhone(String billingPhone) {
        setMobilePhone(new Phone(null, Strings.nullToEmpty(billingPhone), Phone.TYPE_MOBILE, Boolean.FALSE));
    }

    public final void setMobilePhone(Phone phone) {
        InternationalPhoneNumbersView internationalPhoneNumbersView = this.internationalPhoneNumbersView;
        internationalPhoneNumbersView.setVisibility(0);
        internationalPhoneNumbersView.setDescendantFocusability(393216);
        internationalPhoneNumbersView.showMobileNumber(true);
        internationalPhoneNumbersView.setDescendantFocusability(262144);
        this.fieldsToValidate.add(internationalPhoneNumbersView.getMobileNumberField());
        internationalPhoneNumbersView.getMobileNumberField().getEditText().removeTextChangedListener(this.addressChangeListener);
        internationalPhoneNumbersView.getMobileNumberField().getEditText().addTextChangedListener(this.addressChangeListener);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        InternationalPhoneNumberPicker mobileNumberPicker = internationalPhoneNumbersView.getMobileNumberPicker();
        Intrinsics.checkNotNullExpressionValue(mobileNumberPicker, "it.mobileNumberPicker");
        FloatLabelTextField mobileNumberField = internationalPhoneNumbersView.getMobileNumberField();
        Intrinsics.checkNotNullExpressionValue(mobileNumberField, "it.mobileNumberField");
        PhoneUtils.setPhoneNumber(context, mobileNumberPicker, mobileNumberField, phone, this.addressCountryPickerField.getSelectedEntry().getCode());
    }

    public final void setCountryField(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.addressCountryPickerField.setSelectedCountryByCode(countryCode);
        onCountryChanged(countryCode);
    }

    private final void setFloatLabelTextFieldStyle(AbstractFloatLabelTextField floatLabelTextField) {
        floatLabelTextField.setEditTextStyle(R$style.TWDCFont_Light_B2_D);
        floatLabelTextField.setLabelStyle(R$style.TWDCFont_Light_C2_L);
    }

    public final void setAddressOneMaxLength(int length) {
        this.addressLineOneField.addFilter(new InputFilter.LengthFilter(length));
    }

    public final void setAddressTwoMaxLength(int length) {
        this.addressLineTwoField.addFilter(new InputFilter.LengthFilter(length));
    }

    public final void setAddressThreeMaxLength(int length) {
        this.addressLineThreeField.addFilter(new InputFilter.LengthFilter(length));
    }

    public final void setAddressesMaxLength(int length) {
        setAddressOneMaxLength(length);
        setAddressTwoMaxLength(length);
        setAddressThreeMaxLength(length);
    }

    public String getCountryCode() {
        Country selectedEntry = this.addressCountryPickerField.getSelectedEntry();
        if (selectedEntry != null) {
            return selectedEntry.getCode();
        }
        return null;
    }

    public final String getPhoneCountryCode() {
        UICountry selectedCountry = this.internationalPhoneNumbersView.getMobileNumberPicker().getSelectedCountry();
        String code = selectedCountry != null ? selectedCountry.getCode() : null;
        return code == null ? "" : code;
    }

    public final void setStateChangeListener(PickerTextField.OnSelectionChangeListener<?> listener) {
        this.statePickerField.addOnEntryChangeListener(listener);
    }

    public final Collection<AbstractFloatLabelTextField> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    /* JADX INFO: compiled from: AddressFormView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J(\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressChangeListener;", "Landroid/text/TextWatcher;", "(Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;)V", "afterTextChanged", "", Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY, "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private final class AddressChangeListener implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
        }

        public AddressChangeListener() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
            AddressFormView.this.displayErrors();
            AddressFormView.this.notifyChangeListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayErrors() {
        if (this.afterUsAddressError) {
            this.afterUsAddressError = false;
            this.cityField.displayValidationStatus();
            this.statePickerField.displayValidationStatus();
            this.zipField.displayValidationStatus();
        }
    }
}
