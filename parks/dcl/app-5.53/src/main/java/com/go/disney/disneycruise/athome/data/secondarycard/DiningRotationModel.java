package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.athome.model.reservation.DineSeatingPreference;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DiningRotationModel implements CardRules {
    private static final String DINE_SEATING_TYPE_MULTI = "MULTI";
    private static final String MAIN = "MAIN";
    private final CustomCardData attrs;
    private final DineSeatingPreference dineSeatingPreference;
    private final Boolean isDiningWaitListFeatureEnabled;

    public DiningRotationModel(CustomCardData attrs, Boolean isDiningWaitListFeatureEnabled) {
        this.attrs = attrs;
        this.dineSeatingPreference = attrs.getDineSeatingPreference();
        this.isDiningWaitListFeatureEnabled = isDiningWaitListFeatureEnabled;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        if (isClosed()) {
            return (!this.dineSeatingPreference.isModifiable() || this.attrs.isFreezeWindow()) ? new int[]{CardRules.NIL} : new int[]{R.string.edit};
        }
        return this.dineSeatingPreference.isModifiable() ? new int[]{R.string.change_seating, R.string.keep_seating} : new int[]{R.string.next};
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        return MAIN.equalsIgnoreCase(this.dineSeatingPreference.getSeating()) ? R.string.first_seating : R.string.second_seating;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        return CardRules.NIL;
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
        if (!isClosed()) {
            if (this.isDiningWaitListFeatureEnabled.booleanValue()) {
                return R.string.dining_waitlist_description;
            }
            if (this.dineSeatingPreference.isModifiable()) {
                return MAIN.equalsIgnoreCase(this.dineSeatingPreference.getSeating()) ? R.string.dining_description_first : R.string.dining_description_second;
            }
            if (isAgent()) {
                return MAIN.equalsIgnoreCase(this.dineSeatingPreference.getSeating()) ? R.string.dining_description_agent_first : R.string.dining_description_agent_second;
            }
            return MAIN.equalsIgnoreCase(this.dineSeatingPreference.getSeating()) ? R.string.dining_description_direct_first : R.string.dining_description_direct_second;
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getOpenAcknowledgedData() {
        if (this.dineSeatingPreference.isModifiable()) {
            return new int[]{getCloseString(), CardRules.NIL, R.string.edit};
        }
        int i = CardRules.NIL;
        return new int[]{getCloseString(), i, i};
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getConfirmationNo() {
        return this.attrs.getConfirmationNo();
    }

    private boolean isAgent() {
        return this.attrs.isAgent();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public ContentCardDetail getDashboardCardDetails() {
        if (this.dineSeatingPreference.getDashboardCard() != null) {
            return this.dineSeatingPreference.getDashboardCard();
        }
        return null;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public ContentCardDetail getAcknowledgedCardDetails() {
        if (this.dineSeatingPreference.getAcknowledgedCard() != null) {
            return this.dineSeatingPreference.getAcknowledgedCard();
        }
        return null;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean showOneAction() {
        return DINE_SEATING_TYPE_MULTI.equals(this.dineSeatingPreference.getSeating());
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isDineModifiable() {
        return this.dineSeatingPreference.isModifiable();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isDiningWaitlist() {
        return this.dineSeatingPreference.isDiningWaitlist();
    }
}
