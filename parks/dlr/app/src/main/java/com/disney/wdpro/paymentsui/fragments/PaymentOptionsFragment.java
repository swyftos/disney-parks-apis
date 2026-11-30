package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelperKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010#R\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0004\u0018\u0001058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;", "Lcom/disney/wdpro/commons/f;", "", "fromWallet", "<init>", "(Z)V", "", "setNavigationListener", "()V", "addDvicToOrder", "openAddCreditCard", "openAddGiftCard", "openAddRewardsCard", "showPaymentOptionsRemaining", "", "message", "showCardLimitWarningLabel", "(Ljava/lang/String;)V", "hideWarningLabel", "updateCreditCardIcons", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onActivityCreated", "(Landroid/os/Bundle;)V", "launchingCcForm", "Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "paymentOptionsNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "isFromWallet", "", "analyticsContextMap", "Ljava/util/Map;", "Lrm/p;", "_binding", "Lrm/p;", "getBinding", "()Lrm/p;", "binding", "Companion", "PaymentOptionsNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentOptionsFragment extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.p _binding;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final boolean isFromWallet;
    private boolean launchingCcForm;
    private PaymentOptionsNavigationListener paymentOptionsNavigationListener;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;", "isFromWallet", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PaymentOptionsFragment newInstance(boolean isFromWallet) {
            return new PaymentOptionsFragment(isFromWallet);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J#\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000fJ#\u0010\u0010\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u000fJ$\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000eH&J\b\u0010\u0018\u001a\u00020\u0003H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment$PaymentOptionsNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "updatePaymentHeader", "", "title", "", "onLaunchPaymentDetails", "onLaunchCreditFragmentFromPaymentOptions", PaymentsConstants.EXTRA_SESSION, "Lcom/disney/wdpro/payments/models/Session;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onLaunchGiftFragmentFromPaymentOptions", "isSecRequired", "", "(Ljava/lang/Boolean;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onLaunchRewardsFragmentFromPaymentOptions", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "isViewCompact", "compact", "launchWalletConsentFlow", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PaymentOptionsNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull PaymentOptionsNavigationListener paymentOptionsNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                PaymentOptionsNavigationListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void updatePaymentHeader(@NotNull PaymentOptionsNavigationListener paymentOptionsNavigationListener, @NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "title");
                PaymentOptionsNavigationListener.super.updatePaymentHeader(str);
            }
        }

        static /* synthetic */ void onLaunchCreditFragmentFromPaymentOptions$default(PaymentOptionsNavigationListener paymentOptionsNavigationListener, Session session, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromPaymentOptions");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            paymentOptionsNavigationListener.onLaunchCreditFragmentFromPaymentOptions(session, displayCard);
        }

        static /* synthetic */ void onLaunchGiftFragmentFromPaymentOptions$default(PaymentOptionsNavigationListener paymentOptionsNavigationListener, Boolean bool, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchGiftFragmentFromPaymentOptions");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            paymentOptionsNavigationListener.onLaunchGiftFragmentFromPaymentOptions(bool, displayCard);
        }

        static /* synthetic */ void onLaunchRewardsFragmentFromPaymentOptions$default(PaymentOptionsNavigationListener paymentOptionsNavigationListener, Boolean bool, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchRewardsFragmentFromPaymentOptions");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            paymentOptionsNavigationListener.onLaunchRewardsFragmentFromPaymentOptions(bool, displayCard);
        }

        void isViewCompact(boolean compact);

        void launchWalletConsentFlow();

        void onLaunchCreditFragmentFromPaymentOptions(@NotNull Session session, @Nullable DisplayCard displayCard);

        void onLaunchGiftFragmentFromPaymentOptions(@Nullable Boolean isSecRequired, @Nullable DisplayCard displayCard);

        void onLaunchPaymentDetails();

        void onLaunchRewardsFragmentFromPaymentOptions(@Nullable Boolean isSecRequired, @Nullable DisplayCard displayCard);

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        default void updatePaymentHeader(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    public PaymentOptionsFragment(boolean z) {
        this.isFromWallet = z;
    }

    private final void addDvicToOrder() {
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

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.p get_binding() {
        return this._binding;
    }

    private final void hideWarningLabel() {
        LinearLayout linearLayout;
        rm.p pVar = get_binding();
        if (pVar == null || (linearLayout = pVar.cardLimitWarningLayout) == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0(PaymentOptionsFragment paymentOptionsFragment, View view) {
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = null;
        if (CardValidator.INSTANCE.getShouldShowWalletMerge()) {
            PaymentOptionsNavigationListener paymentOptionsNavigationListener2 = paymentOptionsFragment.paymentOptionsNavigationListener;
            if (paymentOptionsNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            } else {
                paymentOptionsNavigationListener = paymentOptionsNavigationListener2;
            }
            paymentOptionsNavigationListener.launchWalletConsentFlow();
            return;
        }
        PaymentOptionsNavigationListener paymentOptionsNavigationListener3 = paymentOptionsFragment.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
        } else {
            paymentOptionsNavigationListener = paymentOptionsNavigationListener3;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(paymentOptionsFragment.analyticsContextMap, PaymentsAnalyticsEventKt.CREDIT_PAYMENT_TYPE));
        paymentOptionsFragment.openAddCreditCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(PaymentOptionsFragment paymentOptionsFragment, View view) {
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = paymentOptionsFragment.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(paymentOptionsFragment.analyticsContextMap, PaymentsAnalyticsEventKt.REWARDS_PAYMENT_TYPE));
        paymentOptionsFragment.openAddRewardsCard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$2(PaymentOptionsFragment paymentOptionsFragment, View view) {
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = paymentOptionsFragment.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(paymentOptionsFragment.analyticsContextMap, PaymentsAnalyticsEventKt.GIFT_PAYMENT_TYPE));
        paymentOptionsFragment.openAddGiftCard();
    }

    private final void openAddCreditCard() {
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
            PaymentOptionsNavigationListener.onLaunchCreditFragmentFromPaymentOptions$default(paymentOptionsNavigationListener, session, null, 2, null);
        }
    }

    private final void openAddGiftCard() {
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
            PaymentOptionsNavigationListener.onLaunchGiftFragmentFromPaymentOptions$default(paymentOptionsNavigationListener, (Boolean) session.getFinancialSettings().get(FinancialSettingsHelperKt.REQUIRE_GIFT_CARD_EAN), null, 2, null);
        }
    }

    private final void openAddRewardsCard() {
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
            PaymentOptionsNavigationListener.onLaunchRewardsFragmentFromPaymentOptions$default(paymentOptionsNavigationListener, (Boolean) session.getFinancialSettings().get(FinancialSettingsHelperKt.REQUIRE_REWARDS_CARD_SECURITY_CODE), null, 2, null);
        }
    }

    private final void setNavigationListener() {
        PaymentOptionsNavigationListener parentFragment = getParentFragment();
        if (!(parentFragment instanceof PaymentOptionsNavigationListener)) {
            throw new RuntimeException("Parent fragment must implement onPaymentCheckoutNavigationListener");
        }
        this.paymentOptionsNavigationListener = parentFragment;
    }

    private final void showCardLimitWarningLabel(String message) {
        LinearLayout linearLayout;
        TextView textView;
        rm.p pVar = get_binding();
        if (pVar == null || (linearLayout = pVar.cardLimitWarningLayout) == null) {
            return;
        }
        linearLayout.setVisibility(0);
        rm.p pVar2 = get_binding();
        if (pVar2 == null || (textView = pVar2.cardLimitWarningLabel) == null) {
            return;
        }
        textView.setText(message);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    private final void showPaymentOptionsRemaining() {
        rm.p pVar;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        rm.p pVar2;
        LinearLayout linearLayout4;
        TextView textView;
        ContentCopyData contentCopyData;
        String sVCardContentByKey;
        LinearLayout linearLayout5;
        rm.p pVar3;
        LinearLayout linearLayout6;
        LinearLayout linearLayout7;
        int i;
        ImageView imageView;
        LinearLayout linearLayout8;
        int i2;
        ImageView imageView2;
        LinearLayout linearLayout9;
        int i3;
        LinearLayout linearLayout10;
        PaymentViewModel paymentViewModel = this.viewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.Companion cardCountLimit = paymentViewModel.getCardCountLimit();
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        List listEmptyList = (List) paymentViewModel3.getDisplayCreditCards().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        List listEmptyList2 = (List) paymentViewModel4.getDisplayStoredValue().getValue();
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        IssuerNameEnum issuerNameEnum = IssuerNameEnum.GC;
        int iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) listEmptyList2, issuerNameEnum);
        int iHowManyOfWhatType2 = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) listEmptyList2, IssuerNameEnum.SV);
        boolean z = cardCountLimit.getSvTotalTypes() > 1;
        PaymentOptionsNavigationListener paymentOptionsNavigationListener = this.paymentOptionsNavigationListener;
        if (paymentOptionsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            paymentOptionsNavigationListener = null;
        }
        paymentOptionsNavigationListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_a_payment_option"));
        rm.p pVar4 = get_binding();
        if (pVar4 != null && (linearLayout10 = pVar4.dvicCardSelectionLayout) != null) {
            linearLayout10.setVisibility(8);
        }
        rm.p pVar5 = get_binding();
        if (pVar5 != null && (linearLayout9 = pVar5.creditCardSelectionLayout) != null) {
            if (listEmptyList.size() < cardCountLimit.getCredit()) {
                updateCreditCardIcons();
                i3 = 0;
            } else {
                PaymentViewModel paymentViewModel5 = this.viewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    paymentViewModel2 = paymentViewModel5;
                }
                if (paymentViewModel2.isUserLoggedIn() && this.isFromWallet) {
                    updateCreditCardIcons();
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            linearLayout9.setVisibility(i3);
        }
        rm.p pVar6 = get_binding();
        if (pVar6 != null && (linearLayout8 = pVar6.giftCardSelectionLayout) != null) {
            if (iHowManyOfWhatType >= cardCountLimit.getGift() || !(z || iHowManyOfWhatType2 == 0)) {
                i2 = 8;
            } else {
                rm.p pVar7 = get_binding();
                if (pVar7 != null && (imageView2 = pVar7.giftCardIconView) != null) {
                    ImageDownloaderUtilKt.getIcon(imageView2, CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.GC));
                }
                i2 = 0;
            }
            linearLayout8.setVisibility(i2);
        }
        rm.p pVar8 = get_binding();
        if (pVar8 != null && (linearLayout7 = pVar8.rewardsCardSelectionLayout) != null) {
            if (iHowManyOfWhatType2 >= cardCountLimit.getRewards() || !(z || iHowManyOfWhatType == 0)) {
                i = 8;
            } else {
                rm.p pVar9 = get_binding();
                if (pVar9 != null && (imageView = pVar9.rewardsCardIconView) != null) {
                    ImageDownloaderUtilKt.getIcon(imageView, CardValidator.INSTANCE.getCardImages("m").get("REWARDS_CARD"));
                }
                i = 0;
            }
            linearLayout7.setVisibility(i);
        }
        rm.p pVar10 = get_binding();
        if (pVar10 == null || (linearLayout5 = pVar10.giftCardSelectionLayout) == null || linearLayout5.getVisibility() != 0 || (pVar3 = get_binding()) == null || (linearLayout6 = pVar3.rewardsCardSelectionLayout) == null || linearLayout6.getVisibility() != 8 || cardCountLimit.getRewards() == 0 || z) {
            rm.p pVar11 = get_binding();
            if (pVar11 == null || (linearLayout3 = pVar11.giftCardSelectionLayout) == null || linearLayout3.getVisibility() != 8 || (pVar2 = get_binding()) == null || (linearLayout4 = pVar2.rewardsCardSelectionLayout) == null || linearLayout4.getVisibility() != 0 || cardCountLimit.getGift() == 0 || z) {
                rm.p pVar12 = get_binding();
                if ((pVar12 == null || (linearLayout2 = pVar12.giftCardSelectionLayout) == null || linearLayout2.getVisibility() != 8) && ((pVar = get_binding()) == null || (linearLayout = pVar.rewardsCardSelectionLayout) == null || linearLayout.getVisibility() != 8)) {
                    hideWarningLabel();
                } else if (cardCountLimit.getRewards() <= iHowManyOfWhatType2) {
                    if (z) {
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        showCardLimitWarningLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_sv_card_limit_reached_can_mix"));
                    } else {
                        Context contextRequireContext2 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        showCardLimitWarningLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_sv_card_limit_reached"));
                    }
                } else if (cardCountLimit.getGift() > iHowManyOfWhatType) {
                    hideWarningLabel();
                } else if (z) {
                    Context contextRequireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    showCardLimitWarningLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext3, "payment_gift_card_limit_reached_can_mix"));
                } else {
                    Context contextRequireContext4 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    showCardLimitWarningLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext4, "payment_gift_card_limit_reached"));
                }
            } else {
                Context contextRequireContext5 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                showCardLimitWarningLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext5, "payment_sv_card_mix_error"));
            }
        } else {
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            showCardLimitWarningLabel(PaymentCopyTextKt.paymentCopy(contextRequireContext6, "payment_gift_card_mix_error"));
        }
        rm.p pVar13 = get_binding();
        if (pVar13 == null || (textView = pVar13.giftCardSummaryHint) == null || (contentCopyData = CardValidator.INSTANCE.getContentCopyData()) == null || (sVCardContentByKey = ContentCopyHelperKt.getSVCardContentByKey(contentCopyData, PaymentsConstants.TENDER_DESCRIPTION, issuerNameEnum)) == null) {
            return;
        }
        textView.setText(sVCardContentByKey);
        textView.setVisibility(0);
    }

    private final void updateCreditCardIcons() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        LinearLayout linearLayout;
        IssuerNameEnum issuerNameEnumFromValue;
        String strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_credit_header_content");
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getClientSettingsHelper().isIssuerRestricted()) {
            rm.p pVar = get_binding();
            LinearLayout linearLayout2 = pVar != null ? pVar.cardLogoLayout : null;
            List<String> acceptedIssuers = cardValidator.getClientSettingsHelper().getAcceptedIssuers();
            int childCount = linearLayout2 != null ? linearLayout2.getChildCount() : 0;
            if (childCount >= 0) {
                int i = 0;
                while (true) {
                    if (i < acceptedIssuers.size()) {
                        if (Intrinsics.areEqual(acceptedIssuers.get(i), PaymentsConstants.DVIS)) {
                            issuerNameEnumFromValue = IssuerNameEnum.VIS;
                        } else {
                            String upperCase = acceptedIssuers.get(i).toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            issuerNameEnumFromValue = IssuerNameEnum.fromValue(upperCase);
                        }
                        String creditCardIssuer = CardHelperKt.getCreditCardIssuer(issuerNameEnumFromValue, Boolean.valueOf(Intrinsics.areEqual(acceptedIssuers.get(i), PaymentsConstants.DVIS)));
                        if (creditCardIssuer != null) {
                            Context contextRequireContext = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            strPaymentCopy = ((Object) strPaymentCopy) + StringsKt.replace$default(PaymentCopyTextKt.paymentCopy(contextRequireContext, creditCardIssuer), PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_registered_symbol"), "", false, 4, (Object) null) + ",";
                        }
                        View childAt = linearLayout2 != null ? linearLayout2.getChildAt(i) : null;
                        ImageView imageView7 = childAt instanceof ImageView ? (ImageView) childAt : null;
                        if (imageView7 != null) {
                            ImageDownloaderUtilKt.getIcon(imageView7, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(i)));
                        }
                    } else {
                        View childAt2 = linearLayout2 != null ? linearLayout2.getChildAt(i) : null;
                        ImageView imageView8 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                        if (imageView8 != null) {
                            ImageDownloaderUtilKt.getIcon(imageView8, CardValidator.INSTANCE.getCardImages("m").get(acceptedIssuers.get(0)));
                        }
                        View childAt3 = linearLayout2 != null ? linearLayout2.getChildAt(i) : null;
                        ImageView imageView9 = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                        if (imageView9 != null) {
                            imageView9.setVisibility(4);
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
            rm.p pVar2 = get_binding();
            if (pVar2 != null && (imageView6 = pVar2.disVisaCardIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView6, cardValidator.getCardImages("m").get(PaymentsConstants.DVIS));
            }
            rm.p pVar3 = get_binding();
            if (pVar3 != null && (imageView5 = pVar3.visaCardIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView5, cardValidator.getCardImages("m").get(PaymentsConstants.VIS));
            }
            rm.p pVar4 = get_binding();
            if (pVar4 != null && (imageView4 = pVar4.amxCardIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView4, cardValidator.getCardImages("m").get(PaymentsConstants.AMX));
            }
            rm.p pVar5 = get_binding();
            if (pVar5 != null && (imageView3 = pVar5.masCardIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView3, cardValidator.getCardImages("m").get(PaymentsConstants.MAS));
            }
            rm.p pVar6 = get_binding();
            if (pVar6 != null && (imageView2 = pVar6.discoverCardIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView2, cardValidator.getCardImages("m").get(PaymentsConstants.DNN));
            }
            rm.p pVar7 = get_binding();
            if (pVar7 != null && (imageView = pVar7.dinersCardIconView) != null) {
                ImageDownloaderUtilKt.getIcon(imageView, cardValidator.getCardImages("m").get(PaymentsConstants.DIN));
            }
            strPaymentCopy = ((Object) strPaymentCopy) + PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_accepted_issuer_list_content");
        }
        rm.p pVar8 = get_binding();
        if (pVar8 == null || (linearLayout = pVar8.creditCardSelectionLayout) == null) {
            return;
        }
        linearLayout.setContentDescription(strPaymentCopy);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        this.viewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
        setNavigationListener();
        rm.p pVar = get_binding();
        if (pVar != null && (textView9 = pVar.cardLimitWarningLabel) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView9.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_gift_card_limit_reached"));
        }
        rm.p pVar2 = get_binding();
        if (pVar2 != null && (textView8 = pVar2.creditCardSummaryDescription) != null) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView8.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_credit_header"));
        }
        rm.p pVar3 = get_binding();
        if (pVar3 != null && (textView7 = pVar3.giftCardSummaryDescription) != null) {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            textView7.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext3, "payment_disney_gift_card"));
        }
        rm.p pVar4 = get_binding();
        if (pVar4 != null && (textView6 = pVar4.giftCardSummaryHint) != null) {
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            textView6.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext4, "payment_gc_multi_card_copy"));
        }
        rm.p pVar5 = get_binding();
        if (pVar5 != null && (textView5 = pVar5.rewardsCardSummaryDescription) != null) {
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            textView5.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext5, "payment_rewards_card"));
        }
        rm.p pVar6 = get_binding();
        if (pVar6 != null && (textView4 = pVar6.dvicCardSummaryDescription) != null) {
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            textView4.setText(PaymentCopyTextKt.paymentCopyAsHtml(contextRequireContext6, "payment_save_dvic_header", new Object[0]));
        }
        rm.p pVar7 = get_binding();
        if (pVar7 != null && (textView3 = pVar7.creditCardSummaryDescription) != null) {
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            textView3.setContentDescription(PaymentCopyTextKt.paymentCopy(contextRequireContext7, "payment_credit_header_content"));
        }
        rm.p pVar8 = get_binding();
        if (pVar8 != null && (textView2 = pVar8.giftCardSummaryDescription) != null) {
            Context contextRequireContext8 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
            textView2.setContentDescription(PaymentCopyTextKt.paymentCopy(contextRequireContext8, "payment_disney_gift_card_content"));
        }
        rm.p pVar9 = get_binding();
        if (pVar9 != null && (textView = pVar9.rewardsCardSummaryDescription) != null) {
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            textView.setContentDescription(PaymentCopyTextKt.paymentCopy(contextRequireContext9, "payment_rewards_card_content"));
        }
        rm.p pVar10 = get_binding();
        if (pVar10 != null && (linearLayout3 = pVar10.creditCardSelectionLayout) != null) {
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.q8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOptionsFragment.onActivityCreated$lambda$0(this.a, view);
                }
            });
        }
        rm.p pVar11 = get_binding();
        if (pVar11 != null && (linearLayout2 = pVar11.rewardsCardOuterLayout) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.r8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOptionsFragment.onActivityCreated$lambda$1(this.a, view);
                }
            });
        }
        rm.p pVar12 = get_binding();
        if (pVar12 != null && (linearLayout = pVar12.giftCardSelectionLayout) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.s8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentOptionsFragment.onActivityCreated$lambda$2(this.a, view);
                }
            });
        }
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
        if (this.launchingCcForm) {
            return;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getShouldShowWalletMerge()) {
            return;
        }
        if (cardValidator.getWalletMergeFlowCompleted() || cardValidator.getWalletLookupError()) {
            this.launchingCcForm = true;
            cardValidator.setWalletMergeFlowCompleted(false);
            openAddCreditCard();
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.p.c(inflater, container, false);
        rm.p pVar = get_binding();
        if (pVar != null) {
            return pVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }
}
