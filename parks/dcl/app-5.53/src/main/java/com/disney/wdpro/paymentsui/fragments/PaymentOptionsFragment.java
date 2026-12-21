package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PaymentOptionsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 32\u00020\u0001:\u000234B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "", "fromWallet", "<init>", "(Z)V", "", "setNavigationListener", "()V", "addDvicToOrder", "openAddCreditCard", "openAddGiftCard", "openAddRewardsCard", "showPaymentOptionsRemaining", "", "message", "showCardLimitWarningLabel", "(Ljava/lang/String;)V", "hideWarningLabel", "updateCreditCardIcons", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "paymentOptionsNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "isFromWallet", "Z", "", "analyticsContextMap", "Ljava/util/Map;", "Companion", "PaymentOptionsNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PaymentOptionsFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final boolean isFromWallet;
    private PaymentOptionsNavigationListener paymentOptionsNavigationListener;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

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

    public PaymentOptionsFragment(boolean z) {
        this.isFromWallet = z;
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

    /* JADX INFO: compiled from: PaymentOptionsFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;", "isFromWallet", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaymentOptionsFragment newInstance(boolean isFromWallet) {
            return new PaymentOptionsFragment(isFromWallet);
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_payment_options, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityCreated(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        this.viewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
        setNavigationListener();
        ((LinearLayout) _$_findCachedViewById(R.id.creditCardSelectionLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentOptionsFragment.onActivityCreated$lambda$0(this.f$0, view);
            }
        });
        ((LinearLayout) _$_findCachedViewById(R.id.rewardsCardOuterLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentOptionsFragment.onActivityCreated$lambda$1(this.f$0, view);
            }
        });
        ((LinearLayout) _$_findCachedViewById(R.id.giftCardSelectionLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentOptionsFragment.onActivityCreated$lambda$2(this.f$0, view);
            }
        });
        ((LinearLayout) _$_findCachedViewById(R.id.dvicCardSelectionLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UninitializedPropertyAccessException {
                PaymentOptionsFragment.onActivityCreated$lambda$3(this.f$0, view);
            }
        });
        showPaymentOptionsRemaining();
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this.paymentOptionsNavigationListener;
        PaymentOptionsNavigationListener paymentOptionsNavigationListener2 = null;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.checkoutpayment, MapsKt.emptyMap());
        PaymentOptionsNavigationListener paymentOptionsNavigationListener3 = this.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
        } else {
            paymentOptionsNavigationListener2 = paymentOptionsNavigationListener3;
        }
        paymentOptionsNavigationListener2.isViewCompact(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$0(PaymentOptionsFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this$0.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this$0.analyticsContextMap, "CreditCard"));
        this$0.openAddCreditCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$1(PaymentOptionsFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this$0.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this$0.analyticsContextMap, "RewardRedemptionCard"));
        this$0.openAddRewardsCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$2(PaymentOptionsFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this$0.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this$0.analyticsContextMap, "GiftCard"));
        this$0.openAddGiftCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$3(PaymentOptionsFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this$0.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this$0.analyticsContextMap, "DVICCard"));
        this$0.addDvicToOrder();
    }

    private final void setNavigationListener() {
        PaymentOptionsNavigationListener parentFragment = getParentFragment();
        if (parentFragment instanceof PaymentOptionsNavigationListener) {
            this.paymentOptionsNavigationListener = parentFragment;
            return;
        }
        throw new RuntimeException("Parent fragment must implement onPaymentCheckoutNavigationListener");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void addDvicToOrder() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2 = this.viewModel;
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = null;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.removeCreditCards();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel3.getDvicCard().getValue();
        if (displayCard != null) {
            CardHelperKt.applyFlagsForProcessing(displayCard);
            PaymentViewModel paymentViewModel4 = this.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel4;
            }
            PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
            PaymentOptionsNavigationListener paymentOptionsNavigationListener2 = this.paymentOptionsNavigationListener;
            if (paymentOptionsNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            } else {
                paymentOptionsNavigationListener = paymentOptionsNavigationListener2;
            }
            paymentOptionsNavigationListener.onLaunchPaymentDetails();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void openAddCreditCard() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        Session session = (Session) paymentViewModel.getSession().getValue();
        if (session != null) {
            PaymentOptionsNavigationListener paymentOptionsNavigationListener = this.paymentOptionsNavigationListener;
            if (paymentOptionsNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
                paymentOptionsNavigationListener = null;
            }
            PaymentOptionsNavigationListener.DefaultImpls.onLaunchCreditFragmentFromPaymentOptions$default(paymentOptionsNavigationListener, session, null, 2, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void openAddGiftCard() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        Session session = (Session) paymentViewModel.getSession().getValue();
        if (session != null) {
            PaymentOptionsNavigationListener paymentOptionsNavigationListener = this.paymentOptionsNavigationListener;
            if (paymentOptionsNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
                paymentOptionsNavigationListener = null;
            }
            PaymentOptionsNavigationListener.DefaultImpls.onLaunchGiftFragmentFromPaymentOptions$default(paymentOptionsNavigationListener, (Boolean) session.getFinancialSettings().get("REQUIRE_GIFT_CARD_EAN"), null, 2, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void openAddRewardsCard() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        Session session = (Session) paymentViewModel.getSession().getValue();
        if (session != null) {
            PaymentOptionsNavigationListener paymentOptionsNavigationListener = this.paymentOptionsNavigationListener;
            if (paymentOptionsNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
                paymentOptionsNavigationListener = null;
            }
            PaymentOptionsNavigationListener.DefaultImpls.onLaunchRewardsFragmentFromPaymentOptions$default(paymentOptionsNavigationListener, (Boolean) session.getFinancialSettings().get("REQUIRE_REWARDS_CARD_SECURITY_CODE"), null, 2, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    private final void showPaymentOptionsRemaining() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        DisplayCard displayCard;
        int i;
        String cardArtName;
        String creditCardImageUrlForDvicCard;
        int i2;
        int i3;
        PaymentViewModel paymentViewModel3 = this.viewModel;
        PaymentViewModel paymentViewModel4 = null;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel3.getCardCountLimit();
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        List listEmptyList = (List) paymentViewModel5.getDisplayCreditCards().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        List listEmptyList2 = (List) paymentViewModel6.getDisplayStoredValue().getValue();
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        int iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType(listEmptyList2, IssuerNameEnum.GC);
        int iHowManyOfWhatType2 = DisplayCardExtensionsKt.howManyOfWhatType(listEmptyList2, IssuerNameEnum.SV);
        int i4 = 0;
        boolean z = cardCountLimit.getSvTotalTypes() > 1;
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        String string = getString(R.string.payment_add_a_payment_option);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_add_a_payment_option)");
        paymentOptionsNavigationListener.updatePaymentHeader(string);
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.dvicCardSelectionLayout);
        if (listEmptyList.size() < cardCountLimit.getCredit()) {
            paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            if (paymentViewModel.getDvicCard().getValue() != null) {
                paymentViewModel2 = this.viewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel2 = null;
                }
                displayCard = (DisplayCard) paymentViewModel2.getDvicCard().getValue();
                if (displayCard != null && (cardArtName = displayCard.getCardArtName()) != null) {
                    ImageView dvicCardIconView = (ImageView) _$_findCachedViewById(R.id.dvicCardIconView);
                    Intrinsics.checkNotNullExpressionValue(dvicCardIconView, "dvicCardIconView");
                    creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                    if (creditCardImageUrlForDvicCard == null) {
                        creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                    }
                    ImageDownloaderUtilKt.getIcon(dvicCardIconView, creditCardImageUrlForDvicCard);
                }
                i = 0;
            } else {
                i = 8;
            }
        } else {
            PaymentViewModel paymentViewModel7 = this.viewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel7 = null;
            }
            if (paymentViewModel7.isUserLoggedIn() && this.isFromWallet) {
                paymentViewModel = this.viewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel = null;
                }
                if (paymentViewModel.getDvicCard().getValue() != null) {
                    paymentViewModel2 = this.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    displayCard = (DisplayCard) paymentViewModel2.getDvicCard().getValue();
                    if (displayCard != null) {
                        ImageView dvicCardIconView2 = (ImageView) _$_findCachedViewById(R.id.dvicCardIconView);
                        Intrinsics.checkNotNullExpressionValue(dvicCardIconView2, "dvicCardIconView");
                        creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                        if (creditCardImageUrlForDvicCard == null) {
                            creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                        }
                        ImageDownloaderUtilKt.getIcon(dvicCardIconView2, creditCardImageUrlForDvicCard);
                    }
                    i = 0;
                } else {
                    i = 8;
                }
            } else {
                i = 8;
            }
        }
        linearLayout.setVisibility(i);
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.creditCardSelectionLayout);
        if (listEmptyList.size() < cardCountLimit.getCredit()) {
            updateCreditCardIcons();
            i2 = 0;
        } else {
            PaymentViewModel paymentViewModel8 = this.viewModel;
            if (paymentViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel4 = paymentViewModel8;
            }
            if (paymentViewModel4.isUserLoggedIn() && this.isFromWallet) {
                updateCreditCardIcons();
                i2 = 0;
            } else {
                i2 = 8;
            }
        }
        linearLayout2.setVisibility(i2);
        LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R.id.giftCardSelectionLayout);
        if (iHowManyOfWhatType >= cardCountLimit.getGift() || !(z || iHowManyOfWhatType2 == 0)) {
            i3 = 8;
        } else {
            ImageView giftCardIconView = (ImageView) _$_findCachedViewById(R.id.giftCardIconView);
            Intrinsics.checkNotNullExpressionValue(giftCardIconView, "giftCardIconView");
            ImageDownloaderUtilKt.getIcon(giftCardIconView, CardValidator.INSTANCE.getCardImages("m").get("GIFT_CARD"));
            i3 = 0;
        }
        linearLayout3.setVisibility(i3);
        LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R.id.rewardsCardSelectionLayout);
        if (iHowManyOfWhatType2 < cardCountLimit.getRewards() && (z || iHowManyOfWhatType == 0)) {
            ImageView rewardsCardIconView = (ImageView) _$_findCachedViewById(R.id.rewardsCardIconView);
            Intrinsics.checkNotNullExpressionValue(rewardsCardIconView, "rewardsCardIconView");
            ImageDownloaderUtilKt.getIcon(rewardsCardIconView, CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD"));
        } else {
            String string2 = getResources().getString(R.string.payment_sv_card_mix_error);
            Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…ayment_sv_card_mix_error)");
            showCardLimitWarningLabel(string2);
            i4 = 8;
        }
        linearLayout4.setVisibility(i4);
        if (((LinearLayout) _$_findCachedViewById(R.id.giftCardSelectionLayout)).getVisibility() == 0 && ((LinearLayout) _$_findCachedViewById(R.id.rewardsCardSelectionLayout)).getVisibility() == 8 && cardCountLimit.getRewards() != 0) {
            String string3 = getResources().getString(R.string.payment_gift_card_mix_error);
            Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.st…ment_gift_card_mix_error)");
            showCardLimitWarningLabel(string3);
            return;
        }
        if (((LinearLayout) _$_findCachedViewById(R.id.giftCardSelectionLayout)).getVisibility() == 8 && ((LinearLayout) _$_findCachedViewById(R.id.rewardsCardSelectionLayout)).getVisibility() == 0 && cardCountLimit.getGift() != 0) {
            String string4 = getResources().getString(R.string.payment_sv_card_mix_error);
            Intrinsics.checkNotNullExpressionValue(string4, "resources.getString(R.st…ayment_sv_card_mix_error)");
            showCardLimitWarningLabel(string4);
            return;
        }
        if (((LinearLayout) _$_findCachedViewById(R.id.giftCardSelectionLayout)).getVisibility() == 8 && ((LinearLayout) _$_findCachedViewById(R.id.rewardsCardSelectionLayout)).getVisibility() == 8) {
            if (iHowManyOfWhatType < iHowManyOfWhatType2 && cardCountLimit.getRewards() != 0) {
                String string5 = getResources().getString(R.string.payment_sv_card_limit_reached);
                Intrinsics.checkNotNullExpressionValue(string5, "resources.getString(R.st…nt_sv_card_limit_reached)");
                showCardLimitWarningLabel(string5);
                return;
            } else {
                if (cardCountLimit.getGift() != 0) {
                    String string6 = getResources().getString(R.string.payment_gift_card_limit_reached);
                    Intrinsics.checkNotNullExpressionValue(string6, "resources.getString(R.st…_gift_card_limit_reached)");
                    showCardLimitWarningLabel(string6);
                    return;
                }
                hideWarningLabel();
                return;
            }
        }
        hideWarningLabel();
    }

    private final void showCardLimitWarningLabel(String message) {
        ((LinearLayout) _$_findCachedViewById(R.id.cardLimitWarningLayout)).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.cardLimitWarningLabel)).setText(message);
    }

    private final void hideWarningLabel() {
        ((LinearLayout) _$_findCachedViewById(R.id.cardLimitWarningLayout)).setVisibility(8);
    }

    private final void updateCreditCardIcons() {
        ImageView imageView;
        IssuerNameEnum issuerNameEnumFromValue;
        String string = getString(R.string.payment_credit_header_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_credit_header_content)");
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getClientSettingsHelper().isIssuerRestricted()) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.cardLogoLayout);
            List<String> acceptedIssuers = cardValidator.getClientSettingsHelper().getAcceptedIssuers();
            int childCount = linearLayout.getChildCount();
            if (childCount >= 0) {
                int i = 0;
                while (true) {
                    if (i < acceptedIssuers.size()) {
                        if (Intrinsics.areEqual(acceptedIssuers.get(i), "dvis")) {
                            issuerNameEnumFromValue = IssuerNameEnum.VIS;
                        } else {
                            String upperCase = acceptedIssuers.get(i).toUpperCase();
                            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase()");
                            issuerNameEnumFromValue = IssuerNameEnum.fromValue(upperCase);
                        }
                        Integer creditCardIssuer = CardHelperKt.getCreditCardIssuer(issuerNameEnumFromValue, Boolean.valueOf(Intrinsics.areEqual(acceptedIssuers.get(i), "dvis")));
                        if (creditCardIssuer != null) {
                            int iIntValue = creditCardIssuer.intValue();
                            StringBuilder sb = new StringBuilder();
                            sb.append(string);
                            String string2 = getString(iIntValue);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(it)");
                            String string3 = getString(R.string.payment_registered_symbol);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_registered_symbol)");
                            sb.append(StringsKt.replace$default(string2, string3, "", false, 4, (Object) null));
                            sb.append(',');
                            string = sb.toString();
                        }
                        View childAt = linearLayout.getChildAt(i);
                        imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                        if (imageView != null) {
                            ImageDownloaderUtilKt.getIcon(imageView, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(i)));
                        }
                    } else {
                        View childAt2 = linearLayout.getChildAt(i);
                        ImageView imageView2 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                        if (imageView2 != null) {
                            ImageDownloaderUtilKt.getIcon(imageView2, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(0)));
                        }
                        View childAt3 = linearLayout.getChildAt(i);
                        imageView = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                        if (imageView != null) {
                            imageView.setVisibility(4);
                        }
                    }
                    if (i == childCount) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            ImageView disVisaCardIconView = (ImageView) _$_findCachedViewById(R.id.disVisaCardIconView);
            Intrinsics.checkNotNullExpressionValue(disVisaCardIconView, "disVisaCardIconView");
            ImageDownloaderUtilKt.getIcon(disVisaCardIconView, cardValidator.getCardImages("m").get("dvis"));
            ImageView visaCardIconView = (ImageView) _$_findCachedViewById(R.id.visaCardIconView);
            Intrinsics.checkNotNullExpressionValue(visaCardIconView, "visaCardIconView");
            ImageDownloaderUtilKt.getIcon(visaCardIconView, cardValidator.getCardImages("m").get("vis"));
            ImageView amxCardIconView = (ImageView) _$_findCachedViewById(R.id.amxCardIconView);
            Intrinsics.checkNotNullExpressionValue(amxCardIconView, "amxCardIconView");
            ImageDownloaderUtilKt.getIcon(amxCardIconView, cardValidator.getCardImages("m").get("amx"));
            ImageView masCardIconView = (ImageView) _$_findCachedViewById(R.id.masCardIconView);
            Intrinsics.checkNotNullExpressionValue(masCardIconView, "masCardIconView");
            ImageDownloaderUtilKt.getIcon(masCardIconView, cardValidator.getCardImages("m").get("mas"));
            ImageView discoverCardIconView = (ImageView) _$_findCachedViewById(R.id.discoverCardIconView);
            Intrinsics.checkNotNullExpressionValue(discoverCardIconView, "discoverCardIconView");
            ImageDownloaderUtilKt.getIcon(discoverCardIconView, cardValidator.getCardImages("m").get("dnn"));
            ImageView dinersCardIconView = (ImageView) _$_findCachedViewById(R.id.dinersCardIconView);
            Intrinsics.checkNotNullExpressionValue(dinersCardIconView, "dinersCardIconView");
            ImageDownloaderUtilKt.getIcon(dinersCardIconView, cardValidator.getCardImages("m").get("din"));
            string = string + getString(R.string.payment_accepted_issuer_list_content);
        }
        ((LinearLayout) _$_findCachedViewById(R.id.creditCardSelectionLayout)).setContentDescription(string);
    }

    /* JADX INFO: compiled from: PaymentOptionsFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&J#\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H&J#\u0010\u000f\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\rJ$\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "isViewCompact", "", "compact", "", "onLaunchCreditFragmentFromPaymentOptions", "session", "Lcom/disney/wdpro/payments/models/Session;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onLaunchGiftFragmentFromPaymentOptions", "isSecRequired", "(Ljava/lang/Boolean;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onLaunchPaymentDetails", "onLaunchRewardsFragmentFromPaymentOptions", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "", "updatePaymentHeader", "title", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface PaymentOptionsNavigationListener extends DpayListener {
        void isViewCompact(boolean compact);

        void onLaunchCreditFragmentFromPaymentOptions(Session session, DisplayCard displayCard);

        void onLaunchGiftFragmentFromPaymentOptions(Boolean isSecRequired, DisplayCard displayCard);

        void onLaunchPaymentDetails();

        void onLaunchRewardsFragmentFromPaymentOptions(Boolean isSecRequired, DisplayCard displayCard);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String title);

        /* JADX INFO: compiled from: PaymentOptionsFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void onLaunchCreditFragmentFromPaymentOptions$default(PaymentOptionsNavigationListener paymentOptionsNavigationListener, Session session, DisplayCard displayCard, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromPaymentOptions");
                }
                if ((i & 2) != 0) {
                    displayCard = null;
                }
                paymentOptionsNavigationListener.onLaunchCreditFragmentFromPaymentOptions(session, displayCard);
            }

            public static /* synthetic */ void onLaunchGiftFragmentFromPaymentOptions$default(PaymentOptionsNavigationListener paymentOptionsNavigationListener, Boolean bool, DisplayCard displayCard, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchGiftFragmentFromPaymentOptions");
                }
                if ((i & 2) != 0) {
                    displayCard = null;
                }
                paymentOptionsNavigationListener.onLaunchGiftFragmentFromPaymentOptions(bool, displayCard);
            }

            public static /* synthetic */ void onLaunchRewardsFragmentFromPaymentOptions$default(PaymentOptionsNavigationListener paymentOptionsNavigationListener, Boolean bool, DisplayCard displayCard, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchRewardsFragmentFromPaymentOptions");
                }
                if ((i & 2) != 0) {
                    displayCard = null;
                }
                paymentOptionsNavigationListener.onLaunchRewardsFragmentFromPaymentOptions(bool, displayCard);
            }
        }
    }
}
