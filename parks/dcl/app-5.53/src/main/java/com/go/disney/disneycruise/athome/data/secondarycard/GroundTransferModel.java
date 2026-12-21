package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GroundTransferModel implements CardRules {
    private CustomCardData attrs;

    public GroundTransferModel(CustomCardData customCardData) {
        this.attrs = customCardData;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        if (!isFreeze()) {
            if (isModifiable()) {
                if (isAcknowledged()) {
                    return new int[]{R.string.edit};
                }
                return getCoveredGuestCount() == 0 ? new int[]{R.string.add, R.string.dont_add} : new int[]{R.string.edit, R.string.dont_edit};
            }
            if (!isAcknowledged()) {
                return new int[]{R.string.next};
            }
        }
        return new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        if (this.attrs.getGroundCoveredGuestCount() == 0) {
            return CardRules.DECLINED;
        }
        if (this.attrs.isGroundPartiallyDeclined()) {
            return CardRules.PARTIAL_PURCHASE;
        }
        if (this.attrs.getGroundCoveredGuestCount() > 0 && !this.attrs.isGroundPartiallyDeclined()) {
            return CardRules.PURCHASED;
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        if (this.attrs.isAcknowledged()) {
            if (getCoveredGuestCount() == 0) {
                return CardRules.DECLINED;
            }
            if (this.attrs.isGroundPartiallyDeclined()) {
                return CardRules.PARTIAL_PURCHASE;
            }
            if (getCoveredGuestCount() > 0 && !this.attrs.isGroundPartiallyDeclined()) {
                return CardRules.PURCHASED;
            }
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getDescription() {
        if (!isFreeze() && !this.attrs.isAcknowledged()) {
            if (isModifiable()) {
                if (getCoveredGuestCount() == 0) {
                    return R.string.open_declined;
                }
                if (this.attrs.isGroundPartiallyDeclined()) {
                    return R.string.open_partial_purchased;
                }
                if (getCoveredGuestCount() > 0 && !this.attrs.isGroundPartiallyDeclined()) {
                    return R.string.open_purchased;
                }
            } else if (!isAgent()) {
                if (getCoveredGuestCount() == 0) {
                    return R.string.direct_open_declined;
                }
                if (this.attrs.isGroundPartiallyDeclined()) {
                    return R.string.direct_open_partial_purchased;
                }
                if (getCoveredGuestCount() > 0 && !this.attrs.isGroundPartiallyDeclined()) {
                    return R.string.direct_open_purchased;
                }
            } else {
                if (getCoveredGuestCount() == 0) {
                    return R.string.non_direct_open_declined;
                }
                if (this.attrs.isGroundPartiallyDeclined()) {
                    return R.string.non_direct_open_partial_purchased;
                }
                if (getCoveredGuestCount() > 0 && !this.attrs.isGroundPartiallyDeclined()) {
                    return R.string.non_direct_open_purchased;
                }
            }
        } else if (this.attrs.isGroundPartiallyDeclined()) {
            return R.string.covered_guests;
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTitleStatus() {
        return isClosed() ? getCloseString() : getOpenString();
    }

    private boolean isAgent() {
        return this.attrs.isAgent();
    }

    private boolean isFreeze() {
        return this.attrs.isFreezeWindow();
    }

    public boolean isModifiable() {
        return this.attrs.isGroundModifiable();
    }

    private boolean isAcknowledged() {
        return this.attrs.isAcknowledged();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isClosed() {
        return this.attrs.isFreezeWindow() || this.attrs.isAcknowledged();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCoveredGuestCount() {
        return this.attrs.getGroundCoveredGuestCount();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTotalGuestCount() {
        return this.attrs.getGuestCount();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getConfirmationNo() {
        return this.attrs.getConfirmationNo();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getOpenAcknowledgedData() {
        this.attrs.setAcknowledged(true);
        int[] iArr = new int[3];
        iArr[0] = getTitleStatus();
        iArr[1] = getDescription();
        if (getActionStrings().length > 0) {
            iArr[2] = getActionStrings()[0];
        }
        this.attrs.setAcknowledged(false);
        return iArr;
    }
}
