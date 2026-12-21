package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PaymentOneClickFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 <2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\u0016\u00108\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\"\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "notifyOneClickPaymentEvent", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "cards", "Landroid/view/View;", "view", "loadCreditCardData", "(Ljava/util/List;Landroid/view/View;)V", "Lcom/disney/wdpro/payments/models/Session;", "session", "loadClientConfig", "(Lcom/disney/wdpro/payments/models/Session;Landroid/view/View;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "onPaymentOneClickListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "", "canModifyPrice", "Z", "wasCreditDeclined", "isNestedFlow", "", "analyticsContextMap", "Ljava/util/Map;", "Companion", "OnPaymentOneClickListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PaymentOneClickFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean canModifyPrice;
    private boolean isNestedFlow;
    private OnPaymentOneClickListener onPaymentOneClickListener;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    private boolean wasCreditDeclined;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    /* JADX INFO: compiled from: PaymentOneClickFragment.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "", "", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "", "onReadyToProcess", "(ZLjava/util/List;)V", "onCanModifyAmount", "(Z)V", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onOneClickPaymentEvent", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentOneClickListener {
        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry);

        void onOneClickPaymentEvent(DisplayCard card);

        void onReadyToProcess(boolean ready, List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, Throwable error);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);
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
    public final PaymentViewModelFactory getViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        this.viewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.setDisplayExpiredCard(true);
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel3;
            }
            String string = arguments.getString("token");
            String str = string == null ? "" : string;
            Intrinsics.checkNotNullExpressionValue(str, "args.getString(SESSION_TOKEN) ?: \"\"");
            String string2 = arguments.getString("clientId");
            String str2 = string2 == null ? "" : string2;
            Intrinsics.checkNotNullExpressionValue(str2, "args.getString(CLIENT_ID) ?: \"\"");
            String string3 = arguments.getString("authToken");
            String str3 = string3 == null ? "" : string3;
            Intrinsics.checkNotNullExpressionValue(str3, "args.getString(AUTH_TOKEN) ?: \"\"");
            String string4 = arguments.getString("hmacToken");
            String str4 = string4 == null ? "" : string4;
            Intrinsics.checkNotNullExpressionValue(str4, "args.getString(HMAC_TOKEN) ?: \"\"");
            String string5 = arguments.getString("hmacVersion");
            if (string5 == null) {
                string5 = "1";
            }
            String str5 = string5;
            Intrinsics.checkNotNullExpressionValue(str5, "args.getString(HMAC_VERSION) ?: \"1\"");
            paymentViewModel.loadSession(str, str2, str3, str4, str5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        PaymentViewModel paymentViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("displayStlye") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (PaymentDisplayType) serializable;
        final View viewInflate = inflater.inflate(R.layout.fragment_payment_one_click, container, false);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.isNestedFlow = arguments2.getBoolean("displayAsNested");
            boolean z = arguments2.getBoolean("useLoader");
            if (z) {
                viewInflate.findViewById(R.id.loadingCardSpinner).setVisibility(0);
            } else if (!z) {
                viewInflate.findViewById(R.id.loadingCardSpinner).setVisibility(4);
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getProcessedCards().observe(getViewLifecycleOwner(), new EventObserver(new Function1<ProcessedCards, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment.onCreateView.3
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ProcessedCards processedCards) throws UninitializedPropertyAccessException {
                invoke2(processedCards);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            /* JADX WARN: Code duplicated, block: B:24:0x006d  */
            /* JADX WARN: Code duplicated, block: B:26:0x0073  */
            /* JADX WARN: Code duplicated, block: B:61:0x010b  */
            /* JADX WARN: Code duplicated, block: B:65:0x011d  */
            /* JADX WARN: Code duplicated, block: B:67:0x012c  */
            /* JADX WARN: Code duplicated, block: B:71:0x0142  */
            /* JADX WARN: Code duplicated, block: B:73:0x0148  */
            /* JADX WARN: Code duplicated, block: B:74:0x014d  */
            /* JADX WARN: Code duplicated, block: B:77:0x0154  */
            /* JADX WARN: Code duplicated, block: B:80:0x0166  */
            /* JADX WARN: Code duplicated, block: B:84:0x0175  */
            /* JADX WARN: Code duplicated, block: B:87:0x017f  */
            /* JADX WARN: Code duplicated, block: B:88:0x0183  */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
            
                if (r2.isEmpty() == false) goto L28;
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2(ProcessedCards processedCards) throws UninitializedPropertyAccessException {
                Map<String, BaseCardDetails> failed;
                Error suggestedErrorMessage;
                OnPaymentOneClickListener onPaymentOneClickListener;
                String message;
                PaymentViewModel paymentViewModel3;
                PaymentViewModel paymentViewModel4;
                OnPaymentOneClickListener onPaymentOneClickListener2;
                PaymentViewModel paymentViewModel5;
                OnPaymentOneClickListener onPaymentOneClickListener3;
                Map<String, BaseCardDetails> declined;
                if (processedCards != null) {
                    PaymentOneClickFragment paymentOneClickFragment = PaymentOneClickFragment.this;
                    ((Button) paymentOneClickFragment._$_findCachedViewById(R.id.paymentOneClickBtn)).setVisibility(8);
                    Object obj = processedCards.getErrors().get("code");
                    boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, Double.valueOf(1.0d)) : false;
                    OnPaymentOneClickListener onPaymentOneClickListener4 = null;
                    if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                        OnPaymentOneClickListener onPaymentOneClickListener5 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            onPaymentOneClickListener5 = null;
                        }
                        onPaymentOneClickListener5.onCardsProcessed(true, processedCards, null, !zAreEqual);
                        Map map = paymentOneClickFragment.analyticsContextMap;
                        PaymentViewModel paymentViewModel6 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel6 = null;
                        }
                        int size = paymentViewModel6.getPayWithCards().size();
                        OnPaymentOneClickListener onPaymentOneClickListener6 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            onPaymentOneClickListener4 = onPaymentOneClickListener6;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase((Map<String, String>) map, size, onPaymentOneClickListener4);
                        return;
                    }
                    if (processedCards.getDeclined() == null) {
                        if (processedCards.getFailed() != null) {
                            Map<String, BaseCardDetails> failed2 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed2, "pCards.failed");
                        }
                        if (!zAreEqual) {
                            paymentOneClickFragment.canModifyPrice = false;
                            onPaymentOneClickListener3 = paymentOneClickFragment.onPaymentOneClickListener;
                            if (onPaymentOneClickListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                onPaymentOneClickListener3 = null;
                            }
                            onPaymentOneClickListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                            Context context = paymentOneClickFragment.getContext();
                            paymentViewModel5 = paymentOneClickFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, paymentViewModel5.getPayWithCards(), null);
                        }
                        Map map2 = paymentOneClickFragment.analyticsContextMap;
                        onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            onPaymentOneClickListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel3 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        int size2 = paymentViewModel3.getPayWithCards().size();
                        paymentViewModel4 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        String paymentErrorCode = paymentViewModel4.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map2, onPaymentOneClickListener, message, size2, paymentErrorCode != null ? paymentErrorCode : "500");
                        onPaymentOneClickListener2 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            onPaymentOneClickListener4 = onPaymentOneClickListener2;
                        }
                        onPaymentOneClickListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                        return;
                    }
                    Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                    Intrinsics.checkNotNullExpressionValue(declined2, "pCards.declined");
                    if (declined2.isEmpty()) {
                        if (processedCards.getFailed() != null) {
                            Map<String, BaseCardDetails> failed3 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed3, "pCards.failed");
                        }
                        if (!zAreEqual && processedCards.getErrors() != null) {
                            paymentOneClickFragment.canModifyPrice = false;
                            onPaymentOneClickListener3 = paymentOneClickFragment.onPaymentOneClickListener;
                            if (onPaymentOneClickListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                onPaymentOneClickListener3 = null;
                            }
                            onPaymentOneClickListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                            Context context2 = paymentOneClickFragment.getContext();
                            paymentViewModel5 = paymentOneClickFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, paymentViewModel5.getPayWithCards(), null);
                        }
                        Map map3 = paymentOneClickFragment.analyticsContextMap;
                        onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            onPaymentOneClickListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel3 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        int size3 = paymentViewModel3.getPayWithCards().size();
                        paymentViewModel4 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        String paymentErrorCode2 = paymentViewModel4.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map3, onPaymentOneClickListener, message, size3, paymentErrorCode2 != null ? paymentErrorCode2 : "500");
                        onPaymentOneClickListener2 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            onPaymentOneClickListener4 = onPaymentOneClickListener2;
                        }
                        onPaymentOneClickListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                        return;
                    }
                    Error suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                    if (suggestedErrorMessage2 == null) {
                        DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                        Context context3 = paymentOneClickFragment.getContext();
                        PaymentViewModel paymentViewModel7 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel7 = null;
                        }
                        suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, paymentViewModel7.getPayWithCards(), null);
                    }
                    Map map4 = paymentOneClickFragment.analyticsContextMap;
                    OnPaymentOneClickListener onPaymentOneClickListener7 = paymentOneClickFragment.onPaymentOneClickListener;
                    if (onPaymentOneClickListener7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        onPaymentOneClickListener7 = null;
                    }
                    String message2 = suggestedErrorMessage2 != null ? suggestedErrorMessage2.getMessage() : null;
                    PaymentViewModel paymentViewModel8 = paymentOneClickFragment.viewModel;
                    if (paymentViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel8 = null;
                    }
                    int size4 = paymentViewModel8.getPayWithCards().size();
                    PaymentViewModel paymentViewModel9 = paymentOneClickFragment.viewModel;
                    if (paymentViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel9 = null;
                    }
                    String paymentErrorCode3 = paymentViewModel9.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map4, onPaymentOneClickListener7, message2, size4, paymentErrorCode3 != null ? paymentErrorCode3 : "500");
                    OnPaymentOneClickListener onPaymentOneClickListener8 = paymentOneClickFragment.onPaymentOneClickListener;
                    if (onPaymentOneClickListener8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    } else {
                        onPaymentOneClickListener4 = onPaymentOneClickListener8;
                    }
                    onPaymentOneClickListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                }
            }
        }));
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getProcessError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentOneClickFragment.onCreateView$lambda$6(this.f$0, (Throwable) obj);
            }
        });
        CardValidator.INSTANCE.setYearLength(4);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getSession().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentOneClickFragment.onCreateView$lambda$7(this.f$0, viewInflate, (Session) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getDisplayCreditCards().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentOneClickFragment.onCreateView$lambda$8(this.f$0, viewInflate, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.getSessionError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentOneClickFragment.onCreateView$lambda$10(this.f$0, (Throwable) obj);
            }
        });
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel7 = null;
        }
        paymentViewModel7.getReadyStatus().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentOneClickFragment.onCreateView$lambda$12(this.f$0, (Boolean) obj);
            }
        });
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel8;
        }
        paymentViewModel.getDisplayCreditCards().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentOneClickFragment.onCreateView$lambda$13(this.f$0, viewInflate, (List) obj);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$6(PaymentOneClickFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            PaymentViewModel paymentViewModel = this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.setRetry(true);
            this$0.canModifyPrice = false;
            OnPaymentOneClickListener onPaymentOneClickListener = this$0.onPaymentOneClickListener;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener = null;
            }
            onPaymentOneClickListener.onCanModifyAmount(false);
            Map<String, String> map = this$0.analyticsContextMap;
            OnPaymentOneClickListener onPaymentOneClickListener2 = this$0.onPaymentOneClickListener;
            if (onPaymentOneClickListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener2 = null;
            }
            Error error = new Error();
            Context context = this$0.getContext();
            ProcessedCards processedCards = (ProcessedCards) new MutableLiveData().getValue();
            PaymentViewModel paymentViewModel2 = this$0.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            Error declinedCardError = ErrorExentionsKt.getDeclinedCardError(error, context, processedCards, paymentViewModel2.getPayWithCards(), th);
            String message = declinedCardError != null ? declinedCardError.getMessage() : null;
            PaymentViewModel paymentViewModel3 = this$0.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            int size = paymentViewModel3.getPayWithCards().size();
            PaymentViewModel paymentViewModel4 = this$0.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map, onPaymentOneClickListener2, message, size, paymentViewModel4.getErrorCodeFromBackend());
            OnPaymentOneClickListener onPaymentOneClickListener3 = this$0.onPaymentOneClickListener;
            if (onPaymentOneClickListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener3 = null;
            }
            Error error2 = new Error();
            Context context2 = this$0.getContext();
            ProcessedCards processedCards2 = (ProcessedCards) new MutableLiveData().getValue();
            PaymentViewModel paymentViewModel5 = this$0.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            onPaymentOneClickListener3.onCardsProcessed(false, null, ErrorExentionsKt.getDeclinedCardError(error2, context2, processedCards2, paymentViewModel5.getPayWithCards(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$7(PaymentOneClickFragment this$0, View view, Session session) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            Intrinsics.checkNotNullExpressionValue(session, "session");
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.loadClientConfig(session, view);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = this$0.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = this$0.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$8(PaymentOneClickFragment this$0, View view, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.loadCreditCardData(list, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$10(PaymentOneClickFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            this$0._$_findCachedViewById(R.id.loadingCardSpinner).setVisibility(8);
            OnPaymentOneClickListener onPaymentOneClickListener = this$0.onPaymentOneClickListener;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener = null;
            }
            onPaymentOneClickListener.onSessionLoaded(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = this$0.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = this$0.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$12(PaymentOneClickFragment this$0, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bool != null) {
            OnPaymentOneClickListener onPaymentOneClickListener = this$0.onPaymentOneClickListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener = null;
            }
            boolean zBooleanValue = bool.booleanValue();
            PaymentViewModel paymentViewModel2 = this$0.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            onPaymentOneClickListener.onReadyToProcess(zBooleanValue, paymentViewModel.basicCardDetails());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$13(PaymentOneClickFragment this$0, View view, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.loadCreditCardData(list, view);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnPaymentOneClickListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnPaymentOneClickListener) {
                this.onPaymentOneClickListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnPaymentOneClickListener");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void notifyOneClickPaymentEvent(DisplayCard card) throws UninitializedPropertyAccessException {
        OnPaymentOneClickListener onPaymentOneClickListener = this.onPaymentOneClickListener;
        if (onPaymentOneClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
            onPaymentOneClickListener = null;
        }
        onPaymentOneClickListener.onOneClickPaymentEvent(card);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadCreditCardData(List<DisplayCard> cards, View view) throws UninitializedPropertyAccessException {
        String cardProductName;
        PaymentViewModel paymentViewModel = null;
        if (cards != null && !cards.isEmpty()) {
            for (final DisplayCard displayCard : cards) {
                IssuerNameEnum issuer = displayCard.getIssuer();
                String cardNameFromIssuer = issuer != null ? ContentCopyHelperKt.getCardNameFromIssuer(CardValidator.INSTANCE.getContentCopyData(), issuer, displayCard.getIsDisneyVisa()) : null;
                Button button = (Button) _$_findCachedViewById(R.id.paymentOneClickBtn);
                int i = R.string.payment_purchase_with_visa;
                if (cardNameFromIssuer == null || (cardProductName = StringsKt.replace$default(cardNameFromIssuer, "<sup>®</sup>", "", false, 4, (Object) null)) == null) {
                    cardProductName = displayCard.getDetails().getCardProductName();
                }
                button.setContentDescription(getString(i, new Object[]{String.valueOf(cardProductName), String.valueOf(StringsKt.replace$default(displayCard.getDisplayNumber(), "*", "", false, 4, (Object) null))}));
                ((Button) _$_findCachedViewById(R.id.paymentOneClickBtn)).setText(getString(R.string.payment_purchase));
                ((Button) _$_findCachedViewById(R.id.paymentOneClickBtn)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment$$ExternalSyntheticLambda6
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) throws UninitializedPropertyAccessException {
                        PaymentOneClickFragment.loadCreditCardData$lambda$17$lambda$16(this.f$0, displayCard, view2);
                    }
                });
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.isReadyToPay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadCreditCardData$lambda$17$lambda$16(PaymentOneClickFragment this$0, DisplayCard card, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(card, "$card");
        this$0.notifyOneClickPaymentEvent(card);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadClientConfig(Session session, View view) throws UninitializedPropertyAccessException {
        session.getUser();
        Integer num = 0;
        int iIntValue = num.intValue();
        OnPaymentOneClickListener onPaymentOneClickListener = null;
        if (CardValidator.INSTANCE.getFinancialSettingsHelper().getOneClickEligible() && iIntValue > 0) {
            session.getUser();
            throw null;
        }
        ((Button) _$_findCachedViewById(R.id.paymentOneClickBtn)).setVisibility(8);
        OnPaymentOneClickListener onPaymentOneClickListener2 = this.onPaymentOneClickListener;
        if (onPaymentOneClickListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
        } else {
            onPaymentOneClickListener = onPaymentOneClickListener2;
        }
        onPaymentOneClickListener.onSessionLoaded(false, new Throwable("OneClick Not Available for this session"));
        view.findViewById(R.id.loadingCardSpinner).setVisibility(8);
    }

    /* JADX INFO: compiled from: PaymentOneClickFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JL\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "hmacVersion", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        public final PaymentOneClickFragment newInstance(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, PaymentDisplayType displayStyle, String hmacVersion) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentOneClickFragment paymentOneClickFragment = new PaymentOneClickFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            paymentOneClickFragment.setArguments(bundle);
            return paymentOneClickFragment;
        }
    }
}
