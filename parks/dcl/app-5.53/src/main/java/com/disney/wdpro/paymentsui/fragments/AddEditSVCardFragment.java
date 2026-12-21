package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.DpayButtonExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueSummaryView;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddEditSVCardFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\b\u0004*\u0001j\b&\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J+\u0010*\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b,\u0010-J-\u00101\u001a\u00020\f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130.2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u000fH\u0004¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u0015H\u0004¢\u0006\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010OR\"\u0010Q\u001a\u00020P8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010O\u001a\u0004\bW\u0010X\"\u0004\bY\u0010\u001fR.\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Z8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010aR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010bR$\u0010c\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010OR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "", "displaySecCode", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "displayCardType", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsServiceClass", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Ljava/lang/Class;)V", "analyticsService", "", "startAnalyticsService", "(Ljava/lang/Class;)V", "", "pan", "svCardTextWatcher", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "Landroid/view/View;", "view", "switchToDisplayMode", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Landroid/view/View;)V", "showWarningForDelete", "()V", "resetViewAfterDelete", "(Landroid/view/View;)V", "displaySVSecCode", "setdisplaySVSecCode", "(Ljava/lang/Boolean;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "cards", "imageSrc", "loadStoredValueData", "(Ljava/util/List;Landroid/view/View;Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionContentAwareTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionContentAwareTextField;Landroid/view/View;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "getPayViewModel", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "setPayViewModel", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "keyDel", "Z", "removingSpace", "Ljava/lang/Boolean;", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "getDeleteWarning", "()Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "setDeleteWarning", "(Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;)V", "getDisplaySecCode", "()Ljava/lang/Boolean;", "setDisplaySecCode", "", "analyticsContextMap", "Ljava/util/Map;", "getAnalyticsContextMap", "()Ljava/util/Map;", "setAnalyticsContextMap", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "Ljava/lang/Class;", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "getAService$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "setAService$dpay_ui_release", "(Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "mBound", "com/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment$dpayAnalyticsConnection$1;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AddEditSVCardFragment extends BaseFragment {
    public Map<Integer, View> _$_findViewCache;
    private DpayAnalyticsService aService;
    private Map<String, String> analyticsContextMap;
    private Class<DpayAnalyticsService> analyticsService;
    protected DpayAlertDialog deleteWarning;
    private CardTypeEnum displayCardType;
    private Boolean displaySVSecCode;
    private Boolean displaySecCode;
    private final AddEditSVCardFragment$dpayAnalyticsConnection$1 dpayAnalyticsConnection;
    private boolean keyDel;
    private Boolean mBound;
    protected PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private boolean removingSpace;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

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

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$dpayAnalyticsConnection$1] */
    public AddEditSVCardFragment(Boolean bool, CardTypeEnum displayCardType, Class<DpayAnalyticsService> cls) {
        Intrinsics.checkNotNullParameter(displayCardType, "displayCardType");
        this._$_findViewCache = new LinkedHashMap();
        Boolean bool2 = Boolean.FALSE;
        this.displaySVSecCode = bool2;
        this.displaySecCode = bool;
        this.analyticsContextMap = new LinkedHashMap();
        this.displayCardType = displayCardType;
        this.analyticsService = cls;
        this.mBound = bool2;
        this.dpayAnalyticsConnection = new ServiceConnection() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$dpayAnalyticsConnection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName className, IBinder service) {
                Intrinsics.checkNotNullParameter(className, "className");
                Intrinsics.checkNotNullParameter(service, "service");
                this.this$0.setAService$dpay_ui_release(((DpayAnalyticsService.DpayAnalyticsBinder) service).getThis$0());
                this.this$0.mBound = Boolean.TRUE;
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName arg0) {
                Intrinsics.checkNotNullParameter(arg0, "arg0");
                this.this$0.mBound = Boolean.FALSE;
            }
        };
    }

    protected final PaymentViewModel getPayViewModel() {
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel != null) {
            return paymentViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        return null;
    }

    protected final void setPayViewModel(PaymentViewModel paymentViewModel) {
        Intrinsics.checkNotNullParameter(paymentViewModel, "<set-?>");
        this.payViewModel = paymentViewModel;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final DpayAlertDialog getDeleteWarning() throws UninitializedPropertyAccessException {
        DpayAlertDialog dpayAlertDialog = this.deleteWarning;
        if (dpayAlertDialog != null) {
            return dpayAlertDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deleteWarning");
        return null;
    }

    protected final void setDeleteWarning(DpayAlertDialog dpayAlertDialog) {
        Intrinsics.checkNotNullParameter(dpayAlertDialog, "<set-?>");
        this.deleteWarning = dpayAlertDialog;
    }

    protected final Boolean getDisplaySecCode() {
        return this.displaySecCode;
    }

    protected final Map<String, String> getAnalyticsContextMap() {
        return this.analyticsContextMap;
    }

    /* JADX INFO: renamed from: getAService$dpay_ui_release, reason: from getter */
    public final DpayAnalyticsService getAService() {
        return this.aService;
    }

    public final void setAService$dpay_ui_release(DpayAnalyticsService dpayAnalyticsService) {
        this.aService = dpayAnalyticsService;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        setPayViewModel((PaymentViewModel) ViewModelProviders.of(this, getPayViewModelFactory()).get(PaymentViewModel.class));
        Class<DpayAnalyticsService> cls = this.analyticsService;
        if (cls != null) {
            startAnalyticsService(cls);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View view = inflater.inflate(R.layout.fragment_add_edit_sv_card, container, false);
        setdisplaySVSecCode(this.displaySecCode);
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).addFilter(new InputFilter.LengthFilter(19));
        Boolean bool = this.displaySVSecCode;
        if (bool != null && !bool.booleanValue()) {
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setVisibility(8);
        }
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                AddEditSVCardFragment.onCreateView$lambda$2(view);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                AddEditSVCardFragment.onCreateView$lambda$3(view);
            }
        });
        EditText editText = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText();
        editText.setTypeface(Typeface.DEFAULT);
        editText.setTransformationMethod(new PasswordTransformationMethod());
        editText.setInputType(2);
        if (this.displayCardType == CardTypeEnum.GIFT_CARD) {
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(8)});
            ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setLabel(editText.getResources().getString(R.string.payment_ean_label));
            TextView textView = (TextView) view.findViewById(R.id.storedValueSecCodeErrorLabel);
            String eanErrorMessage = ContentCopyHelperKt.getEanErrorMessage(CardValidator.INSTANCE.getContentCopyData());
            if (eanErrorMessage == null) {
                eanErrorMessage = getString(R.string.payment_card_ean_error);
            }
            textView.setText(eanErrorMessage);
        } else {
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(View view) {
        ((TextView) view.findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(View view) {
        if (((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getVisibility() == 0) {
            ((TextView) view.findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(0);
        }
    }

    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddEditSVCardFragment.onViewCreated$lambda$5(view, textView, i, keyEvent);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$$ExternalSyntheticLambda3
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddEditSVCardFragment.onViewCreated$lambda$6(view, textView, i, keyEvent);
            }
        });
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return AddEditSVCardFragment.onViewCreated$lambda$7(this.f$0, view2, i, keyEvent);
            }
        });
        EditText editText = ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "view.svCardNumberField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment.onViewCreated.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String pan) {
                Intrinsics.checkNotNullParameter(pan, "pan");
                AddEditSVCardFragment.this.svCardTextWatcher(pan);
            }
        });
        DpayHyperionContentAwareTextField svSecurityCodeField = (DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svSecurityCodeField);
        Intrinsics.checkNotNullExpressionValue(svSecurityCodeField, "svSecurityCodeField");
        clearFloatingLabel(svSecurityCodeField, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$5(View view, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "$view");
        if (i != 5 && i != 6) {
            return false;
        }
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$6(View view, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "$view");
        if (i != 5 && i != 6) {
            return false;
        }
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$7(AddEditSVCardFragment this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.keyDel = i == 67;
        this$0.removingSpace = false;
        return false;
    }

    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        requireActivity().bindService(new Intent(requireContext(), analyticsService), this.dpayAnalyticsConnection, 1);
    }

    protected final void loadStoredValueData(List<DisplayCard> cards, View view, String imageSrc) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        ((LinearLayout) view.findViewById(R.id.svCardDisplayLayout)).removeAllViews();
        if (cards.isEmpty()) {
            resetViewAfterDelete(view);
            return;
        }
        DisplayCard displayCard = null;
        boolean z = false;
        displayCard = null;
        for (DisplayCard displayCard2 : cards) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            StoredValueSummaryView storedValueSummaryView = new StoredValueSummaryView(contextRequireContext, null);
            storedValueSummaryView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            storedValueSummaryView.updateView(displayCard2, imageSrc, false);
            ((LinearLayout) view.findViewById(R.id.svCardDisplayLayout)).addView(storedValueSummaryView);
            ((ImageButton) storedValueSummaryView._$_findCachedViewById(R.id.cardSummaryDeleteButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment$$ExternalSyntheticLambda5
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    AddEditSVCardFragment.loadStoredValueData$lambda$10$lambda$9(this.f$0, view2);
                }
            });
            z = true;
        }
        if (!z) {
            resetViewAfterDelete(view);
            return;
        }
        if (displayCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstInList");
        } else {
            displayCard = displayCard2;
        }
        switchToDisplayMode(displayCard, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadStoredValueData$lambda$10$lambda$9(AddEditSVCardFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showWarningForDelete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void svCardTextWatcher(String pan) {
        if (!this.keyDel) {
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + ' ';
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(str);
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(str.length());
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
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(string);
                ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(string.length());
                return;
            }
            if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                return;
            }
            String strAddSpacesToNumber = CardValidator.INSTANCE.addSpacesToNumber(pan);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(strAddSpacesToNumber);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(strAddSpacesToNumber.length());
            return;
        }
        if (this.removingSpace) {
            return;
        }
        if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
            String strSubstring3 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(strSubstring3);
            ((DpayHyperionContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(strSubstring3.length());
        }
        this.removingSpace = true;
        this.keyDel = false;
    }

    private final void switchToDisplayMode(DisplayCard card, View view) {
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField);
        if (dpayHyperionContentAwareTextField != null) {
            dpayHyperionContentAwareTextField.setVisibility(8);
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField2 = (DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField);
        if (dpayHyperionContentAwareTextField2 != null) {
            dpayHyperionContentAwareTextField2.setVisibility(8);
        }
        ((TextView) view.findViewById(R.id.storedValueInputErrorLabel)).setVisibility(8);
        ((TextView) view.findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(8);
        ((RelativeLayout) view.findViewById(R.id.svCardInputLayout)).setVisibility(8);
        ((Button) view.findViewById(R.id.scanStoredValueCardButton)).setVisibility(8);
        if (card.getIssuer() == IssuerNameEnum.GC) {
            TextView textView = (TextView) view.findViewById(R.id.rewardsCardTokenLabel);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.giftCardTokenLabel);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = (TextView) view.findViewById(R.id.svCardPostUsage);
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(0);
            return;
        }
        TextView textView4 = (TextView) view.findViewById(R.id.rewardsCardTokenLabel);
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        TextView textView5 = (TextView) view.findViewById(R.id.giftCardTokenLabel);
        if (textView5 == null) {
            return;
        }
        textView5.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void showWarningForDelete() throws UninitializedPropertyAccessException {
        getDeleteWarning().show();
    }

    protected final void clearFloatingLabel(DpayHyperionContentAwareTextField input, View view) {
        String string;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
        input.hideLabel();
        ((TextView) view.findViewById(R.id.storedValueInputErrorLabel)).setText(getString(R.string.payment_card_num_error));
        TextView textView = (TextView) view.findViewById(R.id.storedValueSecCodeErrorLabel);
        if (this.displayCardType == CardTypeEnum.REWARDS_CARD) {
            string = getString(R.string.payment_card_sec_error);
        } else {
            String eanErrorMessage = ContentCopyHelperKt.getEanErrorMessage(CardValidator.INSTANCE.getContentCopyData());
            if (eanErrorMessage == null) {
                string = getString(R.string.payment_card_ean_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_card_ean_error)");
            } else {
                string = eanErrorMessage;
            }
        }
        textView.setText(string);
        ((TextView) view.findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(8);
        ((TextView) view.findViewById(R.id.storedValueInputErrorLabel)).setVisibility(4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void resetViewAfterDelete(View view) throws NoWhenBranchMatchedException {
        Button button = (Button) _$_findCachedViewById(R.id.svSavePaymentCard);
        int i = 0;
        if (button != null) {
            DpayButtonExtensionsKt.setEnablePaymentButton(button, false);
        }
        ((TextView) view.findViewById(R.id.svCardPostUsage)).setVisibility(8);
        ((DpayHyperionContentAwareTextField) view.findViewById(R.id.svCardNumberField)).setVisibility(0);
        ((TextView) view.findViewById(R.id.storedValueInputErrorLabel)).setVisibility(0);
        ((TextView) view.findViewById(R.id.storedValueSecCodeErrorLabel)).setVisibility(8);
        ((RelativeLayout) view.findViewById(R.id.svCardInputLayout)).setVisibility(0);
        if (CardValidator.INSTANCE.getFinancialSettingsHelper().getShouldScanGiftCards()) {
            ((Button) view.findViewById(R.id.scanStoredValueCardButton)).setVisibility(0);
        }
        Boolean bool = this.displaySVSecCode;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = (DpayHyperionContentAwareTextField) view.findViewById(R.id.svSecurityCodeField);
            if (this.displaySVSecCode != null && !zBooleanValue) {
                i = 8;
            }
            dpayHyperionContentAwareTextField.setVisibility(i);
        }
    }

    private final void setdisplaySVSecCode(Boolean displaySVSecCode) {
        this.displaySVSecCode = displaySVSecCode;
    }
}
