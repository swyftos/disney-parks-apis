package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class IdentityState {
    private static final String LOG_SOURCE = "IdentityState";
    private boolean hasBooted;
    private IdentityProperties identityProperties;
    private final IdentityStorageManager identityStorageManager;
    private final List<ProfileAttributeHandler> profileAttributeHandlers;
    private final ProfileAttributeStore profileAttributeStore;

    IdentityState() {
        this(new IdentityStorageManager(ServiceProvider.getInstance().getDataStoreService()));
    }

    IdentityState(IdentityStorageManager identityStorageManager) {
        this.identityStorageManager = identityStorageManager;
        ProfileAttributeStore profileAttributeStore = identityStorageManager.getProfileAttributeStore();
        this.profileAttributeStore = profileAttributeStore;
        this.profileAttributeHandlers = ProfileAttributeHandlers.all(profileAttributeStore);
        IdentityProperties identityPropertiesLoadPropertiesFromPersistence = identityStorageManager.loadPropertiesFromPersistence();
        this.identityProperties = identityPropertiesLoadPropertiesFromPersistence == null ? new IdentityProperties() : identityPropertiesLoadPropertiesFromPersistence;
    }

    IdentityProperties getIdentityProperties() {
        return this.identityProperties;
    }

    boolean bootupIfReady(SharedStateCallback sharedStateCallback) {
        if (this.hasBooted) {
            return true;
        }
        if (this.identityProperties.getECID() == null && !loadEcidForBootup(sharedStateCallback)) {
            return false;
        }
        this.hasBooted = true;
        Log.debug("EdgeIdentity", LOG_SOURCE, "Edge Identity has successfully booted up", new Object[0]);
        publishProfileAttributesSharedState(sharedStateCallback, null);
        return this.hasBooted;
    }

    private boolean loadEcidForBootup(SharedStateCallback sharedStateCallback) {
        SharedStateResult sharedState = sharedStateCallback.getSharedState("com.adobe.module.eventhub", null);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            return false;
        }
        ECID ecidLoadEcidFromDirectIdentityPersistence = this.identityStorageManager.loadEcidFromDirectIdentityPersistence();
        if (ecidLoadEcidFromDirectIdentityPersistence != null) {
            this.identityProperties.setECID(ecidLoadEcidFromDirectIdentityPersistence);
            Log.debug("EdgeIdentity", LOG_SOURCE, "On bootup Loading ECID from direct Identity extension '" + ecidLoadEcidFromDirectIdentityPersistence + "'", new Object[0]);
        } else if (isIdentityDirectRegistered(sharedState.getValue())) {
            SharedStateResult sharedState2 = sharedStateCallback.getSharedState("com.adobe.module.identity", null);
            if (sharedState2 == null || sharedState2.getStatus() != SharedStateStatus.SET) {
                Log.debug("EdgeIdentity", LOG_SOURCE, "On bootup direct Identity extension is registered, waiting for its state change.", new Object[0]);
                return false;
            }
            handleECIDFromIdentityDirect(EventUtils.getECID(sharedState2.getValue()));
        } else {
            this.identityProperties.setECID(new ECID());
            Log.debug("EdgeIdentity", LOG_SOURCE, "Generating new ECID on bootup '" + this.identityProperties.getECID().toString() + "'", new Object[0]);
        }
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
        return true;
    }

    void resetIdentifiers() {
        IdentityProperties identityProperties = new IdentityProperties();
        this.identityProperties = identityProperties;
        identityProperties.setECID(new ECID());
        this.identityProperties.setECIDSecondary(null);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
    }

    void updateCustomerIdentifiers(IdentityMap identityMap) {
        this.identityProperties.updateCustomerIdentifiers(identityMap);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
    }

    void removeCustomerIdentifiers(IdentityMap identityMap) {
        this.identityProperties.removeCustomerIdentifiers(identityMap);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
    }

    void updateAdvertisingIdentifier(Event event, SharedStateCallback sharedStateCallback) {
        String adId = EventUtils.getAdId(event);
        if (this.identityProperties == null) {
            this.identityProperties = new IdentityProperties();
        }
        String adId2 = this.identityProperties.getAdId();
        if (adId2 == null) {
            adId2 = "";
        }
        if (adId2.equals(adId)) {
            return;
        }
        this.identityProperties.setAdId(adId);
        if (adId.isEmpty() || adId2.isEmpty()) {
            dispatchAdIdConsentRequestEvent(adId.isEmpty() ? "n" : "y");
        }
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
        sharedStateCallback.createXDMSharedState(buildXDMSharedState(), event);
    }

    boolean updateLegacyExperienceCloudId(ECID ecid) {
        ECID ecid2 = this.identityProperties.getECID();
        ECID eCIDSecondary = this.identityProperties.getECIDSecondary();
        if (ecid != null && (ecid.equals(ecid2) || ecid.equals(eCIDSecondary))) {
            return false;
        }
        if (ecid == null && eCIDSecondary == null) {
            return false;
        }
        this.identityProperties.setECIDSecondary(ecid);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
        Log.debug("EdgeIdentity", LOG_SOURCE, "Identity direct ECID updated to '" + ecid + "', updating the IdentityMap", new Object[0]);
        return true;
    }

    private void handleECIDFromIdentityDirect(ECID ecid) {
        if (ecid != null) {
            this.identityProperties.setECID(ecid);
            Log.debug("EdgeIdentity", LOG_SOURCE, "Identity direct ECID '" + ecid + "' was migrated to Edge Identity, updating the IdentityMap", new Object[0]);
        } else {
            this.identityProperties.setECID(new ECID());
            Log.debug("EdgeIdentity", LOG_SOURCE, "Identity direct ECID is null, generating new ECID '" + this.identityProperties.getECID() + "', updating the IdentityMap", new Object[0]);
        }
    }

    private boolean isIdentityDirectRegistered(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        return !MapUtils.isNullOrEmpty(DataReader.optTypedMap(Object.class, DataReader.optTypedMap(Object.class, map, "extensions", null), "com.adobe.module.identity", null));
    }

    private Map<String, Object> buildConsentAdIdRequestData(String str) {
        HashMap map = new HashMap();
        map.put("val", str);
        map.put(DeepLinkResortHybrid.ID_TYPE, "GAID");
        HashMap map2 = new HashMap();
        map2.put("adID", map);
        HashMap map3 = new HashMap();
        map3.put("consents", map2);
        return map3;
    }

    private void dispatchAdIdConsentRequestEvent(String str) {
        MobileCore.dispatchEvent(new Event.Builder("Consent Update Request for Ad ID", EventType.CONSENT, EventSource.UPDATE_CONSENT).setEventData(buildConsentAdIdRequestData(str)).build());
    }

    void updateProfileAttributes(Event event, SharedStateCallback sharedStateCallback) {
        Map<String, Object> mapCollectFromEvent;
        Map<String, Object> eventData = event.getEventData();
        if (MapUtils.isNullOrEmpty(eventData)) {
            Log.warning("EdgeIdentity", LOG_SOURCE, "Event data is null or empty for '" + event.getName() + "'; skipping update.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        for (ProfileAttributeHandler profileAttributeHandler : this.profileAttributeHandlers) {
            if (eventData.containsKey(profileAttributeHandler.getAttributeKey()) && (mapCollectFromEvent = profileAttributeHandler.collectFromEvent(event)) != null) {
                map.putAll(mapCollectFromEvent);
            }
        }
        if (map.isEmpty()) {
            Log.warning("EdgeIdentity", LOG_SOURCE, "No profile attributes collected from event data; skipping update.", new Object[0]);
        } else {
            publishProfileAttributesSharedState(sharedStateCallback, event);
            dispatchProfileAttributesEdgeEvent(map);
        }
    }

    void clearProfileAttributes(SharedStateCallback sharedStateCallback, Event event) {
        this.profileAttributeStore.clearAll();
        publishProfileAttributesSharedState(sharedStateCallback, event);
    }

    private void dispatchProfileAttributesEdgeEvent(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("eventType", "profile.updateAttributes");
        HashMap map3 = new HashMap();
        map3.put("xdm", map2);
        map3.put(Guest.DATA, map);
        MobileCore.dispatchEvent(new Event.Builder(CoreConstants.EventNames.UPDATE_PROFILE_ATTRIBUTES, EventType.EDGE, EventSource.REQUEST_CONTENT).setEventData(map3).build());
    }

    private void publishProfileAttributesSharedState(SharedStateCallback sharedStateCallback, Event event) {
        sharedStateCallback.createXDMSharedState(buildXDMSharedState(), event);
    }

    Map<String, Object> buildXDMSharedState() {
        HashMap map = new HashMap(this.identityProperties.toXDMData(false));
        Map<String, Object> mapCollectStoredProfileAttributes = collectStoredProfileAttributes();
        if (!mapCollectStoredProfileAttributes.isEmpty()) {
            map.put("profileAttributes", mapCollectStoredProfileAttributes);
        }
        return map;
    }

    private Map<String, Object> collectStoredProfileAttributes() {
        HashMap map = new HashMap();
        Iterator<ProfileAttributeHandler> it = this.profileAttributeHandlers.iterator();
        while (it.hasNext()) {
            Map<String, Object> mapCollectFromStorage = it.next().collectFromStorage();
            if (mapCollectFromStorage != null) {
                map.putAll(mapCollectFromStorage);
            }
        }
        return map;
    }
}
