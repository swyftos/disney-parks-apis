package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentNavigationState;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.CardLineItem;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 a2\u00020\u0001:\u0002abB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J-\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\bH\u0016¢\u0006\u0004\b8\u0010\u0003J)\u0010>\u001a\u00020\b2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010B\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\bB\u0010DJ\u0015\u0010E\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\bE\u0010DR\u0016\u0010F\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010GR\u0016\u0010Z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010GR\u0016\u0010[\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010GR\u0016\u0010\\\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010_\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "", "lockStoredValueFailures", "(Landroid/view/View;Lcom/disney/wdpro/payments/models/ProcessedCards;)V", "loadCards", "Lcom/disney/wdpro/payments/models/Session;", "session", "loadClientConfig", "(Lcom/disney/wdpro/payments/models/Session;Landroid/view/View;)V", "showPaymentDetails", "showReviewState", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "rewardsCardPresent", "isSingleCredit", "Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "buildCreditCardLineItem", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZ)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "", "giftCardList", "buildGiftCardLineItem", "(Ljava/util/List;)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "displayCard", "buildRewardsCardLineItem", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "cvvRequired", "shouldShowCvv", "(ZLcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "unReview", "unReviewOrShowWallet", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onPause", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;", "newState", "updateView", "(Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;)V", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "replaceCreditCard", "isLoggedInUser", "Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/payments/models/Session;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "onPaymentCheckoutNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "keyboardUtil", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "canModifyPrice", "isNestedFlow", "wasCreditDeclined", "currentState", "Lcom/disney/wdpro/paymentsui/constants/PaymentNavigationState;", "", "analyticsContextMap", "Ljava/util/Map;", "Companion", "OnPaymentCheckoutNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PaymentCompactFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean canModifyPrice;
    private boolean isLoggedInUser;
    private boolean isNestedFlow;
    private KeyboardUtil keyboardUtil;
    private OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
    private Session session;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    private boolean wasCreditDeclined;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private PaymentNavigationState currentState = PaymentNavigationState.Loading;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    /* JADX INFO: compiled from: PaymentCompactFragment.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H&¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0005H&¢\u0006\u0004\b'\u0010%J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010\u000f¨\u0006*"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$OnPaymentCheckoutNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "", "isEditMode", "isFromLanding", "", "navigateToSaveDvicFragment", "(ZZ)V", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "onCanModifyAmount", "(Z)V", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "title", "updatePaymentHeader", "(Ljava/lang/String;)V", "onLaunchPaymentDetails", "()V", "navigateToPaymentOptionsFragment", "navigateToWalletFragmentAndCleanStack", "compact", "isViewCompact", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentCheckoutNavigationListener extends DpayListener {
        void isViewCompact(boolean compact);

        void navigateToPaymentOptionsFragment();

        void navigateToSaveDvicFragment(boolean isEditMode, boolean isFromLanding);

        void navigateToWalletFragmentAndCleanStack();

        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry);

        void onLaunchPaymentDetails();

        void onReadyToProcess(boolean ready, List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, Throwable error);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String title);
    }

    /* JADX INFO: compiled from: PaymentCompactFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.GC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PaymentNavigationState.values().length];
            try {
                iArr2[PaymentNavigationState.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PaymentNavigationState.Review.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PaymentNavigationState.UnReview.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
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
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        PaymentViewModel paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
        this.viewModel = paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel paymentViewModel2 = paymentViewModel;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("token")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("clientId")) == null) {
            string2 = "";
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("authToken")) == null) {
            string3 = "";
        }
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("hmacToken")) == null) {
            string4 = "";
        }
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string5 = arguments5.getString("hmacVersion")) == null) {
            string5 = "1";
        }
        paymentViewModel2.loadSession(string, string2, string3, string4, string5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View viewInflate = inflater.inflate(R.layout.fragment_payment_shop_disney, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isNestedFlow = arguments.getBoolean("displayAsNested");
            boolean z = arguments.getBoolean("useLoader");
            if (z) {
                viewInflate.findViewById(R.id.loadingCardSpinner).setVisibility(0);
            } else if (!z) {
                viewInflate.findViewById(R.id.loadingCardSpinner).setVisibility(4);
            }
        }
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.getProcessedCards().observe(getViewLifecycleOwner(), new EventObserver(new Function1<ProcessedCards, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment.onCreateView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
            /* JADX WARN: Code duplicated, block: B:24:0x0060  */
            /* JADX WARN: Code duplicated, block: B:26:0x0066  */
            /* JADX WARN: Code duplicated, block: B:61:0x0106  */
            /* JADX WARN: Code duplicated, block: B:65:0x0118  */
            /* JADX WARN: Code duplicated, block: B:67:0x0127  */
            /* JADX WARN: Code duplicated, block: B:71:0x013d  */
            /* JADX WARN: Code duplicated, block: B:73:0x0143  */
            /* JADX WARN: Code duplicated, block: B:74:0x0148  */
            /* JADX WARN: Code duplicated, block: B:77:0x014f  */
            /* JADX WARN: Code duplicated, block: B:80:0x0161  */
            /* JADX WARN: Code duplicated, block: B:84:0x0170  */
            /* JADX WARN: Code duplicated, block: B:87:0x017a  */
            /* JADX WARN: Code duplicated, block: B:88:0x017e  */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
            
                if (r4.isEmpty() == false) goto L28;
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2(ProcessedCards processedCards) throws UninitializedPropertyAccessException {
                Map<String, BaseCardDetails> failed;
                Error suggestedErrorMessage;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener;
                String message;
                PaymentViewModel paymentViewModel3;
                PaymentViewModel paymentViewModel4;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2;
                PaymentViewModel paymentViewModel5;
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3;
                Map<String, BaseCardDetails> declined;
                if (processedCards != null) {
                    PaymentCompactFragment paymentCompactFragment = PaymentCompactFragment.this;
                    View view = viewInflate;
                    Object obj = processedCards.getErrors().get("code");
                    boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, (Object) 1) : false;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = null;
                    if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener5 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener5 = null;
                        }
                        onPaymentCheckoutNavigationListener5.onCardsProcessed(true, processedCards, null, !zAreEqual);
                        Map map = paymentCompactFragment.analyticsContextMap;
                        PaymentViewModel paymentViewModel6 = paymentCompactFragment.viewModel;
                        if (paymentViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel6 = null;
                        }
                        int size = paymentViewModel6.getPayWithCards().size();
                        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener6 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener6;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase((Map<String, String>) map, size, onPaymentCheckoutNavigationListener4);
                        return;
                    }
                    if (processedCards.getDeclined() == null) {
                        if (processedCards.getFailed() != null) {
                            Map<String, BaseCardDetails> failed2 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed2, "pCards.failed");
                        }
                        if (!zAreEqual) {
                            paymentCompactFragment.canModifyPrice = false;
                            onPaymentCheckoutNavigationListener3 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener3 = null;
                            }
                            onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                            Context context = paymentCompactFragment.getContext();
                            paymentViewModel5 = paymentCompactFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, paymentViewModel5.getPayWithCards(), null);
                        }
                        Map map2 = paymentCompactFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel3 = paymentCompactFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        int size2 = paymentViewModel3.getPayWithCards().size();
                        paymentViewModel4 = paymentCompactFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        String paymentErrorCode = paymentViewModel4.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map2, onPaymentCheckoutNavigationListener, message, size2, paymentErrorCode != null ? paymentErrorCode : "500");
                        onPaymentCheckoutNavigationListener2 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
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
                            paymentCompactFragment.canModifyPrice = false;
                            onPaymentCheckoutNavigationListener3 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                            if (onPaymentCheckoutNavigationListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                onPaymentCheckoutNavigationListener3 = null;
                            }
                            onPaymentCheckoutNavigationListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                            Context context2 = paymentCompactFragment.getContext();
                            paymentViewModel5 = paymentCompactFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, paymentViewModel5.getPayWithCards(), null);
                        }
                        Map map3 = paymentCompactFragment.analyticsContextMap;
                        onPaymentCheckoutNavigationListener = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            onPaymentCheckoutNavigationListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel3 = paymentCompactFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        int size3 = paymentViewModel3.getPayWithCards().size();
                        paymentViewModel4 = paymentCompactFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        String paymentErrorCode2 = paymentViewModel4.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map3, onPaymentCheckoutNavigationListener, message, size3, paymentErrorCode2 != null ? paymentErrorCode2 : "500");
                        onPaymentCheckoutNavigationListener2 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                        if (onPaymentCheckoutNavigationListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener2;
                        }
                        onPaymentCheckoutNavigationListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    paymentCompactFragment.lockStoredValueFailures(view, processedCards);
                    Error suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                    if (suggestedErrorMessage2 == null) {
                        DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                        Context context3 = paymentCompactFragment.getContext();
                        PaymentViewModel paymentViewModel7 = paymentCompactFragment.viewModel;
                        if (paymentViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel7 = null;
                        }
                        suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, paymentViewModel7.getPayWithCards(), null);
                    }
                    Map map4 = paymentCompactFragment.analyticsContextMap;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener7 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener7 = null;
                    }
                    String message2 = suggestedErrorMessage2 != null ? suggestedErrorMessage2.getMessage() : null;
                    PaymentViewModel paymentViewModel8 = paymentCompactFragment.viewModel;
                    if (paymentViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel8 = null;
                    }
                    int size4 = paymentViewModel8.getPayWithCards().size();
                    PaymentViewModel paymentViewModel9 = paymentCompactFragment.viewModel;
                    if (paymentViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel9 = null;
                    }
                    String paymentErrorCode3 = paymentViewModel9.getPaymentErrorCode(zAreEqual, paymentCompactFragment.wasCreditDeclined);
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment((Map<String, String>) map4, onPaymentCheckoutNavigationListener7, message2, size4, paymentErrorCode3 != null ? paymentErrorCode3 : "500");
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener8 = paymentCompactFragment.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener4 = onPaymentCheckoutNavigationListener8;
                    }
                    onPaymentCheckoutNavigationListener4.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                }
            }
        }));
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getProcessError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$4(this.f$0, (Throwable) obj);
            }
        });
        CardValidator.INSTANCE.setYearLength(4);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getSession().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$5(this.f$0, viewInflate, (Session) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getOrderTotalRemainingAmount().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$6(this.f$0, (Double) obj);
            }
        });
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.getDisplayCreditCards().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$7(this.f$0, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel7 = null;
        }
        paymentViewModel7.getDisplayStoredValue().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$8(this.f$0, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel8 = null;
        }
        paymentViewModel8.getSessionError().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$10(this.f$0, (Throwable) obj);
            }
        });
        PaymentViewModel paymentViewModel9 = this.viewModel;
        if (paymentViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel2 = paymentViewModel9;
        }
        paymentViewModel2.getReadyStatus().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda6
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentCompactFragment.onCreateView$lambda$12(this.f$0, (Boolean) obj);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$4(PaymentCompactFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            PaymentViewModel paymentViewModel = this$0.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.setRetry(true);
            this$0.canModifyPrice = false;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onCanModifyAmount(false);
            Map<String, String> map = this$0.analyticsContextMap;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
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
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map, onPaymentCheckoutNavigationListener2, message, size, paymentViewModel4.getErrorCodeFromBackend());
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener3 = null;
            }
            Error error2 = new Error();
            Context context2 = this$0.getContext();
            ProcessedCards processedCards2 = (ProcessedCards) new MutableLiveData().getValue();
            PaymentViewModel paymentViewModel5 = this$0.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            onPaymentCheckoutNavigationListener3.onCardsProcessed(false, null, ErrorExentionsKt.getDeclinedCardError(error2, context2, processedCards2, paymentViewModel5.getPayWithCards(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$5(PaymentCompactFragment this$0, View view, Session session) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            Intrinsics.checkNotNullExpressionValue(session, "session");
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.loadClientConfig(session, view);
            this$0.canModifyPrice = true;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener2 = null;
            }
            onPaymentCheckoutNavigationListener2.onSessionLoaded(true, null);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
            }
            onPaymentCheckoutNavigationListener.onCanModifyAmount(this$0.canModifyPrice);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = this$0.getArguments();
        linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
        Bundle arguments2 = this$0.getArguments();
        linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
        ((BaseFragment) this$0).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$6(PaymentCompactFragment this$0, Double d) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            this$0.loadCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$7(PaymentCompactFragment this$0, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            this$0.loadCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$8(PaymentCompactFragment this$0, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentViewModel paymentViewModel = this$0.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            this$0.loadCards();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$10(PaymentCompactFragment this$0, Throwable th) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            this$0._$_findCachedViewById(R.id.loadingCardSpinner).setVisibility(8);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            onPaymentCheckoutNavigationListener.onSessionLoaded(false, th);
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
    public static final void onCreateView$lambda$12(PaymentCompactFragment this$0, Boolean bool) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bool != null) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            boolean zBooleanValue = bool.booleanValue();
            PaymentViewModel paymentViewModel2 = this$0.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            onPaymentCheckoutNavigationListener.onReadyToProcess(zBooleanValue, paymentViewModel.basicCardDetails());
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnPaymentCheckoutNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnPaymentCheckoutNavigationListener) {
                this.onPaymentCheckoutNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentCheckoutNavigationListener");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onPause() throws UninitializedPropertyAccessException {
        super.onPause();
        KeyboardUtil keyboardUtil = this.keyboardUtil;
        if (keyboardUtil != null) {
            if (keyboardUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
                keyboardUtil = null;
            }
            keyboardUtil.unregister();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onResume() throws UninitializedPropertyAccessException {
        super.onResume();
        KeyboardUtil keyboardUtil = this.keyboardUtil;
        if (keyboardUtil != null) {
            if (keyboardUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
                keyboardUtil = null;
            }
            keyboardUtil.register();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 626) {
            if (data != null) {
                Serializable serializableExtra = data.getSerializableExtra("paymentCard");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
                updateView((DisplayCard) serializableExtra);
                return;
            }
            return;
        }
        if (requestCode == 2319 && data != null) {
            Serializable serializableExtra2 = data.getSerializableExtra("paymentCard");
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
            updateView((DisplayCard) serializableExtra2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateView(PaymentNavigationState newState) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.currentState = newState;
        if (getView() != null) {
            loadCards();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateView(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.currentState = PaymentNavigationState.UnReview;
        IssuerNameEnum issuer = displayCard.getIssuer();
        int i = issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()];
        PaymentViewModel paymentViewModel2 = null;
        if (i == 1) {
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
            return;
        }
        if (i == 2) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            paymentViewModel2.addStoredValueCard(displayCard);
            return;
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        } else {
            paymentViewModel = paymentViewModel5;
        }
        PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void replaceCreditCard(DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        updateView(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void lockStoredValueFailures(View view, ProcessedCards processedCards) throws UninitializedPropertyAccessException {
        DisplayCard displayCard;
        LinkedHashMap linkedHashMap;
        Map<String, BaseCardDetails> failed;
        BaseCardDetails baseCardDetails;
        int childCount = ((LinearLayout) view.findViewById(R.id.creditCardReviewContainer)).getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = ((LinearLayout) view.findViewById(R.id.creditCardReviewContainer)).getChildAt(i);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
            CardLineItem cardLineItem = childAt instanceof CardLineItem ? (CardLineItem) childAt : null;
            if (processedCards != null && cardLineItem != null && (displayCard = cardLineItem.getLineCard()) != null) {
                Map<String, BaseCardDetails> approved = processedCards.getApproved();
                if (approved != null) {
                    Intrinsics.checkNotNullExpressionValue(approved, "approved");
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, BaseCardDetails> entry : approved.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey(), displayCard.getDetails().getCardToken())) {
                            Boolean boolFailedToUnlock = entry.getValue().failedToUnlock();
                            Intrinsics.checkNotNullExpressionValue(boolFailedToUnlock, "it.value.failedToUnlock()");
                            if (boolFailedToUnlock.booleanValue() && entry.getValue().getType() == CardTypeEnum.GIFT_CARD) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                } else {
                    linkedHashMap = null;
                }
                if (linkedHashMap != null && (baseCardDetails = (BaseCardDetails) linkedHashMap.get(displayCard.getDetails().getCardToken())) != null) {
                    cardLineItem.lockCard();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Map<String, String> confirmation = baseCardDetails.getConfirmation();
                    if (confirmation != null) {
                        Intrinsics.checkNotNullExpressionValue(confirmation, "confirmation");
                        linkedHashMap2.putAll(confirmation);
                    }
                    displayCard.getDetails().setConfirmation(linkedHashMap2);
                    this.canModifyPrice = false;
                    this.wasCreditDeclined = false;
                    OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
                    }
                    onPaymentCheckoutNavigationListener.onCanModifyAmount(this.canModifyPrice);
                    z = true;
                }
                Map<String, BaseCardDetails> declined = processedCards.getDeclined();
                if ((declined != null && declined.containsKey(displayCard.getDetails().getCardToken())) || ((failed = processedCards.getFailed()) != null && failed.containsKey(displayCard.getDetails().getCardToken()))) {
                    displayCard.setDeclined(true);
                }
            }
        }
        if (z) {
            return;
        }
        showReviewState();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadCards() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        if (displayCard != null && this.currentState == PaymentNavigationState.Loading) {
            this.currentState = PaymentNavigationState.Review;
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                onPaymentCheckoutNavigationListener = null;
            }
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel2 = paymentViewModel3;
            }
            onPaymentCheckoutNavigationListener.navigateToSaveDvicFragment(paymentViewModel2.isCardPresentInWallet(displayCard), true);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[this.currentState.ordinal()];
        if (i == 1 || i == 2) {
            this.currentState = PaymentNavigationState.Review;
            showReviewState();
        } else if (i == 3) {
            showPaymentDetails();
        }
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel2 = paymentViewModel4;
        }
        paymentViewModel2.isReadyToPay();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void loadClientConfig(Session session, View view) throws UninitializedPropertyAccessException {
        this.session = session;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("session");
            session = null;
        }
        session.getUser();
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void showPaymentDetails() throws UninitializedPropertyAccessException {
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.onPaymentCheckoutNavigationListener;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = null;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.updatePaymentHeader("Payment Details");
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener2 = onPaymentCheckoutNavigationListener3;
        }
        onPaymentCheckoutNavigationListener2.onLaunchPaymentDetails();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void showReviewState() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        List<DisplayCard> rewardsCards = paymentViewModel.getRewardsCards();
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        List<DisplayCard> giftCards = paymentViewModel2.getGiftCards();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        List listEmptyList = (List) paymentViewModel3.getDisplayCreditCards().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<DisplayCard> list = rewardsCards;
        List<DisplayCard> list2 = listEmptyList;
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) list, (Iterable) giftCards), (Iterable) CollectionsKt.sortedWith(list2, new DisplayCardComparator()));
        boolean zIsEmpty = giftCards.isEmpty();
        boolean z = zIsEmpty && rewardsCards.isEmpty() && !listEmptyList.isEmpty();
        if (!listPlus.isEmpty()) {
            ((LinearLayout) _$_findCachedViewById(R.id.creditCardReviewContainer)).removeAllViews();
            Iterator<T> it = rewardsCards.iterator();
            while (it.hasNext()) {
                ((LinearLayout) _$_findCachedViewById(R.id.creditCardReviewContainer)).addView(buildRewardsCardLineItem((DisplayCard) it.next()));
            }
            if (!zIsEmpty) {
                ((LinearLayout) _$_findCachedViewById(R.id.creditCardReviewContainer)).addView(buildGiftCardLineItem(giftCards));
            }
            for (DisplayCard displayCard : list2) {
                if (!(DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount())) || zIsEmpty) || CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired()) {
                    ((LinearLayout) _$_findCachedViewById(R.id.creditCardReviewContainer)).addView(buildCreditCardLineItem(displayCard, !list.isEmpty(), false));
                } else if (zIsEmpty) {
                    ((LinearLayout) _$_findCachedViewById(R.id.creditCardReviewContainer)).addView(buildCreditCardLineItem(displayCard, !list.isEmpty(), z));
                }
            }
            ((ImageButton) _$_findCachedViewById(R.id.creditCardReviewSlideRightButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda7
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws UninitializedPropertyAccessException {
                    PaymentCompactFragment.showReviewState$lambda$26(this.f$0, view);
                }
            });
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.creditCardReviewLayout);
            ((TextView) _$_findCachedViewById(R.id.paymentSectionTitle)).setContentDescription(getString(R.string.payment_edit_pay_method));
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$$ExternalSyntheticLambda8
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws UninitializedPropertyAccessException {
                    PaymentCompactFragment.showReviewState$lambda$28$lambda$27(this.f$0, view);
                }
            });
            relativeLayout.setVisibility(0);
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
            }
            onPaymentCheckoutNavigationListener.isViewCompact(true);
            return;
        }
        if (this.isLoggedInUser) {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            List list3 = (List) paymentViewModel4.getWalletCards().getValue();
            if (list3 != null && (!list3.isEmpty())) {
                OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener3 = this.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener3;
                }
                onPaymentCheckoutNavigationListener.navigateToWalletFragmentAndCleanStack();
                return;
            }
        }
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener4 = this.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener4;
        }
        onPaymentCheckoutNavigationListener.navigateToPaymentOptionsFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void showReviewState$lambda$26(PaymentCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.unReviewOrShowWallet();
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this$0.onPaymentCheckoutNavigationListener;
        if (onPaymentCheckoutNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            onPaymentCheckoutNavigationListener = null;
        }
        onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void showReviewState$lambda$28$lambda$27(PaymentCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.unReview();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final CardLineItem buildCreditCardLineItem(final DisplayCard card, boolean rewardsCardPresent, boolean isSingleCredit) throws UninitializedPropertyAccessException {
        boolean cvvRequired;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        final CardLineItem cardLineItem = new CardLineItem(fragmentActivityRequireActivity);
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        cardLineItem.setCreditCard(card, paymentViewModel.isUserLoggedIn(), rewardsCardPresent, isSingleCredit);
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        if (!paymentViewModel3.isUserLoggedIn()) {
            cardLineItem.hideCardHolderName();
        }
        if (card.getIsCardOnFile()) {
            cvvRequired = CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired();
        } else {
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            cvvRequired = paymentViewModel4.getCvvRequired();
        }
        if (shouldShowCvv(cvvRequired, card)) {
            cardLineItem.showCvvInput();
            cardLineItem.setOnCvvTextChange(new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$buildCreditCardLineItem$1$1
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
                    cardLineItem.hideCvvError();
                    if (it.length() == 0) {
                        cardLineItem.showCvvEmptyError();
                    }
                    PaymentViewModel paymentViewModel5 = null;
                    if (!CardValidator.INSTANCE.validateSecurityCode(it, card.getIssuer())) {
                        PaymentViewModel paymentViewModel6 = this.viewModel;
                        if (paymentViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            paymentViewModel5 = paymentViewModel6;
                        }
                        paymentViewModel5.invalidateCreditCard(card);
                        return;
                    }
                    FragmentUtilsKt.hideSoftKeyboard(this);
                    card.getDetails().setSecurityCode(it);
                    PaymentViewModel paymentViewModel7 = this.viewModel;
                    if (paymentViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        paymentViewModel5 = paymentViewModel7;
                    }
                    paymentViewModel5.validateCreditCard(card);
                }
            });
        }
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel2 = paymentViewModel5;
        }
        paymentViewModel2.validateCreditCard(card);
        cardLineItem.setOnCardClickListener(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$buildCreditCardLineItem$1$2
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
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws UninitializedPropertyAccessException {
                PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener = null;
                }
                onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
                this.this$0.unReviewOrShowWallet();
            }
        });
        return cardLineItem;
    }

    private final CardLineItem buildGiftCardLineItem(List<DisplayCard> giftCardList) {
        List<DisplayCard> list = giftCardList;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (DisplayCard displayCard : list) {
                if (displayCard.getIsLocked() || DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getBalance()))) {
                    z = true;
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(((DisplayCard) obj).getBalance()))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            CardLineItem cardLineItem = new CardLineItem(contextRequireContext);
            int size = arrayList.size();
            Iterator<T> it = list.iterator();
            double appliedAmount = 0.0d;
            while (it.hasNext()) {
                appliedAmount += ((DisplayCard) it.next()).getAppliedAmount();
            }
            cardLineItem.populateMultiGiftCard(size, appliedAmount);
            cardLineItem.setOnCardClickListener(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$buildGiftCardLineItem$1$2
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
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() throws UninitializedPropertyAccessException {
                    PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
                    if (onPaymentCheckoutNavigationListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        onPaymentCheckoutNavigationListener = null;
                    }
                    onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
                    this.this$0.unReviewOrShowWallet();
                }
            });
            if (z) {
                cardLineItem.lockCard();
            }
            return cardLineItem;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
        CardLineItem cardLineItem2 = new CardLineItem(contextRequireContext2);
        cardLineItem2.setGiftCard((DisplayCard) CollectionsKt.first((List) arrayList));
        cardLineItem2.setOnCardClickListener(new PaymentCompactFragment$buildGiftCardLineItem$2$1(this));
        if (z) {
            cardLineItem2.lockCard();
        }
        return cardLineItem2;
    }

    private final CardLineItem buildRewardsCardLineItem(DisplayCard displayCard) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        CardLineItem cardLineItem = new CardLineItem(fragmentActivityRequireActivity);
        cardLineItem.setRewardsCard(displayCard);
        cardLineItem.setOnCardClickListener(new Function0<Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment$buildRewardsCardLineItem$1$1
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
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws UninitializedPropertyAccessException {
                PaymentCompactFragment.OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = this.this$0.onPaymentCheckoutNavigationListener;
                if (onPaymentCheckoutNavigationListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    onPaymentCheckoutNavigationListener = null;
                }
                onPaymentCheckoutNavigationListener.trackAction(PaymentsAnalyticsEvent.EditPayment, MapsKt.emptyMap());
                this.this$0.unReviewOrShowWallet();
            }
        });
        return cardLineItem;
    }

    private final boolean shouldShowCvv(boolean cvvRequired, DisplayCard card) {
        if (!cvvRequired) {
            return false;
        }
        String securityCode = card.getDetails().getSecurityCode();
        return (securityCode == null || securityCode.length() == 0 || card.getIsDeclined()) && card.getDetails().getType() != CardTypeEnum.DVIC;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void unReview() throws UninitializedPropertyAccessException {
        unReviewOrShowWallet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void unReviewOrShowWallet() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.shouldDisplayWalletFromReviewAndPurchase()) {
            OnPaymentCheckoutNavigationListener onPaymentCheckoutNavigationListener2 = this.onPaymentCheckoutNavigationListener;
            if (onPaymentCheckoutNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                onPaymentCheckoutNavigationListener = onPaymentCheckoutNavigationListener2;
            }
            onPaymentCheckoutNavigationListener.navigateToWalletFragmentAndCleanStack();
            return;
        }
        updateView(PaymentNavigationState.UnReview);
    }

    /* JADX INFO: compiled from: PaymentCompactFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JL\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "hmacVersion", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        public final PaymentCompactFragment newInstance(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, PaymentDisplayType displayStyle, String hmacVersion) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentCompactFragment paymentCompactFragment = new PaymentCompactFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            paymentCompactFragment.setArguments(bundle);
            return paymentCompactFragment;
        }
    }
}
