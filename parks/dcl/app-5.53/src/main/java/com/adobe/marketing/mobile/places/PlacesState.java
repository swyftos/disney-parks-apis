package com.adobe.marketing.mobile.places;

import android.location.Location;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.DataStoring;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
class PlacesState {
    private static final String CLASS_NAME = "PlacesState";
    private static final String PLACES_DATA_STORE = "placesdatastore";
    String authStatus;
    LinkedHashMap<String, PlacesPOI> cachedPOIs = new LinkedHashMap<>();
    PlacesPOI currentPOI;
    PlacesPOI lastEnteredPOI;
    PlacesPOI lastExitedPOI;
    long membershipTtl;
    long membershipValidUntil;
    NamedCollection placesDataStore;

    PlacesState(DataStoring dataStoring) {
        this.placesDataStore = dataStoring.getNamedCollection(PLACES_DATA_STORE);
        loadPersistedPOIs();
    }

    void processNetworkResponse(PlacesQueryResponse placesQueryResponse) {
        this.currentPOI = null;
        List<PlacesPOI> list = placesQueryResponse.containsUserPOIs;
        if (list != null && !list.isEmpty()) {
            this.currentPOI = new PlacesPOI(placesQueryResponse.containsUserPOIs.get(0));
            this.lastEnteredPOI = new PlacesPOI(placesQueryResponse.containsUserPOIs.get(0));
        }
        cachePOIs(placesQueryResponse);
        updateMembershipValidUntilTimestamp();
        persistPOIs();
    }

    PlacesRegion processRegionEvent(Event event) {
        Map<String, Object> eventData = event.getEventData();
        String strOptString = DataReader.optString(eventData, AnalyticsConstants.EventDataKeys.Places.REGION_ID, (String) null);
        String strOptString2 = DataReader.optString(eventData, "regioneventtype", "none");
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.warning("Places", "Invalid regionId, Ignoring to process geofence event", strOptString, new Object[0]);
            return null;
        }
        PlacesPOI placesPOI = this.cachedPOIs.get(strOptString);
        if (placesPOI == null) {
            Log.warning("Places", "Unable to find POI details for regionId : %s, Ignoring to process geofence event", strOptString, new Object[0]);
            return null;
        }
        if (strOptString2.equals("entry")) {
            placesPOI.setUserIsWithin(true);
            this.lastEnteredPOI = placesPOI;
            this.currentPOI = placesPOI.comparePriority(this.currentPOI) ? placesPOI : this.currentPOI;
            updateMembershipValidUntilTimestamp();
            persistPOIs();
            return new PlacesRegion(placesPOI, "entry", event.getTimestamp());
        }
        if (strOptString2.equals("exit")) {
            if (placesPOI.equals(this.currentPOI)) {
                this.currentPOI = null;
            }
            placesPOI.setUserIsWithin(false);
            this.currentPOI = calculateCurrentPOI();
            this.lastExitedPOI = new PlacesPOI(placesPOI);
            updateMembershipValidUntilTimestamp();
            persistPOIs();
            return new PlacesRegion(placesPOI, "exit", event.getTimestamp());
        }
        Log.warning("Places", CLASS_NAME, "Unknown region type : %s, Ignoring process geofence event", strOptString2);
        return null;
    }

    Map<String, Object> getPlacesSharedState() {
        HashMap map = new HashMap();
        if (!isMembershipDataValid()) {
            clearMembershipData();
        }
        LinkedHashMap<String, PlacesPOI> linkedHashMap = this.cachedPOIs;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            map.put("nearbypois", PlacesUtil.convertPOIListToMap(new ArrayList(this.cachedPOIs.values())));
        }
        String str = this.authStatus;
        if (str != null) {
            map.put("authstatus", str);
        }
        PlacesPOI placesPOI = this.currentPOI;
        if (placesPOI != null) {
            map.put(AnalyticsConstants.EventDataKeys.Places.CURRENT_POI, placesPOI.toMap());
        }
        PlacesPOI placesPOI2 = this.lastEnteredPOI;
        if (placesPOI2 != null) {
            map.put("lastenteredpoi", placesPOI2.toMap());
        }
        PlacesPOI placesPOI3 = this.lastExitedPOI;
        if (placesPOI3 != null) {
            map.put("lastexitedpoi", placesPOI3.toMap());
        }
        map.put("validuntil", Long.valueOf(this.membershipValidUntil));
        return map;
    }

    List<PlacesPOI> getUserWithInPOIs() {
        ArrayList arrayList = new ArrayList();
        for (PlacesPOI placesPOI : this.cachedPOIs.values()) {
            if (placesPOI.containsUser()) {
                arrayList.add(placesPOI);
            }
        }
        return arrayList;
    }

    void saveLastKnownLocation(double d, double d2) {
        if (this.placesDataStore == null) {
            Log.warning("Places", CLASS_NAME, "Unable to persist authorization status, PlacesDatastore not available.", new Object[0]);
            return;
        }
        if (!PlacesUtil.isValidLat(d) || !PlacesUtil.isValidLon(d2)) {
            this.placesDataStore.remove("lastknownlatitude");
            this.placesDataStore.remove("lastknownlongitude");
        } else {
            this.placesDataStore.setDouble("lastknownlatitude", d);
            this.placesDataStore.setDouble("lastknownlongitude", d2);
        }
    }

    Location loadLastKnownLocation() {
        NamedCollection namedCollection = this.placesDataStore;
        if (namedCollection == null) {
            Log.warning("Places", CLASS_NAME, "Unable to persist authorization status, PlacesDataStore not available.", new Object[0]);
            return null;
        }
        double d = namedCollection.getDouble("lastknownlatitude", 999.999d);
        double d2 = this.placesDataStore.getDouble("lastknownlongitude", 999.999d);
        if (!PlacesUtil.isValidLat(d) || !PlacesUtil.isValidLon(d2)) {
            return null;
        }
        Location location = new Location("com.adobe.lastKnownLocation");
        location.setLatitude(d);
        location.setLongitude(d2);
        return location;
    }

    void setAuthorizationStatus(String str) {
        this.authStatus = str;
        if (str == null) {
            this.authStatus = PlacesAuthorizationStatus.DEFAULT_VALUE;
        }
        NamedCollection namedCollection = this.placesDataStore;
        if (namedCollection == null) {
            Log.warning("Places", CLASS_NAME, "localStorage services from mobile core is not available, unable to persist authorization status", new Object[0]);
        } else {
            namedCollection.setString("authstatus", this.authStatus);
            Log.trace("Places", CLASS_NAME, String.format("Authorization status persisted, %s", this.authStatus), new Object[0]);
        }
    }

    void setMembershiptTtl(long j) {
        this.membershipTtl = j;
    }

    void clearData() {
        this.cachedPOIs.clear();
        this.lastExitedPOI = null;
        this.lastEnteredPOI = null;
        this.currentPOI = null;
        this.membershipValidUntil = 0L;
        persistPOIs();
        saveLastKnownLocation(999.999d, 999.999d);
        setAuthorizationStatus(PlacesAuthorizationStatus.DEFAULT_VALUE);
    }

    private void cachePOIs(PlacesQueryResponse placesQueryResponse) {
        this.cachedPOIs.clear();
        List<PlacesPOI> list = placesQueryResponse.containsUserPOIs;
        if (list != null && !list.isEmpty()) {
            for (PlacesPOI placesPOI : placesQueryResponse.containsUserPOIs) {
                this.cachedPOIs.put(placesPOI.getIdentifier(), placesPOI);
            }
        }
        List<PlacesPOI> list2 = placesQueryResponse.nearByPOIs;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (PlacesPOI placesPOI2 : placesQueryResponse.nearByPOIs) {
            this.cachedPOIs.put(placesPOI2.getIdentifier(), placesPOI2);
        }
    }

    private void loadPersistedPOIs() {
        if (this.placesDataStore == null) {
            Log.warning("Places", CLASS_NAME, "Unable to load POI's from persistence, placesDataStore not available.", new Object[0]);
            return;
        }
        this.cachedPOIs = new LinkedHashMap<>();
        String string = this.placesDataStore.getString("nearbypois", "");
        if (!StringUtils.isNullOrEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.cachedPOIs.put(next, new PlacesPOI(jSONObject.getJSONObject(next)));
                }
            } catch (JSONException unused) {
                Log.warning("Places", "Unable to load cached POI from JSON String : %s", string, new Object[0]);
            }
        }
        String string2 = this.placesDataStore.getString(AnalyticsConstants.EventDataKeys.Places.CURRENT_POI, "");
        if (!StringUtils.isNullOrEmpty(string2)) {
            try {
                PlacesPOI placesPOI = new PlacesPOI(string2);
                this.currentPOI = placesPOI;
                Log.debug("Places", CLASS_NAME, "CurrentPOI is loaded from persistence : %s", placesPOI);
            } catch (JSONException e) {
                Log.warning("Places", CLASS_NAME, "Unable to load currentPOI from persistence : Exception - %s", e);
            }
        }
        String string3 = this.placesDataStore.getString("lastenteredpoi", "");
        if (!StringUtils.isNullOrEmpty(string3)) {
            try {
                PlacesPOI placesPOI2 = new PlacesPOI(string3);
                this.lastEnteredPOI = placesPOI2;
                Log.debug("Places", CLASS_NAME, "Last Entered POI is loaded from persistence : %s", placesPOI2);
            } catch (JSONException e2) {
                Log.warning("Places", CLASS_NAME, "Unable to load last entered POI from persistence : Exception - %s ", e2);
            }
        }
        String string4 = this.placesDataStore.getString("lastexitedpoi", "");
        if (!StringUtils.isNullOrEmpty(string4)) {
            try {
                this.lastExitedPOI = new PlacesPOI(string4);
            } catch (JSONException e3) {
                Log.warning("Places", CLASS_NAME, "Unable to load last exited POI from persistence : Exception - %s", e3);
            }
        }
        this.authStatus = this.placesDataStore.getString("authstatus", PlacesAuthorizationStatus.DEFAULT_VALUE);
        this.membershipValidUntil = this.placesDataStore.getLong("places_membership_valid_until", 0L);
    }

    private void persistPOIs() {
        if (this.placesDataStore == null) {
            Log.error("Places", CLASS_NAME, "Unable to persist POI's in persistence, placesDataStore not available.", new Object[0]);
            return;
        }
        LinkedHashMap<String, PlacesPOI> linkedHashMap = this.cachedPOIs;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : this.cachedPOIs.keySet()) {
                    jSONObject.put(str, new JSONObject(this.cachedPOIs.get(str).toMap()));
                }
                String string = JSONObjectInstrumentation.toString(jSONObject);
                this.placesDataStore.setString("nearbypois", string);
                Log.trace("Places", CLASS_NAME, "nearbyPOIs persisted, %s", string);
            } catch (Exception e) {
                Log.warning("Places", CLASS_NAME, String.format("Unable to persist nearByPOIs in persistence, Exception: %s", e.getLocalizedMessage()), new Object[0]);
            }
        } else {
            this.placesDataStore.remove("nearbypois");
        }
        PlacesPOI placesPOI = this.currentPOI;
        if (placesPOI != null) {
            String jsonString = placesPOI.toJsonString();
            this.placesDataStore.setString(AnalyticsConstants.EventDataKeys.Places.CURRENT_POI, jsonString);
            Log.trace("Places", CLASS_NAME, "currentPOI persisted, %s", jsonString);
        } else {
            this.placesDataStore.remove(AnalyticsConstants.EventDataKeys.Places.CURRENT_POI);
        }
        PlacesPOI placesPOI2 = this.lastEnteredPOI;
        if (placesPOI2 != null) {
            String jsonString2 = placesPOI2.toJsonString();
            this.placesDataStore.setString("lastenteredpoi", jsonString2);
            Log.trace("Places", CLASS_NAME, "lastEnteredPOI persisted, %s", jsonString2);
        } else {
            this.placesDataStore.remove("lastenteredpoi");
        }
        PlacesPOI placesPOI3 = this.lastExitedPOI;
        if (placesPOI3 != null) {
            String jsonString3 = placesPOI3.toJsonString();
            this.placesDataStore.setString("lastexitedpoi", jsonString3);
            Log.trace("Places", "lastExitedPOI persisted, %s", jsonString3, new Object[0]);
        } else {
            this.placesDataStore.remove("lastexitedpoi");
        }
        this.placesDataStore.setLong("places_membership_valid_until", this.membershipValidUntil);
    }

    private PlacesPOI calculateCurrentPOI() {
        LinkedHashMap<String, PlacesPOI> linkedHashMap = this.cachedPOIs;
        PlacesPOI placesPOI = null;
        if (linkedHashMap == null) {
            return null;
        }
        for (PlacesPOI placesPOI2 : linkedHashMap.values()) {
            if (placesPOI2.containsUser() && placesPOI2.comparePriority(placesPOI)) {
                placesPOI = placesPOI2;
            }
        }
        return placesPOI;
    }

    void clearMembershipData() {
        this.currentPOI = null;
        this.lastEnteredPOI = null;
        this.lastExitedPOI = null;
        this.membershipValidUntil = 0L;
        NamedCollection namedCollection = this.placesDataStore;
        if (namedCollection == null) {
            Log.warning("Places", CLASS_NAME, "Unable to clear membership data, placesDataStore not available.", new Object[0]);
            return;
        }
        namedCollection.remove(AnalyticsConstants.EventDataKeys.Places.CURRENT_POI);
        this.placesDataStore.remove("lastenteredpoi");
        this.placesDataStore.remove("lastexitedpoi");
        this.placesDataStore.remove("places_membership_valid_until");
    }

    private boolean isMembershipDataValid() {
        return TimeUtils.getUnixTimeInSeconds() < this.membershipValidUntil;
    }

    private void updateMembershipValidUntilTimestamp() {
        this.membershipValidUntil = TimeUtils.getUnixTimeInSeconds() + this.membershipTtl;
    }
}
