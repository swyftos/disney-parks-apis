package com.adobe.marketing.mobile.places;

import android.location.Location;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.Places;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class PlacesExtension extends Extension {
    private static final String CLASS_NAME = "PlacesExtension";
    ExtensionApi extensionApi;
    PlacesDispatcher placesDispatcher;
    PlacesQueryService queryService;
    PlacesState state;

    protected PlacesExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        this.extensionApi = extensionApi;
        this.state = new PlacesState(ServiceProvider.getInstance().getDataStoreService());
        this.queryService = new PlacesQueryService(ServiceProvider.getInstance().getNetworkService());
        this.placesDispatcher = new PlacesDispatcher(extensionApi);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Places.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.places";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Places";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        this.extensionApi.registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.places.PlacesExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConfigurationResponseEvent(event);
            }
        });
        this.extensionApi.registerEventListener(EventType.PLACES, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.places.PlacesExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handlePlacesRequestEvent(event);
            }
        });
        Map<String, Object> placesSharedState = this.state.getPlacesSharedState();
        if (placesSharedState == null || placesSharedState.isEmpty()) {
            return;
        }
        this.extensionApi.createSharedState(placesSharedState, null);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        if (this.extensionApi.getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY).getStatus() == SharedStateStatus.SET) {
            return true;
        }
        Log.debug("Places", CLASS_NAME, "readyForEvent - Waiting for configuration to process places events.", new Object[0]);
        return false;
    }

    void handlePlacesRequestEvent(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("Places", CLASS_NAME, "handlePlacesRequestEvent - Ignoring Places Request event, eventData is empty.", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(eventData, "requesttype", (String) null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.debug("Places", CLASS_NAME, "handlePlacesRequestEvent - Ignoring Places Request event due to missing request type", new Object[0]);
        }
        strOptString.getClass();
        switch (strOptString) {
            case "requestprocessregionevent":
                handleGeofenceEvent(event, retrieveConfigurationEventState(event));
                break;
            case "requestgetnearbyplaces":
                Map<String, Object> mapRetrieveConfigurationEventState = retrieveConfigurationEventState(event);
                saveLastKnownLocation(event);
                handleGetNearByPlaceEvent(event, mapRetrieveConfigurationEventState);
                break;
            case "requestgetlastknownlocation":
                handleGetLastKnownLocation(event);
                break;
            case "requestgetuserwithinplaces":
                handleGetUserWithinPOIsEvent(event);
                break;
            case "requestreset":
                reset();
                break;
            case "requestsetauthorizationstatus":
                handleSetAuthorizationStatusEvent(event);
                break;
            default:
                Log.debug("Places", CLASS_NAME, String.format("handlePlacesRequestEvent - Ignoring Places Request event due to a unrecognized request type - %s.", strOptString), new Object[0]);
                break;
        }
    }

    void handleConfigurationResponseEvent(Event event) {
        if (getMobilePrivacyStatus(retrieveConfigurationEventState(event)) == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Places", CLASS_NAME, "handleConfigurationResponseEvent - Stopping Places processing due to privacy opt-out.", new Object[0]);
            this.extensionApi.stopEvents();
            reset();
        }
    }

    private void handleGetUserWithinPOIsEvent(Event event) {
        Log.trace("Places", CLASS_NAME, "handleGetUserWithinPOIsEvent - Handling get user-within points of interest event.", new Object[0]);
        List<PlacesPOI> userWithInPOIs = this.state.getUserWithInPOIs();
        this.placesDispatcher.dispatchUserWithinPOIs(userWithInPOIs, event);
        this.placesDispatcher.dispatchUserWithinPOIs(userWithInPOIs, null);
    }

    private void handleGetLastKnownLocation(Event event) {
        Log.trace("Places", CLASS_NAME, "handleGetLastKnownLocation - Handling get last known location event", new Object[0]);
        Location locationLoadLastKnownLocation = this.state.loadLastKnownLocation();
        if (locationLoadLastKnownLocation == null) {
            this.placesDispatcher.dispatchLastKnownLocation(999.999d, 999.999d, event);
        } else {
            this.placesDispatcher.dispatchLastKnownLocation(locationLoadLastKnownLocation.getLatitude(), locationLoadLastKnownLocation.getLongitude(), event);
            this.placesDispatcher.dispatchLastKnownLocation(locationLoadLastKnownLocation.getLatitude(), locationLoadLastKnownLocation.getLongitude(), null);
        }
    }

    private void saveLastKnownLocation(Event event) {
        if (getMobilePrivacyStatus(retrieveConfigurationEventState(event)) == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Places", CLASS_NAME, "saveLastKnownLocation - Ignoring to save the last known location, Privacy opted out", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        double dOptDouble = DataReader.optDouble(eventData, "latitude", 999.999d);
        double dOptDouble2 = DataReader.optDouble(eventData, "longitude", 999.999d);
        if (!PlacesUtil.isValidLat(dOptDouble) || !PlacesUtil.isValidLon(dOptDouble2)) {
            Log.debug("Places", CLASS_NAME, "saveLastKnownLocation - Unable to save location, invalid latitude/longitude", new Object[0]);
        } else {
            this.state.saveLastKnownLocation(dOptDouble, dOptDouble2);
        }
    }

    private void handleSetAuthorizationStatusEvent(Event event) {
        String strOptString = DataReader.optString(event.getEventData(), "authstatus", (String) null);
        if (!PlacesAuthorizationStatus.isValidStatus(strOptString)) {
            Log.debug("Places", CLASS_NAME, "handleSetAuthorizationStatusEvent - Invalid Authorization status value is set to Places Extension. Please check PlacesAuthorizationStatus class.", new Object[0]);
        } else {
            this.state.setAuthorizationStatus(strOptString);
            this.extensionApi.createSharedState(this.state.getPlacesSharedState(), event);
        }
    }

    private void reset() {
        Log.debug("Places", CLASS_NAME, "reset - Places shared state and persisted data has been reset.", new Object[0]);
        this.state.clearData();
        this.extensionApi.createSharedState(new HashMap(), null);
    }

    private void handleGetNearByPlaceEvent(final Event event, Map<String, Object> map) {
        Log.trace("Places", CLASS_NAME, "handleGetNearByPlaceEvent - Handling get near by place event.", new Object[0]);
        final PlacesConfiguration placesConfiguration = new PlacesConfiguration(map);
        if (!placesConfiguration.isValid()) {
            Log.debug("Places", CLASS_NAME, "handleGetNearByPlaceEvent - Ignoring the get nearby places event, Invalid Configuration", new Object[0]);
            this.placesDispatcher.dispatchNearbyPlaces(new ArrayList(), PlacesRequestError.CONFIGURATION_ERROR, event);
        } else if (getMobilePrivacyStatus(map) == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Places", CLASS_NAME, "handleGetNearByPlaceEvent - Ignoring the get nearby places event, Privacy opted out.", new Object[0]);
            this.placesDispatcher.dispatchNearbyPlaces(new ArrayList(), PlacesRequestError.PRIVACY_OPTED_OUT, event);
        } else {
            this.queryService.getNearbyPlaces(event.getEventData(), placesConfiguration, new PlacesQueryResponseCallback() { // from class: com.adobe.marketing.mobile.places.PlacesExtension$$ExternalSyntheticLambda2
                @Override // com.adobe.marketing.mobile.places.PlacesQueryResponseCallback
                public final void call(PlacesQueryResponse placesQueryResponse) {
                    PlacesExtension.$r8$lambda$YKgMUttp0azL_luMyUHyrShBbkA(this.f$0, event, placesConfiguration, placesQueryResponse);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$YKgMUttp0azL_luMyUHyrShBbkA(PlacesExtension placesExtension, Event event, PlacesConfiguration placesConfiguration, PlacesQueryResponse placesQueryResponse) {
        placesExtension.getClass();
        if (!placesQueryResponse.isSuccess) {
            Log.debug("Places", CLASS_NAME, placesQueryResponse.errorMessage, new Object[0]);
            placesExtension.placesDispatcher.dispatchNearbyPlaces(new ArrayList(), placesQueryResponse.resultStatus, event);
            return;
        }
        placesExtension.state.setMembershiptTtl(placesConfiguration.getMembershipTtl());
        placesExtension.state.processNetworkResponse(placesQueryResponse);
        placesExtension.extensionApi.createSharedState(placesExtension.state.getPlacesSharedState(), event);
        PlacesDispatcher placesDispatcher = placesExtension.placesDispatcher;
        List<PlacesPOI> allPOIs = placesQueryResponse.getAllPOIs();
        PlacesRequestError placesRequestError = PlacesRequestError.OK;
        placesDispatcher.dispatchNearbyPlaces(allPOIs, placesRequestError, event);
        placesExtension.placesDispatcher.dispatchNearbyPlaces(placesQueryResponse.getAllPOIs(), placesRequestError, null);
    }

    private void handleGeofenceEvent(Event event, Map<String, Object> map) {
        Log.trace("Places", CLASS_NAME, "handleGeofenceEvent - Handling get geofence place event.", new Object[0]);
        PlacesConfiguration placesConfiguration = new PlacesConfiguration(map);
        if (getMobilePrivacyStatus(map) == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Places", CLASS_NAME, "handleGeofenceEvent - Ignoring the geofence event, Privacy opted out.", new Object[0]);
            return;
        }
        this.state.setMembershiptTtl(placesConfiguration.getMembershipTtl());
        PlacesRegion placesRegionProcessRegionEvent = this.state.processRegionEvent(event);
        this.extensionApi.createSharedState(this.state.getPlacesSharedState(), event);
        this.placesDispatcher.dispatchRegionEvent(placesRegionProcessRegionEvent);
        this.placesDispatcher.dispatchExperienceEventToEdge(placesRegionProcessRegionEvent);
    }

    private Map<String, Object> retrieveConfigurationEventState(Event event) {
        return this.extensionApi.getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY).getValue();
    }

    private MobilePrivacyStatus getMobilePrivacyStatus(Map<String, Object> map) {
        if (map != null && map.containsKey("global.privacy")) {
            return MobilePrivacyStatus.fromString(DataReader.optString(map, "global.privacy", AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN));
        }
        return MobilePrivacyStatus.UNKNOWN;
    }
}
