package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.MinuteBlock;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentsManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001:\f9:;<=>?@ABCDJ?\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017JU\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e\"\u00020\u001fH'¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\u00020'2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00192\b\u0010&\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b(\u0010)J'\u0010+\u001a\u00020*2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00192\b\u0010&\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u00020/2\u0018\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010-0\u0019H'¢\u0006\u0004\b0\u00101J'\u00107\u001a\u0002062\u0006\u00102\u001a\u00020\u00022\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u0001H'¢\u0006\u0004\b7\u00108¨\u0006E"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "", "", "sessionToken", "paymentClient", "authToken", "hmac", "hmacVersion", "", "retry", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "loadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "cardNumber", "reCapToken", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "tokenizeCreditCard", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "tokenizeGiftCard", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "tokenizeRewardsCard", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "clientId", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCardList", "", "ttp", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParams", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "updateCards", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "Lcom/disney/wdpro/payments/models/CardToken;", "cardTokens", "recapToken", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "checkGiftCardBalance", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "checkRewardsCardBalance", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "", "cardsToUnlock", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "unlockGiftCard", "(Ljava/util/List;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "tag", "", "severity", "message", "", "sendLogs", "(Ljava/lang/String;ILjava/lang/Object;)V", "CheckGiftBalanceEvent", "CheckRewardsBalanceEvent", "CheckoutPreviewEvent", "DeleteWalletCardEvent", "GetSessionEvent", "ProcessCardEvent", "SessionExtensionEvent", "TokenizeCreditEvent", "TokenizeGiftEvent", "TokenizeRewardsEvent", "UnlockGiftCardEvent", "UpdateWalletCardEvent", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PaymentsManager {

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/CardBalanceDetails;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CheckGiftBalanceEvent extends ResponseEvent<CardBalanceDetails> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/CardBalanceDetails;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CheckRewardsBalanceEvent extends ResponseEvent<CardBalanceDetails> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class CheckoutPreviewEvent extends ResponseEvent<Object> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/Session;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GetSessionEvent extends ResponseEvent<Session> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ProcessCardEvent extends ResponseEvent<ProcessedCards> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/MinuteBlock;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SessionExtensionEvent extends ResponseEvent<MinuteBlock> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/TokenizedCard;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TokenizeCreditEvent extends ResponseEvent<TokenizedCard> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/TokenizedCard;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TokenizeGiftEvent extends ResponseEvent<TokenizedCard> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/TokenizedCard;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class TokenizeRewardsEvent extends ResponseEvent<TokenizedCard> {
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class UnlockGiftCardEvent extends ResponseEvent<ProcessedCards> {
    }

    @UIEvent
    CheckGiftBalanceEvent checkGiftCardBalance(List<? extends CardToken> cardTokens, String recapToken);

    @UIEvent
    CheckRewardsBalanceEvent checkRewardsCardBalance(List<? extends CardToken> cardTokens, String recapToken);

    @UIEvent
    GetSessionEvent loadSession(String sessionToken, String paymentClient, String authToken, String hmac, String hmacVersion, boolean retry);

    @UIEvent
    void sendLogs(String tag, int severity, Object message);

    @UIEvent
    TokenizeCreditEvent tokenizeCreditCard(String cardNumber, String reCapToken);

    @UIEvent
    TokenizeGiftEvent tokenizeGiftCard(String cardNumber, String reCapToken);

    @UIEvent
    TokenizeRewardsEvent tokenizeRewardsCard(String cardNumber, String reCapToken);

    @UIEvent
    UnlockGiftCardEvent unlockGiftCard(List<? extends Map<String, ? extends Object>> cardsToUnlock);

    @UIEvent
    UpdateWalletCardEvent updateCards(String authToken, String clientId, List<DisplayCard> displayCardList, String reCapToken, Long ttp, FraudParameter... additionalParams);

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "displayCardList", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "(Ljava/util/List;)V", "getDisplayCardList", "()Ljava/util/List;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class UpdateWalletCardEvent extends ResponseEvent<ProcessedCards> {
        private final List<DisplayCard> displayCardList;

        public UpdateWalletCardEvent(List<DisplayCard> displayCardList) {
            Intrinsics.checkNotNullParameter(displayCardList, "displayCardList");
            this.displayCardList = displayCardList;
        }

        public final List<DisplayCard> getDisplayCardList() {
            return this.displayCardList;
        }
    }

    /* JADX INFO: compiled from: PaymentsManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "", "token", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class DeleteWalletCardEvent extends ResponseEvent<Object> {
        private final String token;

        public final String getToken() {
            return this.token;
        }
    }
}
