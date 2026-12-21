package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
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
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 52\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "", "inject", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "walletAdapter", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "getWalletAdapter$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "setWalletAdapter$dpay_ui_release", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "walletListener", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "", "isFullScreen", "Z", "Companion", "WalletListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WalletFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private CreditCardEntryViewModel creditViewModel;
    private boolean isFullScreen;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    public WalletCardAdapter walletAdapter;
    private WalletListener walletListener;

    /* JADX INFO: compiled from: WalletFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "", "title", "", "updatePaymentHeader", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "navigateToEditCardFromWallet", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "pendingNewRewardsCard", "navigateToAddBackupPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "navigateToPaymentOptionsFromWallet", "()V", "navigateToPaymentCompactFromWalletAndCleanStack", "onLaunchPaymentDetails", "onLaunchEditDvicFragmentFromWallet", "navigateToAddRewardsCardFromWallet", "navigateToEditRewardsCardFromWallet", "", "compact", "isViewCompact", "(Z)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface WalletListener extends DpayListener {
        void isViewCompact(boolean compact);

        void navigateToAddBackupPayment(DisplayCard pendingNewRewardsCard, String title);

        void navigateToAddRewardsCardFromWallet(DisplayCard displayCard);

        void navigateToEditCardFromWallet(DisplayCard displayCard);

        void navigateToEditRewardsCardFromWallet(DisplayCard displayCard);

        void navigateToPaymentCompactFromWalletAndCleanStack();

        void navigateToPaymentOptionsFromWallet();

        void onLaunchEditDvicFragmentFromWallet();

        void onLaunchPaymentDetails();

        void updatePaymentHeader(String title);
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
    public final WalletCardAdapter getWalletAdapter$dpay_ui_release() throws UninitializedPropertyAccessException {
        WalletCardAdapter walletCardAdapter = this.walletAdapter;
        if (walletCardAdapter != null) {
            return walletCardAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walletAdapter");
        return null;
    }

    public final void setWalletAdapter$dpay_ui_release(WalletCardAdapter walletCardAdapter) {
        Intrinsics.checkNotNullParameter(walletCardAdapter, "<set-?>");
        this.walletAdapter = walletCardAdapter;
    }

    /* JADX INFO: compiled from: WalletFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$Companion;", "", "()V", "CUSTOM_TITLE_KEY", "", "CUSTOM_WALLET_HEADER_KEY", "PENDING_NEW_REWARDS_CARD_KEY", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "pendingNewRewardsCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "title", "walletHeader", "newInstanceFromWallet", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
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

        public final WalletFragment newInstance(DisplayCard pendingNewRewardsCard, String title, String walletHeader) {
            WalletFragment walletFragment = new WalletFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("PENDING_NEW_REWARDS_CARD_KEY", pendingNewRewardsCard);
            bundle.putString("CUSTOM_TITLE_KEY", title);
            bundle.putString("CUSTOM_WALLET_HEADER_KEY", walletHeader);
            walletFragment.setArguments(bundle);
            return walletFragment;
        }

        public final WalletFragment newInstanceFromWallet() {
            WalletFragment walletFragment = new WalletFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("navigateFromWallet", true);
            walletFragment.setArguments(bundle);
            return walletFragment;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return getLayoutInflater().inflate(R.layout.fragment_wallet, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityCreated(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        String string;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        WalletListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof WalletListener)) {
                throw new RuntimeException("Parent fragment must implement " + WalletListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof WalletListener) {
            WalletListener walletListenerRequireActivity = requireActivity();
            if (walletListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener");
            }
            parentFragment = walletListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + WalletListener.class.getSimpleName());
        }
        WalletListener walletListener = parentFragment;
        this.walletListener = walletListener;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("CUSTOM_TITLE_KEY")) == null) {
            string = getString(R.string.payment_wallet_section_header);
        }
        Intrinsics.checkNotNullExpressionValue(string, "arguments?.getString(CUS…nt_wallet_section_header)");
        walletListener.updatePaymentHeader(string);
        Bundle arguments2 = getArguments();
        boolean z = arguments2 != null ? arguments2.getBoolean("navigateFromWallet") : false;
        this.isFullScreen = z;
        if (z) {
            ((LinearLayout) _$_findCachedViewById(R.id.walletFragmentLayout)).setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            _$_findCachedViewById(R.id.walletRecyclerView).setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        }
        Bundle arguments3 = getArguments();
        WalletListener walletListener2 = null;
        Serializable serializable = arguments3 != null ? arguments3.getSerializable("PENDING_NEW_REWARDS_CARD_KEY") : null;
        final DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        final View view = getView();
        if (view != null) {
            final RecyclerView recyclerViewFindViewById = view.findViewById(R.id.walletRecyclerView);
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(recyclerViewFindViewById.getContext()));
            Bundle arguments4 = getArguments();
            String string2 = arguments4 != null ? arguments4.getString("CUSTOM_WALLET_HEADER_KEY") : null;
            if (string2 == null) {
                string2 = "";
            }
            setWalletAdapter$dpay_ui_release(new WalletCardAdapter(string2, new Function1<DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.WalletFragment$onActivityCreated$1$1$1

                /* JADX INFO: compiled from: WalletFragment.kt */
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
                            iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DisplayCard displayCard2) throws UninitializedPropertyAccessException {
                    invoke2(displayCard2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DisplayCard it) throws UninitializedPropertyAccessException {
                    CardDetails details;
                    Intrinsics.checkNotNullParameter(it, "it");
                    CardTypeEnum type = it.getDetails().getType();
                    int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    WalletFragment.WalletListener walletListener3 = null;
                    if (i == 1) {
                        WalletFragment.WalletListener walletListener4 = this.this$0.walletListener;
                        if (walletListener4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                        } else {
                            walletListener3 = walletListener4;
                        }
                        walletListener3.onLaunchEditDvicFragmentFromWallet();
                        return;
                    }
                    if (i != 2) {
                        PaymentViewModel paymentViewModel = this.this$0.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            paymentViewModel = null;
                        }
                        DisplayCard displayCard2 = (DisplayCard) paymentViewModel.getDvicCard().getValue();
                        if (Intrinsics.areEqual((displayCard2 == null || (details = displayCard2.getDetails()) == null) ? null : details.getCardToken(), it.getDetails().getCardToken())) {
                            WalletFragment.WalletListener walletListener5 = this.this$0.walletListener;
                            if (walletListener5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                            } else {
                                walletListener3 = walletListener5;
                            }
                            walletListener3.onLaunchEditDvicFragmentFromWallet();
                            return;
                        }
                        WalletFragment.WalletListener walletListener6 = this.this$0.walletListener;
                        if (walletListener6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                        } else {
                            walletListener3 = walletListener6;
                        }
                        walletListener3.navigateToEditCardFromWallet(it);
                        return;
                    }
                    WalletFragment.WalletListener walletListener7 = this.this$0.walletListener;
                    if (walletListener7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                    } else {
                        walletListener3 = walletListener7;
                    }
                    walletListener3.navigateToEditRewardsCardFromWallet(it);
                }
            }, new Function1<Boolean, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.WalletFragment$onActivityCreated$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws UninitializedPropertyAccessException {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void invoke(boolean z2) throws UninitializedPropertyAccessException {
                    PaymentViewModel paymentViewModel = this.this$0.paymentViewModel;
                    PaymentViewModel paymentViewModel2 = null;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        paymentViewModel = null;
                    }
                    List list = (List) paymentViewModel.getDisplayStoredValue().getValue();
                    if (list != null && DisplayCardExtensionsKt.howManyOfWhatType(list, IssuerNameEnum.SV) == 0) {
                        PaymentViewModel paymentViewModel3 = this.this$0.paymentViewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            paymentViewModel3 = null;
                        }
                        List list2 = (List) paymentViewModel3.getDisplayCreditCards().getValue();
                        if (list2 == null || !(!list2.isEmpty())) {
                            PaymentViewModel paymentViewModel4 = this.this$0.paymentViewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            } else {
                                paymentViewModel2 = paymentViewModel4;
                            }
                            List list3 = (List) paymentViewModel2.getWalletCards().getValue();
                            if (list3 == null || !(!list3.isEmpty())) {
                                ((Button) view.findViewById(R.id.selectCardButton)).setEnabled(false);
                                return;
                            }
                        }
                        ((Button) view.findViewById(R.id.selectCardButton)).setEnabled(z2);
                        return;
                    }
                    ((Button) view.findViewById(R.id.selectCardButton)).setEnabled(z2);
                }
            }, new Function2<DisplayCard, DisplayCard, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.WalletFragment$onActivityCreated$1$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(DisplayCard displayCard2, DisplayCard displayCard3) throws UninitializedPropertyAccessException {
                    invoke2(displayCard2, displayCard3);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DisplayCard displayCard2, DisplayCard displayCard3) throws UninitializedPropertyAccessException {
                    Unit unit;
                    PaymentViewModel paymentViewModel;
                    WalletFragment.WalletListener walletListener3 = null;
                    if (this.this$0.isFullScreen) {
                        WalletFragment.WalletListener walletListener4 = this.this$0.walletListener;
                        if (walletListener4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                        } else {
                            walletListener3 = walletListener4;
                        }
                        walletListener3.navigateToPaymentOptionsFromWallet();
                        return;
                    }
                    DisplayCard displayCard4 = displayCard;
                    if (displayCard4 != null) {
                        WalletFragment walletFragment = this.this$0;
                        WalletFragment.WalletListener walletListener5 = walletFragment.walletListener;
                        if (walletListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                            walletListener5 = null;
                        }
                        String string3 = walletFragment.getString(R.string.payment_enter_backup_payment);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.payment_enter_backup_payment)");
                        walletListener5.navigateToAddBackupPayment(displayCard4, string3);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        WalletFragment walletFragment2 = this.this$0;
                        PaymentViewModel paymentViewModel2 = walletFragment2.paymentViewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            paymentViewModel2 = null;
                        }
                        paymentViewModel2.removeCreditCards();
                        if (displayCard2 != null && displayCard2.getDetails().getType() == CardTypeEnum.CREDIT_CARD && !CardHelperKt.isExpired(displayCard2)) {
                            PaymentViewModel paymentViewModel3 = walletFragment2.paymentViewModel;
                            if (paymentViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                                paymentViewModel = null;
                            } else {
                                paymentViewModel = paymentViewModel3;
                            }
                            PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard2, false, false, 6, null);
                        }
                        WalletFragment.WalletListener walletListener6 = walletFragment2.walletListener;
                        if (walletListener6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                        } else {
                            walletListener3 = walletListener6;
                        }
                        walletListener3.navigateToPaymentOptionsFromWallet();
                    }
                }
            }));
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            paymentViewModel.getWalletCards().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.WalletFragment$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    WalletFragment.onActivityCreated$lambda$10$lambda$9$lambda$1(this.f$0, displayCard, (List) obj);
                }
            });
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.getDisplayCreditCards().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.WalletFragment$$ExternalSyntheticLambda1
                public final void onChanged(Object obj) {
                    WalletFragment.onActivityCreated$lambda$10$lambda$9$lambda$6(recyclerViewFindViewById, this, (List) obj);
                }
            });
            ((Button) view.findViewById(R.id.selectCardButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.WalletFragment$$ExternalSyntheticLambda2
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    WalletFragment.onActivityCreated$lambda$10$lambda$9$lambda$8(this.f$0, displayCard, view2);
                }
            });
            recyclerViewFindViewById.setAdapter(getWalletAdapter$dpay_ui_release());
        }
        WalletListener walletListener3 = this.walletListener;
        if (walletListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
        } else {
            walletListener2 = walletListener3;
        }
        walletListener2.isViewCompact(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onActivityCreated$lambda$10$lambda$9$lambda$1(WalletFragment this$0, DisplayCard displayCard, List displayCardList) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        WalletCardAdapter walletAdapter$dpay_ui_release = this$0.getWalletAdapter$dpay_ui_release();
        if (displayCard == null) {
            Intrinsics.checkNotNullExpressionValue(displayCardList, "{\n                      …ist\n                    }");
        } else {
            Intrinsics.checkNotNullExpressionValue(displayCardList, "displayCardList");
            ArrayList arrayList = new ArrayList();
            for (Object obj : displayCardList) {
                if (((DisplayCard) obj).getDetails().getType() != CardTypeEnum.REWARDS_CARD) {
                    arrayList.add(obj);
                }
            }
            displayCardList = arrayList;
        }
        walletAdapter$dpay_ui_release.setWalletCardList(displayCardList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$10$lambda$9$lambda$6(RecyclerView recyclerView, WalletFragment this$0, List it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            this$0.getWalletAdapter$dpay_ui_release().prependCardToList((DisplayCard) it2.next());
        }
        DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(it);
        if (displayCard != null) {
            if (displayCard.getDetails().getType() == CardTypeEnum.CREDIT_CARD) {
                this$0.getWalletAdapter$dpay_ui_release().setSelectedWalletCreditCard(displayCard);
                return;
            } else {
                this$0.getWalletAdapter$dpay_ui_release().setSelectedWalletRewardsCard(displayCard);
                return;
            }
        }
        DisplayCard displayCard2 = (DisplayCard) CollectionsKt.firstOrNull((List) this$0.getWalletAdapter$dpay_ui_release().getWalletCardList());
        if (displayCard2 != null) {
            if (displayCard2.getDetails().getType() == CardTypeEnum.CREDIT_CARD) {
                this$0.getWalletAdapter$dpay_ui_release().setSelectedWalletCreditCard(displayCard2);
            } else {
                this$0.getWalletAdapter$dpay_ui_release().setSelectedWalletRewardsCard(displayCard2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$10$lambda$9$lambda$8(WalletFragment this$0, DisplayCard displayCard, View view) throws UninitializedPropertyAccessException {
        String securityCode;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DisplayCard selectedCreditCard = this$0.getWalletAdapter$dpay_ui_release().getSelectedCreditCard();
        DisplayCard selectedRewardsCard = this$0.getWalletAdapter$dpay_ui_release().getSelectedRewardsCard();
        WalletListener walletListener = null;
        if (selectedCreditCard != null) {
            if (this$0.isFullScreen) {
                PaymentViewModel paymentViewModel = this$0.paymentViewModel;
                if (paymentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel = null;
                }
                paymentViewModel.getDisplayCreditCards().removeObservers(this$0.getViewLifecycleOwner());
            }
            PaymentViewModel paymentViewModel2 = this$0.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.removeCreditCards();
            boolean z = this$0.isFullScreen && selectedCreditCard.getIsCardOnFile() && CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired() && ((securityCode = selectedCreditCard.getDetails().getSecurityCode()) == null || securityCode.length() == 0);
            PaymentViewModel paymentViewModel3 = this$0.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel3 = null;
            }
            paymentViewModel3.addCreditCard(selectedCreditCard, !z, true);
            if (this$0.isFullScreen) {
                CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditViewModel;
                if (creditCardEntryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditViewModel");
                    creditCardEntryViewModel = null;
                }
                creditCardEntryViewModel.getCardToSave().setValue(selectedCreditCard);
            }
        }
        if (selectedRewardsCard != null) {
            WalletListener walletListener2 = this$0.walletListener;
            if (walletListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener = walletListener2;
            }
            walletListener.navigateToAddRewardsCardFromWallet(selectedRewardsCard);
            return;
        }
        if (displayCard != null) {
            PaymentViewModel paymentViewModel4 = this$0.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel4 = null;
            }
            paymentViewModel4.removeAllRewardsCards();
            PaymentViewModel paymentViewModel5 = this$0.paymentViewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel5 = null;
            }
            paymentViewModel5.addStoredValueCard(displayCard);
            WalletListener walletListener3 = this$0.walletListener;
            if (walletListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                walletListener = walletListener3;
            }
            walletListener.navigateToPaymentCompactFromWalletAndCleanStack();
            return;
        }
        WalletListener walletListener4 = this$0.walletListener;
        if (walletListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
        } else {
            walletListener = walletListener4;
        }
        walletListener.onLaunchPaymentDetails();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void inject() throws UninitializedPropertyAccessException {
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
        this.creditViewModel = (CreditCardEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(CreditCardEntryViewModel.class);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }
}
