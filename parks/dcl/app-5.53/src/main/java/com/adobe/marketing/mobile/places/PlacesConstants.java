package com.adobe.marketing.mobile.places;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class PlacesConstants {
    static final long DEFAULT_MEMBERSHIP_TTL = 3600;
    static final int DEFAULT_NEARBYPOI_COUNT = 20;
    static final int DEFAULT_NETWORK_TIMEOUT = 2;
    static final String FRIENDLY_NAME = "Places";
    static final double INVALID_LAT_LON = 999.999d;
    static final String LOG_TAG = "Places";
    static final String MODULE_NAME = "com.adobe.module.places";

    private PlacesConstants() {
    }

    static final class DataStoreKeys {
        static final String AUTH_STATUS = "authstatus";
        static final String CURRENT_POI = "currentpoi";
        static final String LAST_ENTERED_POI = "lastenteredpoi";
        static final String LAST_EXITED_POI = "lastexitedpoi";
        static final String LAST_KNOWN_LATITUDE = "lastknownlatitude";
        static final String LAST_KNOWN_LONGITUDE = "lastknownlongitude";
        static final String MEMBERSHIP_VALID_UNTIL = "places_membership_valid_until";
        static final String NEARBYPOIS = "nearbypois";

        private DataStoreKeys() {
        }
    }

    static final class POIKeys {
        static final String IDENTIFIER = "regionid";
        static final String LATITUDE = "latitude";
        static final String LIBRARY = "libraryid";
        static final String LONGITUDE = "longitude";
        static final String METADATA = "regionmetadata";
        static final String NAME = "regionname";
        static final String RADIUS = "radius";
        static final String USER_IS_WITHIN = "useriswithin";
        static final String WEIGHT = "weight";

        private POIKeys() {
        }
    }

    static final class ServerKeys {
        static final String PLACES_EDGE = "placesedgequery";

        private ServerKeys() {
        }
    }

    static final class Location {
        static final String PROVIDER_TAG = "com.adobe.lastKnownLocation";

        private Location() {
        }
    }

    static final class QueryResponseJsonKeys {
        static final String PLACES = "places";
        static final String POI = "pois";
        static final String POI_DETAILS = "p";
        static final String POI_MEMBERS = "userWithin";
        static final String POI_METADATA = "x";

        private QueryResponseJsonKeys() {
        }
    }

    static final class SharedStateKeys {
        static final String AUTH_STATUS = "authstatus";
        static final String CURRENT_POI = "currentpoi";
        static final String LAST_ENTERED_POI = "lastenteredpoi";
        static final String LAST_EXITED_POI = "lastexitedpoi";
        static final String NEARBYPOIS = "nearbypois";
        static final String VALID_UNTIL = "validuntil";

        private SharedStateKeys() {
        }
    }

    static final class EventName {
        static final String LOCATION_TRACKING = "Location Tracking Event";
        static final String RESPONSE_GETLASTKNOWNLOCATION = "responsegetlastknownlocation";
        static final String RESPONSE_GETNEARBYPLACES = "responsegetnearbyplaces";
        static final String RESPONSE_GETUSERWITHINPLACES = "responsegetuserwithinplaces";
        static final String RESPONSE_PROCESSREGIONEVENT = "responseprocessregionevent";

        private EventName() {
        }
    }

    static final class EventDataKeys {
        private EventDataKeys() {
        }

        static final class Places {
            static final String AUTH_STATUS = "authstatus";
            static final String LAST_KNOWN_LATITUDE = "lastknownlatitude";
            static final String LAST_KNOWN_LONGITUDE = "lastknownlongitude";
            static final String LATITUDE = "latitude";
            static final String LONGITUDE = "longitude";
            static final String NEAR_BY_PLACES_LIST = "nearbypois";
            static final String PLACES_COUNT = "count";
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
            static final String RESULT_STATUS = "status";
            static final String TRIGGERING_REGION = "triggeringregion";
            static final String USER_WITHIN_POIS = "userwithinpois";

            private Places() {
            }
        }

        static final class Configuration {
            static final String CONFIG_KEY_EXPERIENCE_EVENT_DATASET = "messaging.eventDataset";
            static final String CONFIG_KEY_GLOBAL_PRIVACY = "global.privacy";
            static final String CONFIG_KEY_LIBRARY_ID = "id";
            static final String CONFIG_KEY_PLACES_ENDPOINT = "places.endpoint";
            static final String CONFIG_KEY_PLACES_LIBRARIES = "places.libraries";
            static final String CONFIG_KEY_PLACES_MEMBERSHIP_TTL = "places.membershipttl";
            static final String EXTENSION_NAME = "com.adobe.module.configuration";

            private Configuration() {
            }
        }
    }

    static final class EventMask {
        static final String EVENT_TYPE = "xdm.eventType";
        static final String POI_ID = "xdm.placeContext.POIinteraction.poiDetail.poiID";

        private EventMask() {
        }
    }

    static final class XDM {
        private XDM() {
        }

        static final class Key {
            static final String COLLECT = "collect";
            static final String DATASET_ID = "datasetId";
            static final String EVENT_TYPE = "eventType";
            static final String KEY = "key";
            static final String LIST = "list";
            static final String META = "meta";
            static final String METADATA = "metadata";
            static final String NAME = "name";
            static final String PLACE_CONTEXT = "placeContext";
            static final String POI_DETAIL = "poiDetail";
            static final String POI_ID = "poiID";
            static final String POI_INTERACTION = "POIinteraction";
            static final String VALUE = "value";
            static final String XDM = "xdm";

            private Key() {
            }
        }

        static final class Location {
            private Location() {
            }

            static final class EventType {
                static final String ENTRY = "location.entry";
                static final String EXIT = "location.exit";

                private EventType() {
                }
            }
        }
    }
}
