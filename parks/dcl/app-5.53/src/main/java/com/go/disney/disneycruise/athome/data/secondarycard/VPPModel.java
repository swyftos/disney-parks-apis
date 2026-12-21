package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VPPModel implements CardRules {
    private CustomCardData attrs;

    public VPPModel(CustomCardData attrs) {
        this.attrs = attrs;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        int closeString = getCloseString();
        if (!isClosed()) {
            if (!this.attrs.isCanViewInsurance()) {
                return new int[]{R.string.next};
            }
            if (this.attrs.isVPPModifiable()) {
                if (closeString == CardRules.DECLINED) {
                    return new int[]{R.string.add, R.string.dont_add};
                }
                if (closeString == CardRules.PURCHASED || closeString == CardRules.PARTIAL_COVERAGE) {
                    return new int[]{R.string.edit, R.string.dont_edit};
                }
            } else {
                return new int[]{R.string.next};
            }
        } else if (this.attrs.isVPPModifiable() && !isFreeze()) {
            if (closeString == CardRules.DECLINED) {
                return new int[]{R.string.add};
            }
            if (closeString == CardRules.PURCHASED || closeString == CardRules.PARTIAL_COVERAGE) {
                return new int[]{R.string.edit};
            }
        } else {
            return new int[]{CardRules.NIL};
        }
        return new int[]{CardRules.NIL};
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        if (!this.attrs.isCanViewInsurance()) {
            return CardRules.NOT_AVAILABLE;
        }
        if (getCoveredGuestCount() == 0) {
            return CardRules.DECLINED;
        }
        if (this.attrs.isVPPPartiallyDeclined()) {
            return CardRules.PARTIAL_COVERAGE;
        }
        if (getCoveredGuestCount() > 0 && !this.attrs.isVPPPartiallyDeclined()) {
            return CardRules.PURCHASED;
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getDescription() {
        int closeString = getCloseString();
        if (!isClosed()) {
            if (!this.attrs.isCanViewInsurance()) {
                return R.string.vpp_insurance_not_available;
            }
            if (this.attrs.isVPPModifiable()) {
                if (closeString == CardRules.DECLINED) {
                    return R.string.vpp_declined;
                }
                if (closeString == CardRules.PURCHASED) {
                    return R.string.vpp_purchased;
                }
                if (closeString == CardRules.PARTIAL_COVERAGE) {
                    return R.string.vpp_partial_purchase;
                }
            } else if (isAgent()) {
                if (closeString == CardRules.DECLINED) {
                    return R.string.vpp_agent_declined;
                }
                if (closeString == CardRules.PURCHASED) {
                    return R.string.vpp_agent_purchased;
                }
                if (closeString == CardRules.PARTIAL_COVERAGE) {
                    return R.string.vpp_agent_partial_purchase;
                }
            } else {
                if (closeString == CardRules.DECLINED) {
                    return R.string.vpp_direct_declined;
                }
                if (closeString == CardRules.PARTIAL_COVERAGE) {
                    return R.string.vpp_direct_partial_purchase;
                }
                if (closeString == CardRules.PURCHASED) {
                    return R.string.vpp_direct_purchased;
                }
            }
        } else if (closeString == CardRules.PARTIAL_COVERAGE) {
            return R.string.x_of_x_guests_added;
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isClosed() {
        return isFreeze() || isAcknowledged();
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

    public boolean isAcknowledged() {
        return this.attrs.isAcknowledged();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCoveredGuestCount() {
        return this.attrs.getVPPCoveredGuestCount();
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
        iArr[0] = getCloseString();
        iArr[1] = getDescription();
        if (getActionStrings().length > 0) {
            iArr[2] = getActionStrings()[0];
        }
        this.attrs.setAcknowledged(false);
        return iArr;
    }
}
