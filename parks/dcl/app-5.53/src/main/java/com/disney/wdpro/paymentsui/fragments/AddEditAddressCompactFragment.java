package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.State;
import com.disney.wdpro.paymentsui.utils.AbstractLabelExtensionsKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.input.filter.LettersOnlyInputFilter;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddEditAddressCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006*\u0003PSV\u0018\u0000 Y2\u00020\u0001:\u0002YZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010)J-\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "", "isPostalRequiredForSelectedCountry", "()Z", "", "inject", "updateCurrentAddress", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "country", "changeAddressCountry", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)V", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;)V", "Landroid/view/View;", "view", "addErrorIconToFields", "(Landroid/view/View;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "updateAddressFields", "(Lcom/disney/wdpro/payments/models/Address;)V", "loadStates", "(Lcom/disney/wdpro/payments/models/SubContent/Country;Lcom/disney/wdpro/payments/models/Address;)V", "", "Lcom/disney/wdpro/payments/models/SubContent/State;", "stateList", "Landroid/widget/ArrayAdapter;", "getAdapterWithHintOnLastPosition", "([Lcom/disney/wdpro/payments/models/SubContent/State;)Landroid/widget/ArrayAdapter;", "fullAddress", "()Lcom/disney/wdpro/payments/models/Address;", "", "getStateLabel", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)Ljava/lang/String;", "getStateError", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "onPaymentAddNewAddressNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Landroid/text/InputFilter$LengthFilter;", "standardFilterLength", "Landroid/text/InputFilter$LengthFilter;", "initialEdit", "Z", "com/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$cityFilter$1", "cityFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$cityFilter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$canadaPostalCodeFormatter$1", "canadaPostalCodeFormatter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$canadaPostalCodeFormatter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$zipCodeFilter$1", "zipCodeFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$zipCodeFilter$1;", "Companion", "OnPaymentAddNewAddressNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class AddEditAddressCompactFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private CreditCardEntryViewModel creditCardEntryViewModel;
    private OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final InputFilter.LengthFilter standardFilterLength = new InputFilter.LengthFilter(30);
    private boolean initialEdit = true;
    private final AddEditAddressCompactFragment$cityFilter$1 cityFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$cityFilter$1
        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-' || c == '.';
        }
    };
    private final AddEditAddressCompactFragment$canadaPostalCodeFormatter$1 canadaPostalCodeFormatter = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$canadaPostalCodeFormatter$1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            String strValueOf = String.valueOf(s);
            if (strValueOf.length() <= 3 || StringsKt.contains$default(strValueOf, " ", false, 2, (Object) null)) {
                return;
            }
            ((ShopDisneyFloatLabelTextField) this.this$0._$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().getText().insert(3, " ");
        }
    };
    private final AddEditAddressCompactFragment$zipCodeFilter$1 zipCodeFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$zipCodeFilter$1
        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || Character.isDigit(c) || c == ' ' || c == '-';
        }
    };

    /* JADX INFO: compiled from: AddEditAddressCompactFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "", "onSaveAddress", "", "updatePaymentHeader", "title", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentAddNewAddressNavigationListener {
        void onSaveAddress();

        void updatePaymentHeader(String title);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getPayViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final ViewModelProvider.Factory getViewModelFactory() throws UninitializedPropertyAccessException {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: compiled from: AddEditAddressCompactFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$Companion;", "", "()V", "ADDRESS_TO_EDIT_KEY", "", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;", "address", "Lcom/disney/wdpro/payments/models/Address;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AddEditAddressCompactFragment newInstance(Address address) {
            AddEditAddressCompactFragment addEditAddressCompactFragment = new AddEditAddressCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("ADDRESS_TO_EDIT_KEY", address);
            addEditAddressCompactFragment.setArguments(bundle);
            return addEditAddressCompactFragment;
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditAdrFrag", AddEditAddressCompactFragment.class.getName());
        return inflater.inflate(R.layout.fragment_add_edit_address_compact, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityCreated(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, UninitializedPropertyAccessException {
        String string;
        Unit unit;
        Country country;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        Bundle arguments = getArguments();
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        Object[] objArr = 0;
        Serializable serializable = arguments != null ? arguments.getSerializable("ADDRESS_TO_EDIT_KEY") : null;
        final Address address = serializable instanceof Address ? (Address) serializable : null;
        final View view = getView();
        if (view != null) {
            ((Button) view.findViewById(R.id.saveBillingAddress)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    AddEditAddressCompactFragment.onActivityCreated$lambda$9$lambda$0(this.f$0, address, view2);
                }
            });
            addErrorIconToFields(view);
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineOneField)).addFilter(this.standardFilterLength);
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineTwoField)).addFilter(this.standardFilterLength);
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineOneField)).addValidator(new Validator() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$$ExternalSyntheticLambda1
                public final boolean validate(String str) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$9$lambda$1(str);
                }
            });
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineTwoField)).addValidator(new Validator() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$$ExternalSyntheticLambda2
                public final boolean validate(String str) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$9$lambda$2(str);
                }
            });
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditCityField)).addFilter(new InputFilter.LengthFilter(28));
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditCityField)).addFilter(this.cityFilter);
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditCityField);
            final String string2 = getString(R.string.payment_city_length_error);
            shopDisneyFloatLabelTextField.addValidator(new AbstractValidator(string2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$4
                public boolean validate(String input) {
                    int length;
                    return input != null && 2 <= (length = input.length()) && length < 29;
                }
            });
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(10));
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            int i = R.layout.inspire_spinner_layout;
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel2 = null;
            }
            ArrayAdapter arrayAdapter = new ArrayAdapter((Context) fragmentActivityRequireActivity, i, (Object[]) creditCardEntryViewModel2.getCountryList());
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            ((Spinner) view.findViewById(R.id.creditCountryPickerField)).setAdapter((SpinnerAdapter) arrayAdapter);
            if (isPostalRequiredForSelectedCountry()) {
                List<Validator> validators = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditPostalCodeField)).getValidators();
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel3 = null;
                }
                validators.add(creditCardEntryViewModel3.getPostalCodeValidator());
            }
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel4 = null;
            }
            creditCardEntryViewModel4.getValidAddress().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$$ExternalSyntheticLambda3
                public final void onChanged(Object obj) {
                    AddEditAddressCompactFragment.onActivityCreated$lambda$9$lambda$4(view, (Boolean) obj);
                }
            });
            if (address != null) {
                string = getString(R.string.payment_edit_billing_address);
            } else {
                string = getString(R.string.payment_add_new_address);
            }
            Intrinsics.checkNotNullExpressionValue(string, "if (originalAddress != n…ew_address)\n            }");
            OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener = this.onPaymentAddNewAddressNavigationListener;
            if (onPaymentAddNewAddressNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
                onPaymentAddNewAddressNavigationListener = null;
            }
            onPaymentAddNewAddressNavigationListener.updatePaymentHeader(string);
            ((Spinner) view.findViewById(R.id.creditCountryPickerField)).setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$6
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view2, int position, long id) throws UninitializedPropertyAccessException {
                    Object next;
                    Country country2;
                    Object selectedItem = ((Spinner) view.findViewById(R.id.creditCountryPickerField)).getSelectedItem();
                    Intrinsics.checkNotNull(selectedItem, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
                    Country country3 = (Country) selectedItem;
                    List<Country> countries = CardValidator.INSTANCE.getAddressData().getCountries();
                    Intrinsics.checkNotNullExpressionValue(countries, "CardValidator.addressData.countries");
                    Iterator<T> it = countries.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        country2 = (Country) next;
                        if (Intrinsics.areEqual(country2.getName(), country3.getName())) {
                            break;
                        }
                    } while (!Intrinsics.areEqual(country2.getIso2(), country3.getIso2()));
                    Country country4 = (Country) next;
                    if (country4 != null) {
                        AddEditAddressCompactFragment addEditAddressCompactFragment = this;
                        addEditAddressCompactFragment.changeAddressCountry(country4);
                        addEditAddressCompactFragment.updateCurrentAddress();
                        addEditAddressCompactFragment.initialEdit = false;
                    }
                }
            });
            ((Spinner) view.findViewById(R.id.creditStatePickerField)).setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$7
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view2, int position, long id) throws UninitializedPropertyAccessException {
                    Object selectedItem = ((Spinner) view.findViewById(R.id.creditStatePickerField)).getSelectedItem();
                    if ((selectedItem instanceof State ? (State) selectedItem : null) != null) {
                        this.updateCurrentAddress();
                    }
                }
            });
            if (address != null) {
                updateAddressFields(address);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel5 = null;
                }
                Country[] countryList = creditCardEntryViewModel5.getCountryList();
                int length = countryList.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        country = null;
                        break;
                    }
                    country = countryList[i2];
                    if (Intrinsics.areEqual(country.getIso2(), Locale.US.getCountry())) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (country == null) {
                    CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
                    if (creditCardEntryViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                        creditCardEntryViewModel6 = null;
                    }
                    country = creditCardEntryViewModel6.getCountryList()[0];
                }
                Spinner spinner = (Spinner) view.findViewById(R.id.creditCountryPickerField);
                CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel7 = null;
                }
                spinner.setSelection(ArraysKt.indexOf(creditCardEntryViewModel7.getCountryList(), country), false);
                changeAddressCountry(country);
            }
            EditText editText = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineOneField)).getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "creditAddressLineOneField.editText");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) throws UninitializedPropertyAccessException {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) throws UninitializedPropertyAccessException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineOneField)).setContentDescription(new Regex("[0-9](?!$)").replace(it, "$0 "));
                    this.updateCurrentAddress();
                }
            });
            EditText editText2 = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineTwoField)).getEditText();
            Intrinsics.checkNotNullExpressionValue(editText2, "creditAddressLineTwoField.editText");
            EditTextExtensionsKt.afterTextChanged(editText2, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$11
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) throws UninitializedPropertyAccessException {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) throws UninitializedPropertyAccessException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.updateCurrentAddress();
                }
            });
            EditText editText3 = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditCityField)).getEditText();
            Intrinsics.checkNotNullExpressionValue(editText3, "creditCityField.editText");
            EditTextExtensionsKt.afterTextChanged(editText3, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$12
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) throws UninitializedPropertyAccessException {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) throws UninitializedPropertyAccessException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.updateCurrentAddress();
                }
            });
            EditText editText4 = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditStateField)).getEditText();
            Intrinsics.checkNotNullExpressionValue(editText4, "creditStateField.editText");
            EditTextExtensionsKt.afterTextChanged(editText4, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$13
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) throws UninitializedPropertyAccessException {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) throws UninitializedPropertyAccessException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.updateCurrentAddress();
                }
            });
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditStateField);
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (cardValidator.getErrorFromCopy("state", "maxLengthDynamic") == null) {
                final Object[] objArr2 = objArr == true ? 1 : 0;
                shopDisneyFloatLabelTextField2.addValidator(new AbstractValidator(objArr2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$14
                    public boolean validate(String input) {
                        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditStateField)).setErrorMessage(((AbstractValidator) this).errorMessage);
                        if (input == null) {
                            return false;
                        }
                        CardValidator.INSTANCE.getValidatorRules();
                        throw null;
                    }
                });
                EditText editText5 = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditPostalCodeField)).getEditText();
                Intrinsics.checkNotNullExpressionValue(editText5, "creditPostalCodeField.editText");
                EditTextExtensionsKt.afterTextChanged(editText5, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$onActivityCreated$1$15
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) throws UninitializedPropertyAccessException {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String it) throws UninitializedPropertyAccessException {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditPostalCodeField)).setContentDescription(new Regex("[0-9](?!$)").replace(it, "$0 "));
                        this.updateCurrentAddress();
                    }
                });
                Button button = (Button) view.findViewById(R.id.saveBillingAddress);
                CreditCardEntryViewModel creditCardEntryViewModel8 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel = creditCardEntryViewModel8;
                }
                button.setEnabled(creditCardEntryViewModel.isValidAddress(address));
                return;
            }
            cardValidator.getValidatorRules();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$9$lambda$0(AddEditAddressCompactFragment this$0, Address address, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Address addressFullAddress = this$0.fullAddress();
        PaymentViewModel paymentViewModel = this$0.paymentViewModel;
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.saveAddress(addressFullAddress, address);
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddressIfNeeded(addressFullAddress, address);
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener2 = this$0.onPaymentAddNewAddressNavigationListener;
        if (onPaymentAddNewAddressNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
        } else {
            onPaymentAddNewAddressNavigationListener = onPaymentAddNewAddressNavigationListener2;
        }
        onPaymentAddNewAddressNavigationListener.onSaveAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityCreated$lambda$9$lambda$1(String str) {
        return CardValidator.INSTANCE.validateAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityCreated$lambda$9$lambda$2(String str) {
        return CardValidator.INSTANCE.validateOtherAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$9$lambda$4(View this_apply, Boolean bool) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (bool != null) {
            ((Button) this_apply.findViewById(R.id.saveBillingAddress)).setEnabled(bool.booleanValue());
        }
    }

    private final boolean isPostalRequiredForSelectedCountry() {
        Object selectedItem = ((Spinner) _$_findCachedViewById(R.id.creditCountryPickerField)).getSelectedItem();
        Country country = selectedItem instanceof Country ? (Country) selectedItem : null;
        if (country != null) {
            return country.isPostalRequired();
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void inject() throws UninitializedPropertyAccessException {
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.creditCardEntryViewModel = (CreditCardEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(CreditCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
        OnPaymentAddNewAddressNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentAddNewAddressNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentAddNewAddressNavigationListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof OnPaymentAddNewAddressNavigationListener) {
            OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListenerRequireActivity = requireActivity();
            if (onPaymentAddNewAddressNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener");
            }
            parentFragment = onPaymentAddNewAddressNavigationListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + OnPaymentAddNewAddressNavigationListener.class.getSimpleName());
        }
        this.onPaymentAddNewAddressNavigationListener = parentFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateCurrentAddress() throws UninitializedPropertyAccessException {
        Button button = (Button) _$_findCachedViewById(R.id.saveBillingAddress);
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        button.setEnabled(creditCardEntryViewModel.isValidAddress(fullAddress()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void changeAddressCountry(Country country) throws UninitializedPropertyAccessException {
        CardValidator.INSTANCE.setCountry(country);
        if (!this.initialEdit) {
            ShopDisneyFloatLabelTextField creditAddressLineOneField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineOneField);
            Intrinsics.checkNotNullExpressionValue(creditAddressLineOneField, "creditAddressLineOneField");
            clearFloatingLabel(creditAddressLineOneField);
            ShopDisneyFloatLabelTextField creditAddressLineTwoField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField);
            Intrinsics.checkNotNullExpressionValue(creditAddressLineTwoField, "creditAddressLineTwoField");
            clearFloatingLabel(creditAddressLineTwoField);
            ShopDisneyFloatLabelTextField creditCityField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditCityField);
            Intrinsics.checkNotNullExpressionValue(creditCityField, "creditCityField");
            clearFloatingLabel(creditCityField);
            ShopDisneyFloatLabelTextField creditStateField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField);
            Intrinsics.checkNotNullExpressionValue(creditStateField, "creditStateField");
            clearFloatingLabel(creditStateField);
            ShopDisneyFloatLabelTextField creditPostalCodeField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField);
            Intrinsics.checkNotNullExpressionValue(creditPostalCodeField, "creditPostalCodeField");
            clearFloatingLabel(creditPostalCodeField);
        }
        ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().removeTextChangedListener(this.canadaPostalCodeFormatter);
        ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).clearFilters();
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            if (!country.isPostalRequired()) {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_zip_code_label_not_required));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(true);
            } else {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(false);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_zip_code_empty_error));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_zip_code_label));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(5));
            }
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(2);
        } else if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            if (!country.isPostalRequired()) {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label_not_required));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(true);
            } else {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(false);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_postal_code_empty_error));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(this.zipCodeFilter);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(8));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.AllCaps());
            }
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(1);
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().addTextChangedListener(this.canadaPostalCodeFormatter);
        } else if (Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
            if (!country.isPostalRequired()) {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label_not_required));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(true);
            } else {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(false);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_postal_code_empty_error));
            }
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(1);
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(8));
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.AllCaps());
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(this.zipCodeFilter);
        } else {
            if (!country.isPostalRequired()) {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label_not_required));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(true);
            } else {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setEmptyAllowed(false);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setLabel(getString(R.string.payment_postal_code_label));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).setErrorMessage(getString(R.string.payment_postal_code_empty_error));
            }
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(new InputFilter.LengthFilter(10));
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).addFilter(this.zipCodeFilter);
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText().setInputType(1);
        }
        loadStates(country, fullAddress());
    }

    private final void clearFloatingLabel(ShopDisneyFloatLabelTextField input) {
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
    }

    private final void addErrorIconToFields(View view) throws IllegalAccessException, NoSuchFieldException {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditStateField);
        Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField, "view.creditStateField");
        AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField, R.drawable.error_icon);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineOneField);
        Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField2, "view.creditAddressLineOneField");
        AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField2, R.drawable.error_icon);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditAddressLineTwoField);
        Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField3, "view.creditAddressLineTwoField");
        AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField3, R.drawable.error_icon);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditCityField);
        Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField4, "view.creditCityField");
        AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField4, R.drawable.error_icon);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.creditPostalCodeField);
        Intrinsics.checkNotNullExpressionValue(shopDisneyFloatLabelTextField5, "view.creditPostalCodeField");
        AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField5, R.drawable.error_icon);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void updateAddressFields(Address address) throws UninitializedPropertyAccessException {
        Country country;
        State state;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineOneField);
        if (shopDisneyFloatLabelTextField != null) {
            shopDisneyFloatLabelTextField.setText(address.getAddressLine1());
        }
        EditText editText = ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineOneField)).getEditText();
        String addressLine1 = address.getAddressLine1();
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        editText.setContentDescription(addressLine1 != null ? new Regex("[0-9](?!$)").replace(addressLine1, "$0 ") : null);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField);
        if (shopDisneyFloatLabelTextField2 != null) {
            shopDisneyFloatLabelTextField2.setText(address.getAddressLine2());
        }
        EditText editText2 = ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField)).getEditText();
        String addressLine2 = address.getAddressLine2();
        editText2.setContentDescription(addressLine2 != null ? new Regex("[0-9](?!$)").replace(addressLine2, "$0 ") : null);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditCityField);
        if (shopDisneyFloatLabelTextField3 != null) {
            shopDisneyFloatLabelTextField3.setText(address.getCity());
        }
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField);
        if (shopDisneyFloatLabelTextField4 != null) {
            shopDisneyFloatLabelTextField4.setText(address.getPostalCode());
        }
        EditText editText3 = ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField)).getEditText();
        String postalCode = address.getPostalCode();
        editText3.setContentDescription(postalCode != null ? new Regex("[0-9](?!$)").replace(postalCode, "$0 ") : null);
        CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel2 = null;
        }
        Country[] countryList = creditCardEntryViewModel2.getCountryList();
        int length = countryList.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                country = null;
                break;
            }
            country = countryList[i2];
            if (Intrinsics.areEqual(country.getName(), address.getCountry()) || Intrinsics.areEqual(country.getIso2(), address.getCountry())) {
                break;
            } else {
                i2++;
            }
        }
        if (country != null) {
            Spinner spinner = (Spinner) _$_findCachedViewById(R.id.creditCountryPickerField);
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            spinner.setSelection(ArraysKt.indexOf(creditCardEntryViewModel3.getCountryList(), country));
            loadStates(country, address);
        }
        if (((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).getVisibility() == 0) {
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).setText(address.getStateProvince());
            return;
        }
        if (country != null) {
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel4 = null;
            }
            State[] states = creditCardEntryViewModel4.getStates(country);
            int length2 = states.length;
            while (true) {
                if (i >= length2) {
                    state = null;
                    break;
                }
                state = states[i];
                if (Intrinsics.areEqual(state.getName(), address.getStateProvince()) || Intrinsics.areEqual(state.getCode(), address.getStateProvince())) {
                    break;
                } else {
                    i++;
                }
            }
            if (state != null) {
                Spinner spinner2 = (Spinner) _$_findCachedViewById(R.id.creditStatePickerField);
                CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel = creditCardEntryViewModel5;
                }
                spinner2.setSelection(ArraysKt.indexOf(creditCardEntryViewModel.getStates(country), state));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadStates(Country country, Address address) throws UninitializedPropertyAccessException {
        int count;
        String stateLabel = getStateLabel(country);
        String stateError = getStateError(country);
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        State state = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        State[] states = creditCardEntryViewModel.getStates(country);
        if (!(states.length == 0)) {
            ArrayAdapter<State> adapterWithHintOnLastPosition = getAdapterWithHintOnLastPosition(states);
            ((Spinner) _$_findCachedViewById(R.id.creditStatePickerField)).setAdapter((SpinnerAdapter) adapterWithHintOnLastPosition);
            for (State state2 : states) {
                if (Intrinsics.areEqual(state2.getName(), address.getStateProvince()) || Intrinsics.areEqual(state2.getCode(), address.getStateProvince())) {
                    state = state2;
                    break;
                }
            }
            if (state != null) {
                count = ArraysKt.indexOf(states, state);
            } else {
                count = adapterWithHintOnLastPosition.getCount();
            }
            ((Spinner) _$_findCachedViewById(R.id.creditStatePickerField)).setSelection(count);
            ((LinearLayout) _$_findCachedViewById(R.id.creditStatePickerLayout)).setVisibility(0);
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).setVisibility(8);
            return;
        }
        ((LinearLayout) _$_findCachedViewById(R.id.creditStatePickerLayout)).setVisibility(8);
        ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).setLabel(stateLabel);
        ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).setEmptyAllowed(true);
        ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).setErrorMessage(stateError);
        ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).setVisibility(0);
    }

    private final ArrayAdapter<State> getAdapterWithHintOnLastPosition(State[] stateList) {
        ArrayAdapter<State> arrayAdapter = new ArrayAdapter<State>(CollectionsKt.toList(CollectionsKt.plus((Collection<? extends State>) ArraysKt.toMutableList(stateList), new State("", ""))), requireActivity(), R.layout.inspire_spinner_layout) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.getAdapterWithHintOnLastPosition.1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public int getCount() {
                int count = super.getCount();
                return count > 0 ? count - 1 : count;
            }
        };
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return arrayAdapter;
    }

    private final Address fullAddress() {
        String code;
        String iso2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditPostalCodeField);
        String strValueOf = String.valueOf(shopDisneyFloatLabelTextField != null ? shopDisneyFloatLabelTextField.getText() : null);
        if (((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField)).getVisibility() == 0) {
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditStateField);
            code = String.valueOf(shopDisneyFloatLabelTextField2 != null ? shopDisneyFloatLabelTextField2.getText() : null);
        } else {
            Object selectedItem = ((Spinner) _$_findCachedViewById(R.id.creditStatePickerField)).getSelectedItem();
            State state = selectedItem instanceof State ? (State) selectedItem : null;
            String code2 = state != null ? state.getCode() : null;
            if (code2 == null || code2.length() == 0) {
                code = null;
            } else {
                Object selectedItem2 = ((Spinner) _$_findCachedViewById(R.id.creditStatePickerField)).getSelectedItem();
                Intrinsics.checkNotNull(selectedItem2, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.State");
                code = ((State) selectedItem2).getCode();
            }
        }
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineOneField);
        String strValueOf2 = String.valueOf(shopDisneyFloatLabelTextField3 != null ? shopDisneyFloatLabelTextField3.getText() : null);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditAddressLineTwoField);
        String strValueOf3 = String.valueOf(shopDisneyFloatLabelTextField4 != null ? shopDisneyFloatLabelTextField4.getText() : null);
        if (((Spinner) _$_findCachedViewById(R.id.creditCountryPickerField)).getSelectedItem() == null) {
            iso2 = null;
        } else {
            Object selectedItem3 = ((Spinner) _$_findCachedViewById(R.id.creditCountryPickerField)).getSelectedItem();
            Intrinsics.checkNotNull(selectedItem3, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            iso2 = ((Country) selectedItem3).getIso2();
        }
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5 = (ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.creditCityField);
        return new Address(strValueOf, code, strValueOf2, strValueOf3, iso2, String.valueOf(shopDisneyFloatLabelTextField5 != null ? shopDisneyFloatLabelTextField5.getText() : null));
    }

    private final String getStateLabel(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            String string = getString(R.string.payment_state);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_state)");
            return string;
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            String string2 = getString(R.string.payment_province);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payment_province)");
            return string2;
        }
        if (Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
            String string3 = getString(R.string.payment_county);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_county)");
            return string3;
        }
        String string4 = getString(R.string.payment_territory);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.payment_territory)");
        return string4;
    }

    private final String getStateError(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            String string = getString(R.string.payment_state_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_state_error)");
            return string;
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            String string2 = getString(R.string.payment_province_error);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payment_province_error)");
            return string2;
        }
        if (!Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
            return "";
        }
        String string3 = getString(R.string.payment_county_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_county_error)");
        return string3;
    }
}
