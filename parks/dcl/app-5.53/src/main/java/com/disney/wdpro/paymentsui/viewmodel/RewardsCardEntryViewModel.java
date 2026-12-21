package com.disney.wdpro.paymentsui.viewmodel;

import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.support.input.validation.Validator;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RewardsCardEntryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010%\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.¨\u00062"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;)V", "Lcom/disney/wdpro/payments/models/CardToken;", "cardToken", "", "recapToken", "", "getCardBalance", "(Lcom/disney/wdpro/payments/models/CardToken;Ljava/lang/String;)V", "onCleared", "()V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "event", "onCardTokenized", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "onBalanceLookUp", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;)V", "securityCode", "getCardBalanceWithSecCode$dpay_ui_release", "(Ljava/lang/String;Ljava/lang/String;)V", "getCardBalanceWithSecCode", "cardNumber", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "", "codeNeeded", "Landroid/app/Activity;", "act", "getTokenizedCard$dpay_ui_release", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;ZLjava/lang/String;Landroid/app/Activity;)V", "getTokenizedCard", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Lcom/disney/wdpro/support/input/validation/Validator;", "rewardsCardValidator", "Lcom/disney/wdpro/support/input/validation/Validator;", "getRewardsCardValidator", "()Lcom/disney/wdpro/support/input/validation/Validator;", "setRewardsCardValidator", "(Lcom/disney/wdpro/support/input/validation/Validator;)V", "securityCodeValidator", "getSecurityCodeValidator", "setSecurityCodeValidator", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class RewardsCardEntryViewModel extends StoredValueEntryViewModel {
    private final StickyEventBus bus;
    private final PaymentsManager paymentsManager;
    private Validator rewardsCardValidator;
    private Validator securityCodeValidator;

    @Inject
    public RewardsCardEntryViewModel(StickyEventBus bus, PaymentsManager paymentsManager) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        this.bus = bus;
        this.paymentsManager = paymentsManager;
        bus.register(this);
        setListening(true);
        this.rewardsCardValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel$$ExternalSyntheticLambda0
            public final boolean validate(String str) {
                return RewardsCardEntryViewModel.rewardsCardValidator$lambda$1(this.f$0, str);
            }
        };
        this.securityCodeValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.RewardsCardEntryViewModel$$ExternalSyntheticLambda1
            public final boolean validate(String str) {
                return RewardsCardEntryViewModel.securityCodeValidator$lambda$2(this.f$0, str);
            }
        };
    }

    protected void onCleared() {
        super.onCleared();
        if (getListening()) {
            setListening(false);
            this.bus.unregister(this);
        }
    }

    @Subscribe
    public final void onCardTokenized(PaymentsManager.TokenizeRewardsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (((TokenizedCard) event.getPayload()).getIssuer() == IssuerNameEnum.SV) {
                getShouldLockRadios().setValue(Boolean.TRUE);
                getIssuer().setValue(((TokenizedCard) event.getPayload()).getIssuer());
                getPaymentCard().setCardToken(((TokenizedCard) event.getPayload()).getToken());
                getPaymentCard().setType(((TokenizedCard) event.getPayload()).getType());
                getPaymentCard().setCardProductName(((TokenizedCard) event.getPayload()).getCardProductName());
                MutableLiveData<String> encryptedCardNumber = getEncryptedCardNumber();
                CardValidator cardValidator = CardValidator.INSTANCE;
                String displayCardNumber = ((TokenizedCard) event.getPayload()).getDisplayCardNumber();
                Intrinsics.checkNotNullExpressionValue(displayCardNumber, "event.payload.displayCardNumber");
                encryptedCardNumber.setValue(cardValidator.addSpacesToNumber(displayCardNumber));
                String cardToken = getPaymentCard().getCardToken();
                if (cardToken != null && !StringsKt.isBlank(cardToken)) {
                    getCardBalance$default(this, new CardToken(getPaymentCard().getCardToken(), CardTypeEnum.REWARDS_CARD), null, 2, null);
                    return;
                }
                MutableLiveData<Boolean> mutableLiveDataIsLoading = isLoading();
                Boolean bool = Boolean.FALSE;
                mutableLiveDataIsLoading.setValue(bool);
                getShouldLockRadios().setValue(bool);
                return;
            }
            return;
        }
        LogInstrumentation.w("Tokenize", "Failed to tokenize", event.getThrowable());
        Throwable throwable = event.getThrowable();
        UnSuccessStatusException unSuccessStatusException = throwable instanceof UnSuccessStatusException ? (UnSuccessStatusException) throwable : null;
        setErrorCodeFromBackend(String.valueOf(unSuccessStatusException != null ? Integer.valueOf(unSuccessStatusException.getStatusCode()) : null));
        MutableLiveData<Boolean> mutableLiveDataIsLoading2 = isLoading();
        Boolean bool2 = Boolean.FALSE;
        mutableLiveDataIsLoading2.setValue(bool2);
        getShouldLockRadios().setValue(bool2);
        getTokenizeError().setValue(event.getThrowable());
    }

    @Subscribe
    public final void onBalanceLookUp(PaymentsManager.CheckRewardsBalanceEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MutableLiveData<Boolean> mutableLiveDataIsLoading = isLoading();
        Boolean bool = Boolean.FALSE;
        mutableLiveDataIsLoading.setValue(bool);
        if (!event.isSuccess()) {
            LogInstrumentation.w("Balance Look up", "Failed to retrieve card balance", event.getThrowable());
            Throwable throwable = event.getThrowable();
            UnSuccessStatusException unSuccessStatusException = throwable instanceof UnSuccessStatusException ? (UnSuccessStatusException) throwable : null;
            setErrorCodeFromBackend(String.valueOf(unSuccessStatusException != null ? Integer.valueOf(unSuccessStatusException.getStatusCode()) : null));
            getShouldLockRadios().setValue(bool);
            getCardBalanceError().setValue(event.getThrowable());
            return;
        }
        for (Map.Entry<String, StoredCardBalance> entry : ((CardBalanceDetails) event.getPayload()).getBalances().entrySet()) {
            if (!entry.getValue().hasError().booleanValue() && Intrinsics.areEqual(entry.getKey(), getPaymentCard().getCardToken()) && getEncryptedCardNumber().getValue() != null && !DoubleExtensionsKt.isNotPositive(entry.getValue().getAmount())) {
                MutableLiveData<DisplayCard> appliedCardBalance = getAppliedCardBalance();
                Double amount = entry.getValue().getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "it.value.amount");
                appliedCardBalance.setValue(getCardForDisplay$dpay_ui_release(amount.doubleValue()));
                readyToSave();
            } else {
                setErrorCard(entry);
                getCardBalanceError().setValue(new Throwable(entry.getValue().getReason(), null));
                getShouldLockRadios().setValue(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rewardsCardValidator$lambda$1(RewardsCardEntryViewModel this$0, String it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(it, this$0.getEncryptedCardNumber().getValue())) {
            return true;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        return cardValidator.validateSvCardNumber(it);
    }

    public final Validator getRewardsCardValidator() {
        return this.rewardsCardValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean securityCodeValidator$lambda$2(RewardsCardEntryViewModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CardValidator.INSTANCE.validateSecurityCode(str, (IssuerNameEnum) this$0.getIssuer().getValue());
    }

    public final Validator getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    public static /* synthetic */ void getCardBalanceWithSecCode$dpay_ui_release$default(RewardsCardEntryViewModel rewardsCardEntryViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        rewardsCardEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release(str, str2);
    }

    public final void getCardBalanceWithSecCode$dpay_ui_release(String securityCode, String recapToken) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        if (CardValidator.INSTANCE.validateSecurityCode(securityCode, IssuerNameEnum.SV)) {
            getPaymentCard().setSecurityCode(securityCode);
            this.paymentsManager.checkRewardsCardBalance(CollectionsKt.listOf(new CardToken(getPaymentCard().getCardToken(), CardTypeEnum.REWARDS_CARD, securityCode)), recapToken);
        }
    }

    public static /* synthetic */ void getTokenizedCard$dpay_ui_release$default(RewardsCardEntryViewModel rewardsCardEntryViewModel, String str, CardTypeEnum cardTypeEnum, boolean z, String str2, Activity activity, int i, Object obj) {
        if ((i & 2) != 0) {
            cardTypeEnum = CardTypeEnum.REWARDS_CARD;
        }
        rewardsCardEntryViewModel.getTokenizedCard$dpay_ui_release(str, cardTypeEnum, z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : activity);
    }

    public final void getTokenizedCard$dpay_ui_release(String cardNumber, CardTypeEnum cardType, boolean codeNeeded, String recapToken, Activity act) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        setSecurityCodeNeeded(codeNeeded);
        setHostedAct(act);
        if (cardType == CardTypeEnum.REWARDS_CARD && CardValidator.INSTANCE.validateSvCardNumber(cardNumber)) {
            isLoading().setValue(Boolean.TRUE);
            this.paymentsManager.tokenizeRewardsCard(cardNumber, recapToken);
        }
    }

    static /* synthetic */ void getCardBalance$default(RewardsCardEntryViewModel rewardsCardEntryViewModel, CardToken cardToken, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        rewardsCardEntryViewModel.getCardBalance(cardToken, str);
    }

    private final void getCardBalance(CardToken cardToken, String recapToken) {
        if (getSecurityCodeNeeded()) {
            isLoading().setValue(Boolean.FALSE);
        } else {
            this.paymentsManager.checkRewardsCardBalance(CollectionsKt.listOf(cardToken), recapToken);
        }
    }
}
