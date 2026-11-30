package com.adobe.marketing.mobile.places;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum n {
    OK(0),
    CONNECTIVITY_ERROR(1),
    SERVER_RESPONSE_ERROR(2),
    INVALID_LATLONG_ERROR(3),
    CONFIGURATION_ERROR(4),
    QUERY_SERVICE_UNAVAILABLE(5),
    PRIVACY_OPTED_OUT(6),
    UNKNOWN_ERROR(6);

    private final int value;

    n(int i) {
        this.value = i;
    }

    public static n fromInt(int i) {
        for (n nVar : values()) {
            if (nVar.value == i) {
                return nVar;
            }
        }
        return UNKNOWN_ERROR;
    }

    public int getValue() {
        return this.value;
    }
}
