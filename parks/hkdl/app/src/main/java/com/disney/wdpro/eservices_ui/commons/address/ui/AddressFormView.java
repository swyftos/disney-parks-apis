package com.disney.wdpro.eservices_ui.commons.address.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.profile_ui.model.State;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import com.disney.wdpro.support.input.validation.d;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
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
import kr.e;
import mr.g;
import mr.h;
import mr.i;
import qm.j;
import ur.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 ^2\u00020\u0001:\u0003_`aB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010\fJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b(\u0010\u001fJ\u0015\u0010)\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b)\u0010'J\u0015\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020 0.¢\u0006\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R&\u00105\u001a\u0012\u0012\u0004\u0012\u00020 03j\b\u0012\u0004\u0012\u00020 `48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010>\u001a\u00060=R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020C8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bP\u0010ER\u001a\u0010R\u001a\u00020Q8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0013\u0010[\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "n", "()V", "", "countryCode", "Ljava/util/Locale;", "s", "(Ljava/lang/String;)Ljava/util/Locale;", "Llr/a;", "countryConfig", "f", "(Llr/a;)V", "j", "h", "g", "l", "m", "o", UXProxyConstants.FlowControl.TYPE_KEY, "Lcom/disney/wdpro/service/model/Address;", "r", "(Ljava/lang/String;)Lcom/disney/wdpro/service/model/Address;", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "floatLabelTextField", "setFloatLabelTextFieldStyle", "(Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;)V", "u", "p", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "(Ljava/lang/String;)V", "q", "setCountryField", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$c;", "changeListener", "setAddressChangeListener", "(Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$c;)V", "", "getFieldsToValidate", "()Ljava/util/Collection;", "existingAddress", "Lcom/disney/wdpro/service/model/Address;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "fieldsToValidate", "Ljava/util/LinkedHashSet;", "Lmr/a;", "postalCodeTextWatcher", "Lmr/a;", "Landroid/text/TextWatcher;", "validationTextWatcher", "Landroid/text/TextWatcher;", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$b;", "addressChangeListener", "Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$b;", "Llr/b;", "addressCountryConfigProvider", "Llr/b;", "", "afterUsAddressError", "Z", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "internationalPhoneNumbersView", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumbersView;", "Lqm/j;", "analyticsHelper", "Lqm/j;", "getAnalyticsHelper", "()Lqm/j;", "setAnalyticsHelper", "(Lqm/j;)V", "hideAddressLineThreeField", "Lsr/a;", "binding", "Lsr/a;", "getBinding", "()Lsr/a;", "t", "()Z", "isFormValid", "getAddress", "()Lcom/disney/wdpro/service/model/Address;", "address", "getCountryCode", "()Ljava/lang/String;", "Companion", "c", "b", "d", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressFormView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n2756#2:575\n1740#2,3:577\n1#3:576\n*S KotlinDebug\n*F\n+ 1 AddressFormView.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView\n*L\n176#1:575\n68#1:577,3\n176#1:576\n*E\n"})
public class AddressFormView extends LinearLayout {
    private b addressChangeListener;
    private lr.b addressCountryConfigProvider;
    private boolean afterUsAddressError;
    private j analyticsHelper;
    private final sr.a binding;
    private Address existingAddress;
    private LinkedHashSet<AbstractFloatLabelTextField> fieldsToValidate;

    @JvmField
    protected boolean hideAddressLineThreeField;

    @JvmField
    protected InternationalPhoneNumbersView internationalPhoneNumbersView;
    private mr.a postalCodeTextWatcher;
    private TextWatcher validationTextWatcher;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements TextWatcher {
        a() {
        }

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
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$b;", "Landroid/text/TextWatcher;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView;)V", "", "s", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Intrinsics.checkNotNullParameter(s, "s");
            AddressFormView.this.p();
            AddressFormView.this.u();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/AddressFormView$c;", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AddressFormView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    public static void b(AddressFormView addressFormView, Object obj) {
        if (obj instanceof ur.b) {
            addressFormView.v(((ur.b) obj).b());
        }
        addressFormView.n();
    }

    private final void f(lr.a countryConfig) {
        String countryCode;
        o();
        String string = getContext().getString(e.regex_address_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        sr.a aVar = this.binding;
        FloatLabelTextField floatLabelTextField = aVar.txtAddressLineFirst;
        floatLabelTextField.addFilter(new h(string));
        floatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineOneLimit()));
        FloatLabelTextField floatLabelTextField2 = aVar.txtAddressLineSecond;
        floatLabelTextField2.addFilter(new h(string));
        floatLabelTextField2.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineTwoLimit()));
        FloatLabelTextField floatLabelTextField3 = aVar.txtAddressLineThird;
        floatLabelTextField3.addFilter(new h(string));
        floatLabelTextField3.addFilter(new InputFilter.LengthFilter(countryConfig.getAddressLineThreeLimit()));
        FloatLabelTextField floatLabelTextField4 = aVar.txtCity;
        String string2 = floatLabelTextField4.getContext().getString(e.regex_city_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        floatLabelTextField4.addFilter(new h(string2));
        floatLabelTextField4.addFilter(new InputFilter.LengthFilter(countryConfig.getCityLimit()));
        j(countryConfig);
        h(countryConfig);
        g(countryConfig);
        l(countryConfig);
        m(countryConfig);
        InternationalPhoneNumbersView internationalPhoneNumbersView = this.internationalPhoneNumbersView;
        FloatLabelTextField mobileNumberField = internationalPhoneNumbersView.getMobileNumberField();
        mobileNumberField.addFilter(new InputFilter.LengthFilter(countryConfig.getPhoneLimit()));
        mobileNumberField.clearValidators();
        Context context = mobileNumberField.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.disney.wdpro.support.international_phone_numbers.e mobileNumberCountry = internationalPhoneNumbersView.getMobileNumberCountry();
        if (mobileNumberCountry == null || (countryCode = mobileNumberCountry.a()) == null) {
            countryCode = countryConfig.getCountryCode().getCountryCode();
        }
        mobileNumberField.addValidator(mr.e.a(context, countryCode));
    }

    private final void g(lr.a countryConfig) {
        FloatLabelTextField floatLabelTextField = this.binding.txtCounty;
        String string = floatLabelTextField.getContext().getString(e.regex_state_valid_chars);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        floatLabelTextField.addFilter(new h(string));
        floatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getStateProvidenceCountyLimit()));
        if (!countryConfig.getIsCountyFieldVisible()) {
            floatLabelTextField.setVisibility(8);
        } else {
            floatLabelTextField.setVisibility(0);
            floatLabelTextField.setIsNotValidShownOnFocus(false);
        }
    }

    private final void h(lr.a countryConfig) {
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
                AddressFormView.i(canadaProvincePickerTextField, view, z);
            }
        });
        Intrinsics.checkNotNull(canadaProvincePickerTextField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(CanadaProvincePickerTextField canadaProvincePickerTextField, View view, boolean z) {
        canadaProvincePickerTextField.displayValidationStatus();
    }

    private final void j(lr.a countryConfig) {
        this.binding.txtState.getEditText().removeTextChangedListener(this.addressChangeListener);
        if (countryConfig.getIsStateFieldVisible()) {
            this.binding.txtState.setVisibility(0);
            this.fieldsToValidate.add(this.binding.txtState);
            this.binding.txtState.getEditText().addTextChangedListener(this.addressChangeListener);
        } else {
            this.binding.txtState.setVisibility(8);
            this.fieldsToValidate.remove(this.binding.txtState);
        }
        if (Intrinsics.areEqual(s(countryConfig.getCountryCode().getCountryCode()), Locale.US)) {
            final AbstractFloatLabelTextField abstractFloatLabelTextField = this.binding.txtState;
            abstractFloatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
            abstractFloatLabelTextField.setErrorMessage(vr.b.a(abstractFloatLabelTextField.getContext().getString(e.us_state_code_validation_error)));
            abstractFloatLabelTextField.setEditTextOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.commons.address.ui.a
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddressFormView.k(abstractFloatLabelTextField, view, z);
                }
            });
        }
        this.binding.txtState.refreshFloatingLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(StatePickerTextField statePickerTextField, View view, boolean z) {
        statePickerTextField.displayValidationStatus();
        statePickerTextField.setIsNotValidShownOnFocus(z);
    }

    private final void l(lr.a countryConfig) {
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
        if (Intrinsics.areEqual(s(countryConfig.getCountryCode().getCountryCode()), Locale.US)) {
            return;
        }
        abstractFloatLabelTextField.setEmptyAllowed(true);
        abstractFloatLabelTextField.validate();
    }

    private final void m(lr.a countryConfig) {
        FloatLabelTextField floatLabelTextField = this.binding.txtZip;
        floatLabelTextField.addFilter(new g());
        floatLabelTextField.addFilter(new InputFilter.LengthFilter(countryConfig.getZipCodeLength()));
        floatLabelTextField.clearValidators();
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        floatLabelTextField.getEditText().removeTextChangedListener(this.postalCodeTextWatcher);
        floatLabelTextField.getEditText().removeTextChangedListener(this.validationTextWatcher);
        Locale localeS = s(countryConfig.getCountryCode().getCountryCode());
        if (Intrinsics.areEqual(localeS, Locale.US)) {
            this.fieldsToValidate.remove(this.binding.txtZip);
            this.fieldsToValidate.add(this.binding.txtZip);
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(e.regex_us_ca_postalcode)));
            floatLabelTextField.getEditText().setHint(vr.b.a(floatLabelTextField.getContext().getString(e.title_zip)));
            floatLabelTextField.setLabel(vr.b.a(floatLabelTextField.getContext().getString(e.title_zip)));
            floatLabelTextField.setErrorMessage(vr.b.a(floatLabelTextField.getContext().getString(e.zip_validation_error)));
        } else if (Intrinsics.areEqual(localeS, Locale.CANADA)) {
            floatLabelTextField.getEditText().setInputType(1);
            floatLabelTextField.getEditText().setHint(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_req)));
            floatLabelTextField.setLabel(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_req)));
            floatLabelTextField.setErrorMessage(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_validation_error)));
            floatLabelTextField.addFilter(new InputFilter.AllCaps());
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(e.regex_ca_postalcode)));
            EditText editText = floatLabelTextField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            this.postalCodeTextWatcher = new mr.b(editText, floatLabelTextField.getResources().getInteger(kr.c.max_postalcode_canada));
            floatLabelTextField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else if (Intrinsics.areEqual(localeS, Locale.UK)) {
            floatLabelTextField.getEditText().setInputType(1);
            floatLabelTextField.getEditText().setHint(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_req)));
            floatLabelTextField.setLabel(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_req)));
            floatLabelTextField.setErrorMessage(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_validation_error)));
            floatLabelTextField.addFilter(new InputFilter.AllCaps());
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(e.regex_uk_postalcode)));
            EditText editText2 = floatLabelTextField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "getEditText(...)");
            this.postalCodeTextWatcher = new i(editText2, floatLabelTextField.getResources().getInteger(kr.c.max_postalcode_uk));
            floatLabelTextField.getEditText().addTextChangedListener(this.postalCodeTextWatcher);
        } else {
            floatLabelTextField.getEditText().setInputType(1);
            floatLabelTextField.getEditText().setHint(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_req)));
            floatLabelTextField.setLabel(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_req)));
            floatLabelTextField.setErrorMessage(vr.b.a(floatLabelTextField.getContext().getString(e.postal_code_validation_error)));
            floatLabelTextField.addValidator(new d(floatLabelTextField.getResources().getString(e.regex_worldwide_postalcode)));
            floatLabelTextField.getEditText().addTextChangedListener(this.validationTextWatcher);
        }
        floatLabelTextField.refreshFloatingLabel();
    }

    private final void n() {
        sr.a aVar = this.binding;
        aVar.txtCounty.clearWithoutAnnouncingAccessibilityError();
        aVar.txtCanadaProvince.clearWithoutAnnouncingAccessibilityError();
        aVar.txtAddressLineFirst.clearWithoutAnnouncingAccessibilityError();
        aVar.txtAddressLineSecond.clearWithoutAnnouncingAccessibilityError();
        aVar.txtAddressLineThird.clearWithoutAnnouncingAccessibilityError();
        aVar.txtCity.clearWithoutAnnouncingAccessibilityError();
        aVar.txtState.clearWithoutAnnouncingAccessibilityError();
        aVar.txtTerritory.clearWithoutAnnouncingAccessibilityError();
        aVar.txtZip.clearWithoutAnnouncingAccessibilityError();
        this.internationalPhoneNumbersView.getMobileNumberField().clearWithoutAnnouncingAccessibilityError();
    }

    private final void o() {
        sr.a aVar = this.binding;
        aVar.txtAddressLineFirst.clearFilters();
        aVar.txtAddressLineSecond.clearFilters();
        aVar.txtAddressLineThird.clearFilters();
        aVar.txtZip.clearFilters();
        aVar.txtCity.clearFilters();
        aVar.txtTerritory.clearFilters();
        this.internationalPhoneNumbersView.getMobileNumberField().clearFilters();
        aVar.txtCounty.clearFilters();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        if (this.afterUsAddressError) {
            this.afterUsAddressError = false;
            sr.a aVar = this.binding;
            aVar.txtCity.displayValidationStatus();
            aVar.txtState.displayValidationStatus();
            aVar.txtZip.displayValidationStatus();
        }
    }

    private final Address r(String type) {
        ur.b bVar = (ur.b) this.binding.txtCountry.getSelectedEntry();
        if (bVar == null) {
            return null;
        }
        String code = bVar.getCode();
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
            f fVar = (f) this.binding.txtState.getSelectedEntry();
            addressBuilder.setStateOrProvince(fVar != null ? fVar.getCode() : null);
        } else if (StringsKt.equals(Locale.CANADA.getCountry(), code, true)) {
            State state = (State) this.binding.txtCanadaProvince.getSelectedEntry();
            addressBuilder.setStateOrProvince(state != null ? state.getCode() : null);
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

    private final Locale s(String countryCode) {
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

    private final void setFloatLabelTextFieldStyle(AbstractFloatLabelTextField floatLabelTextField) {
        floatLabelTextField.setEditTextStyle(kr.f.TWDCFont_Light_B2_D);
        floatLabelTextField.setLabelStyle(kr.f.TWDCFont_Light_C2_L);
    }

    private final boolean t() {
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
    public final void u() {
    }

    public final Address getAddress() {
        return q("BILLING");
    }

    public final j getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    protected final sr.a getBinding() {
        return this.binding;
    }

    public String getCountryCode() {
        ur.b bVar = (ur.b) this.binding.txtCountry.getSelectedEntry();
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public final Collection<AbstractFloatLabelTextField> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    public final Address q(String type) {
        if (t()) {
            return r(type);
        }
        return null;
    }

    public final void setAddressChangeListener(c changeListener) {
        Intrinsics.checkNotNullParameter(changeListener, "changeListener");
    }

    public final void setAnalyticsHelper(j jVar) {
        this.analyticsHelper = jVar;
    }

    public final void setCountryField(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.binding.txtCountry.setSelectedCountryByCode(countryCode);
        v(countryCode);
    }

    protected void v(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        f(this.addressCountryConfigProvider.getCountryConfigByCode(countryCode));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AddressFormView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        sr.a aVarB = sr.a.b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        this.addressChangeListener = new b();
        CountryPickerTextField countryPickerTextField = aVarB.txtCountry;
        countryPickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        countryPickerTextField.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.eservices_ui.commons.address.ui.c
            public final void a(Object obj) {
                AddressFormView.b(this.a, obj);
            }
        });
        Intrinsics.checkNotNull(countryPickerTextField);
        setFloatLabelTextFieldStyle(countryPickerTextField);
        FloatLabelTextField floatLabelTextField = aVarB.txtAddressLineFirst;
        floatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        floatLabelTextField.addValidator(new d(context.getString(e.regex_empty_or_at_least_one_letter)));
        floatLabelTextField.getEditText().setInputType(8193);
        Intrinsics.checkNotNull(floatLabelTextField);
        setFloatLabelTextFieldStyle(floatLabelTextField);
        FloatLabelTextField floatLabelTextField2 = aVarB.txtAddressLineSecond;
        floatLabelTextField2.addValidator(new d(context.getString(e.regex_empty_or_at_least_one_letter)));
        Intrinsics.checkNotNull(floatLabelTextField2);
        setFloatLabelTextFieldStyle(floatLabelTextField2);
        FloatLabelTextField floatLabelTextField3 = aVarB.txtAddressLineThird;
        Intrinsics.checkNotNull(floatLabelTextField3);
        setFloatLabelTextFieldStyle(floatLabelTextField3);
        FloatLabelTextField floatLabelTextField4 = aVarB.txtCity;
        floatLabelTextField4.addValidator(new com.disney.wdpro.support.input.validation.b());
        d dVar = new d(context.getString(e.regex_city_min_char));
        dVar.setErrorMessage(vr.b.a(context.getString(e.reg_city_name_min_char)));
        floatLabelTextField4.addValidator(dVar);
        Intrinsics.checkNotNull(floatLabelTextField4);
        setFloatLabelTextFieldStyle(floatLabelTextField4);
        StatePickerTextField statePickerTextField = aVarB.txtState;
        statePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        statePickerTextField.setEditTextStyle(kr.f.TWDCFont_Light_B2_D);
        statePickerTextField.setLabelStyle(kr.f.TWDCFont_Light_C2_L);
        CanadaProvincePickerTextField canadaProvincePickerTextField = aVarB.txtCanadaProvince;
        canadaProvincePickerTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
        Intrinsics.checkNotNull(canadaProvincePickerTextField);
        setFloatLabelTextFieldStyle(canadaProvincePickerTextField);
        FloatLabelTextField floatLabelTextField5 = aVarB.txtCounty;
        Intrinsics.checkNotNull(floatLabelTextField5);
        setFloatLabelTextFieldStyle(floatLabelTextField5);
        FloatLabelTextField floatLabelTextField6 = aVarB.txtTerritory;
        Intrinsics.checkNotNull(floatLabelTextField6);
        setFloatLabelTextFieldStyle(floatLabelTextField6);
        FloatLabelTextField floatLabelTextField7 = aVarB.txtZip;
        floatLabelTextField7.getEditText().setInputType(3);
        floatLabelTextField7.getEditText().setFilters(new InputFilter[]{new g()});
        Intrinsics.checkNotNull(floatLabelTextField7);
        setFloatLabelTextFieldStyle(floatLabelTextField7);
        InternationalPhoneNumbersView internationalPhoneNumbersView = aVarB.internationalFormView;
        Intrinsics.checkNotNullExpressionValue(internationalPhoneNumbersView, "internationalFormView");
        internationalPhoneNumbersView.g(false);
        internationalPhoneNumbersView.f(false);
        internationalPhoneNumbersView.h(false);
        Resources resources = internationalPhoneNumbersView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        internationalPhoneNumbersView.e(mr.f.a(resources), context.getString(e.country_code));
        internationalPhoneNumbersView.a(this.addressChangeListener);
        this.internationalPhoneNumbersView = internationalPhoneNumbersView;
        this.validationTextWatcher = new a();
        AbstractFloatLabelTextField abstractFloatLabelTextField = aVarB.txtCountry;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField, "txtCountry");
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = aVarB.txtAddressLineFirst;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField2, "txtAddressLineFirst");
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = aVarB.txtAddressLineSecond;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField3, "txtAddressLineSecond");
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = aVarB.txtAddressLineThird;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField4, "txtAddressLineThird");
        AbstractFloatLabelTextField abstractFloatLabelTextField5 = aVarB.txtCity;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField5, "txtCity");
        AbstractFloatLabelTextField abstractFloatLabelTextField6 = aVarB.txtZip;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField6, "txtZip");
        AbstractFloatLabelTextField abstractFloatLabelTextField7 = aVarB.txtState;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelTextField7, "txtState");
        LinkedHashSet<AbstractFloatLabelTextField> linkedHashSetLinkedSetOf = SetsKt.linkedSetOf(new AbstractFloatLabelTextField[]{abstractFloatLabelTextField, abstractFloatLabelTextField2, abstractFloatLabelTextField3, abstractFloatLabelTextField4, abstractFloatLabelTextField5, abstractFloatLabelTextField6, abstractFloatLabelTextField7});
        Iterator<T> it = linkedHashSetLinkedSetOf.iterator();
        while (it.hasNext()) {
            ((AbstractFloatLabelTextField) it.next()).getEditText().addTextChangedListener(this.addressChangeListener);
        }
        this.fieldsToValidate = linkedHashSetLinkedSetOf;
        this.addressCountryConfigProvider = new lr.c();
    }

    public /* synthetic */ AddressFormView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
