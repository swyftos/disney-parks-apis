package com.adobe.marketing.mobile.places;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
