package com.disney.wdpro.paymentsui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J)\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\tJ\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\tJ\u0017\u0010+\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\tJ\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\tJ\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J+\u00105\u001a\u00020\u00072\u0006\u00102\u001a\u0002012\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b03H\u0016¢\u0006\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "<init>", "()V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "openAddCreditCard", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "updateWalletCard", "(Lcom/disney/wdpro/payments/models/Session;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "title", "updatePaymentHeader", "(Ljava/lang/String;)V", "displayCard", "navigateToEditCardFromWallet", "pendingNewRewardsCard", "navigateToAddBackupPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "navigateToPaymentOptionsFromWallet", "navigateToPaymentCompactFromWalletAndCleanStack", "onLaunchPaymentDetails", "launchWalletConsentFlow", "onLaunchEditDvicFragmentFromWallet", "navigateBack", "navigateToAddRewardsCardFromWallet", "navigateToEditRewardsCardFromWallet", "navigateToEditGiftCardFromWallet", "", "compact", "isViewCompact", "(Z)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "Lrm/a;", "binding", "Lrm/a;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "walletFrag", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Companion", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDpayOpenWalletActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpayOpenWalletActivity.kt\ncom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class DpayOpenWalletActivity extends com.disney.wdpro.support.activities.f implements WalletFragment.WalletListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private rm.a binding;
    private PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private CreditCardEntryViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;
    private WalletFragment walletFrag;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity$Companion;", "", "<init>", "()V", "createWalletIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDpayOpenWalletActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpayOpenWalletActivity.kt\ncom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createWalletIntent(@NotNull Context context, @Nullable DisplayCard card) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DpayOpenWalletActivity.class);
            if (card != null) {
                intent.putExtra(PaymentsConstants.EXTRA_CARD_DETAILS, card);
            }
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCreditCard(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD, card);
        setResult(PaymentsConstants.ACTION_ADD_CREDIT_CARD_FROM_WALLET, intent);
        finish();
    }

    @JvmStatic
    @NotNull
    public static final Intent createWalletIntent(@NotNull Context context, @Nullable DisplayCard displayCard) {
        return INSTANCE.createWalletIntent(context, displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$0(DpayOpenWalletActivity dpayOpenWalletActivity, DisplayCard displayCard) {
        Intrinsics.checkNotNull(displayCard, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
        dpayOpenWalletActivity.addCreditCard(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$1(DpayOpenWalletActivity dpayOpenWalletActivity, List list) {
        if (list.isEmpty()) {
            PaymentViewModel paymentViewModel = dpayOpenWalletActivity.payViewModel;
            PaymentViewModel paymentViewModel2 = null;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel = null;
            }
            if (paymentViewModel.getCreditCards().isEmpty()) {
                PaymentViewModel paymentViewModel3 = dpayOpenWalletActivity.payViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                } else {
                    paymentViewModel2 = paymentViewModel3;
                }
                Session session = (Session) paymentViewModel2.getSession().getValue();
                if (session != null) {
                    dpayOpenWalletActivity.updateWalletCard(session);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openAddCreditCard() {
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.pauseListening();
        startActivityForResult(AddCreditCardActivity.INSTANCE.createAddWalletCreditCardIntent(this), PaymentsConstants.ACTION_ADD_CREDIT_CARD_FROM_WALLET, (Bundle) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateWalletCard(Session session) {
        Intent intent = new Intent();
        intent.putExtra(PaymentsConstants.EXTRA_SESSION, session);
        setResult(PaymentsConstants.ACTION_ADD_CREDIT_CARD_FROM_WALLET, intent);
        finish();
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
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void isViewCompact(boolean compact) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void launchWalletConsentFlow() {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateBack() {
        finish();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddBackupPayment(@NotNull DisplayCard pendingNewRewardsCard, @NotNull String title) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddRewardsCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        displayCard.getDetails().setSaveToProfile(displayCard.isCardOnFile() || displayCard.getDetails().isSaveToProfile());
        startActivityForResult(AddCreditCardActivity.INSTANCE.createEditCardIntent(this, displayCard, true), PaymentsConstants.ACTION_ADD_CREDIT_CARD, (Bundle) null);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditGiftCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditRewardsCardFromWallet(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentCompactFromWalletAndCleanStack() {
        finish();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentOptionsFromWallet() {
        openAddCreditCard();
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.resumeListening();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        PaymentViewModel paymentViewModel = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().setFlags(8192, 8192);
        getStackComponent().setTitleAndContentDescription(PaymentCopyTextKt.paymentCopy((Context) this, "payment_wallet_section_header"), PaymentCopyTextKt.paymentCopy((Context) this, "payment_wallet_section_header"));
        rm.a aVarC = rm.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        setContentView(aVarC.b());
        getStackComponent().setNavigationIcon(com.disney.wdpro.d.ic_close_btn);
        getStackComponent().showHeader();
        getIntent().getSerializableExtra(PaymentsConstants.EXTRA_CARD_DETAILS);
        this.viewModel = (CreditCardEntryViewModel) v1.f(this, getViewModelFactory()).a(CreditCardEntryViewModel.class);
        this.payViewModel = (PaymentViewModel) v1.f(this, getPayViewModelFactory()).a(PaymentViewModel.class);
        rm.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.addCreditCardFragmentContainer.setVisibility(0);
        this.walletFrag = WalletFragment.INSTANCE.newInstanceFromWallet();
        n0 n0VarR = getSupportFragmentManager().r();
        rm.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        int id = aVar2.addCreditCardFragmentContainer.getId();
        Fragment fragment = this.walletFrag;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletFrag");
            fragment = null;
        }
        n0VarR.b(id, fragment).k();
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.getCardToSave().observe(this, new s0() { // from class: com.disney.wdpro.paymentsui.activities.f
            public final void onChanged(Object obj) {
                DpayOpenWalletActivity.onCreate$lambda$1$0(this.a, (DisplayCard) obj);
            }
        });
        PaymentViewModel paymentViewModel2 = this.payViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.getWalletCards().observe(this, new s0() { // from class: com.disney.wdpro.paymentsui.activities.g
            public final void onChanged(Object obj) {
                DpayOpenWalletActivity.onCreate$lambda$1$1(this.a, (List) obj);
            }
        });
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayListener
    public /* bridge */ void onError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        super.onError(str, str2, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchEditDvicFragmentFromWallet() {
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        if (displayCard != null) {
            displayCard.getDetails().setSaveToProfile(displayCard.isCardOnFile() || displayCard.getDetails().isSaveToProfile());
            startActivityForResult(AddCreditCardActivity.INSTANCE.createEditCardIntent(this, displayCard, true), PaymentsConstants.ACTION_ADD_CREDIT_CARD, (Bundle) null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchPaymentDetails() {
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        PaymentViewModel paymentViewModel = this.payViewModel;
        PaymentViewModel paymentViewModel2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getWalletCards().getValue();
        if (list == null || !list.isEmpty()) {
            return;
        }
        PaymentViewModel paymentViewModel3 = this.payViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel3 = null;
        }
        if (paymentViewModel3.getCreditCards().isEmpty()) {
            PaymentViewModel paymentViewModel4 = this.payViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                paymentViewModel2 = paymentViewModel4;
            }
            Session session = (Session) paymentViewModel2.getSession().getValue();
            if (session != null) {
                updateWalletCard(session);
            }
        }
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void updatePaymentHeader(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        setTitle(title);
    }
}
