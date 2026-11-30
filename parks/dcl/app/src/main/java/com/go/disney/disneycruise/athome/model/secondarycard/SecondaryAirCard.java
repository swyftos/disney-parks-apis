package com.go.disney.disneycruise.athome.model.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;

/* JADX INFO: loaded from: classes5.dex */
public class SecondaryAirCard extends Card {
    private int cardType;
    public boolean isAcknowledge = false;
    private int title;

    public SecondaryAirCard(Integer cardType, int title) {
        this.cardType = cardType.intValue();
        this.title = title;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getTitle() {
        return this.title;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getViewLayout() {
        return R.layout.secondary_card_air;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getCardType() {
        return this.cardType;
    }
}
