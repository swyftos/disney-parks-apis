package com.disney.wdpro.bookingservices.product;

import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.t1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public enum AffiliationType {
    STD_GST(PhotoPassConstants.AFFILIATIONS_VALUE, "Standard Guest", null),
    FL_RESIDENT("FL_RESIDENT", "Florida Resident", "FL"),
    SOCAL_RESIDENT("SOCAL_RESIDENT", "Socal Resident", DineConstants.CANADA_COUNTRY_CODE),
    CAL_RESIDENT("CAL_RESIDENT", "California Resident", DineConstants.CANADA_COUNTRY_CODE);

    private static final String JSON_KEY = "affiliations";
    private static final Map<String, AffiliationType> LOOKUP = t1.t();
    private static final String REQUEST_KEY = "affiliations";
    private final String id;
    private final String name;
    private final String stateOrProvinceCode;

    static {
        for (AffiliationType affiliationType : EnumSet.allOf(AffiliationType.class)) {
            s.z(LOOKUP.put(affiliationType.getId(), affiliationType) == null, "id needs to be unique");
        }
    }

    AffiliationType(String str, String str2, String str3) {
        this.id = str;
        this.name = str2;
        this.stateOrProvinceCode = str3;
    }

    public static AffiliationType findById(String str) {
        return LOOKUP.get(str);
    }

    public static String getJsonKey() {
        return PhotoPassConstants.AFFILIATIONS_KEY;
    }

    public static String getRequestKey() {
        return PhotoPassConstants.AFFILIATIONS_KEY;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getStateOrProvinceCode() {
        return this.stateOrProvinceCode;
    }

    public boolean isRegionSpecificAffiliation() {
        return !y.b(this.stateOrProvinceCode);
    }
}
