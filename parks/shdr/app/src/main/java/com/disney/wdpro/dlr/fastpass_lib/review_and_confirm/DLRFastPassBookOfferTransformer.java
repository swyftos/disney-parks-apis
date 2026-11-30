package com.disney.wdpro.dlr.fastpass_lib.review_and_confirm;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassStandardParty;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model.DLRBookStatusResponse;
import com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model.DLRFastPassBookStatus;
import com.disney.wdpro.fastpassui.business.tranformer.RemainingSelectionsTransformer;
import com.disney.wdpro.fastpassui.business.tranformer.StandardPartyTransformer;
import com.disney.wdpro.fastpassui.model.StandardParty;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassBookOfferTransformer {
    private DLRFastPassBookOfferTransformer() {
    }

    public static DLRFastPassBookStatus transformBookStatusResponse(DLRBookStatusResponse dLRBookStatusResponse, Time time) throws IOException {
        if (dLRBookStatusResponse.getStandardParties() == null || dLRBookStatusResponse.getStandardParties().size() != 1) {
            throw new IOException("standardParties list into BookStatusResponse should have just one standardParty.");
        }
        StandardParty standardParty = StandardPartyTransformer.transformStandardParties(dLRBookStatusResponse.getStandardParties()).get(0);
        DLRFastPassStandardParty dLRFastPassStandardParty = new DLRFastPassStandardParty(standardParty.getStandardEntitlements(), standardParty.getExperience(), standardParty.getParkId(), standardParty.getOperationalDate(), standardParty.getShowTime(), standardParty.getShowStartTime(), standardParty.getShowEndTime(), standardParty.getStartDateTime(), standardParty.getEndDateTime(), standardParty.isBonus(), false);
        Date categoryEndTime = null;
        Date partySelectionDateTime = (dLRBookStatusResponse.getEligibleSelectionTime() == null || dLRBookStatusResponse.getEligibleSelectionTime().getPartySelectionDateTime() == null) ? null : dLRBookStatusResponse.getEligibleSelectionTime().getPartySelectionDateTime();
        if (dLRBookStatusResponse.getEligibleSelectionTime() != null && dLRBookStatusResponse.getEligibleSelectionTime().getCategoryEndTime() != null) {
            categoryEndTime = dLRBookStatusResponse.getEligibleSelectionTime().getCategoryEndTime();
        }
        return new DLRFastPassBookStatus(dLRFastPassStandardParty, RemainingSelectionsTransformer.hasRemainingSelections(dLRBookStatusResponse.getRemainingSelections()), partySelectionDateTime, categoryEndTime);
    }
}
