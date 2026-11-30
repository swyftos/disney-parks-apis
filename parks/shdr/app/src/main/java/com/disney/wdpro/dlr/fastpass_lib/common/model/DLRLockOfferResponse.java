package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.fastpassui.business.tranformer.ExperienceTransformer;
import com.disney.wdpro.fastpassui.business.tranformer.TransformerConstants;
import com.disney.wdpro.fastpassui.model.Experience;
import com.disney.wdpro.fastpassui.model.LockOffer;
import com.disney.wdpro.fastpassui.model.Offer;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRLockOfferResponse {
    private final DLRFastPassOfferResponse offer;

    @SerializedName("hasOfferChanged")
    private final boolean offerChanged;

    public DLRLockOfferResponse(boolean z, DLRFastPassOfferResponse dLRFastPassOfferResponse) {
        this.offerChanged = z;
        this.offer = dLRFastPassOfferResponse;
    }

    private static String createDbId(String str, String str2) {
        return String.format(TransformerConstants.DB_ID_STRING_FORMATTER, str, str2);
    }

    public static LockOffer transform(DLRLockOfferResponse dLRLockOfferResponse) {
        DLRFastPassOfferResponse offer = dLRLockOfferResponse.getOffer();
        String facilityId = offer.getFacilityId();
        String facilityType = offer.getFacilityType();
        String strCreateDbId = createDbId(facilityId, facilityType);
        String locationId = offer.getLocationId();
        return new LockOffer(dLRLockOfferResponse.offerChanged, new Offer(new Experience(null, facilityId, facilityType, locationId, offer.getLocationType(), strCreateDbId, ExperienceTransformer.createLocationDbId(facilityId, locationId, strCreateDbId)), new DLROfferTime(offer.getId(), offer.getStartDateTime(), offer.getEndDateTime(), offer.getShowStartTime(), offer.getShowEndTime(), offer.isLocked(), offer.getGuestConflicts(), offer.getImpactedScheduleItems(), offer.getLocationId(), strCreateDbId, facilityId, facilityType)));
    }

    public DLRFastPassOfferResponse getOffer() {
        return this.offer;
    }

    public boolean hasOfferChanged() {
        return this.offerChanged;
    }
}
