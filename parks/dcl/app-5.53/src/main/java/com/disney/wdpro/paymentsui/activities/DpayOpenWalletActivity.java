package com.disney.wdpro.paymentsui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.activities.StackActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DpayOpenWalletActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001EB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J)\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\tJ\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\tJ\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\tJ\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity;", "Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment$WalletListener;", "<init>", "()V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "addCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "openAddCreditCard", "Lcom/disney/wdpro/payments/models/Session;", "session", "updateWalletCard", "(Lcom/disney/wdpro/payments/models/Session;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "title", "updatePaymentHeader", "(Ljava/lang/String;)V", "displayCard", "navigateToEditCardFromWallet", "pendingNewRewardsCard", "navigateToAddBackupPayment", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "navigateToPaymentOptionsFromWallet", "navigateToPaymentCompactFromWalletAndCleanStack", "onLaunchPaymentDetails", "onLaunchEditDvicFragmentFromWallet", "navigateToAddRewardsCardFromWallet", "navigateToEditRewardsCardFromWallet", "", "compact", "isViewCompact", "(Z)V", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "walletFrag", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Companion", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DpayOpenWalletActivity extends StackActivity implements WalletFragment.WalletListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private CreditCardEntryViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private WalletFragment walletFrag;

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void isViewCompact(boolean compact) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddBackupPayment(DisplayCard pendingNewRewardsCard, String title) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToAddRewardsCardFromWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditRewardsCardFromWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchPaymentDetails() {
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
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Unit unit;
        PaymentViewModel paymentViewModel = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            setTitle(R.string.payment_wallet_section_header);
            setContentView(R.layout.activity_add_credit_card);
            ComponentCallbacks2 application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
            ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
            getIntent().getSerializableExtra("cardDetails");
            this.viewModel = (CreditCardEntryViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(CreditCardEntryViewModel.class);
            this.payViewModel = (PaymentViewModel) ViewModelProviders.of(this, getPayViewModelFactory()).get(PaymentViewModel.class);
            ((FrameLayout) _$_findCachedViewById(R.id.addCreditCardFragmentContainer)).setVisibility(0);
            this.walletFrag = WalletFragment.INSTANCE.newInstanceFromWallet();
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = ((FrameLayout) _$_findCachedViewById(R.id.addCreditCardFragmentContainer)).getId();
            Fragment fragment = this.walletFrag;
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletFrag");
                fragment = null;
            }
            fragmentTransactionBeginTransaction.add(id, fragment).commit();
            CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.getCardToSave().observe(this, new Observer() { // from class: com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity$$ExternalSyntheticLambda0
                public final void onChanged(Object obj) {
                    DpayOpenWalletActivity.onCreate$lambda$4$lambda$1(this.f$0, (DisplayCard) obj);
                }
            });
            PaymentViewModel paymentViewModel2 = this.payViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            paymentViewModel.getWalletCards().observe(this, new Observer() { // from class: com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    DpayOpenWalletActivity.onCreate$lambda$4$lambda$3(this.f$0, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$1(DpayOpenWalletActivity this_run, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNull(displayCard, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
        this_run.addCreditCard(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreate$lambda$4$lambda$3(DpayOpenWalletActivity this_run, List list) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (list.isEmpty()) {
            PaymentViewModel paymentViewModel = this_run.payViewModel;
            PaymentViewModel paymentViewModel2 = null;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel = null;
            }
            if (paymentViewModel.getCreditCards().isEmpty()) {
                PaymentViewModel paymentViewModel3 = this_run.payViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                } else {
                    paymentViewModel2 = paymentViewModel3;
                }
                Session session = (Session) paymentViewModel2.getSession().getValue();
                if (session != null) {
                    this_run.updateWalletCard(session);
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected void onResume() throws UninitializedPropertyAccessException {
        super/*com.disney.wdpro.commons.BaseActivity*/.onResume();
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
            Session s = (Session) paymentViewModel2.getSession().getValue();
            if (s != null) {
                Intrinsics.checkNotNullExpressionValue(s, "s");
                updateWalletCard(s);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) throws UninitializedPropertyAccessException {
        super/*com.disney.wdpro.commons.BaseActivity*/.onActivityResult(requestCode, resultCode, data);
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.resumeListening();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCreditCard(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(929, intent);
        finish();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void openAddCreditCard() throws UninitializedPropertyAccessException {
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        creditCardEntryViewModel.pauseListening();
        startActivityForResult(AddCreditCardActivity.INSTANCE.createAddWalletCreditCardIntent(this), 929, (Bundle) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateWalletCard(Session session) {
        Intent intent = new Intent();
        intent.putExtra("session", session);
        setResult(929, intent);
        finish();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void updatePaymentHeader(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        setTitle(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToEditCardFromWallet(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        displayCard.getDetails().setSaveToProfile(displayCard.getIsCardOnFile() || displayCard.getDetails().isSaveToProfile());
        startActivityForResult(AddCreditCardActivity.INSTANCE.createEditCardIntent(this, displayCard, true), 626, (Bundle) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentOptionsFromWallet() throws UninitializedPropertyAccessException {
        openAddCreditCard();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void navigateToPaymentCompactFromWalletAndCleanStack() {
        finish();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener
    public void onLaunchEditDvicFragmentFromWallet() throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel.getDvicCard().getValue();
        if (displayCard != null) {
            displayCard.getDetails().setSaveToProfile(displayCard.getIsCardOnFile() || displayCard.getDetails().isSaveToProfile());
            startActivityForResult(AddCreditCardActivity.INSTANCE.createEditCardIntent(this, displayCard, true), 626, (Bundle) null);
        }
    }

    /* JADX INFO: compiled from: DpayOpenWalletActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity$Companion;", "", "()V", "createWalletIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createWalletIntent(Context context, DisplayCard card) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DpayOpenWalletActivity.class);
            if (card != null) {
                intent.putExtra("cardDetails", card);
            }
            intent.setFlags(67108864);
            return intent;
        }
    }
}
