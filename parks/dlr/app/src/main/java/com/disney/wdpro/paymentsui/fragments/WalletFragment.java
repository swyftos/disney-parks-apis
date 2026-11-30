package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.WalletCardAdapter;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 <2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "inject", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lrm/s;", "_binding", "Lrm/s;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "walletAdapter", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "getWalletAdapter$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "setWalletAdapter$dpay_ui_release", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", PaymentsConstants.EXTRA_CREDIT_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "walletListener", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "", "isFullScreen", "Z", "getBinding", "()Lrm/s;", "binding", "Companion", "WalletListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n25#2,11:323\n52#2:337\n52#2:338\n774#3:334\n865#3,2:335\n774#3:339\n865#3,2:340\n774#3:342\n865#3,2:343\n1869#3,2:345\n*S KotlinDebug\n*F\n+ 1 WalletFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletFragment\n*L\n85#1:323,11\n295#1:337\n296#1:338\n289#1:334\n289#1:335,2\n209#1:339\n209#1:340,2\n211#1:342\n211#1:343,2\n220#1:345,2\n*E\n"})
public final class WalletFragment extends com.disney.wdpro.commons.f {

    @NotNull
    private static final String CUSTOM_TITLE_KEY = "CUSTOM_TITLE_KEY";

    @NotNull
    private static final String CUSTOM_WALLET_HEADER_KEY = "CUSTOM_WALLET_HEADER_KEY";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PENDING_NEW_REWARDS_CARD_KEY = "PENDING_NEW_REWARDS_CARD_KEY";

    @Nullable
    private rm.s _binding;
    private CreditCardEntryViewModel creditViewModel;
    private boolean isFullScreen;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    public WalletCardAdapter walletAdapter;
    private WalletListener walletListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000e\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$Companion;", "", "<init>", "()V", WalletFragment.PENDING_NEW_REWARDS_CARD_KEY, "", WalletFragment.CUSTOM_TITLE_KEY, WalletFragment.CUSTOM_WALLET_HEADER_KEY, "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "pendingNewRewardsCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "title", "walletHeader", "newInstanceFromWallet", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ WalletFragment newInstance$default(Companion companion, DisplayCard displayCard, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                displayCard = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.newInstance(displayCard, str, str2);
        }

        @NotNull
        public final WalletFragment newInstance(@Nullable DisplayCard pendingNewRewardsCard, @Nullable String title, @Nullable String walletHeader) {
            WalletFragment walletFragment = new WalletFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(WalletFragment.PENDING_NEW_REWARDS_CARD_KEY, pendingNewRewardsCard);
            bundle.putString(WalletFragment.CUSTOM_TITLE_KEY, title);
            bundle.putString(WalletFragment.CUSTOM_WALLET_HEADER_KEY, walletHeader);
            walletFragment.setArguments(bundle);
            return walletFragment;
        }

        @NotNull
        public final WalletFragment newInstanceFromWallet() {
            WalletFragment walletFragment = new WalletFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(PaymentsConstants.EXTRA_WALLET_NAV, true);
            walletFragment.setArguments(bundle);
            return walletFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0003H&J$\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001bH&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "updatePaymentHeader", "", "title", "", "navigateToEditCardFromWallet", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "navigateToAddBackupPayment", "pendingNewRewardsCard", "navigateToPaymentOptionsFromWallet", "navigateToPaymentCompactFromWalletAndCleanStack", "onLaunchPaymentDetails", "onLaunchEditDvicFragmentFromWallet", "navigateBack", "navigateToAddRewardsCardFromWallet", "navigateToEditRewardsCardFromWallet", "navigateToEditGiftCardFromWallet", "isViewCompact", "compact", "", "launchWalletConsentFlow", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WalletListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull WalletListener walletListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                WalletListener.super.onError(str, str2, th);
            }
        }

        void isViewCompact(boolean compact);

        void launchWalletConsentFlow();

        void navigateBack();

        void navigateToAddBackupPayment(@NotNull DisplayCard pendingNewRewardsCard, @NotNull String title);

        void navigateToAddRewardsCardFromWallet(@NotNull DisplayCard displayCard);

        void navigateToEditCardFromWallet(@NotNull DisplayCard displayCard);

        void navigateToEditGiftCardFromWallet(@NotNull DisplayCard displayCard);

        void navigateToEditRewardsCardFromWallet(@NotNull DisplayCard displayCard);

        void navigateToPaymentCompactFromWalletAndCleanStack();

        void navigateToPaymentOptionsFromWallet();

        void onLaunchEditDvicFragmentFromWallet();

        void onLaunchPaymentDetails();

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        void updatePaymentHeader(@NotNull String title);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardTypeEnum.values().length];
            try {
                iArr[CardTypeEnum.DVIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardTypeEnum.GIFT_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.s get_binding() {
        return this._binding;
    }

    private final void inject() {
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
        this.creditViewModel = (CreditCardEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(CreditCardEntryViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$3$0$0(WalletFragment walletFragment, DisplayCard displayCard) {
        CardDetails details;
        Intrinsics.checkNotNullParameter(displayCard, "it");
        WalletListener walletListener = walletFragment.walletListener;
        WalletListener walletListener2 = null;
        if (walletListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            walletListener = null;
        }
        walletListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentWalletEdit, MapsKt.emptyMap());
        CardTypeEnum type = displayCard.getDetails().getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            WalletListener walletListener3 = walletFragment.walletListener;
            if (walletListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener2 = walletListener3;
            }
            walletListener2.onLaunchEditDvicFragmentFromWallet();
        } else if (i == 2) {
            WalletListener walletListener4 = walletFragment.walletListener;
            if (walletListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener2 = walletListener4;
            }
            walletListener2.navigateToEditRewardsCardFromWallet(displayCard);
        } else if (i != 3) {
            PaymentViewModel paymentViewModel = walletFragment.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            DisplayCard displayCard2 = (DisplayCard) paymentViewModel.getDvicCard().getValue();
            if (Intrinsics.areEqual((displayCard2 == null || (details = displayCard2.getDetails()) == null) ? null : details.getCardToken(), displayCard.getDetails().getCardToken())) {
                WalletListener walletListener5 = walletFragment.walletListener;
                if (walletListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                } else {
                    walletListener2 = walletListener5;
                }
                walletListener2.onLaunchEditDvicFragmentFromWallet();
            } else {
                WalletListener walletListener6 = walletFragment.walletListener;
                if (walletListener6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                } else {
                    walletListener2 = walletListener6;
                }
                walletListener2.navigateToEditCardFromWallet(displayCard);
            }
        } else {
            WalletListener walletListener7 = walletFragment.walletListener;
            if (walletListener7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener2 = walletListener7;
            }
            walletListener2.navigateToEditGiftCardFromWallet(displayCard);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    public static final Unit onActivityCreated$lambda$3$0$1(WalletFragment walletFragment, rm.s sVar, boolean z) {
        WalletListener walletListener = walletFragment.walletListener;
        PaymentViewModel paymentViewModel = null;
        if (walletListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            walletListener = null;
        }
        walletListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentWalletSelectPayment, MapsKt.emptyMap());
        PaymentViewModel paymentViewModel2 = walletFragment.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel2 = null;
        }
        List list = (List) paymentViewModel2.getDisplayStoredValue().getValue();
        if (list == null || DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) list, IssuerNameEnum.SV) != 0) {
            sVar.selectCardButton.setEnabled(z);
        } else {
            PaymentViewModel paymentViewModel3 = walletFragment.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            List list2 = (List) paymentViewModel3.getDisplayCreditCards().getValue();
            if (list2 == null || !(!list2.isEmpty())) {
                PaymentViewModel paymentViewModel4 = walletFragment.paymentViewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                } else {
                    paymentViewModel = paymentViewModel4;
                }
                List list3 = (List) paymentViewModel.getWalletCards().getValue();
                if (list3 == null || !(!list3.isEmpty())) {
                    sVar.selectCardButton.setEnabled(false);
                } else {
                    sVar.selectCardButton.setEnabled(z);
                }
            } else {
                sVar.selectCardButton.setEnabled(z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$3$0$2(WalletFragment walletFragment, DisplayCard displayCard, RecyclerView recyclerView, DisplayCard displayCard2, DisplayCard displayCard3) {
        PaymentViewModel paymentViewModel;
        WalletListener walletListener = walletFragment.walletListener;
        WalletListener walletListener2 = null;
        if (walletListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            walletListener = null;
        }
        walletListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentWalletAddPayment, MapsKt.emptyMap());
        if (walletFragment.isFullScreen) {
            WalletListener walletListener3 = walletFragment.walletListener;
            if (walletListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener2 = walletListener3;
            }
            walletListener2.navigateToPaymentOptionsFromWallet();
        } else if (displayCard != null) {
            WalletListener walletListener4 = walletFragment.walletListener;
            if (walletListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener2 = walletListener4;
            }
            walletListener2.navigateToAddBackupPayment(displayCard, PaymentCopyTextKt.paymentCopy((Fragment) walletFragment, "payment_enter_backup_payment"));
        } else {
            PaymentViewModel paymentViewModel2 = walletFragment.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            paymentViewModel2.removeCreditCards();
            if (displayCard2 != null && displayCard2.getDetails().getType() == CardTypeEnum.CREDIT_CARD && !CardHelperKt.isExpired(displayCard2)) {
                PaymentViewModel paymentViewModel3 = walletFragment.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                } else {
                    paymentViewModel = paymentViewModel3;
                }
                PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard2, false, false, 6, null);
            }
            WalletListener walletListener5 = walletFragment.walletListener;
            if (walletListener5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener2 = walletListener5;
            }
            walletListener2.navigateToPaymentOptionsFromWallet();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3$0$3(WalletFragment walletFragment, DisplayCard displayCard, List list) {
        ArrayList arrayList;
        WalletCardAdapter walletAdapter$dpay_ui_release = walletFragment.getWalletAdapter$dpay_ui_release();
        if (displayCard == null) {
            Intrinsics.checkNotNull(list);
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DisplayCard) obj).getDetails().getType() != CardTypeEnum.DVIC) {
                    arrayList.add(obj);
                }
            }
        } else {
            Intrinsics.checkNotNull(list);
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                DisplayCard displayCard2 = (DisplayCard) obj2;
                if (displayCard2.getDetails().getType() != CardTypeEnum.REWARDS_CARD || displayCard2.getDetails().getType() != CardTypeEnum.DVIC || displayCard2.getDetails().getType() != CardTypeEnum.GIFT_CARD) {
                    arrayList.add(obj2);
                }
            }
        }
        walletAdapter$dpay_ui_release.setWalletCardList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3$0$4(RecyclerView recyclerView, WalletFragment walletFragment, List list) {
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            walletFragment.getWalletAdapter$dpay_ui_release().prependCardToList((DisplayCard) it.next());
        }
        DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(list);
        if (displayCard != null) {
            if (displayCard.getDetails().getType() == CardTypeEnum.CREDIT_CARD) {
                walletFragment.getWalletAdapter$dpay_ui_release().setSelectedWalletCreditCard(displayCard);
                return;
            } else if (displayCard.getDetails().getType() == CardTypeEnum.GIFT_CARD) {
                walletFragment.getWalletAdapter$dpay_ui_release().setSelectedWalletGiftCard(displayCard);
                return;
            } else {
                walletFragment.getWalletAdapter$dpay_ui_release().setSelectedWalletRewardsCard(displayCard);
                return;
            }
        }
        DisplayCard displayCard2 = (DisplayCard) CollectionsKt.firstOrNull(walletFragment.getWalletAdapter$dpay_ui_release().getWalletCardList());
        if (displayCard2 != null) {
            if (displayCard2.getDetails().getType() == CardTypeEnum.CREDIT_CARD) {
                walletFragment.getWalletAdapter$dpay_ui_release().setSelectedWalletCreditCard(displayCard2);
            } else if (displayCard2.getDetails().getType() == CardTypeEnum.GIFT_CARD) {
                walletFragment.getWalletAdapter$dpay_ui_release().setSelectedWalletGiftCard(displayCard2);
            } else {
                walletFragment.getWalletAdapter$dpay_ui_release().setSelectedWalletRewardsCard(displayCard2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    public static final void onActivityCreated$lambda$3$0$5(WalletFragment walletFragment, DisplayCard displayCard, View view) {
        PaymentViewModel paymentViewModel;
        String securityCode;
        DisplayCard selectedCreditCard = walletFragment.getWalletAdapter$dpay_ui_release().getSelectedCreditCard();
        DisplayCard selectedRewardsCard = walletFragment.getWalletAdapter$dpay_ui_release().getSelectedRewardsCard();
        WalletListener walletListener = null;
        if (selectedCreditCard != null) {
            WalletListener walletListener2 = walletFragment.walletListener;
            if (walletListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                walletListener2 = null;
            }
            walletListener2.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentWalletReviewPayment, MapsKt.emptyMap());
            if (walletFragment.isFullScreen) {
                PaymentViewModel paymentViewModel2 = walletFragment.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel2 = null;
                }
                paymentViewModel2.getDisplayCreditCards().removeObservers(walletFragment.getViewLifecycleOwner());
            }
            PaymentViewModel paymentViewModel3 = walletFragment.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            paymentViewModel3.removeCreditCards();
            boolean z = walletFragment.isFullScreen && selectedCreditCard.isCardOnFile() && CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired() && ((securityCode = selectedCreditCard.getDetails().getSecurityCode()) == null || securityCode.length() == 0);
            PaymentViewModel paymentViewModel4 = walletFragment.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            if (CardHelperKt.needBackupCard(paymentViewModel4, walletFragment.getWalletAdapter$dpay_ui_release().getSelectedCreditCard() == null)) {
                paymentViewModel = walletFragment.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                }
                paymentViewModel.addCreditCard(selectedCreditCard, !z, true);
            } else {
                PaymentViewModel paymentViewModel5 = walletFragment.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel5 = null;
                }
                if (!DoubleExtensionsKt.isNotPositive((Double) paymentViewModel5.remainingAmountToPay().getValue())) {
                    paymentViewModel = walletFragment.paymentViewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel = null;
                    }
                    paymentViewModel.addCreditCard(selectedCreditCard, !z, true);
                }
            }
            if (walletFragment.isFullScreen) {
                CreditCardEntryViewModel creditCardEntryViewModel = walletFragment.creditViewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_CREDIT_VIEWM);
                    creditCardEntryViewModel = null;
                }
                creditCardEntryViewModel.getCardToSave().setValue(selectedCreditCard);
            }
        }
        if (CardValidator.INSTANCE.getShouldShowWalletMerge()) {
            WalletListener walletListener3 = walletFragment.walletListener;
            if (walletListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener = walletListener3;
            }
            walletListener.launchWalletConsentFlow();
            return;
        }
        if (selectedRewardsCard != null) {
            WalletListener walletListener4 = walletFragment.walletListener;
            if (walletListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener = walletListener4;
            }
            walletListener.navigateToAddRewardsCardFromWallet(selectedRewardsCard);
            return;
        }
        if (displayCard == null) {
            WalletListener walletListener5 = walletFragment.walletListener;
            if (walletListener5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener = walletListener5;
            }
            walletListener.onLaunchPaymentDetails();
            return;
        }
        PaymentViewModel paymentViewModel6 = walletFragment.paymentViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel6 = null;
        }
        paymentViewModel6.removeAllRewardsCards();
        PaymentViewModel paymentViewModel7 = walletFragment.paymentViewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel7 = null;
        }
        paymentViewModel7.addStoredValueCard(displayCard);
        WalletListener walletListener6 = walletFragment.walletListener;
        if (walletListener6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
        } else {
            walletListener = walletListener6;
        }
        walletListener.navigateToPaymentCompactFromWalletAndCleanStack();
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

    @NotNull
    public final WalletCardAdapter getWalletAdapter$dpay_ui_release() {
        WalletCardAdapter walletCardAdapter = this.walletAdapter;
        if (walletCardAdapter != null) {
            return walletCardAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walletAdapter");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String strPaymentCopy;
        LinearLayout linearLayout;
        TextView textView;
        String strPaymentCopy2;
        String walletMergeLabel;
        rm.s sVar;
        TextView textView2;
        LinearLayout linearLayout2;
        String globalErrorByKey;
        rm.s sVar2;
        TextView textView3;
        Button button;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        String walletLogo;
        rm.s sVar3;
        ImageView imageView;
        RecyclerView recyclerView;
        LinearLayout linearLayout3;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        WalletListener parentFragment = getParentFragment();
        if (parentFragment == null) {
            if (!(requireActivity() instanceof WalletListener)) {
                throw new RuntimeException(getContext() + " must implement " + WalletListener.class.getSimpleName());
            }
            WalletListener walletListenerRequireActivity = requireActivity();
            if (walletListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener");
            }
            parentFragment = walletListenerRequireActivity;
        } else if (!(parentFragment instanceof WalletListener)) {
            throw new RuntimeException("Parent fragment must implement " + WalletListener.class.getSimpleName());
        }
        WalletListener walletListener = parentFragment;
        this.walletListener = walletListener;
        Bundle arguments = getArguments();
        if (arguments == null || (strPaymentCopy = arguments.getString(CUSTOM_TITLE_KEY)) == null) {
            strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_wallet_section_header");
        }
        walletListener.updatePaymentHeader(strPaymentCopy);
        Bundle arguments2 = getArguments();
        boolean z = false;
        boolean z2 = arguments2 != null ? arguments2.getBoolean(PaymentsConstants.EXTRA_WALLET_NAV) : false;
        this.isFullScreen = z2;
        if (z2) {
            rm.s sVar4 = get_binding();
            if (sVar4 != null && (linearLayout3 = sVar4.walletFragmentLayout) != null) {
                linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            }
            rm.s sVar5 = get_binding();
            if (sVar5 != null && (recyclerView = sVar5.walletRecyclerView) != null) {
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            }
        }
        Bundle arguments3 = getArguments();
        WalletListener walletListener2 = null;
        Serializable serializable = arguments3 != null ? arguments3.getSerializable(PENDING_NEW_REWARDS_CARD_KEY) : null;
        final DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        CardValidator cardValidator = CardValidator.INSTANCE;
        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
        if (contentCopyData != null && (walletLogo = ContentCopyHelperKt.getWalletLogo(contentCopyData)) != null && cardValidator.getFinancialSettingsHelper().getShowWallet() && (sVar3 = get_binding()) != null && (imageView = sVar3.walletLogo) != null) {
            ImageDownloaderUtilKt.getIcon(imageView, walletLogo);
        }
        rm.s sVar6 = get_binding();
        if (sVar6 != null && (textView6 = sVar6.walletReloadConfirmLabel) != null) {
            textView6.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_card_label"));
        }
        rm.s sVar7 = get_binding();
        if (sVar7 != null && (textView5 = sVar7.walletPartialFailureLabel) != null) {
            textView5.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_error_card_label"));
        }
        rm.s sVar8 = get_binding();
        if (sVar8 != null && (textView4 = sVar8.walletSelectionLabel) != null) {
            textView4.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_wallet_card_label"));
        }
        rm.s sVar9 = get_binding();
        if (sVar9 != null && (button = sVar9.selectCardButton) != null) {
            button.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_button_text"));
        }
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        if (contentCopyData2 != null && (globalErrorByKey = ContentCopyHelperKt.getGlobalErrorByKey(contentCopyData2, PaymentsConstants.WALLET_SELECT)) != null && (sVar2 = get_binding()) != null && (textView3 = sVar2.walletSelectionLabel) != null) {
            textView3.setText(globalErrorByKey);
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayCreditCards().getValue();
        if (list != null && list.isEmpty()) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            List list2 = (List) paymentViewModel2.getWalletCards().getValue();
            if (list2 != null && list2.isEmpty() && !cardValidator.getShouldShowWalletMerge()) {
                if (cardValidator.getWalletMergeFlowCompleted() || cardValidator.getWalletLookupError()) {
                    WalletListener walletListener3 = this.walletListener;
                    if (walletListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                    } else {
                        walletListener2 = walletListener3;
                    }
                    walletListener2.navigateToPaymentCompactFromWalletAndCleanStack();
                    return;
                }
                WalletListener walletListener4 = this.walletListener;
                if (walletListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                } else {
                    walletListener2 = walletListener4;
                }
                walletListener2.navigateToPaymentOptionsFromWallet();
                return;
            }
        }
        if (cardValidator.getWalletPartialError()) {
            rm.s sVar10 = get_binding();
            if (sVar10 != null && (linearLayout2 = sVar10.walletPartialFailureLayout) != null) {
                linearLayout2.setVisibility(0);
            }
            ContentCopyData contentCopyData3 = cardValidator.getContentCopyData();
            if (contentCopyData3 != null && (walletMergeLabel = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData3, PaymentsConstants.WALLET_RELOAD_PARTIAL_ERROR)) != null && (sVar = get_binding()) != null && (textView2 = sVar.walletPartialFailureLabel) != null) {
                textView2.setText(walletMergeLabel);
            }
        } else if (cardValidator.getWalletMergeFlowCompleted()) {
            cardValidator.setWalletMergeFlowCompleted(false);
            rm.s sVar11 = get_binding();
            if (sVar11 != null && (textView = sVar11.walletReloadConfirmLabel) != null) {
                ContentCopyData contentCopyData4 = cardValidator.getContentCopyData();
                if (contentCopyData4 == null || (strPaymentCopy2 = ContentCopyHelperKt.getWalletMergeLabel(contentCopyData4, PaymentsConstants.WALLET_RELOAD_CONFIRMATION)) == null) {
                    strPaymentCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_reload_wallet_card_label");
                }
                textView.setText(strPaymentCopy2);
            }
            rm.s sVar12 = get_binding();
            if (sVar12 != null && (linearLayout = sVar12.walletReloadIndicator) != null) {
                linearLayout.setVisibility(0);
            }
        }
        final rm.s sVar13 = get_binding();
        if (sVar13 != null) {
            final RecyclerView recyclerView2 = sVar13.walletRecyclerView;
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            Bundle arguments4 = getArguments();
            String string = arguments4 != null ? arguments4.getString(CUSTOM_WALLET_HEADER_KEY) : null;
            if (string == null) {
                string = "";
            }
            setWalletAdapter$dpay_ui_release(new WalletCardAdapter(string, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.g9
                public final Object invoke(Object obj) {
                    return WalletFragment.onActivityCreated$lambda$3$0$0(this.a, (DisplayCard) obj);
                }
            }, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.h9
                public final Object invoke(Object obj) {
                    return WalletFragment.onActivityCreated$lambda$3$0$1(this.a, sVar13, ((Boolean) obj).booleanValue());
                }
            }, new Function2() { // from class: com.disney.wdpro.paymentsui.fragments.i9
                public final Object invoke(Object obj, Object obj2) {
                    return WalletFragment.onActivityCreated$lambda$3$0$2(this.a, displayCard, recyclerView2, (DisplayCard) obj, (DisplayCard) obj2);
                }
            }));
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            paymentViewModel3.getWalletCards().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.j9
                public final void onChanged(Object obj) {
                    WalletFragment.onActivityCreated$lambda$3$0$3(this.a, displayCard, (List) obj);
                }
            });
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            paymentViewModel4.getDisplayCreditCards().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.k9
                public final void onChanged(Object obj) {
                    WalletFragment.onActivityCreated$lambda$3$0$4(recyclerView2, this, (List) obj);
                }
            });
            sVar13.selectCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.l9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletFragment.onActivityCreated$lambda$3$0$5(this.a, displayCard, view);
                }
            });
            recyclerView2.setAdapter(getWalletAdapter$dpay_ui_release());
        }
        WalletListener walletListener5 = this.walletListener;
        if (walletListener5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            walletListener5 = null;
        }
        walletListener5.isViewCompact(false);
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel5 = null;
        }
        List list3 = (List) paymentViewModel5.getWalletCards().getValue();
        int size = list3 != null ? list3.size() : 0;
        PaymentViewModel paymentViewModel6 = this.paymentViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel6 = null;
        }
        List list4 = (List) paymentViewModel6.getWalletCards().getValue();
        if (list4 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list4) {
                if (CardHelperKt.isExpired((DisplayCard) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 0) {
                z = true;
            }
        }
        boolean z3 = !z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        WalletListener walletListener6 = this.walletListener;
        if (walletListener6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
        } else {
            walletListener2 = walletListener6;
        }
        PaymentsAnalyticsExtensionsKt.trackAnalyticsWalletLanding(linkedHashMap, size, z3, walletListener2);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.s.c(inflater, container, false);
        rm.s sVar = get_binding();
        if (sVar != null) {
            return sVar.b();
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

    public final void setWalletAdapter$dpay_ui_release(@NotNull WalletCardAdapter walletCardAdapter) {
        Intrinsics.checkNotNullParameter(walletCardAdapter, "<set-?>");
        this.walletAdapter = walletCardAdapter;
    }
}
