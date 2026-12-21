package com.adobe.marketing.mobile;

import android.location.Location;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.places.PlacesAuthorizationStatus;
import com.adobe.marketing.mobile.places.PlacesExtension;
import com.adobe.marketing.mobile.places.PlacesPOI;
import com.adobe.marketing.mobile.places.PlacesRequestError;
import com.adobe.marketing.mobile.places.PlacesUtil;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Places {
    private static final String CLASS_NAME = "Places";
    private static final long EVENT_RESPONSE_TIMEOUT = 5000;
    public static final Class<? extends Extension> EXTENSION = PlacesExtension.class;
    public static final String EXTENSION_VERSION = "3.0.2";
    static final String LOG_TAG = "Places";

    private Places() {
    }

    public static String extensionVersion() {
        return "3.0.2";
    }

    public static void getNearbyPointsOfInterest(Location location, int i, AdobeCallback<List<PlacesPOI>> adobeCallback, AdobeCallback<PlacesRequestError> adobeCallback2) {
        getNearbyPointsOfInterestInternal(location, i, adobeCallback, adobeCallback2);
    }

    public static void processGeofenceEvent(GeofencingEvent geofencingEvent) {
        if (geofencingEvent.hasError()) {
            Log.warning("Places", "Places", "Ignoring call to processGeofenceEvent. Provided GeofencingEvent has an error. ErrorCode: %d ", Integer.valueOf(geofencingEvent.getErrorCode()));
            return;
        }
        String regionTransitionType = getRegionTransitionType(geofencingEvent.getGeofenceTransition());
        if ("none".equals(regionTransitionType)) {
            Log.warning("Places", "Places", "Ignoring call to processGeofenceEvent. Transition type of GeofencingEvent is not recognized.", new Object[0]);
            return;
        }
        List<Map<String, Object>> listCreateRegionsEventData = createRegionsEventData(geofencingEvent.getTriggeringGeofences(), regionTransitionType);
        if (listCreateRegionsEventData == null) {
            Log.warning("Places", "Places", "Ignoring call to processGeofenceEvent. No valid Places region found for the provided GeofencingEvent.", new Object[0]);
        } else {
            sendGeofenceEvents(listCreateRegionsEventData);
        }
    }

    public static void processGeofence(Geofence geofence, int i) {
        if (geofence == null) {
            Log.warning("Places", "Places", "Ignoring call to processGeofence. Geofence object is null.", new Object[0]);
        }
        String regionTransitionType = getRegionTransitionType(i);
        if ("none".equals(regionTransitionType)) {
            Log.warning("Places", "Places", "Ignoring call to processGeofence. TransitionType of the Geofence is not recognized.", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(geofence);
        List<Map<String, Object>> listCreateRegionsEventData = createRegionsEventData(arrayList, regionTransitionType);
        if (listCreateRegionsEventData == null) {
            Log.debug("Places", "Places", "Ignoring call to processGeofence. No valid Places region found for the provided Geofence", new Object[0]);
        } else {
            sendGeofenceEvents(listCreateRegionsEventData);
        }
    }

    public static void getCurrentPointsOfInterest(AdobeCallback<List<PlacesPOI>> adobeCallback) {
        if (adobeCallback == null) {
            Log.debug("Places", "Places", "Ignoring call to getCurrentPointsOfInterest. Callback provided with getCurrentPointsOfInterest API is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("requesttype", "requestgetuserwithinplaces");
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("requestgetuserwithinplaces", EventType.PLACES, EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Places.1
            final AdobeCallbackWithError userCallbackWithError;

            {
                this.userCallbackWithError = this.val$callback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) this.val$callback : null;
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                executeCallbackWithError(adobeError);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (eventData == null) {
                    this.val$callback.call(new ArrayList());
                    return;
                }
                try {
                    this.val$callback.call(PlacesUtil.convertMapToPOIList(DataReader.getTypedList(Map.class, eventData, "userwithinpois")));
                } catch (DataReaderException e) {
                    Log.warning("Places", "Places", String.format("Exception while reading POI from eventData. Returning empty POI list. Exception : %s", e.getLocalizedMessage()), new Object[0]);
                    this.val$callback.call(new ArrayList());
                }
            }

            private void executeCallbackWithError(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError = this.userCallbackWithError;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.fail(adobeError);
                } else {
                    this.val$callback.call(new ArrayList());
                }
            }
        });
    }

    public static void getLastKnownLocation(AdobeCallback<Location> adobeCallback) {
        if (adobeCallback == null) {
            Log.debug("Places", "Places", "Ignoring call to getLastKnownLocation. Callback is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("requesttype", "requestgetlastknownlocation");
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("requestgetlastknownlocation", EventType.PLACES, EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Places.2
            final AdobeCallbackWithError userCallbackWithError;

            {
                this.userCallbackWithError = this.val$callback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) this.val$callback : null;
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                executeCallbackWithError(adobeError);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (eventData == null || eventData.isEmpty()) {
                    Log.warning("Places", "Places", "Places response event have empty event data, returning null to getLastKnownLocation API call.", new Object[0]);
                    this.val$callback.call(null);
                    return;
                }
                try {
                    double d = DataReader.getDouble(eventData, "lastknownlatitude");
                    double d2 = DataReader.getDouble(eventData, "lastknownlongitude");
                    if (PlacesUtil.isValidLat(d) && PlacesUtil.isValidLon(d2)) {
                        Location location = new Location("com.adobe.places.lastknownlocation");
                        location.setLatitude(d);
                        location.setLongitude(d2);
                        this.val$callback.call(location);
                        return;
                    }
                    Log.warning("Places", "Places", "Unable to read valid latitude and longitude from Places response event, returning null to getLastKnownLocation API call.", new Object[0]);
                    this.val$callback.call(null);
                } catch (DataReaderException unused) {
                    Log.error("Places", "Places", "Unable to read latitude and longitude from Places response event", new Object[0]);
                    this.userCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
                }
            }

            private void executeCallbackWithError(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError = this.userCallbackWithError;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.fail(adobeError);
                } else {
                    this.val$callback.call(null);
                }
            }
        });
    }

    public static void clear() {
        HashMap map = new HashMap();
        map.put("requesttype", "requestreset");
        MobileCore.dispatchEvent(new Event.Builder("requestreset", EventType.PLACES, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void setAuthorizationStatus(PlacesAuthorizationStatus placesAuthorizationStatus) {
        if (placesAuthorizationStatus == null) {
            Log.warning("Places", "Places", "Ignoring call to setAuthorizationStatus. PlacesAuthorizationStatus cannot be set to null. Provide a valid value.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("requesttype", "requestsetauthorizationstatus");
        map.put("authstatus", placesAuthorizationStatus.stringValue());
        MobileCore.dispatchEvent(new Event.Builder("requestsetauthorizationstatus", EventType.PLACES, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    private static List<Map<String, Object>> createRegionsEventData(List<Geofence> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Geofence geofence : list) {
                if (geofence != null) {
                    HashMap map = new HashMap();
                    map.put(AnalyticsConstants.EventDataKeys.Places.REGION_ID, geofence.getRequestId());
                    map.put("regioneventtype", str);
                    arrayList.add(map);
                }
            }
        }
        return arrayList;
    }

    private static void sendGeofenceEvents(List<Map<String, Object>> list) {
        for (Map<String, Object> map : list) {
            map.put("requesttype", "requestprocessregionevent");
            MobileCore.dispatchEvent(new Event.Builder("requestprocessregionevent", EventType.PLACES, EventSource.REQUEST_CONTENT).setEventData(map).build());
        }
    }

    private static String getRegionTransitionType(int i) {
        if (i == 1) {
            return "entry";
        }
        if (i == 2) {
            return "exit";
        }
        return "none";
    }

    private static void getNearbyPointsOfInterestInternal(Location location, int i, final AdobeCallback<List<PlacesPOI>> adobeCallback, final AdobeCallback<PlacesRequestError> adobeCallback2) {
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(location.getLatitude()));
        map.put("longitude", Double.valueOf(location.getLongitude()));
        map.put("count", Integer.valueOf(i));
        map.put("requesttype", "requestgetnearbyplaces");
        MobileCore.dispatchEventWithResponseCallback(new Event.Builder("requestgetnearbyplaces", EventType.PLACES, EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Places.3
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                Log.debug("Places", "Places", "Error occurred while retrieving nearbyPOIs, Adobe Error: %s.", adobeError.getErrorName());
                callErrorCallback(PlacesRequestError.UNKNOWN_ERROR);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                Map<String, Object> eventData = event.getEventData();
                if (eventData == null) {
                    callErrorCallback(PlacesRequestError.UNKNOWN_ERROR);
                    return;
                }
                try {
                    List typedList = DataReader.getTypedList(Map.class, eventData, "nearbypois");
                    PlacesRequestError placesRequestErrorFromInt = PlacesRequestError.fromInt(DataReader.getInt(eventData, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS));
                    if (placesRequestErrorFromInt == PlacesRequestError.OK) {
                        callSuccessCallback(PlacesUtil.convertMapToPOIList(typedList));
                    } else {
                        callErrorCallback(placesRequestErrorFromInt);
                    }
                } catch (DataReaderException unused) {
                    callErrorCallback(PlacesRequestError.UNKNOWN_ERROR);
                }
            }

            private void callErrorCallback(PlacesRequestError placesRequestError) {
                Log.debug("Places", "Places", "Error occurred while retrieving nearbyPOIs, Error code: %s.", placesRequestError);
                AdobeCallback adobeCallback3 = adobeCallback2;
                if (adobeCallback3 != null) {
                    adobeCallback3.call(placesRequestError);
                }
            }

            private void callSuccessCallback(List<PlacesPOI> list) {
                AdobeCallback adobeCallback3 = adobeCallback;
                if (adobeCallback3 != null) {
                    adobeCallback3.call(list);
                }
            }
        });
    }

    private static final class EventDataKeys {
        static final String AUTH_STATUS = "authstatus";
        static final String LAST_KNOWN_LATITUDE = "lastknownlatitude";
        static final String LAST_KNOWN_LONGITUDE = "lastknownlongitude";
        private static final String LATITUDE = "latitude";
        private static final String LONGITUDE = "longitude";
        private static final String MODULE_NAME = "com.adobe.module.places";
        private static final String NEAR_BY_PLACES_LIST = "nearbypois";
        private static final String PLACES_COUNT = "count";
        static final String REGION_EVENT_TYPE = "regioneventtype";
        static final String REGION_ID = "regionid";
        static final String REGION_METADATA = "regionmetadata";
        static final String REGION_NAME = "regionname";
        static final String REGION_TIMESTAMP = "timestamp";
        static final String REQUEST_TYPE = "requesttype";
        static final String REQUEST_TYPE_GET_LAST_KNOWN_LOCATION = "requestgetlastknownlocation";
        static final String REQUEST_TYPE_GET_NEARBY_PLACES = "requestgetnearbyplaces";
        static final String REQUEST_TYPE_GET_USER_WITHIN_PLACES = "requestgetuserwithinplaces";
        static final String REQUEST_TYPE_PROCESS_REGION_EVENT = "requestprocessregionevent";
        static final String REQUEST_TYPE_RESET = "requestreset";
        static final String REQUEST_TYPE_SET_AUTHORIZATION_STATUS = "requestsetauthorizationstatus";
        private static final String RESULT_STATUS = "status";
        static final String STATE_OWNER = "stateowner";
        static final String TRIGGERING_REGION = "triggeringregion";
        static final String USER_WITHIN_POIS = "userwithinpois";

        private EventDataKeys() {
        }
    }

    private static final class EventName {
        static final String REQUEST_GETLASTKNOWNLOCATION = "requestgetlastknownlocation";
        static final String REQUEST_GETNEARBYPLACES = "requestgetnearbyplaces";
        static final String REQUEST_GETUSERWITHINPLACES = "requestgetuserwithinplaces";
        static final String REQUEST_PROCESSREGIONEVENT = "requestprocessregionevent";
        static final String REQUEST_RESET = "requestreset";
        static final String REQUEST_SETAUTHORIZATIONSTATUS = "requestsetauthorizationstatus";

        private EventName() {
        }
    }

    private static final class PlacesRegion {
        static final String PLACE_EVENT_ENTRY = "entry";
        static final String PLACE_EVENT_EXIT = "exit";
        static final String PLACE_EVENT_NONE = "none";

        private PlacesRegion() {
        }
    }
}
