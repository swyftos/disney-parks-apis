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
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;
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
import t30.f0;
import t30.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000±\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n*\u0003KNQ\u0018\u0000 ^2\u00020\u0001:\u0002_`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0003J-\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u0004\u0018\u0001038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/a;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "L2", "()Z", "", "inject", "X2", "Lf30/c;", "country", "D2", "(Lf30/c;)V", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;", "input", "E2", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;)V", "C2", "Lcom/disney/wdpro/payments/models/a;", "address", "W2", "(Lcom/disney/wdpro/payments/models/a;)V", "M2", "(Lf30/c;Lcom/disney/wdpro/payments/models/a;)V", "", "Lf30/d;", "stateList", "Landroid/widget/ArrayAdapter;", "G2", "([Lf30/d;)Landroid/widget/ArrayAdapter;", "F2", "()Lcom/disney/wdpro/payments/models/a;", "", "K2", "(Lf30/c;)Ljava/lang/String;", "J2", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lnp/f;", "_binding", "Lnp/f;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/paymentsui/fragments/a$b;", "onPaymentAddNewAddressNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/a$b;", "Lv30/a;", "creditCardEntryViewModel", "Lv30/a;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "Landroid/text/InputFilter$LengthFilter;", "standardFilterLength", "Landroid/text/InputFilter$LengthFilter;", "initialEdit", "Z", "com/disney/wdpro/paymentsui/fragments/a$d", "cityFilter", "Lcom/disney/wdpro/paymentsui/fragments/a$d;", "com/disney/wdpro/paymentsui/fragments/a$c", "canadaPostalCodeFormatter", "Lcom/disney/wdpro/paymentsui/fragments/a$c;", "com/disney/wdpro/paymentsui/fragments/a$j", "zipCodeFilter", "Lcom/disney/wdpro/paymentsui/fragments/a$j;", "H2", "()Lnp/f;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "I2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "Companion", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditAddressCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditAddressCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n*L\n1#1,514:1\n1#2:515\n52#3:516\n52#3:517\n25#3,11:518\n*S KotlinDebug\n*F\n+ 1 AddEditAddressCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment\n*L\n231#1:516\n232#1:517\n233#1:518,11\n*E\n"})
public final class a extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.f _binding;
    private v30.a creditCardEntryViewModel;
    private b onPaymentAddNewAddressNavigationListener;
    private v30.c paymentViewModel;

    @Inject
    public u1.c viewModelFactory;
    private final InputFilter.LengthFilter standardFilterLength = new InputFilter.LengthFilter(30);
    private boolean initialEdit = true;
    private final d cityFilter = new d();
    private final c canadaPostalCodeFormatter = new c();
    private final j zipCodeFilter = new j();

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/a$a;", "", "<init>", "()V", "Lcom/disney/wdpro/payments/models/a;", "address", "Lcom/disney/wdpro/paymentsui/fragments/a;", "a", "(Lcom/disney/wdpro/payments/models/a;)Lcom/disney/wdpro/paymentsui/fragments/a;", "", "ADDRESS_TO_EDIT_KEY", "Ljava/lang/String;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(com.disney.wdpro.payments.models.a address) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("ADDRESS_TO_EDIT_KEY", address);
            aVar.setArguments(bundle);
            return aVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/a$b;", "", "", "s0", "()V", "", "title", "b", "(Ljava/lang/String;)V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(n30.c event, Map<String, String> contextMap);

        default void b(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }

        void s0();
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            np.f fVar;
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
            EditText editText;
            Editable text;
            String strValueOf = String.valueOf(s);
            if (strValueOf.length() <= 3 || StringsKt.contains$default(strValueOf, " ", false, 2, (Object) null) || (fVar = a.this.get_binding()) == null || (shopDisneyFloatLabelTextField = fVar.creditPostalCodeField) == null || (editText = shopDisneyFloatLabelTextField.getEditText()) == null || (text = editText.getText()) == null) {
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
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$d", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class d extends com.disney.wdpro.support.input.filter.d {
        d() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-' || c == '.';
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$e", "Landroid/widget/ArrayAdapter;", "Lf30/d;", "", "getCount", "()I", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e extends ArrayAdapter<f30.d> {
        e(List<? extends f30.d> list, androidx.fragment.app.r rVar, int i) {
            super((Context) rVar, i, (List) list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public int getCount() {
            int count = super.getCount();
            return count > 0 ? count - 1 : count;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$f", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class f extends com.disney.wdpro.support.input.validation.a {
        f(String str) {
            super(str);
        }

        public boolean validate(String input) {
            ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
            np.f fVar = a.this.get_binding();
            if (fVar != null && (shopDisneyFloatLabelTextField = fVar.creditStateField) != null) {
                shopDisneyFloatLabelTextField.setErrorMessage(((com.disney.wdpro.support.input.validation.a) this).errorMessage);
            }
            if (input == null) {
                return false;
            }
            t30.e eVar = t30.e.INSTANCE;
            eVar.J();
            eVar.J();
            int length = input.length();
            return length >= 0 && length <= 28;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$g", "Lcom/disney/wdpro/support/input/validation/a;", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class g extends com.disney.wdpro.support.input.validation.a {
        g(String str) {
            super(str);
        }

        public boolean validate(String input) {
            int length;
            return input != null && 2 <= (length = input.length()) && length < 29;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$h", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddEditAddressCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditAddressCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment$onActivityCreated$6\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"})
    public static final class h implements AdapterView.OnItemSelectedListener {
        h() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            Spinner spinner;
            np.f fVar = a.this.get_binding();
            Object selectedItem = null;
            if (fVar != null && (spinner = fVar.creditCountryPickerField) != null) {
                selectedItem = spinner.getSelectedItem();
            }
            Intrinsics.checkNotNull(selectedItem, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            t30.e.INSTANCE.h();
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$i", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", "view", "", "position", "", "id", "", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class i implements AdapterView.OnItemSelectedListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            Spinner spinner;
            np.f fVar = a.this.get_binding();
            Object selectedItem = (fVar == null || (spinner = fVar.creditStatePickerField) == null) ? null : spinner.getSelectedItem();
            if ((selectedItem instanceof f30.d ? (f30.d) selectedItem : null) != null) {
                a.this.X2();
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/a$j", "Lcom/disney/wdpro/support/input/filter/d;", "", "c", "", "isCharAllowed", "(C)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class j extends com.disney.wdpro.support.input.filter.d {
        j() {
        }

        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || Character.isDigit(c) || c == ' ' || c == '-';
        }
    }

    private final void C2() throws IllegalAccessException, NoSuchFieldException {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        np.f fVar = get_binding();
        if (fVar != null && (shopDisneyFloatLabelTextField5 = fVar.creditStateField) != null) {
            t30.a.a(shopDisneyFloatLabelTextField5, pm.d.error_icon);
        }
        np.f fVar2 = get_binding();
        if (fVar2 != null && (shopDisneyFloatLabelTextField4 = fVar2.creditAddressLineOneField) != null) {
            t30.a.a(shopDisneyFloatLabelTextField4, pm.d.error_icon);
        }
        np.f fVar3 = get_binding();
        if (fVar3 != null && (shopDisneyFloatLabelTextField3 = fVar3.creditAddressLineTwoField) != null) {
            t30.a.a(shopDisneyFloatLabelTextField3, pm.d.error_icon);
        }
        np.f fVar4 = get_binding();
        if (fVar4 != null && (shopDisneyFloatLabelTextField2 = fVar4.creditCityField) != null) {
            t30.a.a(shopDisneyFloatLabelTextField2, pm.d.error_icon);
        }
        np.f fVar5 = get_binding();
        if (fVar5 == null || (shopDisneyFloatLabelTextField = fVar5.creditPostalCodeField) == null) {
            return;
        }
        t30.a.a(shopDisneyFloatLabelTextField, pm.d.error_icon);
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
    public final void D2(f30.c country) {
        np.f fVar = get_binding();
        if (fVar == null || country == null) {
            return;
        }
        t30.e.INSTANCE.g0(country);
        if (!this.initialEdit) {
            E2(fVar.creditAddressLineOneField);
            E2(fVar.creditAddressLineTwoField);
            E2(fVar.creditCityField);
            E2(fVar.creditStateField);
            E2(fVar.creditPostalCodeField);
        }
        fVar.creditPostalCodeField.getEditText().removeTextChangedListener(this.canadaPostalCodeFormatter);
        fVar.creditPostalCodeField.q();
        String strA = country.a();
        if (Intrinsics.areEqual(strA, Locale.US.getCountry())) {
            if (country.c()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_zip_code_empty_error"));
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_zip_code_label"));
                fVar.creditPostalCodeField.h(new InputFilter.LengthFilter(5));
            } else {
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_zip_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.getEditText().setInputType(2);
        } else if (Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
            if (country.c()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label"));
                fVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_postal_code_empty_error"));
                fVar.creditPostalCodeField.h(this.zipCodeFilter);
                fVar.creditPostalCodeField.h(new InputFilter.LengthFilter(8));
                fVar.creditPostalCodeField.h(new InputFilter.AllCaps());
            } else {
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.getEditText().setInputType(1);
            fVar.creditPostalCodeField.getEditText().addTextChangedListener(this.canadaPostalCodeFormatter);
        } else if (Intrinsics.areEqual(strA, Locale.UK.getCountry())) {
            if (country.c()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label"));
                fVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_postal_code_empty_error"));
            } else {
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.getEditText().setInputType(1);
            fVar.creditPostalCodeField.h(new InputFilter.LengthFilter(8));
            fVar.creditPostalCodeField.h(new InputFilter.AllCaps());
            fVar.creditPostalCodeField.h(this.zipCodeFilter);
        } else {
            if (country.c()) {
                fVar.creditPostalCodeField.setEmptyAllowed(false);
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label"));
                fVar.creditPostalCodeField.setErrorMessage(f0.f(this, "payment_postal_code_empty_error"));
            } else {
                fVar.creditPostalCodeField.setLabel(f0.f(this, "payment_postal_code_label_not_required"));
                fVar.creditPostalCodeField.setEmptyAllowed(true);
            }
            fVar.creditPostalCodeField.h(new InputFilter.LengthFilter(10));
            fVar.creditPostalCodeField.h(this.zipCodeFilter);
            fVar.creditPostalCodeField.getEditText().setInputType(1);
        }
        M2(country, F2());
    }

    private final void E2(ShopDisneyFloatLabelTextField input) {
        boolean zB = input != null ? input.B() : true;
        if (input != null) {
            input.setEmptyAllowed(true);
        }
        if (input != null) {
            input.r();
        }
        if (input != null) {
            input.u();
        }
        if (input != null) {
            input.setEmptyAllowed(zB);
        }
    }

    private final com.disney.wdpro.payments.models.a F2() {
        String strA;
        Spinner spinner;
        Spinner spinner2;
        String strA2;
        Spinner spinner3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        Spinner spinner4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField6;
        np.f fVar = get_binding();
        String text = null;
        String strValueOf = String.valueOf((fVar == null || (shopDisneyFloatLabelTextField6 = fVar.creditPostalCodeField) == null) ? null : shopDisneyFloatLabelTextField6.getText());
        np.f fVar2 = get_binding();
        if (fVar2 == null || (shopDisneyFloatLabelTextField4 = fVar2.creditStateField) == null || shopDisneyFloatLabelTextField4.getVisibility() != 0) {
            np.f fVar3 = get_binding();
            Object selectedItem = (fVar3 == null || (spinner2 = fVar3.creditStatePickerField) == null) ? null : spinner2.getSelectedItem();
            f30.d dVar = selectedItem instanceof f30.d ? (f30.d) selectedItem : null;
            String strA3 = dVar != null ? dVar.a() : null;
            if (strA3 == null || strA3.length() == 0) {
                strA = null;
            } else {
                np.f fVar4 = get_binding();
                Object selectedItem2 = (fVar4 == null || (spinner = fVar4.creditStatePickerField) == null) ? null : spinner.getSelectedItem();
                Intrinsics.checkNotNull(selectedItem2, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.State");
                strA = ((f30.d) selectedItem2).a();
            }
        } else {
            np.f fVar5 = get_binding();
            strA = String.valueOf((fVar5 == null || (shopDisneyFloatLabelTextField5 = fVar5.creditStateField) == null) ? null : shopDisneyFloatLabelTextField5.getText());
        }
        np.f fVar6 = get_binding();
        String strValueOf2 = String.valueOf((fVar6 == null || (shopDisneyFloatLabelTextField3 = fVar6.creditAddressLineOneField) == null) ? null : shopDisneyFloatLabelTextField3.getText());
        np.f fVar7 = get_binding();
        String strValueOf3 = String.valueOf((fVar7 == null || (shopDisneyFloatLabelTextField2 = fVar7.creditAddressLineTwoField) == null) ? null : shopDisneyFloatLabelTextField2.getText());
        np.f fVar8 = get_binding();
        if (((fVar8 == null || (spinner4 = fVar8.creditCountryPickerField) == null) ? null : spinner4.getSelectedItem()) == null) {
            strA2 = null;
        } else {
            np.f fVar9 = get_binding();
            Object selectedItem3 = (fVar9 == null || (spinner3 = fVar9.creditCountryPickerField) == null) ? null : spinner3.getSelectedItem();
            Intrinsics.checkNotNull(selectedItem3, "null cannot be cast to non-null type com.disney.wdpro.payments.models.SubContent.Country");
            strA2 = ((f30.c) selectedItem3).a();
        }
        np.f fVar10 = get_binding();
        if (fVar10 != null && (shopDisneyFloatLabelTextField = fVar10.creditCityField) != null) {
            text = shopDisneyFloatLabelTextField.getText();
        }
        return new com.disney.wdpro.payments.models.a(strValueOf, strA, strValueOf2, strValueOf3, strA2, String.valueOf(text));
    }

    private final ArrayAdapter<f30.d> G2(f30.d[] stateList) {
        e eVar = new e(CollectionsKt.toList(CollectionsKt.plus(ArraysKt.toMutableList(stateList), new f30.d("", ""))), requireActivity(), pm.h.inspire_spinner_layout);
        eVar.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H2, reason: from getter */
    public final np.f get_binding() {
        return this._binding;
    }

    private final String J2(f30.c country) {
        String strA = country.a();
        if (Intrinsics.areEqual(strA, Locale.US.getCountry())) {
            return f0.f(this, "payment_state_error");
        }
        if (Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
            return f0.f(this, "payment_province_error");
        }
        return Intrinsics.areEqual(strA, Locale.UK.getCountry()) ? f0.f(this, "payment_county_error") : "";
    }

    private final String K2(f30.c country) {
        String strA = country.a();
        if (Intrinsics.areEqual(strA, Locale.US.getCountry())) {
            return f0.f(this, "payment_state");
        }
        if (Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
            return f0.f(this, "payment_province");
        }
        return Intrinsics.areEqual(strA, Locale.UK.getCountry()) ? f0.f(this, "payment_county") : f0.f(this, "payment_territory");
    }

    private final boolean L2() {
        Spinner spinner;
        np.f fVar = get_binding();
        Object selectedItem = (fVar == null || (spinner = fVar.creditCountryPickerField) == null) ? null : spinner.getSelectedItem();
        f30.c cVar = selectedItem instanceof f30.c ? (f30.c) selectedItem : null;
        if (cVar != null) {
            return cVar.c();
        }
        return false;
    }

    private final void M2(f30.c country, com.disney.wdpro.payments.models.a address) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4;
        LinearLayout linearLayout;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5;
        LinearLayout linearLayout2;
        Spinner spinner;
        Spinner spinner2;
        String strK2 = K2(country);
        String strJ2 = J2(country);
        v30.a aVar = this.creditCardEntryViewModel;
        f30.d dVar = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        f30.d[] dVarArrG0 = aVar.g0(country);
        if (dVarArrG0.length == 0) {
            np.f fVar = get_binding();
            if (fVar != null && (linearLayout = fVar.creditStatePickerLayout) != null) {
                linearLayout.setVisibility(8);
            }
            np.f fVar2 = get_binding();
            if (fVar2 != null && (shopDisneyFloatLabelTextField4 = fVar2.creditStateField) != null) {
                shopDisneyFloatLabelTextField4.setLabel(strK2);
            }
            np.f fVar3 = get_binding();
            if (fVar3 != null && (shopDisneyFloatLabelTextField3 = fVar3.creditStateField) != null) {
                shopDisneyFloatLabelTextField3.setEmptyAllowed(true);
            }
            np.f fVar4 = get_binding();
            if (fVar4 != null && (shopDisneyFloatLabelTextField2 = fVar4.creditStateField) != null) {
                shopDisneyFloatLabelTextField2.setErrorMessage(strJ2);
            }
            np.f fVar5 = get_binding();
            if (fVar5 == null || (shopDisneyFloatLabelTextField = fVar5.creditStateField) == null) {
                return;
            }
            shopDisneyFloatLabelTextField.setVisibility(0);
            return;
        }
        ArrayAdapter<f30.d> arrayAdapterG2 = G2(dVarArrG0);
        np.f fVar6 = get_binding();
        if (fVar6 != null && (spinner2 = fVar6.creditStatePickerField) != null) {
            spinner2.setAdapter((SpinnerAdapter) arrayAdapterG2);
        }
        for (f30.d dVar2 : dVarArrG0) {
            if (Intrinsics.areEqual(dVar2.getName(), address.f()) || Intrinsics.areEqual(dVar2.a(), address.f())) {
                dVar = dVar2;
                break;
            }
        }
        int iIndexOf = dVar != null ? ArraysKt.indexOf(dVarArrG0, dVar) : arrayAdapterG2.getCount();
        np.f fVar7 = get_binding();
        if (fVar7 != null && (spinner = fVar7.creditStatePickerField) != null) {
            spinner.setSelection(iIndexOf);
        }
        np.f fVar8 = get_binding();
        if (fVar8 != null && (linearLayout2 = fVar8.creditStatePickerLayout) != null) {
            linearLayout2.setVisibility(0);
        }
        np.f fVar9 = get_binding();
        if (fVar9 == null || (shopDisneyFloatLabelTextField5 = fVar9.creditStateField) == null) {
            return;
        }
        shopDisneyFloatLabelTextField5.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(a aVar, com.disney.wdpro.payments.models.a aVar2, View view) {
        com.disney.wdpro.payments.models.a aVarF2 = aVar.F2();
        v30.c cVar = aVar.paymentViewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        cVar.o1(aVarF2, aVar2);
        v30.a aVar3 = aVar.creditCardEntryViewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar3 = null;
        }
        aVar3.D0(aVarF2, aVar2);
        b bVar2 = aVar.onPaymentAddNewAddressNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
            bVar2 = null;
        }
        bVar2.a(n30.c.CheckoutPaymentSaveAddress, MapsKt.emptyMap());
        b bVar3 = aVar.onPaymentAddNewAddressNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.s0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O2(String str) {
        return t30.e.INSTANCE.p0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(a aVar, String str) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        Intrinsics.checkNotNullParameter(str, "it");
        np.f fVar = aVar.get_binding();
        if (fVar != null && (shopDisneyFloatLabelTextField = fVar.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        }
        aVar.X2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q2(String str) {
        return t30.e.INSTANCE.C0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(a aVar, Boolean bool) {
        Button button;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            np.f fVar = aVar.get_binding();
            if (fVar == null || (button = fVar.saveBillingAddress) == null) {
                return;
            }
            button.setEnabled(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(a aVar, String str) {
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        Intrinsics.checkNotNullParameter(str, "it");
        np.f fVar = aVar.get_binding();
        if (fVar != null && (shopDisneyFloatLabelTextField = fVar.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField.setContentDescription(new Regex("[0-9](?!$)").replace(str, "$0 "));
        }
        aVar.X2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(a aVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        aVar.X2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(a aVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        aVar.X2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(a aVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        aVar.X2();
        return Unit.INSTANCE;
    }

    private final void W2(com.disney.wdpro.payments.models.a address) {
        f30.c cVar;
        f30.d dVar;
        np.f fVar;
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
        np.f fVar2 = get_binding();
        if (fVar2 != null && (shopDisneyFloatLabelTextField9 = fVar2.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField9.setText(address.a());
        }
        np.f fVar3 = get_binding();
        v30.a aVar = null;
        if (fVar3 != null && (shopDisneyFloatLabelTextField8 = fVar3.creditAddressLineOneField) != null && (editText3 = shopDisneyFloatLabelTextField8.getEditText()) != null) {
            String strA = address.a();
            editText3.setContentDescription(strA != null ? new Regex("[0-9](?!$)").replace(strA, "$0 ") : null);
        }
        np.f fVar4 = get_binding();
        if (fVar4 != null && (shopDisneyFloatLabelTextField7 = fVar4.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField7.setText(address.b());
        }
        np.f fVar5 = get_binding();
        if (fVar5 != null && (shopDisneyFloatLabelTextField6 = fVar5.creditAddressLineTwoField) != null && (editText2 = shopDisneyFloatLabelTextField6.getEditText()) != null) {
            String strB = address.b();
            editText2.setContentDescription(strB != null ? new Regex("[0-9](?!$)").replace(strB, "$0 ") : null);
        }
        np.f fVar6 = get_binding();
        if (fVar6 != null && (shopDisneyFloatLabelTextField5 = fVar6.creditCityField) != null) {
            shopDisneyFloatLabelTextField5.setText(address.c());
        }
        np.f fVar7 = get_binding();
        if (fVar7 != null && (shopDisneyFloatLabelTextField4 = fVar7.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField4.setText(address.e());
        }
        np.f fVar8 = get_binding();
        if (fVar8 != null && (shopDisneyFloatLabelTextField3 = fVar8.creditPostalCodeField) != null && (editText = shopDisneyFloatLabelTextField3.getEditText()) != null) {
            String strE = address.e();
            editText.setContentDescription(strE != null ? new Regex("[0-9](?!$)").replace(strE, "$0 ") : null);
        }
        v30.a aVar2 = this.creditCardEntryViewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar2 = null;
        }
        f30.c[] cVarArrO = aVar2.O();
        int i2 = 0;
        if (cVarArrO == null) {
            cVar = null;
            break;
        }
        int length = cVarArrO.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                cVar = null;
                break;
            }
            cVar = cVarArrO[i3];
            if (Intrinsics.areEqual(cVar.getName(), address.d()) || Intrinsics.areEqual(cVar.a(), address.d())) {
                break;
            } else {
                i3++;
            }
        }
        if (cVar != null) {
            np.f fVar9 = get_binding();
            if (fVar9 != null && (spinner2 = fVar9.creditCountryPickerField) != null) {
                v30.a aVar3 = this.creditCardEntryViewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar3 = null;
                }
                f30.c[] cVarArrO2 = aVar3.O();
                spinner2.setSelection(cVarArrO2 != null ? ArraysKt.indexOf(cVarArrO2, cVar) : 0);
            }
            M2(cVar, address);
        }
        np.f fVar10 = get_binding();
        if (fVar10 != null && (shopDisneyFloatLabelTextField = fVar10.creditStateField) != null && shopDisneyFloatLabelTextField.getVisibility() == 0) {
            np.f fVar11 = get_binding();
            if (fVar11 == null || (shopDisneyFloatLabelTextField2 = fVar11.creditStateField) == null) {
                return;
            }
            shopDisneyFloatLabelTextField2.setText(address.f());
            return;
        }
        if (cVar != null) {
            v30.a aVar4 = this.creditCardEntryViewModel;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar4 = null;
            }
            f30.d[] dVarArrG0 = aVar4.g0(cVar);
            int length2 = dVarArrG0.length;
            while (true) {
                if (i2 >= length2) {
                    dVar = null;
                    break;
                }
                dVar = dVarArrG0[i2];
                if (Intrinsics.areEqual(dVar.getName(), address.f()) || Intrinsics.areEqual(dVar.a(), address.f())) {
                    break;
                } else {
                    i2++;
                }
            }
            if (dVar == null || (fVar = get_binding()) == null || (spinner = fVar.creditStatePickerField) == null) {
                return;
            }
            v30.a aVar5 = this.creditCardEntryViewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                aVar = aVar5;
            }
            spinner.setSelection(ArraysKt.indexOf(aVar.g0(cVar), dVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X2() {
        Button button;
        np.f fVar = get_binding();
        if (fVar == null || (button = fVar.saveBillingAddress) == null) {
            return;
        }
        v30.a aVar = this.creditCardEntryViewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar = null;
        }
        button.setEnabled(aVar.q0(F2()));
    }

    private final void inject() {
        this.creditCardEntryViewModel = (v30.a) v1.d(requireActivity(), getViewModelFactory()).a(v30.a.class);
        I2();
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof b)) {
                throw new RuntimeException("Parent fragment must implement " + b.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof b)) {
                throw new RuntimeException(getContext() + " must implement " + b.class.getSimpleName());
            }
            b bVarRequireActivity = requireActivity();
            if (bVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment.OnPaymentAddNewAddressNavigationListener");
            }
            parentFragment = bVarRequireActivity;
        }
        this.onPaymentAddNewAddressNavigationListener = parentFragment;
    }

    public final v30.d I2() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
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
    public void onActivityCreated(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException {
        f30.c cVar;
        Spinner spinner;
        Button button;
        Button button2;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField;
        EditText editText;
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2;
        String strReplace$default;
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
        np.f fVar;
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
        b bVar = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("ADDRESS_TO_EDIT_KEY") : null;
        final com.disney.wdpro.payments.models.a aVar = serializable instanceof com.disney.wdpro.payments.models.a ? (com.disney.wdpro.payments.models.a) serializable : null;
        np.f fVar2 = get_binding();
        if (fVar2 != null && (button3 = fVar2.saveBillingAddress) != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: p30.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.a.N2(this.a, aVar, view);
                }
            });
        }
        C2();
        np.f fVar3 = get_binding();
        if (fVar3 != null && (shopDisneyFloatLabelTextField25 = fVar3.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField25.h(this.standardFilterLength);
        }
        np.f fVar4 = get_binding();
        if (fVar4 != null && (shopDisneyFloatLabelTextField24 = fVar4.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField24.h(this.standardFilterLength);
        }
        np.f fVar5 = get_binding();
        if (fVar5 != null && (shopDisneyFloatLabelTextField23 = fVar5.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField23.j(new com.disney.wdpro.support.input.validation.e() { // from class: p30.b
                public final boolean validate(String str) {
                    return com.disney.wdpro.paymentsui.fragments.a.O2(str);
                }
            });
        }
        np.f fVar6 = get_binding();
        if (fVar6 != null && (shopDisneyFloatLabelTextField22 = fVar6.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField22.j(new com.disney.wdpro.support.input.validation.e() { // from class: p30.c
                public final boolean validate(String str) {
                    return com.disney.wdpro.paymentsui.fragments.a.Q2(str);
                }
            });
        }
        np.f fVar7 = get_binding();
        if (fVar7 != null && (shopDisneyFloatLabelTextField21 = fVar7.creditCityField) != null) {
            shopDisneyFloatLabelTextField21.h(new InputFilter.LengthFilter(28));
        }
        np.f fVar8 = get_binding();
        if (fVar8 != null && (shopDisneyFloatLabelTextField20 = fVar8.creditCityField) != null) {
            shopDisneyFloatLabelTextField20.h(this.cityFilter);
        }
        np.f fVar9 = get_binding();
        if (fVar9 != null && (shopDisneyFloatLabelTextField19 = fVar9.creditCityField) != null) {
            shopDisneyFloatLabelTextField19.j(new g(f0.f(this, "payment_city_length_error")));
        }
        np.f fVar10 = get_binding();
        if (fVar10 != null && (shopDisneyFloatLabelTextField18 = fVar10.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField18.h(new InputFilter.LengthFilter(10));
        }
        np.f fVar11 = get_binding();
        if (fVar11 != null && (textView2 = fVar11.billingAddressLabelTextView) != null) {
            textView2.setText(f0.f(this, "payment_country_compact_label"));
        }
        np.f fVar12 = get_binding();
        if (fVar12 != null && (shopDisneyFloatLabelTextField17 = fVar12.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField17.setLabel(f0.f(this, "payment_addr_line_one_label"));
        }
        np.f fVar13 = get_binding();
        if (fVar13 != null && (shopDisneyFloatLabelTextField16 = fVar13.creditAddressLineOneField) != null) {
            shopDisneyFloatLabelTextField16.setErrorMessage(f0.f(this, "payment_addr_line_one_error"));
        }
        np.f fVar14 = get_binding();
        if (fVar14 != null && (shopDisneyFloatLabelTextField15 = fVar14.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField15.setLabel(f0.f(this, "payment_addr_line_two_label"));
        }
        np.f fVar15 = get_binding();
        if (fVar15 != null && (shopDisneyFloatLabelTextField14 = fVar15.creditAddressLineTwoField) != null) {
            shopDisneyFloatLabelTextField14.setErrorMessage(f0.f(this, "payment_addr_line_two_error"));
        }
        np.f fVar16 = get_binding();
        if (fVar16 != null && (shopDisneyFloatLabelTextField13 = fVar16.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField13.setLabel(f0.f(this, "payment_zip_code_label"));
        }
        np.f fVar17 = get_binding();
        if (fVar17 != null && (shopDisneyFloatLabelTextField12 = fVar17.creditPostalCodeField) != null) {
            shopDisneyFloatLabelTextField12.setErrorMessage(f0.f(this, "payment_zip_code_error"));
        }
        np.f fVar18 = get_binding();
        if (fVar18 != null && (shopDisneyFloatLabelTextField11 = fVar18.creditStateField) != null) {
            shopDisneyFloatLabelTextField11.setLabel(f0.f(this, "payment_territory"));
        }
        np.f fVar19 = get_binding();
        if (fVar19 != null && (shopDisneyFloatLabelTextField10 = fVar19.creditStateField) != null) {
            shopDisneyFloatLabelTextField10.setErrorMessage(f0.f(this, "payment_state_error"));
        }
        np.f fVar20 = get_binding();
        if (fVar20 != null && (textView = fVar20.creditStateCompactField) != null) {
            textView.setText(f0.f(this, "payment_state_compact_label"));
        }
        np.f fVar21 = get_binding();
        if (fVar21 != null && (shopDisneyFloatLabelTextField9 = fVar21.creditCityField) != null) {
            shopDisneyFloatLabelTextField9.setLabel(f0.f(this, "payment_city_label"));
        }
        np.f fVar22 = get_binding();
        if (fVar22 != null && (shopDisneyFloatLabelTextField8 = fVar22.creditCityField) != null) {
            shopDisneyFloatLabelTextField8.setErrorMessage(f0.f(this, "payment_city_error"));
        }
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        int i2 = pm.h.inspire_spinner_layout;
        v30.a aVar2 = this.creditCardEntryViewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar2 = null;
        }
        f30.c[] cVarArrO = aVar2.O();
        if (cVarArrO == null) {
            cVarArrO = new f30.c[0];
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter((Context) rVarRequireActivity, i2, (Object[]) cVarArrO);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        np.f fVar23 = get_binding();
        if (fVar23 != null && (spinner4 = fVar23.creditCountryPickerField) != null) {
            spinner4.setAdapter((SpinnerAdapter) arrayAdapter);
        }
        if (L2() && (fVar = get_binding()) != null && (shopDisneyFloatLabelTextField7 = fVar.creditPostalCodeField) != null && (validators = shopDisneyFloatLabelTextField7.getValidators()) != null) {
            v30.a aVar3 = this.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            validators.add(aVar3.getPostalCodeValidator());
        }
        v30.a aVar4 = this.creditCardEntryViewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            aVar4 = null;
        }
        aVar4.k0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.d
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.a.R2(this.a, (Boolean) obj);
            }
        });
        String strF = aVar != null ? f0.f(this, "payment_edit_billing_address") : f0.f(this, "payment_add_new_address");
        b bVar2 = this.onPaymentAddNewAddressNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
            bVar2 = null;
        }
        bVar2.b(strF);
        np.f fVar24 = get_binding();
        if (fVar24 != null && (spinner3 = fVar24.creditCountryPickerField) != null) {
            spinner3.setOnItemSelectedListener(new h());
        }
        np.f fVar25 = get_binding();
        if (fVar25 != null && (spinner2 = fVar25.creditStatePickerField) != null) {
            spinner2.setOnItemSelectedListener(new i());
        }
        if (aVar != null) {
            W2(aVar);
        } else {
            v30.a aVar5 = this.creditCardEntryViewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar5 = null;
            }
            f30.c[] cVarArrO2 = aVar5.O();
            if (cVarArrO2 == null) {
                cVar = null;
                break;
            }
            int length = cVarArrO2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    cVar = null;
                    break;
                }
                cVar = cVarArrO2[i3];
                if (Intrinsics.areEqual(cVar.a(), Locale.US.getCountry())) {
                    break;
                } else {
                    i3++;
                }
            }
            np.f fVar26 = get_binding();
            if (fVar26 != null && (spinner = fVar26.creditCountryPickerField) != null) {
                v30.a aVar6 = this.creditCardEntryViewModel;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    aVar6 = null;
                }
                f30.c[] cVarArrO3 = aVar6.O();
                spinner.setSelection(cVarArrO3 != null ? ArraysKt.indexOf(cVarArrO3, cVar) : 0, false);
            }
            D2(cVar);
        }
        np.f fVar27 = get_binding();
        if (fVar27 != null && (shopDisneyFloatLabelTextField6 = fVar27.creditAddressLineOneField) != null && (editText5 = shopDisneyFloatLabelTextField6.getEditText()) != null) {
            w.a(editText5, new Function1() { // from class: p30.e
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.a.S2(this.a, (String) obj);
                }
            });
        }
        np.f fVar28 = get_binding();
        if (fVar28 != null && (shopDisneyFloatLabelTextField5 = fVar28.creditAddressLineTwoField) != null && (editText4 = shopDisneyFloatLabelTextField5.getEditText()) != null) {
            w.a(editText4, new Function1() { // from class: p30.f
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.a.T2(this.a, (String) obj);
                }
            });
        }
        np.f fVar29 = get_binding();
        if (fVar29 != null && (shopDisneyFloatLabelTextField4 = fVar29.creditCityField) != null && (editText3 = shopDisneyFloatLabelTextField4.getEditText()) != null) {
            w.a(editText3, new Function1() { // from class: p30.g
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.a.U2(this.a, (String) obj);
                }
            });
        }
        np.f fVar30 = get_binding();
        if (fVar30 != null && (shopDisneyFloatLabelTextField3 = fVar30.creditStateField) != null && (editText2 = shopDisneyFloatLabelTextField3.getEditText()) != null) {
            w.a(editText2, new Function1() { // from class: p30.h
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.a.V2(this.a, (String) obj);
                }
            });
        }
        np.f fVar31 = get_binding();
        if (fVar31 != null && (shopDisneyFloatLabelTextField2 = fVar31.creditStateField) != null) {
            t30.e eVar = t30.e.INSTANCE;
            String strW = eVar.w("state", "maxLengthDynamic");
            if (strW != null) {
                eVar.J();
                strReplace$default = StringsKt.replace$default(strW, "{{arg}}", String.valueOf(0), false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            shopDisneyFloatLabelTextField2.j(new f(strReplace$default));
        }
        np.f fVar32 = get_binding();
        if (fVar32 != null && (shopDisneyFloatLabelTextField = fVar32.creditPostalCodeField) != null && (editText = shopDisneyFloatLabelTextField.getEditText()) != null) {
            w.a(editText, new Function1() { // from class: p30.i
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.a.P2(this.a, (String) obj);
                }
            });
        }
        np.f fVar33 = get_binding();
        if (fVar33 != null && (button2 = fVar33.saveBillingAddress) != null) {
            button2.setText(f0.f(this, "payment_continue_button"));
        }
        np.f fVar34 = get_binding();
        if (fVar34 != null && (button = fVar34.saveBillingAddress) != null) {
            v30.a aVar7 = this.creditCardEntryViewModel;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar7 = null;
            }
            button.setEnabled(aVar7.q0(aVar));
        }
        b bVar3 = this.onPaymentAddNewAddressNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddNewAddressNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.a(n30.c.CheckoutPaymentAddEditAddress, MapsKt.emptyMap());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditAdrFrag", a.class.getName());
        this._binding = np.f.c(inflater, container, false);
        np.f fVar = get_binding();
        if (fVar != null) {
            return fVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
