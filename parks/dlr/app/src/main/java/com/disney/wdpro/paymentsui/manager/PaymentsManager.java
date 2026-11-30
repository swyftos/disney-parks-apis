package com.disney.wdpro.paymentsui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.payments.models.AppConstant;
import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.CheckoutPreviewResponse;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.MinuteBlock;
import com.disney.wdpro.payments.models.NicknameFilterResponse;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.RemoveEntryResponse;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.WalletRefreshResponse;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001:\u000eGHIJKLMNOPQRSTJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J8\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H'J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0005H'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0005H'JI\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e\"\u00020\u001fH'¢\u0006\u0002\u0010 JI\u0010!\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e\"\u00020\u001fH'¢\u0006\u0002\u0010 JI\u0010\"\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e\"\u00020\u001fH'¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0018H'J\u0016\u0010,\u001a\u00020-2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0018H'J(\u0010.\u001a\u00020/2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H'J\u001f\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u000107H'¢\u0006\u0002\u00108J\"\u00109\u001a\u00020:2\u0018\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010<0\u0018H'J\u0010\u0010=\u001a\u00020>2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0005H'J \u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u0002072\u0006\u0010F\u001a\u00020\u0001H'¨\u0006UÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "", "loadCheckoutPreview", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;", "authToken", "", "paymentClient", "loadSession", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "sessionToken", "hmac", "hmacVersion", "retry", "", "tokenizeCreditCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", PaymentsConstants.CARD_NUMBER, "tokenizeGiftCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "tokenizeRewardsCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "processCardsAnon", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", PaymentsConstants.EXTRA_CARD_DETAILS, "", "Lcom/disney/wdpro/payments/models/CardDetails;", "isRetry", "ttp", "", "additionalParams", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", "processCardsLoggedIn", "updateCards", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "clientId", "displayCardList", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;[Lcom/disney/wdpro/payments/models/FraudParameter;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "checkGiftCardBalance", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "cardTokens", "Lcom/disney/wdpro/payments/models/CardToken;", "checkRewardsCardBalance", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "deleteWalletCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;", "token", "walletKey", "env", "extendSessionTTL", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "authzToken", "minutes", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "unlockGiftCard", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "cardsToUnlock", "", "refreshWalletCardsList", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$WalletRefreshEvent;", "filterNickname", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$NicknameFilterEvent;", "nickname", "sendLogs", "", "tag", AppConstant.SEVERITY, "message", "CheckoutPreviewEvent", "GetSessionEvent", "TokenizeCreditEvent", "TokenizeGiftEvent", "TokenizeRewardsEvent", "ProcessCardEvent", "UpdateWalletCardEvent", "CheckGiftBalanceEvent", "CheckRewardsBalanceEvent", "DeleteWalletCardEvent", "SessionExtensionEvent", "UnlockGiftCardEvent", "WalletRefreshEvent", "NicknameFilterEvent", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentsManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckGiftBalanceEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/CardBalanceDetails;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckGiftBalanceEvent extends t<CardBalanceDetails> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckRewardsBalanceEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/CardBalanceDetails;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckRewardsBalanceEvent extends t<CardBalanceDetails> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$CheckoutPreviewEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/CheckoutPreviewResponse;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckoutPreviewEvent extends t<CheckoutPreviewResponse> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$DeleteWalletCardEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/RemoveEntryResponse;", "", "token", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeleteWalletCardEvent extends t<RemoveEntryResponse> {

        @NotNull
        private final String token;

        public DeleteWalletCardEvent(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "token");
            this.token = str;
        }

        @NotNull
        public final String getToken() {
            return this.token;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$GetSessionEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/Session;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GetSessionEvent extends t<Session> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$NicknameFilterEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/NicknameFilterResponse;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NicknameFilterEvent extends t<NicknameFilterResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$ProcessCardEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProcessCardEvent extends t<ProcessedCards> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$SessionExtensionEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/MinuteBlock;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SessionExtensionEvent extends t<MinuteBlock> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeCreditEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/TokenizedCard;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TokenizeCreditEvent extends t<TokenizedCard> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeGiftEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/TokenizedCard;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TokenizeGiftEvent extends t<TokenizedCard> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$TokenizeRewardsEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/TokenizedCard;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TokenizeRewardsEvent extends t<TokenizedCard> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UnlockGiftCardEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UnlockGiftCardEvent extends t<ProcessedCards> {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$UpdateWalletCardEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCardList", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getDisplayCardList", "()Ljava/util/List;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateWalletCardEvent extends t<ProcessedCards> {

        @NotNull
        private final List<DisplayCard> displayCardList;

        public UpdateWalletCardEvent(@NotNull List<DisplayCard> list) {
            Intrinsics.checkNotNullParameter(list, "displayCardList");
            this.displayCardList = list;
        }

        @NotNull
        public final List<DisplayCard> getDisplayCardList() {
            return this.displayCardList;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/manager/PaymentsManager$WalletRefreshEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/payments/models/WalletRefreshResponse;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WalletRefreshEvent extends t<WalletRefreshResponse> {
    }

    @UIEvent
    @NotNull
    CheckGiftBalanceEvent checkGiftCardBalance(@NotNull List<? extends CardToken> cardTokens);

    @UIEvent
    @NotNull
    CheckRewardsBalanceEvent checkRewardsCardBalance(@NotNull List<? extends CardToken> cardTokens);

    @UIEvent
    @NotNull
    DeleteWalletCardEvent deleteWalletCard(@NotNull String authToken, @NotNull String token, @NotNull String walletKey, @NotNull String env);

    @UIEvent
    @NotNull
    SessionExtensionEvent extendSessionTTL(@NotNull String authzToken, @Nullable Integer minutes);

    @UIEvent
    @NotNull
    NicknameFilterEvent filterNickname(@NotNull String nickname);

    @UIEvent
    @NotNull
    CheckoutPreviewEvent loadCheckoutPreview(@NotNull String authToken, @NotNull String paymentClient);

    @UIEvent
    @NotNull
    GetSessionEvent loadSession(@NotNull String sessionToken, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, @NotNull String hmacVersion, boolean retry);

    @UIEvent
    @NotNull
    ProcessCardEvent processCardsAnon(@NotNull String authToken, @NotNull List<? extends CardDetails> cardDetails, boolean isRetry, @Nullable Long ttp, @NotNull FraudParameter... additionalParams);

    @UIEvent
    @NotNull
    ProcessCardEvent processCardsLoggedIn(@NotNull String authToken, @NotNull List<? extends CardDetails> cardDetails, boolean isRetry, @Nullable Long ttp, @NotNull FraudParameter... additionalParams);

    @UIEvent
    @NotNull
    WalletRefreshEvent refreshWalletCardsList(@NotNull String authToken);

    @UIEvent
    void sendLogs(@NotNull String tag, int severity, @NotNull Object message);

    @UIEvent
    @NotNull
    TokenizeCreditEvent tokenizeCreditCard(@NotNull String cardNumber);

    @UIEvent
    @NotNull
    TokenizeGiftEvent tokenizeGiftCard(@NotNull String cardNumber);

    @UIEvent
    @NotNull
    TokenizeRewardsEvent tokenizeRewardsCard(@NotNull String cardNumber);

    @UIEvent
    @NotNull
    UnlockGiftCardEvent unlockGiftCard(@NotNull List<? extends Map<String, ? extends Object>> cardsToUnlock);

    @UIEvent
    @NotNull
    UpdateWalletCardEvent updateCards(@NotNull String authToken, @NotNull String clientId, @NotNull List<DisplayCard> displayCardList, @Nullable Long ttp, @NotNull FraudParameter... additionalParams);
}
