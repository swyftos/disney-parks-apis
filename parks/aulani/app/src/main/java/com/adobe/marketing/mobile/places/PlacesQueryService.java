package com.adobe.marketing.mobile.places;

import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.URLBuilder;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PlacesQueryService {
    private static final String CLASS_NAME = "PlacesQueryService";
    private static final int DEFAULT_POI_RADIUS = 100;
    private static final int DEFAULT_POI_WEIGHT = 1000;
    private static final int POI_DETAIL_MIN_ARRAY_LENGTH = 7;
    private static final int POI_INDEX_IDENTIFIER = 0;
    private static final int POI_INDEX_LATITUDE = 2;
    private static final int POI_INDEX_LIBRARY = 5;
    private static final int POI_INDEX_LONGITUDE = 3;
    private static final int POI_INDEX_NAME = 1;
    private static final int POI_INDEX_RADIUS = 4;
    private static final int POI_INDEX_WEIGHT = 6;
    private final Networking networking;

    PlacesQueryService(Networking networking) {
        this.networking = networking;
    }

    void getNearbyPlaces(Map<String, Object> map, PlacesConfiguration placesConfiguration, final PlacesQueryResponseCallback placesQueryResponseCallback) {
        final PlacesQueryResponse placesQueryResponse = new PlacesQueryResponse();
        if (this.networking == null) {
            placesQueryResponse.fetchFailed("Ignoring the get nearby places event, Networking services not available.", PlacesRequestError.INVALID_LATLONG_ERROR);
            placesQueryResponseCallback.call(placesQueryResponse);
            return;
        }
        String queryURL = getQueryURL(map, placesConfiguration);
        if (queryURL == null) {
            placesQueryResponse.fetchFailed("Ignoring the get nearby places event, unable to form query URL", PlacesRequestError.INVALID_LATLONG_ERROR);
            placesQueryResponseCallback.call(placesQueryResponse);
        } else {
            String str = queryURL + placesConfiguration.getLibrariesQueryString();
            Log.debug("Places", CLASS_NAME, "Getting nearby places:  %s", str);
            this.networking.connectAsync(new NetworkRequest(str, HttpMethod.GET, null, null, 2, 2), new NetworkCallback() { // from class: com.adobe.marketing.mobile.places.PlacesQueryService$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.services.NetworkCallback
                public final void call(HttpConnecting httpConnecting) {
                    this.f$0.m148x97860694(placesQueryResponse, placesQueryResponseCallback, httpConnecting);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$getNearbyPlaces$0$com-adobe-marketing-mobile-places-PlacesQueryService, reason: not valid java name */
    /* synthetic */ void m148x97860694(PlacesQueryResponse placesQueryResponse, PlacesQueryResponseCallback placesQueryResponseCallback, HttpConnecting httpConnecting) {
        if (httpConnecting == null) {
            placesQueryResponse.fetchFailed("Unable to get nearby places, connection is null", PlacesRequestError.CONNECTIVITY_ERROR);
            placesQueryResponseCallback.call(placesQueryResponse);
            return;
        }
        try {
            if (httpConnecting.getResponseCode() != 200) {
                httpConnecting.close();
                placesQueryResponse.fetchFailed(String.format("Unable to get nearby places, connection failed with status %s, message %s", Integer.valueOf(httpConnecting.getResponseCode()), httpConnecting.getResponseMessage()), PlacesRequestError.CONNECTIVITY_ERROR);
                placesQueryResponseCallback.call(placesQueryResponse);
                return;
            }
            String asString = StreamUtils.readAsString(httpConnecting.getInputStream());
            if (StringUtils.isNullOrEmpty(asString)) {
                placesQueryResponse.fetchFailed("Unable to get nearby places, server response is empty", PlacesRequestError.SERVER_RESPONSE_ERROR);
                placesQueryResponseCallback.call(placesQueryResponse);
                return;
            }
            Log.debug("Places", CLASS_NAME, "Received Places Query Response : %s", asString);
            JSONObject jSONObject = new JSONObject(asString).getJSONObject(AdobeAnalyticsHelper.PLACES_PREFERENCES);
            placesQueryResponse.nearByPOIs = getNearbyPOIs(jSONObject);
            placesQueryResponse.containsUserPOIs = getContainsUserPOIs(jSONObject);
            placesQueryResponse.isSuccess = true;
            placesQueryResponse.resultStatus = PlacesRequestError.OK;
            placesQueryResponseCallback.call(placesQueryResponse);
        } catch (Exception e) {
            placesQueryResponse.fetchFailed(String.format("Unable to get nearby places, Failed with exception: %s", e), PlacesRequestError.SERVER_RESPONSE_ERROR);
            placesQueryResponseCallback.call(placesQueryResponse);
        } finally {
            httpConnecting.close();
        }
    }

    private String getQueryURL(Map<String, Object> map, PlacesConfiguration placesConfiguration) {
        double dOptDouble = DataReader.optDouble(map, AdobeAnalyticsHelper.KEY_LATITUDE, 999.999d);
        double dOptDouble2 = DataReader.optDouble(map, AdobeAnalyticsHelper.KEY_LONGITUDE, 999.999d);
        int iOptInt = DataReader.optInt(map, "count", 20);
        if (!PlacesUtil.isValidLat(dOptDouble) || !PlacesUtil.isValidLon(dOptDouble2)) {
            Log.debug("Places", CLASS_NAME, "Unable to get nearby places, invalid latitude/longitude", new Object[0]);
            return null;
        }
        return new URLBuilder().enableSSL(true).setServer(placesConfiguration.getEndpoint()).addPath("placesedgequery").addQueryParameter(AdobeAnalyticsHelper.KEY_LATITUDE, Double.toString(dOptDouble)).addQueryParameter(AdobeAnalyticsHelper.KEY_LONGITUDE, Double.toString(dOptDouble2)).addQueryParameter("limit", Integer.toString(iOptInt)).build();
    }

    private List<PlacesPOI> getContainsUserPOIs(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("userWithin");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                PlacesPOI placesPOICreatePlacesPOIFromJson = createPlacesPOIFromJson(jSONArrayOptJSONArray.getJSONObject(i));
                if (placesPOICreatePlacesPOIFromJson != null) {
                    placesPOICreatePlacesPOIFromJson.setUserIsWithin(true);
                    arrayList.add(placesPOICreatePlacesPOIFromJson);
                }
            }
        }
        return arrayList;
    }

    private List<PlacesPOI> getNearbyPOIs(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                PlacesPOI placesPOICreatePlacesPOIFromJson = createPlacesPOIFromJson(jSONArrayOptJSONArray.getJSONObject(i));
                if (placesPOICreatePlacesPOIFromJson != null) {
                    placesPOICreatePlacesPOIFromJson.setUserIsWithin(false);
                    arrayList.add(placesPOICreatePlacesPOIFromJson);
                }
            }
        }
        return arrayList;
    }

    private PlacesPOI createPlacesPOIFromJson(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("p");
            if (jSONArray.length() != 7) {
                Log.debug("Places", CLASS_NAME, "poiJson does not have the expected format", new Object[0]);
                return null;
            }
            String strOptString = jSONArray.optString(0, null);
            if (strOptString == null) {
                Log.debug("Places", CLASS_NAME, "Ignoring a POI, invalid identifier", new Object[0]);
                return null;
            }
            String strOptString2 = jSONArray.optString(1, "unnamed");
            try {
                double d = Double.parseDouble(jSONArray.optString(2, String.valueOf(999.999d)));
                double d2 = Double.parseDouble(jSONArray.optString(3, String.valueOf(999.999d)));
                if (PlacesUtil.isValidLat(d) && PlacesUtil.isValidLon(d2)) {
                    PlacesPOI placesPOI = new PlacesPOI(strOptString, strOptString2, d, d2, jSONArray.optInt(4, 100), jSONArray.optString(5, ""), jSONArray.optInt(6, 1000));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("x");
                    if (jSONObjectOptJSONObject != null) {
                        placesPOI.setMetadata(PlacesUtil.convertPOIMetadataToStringMap(jSONObjectOptJSONObject));
                    }
                    return placesPOI;
                }
                Log.warning("Places", CLASS_NAME, "Ignoring POI with identifier %s, invalid latitude/ longitude", strOptString);
                return null;
            } catch (Exception unused) {
                Log.warning("Places", CLASS_NAME, "Ignoring POI with identifier %s, exception occurred while reading latitude/ longitude", strOptString);
                return null;
            }
        } catch (JSONException e) {
            Log.warning("Places", CLASS_NAME, String.format("Unable to create a PlacesPOI object with json %s. JSONException: %s", jSONObject, e.getLocalizedMessage()), new Object[0]);
            return null;
        }
    }
}
