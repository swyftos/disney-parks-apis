package com.disney.wdpro.paymentsui.viewmodel;

import android.app.Activity;
import androidx.lifecycle.LiveData;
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

/* JADX INFO: compiled from: GiftCardsEntryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010%\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u0010J\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108¨\u0006<"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;)V", "Lcom/disney/wdpro/payments/models/CardToken;", "cardToken", "", "recapToken", "", "getCardBalance", "(Lcom/disney/wdpro/payments/models/CardToken;Ljava/lang/String;)V", "onCleared", "()V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "event", "onCardTokenized", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "onBalanceLookUp", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;)V", "securityCode", "getCardBalanceWithSecCode$dpay_ui_release", "(Ljava/lang/String;Ljava/lang/String;)V", "getCardBalanceWithSecCode", "cardNumber", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "", "codeNeeded", "Landroid/app/Activity;", "act", "getTokenizedCard$dpay_ui_release", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;ZLjava/lang/String;Landroid/app/Activity;)V", "getTokenizedCard", "updateSaveButtonStatus", "disableSaveButton", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Landroidx/lifecycle/MutableLiveData;", "_saveButtonEnabled", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "saveButtonEnabled", "Landroidx/lifecycle/LiveData;", "getSaveButtonEnabled", "()Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/support/input/validation/Validator;", "giftCardValidator", "Lcom/disney/wdpro/support/input/validation/Validator;", "getGiftCardValidator", "()Lcom/disney/wdpro/support/input/validation/Validator;", "setGiftCardValidator", "(Lcom/disney/wdpro/support/input/validation/Validator;)V", "securityCodeValidator", "getSecurityCodeValidator", "setSecurityCodeValidator", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class GiftCardsEntryViewModel extends StoredValueEntryViewModel {
    private final MutableLiveData<Boolean> _saveButtonEnabled;
    private final StickyEventBus bus;
    private Validator giftCardValidator;
    private final PaymentsManager paymentsManager;
    private final LiveData<Boolean> saveButtonEnabled;
    private Validator securityCodeValidator;

    @Inject
    public GiftCardsEntryViewModel(StickyEventBus bus, PaymentsManager paymentsManager) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        this.bus = bus;
        this.paymentsManager = paymentsManager;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._saveButtonEnabled = mutableLiveData;
        this.saveButtonEnabled = mutableLiveData;
        bus.register(this);
        setListening(true);
        this.giftCardValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel$$ExternalSyntheticLambda0
            public final boolean validate(String str) {
                return GiftCardsEntryViewModel.giftCardValidator$lambda$1(this.f$0, str);
            }
        };
        this.securityCodeValidator = new Validator() { // from class: com.disney.wdpro.paymentsui.viewmodel.GiftCardsEntryViewModel$$ExternalSyntheticLambda1
            public final boolean validate(String str) {
                return GiftCardsEntryViewModel.securityCodeValidator$lambda$2(str);
            }
        };
    }

    public final LiveData<Boolean> getSaveButtonEnabled() {
        return this.saveButtonEnabled;
    }

    protected void onCleared() {
        super.onCleared();
        if (getListening()) {
            setListening(false);
            this.bus.unregister(this);
        }
    }

    @Subscribe
    public final void onCardTokenized(PaymentsManager.TokenizeGiftEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (((TokenizedCard) event.getPayload()).getIssuer() == IssuerNameEnum.GC) {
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
                    getCardBalance$default(this, new CardToken(getPaymentCard().getCardToken(), CardTypeEnum.GIFT_CARD), null, 2, null);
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
    public final void onBalanceLookUp(PaymentsManager.CheckGiftBalanceEvent event) {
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
    public static final boolean giftCardValidator$lambda$1(GiftCardsEntryViewModel this$0, String it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(it, this$0.getEncryptedCardNumber().getValue())) {
            return true;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        return cardValidator.validateSvCardNumber(it);
    }

    public final Validator getGiftCardValidator() {
        return this.giftCardValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean securityCodeValidator$lambda$2(String str) {
        return CardValidator.INSTANCE.validateGiftCardEan(str);
    }

    public final Validator getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    public static /* synthetic */ void getCardBalanceWithSecCode$dpay_ui_release$default(GiftCardsEntryViewModel giftCardsEntryViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        giftCardsEntryViewModel.getCardBalanceWithSecCode$dpay_ui_release(str, str2);
    }

    public final void getCardBalanceWithSecCode$dpay_ui_release(String securityCode, String recapToken) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        if (CardValidator.INSTANCE.validateGiftCardEan(securityCode)) {
            getPaymentCard().setSecurityCode(securityCode);
            this.paymentsManager.checkGiftCardBalance(CollectionsKt.listOf(new CardToken(getPaymentCard().getCardToken(), CardTypeEnum.GIFT_CARD, securityCode)), recapToken);
        }
    }

    public static /* synthetic */ void getTokenizedCard$dpay_ui_release$default(GiftCardsEntryViewModel giftCardsEntryViewModel, String str, CardTypeEnum cardTypeEnum, boolean z, String str2, Activity activity, int i, Object obj) {
        if ((i & 2) != 0) {
            cardTypeEnum = CardTypeEnum.GIFT_CARD;
        }
        giftCardsEntryViewModel.getTokenizedCard$dpay_ui_release(str, cardTypeEnum, z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : activity);
    }

    public final void getTokenizedCard$dpay_ui_release(String cardNumber, CardTypeEnum cardType, boolean codeNeeded, String recapToken, Activity act) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        setSecurityCodeNeeded(codeNeeded);
        setHostedAct(act);
        if (cardType == CardTypeEnum.GIFT_CARD && CardValidator.INSTANCE.validateSvCardNumber(cardNumber)) {
            isLoading().setValue(Boolean.TRUE);
            this.paymentsManager.tokenizeGiftCard(cardNumber, recapToken);
        }
    }

    static /* synthetic */ void getCardBalance$default(GiftCardsEntryViewModel giftCardsEntryViewModel, CardToken cardToken, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        giftCardsEntryViewModel.getCardBalance(cardToken, str);
    }

    private final void getCardBalance(CardToken cardToken, String recapToken) {
        if (getSecurityCodeNeeded()) {
            isLoading().setValue(Boolean.FALSE);
        } else {
            this.paymentsManager.checkGiftCardBalance(CollectionsKt.listOf(cardToken), recapToken);
        }
    }

    public final void updateSaveButtonStatus() {
        this._saveButtonEnabled.setValue(Boolean.valueOf(readyToSave()));
    }

    public final void disableSaveButton() {
        this._saveButtonEnabled.setValue(Boolean.FALSE);
    }
}
