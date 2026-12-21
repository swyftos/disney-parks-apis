package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AirCardModel implements CardRules {
    private CustomCardData attrs;

    public AirCardModel(CustomCardData attrs) {
        this.attrs = attrs;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        if (this.attrs.isCanViewFlight()) {
            return !isClosed() ? new int[]{R.string.view_details, R.string.next} : new int[]{R.string.view_details};
        }
        return !isClosed() ? new int[]{R.string.learn_more, R.string.next} : new int[]{R.string.learn_more};
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        return this.attrs.isCanViewFlight() ? R.string.confirmed : R.string.none;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        return this.attrs.isCanViewFlight() ? R.string.confirmed : R.string.empty_string;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTitleStatus() {
        return isClosed() ? getCloseString() : getOpenString();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isClosed() {
        return this.attrs.isFreezeWindow() || this.attrs.isAcknowledged();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getDescription() {
        return this.attrs.isCanViewFlight() ? R.string.has_air : R.string.no_air;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getOpenAcknowledgedData() {
        return this.attrs.isCanViewFlight() ? new int[]{getCloseString(), R.string.view_details} : new int[]{getCloseString(), R.string.learn_more};
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getConfirmationNo() {
        return this.attrs.getConfirmationNo();
    }
}
