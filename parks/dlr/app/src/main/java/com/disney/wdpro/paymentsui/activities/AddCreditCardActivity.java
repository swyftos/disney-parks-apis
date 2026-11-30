package com.disney.wdpro.paymentsui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.n0;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Content;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J+\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b(\u0010)J3\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010+2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u000eJ\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0004R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010M\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "<init>", "()V", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "newParameters", "", "updateWalletViewModel", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "removeCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "addCreditCard", "updateWalletCard", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "displayCard", "onSaveCreditCard", "", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "removed", "onCardsRemoved", "navigateBack", "Lrm/a;", "binding", "Lrm/a;", "tempCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "fromWallet", "Z", "ERROR_BANNER_TAG", "Ljava/lang/String;", "getERROR_BANNER_TAG", "()Ljava/lang/String;", "Companion", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class AddCreditCardActivity extends com.disney.wdpro.support.activities.f implements AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String ERROR_BANNER_TAG = "WalletUpdate";
    private rm.a binding;
    private boolean fromWallet;
    private PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private DisplayCard tempCard;
    private CreditCardEntryViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\"\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity$Companion;", "", "<init>", "()V", "createAddCreditCardIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", PaymentsConstants.EXTRA_SESSION, "Lcom/disney/wdpro/payments/models/Session;", "createAddWalletCreditCardIntent", "createEditCardIntent", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "fromWallet", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createEditCardIntent$default(Companion companion, Context context, DisplayCard displayCard, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.createEditCardIntent(context, displayCard, z);
        }

        @JvmStatic
        @NotNull
        public final Intent createAddCreditCardIntent(@NotNull Context context, @NotNull Session session) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, PaymentsConstants.EXTRA_SESSION);
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra(PaymentsConstants.EXTRA_SESSION, session);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createAddWalletCreditCardIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra(PaymentsConstants.EXTRA_WALLET_NAV, true);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createEditCardIntent(@NotNull Context context, @NotNull DisplayCard card, boolean fromWallet) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(card, "card");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra(PaymentsConstants.EXTRA_CARD_DETAILS, card);
            intent.putExtra(PaymentsConstants.EXTRA_EDIT_MODE, true);
            intent.putExtra(PaymentsConstants.EXTRA_WALLET_NAV, fromWallet);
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
        setResult(PaymentsConstants.ACTION_ADD_CREDIT_CARD, intent);
        finish();
    }

    @JvmStatic
    @NotNull
    public static final Intent createAddCreditCardIntent(@NotNull Context context, @NotNull Session session) {
        return INSTANCE.createAddCreditCardIntent(context, session);
    }

    @JvmStatic
    @NotNull
    public static final Intent createAddWalletCreditCardIntent(@NotNull Context context) {
        return INSTANCE.createAddWalletCreditCardIntent(context);
    }

    @JvmStatic
    @NotNull
    public static final Intent createEditCardIntent(@NotNull Context context, @NotNull DisplayCard displayCard, boolean z) {
        return INSTANCE.createEditCardIntent(context, displayCard, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$3(AddCreditCardActivity addCreditCardActivity, DisplayCard displayCard) {
        if (!addCreditCardActivity.fromWallet) {
            if (displayCard != null) {
                CardHelperKt.applyFlagsForProcessing(displayCard);
                addCreditCardActivity.addCreditCard(displayCard);
                return;
            }
            return;
        }
        if (displayCard != null) {
            CardDetails details = displayCard.getDetails();
            String exprDate = displayCard.getDetails().getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate, "getExprDate(...)");
            details.setExprDate(StringsKt.replace$default(CardHelperKt.formatExpiryDateCompact(exprDate), "/", "", false, 4, (Object) null));
            displayCard.getDetails().setCardDisplayNumber(displayCard.getDisplayNumber());
            displayCard.getDetails().setIssuer(displayCard.getIssuer());
            PaymentViewModel paymentViewModel = null;
            if (displayCard.isCardOnFile()) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                    displayCard.getDetails().setWalletEdit(true);
                    addCreditCardActivity.tempCard = displayCard;
                    if (cardValidator.getFinancialSettingsHelper().isDeviceIDEnabled()) {
                        i.d(f0.a(addCreditCardActivity), (CoroutineContext) null, (r0) null, new AddCreditCardActivity$onCreate$2$4$1$1(addCreditCardActivity, null), 3, (Object) null);
                        return;
                    } else {
                        addCreditCardActivity.updateWalletViewModel(new FraudParameter[0]);
                        return;
                    }
                }
            }
            PaymentViewModel paymentViewModel2 = addCreditCardActivity.payViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            paymentViewModel.addCreditCard(displayCard, true, true);
            addCreditCardActivity.addCreditCard(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$4(AddCreditCardActivity addCreditCardActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        addCreditCardActivity.updateWalletCard();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$5(AddCreditCardActivity addCreditCardActivity, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        com.disney.wdpro.support.dialog.c.n(new com.disney.wdpro.support.dialog.c.b(th.getMessage(), addCreditCardActivity.ERROR_BANNER_TAG, addCreditCardActivity).d().g(), addCreditCardActivity.getSupportFragmentManager(), addCreditCardActivity.ERROR_BANNER_TAG);
        LogInstrumentation.e("AddCreditCardActivity", "onWalletUpdateError");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$6(AddCreditCardActivity addCreditCardActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        addCreditCardActivity.updateWalletCard();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$7(AddCreditCardActivity addCreditCardActivity, Boolean bool) {
        rm.a aVar = addCreditCardActivity.binding;
        rm.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        Loader loader = aVar.walletUpdateLoader;
        int i = 0;
        if (bool.booleanValue()) {
            rm.a aVar3 = addCreditCardActivity.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar2 = aVar3;
            }
            aVar2.addCreditCardFragmentContainer.setVisibility(8);
        } else {
            rm.a aVar4 = addCreditCardActivity.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar2 = aVar4;
            }
            aVar2.addCreditCardFragmentContainer.setVisibility(0);
            i = 8;
        }
        loader.setVisibility(i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void removeCard(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD, card);
        setResult(PaymentsConstants.ACTION_REMOVE_CREDIT_CARD, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateWalletCard() {
        setResult(PaymentsConstants.ACTION_ADD_CREDIT_CARD, new Intent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateWalletViewModel(FraudParameter[] newParameters) {
        PaymentViewModel paymentViewModel = this.payViewModel;
        DisplayCard displayCard = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard2 = this.tempCard;
        if (displayCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tempCard");
        } else {
            displayCard = displayCard2;
        }
        paymentViewModel.updateWalletCard(displayCard, Long.valueOf(CardValidator.INSTANCE.getTtp()), (FraudParameter[]) Arrays.copyOf(newParameters, newParameters.length));
    }

    @NotNull
    public final String getERROR_BANNER_TAG() {
        return this.ERROR_BANNER_TAG;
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

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void navigateBack() {
        finish();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsRemoved(@NotNull DisplayCard removed) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        removeCard(removed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) throws IOException {
        PaymentViewModel paymentViewModel = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().setFlags(8192, 8192);
        setTitle(PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_header"));
        rm.a aVarC = rm.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        setContentView(aVarC.b());
        this.viewModel = (CreditCardEntryViewModel) v1.f(this, getViewModelFactory()).a(CreditCardEntryViewModel.class);
        this.payViewModel = (PaymentViewModel) v1.f(this, getPayViewModelFactory()).a(PaymentViewModel.class);
        CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
        if (creditCardEntryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel = null;
        }
        boolean z = false;
        creditCardEntryViewModel.setEditMode(getIntent().getBooleanExtra(PaymentsConstants.EXTRA_EDIT_MODE, false));
        this.fromWallet = getIntent().getBooleanExtra(PaymentsConstants.EXTRA_WALLET_NAV, false);
        CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
        if (creditCardEntryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel2 = null;
        }
        if (creditCardEntryViewModel2.getEditMode()) {
            getStackComponent().setTitleAndContentDescription(PaymentCopyTextKt.paymentCopy((Context) this, "payment_edit_header"), PaymentCopyTextKt.paymentCopy((Context) this, "payment_edit_header"));
        } else if (this.fromWallet) {
            getStackComponent().setTitleAndContentDescription(PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_payment_header"), PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_payment_header"));
        } else {
            getStackComponent().setTitleAndContentDescription(PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_header"), PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_header"));
        }
        getStackComponent().setNavigationIcon(com.disney.wdpro.d.ic_close_btn);
        getStackComponent().showHeader();
        if (getIntent().hasExtra(PaymentsConstants.EXTRA_CARD_DETAILS)) {
            PaymentViewModel paymentViewModel2 = this.payViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel2 = null;
            }
            Session session = (Session) paymentViewModel2.getSession().getValue();
            if (session != null) {
                CreditCardEntryViewModel creditCardEntryViewModel3 = this.viewModel;
                if (creditCardEntryViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel3 = null;
                }
                Guest user = session.getUser();
                Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
                Content content = session.getContent();
                Serializable serializableExtra = getIntent().getSerializableExtra(PaymentsConstants.EXTRA_CARD_DETAILS);
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
                creditCardEntryViewModel3.loadData(user, content, (DisplayCard) serializableExtra);
            }
        } else {
            PaymentViewModel paymentViewModel3 = this.payViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel3 = null;
            }
            Session session2 = (Session) paymentViewModel3.getSession().getValue();
            if (session2 != null) {
                CreditCardEntryViewModel creditCardEntryViewModel4 = this.viewModel;
                if (creditCardEntryViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    creditCardEntryViewModel4 = null;
                }
                Guest user2 = session2.getUser();
                Intrinsics.checkNotNullExpressionValue(user2, "getUser(...)");
                creditCardEntryViewModel4.loadData(user2, session2.getContent());
            }
        }
        CreditCardEntryViewModel creditCardEntryViewModel5 = this.viewModel;
        if (creditCardEntryViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel5 = null;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        boolean z2 = true;
        if (!cardValidator.getFinancialSettingsHelper().getShowCardOnFile() && !cardValidator.getFinancialSettingsHelper().getShowWallet()) {
            z2 = false;
        }
        creditCardEntryViewModel5.setShowSaveCardOption(z2);
        PaymentViewModel paymentViewModel4 = this.payViewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel4 = null;
        }
        Session session3 = (Session) paymentViewModel4.getSession().getValue();
        if (session3 != null) {
            CreditCardEntryViewModel creditCardEntryViewModel6 = this.viewModel;
            if (creditCardEntryViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel6 = null;
            }
            creditCardEntryViewModel6.setShowSecurityCode(cardValidator.getFinancialSettingsHelper().getCvvRequired());
            AddEditCreditCardFragment addEditCreditCardFragment = new AddEditCreditCardFragment(session3, z, 2, paymentViewModel);
            rm.a aVar = this.binding;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar = null;
            }
            aVar.addCreditCardFragmentContainer.setVisibility(0);
            n0 n0VarR = getSupportFragmentManager().r();
            rm.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            n0VarR.b(aVar2.addCreditCardFragmentContainer.getId(), addEditCreditCardFragment).k();
        }
        CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
        if (creditCardEntryViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            creditCardEntryViewModel7 = null;
        }
        creditCardEntryViewModel7.getCardToSave().observe(this, new s0() { // from class: com.disney.wdpro.paymentsui.activities.a
            public final void onChanged(Object obj) {
                AddCreditCardActivity.onCreate$lambda$1$3(this.a, (DisplayCard) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.payViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getOnWalletUpdated().observe(this, new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.activities.b
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.onCreate$lambda$1$4(this.a, (Unit) obj);
            }
        }));
        PaymentViewModel paymentViewModel6 = this.payViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.getOnWalletUpdateError().observe(this, new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.activities.c
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.onCreate$lambda$1$5(this.a, (Throwable) obj);
            }
        }));
        PaymentViewModel paymentViewModel7 = this.payViewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel7 = null;
        }
        paymentViewModel7.getOnRemoveWalletCardProcessed().observe(this, new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.activities.d
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.onCreate$lambda$1$6(this.a, (Unit) obj);
            }
        }));
        PaymentViewModel paymentViewModel8 = this.payViewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        } else {
            paymentViewModel = paymentViewModel8;
        }
        paymentViewModel.isLoading().observe(this, new AddCreditCardActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.activities.e
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.onCreate$lambda$1$7(this.a, (Boolean) obj);
            }
        }));
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSaveCreditCard(@Nullable DisplayCard displayCard) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
    }
}
