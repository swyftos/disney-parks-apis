package com.disney.wdpro.paymentsui.fragments;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.TextViewExtensionsKt;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyFloatLabelTextField;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.input.filter.LettersOnlyInputFilter;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.input.validation.Validator;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer;
import com.microblink.blinkcard.intent.BaseIntentTransferable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.card.payment.CreditCard;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: AddEditCreditCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\b\u0006*\u0001h\u0018\u0000 k2\u00020\u0001:\u0002klB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J-\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\u0003J)\u00108\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010O\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010V\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010`\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0016\u0010a\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^R\u0016\u0010b\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u0016\u0010c\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R\u0018\u0010d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010i\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006m"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "", "initRecap", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "newParameters", "updateWalletViewModel", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "initializeCreditCardEntryViewModel", "inject", "Landroid/view/View;", "view", "setUpView", "(Landroid/view/View;)V", "populateData", "removeCreditCard", "checkYearAndMonthValidity", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyFloatLabelTextField;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "updateAddressFields", "(Lcom/disney/wdpro/payments/models/Address;)V", "", "pan", "ccCardTextWatcher", "(Ljava/lang/String;)V", "date", "exprTextWatcher", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "cameraVisibility", "I", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "mRecognizerBundle", "Lcom/microblink/blinkcard/entities/recognizers/RecognizerBundle;", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "mRecognizer", "Lcom/microblink/blinkcard/entities/recognizers/blinkcard/BlinkCardRecognizer;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "onPaymentAddEditCreditNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "navigationWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "", "keyDel", "Z", "dateKeyDel", "removingSpace", "removingSlash", "inLineView", "initialized", "tempCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "reCapToken", "Ljava/lang/String;", "com/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$nameFilter$1", "nameFilter", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$nameFilter$1;", "Companion", "OnPaymentAddEditCreditNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class AddEditCreditCompactFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int cameraVisibility;
    private CreditCardEntryViewModel creditCardEntryViewModel;
    private boolean dateKeyDel;
    private boolean inLineView;
    private boolean initialized;
    private boolean keyDel;
    private BlinkCardRecognizer mRecognizer;
    private RecognizerBundle mRecognizerBundle;
    private DpayAlertDialog navigationWarning;
    private OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;
    private boolean removingSlash;
    private boolean removingSpace;
    private DisplayCard tempCard;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String reCapToken = "";
    private final AddEditCreditCompactFragment$nameFilter$1 nameFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$nameFilter$1
        protected boolean isCharAllowed(char c) {
            return Character.isLetter(c) || c == ' ' || c == '\'' || c == '-';
        }
    };

    /* JADX INFO: compiled from: AddEditCreditCompactFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$OnPaymentAddEditCreditNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "", "onSaveCreditCompact", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onOverrideCreditCompact", "", "title", "updatePaymentHeader", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/payments/models/Address;", "address", "addNewAddressOrEdit", "(Lcom/disney/wdpro/payments/models/Address;)V", "navigateToAddressList", "()V", "navigateBack", "", "loading", "onLoading", "(Z)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "onCameraRequest", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentAddEditCreditNavigationListener extends DpayListener {
        void addNewAddressOrEdit(Address address);

        void navigateBack();

        void navigateToAddressList();

        void onCameraRequest();

        void onLoading(boolean loading);

        void onOverrideCreditCompact(DisplayCard displayCard);

        void onSaveCreditCompact(DisplayCard displayCard);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String title);
    }

    private final void initRecap() {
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
    private final void inject() throws UninitializedPropertyAccessException {
        OnPaymentAddEditCreditNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentAddEditCreditNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentAddEditCreditNavigationListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof OnPaymentAddEditCreditNavigationListener) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListenerRequireActivity = requireActivity();
            if (onPaymentAddEditCreditNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener");
            }
            parentFragment = onPaymentAddEditCreditNavigationListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + OnPaymentAddEditCreditNavigationListener.class.getSimpleName());
        }
        this.onPaymentAddEditCreditNavigationListener = parentFragment;
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.creditCardEntryViewModel = (CreditCardEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(CreditCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
        initRecap();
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

    /* JADX INFO: compiled from: AddEditCreditCompactFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment$Companion;", "", "()V", "CARD_TO_EDIT_KEY", "", "CUSTOM_TITLE_KEY", "PENDING_NEW_REWARDS_CARD_KEY", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "pendingNewRewardsCard", "title", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AddEditCreditCompactFragment newInstance$default(Companion companion, DisplayCard displayCard, DisplayCard displayCard2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                displayCard = null;
            }
            if ((i & 2) != 0) {
                displayCard2 = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.newInstance(displayCard, displayCard2, str);
        }

        public final AddEditCreditCompactFragment newInstance(DisplayCard displayCard, DisplayCard pendingNewRewardsCard, String title) {
            AddEditCreditCompactFragment addEditCreditCompactFragment = new AddEditCreditCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("CARD_TO_EDIT_KEY", displayCard);
            bundle.putSerializable("PENDING_NEW_REWARDS_CARD_KEY", pendingNewRewardsCard);
            bundle.putString("CUSTOM_TITLE_KEY", title);
            addEditCreditCompactFragment.setArguments(bundle);
            return addEditCreditCompactFragment;
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateWalletViewModel(FraudParameter[] newParameters) throws UninitializedPropertyAccessException {
        DisplayCard displayCard = this.tempCard;
        if (displayCard != null) {
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            paymentViewModel.updateWalletCard(displayCard, this.reCapToken, Long.valueOf(CardValidator.INSTANCE.getTtp()), (FraudParameter[]) Arrays.copyOf(newParameters, newParameters.length));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void addCreditCard(DisplayCard card) throws UninitializedPropertyAccessException {
        Bundle arguments = getArguments();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("PENDING_NEW_REWARDS_CARD_KEY") : null;
        DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        if (displayCard != null) {
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            paymentViewModel.removeAllRewardsCards();
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
        }
        if (card.getIsCardOnFile()) {
            CardDetails details = card.getDetails();
            details.setWalletEdit(true);
            details.setSaveToProfile(true);
            details.setIssuer(card.getIssuer());
            details.setCardDisplayNumber(card.getDisplayNumber());
            String exprDate = card.getDetails().getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate, "card.details.exprDate");
            details.setExprDate(StringsKt.replace$default(CardHelperKt.formatExpiryDateCompact(exprDate), "/", "", false, 4, (Object) null));
            this.tempCard = card;
            if (CardValidator.INSTANCE.getFinancialSettingsHelper().isDeviceIDEnabled()) {
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
                return;
            } else {
                updateWalletViewModel(new FraudParameter[0]);
                return;
            }
        }
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        if (paymentViewModel3.isUserLoggedIn()) {
            if (card.getDetails().isSaveToProfile()) {
                CardDetails details2 = card.getDetails();
                details2.setWalletEdit(false);
                PaymentViewModel paymentViewModel4 = this.paymentViewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel4 = null;
                }
                List list = (List) paymentViewModel4.getWalletCards().getValue();
                if (list != null && list.size() == 0) {
                    details2.setWalletDefault(true);
                }
                details2.setSaveToProfile(true);
                details2.setIssuer(card.getIssuer());
                details2.setCardDisplayNumber(card.getDisplayNumber());
                String exprDate2 = card.getDetails().getExprDate();
                Intrinsics.checkNotNullExpressionValue(exprDate2, "card.details.exprDate");
                details2.setExprDate(StringsKt.replace$default(CardHelperKt.formatExpiryDateCompact(exprDate2), "/", "", false, 4, (Object) null));
            }
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.onOverrideCreditCompact(card);
            return;
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener3;
        }
        onPaymentAddEditCreditNavigationListener.onSaveCreditCompact(card);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3, reason: invalid class name */
    /* JADX INFO: compiled from: AddEditCreditCompactFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3", f = "AddEditCreditCompactFragment.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddEditCreditCompactFragment.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$addCreditCard$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: AddEditCreditCompactFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<FraudParameter[], Unit> {
            AnonymousClass1(Object obj) {
                super(1, obj, AddEditCreditCompactFragment.class, "updateWalletViewModel", "updateWalletViewModel([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FraudParameter[] fraudParameterArr) throws UninitializedPropertyAccessException {
                invoke2(fraudParameterArr);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FraudParameter[] p0) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(p0, "p0");
                ((AddEditCreditCompactFragment) this.receiver).updateWalletViewModel(p0);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws UninitializedPropertyAccessException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CardValidator cardValidator = CardValidator.INSTANCE;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(AddEditCreditCompactFragment.this);
                PaymentViewModel paymentViewModel = AddEditCreditCompactFragment.this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel = null;
                }
                this.label = 1;
                if (cardValidator.provideDeviceInfo(lifecycleScope, paymentViewModel.getSessionToken(), new AnonymousClass1(AddEditCreditCompactFragment.this), new FraudParameter[0], this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditCCFrag", AddEditCreditCompactFragment.class.getName());
        return inflater.inflate(R.layout.fragment_add_edit_credit_compact, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityCreated(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        this.inLineView = true;
        if (!this.initialized) {
            this.initialized = true;
            initializeCreditCardEntryViewModel();
        }
        View view = getView();
        if (view != null) {
            setUpView(view);
            populateData(view);
        }
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getEditMode()) {
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
            if (onPaymentAddEditCreditNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            } else {
                onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
            }
            onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.checkoutpayment_editcard, MapsKt.emptyMap());
            return;
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener3;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.checkoutpayment_addcard, MapsKt.emptyMap());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onResume() throws UninitializedPropertyAccessException {
        super.onResume();
        View view = getView();
        if (view != null) {
            populateData(view);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void initializeCreditCardEntryViewModel() throws UninitializedPropertyAccessException {
        Unit unit;
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.removeCard();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("CARD_TO_EDIT_KEY") : null;
        DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        Session session = (Session) paymentViewModel.getSession().getValue();
        if (session != null) {
            boolean z = true;
            if (displayCard != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel3 = null;
                }
                creditCardEntryViewModel3.setEditMode(true);
                CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel4 = null;
                }
                session.getUser();
                Intrinsics.checkNotNullExpressionValue(null, "session.user");
                session.getContent();
                Intrinsics.checkNotNullExpressionValue(null, "session.content");
                creditCardEntryViewModel4.loadData(null, null, displayCard);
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
                session.getUser();
                Intrinsics.checkNotNullExpressionValue(null, "session.user");
                session.getContent();
                Intrinsics.checkNotNullExpressionValue(null, "session.content");
                creditCardEntryViewModel5.loadData(null, null);
            }
            CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel6 = null;
            }
            CardValidator cardValidator = CardValidator.INSTANCE;
            if (!cardValidator.getFinancialSettingsHelper().getShowCardOnFile() && !cardValidator.getFinancialSettingsHelper().getShowWallet() && cardValidator.getFinancialSettingsHelper().getCreditWalletLimit() >= 0) {
                z = false;
            }
            creditCardEntryViewModel6.setShowSaveCardOption(z);
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel7;
            }
            creditCardEntryViewModel2.setShowSecurityCode(cardValidator.getFinancialSettingsHelper().getCvvRequired());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void setUpView(final View view) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.isLoading().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.setUpView$lambda$9(view, this, (Boolean) obj);
            }
        });
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getOnWalletUpdated().observe(getViewLifecycleOwner(), new EventObserver(new Function1<Unit, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.2
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) throws UninitializedPropertyAccessException {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = AddEditCreditCompactFragment.this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener2 = null;
                }
                onPaymentAddEditCreditNavigationListener2.navigateBack();
            }
        }));
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getOnWalletUpdateError().observe(getViewLifecycleOwner(), new EventObserver(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.3
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws UninitializedPropertyAccessException {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = AddEditCreditCompactFragment.this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener2 = null;
                }
                String string = AddEditCreditCompactFragment.this.getString(R.string.payment_failure_to_save);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_failure_to_save)");
                String string2 = AddEditCreditCompactFragment.this.getString(R.string.payment_please_review_fields);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string\n     …ent_please_review_fields)");
                onPaymentAddEditCreditNavigationListener2.onError(string, string2, it);
            }
        }));
        PaymentViewModel paymentViewModel4 = this.paymentViewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getOnRemoveWalletCardProcessed().observe(getViewLifecycleOwner(), new EventObserver(new Function1<Unit, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.4
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) throws UninitializedPropertyAccessException {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = AddEditCreditCompactFragment.this.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener2 = null;
                }
                onPaymentAddEditCreditNavigationListener2.navigateBack();
            }
        }));
        if (this.inLineView) {
            CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.getCardToSave().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddEditCreditCompactFragment.setUpView$lambda$11(this.f$0, (DisplayCard) obj);
                }
            });
        }
        final Function1<View, Unit> function1 = new Function1<View, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$setUpView$addressClickListener$1
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view2) throws UninitializedPropertyAccessException {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(View it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.this$0.onPaymentAddEditCreditNavigationListener;
                CreditCardEntryViewModel creditCardEntryViewModel2 = null;
                AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = null;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener2 = null;
                }
                onPaymentAddEditCreditNavigationListener2.trackAction(PaymentsAnalyticsEvent.EditBillingAddress, MapsKt.emptyMap());
                PaymentViewModel paymentViewModel5 = this.this$0.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel5 = null;
                }
                if (paymentViewModel5.isUserLoggedIn()) {
                    AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener4 = this.this$0.onPaymentAddEditCreditNavigationListener;
                    if (onPaymentAddEditCreditNavigationListener4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    } else {
                        onPaymentAddEditCreditNavigationListener3 = onPaymentAddEditCreditNavigationListener4;
                    }
                    onPaymentAddEditCreditNavigationListener3.navigateToAddressList();
                    return;
                }
                AddEditCreditCompactFragment.OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener5 = this.this$0.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                    onPaymentAddEditCreditNavigationListener5 = null;
                }
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.this$0.creditCardEntryViewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel2 = creditCardEntryViewModel3;
                }
                onPaymentAddEditCreditNavigationListener5.addNewAddressOrEdit((Address) creditCardEntryViewModel2.getSelectedBillingAddress().getValue());
            }
        };
        ((LinearLayout) view.findViewById(R.id.addBillingAddressLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddEditCreditCompactFragment.setUpView$lambda$12(function1, view2);
            }
        });
        ((ImageButton) view.findViewById(R.id.addressSlideRightButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddEditCreditCompactFragment.setUpView$lambda$13(function1, view2);
            }
        });
        ((Button) view.findViewById(R.id.creditSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda6
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.setUpView$lambda$14(this.f$0, view2);
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel2 = null;
        }
        if (creditCardEntryViewModel2.getEditMode()) {
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setFocusable(false);
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setEnabled(false);
            TextView textView = (TextView) view.findViewById(R.id.removeCardButton);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda7
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    AddEditCreditCompactFragment.setUpView$lambda$16$lambda$15(this.f$0, view2);
                }
            });
            textView.setVisibility(0);
        }
        ((RelativeLayout) view.findViewById(R.id.addCreditCardInputLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddEditCreditCompactFragment.setUpView$lambda$17(view, view2);
            }
        });
        List<Validator> validators = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getValidators();
        CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel3 = null;
        }
        validators.add(creditCardEntryViewModel3.getCreditCardValidator());
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).addFilter(new InputFilter.LengthFilter(19));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.topMargin = 5;
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setLayoutParams(layoutParams);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setTextSize(14.0f);
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).getEditText().setTextSize(16.0f);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setTextSize(14.0f);
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField)).getEditText().setTextSize(14.0f);
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField)).addFilter(this.nameFilter);
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField);
        CardValidator cardValidator = CardValidator.INSTANCE;
        shopDisneyFloatLabelTextField.addFilter(new InputFilter.LengthFilter(cardValidator.getMaxLengthCardholderName()));
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField2 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy = cardValidator.getErrorFromCopy("cardholderName", "minlength");
        if (errorFromCopy == null) {
            errorFromCopy = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy, "getString(R.string.payment_cardholder_error)");
        }
        shopDisneyFloatLabelTextField2.addValidator(new AbstractValidator(errorFromCopy) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.9
            public boolean validate(String input) {
                return CardValidator.INSTANCE.validateCardHolderNameMinLength(input);
            }
        });
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField3 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy2 = cardValidator.getErrorFromCopy("cardholderName", "maxlength");
        if (errorFromCopy2 == null) {
            errorFromCopy2 = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy2, "getString(R.string.payment_cardholder_error)");
        }
        shopDisneyFloatLabelTextField3.addValidator(new AbstractValidator(errorFromCopy2) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.10
            public boolean validate(String input) {
                return CardValidator.INSTANCE.validateCardHolderNameMaxLength(input);
            }
        });
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField4 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy3 = cardValidator.getErrorFromCopy("cardholderName", "pattern");
        if (errorFromCopy3 == null) {
            errorFromCopy3 = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy3, "getString(R.string.payment_cardholder_error)");
        }
        shopDisneyFloatLabelTextField4.addValidator(new AbstractValidator(errorFromCopy3) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.11
            public boolean validate(String input) {
                return CardValidator.INSTANCE.validateCardHolderNameCharacters(input);
            }
        });
        ShopDisneyFloatLabelTextField shopDisneyFloatLabelTextField5 = (ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField);
        String errorFromCopy4 = cardValidator.getErrorFromCopy("cardholderName", "required");
        if (errorFromCopy4 == null) {
            errorFromCopy4 = getString(R.string.payment_cardholder_error);
            Intrinsics.checkNotNullExpressionValue(errorFromCopy4, "getString(R.string.payment_cardholder_error)");
        }
        shopDisneyFloatLabelTextField5.addValidator(new AbstractValidator(errorFromCopy4) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.12
            public boolean validate(String input) {
                String strReplace$default;
                return (input == null || (strReplace$default = StringsKt.replace$default(input, " ", "", false, 4, (Object) null)) == null || strReplace$default.length() <= 0) ? false : true;
            }
        });
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setTypeface(Typeface.DEFAULT);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setTransformationMethod(new PasswordTransformationMethod());
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setInputType(2);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        List<Validator> validators2 = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getValidators();
        CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel4 = null;
        }
        validators2.add(creditCardEntryViewModel4.getSecurityCodeValidator());
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(7)});
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).addValidator(new AbstractValidator(getString(R.string.payment_exp_month_error)) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.13
            public boolean validate(String input) {
                return CardValidator.INSTANCE.validateMonth(input);
            }
        });
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).addValidator(new AbstractValidator(getString(R.string.payment_four_digit_year_error)) { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.setUpView.14
            public boolean validate(String input) {
                boolean z = false;
                if (input == null) {
                    return false;
                }
                int length = input.length();
                if (4 <= length && length < 7) {
                    z = true;
                }
                return !z;
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel5 = null;
        }
        creditCardEntryViewModel5.getTokenizeError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda9
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.setUpView$lambda$20(view, this, (Throwable) obj);
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel6 = null;
        }
        creditCardEntryViewModel6.getEncryptedCardNumber().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda10
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.setUpView$lambda$22(view, this, (String) obj);
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel7 = null;
        }
        creditCardEntryViewModel7.getIssuer().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda11
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.setUpView$lambda$25(this.f$0, view, (IssuerNameEnum) obj);
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel8 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel8 = null;
        }
        creditCardEntryViewModel8.getReadyToAdd().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                AddEditCreditCompactFragment.setUpView$lambda$27(view, (Boolean) obj);
            }
        });
        ((ImageView) view.findViewById(R.id.scanCardImage)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.setUpView$lambda$28(this.f$0, view2);
            }
        });
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("CUSTOM_TITLE_KEY") : null;
        if (string == null || string.length() == 0) {
            CreditCardEntryViewModel creditCardEntryViewModel9 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel9 = null;
            }
            if (creditCardEntryViewModel9.getEditMode()) {
                string = getString(R.string.payment_edit_credit_card_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_edit_credit_card_title)");
            } else {
                string = getString(R.string.payment_add_a_credit_card_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payme…_add_a_credit_card_title)");
            }
        }
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
        }
        onPaymentAddEditCreditNavigationListener.updatePaymentHeader(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$9(View view, AddEditCreditCompactFragment this$0, Boolean loading) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((Button) view.findViewById(R.id.creditSavePaymentCard)).setEnabled(!loading.booleanValue());
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        Intrinsics.checkNotNullExpressionValue(loading, "loading");
        onPaymentAddEditCreditNavigationListener.onLoading(loading.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$11(AddEditCreditCompactFragment this$0, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (displayCard != null) {
            this$0.addCreditCard(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$12(Function1 tmp0, View view) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$13(Function1 tmp0, View view) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$14(AddEditCreditCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
        CreditCardEntryViewModel creditCardEntryViewModel = null;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.SaveAddedCard, MapsKt.emptyMap());
        CreditCardEntryViewModel creditCardEntryViewModel2 = this$0.creditCardEntryViewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            creditCardEntryViewModel = creditCardEntryViewModel2;
        }
        creditCardEntryViewModel.saveCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$16$lambda$15(AddEditCreditCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.removeCreditCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$17(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "$view");
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$20(View view, AddEditCreditCompactFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(8);
            ((ImageView) view.findViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
            OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            if (!Intrinsics.areEqual(creditCardEntryViewModel.getErrorCodeFromBackend(), "400")) {
                OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this$0.onPaymentAddEditCreditNavigationListener;
                if (onPaymentAddEditCreditNavigationListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                } else {
                    onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
                }
                onPaymentAddEditCreditNavigationListener.onError("", "", th);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Tokenize CC", "Tokenize failure", linkedHashMap);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField);
            shopDisneyContentAwareTextField.showNotValid(true);
            shopDisneyContentAwareTextField.setErrorMessage(shopDisneyContentAwareTextField.getResources().getString(R.string.payment_credit_card_num_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$22(View view, AddEditCreditCompactFragment this$0, String str) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((TextView) view.findViewById(R.id.storedCardTandcError)).setVisibility(8);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setText(str);
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (!creditCardEntryViewModel.getEditMode()) {
            PaymentViewModel paymentViewModel = this$0.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            CreditCardEntryViewModel creditCardEntryViewModel3 = this$0.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel3 = null;
            }
            if (ErrorExentionsKt.isCardInWalletOrOrder(paymentViewModel, creditCardEntryViewModel3)) {
                CreditCardEntryViewModel creditCardEntryViewModel4 = this$0.creditCardEntryViewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel2 = creditCardEntryViewModel4;
                }
                creditCardEntryViewModel2.setDuplicate(true);
                ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(8);
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField);
                String duplicateCardLabel = ContentCopyHelperKt.getDuplicateCardLabel(CardValidator.INSTANCE.getContentCopyData());
                if (duplicateCardLabel == null) {
                    duplicateCardLabel = shopDisneyContentAwareTextField.getResources().getString(R.string.payment_duplicate_error);
                }
                shopDisneyContentAwareTextField.setErrorMessage(duplicateCardLabel);
                shopDisneyContentAwareTextField.showNotValid(true);
                return;
            }
        }
        CreditCardEntryViewModel creditCardEntryViewModel5 = this$0.creditCardEntryViewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel5 = null;
        }
        creditCardEntryViewModel5.setDuplicate(false);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).setHelperText(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$25(AddEditCreditCompactFragment this$0, View view, IssuerNameEnum issuerNameEnum) throws UninitializedPropertyAccessException {
        boolean zValidateIssuer;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        Unit unit = null;
        if (issuerNameEnum != null) {
            String lowerCase = issuerNameEnum.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
            CardValidator cardValidator = CardValidator.INSTANCE;
            Map<String, String> cardImages = cardValidator.getCardImages("s");
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            Boolean bool = (Boolean) creditCardEntryViewModel.isDisneyVisa().getValue();
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            Intrinsics.checkNotNullExpressionValue(bool, "creditCardEntryViewModel…DisneyVisa.value ?: false");
            boolean zBooleanValue = bool.booleanValue();
            if (!Intrinsics.areEqual(lowerCase, "vis")) {
                ImageView imageView = (ImageView) view.findViewById(R.id.cardIssuerImage);
                Intrinsics.checkNotNullExpressionValue(imageView, "view.cardIssuerImage");
                ImageDownloaderUtilKt.getIcon(imageView, cardImages.get(lowerCase));
                ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(0);
                ((ImageView) view.findViewById(R.id.scanCardImage)).setVisibility(8);
            } else if (Intrinsics.areEqual(lowerCase, "vis")) {
                if (zBooleanValue) {
                    ImageView imageView2 = (ImageView) view.findViewById(R.id.cardIssuerImage);
                    Intrinsics.checkNotNullExpressionValue(imageView2, "view.cardIssuerImage");
                    ImageDownloaderUtilKt.getIcon(imageView2, cardImages.get("dvis"));
                } else {
                    ImageView imageView3 = (ImageView) view.findViewById(R.id.cardIssuerImage);
                    Intrinsics.checkNotNullExpressionValue(imageView3, "view.cardIssuerImage");
                    ImageDownloaderUtilKt.getIcon(imageView3, cardImages.get("visBrand"));
                }
                ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(0);
                ((ImageView) view.findViewById(R.id.scanCardImage)).setVisibility(8);
            } else {
                ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(8);
                ((ImageView) view.findViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
            }
            if (issuerNameEnum == IssuerNameEnum.AMX) {
                ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
            } else {
                ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
            }
            if (zBooleanValue) {
                zValidateIssuer = cardValidator.validateIssuer("dvis");
            } else {
                zValidateIssuer = cardValidator.validateIssuer(lowerCase);
            }
            if (!zValidateIssuer) {
                boolean zValidateIssuer2 = cardValidator.validateIssuer("dvis");
                int iHowManyIssuersAllowed = cardValidator.getClientSettingsHelper().howManyIssuersAllowed();
                String str3 = "";
                if (zValidateIssuer2 && iHowManyIssuersAllowed == 1) {
                    OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
                    if (onPaymentAddEditCreditNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                        onPaymentAddEditCreditNavigationListener = null;
                    }
                    String string = this$0.getResources().getString(R.string.payment_issuer_error);
                    Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.payment_issuer_error)");
                    Object obj = cardValidator.getContentCopyData().getValidationErrors().get("cardNumber");
                    Map map = obj instanceof Map ? (Map) obj : null;
                    if (map != null && (str2 = (String) map.get("issuerNotPermittedDVIS")) != null) {
                        str3 = str2;
                    }
                    onPaymentAddEditCreditNavigationListener.onError(string, str3, null);
                } else {
                    OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this$0.onPaymentAddEditCreditNavigationListener;
                    if (onPaymentAddEditCreditNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
                        onPaymentAddEditCreditNavigationListener2 = null;
                    }
                    String string2 = this$0.getResources().getString(R.string.payment_issuer_error);
                    Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.string.payment_issuer_error)");
                    Object obj2 = cardValidator.getContentCopyData().getValidationErrors().get("cardNumber");
                    Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map2 != null && (str = (String) map2.get("issuerNotPermitted")) != null) {
                        str3 = str;
                    }
                    onPaymentAddEditCreditNavigationListener2.onError(string2, str3, null);
                }
            } else {
                Unit unit2 = this$0.creditCardEntryViewModel;
                if (unit2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    unit = unit2;
                }
                unit.checkFormValidity$dpay_ui_release();
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(8);
            ((ImageView) view.findViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$27(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "$view");
        if (bool != null) {
            ((Button) view.findViewById(R.id.creditSavePaymentCard)).setEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$28(AddEditCreditCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = this$0.onPaymentAddEditCreditNavigationListener;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = null;
        if (onPaymentAddEditCreditNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
            onPaymentAddEditCreditNavigationListener = null;
        }
        onPaymentAddEditCreditNavigationListener.trackAction(PaymentsAnalyticsEvent.AddCard_Scan, MapsKt.emptyMap());
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener3 = this$0.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener2 = onPaymentAddEditCreditNavigationListener3;
        }
        onPaymentAddEditCreditNavigationListener2.onCameraRequest();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    private final void populateData(final View view) throws UninitializedPropertyAccessException {
        int i;
        int i2;
        String saveToProfileSubLabel;
        String saveToProfileDisclaimer;
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        String securityCode = creditCardEntryViewModel.getSecurityCode();
        if (securityCode != null) {
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getValidators().clear();
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).setText(securityCode);
        }
        CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel3 = null;
        }
        String cardHolderName = creditCardEntryViewModel3.getCardHolderName();
        if (cardHolderName != null) {
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField)).setText(cardHolderName);
        }
        CreditCardEntryViewModel creditCardEntryViewModel4 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel4 = null;
        }
        creditCardEntryViewModel4.getSelectedBillingAddress().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda12
            public final void onChanged(Object obj) {
                AddEditCreditCompactFragment.populateData$lambda$31(this.f$0, (Address) obj);
            }
        });
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField);
        if (shopDisneyContentAwareTextField != null) {
            shopDisneyContentAwareTextField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda13
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                    AddEditCreditCompactFragment.populateData$lambda$32(view, this, view2, z);
                }
            });
        }
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = (ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField);
        CreditCardEntryViewModel creditCardEntryViewModel5 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel5 = null;
        }
        if (creditCardEntryViewModel5.getShowSecurityCode()) {
            i = 0;
        } else {
            CreditCardEntryViewModel creditCardEntryViewModel6 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel6 = null;
            }
            creditCardEntryViewModel6.checkFormValidity$dpay_ui_release();
            i = 8;
        }
        shopDisneyContentAwareTextField2.setVisibility(i);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.creditCardSaveToProfileLayout);
        CreditCardEntryViewModel creditCardEntryViewModel7 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel7 = null;
        }
        if (creditCardEntryViewModel7.getShowSaveCardOption()) {
            CreditCardEntryViewModel creditCardEntryViewModel8 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel8 = null;
            }
            if (creditCardEntryViewModel8.getEditMode()) {
                CreditCardEntryViewModel creditCardEntryViewModel9 = this.creditCardEntryViewModel;
                if (creditCardEntryViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel9 = null;
                }
                if (creditCardEntryViewModel9.getCardOnFile()) {
                    i2 = 8;
                }
            }
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        CardValidator cardValidator = CardValidator.INSTANCE;
        Object obj = cardValidator.getContentCopyData().getCREDIT_CARD().get("storedCardTerms");
        if ((obj instanceof String ? (String) obj : null) != null) {
            TextView textView = (TextView) view.findViewById(R.id.storedCardTandC);
            Intrinsics.checkNotNullExpressionValue(textView, "view.storedCardTandC");
            String string = getString(R.string.payments_learn_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payments_learn_more)");
            TextViewExtensionsKt.setTextWithLearnMoreSupport$default(textView, string, new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$populateData$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws UninitializedPropertyAccessException {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() throws UninitializedPropertyAccessException {
                    String strTakeLast;
                    CreditCardEntryViewModel creditCardEntryViewModel10 = this.this$0.creditCardEntryViewModel;
                    if (creditCardEntryViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                        creditCardEntryViewModel10 = null;
                    }
                    if (creditCardEntryViewModel10.getIssuer().getValue() != null) {
                        CreditCardEntryViewModel creditCardEntryViewModel11 = this.this$0.creditCardEntryViewModel;
                        if (creditCardEntryViewModel11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                            creditCardEntryViewModel11 = null;
                        }
                        if (creditCardEntryViewModel11.getEncryptedCardNumber().getValue() != null) {
                            FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
                            AddEditCreditCompactFragment addEditCreditCompactFragment = this.this$0;
                            CreditCardEntryViewModel creditCardEntryViewModel12 = addEditCreditCompactFragment.creditCardEntryViewModel;
                            if (creditCardEntryViewModel12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                                creditCardEntryViewModel12 = null;
                            }
                            IssuerNameEnum issuerNameEnum = (IssuerNameEnum) creditCardEntryViewModel12.getIssuer().getValue();
                            CreditCardEntryViewModel creditCardEntryViewModel13 = this.this$0.creditCardEntryViewModel;
                            if (creditCardEntryViewModel13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                                creditCardEntryViewModel13 = null;
                            }
                            Integer creditCardIssuer = CardHelperKt.getCreditCardIssuer(issuerNameEnum, (Boolean) creditCardEntryViewModel13.isDisneyVisa().getValue());
                            String string2 = addEditCreditCompactFragment.getString(creditCardIssuer != null ? creditCardIssuer.intValue() : R.string.payments_issuer_fallback);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(getCreditCardI…payments_issuer_fallback)");
                            AddEditCreditCompactFragment addEditCreditCompactFragment2 = this.this$0;
                            DpayAlertDialog dpayAlertDialog = new DpayAlertDialog(fragmentActivityRequireActivity);
                            AddEditCreditCompactFragment addEditCreditCompactFragment3 = this.this$0;
                            CardValidator cardValidator2 = CardValidator.INSTANCE;
                            Object obj2 = cardValidator2.getContentCopyData().getCREDIT_CARD().get("storedCardTerms");
                            String str = obj2 instanceof String ? (String) obj2 : null;
                            if (str == null) {
                                str = "";
                            }
                            String strReplaceFirst = StringsKt.replaceFirst(str, "{{arg}}", string2, true);
                            CreditCardEntryViewModel creditCardEntryViewModel14 = addEditCreditCompactFragment3.creditCardEntryViewModel;
                            if (creditCardEntryViewModel14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                                creditCardEntryViewModel14 = null;
                            }
                            String value = (String) creditCardEntryViewModel14.getEncryptedCardNumber().getValue();
                            if (value != null) {
                                Intrinsics.checkNotNullExpressionValue(value, "value");
                                strTakeLast = StringsKt.takeLast(value, 4);
                                if (strTakeLast == null) {
                                    strTakeLast = "";
                                }
                            } else {
                                strTakeLast = "";
                            }
                            String strReplaceFirst2 = StringsKt.replaceFirst(strReplaceFirst, "{{arg}}", strTakeLast, true);
                            Object obj3 = cardValidator2.getContentCopyData().getCREDIT_CARD().get("storedCardTermsHeader");
                            String str2 = obj3 instanceof String ? (String) obj3 : null;
                            if (str2 == null) {
                                str2 = "";
                            }
                            dpayAlertDialog.setTitle(str2);
                            dpayAlertDialog.setMessage(strReplaceFirst2);
                            dpayAlertDialog.setCancelBtn("");
                            String string3 = fragmentActivityRequireActivity.getString(R.string.payment_delete_alert_ok_btn);
                            Intrinsics.checkNotNullExpressionValue(string3, "nonNullActivity.getStrin…ment_delete_alert_ok_btn)");
                            dpayAlertDialog.setPositiveBtn(string3);
                            dpayAlertDialog.onClickPositiveBtn(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$populateData$5$1$1$1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }
                            });
                            dpayAlertDialog.createAlertDialog(false);
                            dpayAlertDialog.show();
                            addEditCreditCompactFragment2.navigationWarning = dpayAlertDialog;
                            return;
                        }
                    }
                    ((TextView) view.findViewById(R.id.storedCardTandcError)).setVisibility(0);
                }
            }, false, 4, null);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.creditSaveCardToProfileHint);
        CreditCardEntryViewModel creditCardEntryViewModel10 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel10 = null;
        }
        String str = "";
        if (creditCardEntryViewModel10.getEditMode()) {
            saveToProfileSubLabel = "";
        } else {
            saveToProfileSubLabel = cardValidator.getSaveToProfileSubLabel();
            if (saveToProfileSubLabel == null) {
                saveToProfileSubLabel = getString(R.string.payment_save_card_info);
                Intrinsics.checkNotNullExpressionValue(saveToProfileSubLabel, "getString(R.string.payment_save_card_info)");
            }
        }
        textView2.setText(saveToProfileSubLabel);
        TextView textView3 = (TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer);
        CreditCardEntryViewModel creditCardEntryViewModel11 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel11 = null;
        }
        if (!creditCardEntryViewModel11.getEditMode() && (saveToProfileDisclaimer = cardValidator.getSaveToProfileDisclaimer()) != null) {
            str = saveToProfileDisclaimer;
        }
        textView3.setText(str);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.creditSaveCardToProfile);
        CreditCardEntryViewModel creditCardEntryViewModel12 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel12 = null;
        }
        checkBox.setChecked(creditCardEntryViewModel12.isSaveToProfile());
        ((CheckBox) view.findViewById(R.id.creditSaveCardToProfile)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda14
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.populateData$lambda$34(this.f$0, compoundButton, z);
            }
        });
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (CardHelperKt.cannotAddCCToWallet(paymentViewModel) && cardValidator.getFinancialSettingsHelper().getShowWallet()) {
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.creditCardSaveToProfileLayout);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "view.creditCardSaveToProfileLayout");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout2, false, false, 2, (Object) null);
            ((TextView) view.findViewById(R.id.walletLimitPrompt)).setVisibility(0);
            ((TextView) view.findViewById(R.id.creditSaveCardToProfileDisclaimer)).setVisibility(8);
        } else {
            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.creditCardSaveToProfileLayout);
            Intrinsics.checkNotNullExpressionValue(linearLayout3, "view.creditCardSaveToProfileLayout");
            DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout3, true, false, 2, (Object) null);
            ((TextView) view.findViewById(R.id.walletLimitPrompt)).setVisibility(8);
        }
        EditText editText = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.cardHolderNameField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "view.cardHolderNameField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.populateData.7
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String cardHolderName2) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(cardHolderName2, "cardHolderName");
                CreditCardEntryViewModel creditCardEntryViewModel13 = AddEditCreditCompactFragment.this.creditCardEntryViewModel;
                if (creditCardEntryViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel13 = null;
                }
                creditCardEntryViewModel13.updateCardHolderName(cardHolderName2);
            }
        });
        EditText editText2 = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditSecurityCodeField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText2, "view.creditSecurityCodeField.editText");
        EditTextExtensionsKt.afterTextChanged(editText2, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.populateData.8
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String securityCode2) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(securityCode2, "securityCode");
                CreditCardEntryViewModel creditCardEntryViewModel13 = AddEditCreditCompactFragment.this.creditCardEntryViewModel;
                if (creditCardEntryViewModel13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel13 = null;
                }
                creditCardEntryViewModel13.updateSecurityCode(securityCode2);
            }
        });
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                return AddEditCreditCompactFragment.populateData$lambda$35(this.f$0, view2, i3, keyEvent);
            }
        });
        EditText editText3 = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText3, "view.creditCardNumberField.editText");
        EditTextExtensionsKt.afterTextChanged(editText3, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.populateData.10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String pan) {
                Intrinsics.checkNotNullParameter(pan, "pan");
                AddEditCreditCompactFragment.this.ccCardTextWatcher(pan);
            }
        });
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                return AddEditCreditCompactFragment.populateData$lambda$36(this.f$0, view2, i3, keyEvent);
            }
        });
        EditText editText4 = ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText4, "view.expDateField.editText");
        EditTextExtensionsKt.afterTextChanged(editText4, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment.populateData.12
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) throws UninitializedPropertyAccessException {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) throws UninitializedPropertyAccessException {
                Intrinsics.checkNotNullParameter(it, "it");
                AddEditCreditCompactFragment.this.exprTextWatcher(it);
                String text = ((ShopDisneyFloatLabelTextField) AddEditCreditCompactFragment.this._$_findCachedViewById(R.id.expDateField)).getText();
                Intrinsics.checkNotNullExpressionValue(text, "expDateField.text");
                List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
                CreditCardEntryViewModel creditCardEntryViewModel13 = null;
                if (listSplit$default.size() > 1) {
                    CreditCardEntryViewModel creditCardEntryViewModel14 = AddEditCreditCompactFragment.this.creditCardEntryViewModel;
                    if (creditCardEntryViewModel14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                        creditCardEntryViewModel14 = null;
                    }
                    creditCardEntryViewModel14.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
                    AddEditCreditCompactFragment.this.checkYearAndMonthValidity();
                } else {
                    CreditCardEntryViewModel creditCardEntryViewModel15 = AddEditCreditCompactFragment.this.creditCardEntryViewModel;
                    if (creditCardEntryViewModel15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                        creditCardEntryViewModel15 = null;
                    }
                    creditCardEntryViewModel15.updateExpDate((String) listSplit$default.get(0), "", true);
                }
                CreditCardEntryViewModel creditCardEntryViewModel16 = AddEditCreditCompactFragment.this.creditCardEntryViewModel;
                if (creditCardEntryViewModel16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                } else {
                    creditCardEntryViewModel13 = creditCardEntryViewModel16;
                }
                creditCardEntryViewModel13.checkFormValidity$dpay_ui_release();
            }
        });
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda17
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) throws UninitializedPropertyAccessException {
                AddEditCreditCompactFragment.populateData$lambda$37(this.f$0, view2, z);
            }
        });
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda18
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView4, int i3, KeyEvent keyEvent) {
                return AddEditCreditCompactFragment.populateData$lambda$38(this.f$0, textView4, i3, keyEvent);
            }
        });
        ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment$$ExternalSyntheticLambda19
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView4, int i3, KeyEvent keyEvent) {
                return AddEditCreditCompactFragment.populateData$lambda$39(this.f$0, textView4, i3, keyEvent);
            }
        });
        CreditCardEntryViewModel creditCardEntryViewModel13 = this.creditCardEntryViewModel;
        if (creditCardEntryViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
        } else {
            creditCardEntryViewModel2 = creditCardEntryViewModel13;
        }
        String expirationDate = creditCardEntryViewModel2.getExpirationDate();
        if (expirationDate != null) {
            ((ShopDisneyFloatLabelTextField) view.findViewById(R.id.expDateField)).setText(cardValidator.addSlashToFourDigitDate(expirationDate));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateData$lambda$31(AddEditCreditCompactFragment this$0, Address it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.updateAddressFields(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void populateData$lambda$32(View view, AddEditCreditCompactFragment this$0, View view2, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z) {
            String text = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.creditCardNumberField)).getText();
            Intrinsics.checkNotNullExpressionValue(text, "view.creditCardNumberField.text");
            String strReplace = new Regex("\\s").replace(text, "");
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            CreditCardEntryViewModel.getTokenizedCard$default(creditCardEntryViewModel, strReplace, null, null, 6, null);
            return;
        }
        KeyboardUtil.showKeyboard(((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.creditCardNumberField)).getEditText());
        ((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.creditCardNumberField)).clear();
        ((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField)).clear();
        ShopDisneyContentAwareTextField creditSecurityCodeField = (ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField);
        Intrinsics.checkNotNullExpressionValue(creditSecurityCodeField, "creditSecurityCodeField");
        this$0.clearFloatingLabel(creditSecurityCodeField);
        ((ImageView) view.findViewById(R.id.cardIssuerImage)).setVisibility(8);
        ((ImageView) view.findViewById(R.id.scanCardImage)).setVisibility(this$0.cameraVisibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void populateData$lambda$34(AddEditCreditCompactFragment this$0, CompoundButton compoundButton, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.doSaveToProfile(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$35(AddEditCreditCompactFragment this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.keyDel = i == 67;
        this$0.removingSpace = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$36(AddEditCreditCompactFragment this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dateKeyDel = i == 67;
        this$0.removingSlash = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void populateData$lambda$37(AddEditCreditCompactFragment this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z) {
            String text = ((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).getText();
            Intrinsics.checkNotNullExpressionValue(text, "expDateField.text");
            List listSplit$default = StringsKt.split$default(text, new String[]{"/"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 1) {
                CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                    creditCardEntryViewModel = null;
                }
                creditCardEntryViewModel.updateExpDate((String) listSplit$default.get(0), (String) listSplit$default.get(1), true);
                if (((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).isValid()) {
                    return;
                }
                ((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).setHelperText(this$0.getString(R.string.payment_exp_date_error));
                ((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).showNotValid(true);
                return;
            }
            ((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).setHelperText(this$0.getString(R.string.payment_exp_date_error));
            ((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).showNotValid(true);
            return;
        }
        ShopDisneyFloatLabelTextField expDateField = (ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField);
        Intrinsics.checkNotNullExpressionValue(expDateField, "expDateField");
        this$0.clearFloatingLabel(expDateField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$38(AddEditCreditCompactFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 5) {
            return false;
        }
        ((ShopDisneyFloatLabelTextField) this$0._$_findCachedViewById(R.id.expDateField)).getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateData$lambda$39(AddEditCreditCompactFragment this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 5) {
            return false;
        }
        ((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.creditSecurityCodeField)).getEditText().requestFocus();
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws UninitializedPropertyAccessException {
        String str;
        String string;
        Session session;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        PaymentViewModel paymentViewModel = null;
        if (requestCode != 303) {
            if (requestCode == 300) {
                if (data != null && data.hasExtra("io.card.payment.scanResult")) {
                    CreditCard parcelableExtra = data.getParcelableExtra("io.card.payment.scanResult");
                    StringBuilder sb = new StringBuilder();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str2 = String.format("%02d", Arrays.copyOf(new Object[]{parcelableExtra != null ? Integer.valueOf(parcelableExtra.expiryMonth) : ""}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                    sb.append(str2);
                    sb.append((parcelableExtra == null || (string = Integer.valueOf(parcelableExtra.expiryYear).toString()) == null) ? null : StringsKt.takeLast(string, 2));
                    String string2 = sb.toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    CardDetails.CardDetailsBuilder cardDetailsBuilder = new CardDetails.CardDetailsBuilder();
                    String str3 = parcelableExtra != null ? parcelableExtra.cardholderName : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    CardDetails.CardDetailsBuilder exprDate = cardDetailsBuilder.setCardholderName(str3).setExprDate(string2);
                    String str4 = parcelableExtra != null ? parcelableExtra.cvv : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    CardDetails.CardDetailsBuilder obtainedFromCamera = exprDate.setSecurityCode(str4).setType(CardTypeEnum.CREDIT_CARD).setObtainedFromCamera(true);
                    PaymentViewModel paymentViewModel2 = this.paymentViewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        paymentViewModel2 = null;
                    }
                    Session session2 = (Session) paymentViewModel2.getSession().getValue();
                    if (session2 != null) {
                        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
                        if (creditCardEntryViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                            creditCardEntryViewModel = null;
                        }
                        session2.getUser();
                        Intrinsics.checkNotNullExpressionValue(null, "it.user");
                        session2.getContent();
                        Intrinsics.checkNotNullExpressionValue(null, "it.content");
                        String str5 = parcelableExtra != null ? parcelableExtra.cardNumber : null;
                        if (str5 == null) {
                            str = "";
                        } else {
                            Intrinsics.checkNotNullExpressionValue(str5, "scanResult?.cardNumber?: \"\"");
                            str = str5;
                        }
                        CardDetails cardDetailsBuild = obtainedFromCamera.build();
                        Intrinsics.checkNotNullExpressionValue(cardDetailsBuild, "details.build()");
                        creditCardEntryViewModel.loadData(null, null, new DisplayCard(str, null, cardDetailsBuild, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 65520, null));
                        return;
                    }
                    return;
                }
                LogInstrumentation.d("cardScan", "Scan was canceled.");
                return;
            }
            return;
        }
        if (resultCode != -1 || data == null) {
            return;
        }
        BaseIntentTransferable baseIntentTransferable = this.mRecognizerBundle;
        if (baseIntentTransferable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecognizerBundle");
            baseIntentTransferable = null;
        }
        baseIntentTransferable.loadFromIntent(data);
        Entity entity = this.mRecognizer;
        if (entity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecognizer");
            entity = null;
        }
        BlinkCardRecognizer.Result result = entity.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "mRecognizer.result");
        BlinkCardRecognizer.Result result2 = result;
        if (result2.getResultState() == Recognizer.Result.State.Valid) {
            CardValidator cardValidator = CardValidator.INSTANCE;
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel3 = null;
            }
            cardValidator.sendMicroBlinkLogs(paymentViewModel3, result2);
            String originalDateString = result2.getExpiryDate().getOriginalDateString();
            Intrinsics.checkNotNullExpressionValue(originalDateString, "result.expiryDate.originalDateString");
            String strAddSlashToFourDigitDate = cardValidator.addSlashToFourDigitDate(originalDateString);
            boolean zValidateExpirationDate = cardValidator.validateExpirationDate(strAddSlashToFourDigitDate);
            String owner = result2.getOwner();
            String string3 = (owner == null || owner.length() == 0) ? ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.cardHolderNameField)).getEditText().getText().toString() : result2.getOwner();
            Intrinsics.checkNotNullExpressionValue(string3, "if (!result.owner.isNull…ditText.text.toString() }");
            CardDetails.CardDetailsBuilder obtainedFromCamera2 = new CardDetails.CardDetailsBuilder().setCardholderName(string3).setExprDate(zValidateExpirationDate ? strAddSlashToFourDigitDate : "").setSecurityCode(result2.getCvv()).setType(CardTypeEnum.CREDIT_CARD).setObtainedFromCamera(true);
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel4 = null;
            }
            MutableLiveData<Session> session3 = paymentViewModel4.getSession();
            if (session3 == null || (session = (Session) session3.getValue()) == null) {
                return;
            }
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel2 = null;
            }
            session.getUser();
            Intrinsics.checkNotNullExpressionValue(null, "it.user");
            session.getContent();
            Intrinsics.checkNotNullExpressionValue(null, "it.content");
            String cardNumber = result2.getCardNumber();
            Intrinsics.checkNotNullExpressionValue(cardNumber, "result.cardNumber");
            String strReplace$default = StringsKt.replace$default(cardNumber, " ", "", false, 4, (Object) null);
            CardDetails cardDetailsBuild2 = obtainedFromCamera2.build();
            Intrinsics.checkNotNullExpressionValue(cardDetailsBuild2, "details.build()");
            creditCardEntryViewModel2.loadData(null, null, new DisplayCard(strReplace$default, null, cardDetailsBuild2, false, false, false, null, null, 0.0d, 0.0d, 0L, null, false, false, false, false, 65520, null));
            View v = getView();
            if (v != null) {
                Intrinsics.checkNotNullExpressionValue(v, "v");
                populateData(v);
                return;
            }
            return;
        }
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
        } else {
            paymentViewModel = paymentViewModel5;
        }
        CardValidator.INSTANCE.sendMicroBlinkErrorLogs(paymentViewModel, result2.getResultState().name());
        LogInstrumentation.e("microBlink-result", "Invalid Results: " + result2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void removeCreditCard() throws UninitializedPropertyAccessException {
        CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener = null;
        CreditCardEntryViewModel creditCardEntryViewModel2 = null;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            creditCardEntryViewModel = null;
        }
        if (creditCardEntryViewModel.getIsUserLoggedIn()) {
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            CreditCardEntryViewModel creditCardEntryViewModel3 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel2 = creditCardEntryViewModel3;
            }
            String cardToken = creditCardEntryViewModel2.getPaymentCard().getCardToken();
            Intrinsics.checkNotNullExpressionValue(cardToken, "creditCardEntryViewModel…etPaymentCard().cardToken");
            paymentViewModel.processRemoveWalletCard(cardToken);
            return;
        }
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.removeCreditCards();
        OnPaymentAddEditCreditNavigationListener onPaymentAddEditCreditNavigationListener2 = this.onPaymentAddEditCreditNavigationListener;
        if (onPaymentAddEditCreditNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditCreditNavigationListener");
        } else {
            onPaymentAddEditCreditNavigationListener = onPaymentAddEditCreditNavigationListener2;
        }
        onPaymentAddEditCreditNavigationListener.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void checkYearAndMonthValidity() throws UninitializedPropertyAccessException {
        if (((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).isValid()) {
            CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            if (!creditCardEntryViewModel.checkExpirationDate()) {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).setErrorMessage(getString(R.string.payment_exp_date_error));
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).showNotValid(true);
                return;
            }
        }
        if (((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).validate()) {
            String text = ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getText();
            Intrinsics.checkNotNullExpressionValue(text, "expDateField.text");
            if (StringsKt.isBlank(text)) {
                return;
            }
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).setErrorMessage(getString(R.string.payment_four_digit_year_error));
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).displayValidationStatus();
        }
    }

    private final void clearFloatingLabel(ShopDisneyFloatLabelTextField input) {
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
        input.setHelperText(null);
    }

    private final void updateAddressFields(Address address) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.billingButtonLineOne);
        if (textView != null) {
            textView.setText(address.getAddressLine1());
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.billingButtonLineTwo);
        if (textView2 != null) {
            textView2.setText(address.getCity() + ", " + address.getStateProvince() + ' ' + address.getPostalCode());
        }
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.addBillingAddressLayout);
        if (linearLayout == null) {
            return;
        }
        int i = R.string.payment_billing_address_content;
        String addressLine1 = address.getAddressLine1();
        linearLayout.setContentDescription(getString(i, new Object[]{addressLine1 != null ? new Regex("[0-9](?!$)").replace(addressLine1, "$0 ") : null, address.getCity() + ", " + address.getStateProvince() + ' ' + address.getPostalCode()}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ccCardTextWatcher(String pan) {
        if (!this.keyDel) {
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + ' ';
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setText(str);
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setSelection(str.length());
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = pan.substring(0, pan.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append(' ');
                String strSubstring2 = pan.substring(pan.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                String string = sb.toString();
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setText(string);
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setSelection(string.length());
                return;
            }
            if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                return;
            }
            String strAddSpacesToNumber = CardValidator.INSTANCE.addSpacesToNumber(pan);
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setText(strAddSpacesToNumber);
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setSelection(strAddSpacesToNumber.length());
            return;
        }
        if (this.removingSpace) {
            return;
        }
        if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
            String strSubstring3 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setText(strSubstring3);
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.creditCardNumberField)).getEditText().setSelection(strSubstring3.length());
        }
        this.removingSpace = true;
        this.keyDel = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exprTextWatcher(String date) {
        if (!this.dateKeyDel && !this.removingSlash) {
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 2) {
                String str = date + '/';
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(str);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(str.length());
                return;
            }
            if (!StringsKt.endsWith$default(date, "/", false, 2, (Object) null) && date.length() == 3 && !StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = date.substring(0, date.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('/');
                String strSubstring2 = date.substring(date.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                String string = sb.toString();
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(string);
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(string.length());
                return;
            }
            if (date.length() != 6 || StringsKt.contains$default(date, "/", false, 2, (Object) null)) {
                return;
            }
            String strAddSlashToDate = CardValidator.INSTANCE.addSlashToDate(date);
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(strAddSlashToDate);
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(strAddSlashToDate.length());
            return;
        }
        if (this.removingSlash) {
            return;
        }
        if (StringsKt.endsWith$default(date, "/", false, 2, (Object) null)) {
            String strSubstring3 = date.substring(0, date.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setText(strSubstring3);
            try {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(strSubstring3.length());
            } catch (IndexOutOfBoundsException unused) {
                ((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().setSelection(((ShopDisneyFloatLabelTextField) _$_findCachedViewById(R.id.expDateField)).getEditText().getText().length());
            }
        }
        this.removingSlash = true;
        this.dateKeyDel = false;
    }
}
