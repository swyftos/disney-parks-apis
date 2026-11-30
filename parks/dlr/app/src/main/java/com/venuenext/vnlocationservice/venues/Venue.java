package com.venuenext.vnlocationservice.venues;

import android.location.Location;
import com.venuenext.vncoredata.BaseEntity;
import com.venuenext.vncoredata.CoreDataModule;
import com.venuenext.vncoredata.data.storage.file.Settings;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnlocationservice.CoreLocationManager;
import com.venuenext.vnlocationservice.IPAddresses;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Venue extends BaseEntity implements Serializable {
    private String address;
    private boolean allowCartPromoCode;
    private boolean canOrderAhead;
    private boolean canOrderFoodConcessions;
    private boolean canOrderFoodDelivery;
    private boolean canOrderIntermission;
    protected int code;
    private Persona defaultPersona;
    private boolean fmHasMenuDetailImages;
    private boolean fmHasMenuImages;
    private GPS gpsLocation;
    private String imageUrl;
    private String intermissionStandUuid;
    private java.util.List<String> ipAddresses;
    public boolean isDefault;
    private java.util.List<String> locationDeterminers;
    private java.util.List<PolygonLocation> meridianMapsLocation;
    private String name;
    private String orderAheadStandUuid;
    private java.util.List<Persona> personas;
    private String privacyPolicy;
    private Map<String, java.util.List<String>> productServices;
    private Persona selectedPersona;
    private boolean standHasLocationServiceTypes;
    private boolean standUsesMeridianLocation;
    private boolean standUsesSeatLocation;
    private String termsOfService;
    private String uuid;
    private String venueName;
    private String venueRules;

    public static class GPS implements Serializable {
        private double lat;
        private double lng;
        private double threshold;

        public GPS(double d, double d2, double d3) {
            this.lat = d;
            this.lng = d2;
            this.threshold = d3;
        }

        public static GPS fromJSON(JSONObject jSONObject) {
            if (jSONObject != null) {
                return new GPS(jSONObject.optDouble("lat"), jSONObject.optDouble("long"), jSONObject.optDouble("distance_threshold"));
            }
            return null;
        }

        public double getLat() {
            return this.lat;
        }

        public double getLng() {
            return this.lng;
        }

        public double getThreshold() {
            return this.threshold;
        }
    }

    public static class List extends ArrayList<Venue> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        private Venue createVenueObject(String str, JSONObject jSONObject) {
            try {
                return (Venue) Class.forName(str).getConstructor(JSONObject.class).newInstance(jSONObject);
            } catch (Exception unused) {
                return null;
            }
        }

        public static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        public Venue getVenue(String str) {
            if (str == null) {
                return null;
            }
            for (Venue venue : this) {
                if (str.equals(venue.getUuid())) {
                    return venue;
                }
            }
            return null;
        }

        public Venue getVenueByGPS(double d, double d2) {
            for (Venue venue : this) {
                if (venue.isInVenueZone(d, d2)) {
                    return venue;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            String str = CoreDataModule.getInstance().getCoreDataService().venueClassName;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                Venue venue = str == null ? new Venue(jSONObjectOptJSONObject) : createVenueObject(str, jSONObjectOptJSONObject);
                if (venue != null) {
                    add(venue);
                }
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }
    }

    public static class Point implements Serializable {
        public double x;
        public double y;

        public static class List extends ArrayList<Point> {
            private static final long serialVersionUID = 1;

            public List() {
            }

            public static List fromJSON(JSONArray jSONArray) {
                if (jSONArray != null) {
                    return new List(jSONArray);
                }
                return null;
            }

            protected void load(JSONArray jSONArray) {
                clear();
                int length = jSONArray != null ? jSONArray.length() : 0;
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    Point pointFromJSON = jSONObjectOptJSONObject != null ? Point.fromJSON(jSONObjectOptJSONObject) : null;
                    if (pointFromJSON != null) {
                        add(pointFromJSON);
                    }
                }
            }

            protected List(JSONArray jSONArray) {
                load(jSONArray);
            }
        }

        public Point(double d, double d2) {
            this.x = d;
            this.y = d2;
        }

        public static Point fromJSON(JSONObject jSONObject) {
            if (jSONObject != null) {
                return new Point(jSONObject.optDouble("x"), jSONObject.optDouble("y"));
            }
            return null;
        }
    }

    public static class PolygonLocation implements Serializable {
        public String mapId;
        public java.util.List<Point> points;

        public PolygonLocation(String str, java.util.List<Point> list) {
            this.mapId = str;
            this.points = list;
        }

        public static PolygonLocation fromJSON(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("map_id");
            jSONObject.optDouble("y");
            return new PolygonLocation(strOptString, Point.List.fromJSON(jSONObject.optJSONArray("points")));
        }
    }

    public Venue(JSONObject jSONObject) {
        super(jSONObject);
        this.personas = new ArrayList();
        this.productServices = new HashMap();
        load(jSONObject);
    }

    private void applyPersonas(JSONObject jSONObject, Map<String, String> map) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.personas.add(Persona.create(next, map.get(next), jSONObject.optJSONObject(next).optJSONObject("product_services")));
        }
        if (jSONObject.length() > 0) {
            this.defaultPersona = this.personas.get(0);
        }
        String string = Settings.getInstance().getString("venue_selected_persona_" + this.uuid);
        if (string != null) {
            for (Persona persona : this.personas) {
                if (string.equals(persona.getName())) {
                    this.selectedPersona = persona;
                }
            }
        }
    }

    private void applyProductServices(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("product_types");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            String strOptString = jSONObjectOptJSONObject.optString("product_name");
            java.util.List<String> arrayList = this.productServices.get(strOptString);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("service_types");
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList.add(jSONArrayOptJSONArray2.optJSONObject(i2).optString("service_name"));
            }
            this.productServices.put(strOptString, arrayList);
        }
    }

    private Persona getPersona(String str) {
        if (str == null) {
            return null;
        }
        for (Persona persona : this.personas) {
            if (str.equals(persona.getName())) {
                return persona;
            }
        }
        return null;
    }

    public void applyVenueData(JSONObject jSONObject, Map<String, String> map) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("product_services");
        if (jSONObjectOptJSONObject != null) {
            applyProductServices(jSONObjectOptJSONObject);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("personas");
        if (jSONObjectOptJSONObject2 != null) {
            applyPersonas(jSONObjectOptJSONObject2, map);
        }
    }

    public String getAddress() {
        return this.address;
    }

    public int getCode() {
        return this.code;
    }

    public Persona getCurrentPersona() {
        Persona persona = this.selectedPersona;
        return persona != null ? persona : this.defaultPersona;
    }

    public boolean getFmHasMenuDetailImages() {
        return this.fmHasMenuDetailImages;
    }

    public boolean getFmHasMenuImages() {
        return this.fmHasMenuImages;
    }

    public GPS getGpsLocation() {
        return this.gpsLocation;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getIntermissionStandUuid() {
        return this.intermissionStandUuid;
    }

    public java.util.List<String> getIpAddresses() {
        return this.ipAddresses;
    }

    public java.util.List<String> getLocationDeterminers() {
        return this.locationDeterminers;
    }

    public java.util.List<PolygonLocation> getMeridianMapsLocation() {
        return this.meridianMapsLocation;
    }

    public String getName() {
        return this.name;
    }

    public String getOrderAheadStandUuid() {
        return this.orderAheadStandUuid;
    }

    public java.util.List<Persona> getPersonas() {
        return this.personas;
    }

    public String getPrivacyPolicy() {
        return this.privacyPolicy;
    }

    public String getTermsOfService() {
        return this.termsOfService;
    }

    public JSONObject getTermsOfServiceAsJson() {
        String termsOfService = getTermsOfService();
        if (Utils.Str.isEmpty(termsOfService)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = termsOfService.split("\\r\\n");
        if (strArrSplit == null || strArrSplit.length == 0) {
            strArrSplit = termsOfService.split("\\n");
        }
        for (String str : strArrSplit) {
            HashMap map = new HashMap();
            map.put("text", str);
            arrayList.add(map);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("content", arrayList);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getVenueName() {
        return this.venueName;
    }

    public String getVenueRules() {
        return this.venueRules;
    }

    public boolean hasLocationDependentServiceType() {
        return true;
    }

    public boolean hasLocationServiceTypes() {
        return this.standHasLocationServiceTypes;
    }

    public boolean hasPersona(String str) {
        if (str == null) {
            return false;
        }
        Iterator<Persona> it = this.personas.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getName())) {
                return true;
            }
        }
        return false;
    }

    public boolean hasProductService(String str, String str2) {
        Persona persona = this.selectedPersona;
        if (persona != null) {
            return persona.hasProductService(str, str2);
        }
        java.util.List<String> list = this.productServices.get(str);
        if (str2 == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isAllowCartPromoCode() {
        return this.allowCartPromoCode;
    }

    public boolean isCanOrderAhead() {
        return this.canOrderAhead;
    }

    public boolean isCanOrderFoodConcessions() {
        return this.canOrderFoodConcessions;
    }

    public boolean isCanOrderFoodDelivery() {
        return this.canOrderFoodDelivery;
    }

    public boolean isCanOrderIntermission() {
        return this.canOrderIntermission;
    }

    public boolean isInVenueZone() {
        boolean zContains = this.locationDeterminers.contains("gps");
        Location location = CoreLocationManager.getInstance().getLocation();
        if (zContains && location != null && isInVenueZone(location.getLatitude(), location.getLongitude())) {
            Venues.getInstance().setReasonInsideVenueDetected("GPS");
            return true;
        }
        String ipAddress = IPAddresses.getInstance().getIpAddress();
        if (ipAddress == null || !isInVenueZone(ipAddress)) {
            return false;
        }
        Venues.getInstance().setReasonInsideVenueDetected("WIFI_IP");
        return true;
    }

    public boolean isStandUsesMeridianLocation() {
        return this.standUsesMeridianLocation;
    }

    public boolean isStandUsesSeatLocation() {
        return this.standUsesSeatLocation;
    }

    protected void load(JSONObject jSONObject) {
        ArrayList arrayList;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("uuid");
            int iOptInt = jSONObject.optInt("code", -100);
            String strOptString2 = jSONObject.optString("display_name");
            String strOptString3 = jSONObject.optString("name");
            String strOptString4 = jSONObject.optString("display_address");
            String strOptString5 = jSONObject.optString("privacy_policy");
            String strOptString6 = jSONObject.optString("terms_of_service");
            String strOptString7 = jSONObject.optString("venue_rules");
            String strOptString8 = jSONObject.optString("venue_image_url");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gps");
            GPS gpsFromJSON = jSONObjectOptJSONObject != null ? GPS.fromJSON(jSONObjectOptJSONObject) : null;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("meridian_maps");
            if (jSONArrayOptJSONArray != null) {
                arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(PolygonLocation.fromJSON(jSONArrayOptJSONArray.optJSONObject(i)));
                }
            } else {
                arrayList = null;
            }
            java.util.List<String> listOptList = Utils.JSON.optList(jSONObject.optString("local_ip_addresses"), ",");
            java.util.List<String> listOptList2 = Utils.JSON.optList(jSONObject.optJSONArray("location_determiners"));
            if (listOptList2.size() == 0) {
                listOptList2.add("gps");
            }
            String strOptString9 = jSONObject.optString("order_ahead_stand_uuid", null);
            String strOptString10 = jSONObject.optString("intermission_stand_uuid", null);
            boolean zOptBoolean = jSONObject.optBoolean("default_venue", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("can_order_food_concessions");
            boolean zOptBoolean3 = jSONObject.optBoolean("can_order_food_delivery");
            boolean zOptBoolean4 = jSONObject.optBoolean("can_order_ahead", false);
            boolean zOptBoolean5 = jSONObject.optBoolean("can_order_intermission", false);
            boolean zOptBoolean6 = jSONObject.optBoolean("allow_cart_promo_code");
            this.uuid = strOptString;
            this.name = strOptString2;
            this.venueName = strOptString3;
            setCode(iOptInt);
            this.gpsLocation = gpsFromJSON;
            this.ipAddresses = listOptList;
            this.imageUrl = strOptString8;
            this.address = strOptString4;
            this.privacyPolicy = strOptString5;
            this.termsOfService = strOptString6;
            this.venueRules = strOptString7;
            this.meridianMapsLocation = arrayList;
            this.orderAheadStandUuid = strOptString9;
            this.intermissionStandUuid = strOptString10;
            this.isDefault = zOptBoolean;
            this.locationDeterminers = listOptList2;
            this.canOrderFoodConcessions = zOptBoolean2;
            this.canOrderFoodDelivery = zOptBoolean3;
            this.canOrderAhead = zOptBoolean4;
            this.canOrderIntermission = zOptBoolean5;
            this.allowCartPromoCode = zOptBoolean6;
            this.fmHasMenuImages = jSONObject.optBoolean("fm_has_menu_images", true);
            this.fmHasMenuDetailImages = jSONObject.optBoolean("fm_has_menu_detail_images", true);
            this.standUsesSeatLocation = jSONObject.optBoolean("stand_uses_seat_location");
            this.standUsesMeridianLocation = jSONObject.optBoolean("stand_uses_meridian_location");
            this.standHasLocationServiceTypes = jSONObject.optBoolean("location_service_types");
        }
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setSelectedPersona(String str) {
        Persona persona = getPersona(str);
        if (persona == null) {
            return;
        }
        this.selectedPersona = persona;
        Settings.getInstance().putString("venue_selected_persona_" + this.uuid, this.selectedPersona.getName());
    }

    @Override // com.venuenext.vncoredata.BaseEntity
    public String toString() {
        return String.format("%s\nproduct services:%s\npersonas:%s", this.name, this.productServices, this.personas);
    }

    protected boolean isInVenueZone(String str) {
        if (Utils.Str.lenght(str) == 0) {
            return false;
        }
        Iterator<String> it = this.ipAddresses.iterator();
        while (it.hasNext()) {
            if (Utils.Str.equals(it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    protected boolean isInVenueZone(double d, double d2) {
        GPS gps = this.gpsLocation;
        if (gps == null) {
            return false;
        }
        return Utils.Location.getDistance(gps.getLat(), this.gpsLocation.getLng(), d, d2) * 1000.0d <= this.gpsLocation.getThreshold();
    }
}
