package com.go.disney.disneycruise.athome.model.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GenericSecondaryCard extends Card {
    private int cardType;
    private int title;
    public boolean isAcknowledge = false;
    public boolean acknowledgementInProgress = false;

    public GenericSecondaryCard(int cardType, int title) {
        this.cardType = cardType;
        this.title = title;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getTitle() {
        return this.title;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getViewLayout() {
        return R.layout.secondary_card_row;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getCardType() {
        return this.cardType;
    }
}
