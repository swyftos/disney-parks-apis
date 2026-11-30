package com.adobe.marketing.mobile.places;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PlacesPOI {
    private String identifier;
    private double latitude;
    private String library;
    private double longitude;
    private Map<String, String> metadata;
    private String name;
    private int radius;
    private boolean userIsWithin;
    private int weight;

    public String getIdentifier() {
        return this.identifier;
    }

    public String getName() {
        return this.name;
    }

    public boolean containsUser() {
        return this.userIsWithin;
    }

    public void setUserIsWithin(boolean z) {
        this.userIsWithin = z;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int getRadius() {
        return this.radius;
    }

    public Map<String, String> getMetadata() {
        return this.metadata;
    }

    public int getWeight() {
        return this.weight;
    }

    public String getLibrary() {
        return this.library;
    }

    protected PlacesPOI(PlacesPOI placesPOI) {
        if (placesPOI == null) {
            return;
        }
        this.identifier = placesPOI.identifier;
        this.name = placesPOI.name;
        this.latitude = placesPOI.latitude;
        this.longitude = placesPOI.longitude;
        this.radius = placesPOI.radius;
        this.userIsWithin = placesPOI.userIsWithin;
        this.weight = placesPOI.weight;
        this.library = placesPOI.library;
        this.metadata = placesPOI.metadata;
    }

    protected PlacesPOI(String str) throws JSONException {
        jsonObjectToPlacesPOI(new JSONObject(str));
    }

    protected PlacesPOI(JSONObject jSONObject) throws JSONException {
        jsonObjectToPlacesPOI(jSONObject);
    }

    private void jsonObjectToPlacesPOI(JSONObject jSONObject) throws JSONException {
        this.identifier = jSONObject.getString(AnalyticsConstants.EventDataKeys.Places.REGION_ID);
        this.name = jSONObject.getString(AnalyticsConstants.EventDataKeys.Places.REGION_NAME);
        this.latitude = jSONObject.getDouble(AdobeAnalyticsHelper.KEY_LATITUDE);
        this.longitude = jSONObject.getDouble(AdobeAnalyticsHelper.KEY_LONGITUDE);
        this.radius = jSONObject.getInt("radius");
        this.userIsWithin = jSONObject.getBoolean("useriswithin");
        this.weight = jSONObject.getInt("weight");
        this.library = jSONObject.optString("libraryid", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("regionmetadata");
        if (jSONObjectOptJSONObject != null) {
            this.metadata = PlacesUtil.convertPOIMetadataToStringMap(jSONObjectOptJSONObject);
        }
    }

    protected PlacesPOI(String str, String str2, double d, double d2, int i, String str3, int i2, Map<String, String> map) {
        this.identifier = str;
        this.name = str2;
        this.latitude = d;
        this.longitude = d2;
        this.radius = i;
        this.library = str3;
        this.weight = i2;
        this.metadata = map;
    }

    protected PlacesPOI(String str, String str2, double d, double d2, int i, String str3, int i2) {
        this(str, str2, d, d2, i, str3, i2, null);
    }

    protected void setIdentifier(String str) {
        this.identifier = str;
    }

    protected void setName(String str) {
        this.name = str;
    }

    protected void setLatitude(double d) {
        this.latitude = d;
    }

    protected void setLongitude(double d) {
        this.longitude = d;
    }

    protected void setRadius(int i) {
        this.radius = i;
    }

    protected void setMetadata(Map<String, String> map) {
        this.metadata = map;
    }

    void setWeight(int i) {
        this.weight = i;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        PlacesPOI placesPOI = (PlacesPOI) obj;
        if (!equalsWithOutMetaData(placesPOI)) {
            return false;
        }
        Map<String, String> map = this.metadata;
        if (map != null) {
            return map.equals(placesPOI.metadata);
        }
        return placesPOI.metadata == null;
    }

    boolean equalsWithOutMetaData(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PlacesPOI placesPOI = (PlacesPOI) obj;
            if (Double.compare(placesPOI.latitude, this.latitude) == 0 && Double.compare(placesPOI.longitude, this.longitude) == 0 && Double.compare(placesPOI.radius, this.radius) == 0 && this.identifier.equals(placesPOI.identifier) && this.name.equals(placesPOI.name) && this.weight == placesPOI.weight && this.library.equals(placesPOI.library) && this.userIsWithin == placesPOI.userIsWithin) {
                return true;
            }
        }
        return false;
    }

    public boolean comparePriority(PlacesPOI placesPOI) {
        if (placesPOI != null) {
            int i = placesPOI.weight;
            int i2 = this.weight;
            if (i < i2) {
                return false;
            }
            return i != i2 || placesPOI.radius >= this.radius;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = (this.identifier.hashCode() * 31) + this.name.hashCode();
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitude);
        int i = (iHashCode * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.radius);
        int i3 = ((i2 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        Map<String, String> map = this.metadata;
        return i3 + (map != null ? map.hashCode() : 0);
    }

    Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put(AnalyticsConstants.EventDataKeys.Places.REGION_ID, this.identifier);
        map.put(AnalyticsConstants.EventDataKeys.Places.REGION_NAME, this.name);
        map.put(AdobeAnalyticsHelper.KEY_LATITUDE, Double.valueOf(this.latitude));
        map.put(AdobeAnalyticsHelper.KEY_LONGITUDE, Double.valueOf(this.longitude));
        map.put("radius", Integer.valueOf(this.radius));
        map.put("regionmetadata", this.metadata);
        map.put("useriswithin", Boolean.valueOf(this.userIsWithin));
        map.put("libraryid", this.library);
        map.put("weight", Integer.valueOf(this.weight));
        return map;
    }

    String toJsonString() {
        JSONObject jSONObject = new JSONObject(toMap());
        return !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
    }
}
