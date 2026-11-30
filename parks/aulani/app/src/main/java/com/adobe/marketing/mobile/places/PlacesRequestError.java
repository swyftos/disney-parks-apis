package com.adobe.marketing.mobile.places;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public enum PlacesRequestError {
    OK(0),
    CONNECTIVITY_ERROR(1),
    SERVER_RESPONSE_ERROR(2),
    INVALID_LATLONG_ERROR(3),
    CONFIGURATION_ERROR(4),
    QUERY_SERVICE_UNAVAILABLE(5),
    PRIVACY_OPTED_OUT(6),
    UNKNOWN_ERROR(6);

    private final int value;

    PlacesRequestError(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }

    public static PlacesRequestError fromInt(int i) {
        for (PlacesRequestError placesRequestError : values()) {
            if (placesRequestError.value == i) {
                return placesRequestError;
            }
        }
        return UNKNOWN_ERROR;
    }
}
