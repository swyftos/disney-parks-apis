package com.disney.wdpro.paymentsui.activities;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.activities.StackActivity;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: AddCreditCardActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001MB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J+\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b(\u0010)J3\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010+2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u000eR\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity;", "Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment$OnPaymentAddEditCreditNavigationListener;", "<init>", "()V", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "newParameters", "", "updateWalletViewModel", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "removeCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "addCreditCard", "updateWalletCard", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "displayCard", "onSaveCreditCard", "", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "removed", "onCardsRemoved", "tempCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "payViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "fromWallet", "Z", "ERROR_BANNER_TAG", "Ljava/lang/String;", "getERROR_BANNER_TAG", "()Ljava/lang/String;", "Companion", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddCreditCardActivity extends StackActivity implements AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean fromWallet;
    private PaymentViewModel payViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private DisplayCard tempCard;
    private CreditCardEntryViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final String ERROR_BANNER_TAG = "WalletUpdate";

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

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onReadyToProcess(boolean ready, List<BasicCardDetails> cards) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSaveCreditCard(DisplayCard displayCard) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onSessionLoaded(boolean loaded, Throwable error) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void trackAction(PaymentsAnalyticsEvent event, Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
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

    public final String getERROR_BANNER_TAG() {
        return this.ERROR_BANNER_TAG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Unit unit;
        PaymentViewModel paymentViewModel = null;
        Object[] objArr = 0;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            setTitle(R.string.payment_add_header);
            setContentView(R.layout.activity_add_credit_card);
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
            ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
            this.viewModel = (CreditCardEntryViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(CreditCardEntryViewModel.class);
            this.payViewModel = (PaymentViewModel) ViewModelProviders.of(this, getPayViewModelFactory()).get(PaymentViewModel.class);
            CreditCardEntryViewModel creditCardEntryViewModel = this.viewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel = null;
            }
            boolean z = false;
            creditCardEntryViewModel.setEditMode(getIntent().getBooleanExtra("editMode", false));
            this.fromWallet = getIntent().getBooleanExtra("navigateFromWallet", false);
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.viewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel2 = null;
            }
            if (creditCardEntryViewModel2.getEditMode()) {
                setTitle(R.string.payment_edit_header);
                setContentDescription(getString(R.string.payment_edit_header));
            } else if (this.fromWallet) {
                setTitle(R.string.payment_add_payment_header);
                setContentDescription(getString(R.string.payment_add_payment_header));
            } else {
                setContentDescription(getString(R.string.payment_add_header));
            }
            if (getIntent().hasExtra("cardDetails")) {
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
                    session.getUser();
                    Intrinsics.checkNotNullExpressionValue(null, "it.user");
                    session.getContent();
                    Intrinsics.checkNotNullExpressionValue(null, "it.content");
                    Serializable serializableExtra = getIntent().getSerializableExtra("cardDetails");
                    Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
                    creditCardEntryViewModel3.loadData(null, null, (DisplayCard) serializableExtra);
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
                    session2.getUser();
                    Intrinsics.checkNotNullExpressionValue(null, "it.user");
                    session2.getContent();
                    Intrinsics.checkNotNullExpressionValue(null, "it.content");
                    creditCardEntryViewModel4.loadData(null, null);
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
                AddEditCreditCardFragment addEditCreditCardFragment = new AddEditCreditCardFragment(session3, z, 2, objArr == true ? 1 : 0);
                ((FrameLayout) _$_findCachedViewById(R.id.addCreditCardFragmentContainer)).setVisibility(0);
                getSupportFragmentManager().beginTransaction().add(((FrameLayout) _$_findCachedViewById(R.id.addCreditCardFragmentContainer)).getId(), addEditCreditCardFragment).commit();
            }
            CreditCardEntryViewModel creditCardEntryViewModel7 = this.viewModel;
            if (creditCardEntryViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                creditCardEntryViewModel7 = null;
            }
            creditCardEntryViewModel7.getCardToSave().observe(this, new Observer() { // from class: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                public final void onChanged(Object obj) throws UninitializedPropertyAccessException {
                    AddCreditCardActivity.onCreate$lambda$8$lambda$6(this.f$0, (DisplayCard) obj);
                }
            });
            PaymentViewModel paymentViewModel5 = this.payViewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel5 = null;
            }
            paymentViewModel5.getOnWalletUpdated().observe(this, new EventObserver(new Function1<Unit, Unit>() { // from class: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$5
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Unit unit2) {
                    invoke2(unit2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Unit it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.$this_run.updateWalletCard();
                }
            }));
            PaymentViewModel paymentViewModel6 = this.payViewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel6 = null;
            }
            paymentViewModel6.getOnWalletUpdateError().observe(this, new EventObserver(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$6
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Banner.showBanner(new Banner.Builder(it.getMessage(), this.$this_run.getERROR_BANNER_TAG(), this.$this_run).autoDismissEnabled().cancelable(), this.$this_run.getSupportFragmentManager(), this.$this_run.getERROR_BANNER_TAG());
                    LogInstrumentation.e("AddCreditCardActivity", "onWalletUpdateError");
                }
            }));
            PaymentViewModel paymentViewModel7 = this.payViewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                paymentViewModel7 = null;
            }
            paymentViewModel7.getOnRemoveWalletCardProcessed().observe(this, new EventObserver(new Function1<Unit, Unit>() { // from class: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$7
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Unit unit2) {
                    invoke2(unit2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Unit it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.$this_run.updateWalletCard();
                }
            }));
            PaymentViewModel paymentViewModel8 = this.payViewModel;
            if (paymentViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                paymentViewModel = paymentViewModel8;
            }
            MutableLiveData<Boolean> mutableLiveDataIsLoading = paymentViewModel.isLoading();
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$8
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke2(bool);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean it) {
                    Loader loader_$_findCachedViewById = this.$this_run._$_findCachedViewById(R.id.walletUpdateLoader);
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    int i = 0;
                    if (it.booleanValue()) {
                        ((FrameLayout) this.$this_run._$_findCachedViewById(R.id.addCreditCardFragmentContainer)).setVisibility(8);
                    } else {
                        ((FrameLayout) this.$this_run._$_findCachedViewById(R.id.addCreditCardFragmentContainer)).setVisibility(0);
                        i = 8;
                    }
                    loader_$_findCachedViewById.setVisibility(i);
                }
            };
            mutableLiveDataIsLoading.observe(this, new Observer() { // from class: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$$ExternalSyntheticLambda1
                public final void onChanged(Object obj) {
                    AddCreditCardActivity.onCreate$lambda$8$lambda$7(function1, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreate$lambda$8$lambda$6(AddCreditCardActivity this_run, DisplayCard displayCard) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (!this_run.fromWallet) {
            if (displayCard != null) {
                this_run.addCreditCard(displayCard);
                return;
            }
            return;
        }
        if (displayCard != null) {
            CardDetails details = displayCard.getDetails();
            String exprDate = displayCard.getDetails().getExprDate();
            Intrinsics.checkNotNullExpressionValue(exprDate, "card.details.exprDate");
            details.setExprDate(StringsKt.replace$default(CardHelperKt.formatExpiryDateCompact(exprDate), "/", "", false, 4, (Object) null));
            displayCard.getDetails().setCardDisplayNumber(displayCard.getDisplayNumber());
            displayCard.getDetails().setIssuer(displayCard.getIssuer());
            PaymentViewModel paymentViewModel = null;
            if (displayCard.getIsCardOnFile()) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.getFinancialSettingsHelper().getShowWallet()) {
                    displayCard.getDetails().setWalletEdit(true);
                    this_run.tempCard = displayCard;
                    if (cardValidator.getFinancialSettingsHelper().isDeviceIDEnabled()) {
                        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this_run), (CoroutineContext) null, (CoroutineStart) null, new AddCreditCardActivity$onCreate$2$4$1$1(this_run, null), 3, (Object) null);
                        return;
                    } else {
                        this_run.updateWalletViewModel(new FraudParameter[0]);
                        return;
                    }
                }
            }
            PaymentViewModel paymentViewModel2 = this_run.payViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            paymentViewModel.addCreditCard(displayCard, true, true);
            this_run.addCreditCard(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void updateWalletViewModel(FraudParameter[] newParameters) throws UninitializedPropertyAccessException {
        PaymentViewModel paymentViewModel = this.payViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            paymentViewModel = null;
        }
        DisplayCard displayCard = this.tempCard;
        if (displayCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tempCard");
            displayCard = null;
        }
        paymentViewModel.updateWalletCard(displayCard, null, Long.valueOf(CardValidator.INSTANCE.getTtp()), (FraudParameter[]) Arrays.copyOf(newParameters, newParameters.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void removeCard(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(1971, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCreditCard(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(626, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateWalletCard() {
        setResult(626, new Intent());
        finish();
    }

    /* JADX INFO: compiled from: AddCreditCardActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\"\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity$Companion;", "", "()V", "createAddCreditCardIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "session", "Lcom/disney/wdpro/payments/models/Session;", "createAddWalletCreditCardIntent", "createEditCardIntent", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "fromWallet", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createAddCreditCardIntent(Context context, Session session) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra("session", session);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        public final Intent createAddWalletCreditCardIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra("navigateFromWallet", true);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        public final Intent createEditCardIntent(Context context, DisplayCard card, boolean fromWallet) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(card, "card");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra("cardDetails", card);
            intent.putExtra("editMode", true);
            intent.putExtra("navigateFromWallet", fromWallet);
            intent.setFlags(67108864);
            return intent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment.OnPaymentAddEditCreditNavigationListener
    public void onCardsRemoved(DisplayCard removed) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        removeCard(removed);
    }
}
