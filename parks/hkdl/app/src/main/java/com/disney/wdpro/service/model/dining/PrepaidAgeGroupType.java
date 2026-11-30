package com.disney.wdpro.service.model.dining;

import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.google.common.base.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public enum PrepaidAgeGroupType {
    ADULT(PartyMix.ADULT),
    CHILD(PartyMix.CHILD),
    INFANT(PartyMix.INFANT),
    OTHER("OTHER");

    private String value;

    PrepaidAgeGroupType(String str) {
        this.value = str;
    }

    public static PrepaidAgeGroupType findType(String str) {
        PrepaidAgeGroupType prepaidAgeGroupType = OTHER;
        if (!v.b(str)) {
            for (PrepaidAgeGroupType prepaidAgeGroupType2 : values()) {
                if (prepaidAgeGroupType2.getValue().equalsIgnoreCase(str)) {
                    return prepaidAgeGroupType2;
                }
            }
        }
        return prepaidAgeGroupType;
    }

    public String getValue() {
        return this.value;
    }
}
