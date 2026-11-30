package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;

/* JADX INFO: loaded from: classes5.dex */
public class GetStartedCardRules implements CardRules {
    private CustomCardData attrs;

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        return 0;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCoveredGuestCount() {
        return 0;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getDescription() {
        return 0;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        return 0;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTitleStatus() {
        return 0;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTotalGuestCount() {
        return 0;
    }

    public GetStartedCardRules(CustomCardData attrs) {
        this.attrs = attrs;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        return new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isClosed() {
        return this.attrs.isFreezeWindow();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getOpenAcknowledgedData() {
        return new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getConfirmationNo() {
        return this.attrs.getConfirmationNo();
    }
}
