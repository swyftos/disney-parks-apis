package com.go.disney.disneycruise.athome.model.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GetStartedCard extends Card {
    private int cardType;
    private int description;
    private int primaryActionText;
    private int title;

    public GetStartedCard(int cardType, int name, int description, int primaryActionText) {
        this.cardType = cardType;
        this.title = name;
        this.description = description;
        this.primaryActionText = primaryActionText;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getTitle() {
        return this.title;
    }

    public int getDescription() {
        return this.description;
    }

    public int getPrimaryActionText() {
        return this.primaryActionText;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getViewLayout() {
        return R.layout.get_started_card;
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card
    public int getCardType() {
        return this.cardType;
    }
}
