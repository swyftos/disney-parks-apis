package com.disney.wdpro.paymentsui.fragments;

import android.R;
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
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.SubContent.AddressData;
import com.disney.wdpro.payments.models.SubContent.Country;
import com.disney.wdpro.payments.models.SubContent.State;
import com.disney.wdpro.payments.models.SubContent.ValidationItem;
import com.disney.wdpro.payments.models.SubContent.ValidationObj;
import com.disney.wdpro.payments.models.SubContent.ValidationRules;
import com.disney.wdpro.payments.models.SubContent.ValidationSet;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.utils.AbstractLabelExtensionsKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000±\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\t*\u0003RUX\u0018\u0000 ^2\u00020\u0001:\u0002^_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0003J-\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u0004\u0018\u0001038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006`"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "isPostalRequiredForSelectedCountry", "()Z", "", "inject", "updateCurrentAddress", "Lcom/disney/wdpro/payments/models/SubContent/Country;", "country", "changeAddressCountry", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)V", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;)V", "addErrorIconToFields", "Lcom/disney/wdpro/payments/models/Address;", "address", "updateAddressFields", "(Lcom/disney/wdpro/payments/models/Address;)V", "loadStates", "(Lcom/disney/wdpro/payments/models/SubContent/Country;Lcom/disney/wdpro/payments/models/Address;)V", "", "Lcom/disney/wdpro/payments/models/SubContent/State;", "stateList", "Landroid/widget/ArrayAdapter;", "getAdapterWithHintOnLastPosition", "([Lcom/disney/wdpro/payments/models/SubContent/State;)Landroid/widget/ArrayAdapter;", "fullAddress", "()Lcom/disney/wdpro/payments/models/Address;", "", "getStateLabel", "(Lcom/disney/wdpro/payments/models/SubContent/Country;)Ljava/lang/String;", "getStateError", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lrm/f;", "_binding", "Lrm/f;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "onPaymentAddNewAddressNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Landroid/text/InputFilter$LengthFilter;", "standardFilterLength", "Landroid/text/InputFilter$LengthFilter;", "initialEdit", "Z", "com/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$cityFilter$1", "cityFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$cityFilter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$canadaPostalCodeFormatter$1", "canadaPostalCodeFormatter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$canadaPostalCodeFormatter$1;", "com/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$zipCodeFilter$1", "zipCodeFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$zipCodeFilter$1;", "getBinding", "()Lrm/f;", "binding", "Companion", "OnPaymentAddNewAddressNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditAddressCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditAddressCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n*L\n1#1,514:1\n1#2:515\n52#3:516\n52#3:517\n25#3,11:518\n*S KotlinDebug\n*F\n+ 1 AddEditAddressCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment\n*L\n231#1:516\n232#1:517\n233#1:518,11\n*E\n"})
public final class AddEditAddressCompactFragment extends com.disney.wdpro.commons.f {

    @NotNull
    private static final String ADDRESS_TO_EDIT_KEY = "ADDRESS_TO_EDIT_KEY";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.f _binding;
    private CreditCardEntryViewModel creditCardEntryViewModel;
    private OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @NotNull
    private final InputFilter.LengthFilter standardFilterLength = new InputFilter.LengthFilter(30);
    private boolean initialEdit = true;

    @NotNull
    private final AddEditAddressCompactFragment$cityFilter$1 cityFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$cityFilter$1
        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-' || c == '.';
        }
    };

    @NotNull
    private final AddEditAddressCompactFragment$canadaPostalCodeFormatter$1 canadaPostalCodeFormatter = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$canadaPostalCodeFormatter$1
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            rm.f fVar;
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
            EditText editText;
            Editable text;
            String strValueOf = String.valueOf(s);
            if (strValueOf.length() <= 3 || StringsKt.contains$default(strValueOf, " ", false, 2, (Object) null) || (fVar = this.this$0.get_binding()) == null || (shopDisneyFloatLabelTextField = fVar.creditPostalCodeField) == null || (editText = shopDisneyFloatLabelTextField.getEditText()) == null || (text = editText.getText()) == null) {
                return;
            }
            text.insert(3, " ");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    };

    @NotNull
    private final AddEditAddressCompactFragment$zipCodeFilter$1 zipCodeFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment$zipCodeFilter$1
        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || Character.isDigit(c) || c == ' ' || c == '-';
        }
    };

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$Companion;", "", "<init>", "()V", AddEditAddressCompactFragment.ADDRESS_TO_EDIT_KEY, "", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;", "address", "Lcom/disney/wdpro/payments/models/Address;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AddEditAddressCompactFragment newInstance(@Nullable Address address) {
            AddEditAddressCompactFragment addEditAddressCompactFragment = new AddEditAddressCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(AddEditAddressCompactFragment.ADDRESS_TO_EDIT_KEY, address);
            addEditAddressCompactFragment.setArguments(bundle);
            return addEditAddressCompactFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J$\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$OnPaymentAddNewAddressNavigationListener;", "", "onSaveAddress", "", "updatePaymentHeader", "title", "", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentAddNewAddressNavigationListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void updatePaymentHeader(@NotNull OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "title");
                OnPaymentAddNewAddressNavigationListener.super.updatePaymentHeader(str);
            }
        }

        void onSaveAddress();

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        default void updatePaymentHeader(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    private final void addErrorIconToFields() throws IllegalAccessException, NoSuchFieldException {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        rm.f fVar = get_binding();
        if (fVar != null && (shopDisneyFloatLabelTextField5 = fVar.creditStateField) != null) {
            AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField5, com.disney.wdpro.d.error_icon);
        }
        rm.f fVar2 = get_binding();
        if (fVar2 != null && (shopDisneyFloatLabelTextField4 = fVar2.creditAddressLineOneField) != null) {
            AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField4, com.disney.wdpro.d.error_icon);
        }
        rm.f fVar3 = get_binding();
        if (fVar3 != null && (shopDisneyFloatLabelTextField3 = fVar3.creditAddressLineTwoField) != null) {
            AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField3, com.disney.wdpro.d.error_icon);
        }
        rm.f fVar4 = get_binding();
        if (fVar4 != null && (shopDisneyFloatLabelTextField2 = fVar4.creditCityField) != null) {
            AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField2, com.disney.wdpro.d.error_icon);
        }
        rm.f fVar5 = get_binding();
        if (fVar5 == null || (shopDisneyFloatLabelTextField = fVar5.creditPostalCodeField) == null) {
            return;
        }
        AbstractLabelExtensionsKt.addImageForError(shopDisneyFloatLabelTextField, com.disney.wdpro.d.error_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void changeAddressCountry(Country country) {
        rm.f fVar = get_binding();
        if (fVar == null || country == null) {
            return;
        }
        CardValidator.INSTANCE.setCountry(country);
        if (!this.initialEdit) {
            clearFloatingLabel(fVar.creditAddressLineOneField);
            clearFloatingLabel(fVar.creditAddressLineTwoField);
            clearFloatingLabel(fVar.creditCityField);
            clearFloatingLabel(fVar.creditStateField);
            clearFloatingLabel(fVar.creditPostalCodeField);
        }
        fVar.creditPostalCodeField.getEditText().removeTextChangedListener(this.canadaPostalCodeFormatter);
        fVar.creditPostalCodeField.clearFilters();
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            if (country.isPostalRequired()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_empty_error"));
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_label"));
                fVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(5));
            } else {
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.getEditText().setInputType(2);
        } else if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            if (country.isPostalRequired()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label"));
                fVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_empty_error"));
                fVar.creditPostalCodeField.addFilter((InputFilter) this.zipCodeFilter);
                fVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(8));
                fVar.creditPostalCodeField.addFilter(new InputFilter.AllCaps());
            } else {
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.getEditText().setInputType(1);
            fVar.creditPostalCodeField.getEditText().addTextChangedListener(this.canadaPostalCodeFormatter);
        } else if (Intrinsics.areEqual(iso2, Locale.UK.getCountry())) {
            if (country.isPostalRequired()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label"));
                fVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_empty_error"));
            } else {
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.getEditText().setInputType(1);
            fVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(8));
            fVar.creditPostalCodeField.addFilter(new InputFilter.AllCaps());
            fVar.creditPostalCodeField.addFilter((InputFilter) this.zipCodeFilter);
        } else {
            if (country.isPostalRequired()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label"));
                fVar.creditPostalCodeField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_empty_error"));
            } else {
                fVar.creditPostalCodeField.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_postal_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.addFilter(new InputFilter.LengthFilter(10));
            fVar.creditPostalCodeField.addFilter((InputFilter) this.zipCodeFilter);
            fVar.creditPostalCodeField.getEditText().setInputType(1);
        }
        loadStates(country, fullAddress());
    }

    private final void clearFloatingLabel(ShopDisneyFloatLabelTextField input) {
        boolean zIsEmptyAllowed = input != null ? input.isEmptyAllowed() : true;
        if (input != null) {
            input.setEmptyAllowed(true);
        }
        if (input != null) {
            input.clearWithoutAnnouncingAccessibilityError();
        }
        if (input != null) {
            input.displayValidationStatus();
        }
        if (input != null) {
            input.setEmptyAllowed(zIsEmptyAllowed);
        }
    }

    private final Address fullAddress() {
        String code;
        Spinner spinner;
        Spinner spinner2;
        String iso2;
        Spinner spinner3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        Spinner spinner4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField6;
        rm.f fVar = get_binding();
        String text = null;
        String strValueOf = String.valueOf((fVar == null || (shopDisneyFloatLabelTextField6 = fVar.creditPostalCodeField) == null) ? null : shopDisneyFloatLabelTextField6.getText());
        rm.f fVar2 = get_binding();
        if (fVar2 == null || (shopDisneyFloatLabelTextField4 = fVar2.creditStateField) == null || shopDisneyFloatLabelTextField4.getVisibility() != 0) {
            rm.f fVar3 = get_binding();
            Object selectedItem = (fVar3 == null || (spinner2 = fVar3.creditStatePickerField) == null) ? null : spinner2.getSelectedItem();
            State state = selectedItem instanceof State ? (State) selectedItem : null;
            String code2 = state != null ? state.getCode() : null;
            if (code2 == null || code2.length() == 0) {
                code = null;
            } else {
                rm.f fVar4 = get_binding();
                Object selectedItem2 = (fVar4 == null || (spinner = fVar4.creditStatePickerField) == null) ? null : spinner.getSelectedItem();
                Intrinsics.checkNotNull(selectedItem2, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.State");
                code = ((State) selectedItem2).getCode();
            }
        } else {
            rm.f fVar5 = get_binding();
            code = String.valueOf((fVar5 == null || (shopDisneyFloatLabelTextField5 = fVar5.creditStateField) == null) ? null : shopDisneyFloatLabelTextField5.getText());
        }
        rm.f fVar6 = get_binding();
        String strValueOf2 = String.valueOf((fVar6 == null || (shopDisneyFloatLabelTextField3 = fVar6.creditAddressLineOneField) == null) ? null : shopDisneyFloatLabelTextField3.getText());
        rm.f fVar7 = get_binding();
        String strValueOf3 = String.valueOf((fVar7 == null || (shopDisneyFloatLabelTextField2 = fVar7.creditAddressLineTwoField) == null) ? null : shopDisneyFloatLabelTextField2.getText());
        rm.f fVar8 = get_binding();
        if (((fVar8 == null || (spinner4 = fVar8.creditCountryPickerField) == null) ? null : spinner4.getSelectedItem()) == null) {
            iso2 = null;
        } else {
            rm.f fVar9 = get_binding();
            Object selectedItem3 = (fVar9 == null || (spinner3 = fVar9.creditCountryPickerField) == null) ? null : spinner3.getSelectedItem();
            Intrinsics.checkNotNull(selectedItem3, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            iso2 = ((Country) selectedItem3).getIso2();
        }
        rm.f fVar10 = get_binding();
        if (fVar10 != null && (shopDisneyFloatLabelTextField = fVar10.creditCityField) != null) {
            text = shopDisneyFloatLabelTextField.getText();
        }
        return new Address(strValueOf, code, strValueOf2, strValueOf3, iso2, String.valueOf(text));
    }

    private final ArrayAdapter<State> getAdapterWithHintOnLastPosition(State[] stateList) {
        ArrayAdapter<State> arrayAdapter = new ArrayAdapter<State>(CollectionsKt.toList(CollectionsKt.plus(ArraysKt.toMutableList(stateList), new State("", ""))), requireActivity(), com.disney.wdpro.h.inspire_spinner_layout) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.getAdapterWithHintOnLastPosition.1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public int getCount() {
                int count = super.getCount();
                return count > 0 ? count - 1 : count;
            }
        };
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        return arrayAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getBinding, reason: from getter */
    public final rm.f get_binding() {
        return this._binding;
    }

    private final String getStateError(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state_error");
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_province_error");
        }
        return Intrinsics.areEqual(iso2, Locale.UK.getCountry()) ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_county_error") : "";
    }

    private final String getStateLabel(Country country) {
        String iso2 = country.getIso2();
        if (Intrinsics.areEqual(iso2, Locale.US.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state");
        }
        if (Intrinsics.areEqual(iso2, Locale.CANADA.getCountry())) {
            return PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_province");
        }
        return Intrinsics.areEqual(iso2, Locale.UK.getCountry()) ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_county") : PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_territory");
    }

    private final void inject() {
        this.creditCardEntryViewModel = (CreditCardEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(CreditCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
        OnPaymentAddNewAddressNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentAddNewAddressNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentAddNewAddressNavigationListener.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof OnPaymentAddNewAddressNavigationListener)) {
                throw new RuntimeException(getContext() + " must implement " + OnPaymentAddNewAddressNavigationListener.class.getSimpleName());
            }
            OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListenerRequireActivity = requireActivity();
            if (onPaymentAddNewAddressNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener");
            }
            parentFragment = onPaymentAddNewAddressNavigationListenerRequireActivity;
        }
        this.onPaymentAddNewAddressNavigationListener = parentFragment;
    }

    private final boolean isPostalRequiredForSelectedCountry() {
        Spinner spinner;
        rm.f fVar = get_binding();
        Object selectedItem = (fVar == null || (spinner = fVar.creditCountryPickerField) == null) ? null : spinner.getSelectedItem();
        Country country = selectedItem instanceof Country ? (Country) selectedItem : null;
        if (country != null) {
            return country.isPostalRequired();
        }
        return false;
    }

    private final void loadStates(Country country, Address address) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        LinearLayout linearLayout;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        LinearLayout linearLayout2;
        Spinner spinner;
        Spinner spinner2;
        String stateLabel = getStateLabel(country);
        String stateError = getStateError(country);
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        State state = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        State[] states = creditCardEntryViewModel.getStates(country);
        if (states.length == 0) {
            rm.f fVar = get_binding();
            if (fVar != null && (linearLayout = fVar.creditStatePickerLayout) != null) {
                linearLayout.setVisibility(8);
            }
            rm.f fVar2 = get_binding();
            if (fVar2 != null && (shopDisneyFloatLabelTextField4 = fVar2.creditStateField) != null) {
                shopDisneyFloatLabelTextField4.setLabel(stateLabel);
            }
            rm.f fVar3 = get_binding();
            if (fVar3 != null && (shopDisneyFloatLabelTextField3 = fVar3.creditStateField) != null) {
                shopDisneyFloatLabelTextField3.setEmptyAllowed(true);
            }
            rm.f fVar4 = get_binding();
            if (fVar4 != null && (shopDisneyFloatLabelTextField2 = fVar4.creditStateField) != null) {
                shopDisneyFloatLabelTextField2.setErrorMessage(stateError);
            }
            rm.f fVar5 = get_binding();
            if (fVar5 == null || (shopDisneyFloatLabelTextField = fVar5.creditStateField) == null) {
                return;
            }
            shopDisneyFloatLabelTextField.setVisibility(0);
            return;
        }
        ArrayAdapter<State> adapterWithHintOnLastPosition = getAdapterWithHintOnLastPosition(states);
        rm.f fVar6 = get_binding();
        if (fVar6 != null && (spinner2 = fVar6.creditStatePickerField) != null) {
            spinner2.setAdapter((SpinnerAdapter) adapterWithHintOnLastPosition);
        }
        for (State state2 : states) {
            if (Intrinsics.areEqual(state2.getName(), address.getStateProvince()) || Intrinsics.areEqual(state2.getCode(), address.getStateProvince())) {
                state = state2;
                break;
            }
        }
        int iIndexOf = state != null ? ArraysKt.indexOf(states, state) : adapterWithHintOnLastPosition.getCount();
        rm.f fVar7 = get_binding();
        if (fVar7 != null && (spinner = fVar7.creditStatePickerField) != null) {
            spinner.setSelection(iIndexOf);
        }
        rm.f fVar8 = get_binding();
        if (fVar8 != null && (linearLayout2 = fVar8.creditStatePickerLayout) != null) {
            linearLayout2.setVisibility(0);
        }
        rm.f fVar9 = get_binding();
        if (fVar9 == null || (shopDisneyFloatLabelTextField5 = fVar9.creditStateField) == null) {
            return;
        }
        shopDisneyFloatLabelTextField5.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0(AddEditAddressCompactFragment addEditAddressCompactFragment, Address address, View view) {
        Address addressFullAddress = addEditAddressCompactFragment.fullAddress();
        PaymentViewModel paymentViewModel = addEditAddressCompactFragment.paymentViewModel;
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        paymentViewModel.saveAddress(addressFullAddress, address);
        CreditCardEntryViewModel creditCardEntryViewModel = addEditAddressCompactFragment.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.updateAddressIfNeeded(addressFullAddress, address);
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener2 = addEditAddressCompactFragment.onPaymentAddNewAddressNavigationListener;
        if (onPaymentAddNewAddressNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
            onPaymentAddNewAddressNavigationListener2 = null;
        }
        onPaymentAddNewAddressNavigationListener2.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentSaveAddress, MapsKt.emptyMap());
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener3 = addEditAddressCompactFragment.onPaymentAddNewAddressNavigationListener;
        if (onPaymentAddNewAddressNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
        } else {
            onPaymentAddNewAddressNavigationListener = onPaymentAddNewAddressNavigationListener3;
        }
        onPaymentAddNewAddressNavigationListener.onSaveAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityCreated$lambda$1(String str) {
        return CardValidator.INSTANCE.validateAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$10(AddEditAddressCompactFragment addEditAddressCompactFragment, String str) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        Intrinsics.checkNotNullParameter(str, "it");
        rm.f fVar = addEditAddressCompactFragment.get_binding();
        if (fVar != null && (shopDisneyFloatLabelTextField = fVar.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        }
        addEditAddressCompactFragment.updateCurrentAddress();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityCreated$lambda$2(String str) {
        return CardValidator.INSTANCE.validateOtherAddressLine(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3(AddEditAddressCompactFragment addEditAddressCompactFragment, Boolean bool) {
        Button button;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            rm.f fVar = addEditAddressCompactFragment.get_binding();
            if (fVar == null || (button = fVar.saveBillingAddress) == null) {
                return;
            }
            button.setEnabled(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$6(AddEditAddressCompactFragment addEditAddressCompactFragment, String str) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        Intrinsics.checkNotNullParameter(str, "it");
        rm.f fVar = addEditAddressCompactFragment.get_binding();
        if (fVar != null && (shopDisneyFloatLabelTextField = fVar.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        }
        addEditAddressCompactFragment.updateCurrentAddress();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$7(AddEditAddressCompactFragment addEditAddressCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        addEditAddressCompactFragment.updateCurrentAddress();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$8(AddEditAddressCompactFragment addEditAddressCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        addEditAddressCompactFragment.updateCurrentAddress();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$9(AddEditAddressCompactFragment addEditAddressCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        addEditAddressCompactFragment.updateCurrentAddress();
        return Unit.INSTANCE;
    }

    private final void updateAddressFields(Address address) {
        Country country;
        State state;
        rm.f fVar;
        Spinner spinner;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        Spinner spinner2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        EditText editText;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField6;
        EditText editText2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField7;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField8;
        EditText editText3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField9;
        rm.f fVar2 = get_binding();
        if (fVar2 != null && (shopDisneyFloatLabelTextField9 = fVar2.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField9.setText(address.getAddressLine1());
        }
        rm.f fVar3 = get_binding();
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (fVar3 != null && (shopDisneyFloatLabelTextField8 = fVar3.creditAddressLineOneField) != null && (editText3 = shopDisneyFloatLabelTextField8.getEditText()) != null) {
            String addressLine1 = address.getAddressLine1();
            editText3.setContentDescription(addressLine1 != null ? new Regex("[0-9](?!$)").replace(addressLine1, "$0 ") : null);
        }
        rm.f fVar4 = get_binding();
        if (fVar4 != null && (shopDisneyFloatLabelTextField7 = fVar4.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField7.setText(address.getAddressLine2());
        }
        rm.f fVar5 = get_binding();
        if (fVar5 != null && (shopDisneyFloatLabelTextField6 = fVar5.creditAddressLineTwoField) != null && (editText2 = shopDisneyFloatLabelTextField6.getEditText()) != null) {
            String addressLine2 = address.getAddressLine2();
            editText2.setContentDescription(addressLine2 != null ? new Regex("[0-9](?!$)").replace(addressLine2, "$0 ") : null);
        }
        rm.f fVar6 = get_binding();
        if (fVar6 != null && (shopDisneyFloatLabelTextField5 = fVar6.creditCityField) != null) {
            shopDisneyFloatLabelTextField5.setText(address.getCity());
        }
        rm.f fVar7 = get_binding();
        if (fVar7 != null && (shopDisneyFloatLabelTextField4 = fVar7.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField4.setText(address.getPostalCode());
        }
        rm.f fVar8 = get_binding();
        if (fVar8 != null && (shopDisneyFloatLabelTextField3 = fVar8.creditPostalCodeField) != null && (editText = shopDisneyFloatLabelTextField3.getEditText()) != null) {
            String postalCode = address.getPostalCode();
            editText.setContentDescription(postalCode != null ? new Regex("[0-9](?!$)").replace(postalCode, "$0 ") : null);
        }
        CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel2 = null;
        }
        Country[] countryList = creditCardEntryViewModel2.getCountryList();
        int i = 0;
        if (countryList == null) {
            country = null;
            break;
        }
        int length = countryList.length;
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
            rm.f fVar9 = get_binding();
            if (fVar9 != null && (spinner2 = fVar9.creditCountryPickerField) != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel3 = null;
                }
                Country[] countryList2 = creditCardEntryViewModel3.getCountryList();
                spinner2.setSelection(countryList2 != null ? ArraysKt.indexOf(countryList2, country) : 0);
            }
            loadStates(country, address);
        }
        rm.f fVar10 = get_binding();
        if (fVar10 != null && (shopDisneyFloatLabelTextField = fVar10.creditStateField) != null && shopDisneyFloatLabelTextField.getVisibility() == 0) {
            rm.f fVar11 = get_binding();
            if (fVar11 == null || (shopDisneyFloatLabelTextField2 = fVar11.creditStateField) == null) {
                return;
            }
            shopDisneyFloatLabelTextField2.setText(address.getStateProvince());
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
            if (state == null || (fVar = get_binding()) == null || (spinner = fVar.creditStatePickerField) == null) {
                return;
            }
            CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel5;
            }
            spinner.setSelection(ArraysKt.indexOf(creditCardEntryViewModel.getStates(country), state));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCurrentAddress() {
        Button button;
        rm.f fVar = get_binding();
        if (fVar == null || (button = fVar.saveBillingAddress) == null) {
            return;
        }
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        button.setEnabled(creditCardEntryViewModel.isValidAddress(fullAddress()));
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getPayViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException {
        Country country;
        Spinner spinner;
        Button button;
        Button button2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        EditText editText;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        String strReplace$default;
        ValidationObj address;
        ValidationSet validations;
        ValidationItem state;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        EditText editText2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        EditText editText3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        EditText editText4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField6;
        EditText editText5;
        Spinner spinner2;
        Spinner spinner3;
        rm.f fVar;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField7;
        List<com.disney.wdpro.support.input.validation.e> validators;
        Spinner spinner4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField8;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField9;
        TextView textView;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField10;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField11;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField12;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField13;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField14;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField15;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField16;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField17;
        TextView textView2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField18;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField19;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField20;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField21;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField22;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField23;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField24;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField25;
        Button button3;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        Bundle arguments = getArguments();
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(ADDRESS_TO_EDIT_KEY) : null;
        final Address address2 = serializable instanceof Address ? (Address) serializable : null;
        rm.f fVar2 = get_binding();
        if (fVar2 != null && (button3 = fVar2.saveBillingAddress) != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddEditAddressCompactFragment.onActivityCreated$lambda$0(this.a, address2, view);
                }
            });
        }
        addErrorIconToFields();
        rm.f fVar3 = get_binding();
        if (fVar3 != null && (shopDisneyFloatLabelTextField25 = fVar3.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField25.addFilter(this.standardFilterLength);
        }
        rm.f fVar4 = get_binding();
        if (fVar4 != null && (shopDisneyFloatLabelTextField24 = fVar4.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField24.addFilter(this.standardFilterLength);
        }
        rm.f fVar5 = get_binding();
        if (fVar5 != null && (shopDisneyFloatLabelTextField23 = fVar5.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField23.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.fragments.b
                public final boolean validate(String str) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$1(str);
                }
            });
        }
        rm.f fVar6 = get_binding();
        if (fVar6 != null && (shopDisneyFloatLabelTextField22 = fVar6.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField22.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.fragments.c
                public final boolean validate(String str) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$2(str);
                }
            });
        }
        rm.f fVar7 = get_binding();
        if (fVar7 != null && (shopDisneyFloatLabelTextField21 = fVar7.creditCityField) != null) {
            shopDisneyFloatLabelTextField21.addFilter(new InputFilter.LengthFilter(28));
        }
        rm.f fVar8 = get_binding();
        if (fVar8 != null && (shopDisneyFloatLabelTextField20 = fVar8.creditCityField) != null) {
            shopDisneyFloatLabelTextField20.addFilter((InputFilter) this.cityFilter);
        }
        rm.f fVar9 = get_binding();
        if (fVar9 != null && (shopDisneyFloatLabelTextField19 = fVar9.creditCityField) != null) {
            shopDisneyFloatLabelTextField19.addValidator(new com.disney.wdpro.support.input.validation.a(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_length_error")) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.onActivityCreated.4
                public boolean validate(String input) {
                    int length;
                    return input != null && 2 <= (length = input.length()) && length < 29;
                }
            });
        }
        rm.f fVar10 = get_binding();
        if (fVar10 != null && (shopDisneyFloatLabelTextField18 = fVar10.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField18.addFilter(new InputFilter.LengthFilter(10));
        }
        rm.f fVar11 = get_binding();
        if (fVar11 != null && (textView2 = fVar11.billingAddressLabelTextView) != null) {
            textView2.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_country_compact_label"));
        }
        rm.f fVar12 = get_binding();
        if (fVar12 != null && (shopDisneyFloatLabelTextField17 = fVar12.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField17.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_one_label"));
        }
        rm.f fVar13 = get_binding();
        if (fVar13 != null && (shopDisneyFloatLabelTextField16 = fVar13.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField16.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_one_error"));
        }
        rm.f fVar14 = get_binding();
        if (fVar14 != null && (shopDisneyFloatLabelTextField15 = fVar14.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField15.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_two_label"));
        }
        rm.f fVar15 = get_binding();
        if (fVar15 != null && (shopDisneyFloatLabelTextField14 = fVar15.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField14.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_addr_line_two_error"));
        }
        rm.f fVar16 = get_binding();
        if (fVar16 != null && (shopDisneyFloatLabelTextField13 = fVar16.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField13.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_label"));
        }
        rm.f fVar17 = get_binding();
        if (fVar17 != null && (shopDisneyFloatLabelTextField12 = fVar17.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField12.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_zip_code_error"));
        }
        rm.f fVar18 = get_binding();
        if (fVar18 != null && (shopDisneyFloatLabelTextField11 = fVar18.creditStateField) != null) {
            shopDisneyFloatLabelTextField11.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_territory"));
        }
        rm.f fVar19 = get_binding();
        if (fVar19 != null && (shopDisneyFloatLabelTextField10 = fVar19.creditStateField) != null) {
            shopDisneyFloatLabelTextField10.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state_error"));
        }
        rm.f fVar20 = get_binding();
        if (fVar20 != null && (textView = fVar20.creditStateCompactField) != null) {
            textView.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_state_compact_label"));
        }
        rm.f fVar21 = get_binding();
        if (fVar21 != null && (shopDisneyFloatLabelTextField9 = fVar21.creditCityField) != null) {
            shopDisneyFloatLabelTextField9.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_label"));
        }
        rm.f fVar22 = get_binding();
        if (fVar22 != null && (shopDisneyFloatLabelTextField8 = fVar22.creditCityField) != null) {
            shopDisneyFloatLabelTextField8.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_city_error"));
        }
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        int i = com.disney.wdpro.h.inspire_spinner_layout;
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        Country[] countryList = creditCardEntryViewModel.getCountryList();
        int maxLen = 0;
        if (countryList == null) {
            countryList = new Country[0];
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter((Context) rVarRequireActivity, i, (Object[]) countryList);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        rm.f fVar23 = get_binding();
        if (fVar23 != null && (spinner4 = fVar23.creditCountryPickerField) != null) {
            spinner4.setAdapter((SpinnerAdapter) arrayAdapter);
        }
        if (isPostalRequiredForSelectedCountry() && (fVar = get_binding()) != null && (shopDisneyFloatLabelTextField7 = fVar.creditPostalCodeField) != null && (validators = shopDisneyFloatLabelTextField7.getValidators()) != null) {
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel2 = null;
            }
            validators.add(creditCardEntryViewModel2.getPostalCodeValidator());
        }
        CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel3 = null;
        }
        creditCardEntryViewModel3.getValidAddress().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.d
            public final void onChanged(Object obj) {
                AddEditAddressCompactFragment.onActivityCreated$lambda$3(this.a, (Boolean) obj);
            }
        });
        String strPaymentCopy = address2 != null ? PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_edit_billing_address") : PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_new_address");
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener2 = this.onPaymentAddNewAddressNavigationListener;
        if (onPaymentAddNewAddressNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
            onPaymentAddNewAddressNavigationListener2 = null;
        }
        onPaymentAddNewAddressNavigationListener2.updatePaymentHeader(strPaymentCopy);
        rm.f fVar24 = get_binding();
        if (fVar24 != null && (spinner3 = fVar24.creditCountryPickerField) != null) {
            spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.onActivityCreated.6
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    List<Country> countries;
                    Spinner spinner5;
                    rm.f fVar25 = AddEditAddressCompactFragment.this.get_binding();
                    Country country2 = null;
                    Object obj = null;
                    country2 = null;
                    Object selectedItem = (fVar25 == null || (spinner5 = fVar25.creditCountryPickerField) == null) ? null : spinner5.getSelectedItem();
                    Intrinsics.checkNotNull(selectedItem, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
                    Country country3 = (Country) selectedItem;
                    AddressData addressData = CardValidator.INSTANCE.getAddressData();
                    if (addressData != null && (countries = addressData.getCountries()) != null) {
                        for (Object obj2 : countries) {
                            Country country4 = (Country) obj2;
                            if (Intrinsics.areEqual(country4.getName(), country3.getName()) || Intrinsics.areEqual(country4.getIso2(), country3.getIso2())) {
                                obj = obj2;
                                break;
                            }
                        }
                        country2 = (Country) obj;
                    }
                    if (country2 != null) {
                        AddEditAddressCompactFragment addEditAddressCompactFragment = AddEditAddressCompactFragment.this;
                        addEditAddressCompactFragment.changeAddressCountry(country2);
                        addEditAddressCompactFragment.updateCurrentAddress();
                        addEditAddressCompactFragment.initialEdit = false;
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });
        }
        rm.f fVar25 = get_binding();
        if (fVar25 != null && (spinner2 = fVar25.creditStatePickerField) != null) {
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.onActivityCreated.7
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    Spinner spinner5;
                    rm.f fVar26 = AddEditAddressCompactFragment.this.get_binding();
                    Object selectedItem = (fVar26 == null || (spinner5 = fVar26.creditStatePickerField) == null) ? null : spinner5.getSelectedItem();
                    if ((selectedItem instanceof State ? (State) selectedItem : null) != null) {
                        AddEditAddressCompactFragment.this.updateCurrentAddress();
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });
        }
        if (address2 != null) {
            updateAddressFields(address2);
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel4 = null;
            }
            Country[] countryList2 = creditCardEntryViewModel4.getCountryList();
            if (countryList2 == null) {
                country = null;
                break;
            }
            int length = countryList2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    country = null;
                    break;
                }
                country = countryList2[i2];
                if (Intrinsics.areEqual(country.getIso2(), Locale.US.getCountry())) {
                    break;
                } else {
                    i2++;
                }
            }
            rm.f fVar26 = get_binding();
            if (fVar26 != null && (spinner = fVar26.creditCountryPickerField) != null) {
                CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel5 = null;
                }
                Country[] countryList3 = creditCardEntryViewModel5.getCountryList();
                spinner.setSelection(countryList3 != null ? ArraysKt.indexOf(countryList3, country) : 0, false);
            }
            changeAddressCountry(country);
        }
        rm.f fVar27 = get_binding();
        if (fVar27 != null && (shopDisneyFloatLabelTextField6 = fVar27.creditAddressLineOneField) != null && (editText5 = shopDisneyFloatLabelTextField6.getEditText()) != null) {
            EditTextExtensionsKt.afterTextChanged(editText5, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.e
                public final Object invoke(Object obj) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$6(this.a, (String) obj);
                }
            });
        }
        rm.f fVar28 = get_binding();
        if (fVar28 != null && (shopDisneyFloatLabelTextField5 = fVar28.creditAddressLineTwoField) != null && (editText4 = shopDisneyFloatLabelTextField5.getEditText()) != null) {
            EditTextExtensionsKt.afterTextChanged(editText4, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.f
                public final Object invoke(Object obj) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$7(this.a, (String) obj);
                }
            });
        }
        rm.f fVar29 = get_binding();
        if (fVar29 != null && (shopDisneyFloatLabelTextField4 = fVar29.creditCityField) != null && (editText3 = shopDisneyFloatLabelTextField4.getEditText()) != null) {
            EditTextExtensionsKt.afterTextChanged(editText3, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g
                public final Object invoke(Object obj) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$8(this.a, (String) obj);
                }
            });
        }
        rm.f fVar30 = get_binding();
        if (fVar30 != null && (shopDisneyFloatLabelTextField3 = fVar30.creditStateField) != null && (editText2 = shopDisneyFloatLabelTextField3.getEditText()) != null) {
            EditTextExtensionsKt.afterTextChanged(editText2, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h
                public final Object invoke(Object obj) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$9(this.a, (String) obj);
                }
            });
        }
        rm.f fVar31 = get_binding();
        if (fVar31 != null && (shopDisneyFloatLabelTextField2 = fVar31.creditStateField) != null) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            String errorFromCopy = cardValidator.getErrorFromCopy(PaymentsConstants.CARDHOLDER_STATE, PaymentsConstants.MAX_LENGTH_DYNAMIC);
            if (errorFromCopy != null) {
                ValidationRules validatorRules = cardValidator.getValidatorRules();
                if (validatorRules != null && (address = validatorRules.getAddress()) != null && (validations = address.getValidations()) != null && (state = validations.getState()) != null) {
                    maxLen = state.getMaxLen();
                }
                strReplace$default = StringsKt.replace$default(errorFromCopy, PaymentsConstants.ARG_TWO_REPLACE, String.valueOf(maxLen), false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            shopDisneyFloatLabelTextField2.addValidator(new com.disney.wdpro.support.input.validation.a(strReplace$default) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.onActivityCreated.14
                public boolean validate(String input) {
                    ValidationObj address3;
                    ValidationSet validations2;
                    ValidationItem state2;
                    ValidationObj address4;
                    ValidationSet validations3;
                    ValidationItem state3;
                    ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField26;
                    rm.f fVar32 = AddEditAddressCompactFragment.this.get_binding();
                    if (fVar32 != null && (shopDisneyFloatLabelTextField26 = fVar32.creditStateField) != null) {
                        shopDisneyFloatLabelTextField26.setErrorMessage(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
                    }
                    if (input == null) {
                        return false;
                    }
                    CardValidator cardValidator2 = CardValidator.INSTANCE;
                    ValidationRules validatorRules2 = cardValidator2.getValidatorRules();
                    int minLen = (validatorRules2 == null || (address4 = validatorRules2.getAddress()) == null || (validations3 = address4.getValidations()) == null || (state3 = validations3.getState()) == null) ? 0 : state3.getMinLen();
                    ValidationRules validatorRules3 = cardValidator2.getValidatorRules();
                    int maxLen2 = (validatorRules3 == null || (address3 = validatorRules3.getAddress()) == null || (validations2 = address3.getValidations()) == null || (state2 = validations2.getState()) == null) ? 28 : state2.getMaxLen();
                    int length2 = input.length();
                    return minLen <= length2 && length2 <= maxLen2;
                }
            });
        }
        rm.f fVar32 = get_binding();
        if (fVar32 != null && (shopDisneyFloatLabelTextField = fVar32.creditPostalCodeField) != null && (editText = shopDisneyFloatLabelTextField.getEditText()) != null) {
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.i
                public final Object invoke(Object obj) {
                    return AddEditAddressCompactFragment.onActivityCreated$lambda$10(this.a, (String) obj);
                }
            });
        }
        rm.f fVar33 = get_binding();
        if (fVar33 != null && (button2 = fVar33.saveBillingAddress) != null) {
            button2.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_continue_button"));
        }
        rm.f fVar34 = get_binding();
        if (fVar34 != null && (button = fVar34.saveBillingAddress) != null) {
            CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel6 = null;
            }
            button.setEnabled(creditCardEntryViewModel6.isValidAddress(address2));
        }
        OnPaymentAddNewAddressNavigationListener onPaymentAddNewAddressNavigationListener3 = this.onPaymentAddNewAddressNavigationListener;
        if (onPaymentAddNewAddressNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
        } else {
            onPaymentAddNewAddressNavigationListener = onPaymentAddNewAddressNavigationListener3;
        }
        onPaymentAddNewAddressNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentAddEditAddress, MapsKt.emptyMap());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditAdrFrag", AddEditAddressCompactFragment.class.getName());
        this._binding = rm.f.c(inflater, container, false);
        rm.f fVar = get_binding();
        if (fVar != null) {
            return fVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
