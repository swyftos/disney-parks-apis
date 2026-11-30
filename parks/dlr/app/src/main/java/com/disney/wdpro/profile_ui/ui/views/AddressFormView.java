package com.disney.wdpro.profile_ui.ui.views;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.profile_ui.R;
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
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.profile_ui.utils.PhoneUtils;
import com.disney.wdpro.profile_ui.utils.UkPostalCodeFormattingTextWatcher;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
import com.google.common.base.y;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 \u0090\u00012\u00020\u0001:\b\u0091\u0001\u0092\u0001\u0093\u0001\u0090\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\fJ\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010\fJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ\u0019\u0010,\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b.\u0010-J!\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020+2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u0010\fJ\u0019\u00108\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b8\u0010(J\u0017\u0010;\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b=\u0010(J\u0017\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bE\u0010DJ\u0015\u0010F\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bF\u0010DJ\u0015\u0010G\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bG\u0010DJQ\u0010L\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010\u001126\u0010K\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010J0I\"\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010JH\u0007¢\u0006\u0004\bL\u0010MJQ\u0010N\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010\u001126\u0010K\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010J0I\"\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010JH\u0007¢\u0006\u0004\bN\u0010MJI\u0010O\u001a\u00020\n2\b\u0010H\u001a\u0004\u0018\u00010\u00112.\u0010K\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010J0I\"\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010JH\u0007¢\u0006\u0004\bO\u0010MJ\u001b\u0010R\u001a\u00020\n2\f\u0010Q\u001a\b\u0012\u0002\b\u0003\u0018\u00010P¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\n¢\u0006\u0004\bT\u0010\fJ\u0013\u0010V\u001a\b\u0012\u0004\u0012\u00020 0U¢\u0006\u0004\bV\u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010ZR&\u0010]\u001a\u0012\u0012\u0004\u0012\u00020 0[j\b\u0012\u0004\u0012\u00020 `\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010f\u001a\u00060eR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010hR\u0016\u0010i\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bn\u0010mR\u0016\u0010o\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u0016\u0010p\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bp\u0010mR\u0016\u0010q\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bq\u0010mR\u0016\u0010s\u001a\u00020r8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010v\u001a\u00020u8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010y\u001a\u00020x8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010{\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b{\u0010mR\u0016\u0010|\u001a\u00020k8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b|\u0010mR\u0016\u0010~\u001a\u00020}8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR,\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u00106\u001a\u00020\r8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b6\u0010jR\u0014\u0010\u0087\u0001\u001a\u00020\r8F¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0014\u0010\u008b\u0001\u001a\u00020\u00118F¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0014\u0010/\u001a\u0004\u0018\u00010+8F¢\u0006\u0007\u001a\u0005\b,\u0010\u008c\u0001R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008a\u0001R\u0014\u0010\u008f\u0001\u001a\u00020\u00118F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008a\u0001¨\u0006\u0094\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "clearFields", "()V", "", "mustEnable", "enableAccessibilityErrorAlert", "(Z)V", "", "countryCode", "Ljava/util/Locale;", "getLocaleByCountryCode", "(Ljava/lang/String;)Ljava/util/Locale;", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "countryConfig", "applyAddressCountryConfig", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;)V", "applyCountryConfigToStateField", "applyCountryConfigToProvinceField", "applyCountryConfigToCountyField", "applyCountryConfigToTerritoryField", "applyCountryConfigToZipField", "clearFilters", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "floatLabelTextField", "setFloatLabelTextFieldStyle", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "notifyChangeListener", "displayErrors", "clearAllFields", "onCountryChanged", "(Ljava/lang/String;)V", "notValidUSAddress", "type", "Lcom/disney/wdpro/service/model/Address;", "getAddress", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Address;", "getCurrentAddressInput", "address", "populateWithExistingAddress", "(Lcom/disney/wdpro/service/model/Address;Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;", "addressCountryConfigProvider", "setAddressCountryConfigProvider", "(Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;)V", "hideAddressLineThreeField", "billingPhone", "setBillingPhone", "Lcom/disney/wdpro/service/model/Phone;", "phone", "setMobilePhone", "(Lcom/disney/wdpro/service/model/Phone;)V", "setCountryField", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;", "changeListener", "setAddressChangeListener", "(Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;)V", "length", "setAddressOneMaxLength", "(I)V", "setAddressTwoMaxLength", "setAddressThreeMaxLength", "setAddressesMaxLength", "action", "", "", "contextEntries", "trackAnalyticsActionsForStatePicker", "(Ljava/lang/String;[Ljava/util/Map$Entry;)V", "trackAnalyticsActionsForCountryPicker", "trackAnalyticsActionsForCountryCodePicker", "Lcom/disney/wdpro/support/input/PickerTextField$a;", "listener", "setStateChangeListener", "(Lcom/disney/wdpro/support/input/PickerTextField$a;)V", "requestFocusOnAddressLineOne", "", "getFieldsToValidate", "()Ljava/util/Collection;", "existingAddress", "Lcom/disney/wdpro/service/model/Address;", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "fieldsToValidate", "Ljava/util/LinkedHashSet;", "Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "postalCodeTextWatcher", "Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "Landroid/text/TextWatcher;", "validationTextWatcher", "Landroid/text/TextWatcher;", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressChangeListener;", "addressChangeListener", "Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressChangeListener;", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;", "afterUsAddressError", "Z", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "addressLineOneField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "addressLineTwoField", "addressLineThreeField", "cityField", "zipField", "Lcom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField;", "addressCountryPickerField", "Lcom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField;", "Lcom/disney/wdpro/profile_ui/ui/input/StatePickerTextField;", "statePickerField", "Lcom/disney/wdpro/profile_ui/ui/input/StatePickerTextField;", "Lcom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField;", "provincePickerField", "Lcom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField;", "countyField", "stateOrTerritoryField", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "internationalPhoneNumbersView", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "isFormValid", "()Z", "getContentDescriptionForErrorMessages", "()Ljava/lang/String;", "contentDescriptionForErrorMessages", "()Lcom/disney/wdpro/service/model/Address;", "getCountryCode", "getPhoneCountryCode", "phoneCountryCode", "Companion", "AddressFormChangeListener", "AddressChangeListener", "OnKeyboardNextActionListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressFormView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/profile_ui/ui/views/AddressFormView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,753:1\n2756#2:754\n1740#2,3:756\n1869#2,2:759\n1#3:755\n*S KotlinDebug\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/profile_ui/ui/views/AddressFormView\n*L\n189#1:754\n430#1:756,3\n438#1:759,2\n189#1:755\n*E\n"})
public class AddressFormView extends LinearLayout {

    @NotNull
    public static final String BILLING_TYPE = "BILLING";
    public static final int MINIMUM_LENGTH_TO_VALIDATE = 3;

    @NotNull
    public static final String SHIPPING_TYPE = "SHIPPING";

    @NotNull
    private AddressChangeListener addressChangeListener;

    @NotNull
    private AddressCountryConfigProvider addressCountryConfigProvider;

    @JvmField
    @NotNull
    protected CountryPickerTextField addressCountryPickerField;

    @JvmField
    @NotNull
    protected FloatLabelTextField addressLineOneField;

    @JvmField
    @NotNull
    protected FloatLabelTextField addressLineThreeField;

    @JvmField
    @NotNull
    protected FloatLabelTextField addressLineTwoField;
    private boolean afterUsAddressError;

    @Nullable
    private k analyticsHelper;

    @Nullable
    private AddressFormChangeListener changeListener;

    @JvmField
    @NotNull
    protected FloatLabelTextField cityField;

    @JvmField
    @NotNull
    protected FloatLabelTextField countyField;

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

    @JvmField
    @NotNull
    protected CanadaProvincePickerTextField provincePickerField;

    @JvmField
    @NotNull
    protected FloatLabelTextField stateOrTerritoryField;

    @JvmField
    @NotNull
    protected StatePickerTextField statePickerField;

    @Nullable
    private TextWatcher validationTextWatcher;

    @JvmField
    @NotNull
    protected FloatLabelTextField zipField;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressChangeListener;", "Landroid/text/TextWatcher;", "<init>", "(Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;)V", "beforeTextChanged", "", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$AddressFormChangeListener;", "", "onAddressChanged", "", "valid", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddressFormChangeListener {
        void onAddressChanged(boolean valid);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView$OnKeyboardNextActionListener;", "Landroid/widget/TextView$OnEditorActionListener;", "<init>", "(Lcom/disney/wdpro/profile_ui/ui/views/AddressFormView;)V", "handled", "", "onEditorAction", "v", "Landroid/widget/TextView;", "actionId", "", "event", "Landroid/view/KeyEvent;", "requestFocusAndSetHandled", "", "view", "Landroid/view/View;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class OnKeyboardNextActionListener implements TextView.OnEditorActionListener {
        private boolean handled;

        public OnKeyboardNextActionListener() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(@NotNull TextView v, int actionId, @NotNull KeyEvent event) {
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(event, "event");
            this.handled = false;
            if (actionId == 5 && AddressFormView.this.cityField.getEditText().isFocused()) {
                if (AddressFormView.this.statePickerField.getVisibility() == 0) {
                    EditText editText = AddressFormView.this.statePickerField.getEditText();
                    Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
                    requestFocusAndSetHandled(editText);
                } else if (AddressFormView.this.provincePickerField.getVisibility() == 0) {
                    EditText editText2 = AddressFormView.this.provincePickerField.getEditText();
                    Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
                    requestFocusAndSetHandled(editText2);
                } else if (AddressFormView.this.countyField.getVisibility() == 0) {
                    EditText editText3 = AddressFormView.this.countyField.getEditText();
                    Intrinsics.checkNotNullExpressionValue(editText3, "getEditText(...)");
                    requestFocusAndSetHandled(editText3);
                } else if (AddressFormView.this.stateOrTerritoryField.getVisibility() == 0) {
                    EditText editText4 = AddressFormView.this.stateOrTerritoryField.getEditText();
                    Intrinsics.checkNotNullExpressionValue(editText4, "getEditText(...)");
                    requestFocusAndSetHandled(editText4);
                }
            }
            return this.handled;
        }

        public final void requestFocusAndSetHandled(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.requestFocus();
            this.handled = true;
        }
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
        this.addressLineOneField.addFilter(new ProfileRegexInputFilter(string));
        this.addressLineOneField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineOneLimit()));
        this.addressLineTwoField.addFilter(new ProfileRegexInputFilter(string));
        this.addressLineTwoField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineTwoLimit()));
        this.addressLineThreeField.addFilter(new ProfileRegexInputFilter(string));
        this.addressLineThreeField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineThreeLimit()));
        FloatLabelTextField floatLabelTextField = this.cityField;
        String string2 = getContext().getString(R.string.regex_city_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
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
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.disney.wdpro.support.international_phone_numbers.e mobileNumberCountry = internationalPhoneNumbersView.getMobileNumberCountry();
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
        FloatLabelTextField floatLabelTextField = this.countyField;
        String string = getContext().getString(R.string.regex_state_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        floatLabelTextField.addFilter(new ProfileRegexInputFilter(string));
        this.countyField.addFilter(new InputFilter.LengthFilter(countryConfig.getStateProvidenceCountyLimit()));
        if (!countryConfig.getIsCountyFieldVisible()) {
            this.countyField.setVisibility(8);
        } else {
            this.countyField.setVisibility(0);
            this.countyField.setIsNotValidShownOnFocus(false);
        }
    }

    private final void applyCountryConfigToProvinceField(AddressCountryConfig countryConfig) {
        this.provincePickerField.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (!countryConfig.getIsProvincePickerFieldVisible()) {
            this.provincePickerField.setVisibility(8);
            this.fieldsToValidate.remove(this.provincePickerField);
            return;
        }
        this.provincePickerField.setVisibility(0);
        this.fieldsToValidate.add(this.provincePickerField);
        this.provincePickerField.getEditText().addTextChangedListener(this.addressChangeListener);
        this.provincePickerField.addValidator(new com.disney.wdpro.support.input.validation.b());
        this.provincePickerField.setIsNotValidShownOnFocus(true);
        this.provincePickerField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.profile_ui.ui.views.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                AddressFormView.applyCountryConfigToProvinceField$lambda$0(this.a, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCountryConfigToProvinceField$lambda$0(AddressFormView addressFormView, View view, boolean z) {
        addressFormView.provincePickerField.displayValidationStatus();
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
            this.statePickerField.addValidator(new com.disney.wdpro.support.input.validation.b());
            this.statePickerField.setErrorMessage(getContext().getString(R.string.us_state_code_validation_error));
            this.statePickerField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.profile_ui.ui.views.a
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddressFormView.applyCountryConfigToStateField$lambda$0(this.a, view, z);
                }
            });
        }
        this.statePickerField.refreshFloatingLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyCountryConfigToStateField$lambda$0(AddressFormView addressFormView, View view, boolean z) {
        addressFormView.statePickerField.displayValidationStatus();
        addressFormView.statePickerField.setIsNotValidShownOnFocus(z);
    }

    private final void applyCountryConfigToTerritoryField(AddressCountryConfig countryConfig) {
        this.stateOrTerritoryField.addFilter(new com.disney.wdpro.support.input.filter.e());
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
        this.zipField.addValidator(new com.disney.wdpro.support.input.validation.b());
        this.zipField.getEditText().removeTextChangedListener(this.postalCodeTextWatcher);
        this.zipField.getEditText().removeTextChangedListener(this.validationTextWatcher);
        Locale localeByCountryCode = getLocaleByCountryCode(countryConfig.getCountryCode().getCountryCode());
        if (Intrinsics.areEqual(localeByCountryCode, Locale.US)) {
            this.fieldsToValidate.remove(this.zipField);
            this.fieldsToValidate.add(this.zipField);
            this.zipField.addValidator(new com.disney.wdpro.support.input.validation.d(getResources().getString(R.string.regex_us_ca_postalcode)));
            this.zipField.getEditText().setHint(getContext().getString(R.string.title_zip));
            this.zipField.setLabel(getContext().getString(R.string.title_zip));
            this.zipField.setErrorMessage(getContext().getString(R.string.zip_validation_error));
        } else if (Intrinsics.areEqual(localeByCountryCode, Locale.CANADA)) {
            this.zipField.getEditText().setInputType(1);
            this.zipField.getEditText().setHint(getContext().getString(R.string.postal_code_req));
            this.zipField.setLabel(getContext().getString(R.string.postal_code_req));
            this.zipField.setErrorMessage(getContext().getString(R.string.postal_code_validation_error));
            this.zipField.addFilter(new InputFilter.AllCaps());
            this.zipField.addValidator(new com.disney.wdpro.support.input.validation.d(getResources().getString(R.string.regex_ca_postalcode)));
            EditText editText = this.zipField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            this.postalCodeTextWatcher = new CanadaZipCodeFormattingTextWatcher(editText, getResources().getInteger(R.integer.max_postalcode_canada));
            this.zipField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else if (Intrinsics.areEqual(localeByCountryCode, Locale.UK)) {
            this.zipField.getEditText().setInputType(1);
            this.zipField.getEditText().setHint(getContext().getString(R.string.postal_code_req));
            this.zipField.setLabel(getContext().getString(R.string.postal_code_req));
            this.zipField.setErrorMessage(getContext().getString(R.string.postal_code_validation_error));
            this.zipField.addFilter(new InputFilter.AllCaps());
            this.zipField.addValidator(new com.disney.wdpro.support.input.validation.d(getResources().getString(R.string.regex_uk_postalcode)));
            EditText editText2 = this.zipField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            this.postalCodeTextWatcher = new UkPostalCodeFormattingTextWatcher(editText2, getResources().getInteger(R.integer.max_postalcode_uk));
            this.zipField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else {
            this.zipField.getEditText().setInputType(1);
            this.zipField.getEditText().setHint(getContext().getString(R.string.postal_code_req));
            this.zipField.setLabel(getContext().getString(R.string.postal_code_req));
            this.zipField.setErrorMessage(getContext().getString(R.string.postal_code_validation_error));
            this.zipField.addValidator(new com.disney.wdpro.support.input.validation.d(getResources().getString(R.string.regex_worldwide_postalcode)));
            this.zipField.getEditText().addTextChangedListener(this.validationTextWatcher);
        }
        this.zipField.refreshFloatingLabel();
    }

    public static void c(AddressFormView addressFormView, Object obj) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayErrors() {
        if (this.afterUsAddressError) {
            this.afterUsAddressError = false;
            this.cityField.displayValidationStatus();
            this.statePickerField.displayValidationStatus();
            this.zipField.displayValidationStatus();
        }
    }

    private final void enableAccessibilityErrorAlert(boolean mustEnable) {
        this.provincePickerField.setEnableAnnounceForAccessibilityOnError(mustEnable);
        this.countyField.setEnableAnnounceForAccessibilityOnError(mustEnable);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackAnalyticsActionsForCountryCodePicker$lambda$0(AddressFormView addressFormView, String str, Map.Entry[] entryArr, Object obj) {
        k kVar;
        if (obj == null || (kVar = addressFormView.analyticsHelper) == null) {
            return;
        }
        kVar.e(str, (Map.Entry[]) Arrays.copyOf(entryArr, entryArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackAnalyticsActionsForCountryPicker$lambda$0(AddressFormView addressFormView, String str, Map.Entry[] entryArr, Object obj) {
        k kVar;
        if (obj == null || (kVar = addressFormView.analyticsHelper) == null) {
            return;
        }
        kVar.e(str, (Map.Entry[]) Arrays.copyOf(entryArr, entryArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackAnalyticsActionsForStatePicker$lambda$0(AddressFormView addressFormView, String str, Map.Entry[] entryArr, Object obj) {
        k kVar;
        if (obj == null || (kVar = addressFormView.analyticsHelper) == null) {
            return;
        }
        kVar.e(str, (Map.Entry[]) Arrays.copyOf(entryArr, entryArr.length));
    }

    public final void clearAllFields() {
        enableAccessibilityErrorAlert(false);
        clearFields();
        this.addressCountryPickerField.clearWithoutAnnouncingAccessibilityError();
        enableAccessibilityErrorAlert(true);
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
    public final String getContentDescriptionForErrorMessages() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        for (AbstractFloatLabelTextField abstractFloatLabelTextField : this.fieldsToValidate) {
            if (!abstractFloatLabelTextField.isValid()) {
                dVar.a(R.string.accessibility_alert_prefix);
                dVar.f(abstractFloatLabelTextField.getErrorMessage());
            }
        }
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public String getCountryCode() {
        Country country = (Country) this.addressCountryPickerField.getSelectedEntry();
        if (country != null) {
            return country.getCode();
        }
        return null;
    }

    @Nullable
    public final Address getCurrentAddressInput(@Nullable String type) {
        Country country = (Country) this.addressCountryPickerField.getSelectedEntry();
        if (country == null) {
            return null;
        }
        String code = country.getCode();
        Address.AddressBuilder addressBuilder = new Address.AddressBuilder();
        Address address = this.existingAddress;
        addressBuilder.setAddressId(address != null ? address.getId() : null);
        addressBuilder.setPostalCode(this.zipField.getText());
        String text = this.addressLineOneField.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        addressBuilder.setLine1(StringsKt.trim(text).toString());
        String text2 = this.addressLineTwoField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        addressBuilder.setLine2(StringsKt.trim(text2).toString());
        String text3 = this.addressLineThreeField.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        addressBuilder.setLine3(StringsKt.trim(text3).toString());
        addressBuilder.setType(type);
        addressBuilder.setCountry(code);
        String text4 = this.cityField.getText();
        Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
        addressBuilder.setCity(StringsKt.trim(text4).toString());
        if (StringsKt.equals(Locale.US.getCountry(), code, true)) {
            State state = (State) this.statePickerField.getSelectedEntry();
            addressBuilder.setStateOrProvince(state != null ? state.getCode() : null);
        } else if (StringsKt.equals(Locale.CANADA.getCountry(), code, true)) {
            State state2 = (State) this.provincePickerField.getSelectedEntry();
            addressBuilder.setStateOrProvince(state2 != null ? state2.getCode() : null);
        } else if (StringsKt.equals(Locale.UK.getCountry(), code, true)) {
            String text5 = this.countyField.getText();
            Intrinsics.checkNotNullExpressionValue(text5, "getText(...)");
            addressBuilder.setStateOrProvince(StringsKt.trim(text5).toString());
        } else {
            String text6 = this.stateOrTerritoryField.getText();
            Intrinsics.checkNotNullExpressionValue(text6, "getText(...)");
            addressBuilder.setStateOrProvince(StringsKt.trim(text6).toString());
        }
        return addressBuilder.build();
    }

    @NotNull
    public final Collection<AbstractFloatLabelTextField> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    @NotNull
    public final String getPhoneCountryCode() {
        String strA;
        com.disney.wdpro.support.international_phone_numbers.e selectedCountry = this.internationalPhoneNumbersView.getMobileNumberPicker().getSelectedCountry();
        return (selectedCountry == null || (strA = selectedCountry.a()) == null) ? "" : strA;
    }

    public final void hideAddressLineThreeField() {
        this.hideAddressLineThreeField = true;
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

    public final void notValidUSAddress() {
        this.cityField.showOneTimeError(getContext().getString(R.string.validation_address_error));
        this.statePickerField.showOneTimeError("");
        this.zipField.showOneTimeError("");
        this.afterUsAddressError = true;
    }

    protected void onCountryChanged(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        applyAddressCountryConfig(this.addressCountryConfigProvider.getCountryConfigByCode(countryCode));
    }

    public void populateWithExistingAddress(@NotNull Address address, @Nullable String countryCode) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.existingAddress = address;
        if (address.getCountry() != null) {
            if (address.getStateOrProvince() != null) {
                Locale locale = Locale.US;
                if (StringsKt.equals(locale.getCountry(), address.getCountry(), true) || StringsKt.equals(locale.getISO3Country(), address.getCountry(), true)) {
                    StatePickerTextField statePickerTextField = this.statePickerField;
                    String stateOrProvince = address.getStateOrProvince();
                    Intrinsics.checkNotNull(stateOrProvince);
                    statePickerTextField.setSelectedStateByCode(stateOrProvince);
                } else if (StringsKt.equals(Locale.CANADA.getCountry(), address.getCountry(), true)) {
                    CanadaProvincePickerTextField canadaProvincePickerTextField = this.provincePickerField;
                    String stateOrProvince2 = address.getStateOrProvince();
                    Intrinsics.checkNotNull(stateOrProvince2);
                    canadaProvincePickerTextField.setSelectedProvinceByCode(stateOrProvince2);
                } else if (StringsKt.equals(Locale.UK.getCountry(), address.getCountry(), true)) {
                    FloatLabelTextField floatLabelTextField = this.countyField;
                    String stateOrProvince3 = address.getStateOrProvince();
                    if (stateOrProvince3 == null) {
                        stateOrProvince3 = "";
                    }
                    floatLabelTextField.setText(stateOrProvince3);
                } else {
                    this.stateOrTerritoryField.setText(address.getStateOrProvince());
                }
            }
            CountryPickerTextField countryPickerTextField = this.addressCountryPickerField;
            String country = address.getCountry();
            Intrinsics.checkNotNull(country);
            countryPickerTextField.setSelectedCountryByCode(country);
            String country2 = address.getCountry();
            Intrinsics.checkNotNull(country2);
            onCountryChanged(country2);
        } else if (!TextUtils.isEmpty(countryCode)) {
            CountryPickerTextField countryPickerTextField2 = this.addressCountryPickerField;
            Intrinsics.checkNotNull(countryCode);
            countryPickerTextField2.setSelectedCountryByCode(countryCode);
            onCountryChanged(countryCode);
        }
        FloatLabelTextField floatLabelTextField2 = this.addressLineOneField;
        String line1 = address.getLine1();
        if (line1 == null) {
            line1 = "";
        }
        floatLabelTextField2.setText(line1);
        FloatLabelTextField floatLabelTextField3 = this.addressLineTwoField;
        String line2 = address.getLine2();
        if (line2 == null) {
            line2 = "";
        }
        floatLabelTextField3.setText(line2);
        FloatLabelTextField floatLabelTextField4 = this.addressLineThreeField;
        String line3 = address.getLine3();
        if (line3 == null) {
            line3 = "";
        }
        floatLabelTextField4.setText(line3);
        FloatLabelTextField floatLabelTextField5 = this.zipField;
        String postalCode = address.getPostalCode();
        if (postalCode == null) {
            postalCode = "";
        }
        floatLabelTextField5.setText(postalCode);
        FloatLabelTextField floatLabelTextField6 = this.cityField;
        String city = address.getCity();
        floatLabelTextField6.setText(city != null ? city : "");
    }

    public final void requestFocusOnAddressLineOne() {
        this.addressLineOneField.getEditText().requestFocus();
    }

    public final void setAddressChangeListener(@Nullable AddressFormChangeListener changeListener) {
        this.changeListener = changeListener;
    }

    public final void setAddressCountryConfigProvider(@NotNull AddressCountryConfigProvider addressCountryConfigProvider) {
        Intrinsics.checkNotNullParameter(addressCountryConfigProvider, "addressCountryConfigProvider");
        this.addressCountryConfigProvider = addressCountryConfigProvider;
    }

    public final void setAddressOneMaxLength(int length) {
        this.addressLineOneField.addFilter(new InputFilter.LengthFilter(length));
    }

    public final void setAddressThreeMaxLength(int length) {
        this.addressLineThreeField.addFilter(new InputFilter.LengthFilter(length));
    }

    public final void setAddressTwoMaxLength(int length) {
        this.addressLineTwoField.addFilter(new InputFilter.LengthFilter(length));
    }

    public final void setAddressesMaxLength(int length) {
        setAddressOneMaxLength(length);
        setAddressTwoMaxLength(length);
        setAddressThreeMaxLength(length);
    }

    public final void setAnalyticsHelper(@Nullable k kVar) {
        this.analyticsHelper = kVar;
    }

    @Deprecated(message = "")
    public final void setBillingPhone(@Nullable String billingPhone) {
        setMobilePhone(new Phone((String) null, y.e(billingPhone), "MOBILE", Boolean.FALSE));
    }

    public final void setCountryField(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.addressCountryPickerField.setSelectedCountryByCode(countryCode);
        onCountryChanged(countryCode);
    }

    public final void setMobilePhone(@Nullable Phone phone) {
        InternationalPhoneNumbersView internationalPhoneNumbersView = this.internationalPhoneNumbersView;
        internationalPhoneNumbersView.setVisibility(0);
        internationalPhoneNumbersView.setDescendantFocusability(393216);
        internationalPhoneNumbersView.g(true);
        internationalPhoneNumbersView.setDescendantFocusability(262144);
        this.fieldsToValidate.add(internationalPhoneNumbersView.getMobileNumberField());
        internationalPhoneNumbersView.getMobileNumberField().getEditText().removeTextChangedListener(this.addressChangeListener);
        internationalPhoneNumbersView.getMobileNumberField().getEditText().addTextChangedListener(this.addressChangeListener);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InternationalPhoneNumberPicker mobileNumberPicker = internationalPhoneNumbersView.getMobileNumberPicker();
        Intrinsics.checkNotNullExpressionValue(mobileNumberPicker, "getMobileNumberPicker(...)");
        FloatLabelTextField mobileNumberField = internationalPhoneNumbersView.getMobileNumberField();
        Intrinsics.checkNotNullExpressionValue(mobileNumberField, "getMobileNumberField(...)");
        PhoneUtils.setPhoneNumber(context, mobileNumberPicker, mobileNumberField, phone, ((Country) this.addressCountryPickerField.getSelectedEntry()).getCode());
    }

    public final void setStateChangeListener(@Nullable PickerTextField.a<?> listener) {
        this.statePickerField.addOnEntryChangeListener(listener);
    }

    @SafeVarargs
    public final void trackAnalyticsActionsForCountryCodePicker(@Nullable final String action, @NotNull final Map.Entry<String, String>... contextEntries) {
        Intrinsics.checkNotNullParameter(contextEntries, "contextEntries");
        this.internationalPhoneNumbersView.getMobileNumberPicker().l(new InternationalPhoneNumberPicker.a() { // from class: com.disney.wdpro.profile_ui.ui.views.f
            public final void onSelectionChanged(Object obj) {
                AddressFormView.trackAnalyticsActionsForCountryCodePicker$lambda$0(this.a, action, contextEntries, obj);
            }
        });
    }

    @SafeVarargs
    public final void trackAnalyticsActionsForCountryPicker(@Nullable final String action, @NotNull final Map.Entry<String, String>... contextEntries) {
        Intrinsics.checkNotNullParameter(contextEntries, "contextEntries");
        this.addressCountryPickerField.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.profile_ui.ui.views.b
            public final void onSelectionChanged(Object obj) {
                AddressFormView.trackAnalyticsActionsForCountryPicker$lambda$0(this.a, action, contextEntries, obj);
            }
        });
    }

    @SafeVarargs
    public final void trackAnalyticsActionsForStatePicker(@Nullable final String action, @NotNull final Map.Entry<String, String>... contextEntries) {
        Intrinsics.checkNotNullParameter(contextEntries, "contextEntries");
        this.statePickerField.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.profile_ui.ui.views.e
            public final void onSelectionChanged(Object obj) {
                AddressFormView.trackAnalyticsActionsForStatePicker$lambda$0(this.a, action, contextEntries, obj);
            }
        });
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
        setOrientation(1);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.form_address, (ViewGroup) this, true);
        this.addressChangeListener = new AddressChangeListener();
        AbstractFloatLabelTextField abstractFloatLabelTextFieldFindViewById = findViewById(R.id.txt_country);
        CountryPickerTextField countryPickerTextField = (CountryPickerTextField) abstractFloatLabelTextFieldFindViewById;
        countryPickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        countryPickerTextField.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.profile_ui.ui.views.c
            public final void onSelectionChanged(Object obj) {
                AddressFormView.c(this.a, obj);
            }
        });
        Intrinsics.checkNotNull(countryPickerTextField);
        setFloatLabelTextFieldStyle(countryPickerTextField);
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextFieldFindViewById, "apply(...)");
        this.addressCountryPickerField = countryPickerTextField;
        FloatLabelTextField floatLabelTextFieldFindViewById = findViewById(R.id.txt_address_line_first);
        FloatLabelTextField floatLabelTextField = floatLabelTextFieldFindViewById;
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.d(context.getString(R.string.regex_empty_or_at_least_one_letter)));
        floatLabelTextField.getEditText().setInputType(8193);
        Intrinsics.checkNotNull(floatLabelTextField);
        setFloatLabelTextFieldStyle(floatLabelTextField);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById, "apply(...)");
        this.addressLineOneField = floatLabelTextField;
        FloatLabelTextField floatLabelTextFieldFindViewById2 = findViewById(R.id.txt_address_line_second);
        FloatLabelTextField floatLabelTextField2 = floatLabelTextFieldFindViewById2;
        floatLabelTextField2.addValidator(new com.disney.wdpro.support.input.validation.d(context.getString(R.string.regex_empty_or_at_least_one_letter)));
        Intrinsics.checkNotNull(floatLabelTextField2);
        setFloatLabelTextFieldStyle(floatLabelTextField2);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById2, "apply(...)");
        this.addressLineTwoField = floatLabelTextField2;
        FloatLabelTextField floatLabelTextFieldFindViewById3 = findViewById(R.id.txt_address_line_third);
        FloatLabelTextField floatLabelTextField3 = floatLabelTextFieldFindViewById3;
        Intrinsics.checkNotNull(floatLabelTextField3);
        setFloatLabelTextFieldStyle(floatLabelTextField3);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById3, "apply(...)");
        this.addressLineThreeField = floatLabelTextField3;
        FloatLabelTextField floatLabelTextFieldFindViewById4 = findViewById(R.id.txt_city);
        FloatLabelTextField floatLabelTextField4 = floatLabelTextFieldFindViewById4;
        floatLabelTextField4.addValidator(new com.disney.wdpro.support.input.validation.b());
        com.disney.wdpro.support.input.validation.d dVar = new com.disney.wdpro.support.input.validation.d(context.getString(R.string.regex_city_min_char));
        dVar.setErrorMessage(context.getString(R.string.reg_city_name_min_char));
        floatLabelTextField4.addValidator(dVar);
        Intrinsics.checkNotNull(floatLabelTextField4);
        setFloatLabelTextFieldStyle(floatLabelTextField4);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById4, "apply(...)");
        this.cityField = floatLabelTextField4;
        Object objFindViewById = findViewById(R.id.txt_state);
        StatePickerTextField statePickerTextField = (StatePickerTextField) objFindViewById;
        statePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        statePickerTextField.setEditTextStyle(R.style.TWDCFont_Light_B2_D);
        statePickerTextField.setLabelStyle(R.style.TWDCFont_Light_C2_L);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "apply(...)");
        this.statePickerField = statePickerTextField;
        AbstractFloatLabelTextField abstractFloatLabelTextFieldFindViewById2 = findViewById(R.id.txt_canada_province);
        CanadaProvincePickerTextField canadaProvincePickerTextField = (CanadaProvincePickerTextField) abstractFloatLabelTextFieldFindViewById2;
        canadaProvincePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        Intrinsics.checkNotNull(canadaProvincePickerTextField);
        setFloatLabelTextFieldStyle(canadaProvincePickerTextField);
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextFieldFindViewById2, "apply(...)");
        this.provincePickerField = canadaProvincePickerTextField;
        FloatLabelTextField floatLabelTextFieldFindViewById5 = findViewById(R.id.txt_county);
        FloatLabelTextField floatLabelTextField5 = floatLabelTextFieldFindViewById5;
        Intrinsics.checkNotNull(floatLabelTextField5);
        setFloatLabelTextFieldStyle(floatLabelTextField5);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById5, "apply(...)");
        this.countyField = floatLabelTextField5;
        FloatLabelTextField floatLabelTextFieldFindViewById6 = findViewById(R.id.txt_territory);
        FloatLabelTextField floatLabelTextField6 = floatLabelTextFieldFindViewById6;
        Intrinsics.checkNotNull(floatLabelTextField6);
        setFloatLabelTextFieldStyle(floatLabelTextField6);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById6, "apply(...)");
        this.stateOrTerritoryField = floatLabelTextField6;
        FloatLabelTextField floatLabelTextFieldFindViewById7 = findViewById(R.id.txt_zip);
        FloatLabelTextField floatLabelTextField7 = floatLabelTextFieldFindViewById7;
        floatLabelTextField7.getEditText().setInputType(3);
        floatLabelTextField7.getEditText().setFilters(new InputFilter[]{new PostalCodeInputFilter()});
        Intrinsics.checkNotNull(floatLabelTextField7);
        setFloatLabelTextFieldStyle(floatLabelTextField7);
        Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById7, "apply(...)");
        this.zipField = floatLabelTextField7;
        InternationalPhoneNumbersView internationalPhoneNumbersViewFindViewById = findViewById(R.id.international_form_view);
        InternationalPhoneNumbersView internationalPhoneNumbersView = internationalPhoneNumbersViewFindViewById;
        internationalPhoneNumbersView.g(false);
        internationalPhoneNumbersView.f(false);
        internationalPhoneNumbersView.h(false);
        Resources resources = internationalPhoneNumbersView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        internationalPhoneNumbersView.e(PhoneUtils.getCountriesWithDialCodes(resources), context.getString(R.string.country_code));
        internationalPhoneNumbersView.a(this.addressChangeListener);
        Intrinsics.checkNotNullExpressionValue(internationalPhoneNumbersViewFindViewById, "apply(...)");
        this.internationalPhoneNumbersView = internationalPhoneNumbersView;
        this.validationTextWatcher = new TextWatcher() { // from class: com.disney.wdpro.profile_ui.ui.views.AddressFormView.12
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
                AddressFormView.this.zipField.setIsNotValidShownOnFocus(false);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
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

    public /* synthetic */ AddressFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
