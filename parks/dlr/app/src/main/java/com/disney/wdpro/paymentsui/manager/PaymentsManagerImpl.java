package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.payments.business.PaymentApiClient;
import com.disney.wdpro.payments.models.AppConstant;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.SessionFilterEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J8\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\tH\u0016JI\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#H\u0016¢\u0006\u0002\u0010$JI\u0010%\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#H\u0016¢\u0006\u0002\u0010$JI\u0010&\u001a\u00020'2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020#0\"\"\u00020#H\u0016¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020.2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001cH\u0016J\u0016\u00101\u001a\u0002022\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001cH\u0016J(\u00103\u001a\u0002042\u0006\u0010\b\u001a\u00020\t2\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0016J\u001f\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0002\u0010=J\"\u0010>\u001a\u00020?2\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020B0A0\u001cH\u0016J\u0010\u0010C\u001a\u00020D2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\tH\u0016J \u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020<2\u0006\u0010L\u001a\u00020BH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "paymentApiClient", "Lcom/disney/wdpro/payments/business/PaymentApiClient;", "<init>", "(Lcom/disney/wdpro/payments/business/PaymentApiClient;)V", "loadCheckoutPreview", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;", "authToken", "", "paymentClient", "loadSession", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "sessionToken", "hmac", "hmacVersion", "retry", "", "tokenizeCreditCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", PaymentsConstants.CARD_NUMBER, "tokenizeGiftCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "tokenizeRewardsCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "processCardsAnon", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", PaymentsConstants.EXTRA_CARD_DETAILS, "", "Lcom/disney/wdpro/payments/models/CardDetails;", "isRetry", "ttp", "", "additionalParameters", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", "processCardsLoggedIn", "updateCards", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "clientId", "displayCardList", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "additionalParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "checkGiftCardBalance", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "cardTokens", "Lcom/disney/wdpro/payments/models/CardToken;", "checkRewardsCardBalance", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "deleteWalletCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;", "token", "walletKey", "env", "extendSessionTTL", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "authzToken", "minutes", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "unlockGiftCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "cardsToUnlock", "", "", "refreshWalletCardsList", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$WalletRefreshEvent;", "filterNickname", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$NicknameFilterEvent;", "nickname", "sendLogs", "", "tag", AppConstant.SEVERITY, "message", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentsManagerImpl.kt\ncom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1563#2:213\n1634#2,3:214\n*S KotlinDebug\n*F\n+ 1 PaymentsManagerImpl.kt\ncom/disney/wdpro/paymentsui/manager/PaymentsManagerImpl\n*L\n112#1:213\n112#1:214,3\n*E\n"})
public final class PaymentsManagerImpl implements PaymentsManager {

    @NotNull
    private final PaymentApiClient paymentApiClient;

    @Inject
    public PaymentsManagerImpl(@NotNull PaymentApiClient paymentApiClient) {
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        this.paymentApiClient = paymentApiClient;
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.CheckGiftBalanceEvent checkGiftCardBalance(@NotNull List<? extends CardToken> cardTokens) {
        Intrinsics.checkNotNullParameter(cardTokens, "cardTokens");
        PaymentsManager.CheckGiftBalanceEvent checkGiftBalanceEvent = new PaymentsManager.CheckGiftBalanceEvent();
        try {
            checkGiftBalanceEvent.setResult(this.paymentApiClient.getCardBalance(cardTokens));
            return checkGiftBalanceEvent;
        } catch (IOException e) {
            checkGiftBalanceEvent.setException(e);
            return checkGiftBalanceEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.CheckRewardsBalanceEvent checkRewardsCardBalance(@NotNull List<? extends CardToken> cardTokens) {
        Intrinsics.checkNotNullParameter(cardTokens, "cardTokens");
        PaymentsManager.CheckRewardsBalanceEvent checkRewardsBalanceEvent = new PaymentsManager.CheckRewardsBalanceEvent();
        try {
            checkRewardsBalanceEvent.setResult(this.paymentApiClient.getCardBalance(cardTokens));
            return checkRewardsBalanceEvent;
        } catch (IOException e) {
            checkRewardsBalanceEvent.setException(e);
            return checkRewardsBalanceEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.DeleteWalletCardEvent deleteWalletCard(@NotNull String authToken, @NotNull String token, @NotNull String walletKey, @NotNull String env) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(walletKey, "walletKey");
        Intrinsics.checkNotNullParameter(env, "env");
        PaymentsManager.DeleteWalletCardEvent deleteWalletCardEvent = new PaymentsManager.DeleteWalletCardEvent(token);
        try {
            deleteWalletCardEvent.setResult(this.paymentApiClient.removeCardFromWallet(authToken, token));
            return deleteWalletCardEvent;
        } catch (IOException e) {
            deleteWalletCardEvent.setException(e);
            return deleteWalletCardEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.SessionExtensionEvent extendSessionTTL(@NotNull String authzToken, @Nullable Integer minutes) {
        Intrinsics.checkNotNullParameter(authzToken, "authzToken");
        PaymentsManager.SessionExtensionEvent sessionExtensionEvent = new PaymentsManager.SessionExtensionEvent();
        try {
            sessionExtensionEvent.setResult(this.paymentApiClient.extendSessionTTL(authzToken, minutes));
            return sessionExtensionEvent;
        } catch (IOException e) {
            sessionExtensionEvent.setException(e);
            return sessionExtensionEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.NicknameFilterEvent filterNickname(@NotNull String nickname) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        PaymentsManager.NicknameFilterEvent nicknameFilterEvent = new PaymentsManager.NicknameFilterEvent();
        try {
            nicknameFilterEvent.setResult(this.paymentApiClient.checkNicknameForDirtyWords(nickname));
            return nicknameFilterEvent;
        } catch (IOException e) {
            nicknameFilterEvent.setException(e);
            return nicknameFilterEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.CheckoutPreviewEvent loadCheckoutPreview(@NotNull String authToken, @NotNull String paymentClient) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        PaymentsManager.CheckoutPreviewEvent checkoutPreviewEvent = new PaymentsManager.CheckoutPreviewEvent();
        try {
            checkoutPreviewEvent.setResult(this.paymentApiClient.getCheckoutPreview(paymentClient, authToken));
            return checkoutPreviewEvent;
        } catch (IOException e) {
            checkoutPreviewEvent.setException(e);
            return checkoutPreviewEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.GetSessionEvent loadSession(@NotNull String sessionToken, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, @NotNull String hmacVersion, boolean retry) {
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
    @NotNull
    public PaymentsManager.ProcessCardEvent processCardsAnon(@NotNull String authToken, @NotNull List<? extends CardDetails> cardDetails, boolean isRetry, @Nullable Long ttp, @NotNull FraudParameter... additionalParameters) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(cardDetails, PaymentsConstants.EXTRA_CARD_DETAILS);
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        PaymentsManager.ProcessCardEvent processCardEvent = new PaymentsManager.ProcessCardEvent();
        try {
            ProcessedCards processedCardsProcessPaymentAnonymous = this.paymentApiClient.processPaymentAnonymous(authToken, cardDetails, Boolean.valueOf(isRetry), ttp, (FraudParameter[]) Arrays.copyOf(additionalParameters, additionalParameters.length));
            if (processedCardsProcessPaymentAnonymous == null) {
                processCardEvent.setResult(true);
                return processCardEvent;
            }
            processCardEvent.setResult(processedCardsProcessPaymentAnonymous);
            return processCardEvent;
        } catch (IOException e) {
            processCardEvent.setException(e);
            return processCardEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.ProcessCardEvent processCardsLoggedIn(@NotNull String authToken, @NotNull List<? extends CardDetails> cardDetails, boolean isRetry, @Nullable Long ttp, @NotNull FraudParameter... additionalParameters) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(cardDetails, PaymentsConstants.EXTRA_CARD_DETAILS);
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        PaymentsManager.ProcessCardEvent processCardEvent = new PaymentsManager.ProcessCardEvent();
        try {
            ProcessedCards processedCardsProcessPaymentLoggedIn = this.paymentApiClient.processPaymentLoggedIn(authToken, cardDetails, Boolean.valueOf(isRetry), ttp, Boolean.FALSE, (FraudParameter[]) Arrays.copyOf(additionalParameters, additionalParameters.length));
            if (processedCardsProcessPaymentLoggedIn == null) {
                processCardEvent.setResult(true);
                return processCardEvent;
            }
            processCardEvent.setResult(processedCardsProcessPaymentLoggedIn);
            return processCardEvent;
        } catch (IOException e) {
            processCardEvent.setException(e);
            return processCardEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.WalletRefreshEvent refreshWalletCardsList(@NotNull String authToken) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        PaymentsManager.WalletRefreshEvent walletRefreshEvent = new PaymentsManager.WalletRefreshEvent();
        try {
            walletRefreshEvent.setResult(this.paymentApiClient.refreshWalletCardsList(authToken));
            return walletRefreshEvent;
        } catch (IOException e) {
            walletRefreshEvent.setException(e);
            return walletRefreshEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    public void sendLogs(@NotNull String tag, int severity, @NotNull Object message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            this.paymentApiClient.sendLogs(tag, severity, message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.TokenizeCreditEvent tokenizeCreditCard(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        PaymentsManager.TokenizeCreditEvent tokenizeCreditEvent = new PaymentsManager.TokenizeCreditEvent();
        try {
            tokenizeCreditEvent.setResult(this.paymentApiClient.tokenizeCard(cardNumber, CardTypeEnum.CREDIT_CARD));
            return tokenizeCreditEvent;
        } catch (IOException e) {
            tokenizeCreditEvent.setException(e);
            return tokenizeCreditEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.TokenizeGiftEvent tokenizeGiftCard(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        PaymentsManager.TokenizeGiftEvent tokenizeGiftEvent = new PaymentsManager.TokenizeGiftEvent();
        try {
            tokenizeGiftEvent.setResult(this.paymentApiClient.tokenizeCard(cardNumber, CardTypeEnum.GIFT_CARD));
            return tokenizeGiftEvent;
        } catch (IOException e) {
            tokenizeGiftEvent.setException(e);
            return tokenizeGiftEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.TokenizeRewardsEvent tokenizeRewardsCard(@NotNull String cardNumber) {
        Intrinsics.checkNotNullParameter(cardNumber, PaymentsConstants.CARD_NUMBER);
        PaymentsManager.TokenizeRewardsEvent tokenizeRewardsEvent = new PaymentsManager.TokenizeRewardsEvent();
        try {
            tokenizeRewardsEvent.setResult(this.paymentApiClient.tokenizeCard(cardNumber, CardTypeEnum.REWARDS_CARD));
            return tokenizeRewardsEvent;
        } catch (IOException e) {
            tokenizeRewardsEvent.setException(e);
            return tokenizeRewardsEvent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.manager.PaymentsManager
    @NotNull
    public PaymentsManager.UnlockGiftCardEvent unlockGiftCard(@NotNull List<? extends Map<String, ? extends Object>> cardsToUnlock) {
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
    @NotNull
    public PaymentsManager.UpdateWalletCardEvent updateCards(@NotNull String authToken, @NotNull String clientId, @NotNull List<DisplayCard> displayCardList, @Nullable Long ttp, @NotNull FraudParameter... additionalParams) {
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
            ProcessedCards processedCardsProcessPaymentWithOutSession = paymentApiClient.processPaymentWithOutSession(authToken, clientId, arrayList, ttp, (FraudParameter[]) Arrays.copyOf(additionalParams, additionalParams.length));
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
}
