package com.disney.wdpro.fastpassui.business.tranformer;

import com.disney.wdpro.fastpassui.business.model.StandardPartyResponse;
import com.disney.wdpro.fastpassui.model.Experience;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ExperienceTransformer {
    private ExperienceTransformer() {
    }

    public static String createDbId(String str, String str2) {
        return String.format(TransformerConstants.DB_ID_STRING_FORMATTER, str, str2);
    }

    public static String createLocationDbId(String str, String str2, String str3) {
        return (str == null || str.equals(str2)) ? str3 : String.format(TransformerConstants.DB_VIEW_AREA_ID_STRING_FORMATTER, str2);
    }

    public static Experience transformExperience(StandardPartyResponse standardPartyResponse) {
        String strCreateDbId = createDbId(standardPartyResponse.getFacility(), standardPartyResponse.getFacilityType());
        return new Experience(standardPartyResponse.getParkId(), standardPartyResponse.getFacility(), standardPartyResponse.getFacilityType(), standardPartyResponse.getLocationId(), standardPartyResponse.getLocationType(), strCreateDbId, createLocationDbId(standardPartyResponse.getFacility(), standardPartyResponse.getLocationId(), strCreateDbId));
    }
}
