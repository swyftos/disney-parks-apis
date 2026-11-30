package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.opp.dine.model.CardsProcessedResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.payments.models.ProcessedCards;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\t\u001a\u00020\u0007*\u00020\b\u001a\u0014\u0010\n\u001a\u00020\u000b*\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0001\u001a\u0016\u0010\r\u001a\u00020\u0001*\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"DECLINED_GIFT_CARD_KEY", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "DECLINED_REWARDS_CARD_KEY", "DECLINED_CREDIT_CARD", "GIFT_CARD_TITLE", "REWARDS_CARD_TITLE", "storeValueCardFailure", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/model/CardsProcessedResponse;", "declinedCreditCard", "getAlertMessageAndTitle", "Lcom/disney/wdpro/opp/dine/review/util/AlertData;", "default", "getDpayErrorMessageOrDefault", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CardsProcessedResponseExtKt {

    @NotNull
    private static final String DECLINED_CREDIT_CARD = "d_credit_card";

    @NotNull
    private static final String DECLINED_GIFT_CARD_KEY = "d_gift_card";

    @NotNull
    private static final String DECLINED_REWARDS_CARD_KEY = "d_rewards_card";

    @NotNull
    private static final String GIFT_CARD_TITLE = "GCProcessingError";

    @NotNull
    private static final String REWARDS_CARD_TITLE = "RCProcessingError";

    public static final boolean declinedCreditCard(@NotNull CardsProcessedResponse cardsProcessedResponse) {
        String suggestedErrorKey;
        Intrinsics.checkNotNullParameter(cardsProcessedResponse, "<this>");
        ProcessedCards processedCards = cardsProcessedResponse.getProcessedCards();
        if (processedCards == null || (suggestedErrorKey = processedCards.getSuggestedErrorKey()) == null) {
            suggestedErrorKey = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return StringsKt.contains$default(suggestedErrorKey, DECLINED_CREDIT_CARD, false, 2, (Object) null);
    }

    @NotNull
    public static final AlertData getAlertMessageAndTitle(@NotNull CardsProcessedResponse cardsProcessedResponse, @NotNull String str) {
        String dpayErrorMessageOrDefault;
        String suggestedErrorKey;
        Intrinsics.checkNotNullParameter(cardsProcessedResponse, "<this>");
        Intrinsics.checkNotNullParameter(str, "default");
        String str2 = null;
        if (cardsProcessedResponse.getError() != null) {
            dpayErrorMessageOrDefault = getDpayErrorMessageOrDefault(cardsProcessedResponse, str);
            ProcessedCards processedCards = cardsProcessedResponse.getProcessedCards();
            if (processedCards == null || (suggestedErrorKey = processedCards.getSuggestedErrorKey()) == null) {
                suggestedErrorKey = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            if (StringsKt.contains$default(suggestedErrorKey, DECLINED_GIFT_CARD_KEY, false, 2, (Object) null)) {
                str2 = GIFT_CARD_TITLE;
            } else if (StringsKt.contains$default(suggestedErrorKey, DECLINED_REWARDS_CARD_KEY, false, 2, (Object) null)) {
                str2 = REWARDS_CARD_TITLE;
            }
        } else {
            dpayErrorMessageOrDefault = null;
        }
        return new AlertData(str2, dpayErrorMessageOrDefault);
    }

    public static /* synthetic */ AlertData getAlertMessageAndTitle$default(CardsProcessedResponse cardsProcessedResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return getAlertMessageAndTitle(cardsProcessedResponse, str);
    }

    private static final String getDpayErrorMessageOrDefault(CardsProcessedResponse cardsProcessedResponse, String str) {
        Throwable error;
        String message;
        return ((!declinedCreditCard(cardsProcessedResponse) && !storeValueCardFailure(cardsProcessedResponse)) || (error = cardsProcessedResponse.getError()) == null || (message = error.getMessage()) == null) ? str : message;
    }

    static /* synthetic */ String getDpayErrorMessageOrDefault$default(CardsProcessedResponse cardsProcessedResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return getDpayErrorMessageOrDefault(cardsProcessedResponse, str);
    }

    public static final boolean storeValueCardFailure(@NotNull CardsProcessedResponse cardsProcessedResponse) {
        String suggestedErrorKey;
        Intrinsics.checkNotNullParameter(cardsProcessedResponse, "<this>");
        ProcessedCards processedCards = cardsProcessedResponse.getProcessedCards();
        if (processedCards == null || (suggestedErrorKey = processedCards.getSuggestedErrorKey()) == null) {
            suggestedErrorKey = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return StringsKt.contains$default(suggestedErrorKey, DECLINED_REWARDS_CARD_KEY, false, 2, (Object) null) || StringsKt.contains$default(suggestedErrorKey, DECLINED_GIFT_CARD_KEY, false, 2, (Object) null);
    }
}
