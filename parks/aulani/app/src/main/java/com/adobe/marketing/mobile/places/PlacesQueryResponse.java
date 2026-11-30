package com.adobe.marketing.mobile.places;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class PlacesQueryResponse {
    List<PlacesPOI> containsUserPOIs;
    String errorMessage;
    boolean isSuccess;
    List<PlacesPOI> nearByPOIs;
    PlacesRequestError resultStatus;

    PlacesQueryResponse() {
    }

    void fetchFailed(String str, PlacesRequestError placesRequestError) {
        this.errorMessage = str;
        this.isSuccess = false;
        this.resultStatus = placesRequestError;
    }

    List<PlacesPOI> getContainsUserPOIs() {
        return this.containsUserPOIs;
    }

    List<PlacesPOI> getNearByPOIs() {
        return this.nearByPOIs;
    }

    List<PlacesPOI> getAllPOIs() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.containsUserPOIs);
        arrayList.addAll(this.nearByPOIs);
        return arrayList;
    }
}
