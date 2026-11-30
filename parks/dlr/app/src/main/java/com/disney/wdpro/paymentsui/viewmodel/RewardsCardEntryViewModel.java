package com.disney.wdpro.paymentsui.viewmodel;

import android.app.Activity;
import androidx.lifecycle.r0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.StoredCardBalance;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/StoredValueEntryViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentsManager", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;)V", "Lcom/disney/wdpro/payments/models/CardToken;", "cardToken", "", "getCardBalance", "(Lcom/disney/wdpro/payments/models/CardToken;)V", "onCleared", "()V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "event", "onCardTokenized", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;)V", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "onBalanceLookUp", "(Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;)V", "", "securityCode", "getCardBalanceWithSecCode$dpay_ui_release", "(Ljava/lang/String;)V", "getCardBalanceWithSecCode", PaymentsConstants.CARD_NUMBER, "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "", "codeNeeded", "Landroid/app/Activity;", "act", "getTokenizedCard$dpay_ui_release", "(Ljava/lang/String;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;ZLandroid/app/Activity;)V", "getTokenizedCard", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Lcom/disney/wdpro/support/input/validation/e;", "rewardsCardValidator", "Lcom/disney/wdpro/support/input/validation/e;", "getRewardsCardValidator", "()Lcom/disney/wdpro/support/input/validation/e;", "setRewardsCardValidator", "(Lcom/disney/wdpro/support/input/validation/e;)V", "securityCodeValidator", "getSecurityCodeValidator", "setSecurityCodeValidator", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nRewardsCardEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardsCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1869#2,2:122\n*S KotlinDebug\n*F\n+ 1 RewardsCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel\n*L\n67#1:122,2\n*E\n"})
public final class RewardsCardEntryViewModel extends StoredValueEntryViewModel {

    @NotNull
    private final StickyEventBus bus;

    @NotNull
    private final PaymentsManager paymentsManager;

    @NotNull
    private com.disney.wdpro.support.input.validation.e rewardsCardValidator;

    @NotNull
    private com.disney.wdpro.support.input.validation.e securityCodeValidator;

    @Inject
    public RewardsCardEntryViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull PaymentsManager paymentsManager) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(paymentsManager, "paymentsManager");
        this.bus = stickyEventBus;
        this.paymentsManager = paymentsManager;
        stickyEventBus.register(this);
        setListening(true);
        this.rewardsCardValidator = new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.viewmodel.h
            public final boolean validate(String str) {
                return RewardsCardEntryViewModel.rewardsCardValidator$lambda$0(this.a, str);
            }
        };
        this.securityCodeValidator = new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.paymentsui.viewmodel.i
            public final boolean validate(String str) {
                return RewardsCardEntryViewModel.securityCodeValidator$lambda$0(this.a, str);
            }
        };
    }

    private final void getCardBalance(CardToken cardToken) {
        if (getSecurityCodeNeeded()) {
            isLoading().setValue(Boolean.FALSE);
        } else {
            this.paymentsManager.checkRewardsCardBalance(CollectionsKt.listOf(cardToken));
        }
    }

    public static /* synthetic */ void getTokenizedCard$dpay_ui_release$default(RewardsCardEntryViewModel rewardsCardEntryViewModel, String str, CardTypeEnum cardTypeEnum, boolean z, Activity activity, int i, Object obj) {
        if ((i & 2) != 0) {
            cardTypeEnum = CardTypeEnum.REWARDS_CARD;
        }
        if ((i & 8) != 0) {
            activity = null;
        }
        rewardsCardEntryViewModel.getTokenizedCard$dpay_ui_release(str, cardTypeEnum, z, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rewardsCardValidator$lambda$0(RewardsCardEntryViewModel rewardsCardEntryViewModel, String str) {
        if (Intrinsics.areEqual(str, rewardsCardEntryViewModel.getEncryptedCardNumber().getValue())) {
            return true;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        Intrinsics.checkNotNull(str);
        return cardValidator.validateSvCardNumber(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean securityCodeValidator$lambda$0(RewardsCardEntryViewModel rewardsCardEntryViewModel, String str) {
        return CardValidator.INSTANCE.validateSecurityCode(str, (IssuerNameEnum) rewardsCardEntryViewModel.getIssuer().getValue());
    }

    public final void getCardBalanceWithSecCode$dpay_ui_release(@NotNull String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        if (CardValidator.INSTANCE.validateSecurityCode(securityCode, IssuerNameEnum.SV)) {
            getPaymentCard().setSecurityCode(securityCode);
            this.paymentsManager.checkRewardsCardBalance(CollectionsKt.listOf(new CardToken(getPaymentCard().getCardToken(), CardTypeEnum.REWARDS_CARD, securityCode)));
        }
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.e getRewardsCardValidator() {
        return this.rewardsCardValidator;
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.e getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    public final void getTokenizedCard$dpay_ui_release(@NotNull String cardNumber, @NotNull CardTypeEnum cardType, boolean codeNeeded, @Nullable Activity act) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        setSecurityCodeNeeded(codeNeeded);
        setHostedAct(act);
        if (cardType == CardTypeEnum.REWARDS_CARD && CardValidator.INSTANCE.validateSvCardNumber(cardNumber)) {
            isLoading().setValue(Boolean.TRUE);
            this.paymentsManager.tokenizeRewardsCard(cardNumber);
        }
    }

    @Subscribe
    public final void onBalanceLookUp(@NotNull PaymentsManager.CheckRewardsBalanceEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        r0<Boolean> r0VarIsLoading = isLoading();
        Boolean bool = Boolean.FALSE;
        r0VarIsLoading.setValue(bool);
        if (!event.isSuccess()) {
            LogInstrumentation.w("Balance Look up", "Failed to retrieve card balance", event.getThrowable());
            j0 throwable = event.getThrowable();
            j0 j0Var = throwable instanceof j0 ? throwable : null;
            setErrorCodeFromBackend(String.valueOf(j0Var != null ? Integer.valueOf(j0Var.getStatusCode()) : null));
            getShouldLockRadios().setValue(bool);
            getCardBalanceError().setValue(event.getThrowable());
            return;
        }
        for (Map.Entry<String, StoredCardBalance> entry : ((CardBalanceDetails) event.getPayload()).getBalances().entrySet()) {
            if (entry.getValue().hasError().booleanValue() || !Intrinsics.areEqual(entry.getKey(), getPaymentCard().getCardToken()) || getEncryptedCardNumber().getValue() == null || DoubleExtensionsKt.isNotPositive(entry.getValue().getAmount())) {
                setErrorCard(entry);
                getCardBalanceError().setValue(new Throwable(entry.getValue().getReason(), null));
                getShouldLockRadios().setValue(Boolean.FALSE);
            } else {
                r0<DisplayCard> appliedCardBalance = getAppliedCardBalance();
                Double amount = entry.getValue().getAmount();
                Intrinsics.checkNotNullExpressionValue(amount, "getAmount(...)");
                appliedCardBalance.setValue(getCardForDisplay$dpay_ui_release(amount.doubleValue()));
                readyToSave();
            }
        }
    }

    @Subscribe
    public final void onCardTokenized(@NotNull PaymentsManager.TokenizeRewardsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess()) {
            LogInstrumentation.w("Tokenize", "Failed to tokenize", event.getThrowable());
            j0 throwable = event.getThrowable();
            j0 j0Var = throwable instanceof j0 ? throwable : null;
            setErrorCodeFromBackend(String.valueOf(j0Var != null ? Integer.valueOf(j0Var.getStatusCode()) : null));
            r0<Boolean> r0VarIsLoading = isLoading();
            Boolean bool = Boolean.FALSE;
            r0VarIsLoading.setValue(bool);
            getShouldLockRadios().setValue(bool);
            getTokenizeError().setValue(event.getThrowable());
            return;
        }
        if (((TokenizedCard) event.getPayload()).getIssuer() == IssuerNameEnum.SV) {
            getShouldLockRadios().setValue(Boolean.TRUE);
            getIssuer().setValue(((TokenizedCard) event.getPayload()).getIssuer());
            getPaymentCard().setCardToken(((TokenizedCard) event.getPayload()).getToken());
            getPaymentCard().setType(((TokenizedCard) event.getPayload()).getType());
            getPaymentCard().setCardProductName(((TokenizedCard) event.getPayload()).getCardProductName());
            r0<String> encryptedCardNumber = getEncryptedCardNumber();
            CardValidator cardValidator = CardValidator.INSTANCE;
            String displayCardNumber = ((TokenizedCard) event.getPayload()).getDisplayCardNumber();
            Intrinsics.checkNotNullExpressionValue(displayCardNumber, "getDisplayCardNumber(...)");
            encryptedCardNumber.setValue(cardValidator.addSpacesToNumber(displayCardNumber));
            String cardToken = getPaymentCard().getCardToken();
            if (cardToken != null && !StringsKt.isBlank(cardToken)) {
                getCardBalance(new CardToken(getPaymentCard().getCardToken(), CardTypeEnum.REWARDS_CARD));
                return;
            }
            r0<Boolean> r0VarIsLoading2 = isLoading();
            Boolean bool2 = Boolean.FALSE;
            r0VarIsLoading2.setValue(bool2);
            getShouldLockRadios().setValue(bool2);
        }
    }

    protected void onCleared() {
        super.onCleared();
        if (getListening()) {
            setListening(false);
            this.bus.unregister(this);
        }
    }

    public final void setRewardsCardValidator(@NotNull com.disney.wdpro.support.input.validation.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.rewardsCardValidator = eVar;
    }

    public final void setSecurityCodeValidator(@NotNull com.disney.wdpro.support.input.validation.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.securityCodeValidator = eVar;
    }
}
