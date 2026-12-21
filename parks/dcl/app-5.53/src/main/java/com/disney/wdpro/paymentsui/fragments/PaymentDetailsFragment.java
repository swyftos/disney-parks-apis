package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.CreditCardTileView;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentDetailsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\b\u0005*\u0001@\u0018\u00002\u00020\u00012\u00020\u0002:\u0001CB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ-\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0007¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010<\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "setUpView", "(Landroid/view/View;)V", "verifyAndLoadCards", "", "balanceDue", "adjustBalanceLabel", "(DLandroid/view/View;)V", "loadCards", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardsToBeUsed", "", "shouldDisplayAddPayBtn", "(Ljava/util/List;)Z", "needBackupCard", "()Z", "dvicOnClick", "Lcom/disney/wdpro/payments/models/Session;", "session", "card", "creditOnClick", "(Lcom/disney/wdpro/payments/models/Session;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "giftOnClick", "rewardsOnClick", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "inject", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "onPaymentDetailsNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "", "analyticsContextMap", "Ljava/util/Map;", "haveBackUp", "Z", "com/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$creditTileViewListener$1", "creditTileViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$creditTileViewListener$1;", "OnPaymentDetailsNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PaymentDetailsFragment extends BaseFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final PaymentDetailsFragment$creditTileViewListener$1 creditTileViewListener = new CreditCardTileView.TileViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$creditTileViewListener$1

        /* JADX INFO: compiled from: PaymentDetailsFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CardTypeEnum.values().length];
                try {
                    iArr[CardTypeEnum.DVIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CardTypeEnum.CREDIT_CARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CardTypeEnum.DEBIT_CARD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CardTypeEnum.GIFT_CARD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardTileView.TileViewListener
        public void onCardSummaryClicked(DisplayCard card) throws UninitializedPropertyAccessException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentDetailsFragment.OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.this$0.onPaymentDetailsNavigationListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentDetailsNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                onPaymentDetailsNavigationListener = null;
            }
            onPaymentDetailsNavigationListener.onUserEvent(PaymentsAnalyticsEvent.EditPaymentMethod);
            PaymentViewModel paymentViewModel2 = this.this$0.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            Session session = (Session) paymentViewModel.getSession().getValue();
            if (session != null) {
                PaymentDetailsFragment paymentDetailsFragment = this.this$0;
                CardTypeEnum type = card.getDetails().getType();
                if (type != null) {
                    Intrinsics.checkNotNullExpressionValue(type, "type");
                    int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i == 1) {
                        paymentDetailsFragment.dvicOnClick();
                        return;
                    }
                    if (i == 2 || i == 3) {
                        paymentDetailsFragment.creditOnClick(session, card);
                    } else if (i == 4) {
                        paymentDetailsFragment.giftOnClick(session, card);
                    } else {
                        if (i != 5) {
                            return;
                        }
                        paymentDetailsFragment.rewardsOnClick(session, card);
                    }
                }
            }
        }
    };
    private boolean haveBackUp;
    private OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    /* JADX INFO: compiled from: PaymentDetailsFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001f\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J$\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001dH&¨\u0006 "}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "isViewCompact", "", "compact", "", "navigateToEditGiftCardFromPaymentDetails", "isSecRequired", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "(Ljava/lang/Boolean;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "navigateToEditRewardsCardFromPaymentDetails", "navigateToPaymentOptionsFromEmptyPaymentDetails", "navigateToPaymentOptionsFromPaymentDetails", "navigateToWalletFragment", "navigateToWalletFragmentAndCleanStack", "onLaunchCreditFragmentFromCompact", "it", "Lcom/disney/wdpro/payments/models/Session;", "card", "onLaunchEditDvicFragmentFromDetails", "onReviewOrder", "onUserEvent", "editPaymentMethod", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "event", "contextMap", "", "", "updatePaymentHeader", "title", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentDetailsNavigationListener extends DpayListener {
        void isViewCompact(boolean compact);

        void navigateToEditGiftCardFromPaymentDetails(Boolean isSecRequired, DisplayCard displayCard);

        void navigateToEditRewardsCardFromPaymentDetails(Boolean isSecRequired, DisplayCard displayCard);

        void navigateToPaymentOptionsFromEmptyPaymentDetails();

        void navigateToPaymentOptionsFromPaymentDetails();

        void navigateToWalletFragment();

        void navigateToWalletFragmentAndCleanStack();

        void onLaunchCreditFragmentFromCompact(Session it, DisplayCard card);

        void onLaunchEditDvicFragmentFromDetails();

        void onReviewOrder();

        void onUserEvent(PaymentsAnalyticsEvent editPaymentMethod);

        void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap);

        void updatePaymentHeader(String title);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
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

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_payment_details, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityCreated(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        View view = getView();
        if (view != null) {
            setUpView(view);
        }
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.isViewCompact(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void inject() throws UninitializedPropertyAccessException {
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
        OnPaymentDetailsNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentDetailsNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentDetailsNavigationListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof OnPaymentDetailsNavigationListener) {
            OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListenerRequireActivity = requireActivity();
            if (onPaymentDetailsNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener");
            }
            parentFragment = onPaymentDetailsNavigationListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + OnPaymentDetailsNavigationListener.class.getSimpleName());
        }
        this.onPaymentDetailsNavigationListener = parentFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void setUpView(final View view) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.coverRemainingBalanceWithCreditCard$default(paymentViewModel, false, 1, null);
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getDisplayStoredValue().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentDetailsFragment.setUpView$lambda$1(this.f$0, view, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getDisplayCreditCards().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentDetailsFragment.setUpView$lambda$2(this.f$0, view, (List) obj);
            }
        });
        ((Button) view.findViewById(R.id.addPaymentButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                PaymentDetailsFragment.setUpView$lambda$3(this.f$0, view2);
            }
        });
        ((Button) view.findViewById(R.id.reviewOrderBtn)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                PaymentDetailsFragment.setUpView$lambda$4(this.f$0, view2);
            }
        });
        PaymentViewModel paymentViewModel4 = this.paymentViewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.remainingAmountToPay().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$$ExternalSyntheticLambda4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentDetailsFragment.setUpView$lambda$5(this.f$0, view, (Double) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getOrderTotalRemainingAmount().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$$ExternalSyntheticLambda5
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                PaymentDetailsFragment.setUpView$lambda$6(this.f$0, view, (Double) obj);
            }
        });
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener = onPaymentDetailsNavigationListener2;
        }
        String string = getString(R.string.payment_payment_details);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_payment_details)");
        onPaymentDetailsNavigationListener.updatePaymentHeader(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$1(PaymentDetailsFragment this$0, View view, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        PaymentViewModel paymentViewModel = this$0.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            this$0.verifyAndLoadCards(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$2(PaymentDetailsFragment this$0, View view, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        PaymentViewModel paymentViewModel = this$0.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            this$0.verifyAndLoadCards(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$3(PaymentDetailsFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this$0.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.AddPayment, MapsKt.emptyMap());
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this$0.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.navigateToPaymentOptionsFromPaymentDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$4(PaymentDetailsFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this$0.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.onReviewOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$5(PaymentDetailsFragment this$0, View view, Double it) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        this$0.verifyAndLoadCards(view);
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.adjustBalanceLabel(it.doubleValue(), view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void setUpView$lambda$6(PaymentDetailsFragment this$0, View view, Double it) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.adjustBalanceLabel(it.doubleValue(), view);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void verifyAndLoadCards(View view) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayCreditCards().getValue();
        if (list != null && list.isEmpty()) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel2 = null;
            }
            List list2 = (List) paymentViewModel2.getDisplayStoredValueCards$dpay_ui_release().getValue();
            if (list2 != null && list2.isEmpty()) {
                PaymentViewModel paymentViewModel3 = this.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel3 = null;
                }
                if (paymentViewModel3.shouldDisplayWalletFromPaymentDetails()) {
                    OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = this.onPaymentDetailsNavigationListener;
                    if (onPaymentDetailsNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                    } else {
                        onPaymentDetailsNavigationListener = onPaymentDetailsNavigationListener2;
                    }
                    onPaymentDetailsNavigationListener.navigateToWalletFragmentAndCleanStack();
                    return;
                }
                OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
                if (onPaymentDetailsNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                } else {
                    onPaymentDetailsNavigationListener = onPaymentDetailsNavigationListener3;
                }
                onPaymentDetailsNavigationListener.navigateToPaymentOptionsFromEmptyPaymentDetails();
                return;
            }
        }
        loadCards(view);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void adjustBalanceLabel(double balanceDue, View view) throws UninitializedPropertyAccessException {
        boolean z = true;
        if (balanceDue > 0.0d) {
            String string = getString(R.string.payment_amount_with_dollar_sign, new Object[]{Double.valueOf(balanceDue)});
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payme…_dollar_sign, balanceDue)");
            String string2 = getString(R.string.payment_you_still_have_remaining_to_pay, new Object[]{string});
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.payme…_to_pay, remainingAmount)");
            TextView textView = (TextView) view.findViewById(R.id.amountRemainingToPayMessage);
            SpannableString spannableString = new SpannableString(string2);
            spannableString.setSpan(new StyleSpan(1), 15, string.length() + 15, 18);
            textView.setText(spannableString);
            ((RelativeLayout) view.findViewById(R.id.addPaymentBtnLayout)).setVisibility(0);
            ((Button) view.findViewById(R.id.reviewOrderBtn)).setEnabled(false);
            return;
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (!paymentViewModel.getGiftCards().isEmpty()) {
            TextView textView2 = (TextView) view.findViewById(R.id.amountRemainingToPayMessage);
            SpannableString spannableString2 = new SpannableString(getString(R.string.payment_your_payments_cover_the_whole_order));
            spannableString2.setSpan(new StyleSpan(1), 0, 36, 18);
            textView2.setText(spannableString2);
        } else {
            ((TextView) view.findViewById(R.id.amountRemainingToPayMessage)).setVisibility(8);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.addPaymentBtnLayout);
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel3 = null;
        }
        List<DisplayCard> storedValueCards = paymentViewModel3.getStoredValueCards();
        PaymentViewModel paymentViewModel4 = this.paymentViewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
        } else {
            paymentViewModel2 = paymentViewModel4;
        }
        relativeLayout.setVisibility(shouldDisplayAddPayBtn(CollectionsKt.plus((Collection) storedValueCards, (Iterable) paymentViewModel2.getCreditCards())) ? 0 : 8);
        Button button = (Button) view.findViewById(R.id.reviewOrderBtn);
        if ((!needBackupCard() || !this.haveBackUp) && needBackupCard()) {
            z = false;
        }
        button.setEnabled(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void loadCards(View view) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        List<DisplayCard> storedValueCards = paymentViewModel.getStoredValueCards();
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel2 = null;
        }
        List<DisplayCard> listPlus = CollectionsKt.plus((Collection) storedValueCards, (Iterable) paymentViewModel2.getCreditCards());
        ((LinearLayout) view.findViewById(R.id.creditCardContainer)).removeAllViews();
        Iterator it = CollectionsKt.sortedWith(listPlus, new DisplayCardComparator()).iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            DisplayCard displayCard = (DisplayCard) it.next();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
            CreditCardTileView creditCardTileView = new CreditCardTileView(fragmentActivityRequireActivity, null);
            creditCardTileView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            if (displayCard.getDetails().getType() == CardTypeEnum.CREDIT_CARD && needBackupCard()) {
                i = 1;
            }
            boolean z = i;
            displayCard.getDetails().setBackup(z);
            this.haveBackUp = z;
            CreditCardTileView.updateView$default(creditCardTileView, displayCard, false, z, 2, null);
            creditCardTileView.setTileViewListener(this.creditTileViewListener);
            ((LinearLayout) view.findViewById(R.id.creditCardContainer)).addView(creditCardTileView);
        }
        ((RelativeLayout) view.findViewById(R.id.addPaymentBtnLayout)).setVisibility(shouldDisplayAddPayBtn(listPlus) ? 0 : 8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[ORIG_RETURN, RETURN] */
    private final boolean shouldDisplayAddPayBtn(List<DisplayCard> cardsToBeUsed) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel;
        int iHowManyOfWhatType;
        PaymentViewModel paymentViewModel2;
        int size;
        PaymentViewModel paymentViewModel3;
        PaymentViewModel paymentViewModel4;
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        PaymentViewModel paymentViewModel6 = null;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel5 = null;
        }
        Double d = (Double) paymentViewModel5.remainingAmountToPay().getValue();
        if (d != null && !DoubleExtensionsKt.isNotPositive(d)) {
            PaymentViewModel paymentViewModel7 = this.paymentViewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel7 = null;
            }
            int iHowManyOfWhatType2 = DisplayCardExtensionsKt.howManyOfWhatType((List) paymentViewModel7.getDisplayStoredValue().getValue(), IssuerNameEnum.GC);
            PaymentViewModel paymentViewModel8 = this.paymentViewModel;
            if (paymentViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel8 = null;
            }
            if (iHowManyOfWhatType2 >= paymentViewModel8.getCardCountLimit().getGift()) {
                PaymentViewModel paymentViewModel9 = this.paymentViewModel;
                if (paymentViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel9 = null;
                }
                if (paymentViewModel9.getCardCountLimit().getGift() == 0) {
                    paymentViewModel = this.paymentViewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        paymentViewModel = null;
                    }
                    iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType((List) paymentViewModel.getDisplayStoredValue().getValue(), IssuerNameEnum.SV);
                    paymentViewModel2 = this.paymentViewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        paymentViewModel2 = null;
                    }
                    if (iHowManyOfWhatType < paymentViewModel2.getCardCountLimit().getRewards()) {
                        size = cardsToBeUsed.size();
                        paymentViewModel3 = this.paymentViewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        } else {
                            paymentViewModel6 = paymentViewModel3;
                        }
                        if (size < paymentViewModel6.getCardCountLimit().getTotal()) {
                            return true;
                        }
                    } else {
                        paymentViewModel4 = this.paymentViewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            paymentViewModel4 = null;
                        }
                        if (paymentViewModel4.getCardCountLimit().getGift() == 0) {
                            size = cardsToBeUsed.size();
                            paymentViewModel3 = this.paymentViewModel;
                            if (paymentViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            } else {
                                paymentViewModel6 = paymentViewModel3;
                            }
                            if (size < paymentViewModel6.getCardCountLimit().getTotal()) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                paymentViewModel = this.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel = null;
                }
                iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType((List) paymentViewModel.getDisplayStoredValue().getValue(), IssuerNameEnum.SV);
                paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel2 = null;
                }
                if (iHowManyOfWhatType < paymentViewModel2.getCardCountLimit().getRewards()) {
                    size = cardsToBeUsed.size();
                    paymentViewModel3 = this.paymentViewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    } else {
                        paymentViewModel6 = paymentViewModel3;
                    }
                    if (size < paymentViewModel6.getCardCountLimit().getTotal()) {
                        return true;
                    }
                } else {
                    paymentViewModel4 = this.paymentViewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        paymentViewModel4 = null;
                    }
                    if (paymentViewModel4.getCardCountLimit().getGift() == 0) {
                        size = cardsToBeUsed.size();
                        paymentViewModel3 = this.paymentViewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        } else {
                            paymentViewModel6 = paymentViewModel3;
                        }
                        if (size < paymentViewModel6.getCardCountLimit().getTotal()) {
                            return true;
                        }
                    }
                }
            }
        }
        return needBackupCard() && !this.haveBackUp;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final boolean needBackupCard() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        List<DisplayCard> creditCards = paymentViewModel.getCreditCards();
        if (creditCards != null && !creditCards.isEmpty()) {
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel3 = null;
            }
            if (DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel3.getStoredValueCards(), IssuerNameEnum.SV) > 0 && CardValidator.INSTANCE.getFinancialSettingsHelper().getPayOnFulfillment()) {
                return true;
            }
        }
        PaymentViewModel paymentViewModel4 = this.paymentViewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
        } else {
            paymentViewModel2 = paymentViewModel4;
        }
        return DisplayCardExtensionsKt.howManyOfWhatType(paymentViewModel2.getStoredValueCards(), IssuerNameEnum.GC) > 0 && CardValidator.INSTANCE.getFinancialSettingsHelper().getGiftCardBackUpRequired();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void dvicOnClick() throws UninitializedPropertyAccessException {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, "DVICCard"));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.onLaunchEditDvicFragmentFromDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void creditOnClick(Session session, DisplayCard card) throws UninitializedPropertyAccessException {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, "CreditCard"));
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.isCardPresentInWallet(card)) {
            OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
            if (onPaymentDetailsNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            } else {
                onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
            }
            onPaymentDetailsNavigationListener2.navigateToWalletFragment();
            return;
        }
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener4 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener4;
        }
        onPaymentDetailsNavigationListener2.onLaunchCreditFragmentFromCompact(session, card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void giftOnClick(Session session, DisplayCard card) throws UninitializedPropertyAccessException {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, "GiftCard"));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.navigateToEditGiftCardFromPaymentDetails((Boolean) session.getFinancialSettings().get("REQUIRE_GIFT_CARD_EAN"), card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void rewardsOnClick(Session session, DisplayCard card) throws UninitializedPropertyAccessException {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, "RewardRedemptionCard"));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.navigateToEditRewardsCardFromPaymentDetails((Boolean) session.getFinancialSettings().get("REQUIRE_REWARDS_CARD_SECURITY_CODE"), card);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }
}
