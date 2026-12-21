package com.go.disney.disneycruise.athome.data.secondarycard;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SpecialRequestModel implements CardRules {
    private CustomCardData attrs;

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isSpecialRequestOrService() {
        return true;
    }

    public SpecialRequestModel(CustomCardData attrs) {
        this.attrs = attrs;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int[] getActionStrings() {
        if (!isFreeze()) {
            if (isModifiable()) {
                if (isAcknowledged()) {
                    return isRequestMade() ? new int[]{R.string.edit} : new int[]{R.string.add};
                }
                return isRequestMade() ? new int[]{R.string.edit, R.string.dont_edit} : new int[]{R.string.add, R.string.dont_add};
            }
            if (!isAcknowledged()) {
                return new int[]{R.string.next};
            }
        }
        return new int[0];
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public List<AssemblyButtonModel> getActions() {
        ArrayList arrayList = new ArrayList();
        if (!isFreeze() && isModifiable()) {
            if (isAcknowledged()) {
                arrayList.addAll(this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getButtons().values());
                return arrayList;
            }
            arrayList.addAll(this.attrs.getSpecialRequestsOrServices().getDashboardCard().getButtons().values());
            return arrayList;
        }
        arrayList.addAll(this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getButtons().values());
        return arrayList;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getCloseString() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getOpenString() {
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getTitleStatus() {
        if (isFreeze()) {
            return isRequestMade() ? R.string.added : R.string.none;
        }
        if (isAcknowledged()) {
            if (isModifiable()) {
                return isRequestMade() ? R.string.added : R.string.none;
            }
            return isDirectBooking() ? R.string.contact_customer_care : R.string.contact_travel_professional;
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getTitle() {
        if (isFreeze() || isAcknowledged()) {
            if (this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard() != null && this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent() != null && this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getTitle() != null) {
                return this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getTitle();
            }
            return "";
        }
        if (this.attrs.getSpecialRequestsOrServices().getDashboardCard() != null && this.attrs.getSpecialRequestsOrServices().getDashboardCard().getContent() != null && this.attrs.getSpecialRequestsOrServices().getDashboardCard().getContent().getTitle() != null) {
            return this.attrs.getSpecialRequestsOrServices().getDashboardCard().getContent().getTitle();
        }
        return "";
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getTitleAcknowledge() {
        if (this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard() != null && this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent() != null && this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getTitle() != null) {
            return this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getTitle();
        }
        return "";
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public boolean isClosed() {
        return isFreeze() || isAcknowledged();
    }

    private boolean isFreeze() {
        return this.attrs.isFreezeWindow();
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public int getDescription() {
        if (!isFreeze() && !isAcknowledged()) {
            if (isModifiable()) {
                return isRequestMade() ? R.string.special_open_request_made : R.string.special_open_no_request_made;
            }
            if (isDirectBooking()) {
                return isRequestMade() ? R.string.special_direct_open_request_made : R.string.special_direct_open_no_request_made;
            }
            if (isNonDirectBooking()) {
                return isRequestMade() ? R.string.special_non_direct_open_request_made : R.string.special_non_direct_open_no_request_made;
            }
        }
        return CardRules.NIL;
    }

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getDescriptionAsString() {
        if (isFreeze() || isAcknowledged()) {
            return (this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getDescriptions() == null || this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getDescriptions().isEmpty()) ? "" : this.attrs.getSpecialRequestsOrServices().getAcknowledgedCard().getContent().getDescriptions().get(0).getText();
        }
        return (this.attrs.getSpecialRequestsOrServices().getDashboardCard().getContent().getDescriptions() == null || this.attrs.getSpecialRequestsOrServices().getDashboardCard().getContent().getDescriptions().isEmpty()) ? "" : this.attrs.getSpecialRequestsOrServices().getDashboardCard().getContent().getDescriptions().get(0).getText();
    }

    public boolean isAcknowledged() {
        return this.attrs.isAcknowledged();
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

    @Override // com.go.disney.disneycruise.athome.data.secondarycard.CardRules
    public String getConfirmationNo() {
        return this.attrs.getConfirmationNo();
    }

    private boolean isRequestMade() {
        return this.attrs.isDietaryRequestsFiled() || this.attrs.isChildAmenitiesFiled() || this.attrs.isCelebrationRequestsFiled();
    }

    private boolean isModifiable() {
        return this.attrs.getSpecialRequestsOrServices().getModifiable().booleanValue();
    }

    private boolean isDirectBooking() {
        return this.attrs.getDirectBooking().equals(Constants.DIRECT_RESERVATION);
    }

    private boolean isNonDirectBooking() {
        return this.attrs.getDirectBooking().equals(Constants.NON_DIRECT);
    }
}
