package com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.secondarycard.CardRules;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData.Builder;
import com.go.disney.disneycruise.athome.model.secondarycard.DashboardSecondaryCard;
import com.go.disney.disneycruise.athome.model.secondarycard.GenericSecondaryCard;
import com.go.disney.disneycruise.athome.model.secondarycard.GetStartedCard;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CardsManager {
    private List<Integer> acknowledgedCards;
    private Map<Integer, Integer> allCards;
    private final CustomCardData cardData;

    /* JADX INFO: Access modifiers changed from: private */
    interface CardsManagerInterface {
        void addCard(Card card);
    }

    public CardsManager(List<Integer> acknowledgedCards, CustomCardData cardData, AtHomeConfigPreference atHomeConfigPreference) {
        this.acknowledgedCards = acknowledgedCards;
        this.cardData = cardData;
        this.allCards = getAllCards(atHomeConfigPreference);
    }

    public List<Card> getUnAcknowledgedCards(AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference) {
        final CardsManager cardsManager;
        final AtHomeAnalytics atHomeAnalytics2;
        final AtHomeConfigPreference atHomeConfigPreference2;
        Card genericSecondaryCard;
        final ArrayList arrayList = new ArrayList();
        CustomCardData customCardData = this.cardData;
        Objects.requireNonNull(customCardData);
        final CustomCardData customCardDataBuild = customCardData.new Builder().reservationType().confirmationNo().freezeWindows().adult().agent().insurance().specialRequestOrServices().build();
        for (Map.Entry<Integer, Integer> entry : this.allCards.entrySet()) {
            if (this.acknowledgedCards.contains(entry.getKey())) {
                cardsManager = this;
                atHomeAnalytics2 = atHomeAnalytics;
                atHomeConfigPreference2 = atHomeConfigPreference;
            } else {
                cardsManager = this;
                atHomeAnalytics2 = atHomeAnalytics;
                atHomeConfigPreference2 = atHomeConfigPreference;
                CardsManagerInterface cardsManagerInterface = new CardsManagerInterface() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardsManager$$ExternalSyntheticLambda1
                    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardsManager.CardsManagerInterface
                    public final void addCard(Card card) {
                        this.f$0.lambda$getUnAcknowledgedCards$0(customCardDataBuild, atHomeAnalytics2, atHomeConfigPreference2, arrayList, card);
                    }
                };
                if ((cardsManager.cardData.getDineSeatingPreference() != null && cardsManager.cardData.getDineSeatingPreference().getDashboardCard() != null && cardsManager.cardData.getDineSeatingPreference().getAcknowledgedCard() != null && atHomeConfigPreference2.isDiningWaitlistFeatureEnabled() && entry.getKey().intValue() == 14) || (cardsManager.cardData.getPrepaidGratuities() != null && atHomeConfigPreference2.isPrePaidGratuitiesFeatureEnabled() && entry.getKey().intValue() == 40)) {
                    genericSecondaryCard = new DashboardSecondaryCard(entry.getKey().intValue(), entry.getValue().intValue());
                } else {
                    genericSecondaryCard = new GenericSecondaryCard(entry.getKey().intValue(), entry.getValue().intValue());
                }
                cardsManagerInterface.addCard(genericSecondaryCard);
            }
            this = cardsManager;
            atHomeAnalytics = atHomeAnalytics2;
            atHomeConfigPreference = atHomeConfigPreference2;
        }
        CardsManager cardsManager2 = this;
        AtHomeAnalytics atHomeAnalytics3 = atHomeAnalytics;
        AtHomeConfigPreference atHomeConfigPreference3 = atHomeConfigPreference;
        if (!arrayList.isEmpty() && !cardsManager2.acknowledgedCards.contains(13)) {
            GetStartedCard getStartedCard = new GetStartedCard(13, R.string.get_started_title, R.string.get_started_copy, R.string.get_started_button_text);
            getStartedCard.buildCardRules(cardsManager2.cardData, customCardDataBuild, false, atHomeAnalytics3, atHomeConfigPreference3);
            arrayList.add(0, getStartedCard);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getUnAcknowledgedCards$0(CustomCardData customCardData, AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference, List list, Card card) {
        card.buildCardRules(this.cardData, customCardData, false, atHomeAnalytics, atHomeConfigPreference);
        CardRules cardRules = card.getCardRules();
        if (cardRules != null && !cardRules.isClosed()) {
            list.add(card);
        }
        if (card.getCardType() == 15 && cardRules.isClosed()) {
            this.acknowledgedCards.add(15);
        }
    }

    public List<Card> getCards(AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference) {
        Card genericSecondaryCard;
        final ArrayList arrayList = new ArrayList();
        CustomCardData customCardData = this.cardData;
        Objects.requireNonNull(customCardData);
        final CustomCardData customCardDataBuild = customCardData.new Builder().reservationType().confirmationNo().freezeWindows().adult().agent().build();
        for (final Map.Entry<Integer, Integer> entry : this.allCards.entrySet()) {
            final CardsManager cardsManager = this;
            final AtHomeAnalytics atHomeAnalytics2 = atHomeAnalytics;
            final AtHomeConfigPreference atHomeConfigPreference2 = atHomeConfigPreference;
            CardsManagerInterface cardsManagerInterface = new CardsManagerInterface() { // from class: com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardsManager$$ExternalSyntheticLambda0
                @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.CardsManager.CardsManagerInterface
                public final void addCard(Card card) {
                    this.f$0.lambda$getCards$1(customCardDataBuild, entry, atHomeAnalytics2, atHomeConfigPreference2, arrayList, card);
                }
            };
            if ((cardsManager.cardData.getDineSeatingPreference() != null && cardsManager.cardData.getDineSeatingPreference().getDashboardCard() != null && atHomeConfigPreference2.isDiningWaitlistFeatureEnabled() && entry.getKey().intValue() == 14) || (cardsManager.cardData.getPrepaidGratuities() != null && cardsManager.cardData.getPrepaidGratuities().getDashboardCard() != null && atHomeConfigPreference2.isPrePaidGratuitiesFeatureEnabled() && entry.getKey().intValue() == 40)) {
                genericSecondaryCard = new DashboardSecondaryCard(entry.getKey().intValue(), entry.getValue().intValue());
            } else {
                genericSecondaryCard = new GenericSecondaryCard(entry.getKey().intValue(), entry.getValue().intValue());
            }
            cardsManagerInterface.addCard(genericSecondaryCard);
            this = cardsManager;
            atHomeAnalytics = atHomeAnalytics2;
            atHomeConfigPreference = atHomeConfigPreference2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getCards$1(CustomCardData customCardData, Map.Entry entry, AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference, List list, Card card) {
        card.buildCardRules(this.cardData, customCardData, this.acknowledgedCards.contains(entry.getKey()), atHomeAnalytics, atHomeConfigPreference);
        list.add(card);
    }

    public int totalCount() {
        return this.allCards.size();
    }

    private Map<Integer, Integer> getAllCards(AtHomeConfigPreference atHomeConfigPreference) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(14, Integer.valueOf(R.string.dining_title));
        if ((this.cardData.getInsurance() != null && this.cardData.isAgent()) || (!this.cardData.isAgent() && !this.cardData.isForeignCurrency())) {
            linkedHashMap.put(15, Integer.valueOf(R.string.vacation_protection_plan));
        }
        linkedHashMap.put(16, Integer.valueOf(R.string.ground_transport_title));
        if (atHomeConfigPreference.isPrePaidGratuitiesFeatureEnabled() && this.cardData.getPrepaidGratuities() != null) {
            linkedHashMap.put(40, Integer.valueOf(R.string.pre_paid_gratuity));
        }
        linkedHashMap.put(17, Integer.valueOf(R.string.air_transport_title));
        linkedHashMap.put(18, Integer.valueOf(R.string.special_req_title));
        return linkedHashMap;
    }
}
