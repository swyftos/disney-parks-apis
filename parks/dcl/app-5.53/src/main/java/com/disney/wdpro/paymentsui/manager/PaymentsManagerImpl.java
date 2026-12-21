package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.payments.business.PaymentApiClient;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.SessionFilterEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentsManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJU\u0010&\u001a\u00020%2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#H\u0016¢\u0006\u0004\b&\u0010'J'\u0010,\u001a\u00020+2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020.2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b/\u00100J)\u00105\u001a\u0002042\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000202010\u001dH\u0016¢\u0006\u0004\b5\u00106J'\u0010<\u001a\u00020;2\u0006\u00107\u001a\u00020\u00062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000202H\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>¨\u0006?"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Lcom/disney/wdpro/payments/business/PaymentApiClient;", "paymentApiClient", "<init>", "(Lcom/disney/wdpro/payments/business/PaymentApiClient;)V", "", "sessionToken", "paymentClient", "authToken", "hmac", "hmacVersion", "", "retry", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "loadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "cardNumber", "reCapToken", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "tokenizeCreditCard", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "tokenizeGiftCard", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "tokenizeRewardsCard", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "clientId", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCardList", "", "ttp", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParams", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "updateCards", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "Lcom/disney/wdpro/payments/models/CardToken;", "cardTokens", "recapToken", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "checkGiftCardBalance", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "checkRewardsCardBalance", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "", "", "cardsToUnlock", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "unlockGiftCard", "(Ljava/util/List;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "tag", "", "severity", "message", "", "sendLogs", "(Ljava/lang/String;ILjava/lang/Object;)V", "Lcom/disney/wdpro/payments/business/PaymentApiClient;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PaymentsManagerImpl implements PaymentsManager {
    private final PaymentApiClient paymentApiClient;

    @Inject
    public PaymentsManagerImpl(PaymentApiClient paymentApiClient) {
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        this.paymentApiClient = paymentApiClient;
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.GetSessionEvent loadSession(String sessionToken, String paymentClient, String authToken, String hmac, String hmacVersion, boolean retry) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        PaymentsManager.GetSessionEvent getSessionEvent = new PaymentsManager.GetSessionEvent();
        try {
            getSessionEvent.setResult(this.paymentApiClient.getSessionByToken(sessionToken, paymentClient, authToken, hmac, hmacVersion, Boolean.valueOf(retry), new SessionFilterEnum[0]));
            return getSessionEvent;
        } catch (IOException e) {
            getSessionEvent.setException(e);
            return getSessionEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.TokenizeCreditEvent tokenizeCreditCard(String cardNumber, String reCapToken) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        PaymentsManager.TokenizeCreditEvent tokenizeCreditEvent = new PaymentsManager.TokenizeCreditEvent();
        try {
            tokenizeCreditEvent.setResult(this.paymentApiClient.tokenizeCard(cardNumber, CardTypeEnum.CREDIT_CARD, reCapToken));
            return tokenizeCreditEvent;
        } catch (IOException e) {
            tokenizeCreditEvent.setException(e);
            return tokenizeCreditEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.TokenizeGiftEvent tokenizeGiftCard(String cardNumber, String reCapToken) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        PaymentsManager.TokenizeGiftEvent tokenizeGiftEvent = new PaymentsManager.TokenizeGiftEvent();
        try {
            tokenizeGiftEvent.setResult(this.paymentApiClient.tokenizeCard(cardNumber, CardTypeEnum.GIFT_CARD, reCapToken));
            return tokenizeGiftEvent;
        } catch (IOException e) {
            tokenizeGiftEvent.setException(e);
            return tokenizeGiftEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.TokenizeRewardsEvent tokenizeRewardsCard(String cardNumber, String reCapToken) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        PaymentsManager.TokenizeRewardsEvent tokenizeRewardsEvent = new PaymentsManager.TokenizeRewardsEvent();
        try {
            tokenizeRewardsEvent.setResult(this.paymentApiClient.tokenizeCard(cardNumber, CardTypeEnum.REWARDS_CARD, reCapToken));
            return tokenizeRewardsEvent;
        } catch (IOException e) {
            tokenizeRewardsEvent.setException(e);
            return tokenizeRewardsEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.UpdateWalletCardEvent updateCards(String authToken, String clientId, List<DisplayCard> displayCardList, String reCapToken, Long ttp, FraudParameter... additionalParams) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(displayCardList, "displayCardList");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        PaymentsManager.UpdateWalletCardEvent updateWalletCardEvent = new PaymentsManager.UpdateWalletCardEvent(displayCardList);
        try {
            PaymentApiClient paymentApiClient = this.paymentApiClient;
            List<DisplayCard> list = displayCardList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((DisplayCard) it.next()).getDetails());
            }
            ProcessedCards processedCardsProcessPaymentWithOutSession = paymentApiClient.processPaymentWithOutSession(authToken, clientId, arrayList, reCapToken, ttp, (FraudParameter[]) Arrays.copyOf(additionalParams, additionalParams.length));
            if (processedCardsProcessPaymentWithOutSession == null) {
                updateWalletCardEvent.setResult(true);
                return updateWalletCardEvent;
            }
            updateWalletCardEvent.setResult(processedCardsProcessPaymentWithOutSession);
            return updateWalletCardEvent;
        } catch (IOException e) {
            updateWalletCardEvent.setException(e);
            return updateWalletCardEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.CheckGiftBalanceEvent checkGiftCardBalance(List<? extends CardToken> cardTokens, String recapToken) {
        Intrinsics.checkNotNullParameter(cardTokens, "cardTokens");
        PaymentsManager.CheckGiftBalanceEvent checkGiftBalanceEvent = new PaymentsManager.CheckGiftBalanceEvent();
        try {
            checkGiftBalanceEvent.setResult(this.paymentApiClient.getCardBalance(cardTokens, recapToken));
            return checkGiftBalanceEvent;
        } catch (IOException e) {
            checkGiftBalanceEvent.setException(e);
            return checkGiftBalanceEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.CheckRewardsBalanceEvent checkRewardsCardBalance(List<? extends CardToken> cardTokens, String recapToken) {
        Intrinsics.checkNotNullParameter(cardTokens, "cardTokens");
        PaymentsManager.CheckRewardsBalanceEvent checkRewardsBalanceEvent = new PaymentsManager.CheckRewardsBalanceEvent();
        try {
            checkRewardsBalanceEvent.setResult(this.paymentApiClient.getCardBalance(cardTokens, recapToken));
            return checkRewardsBalanceEvent;
        } catch (IOException e) {
            checkRewardsBalanceEvent.setException(e);
            return checkRewardsBalanceEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public PaymentsManager.UnlockGiftCardEvent unlockGiftCard(List<? extends Map<String, ? extends Object>> cardsToUnlock) {
        Intrinsics.checkNotNullParameter(cardsToUnlock, "cardsToUnlock");
        PaymentsManager.UnlockGiftCardEvent unlockGiftCardEvent = new PaymentsManager.UnlockGiftCardEvent();
        try {
            unlockGiftCardEvent.setResult(this.paymentApiClient.unlockGiftCard(cardsToUnlock));
            return unlockGiftCardEvent;
        } catch (IOException e) {
            unlockGiftCardEvent.setException(e);
            return unlockGiftCardEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public void sendLogs(String tag, int severity, Object message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            this.paymentApiClient.sendLogs(tag, severity, message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
