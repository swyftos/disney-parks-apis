package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.HitQueuing;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.PersistentHitQueue;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgeExtension extends Extension {
    private final String LOG_SOURCE;
    private NamedCollection dataStore;
    private final HitQueuing hitQueue;
    private NetworkResponseHandler networkResponseHandler;
    private final Object networkResponseHandlerMutex;
    private final EdgeSharedStateCallback sharedStateCallback;
    final EdgeState state;

    protected EdgeExtension(ExtensionApi extensionApi) {
        this(extensionApi, null);
    }

    protected EdgeExtension(ExtensionApi extensionApi, HitQueuing hitQueuing) {
        super(extensionApi);
        this.LOG_SOURCE = "EdgeExtension";
        this.networkResponseHandlerMutex = new Object();
        EdgeSharedStateCallback edgeSharedStateCallback = new EdgeSharedStateCallback() { // from class: com.adobe.marketing.mobile.EdgeExtension.1
            @Override // com.adobe.marketing.mobile.EdgeSharedStateCallback
            public SharedStateResult getSharedState(String str, Event event) {
                return EdgeExtension.this.getApi().getSharedState(str, event, false, SharedStateResolution.ANY);
            }

            @Override // com.adobe.marketing.mobile.EdgeSharedStateCallback
            public void createSharedState(Map<String, Object> map, Event event) {
                EdgeExtension.this.getApi().createSharedState(map, event);
            }
        };
        this.sharedStateCallback = edgeSharedStateCallback;
        if (hitQueuing == null) {
            this.hitQueue = new PersistentHitQueue(ServiceProvider.getInstance().getDataQueueService().getDataQueue(getName()), new EdgeHitProcessor(getNetworkResponseHandler(), new EdgeNetworkService(ServiceProvider.getInstance().getNetworkService()), getNamedCollection(), edgeSharedStateCallback, new EdgeExtensionStateCallback()));
        } else {
            this.hitQueue = hitQueuing;
        }
        this.state = new EdgeState(this.hitQueue, new EdgeProperties(getNamedCollection()), edgeSharedStateCallback);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.edge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Edge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return "3.0.2";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        super.onRegistered();
        getApi().registerEventListener(EventType.EDGE, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.EdgeExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleExperienceEventRequest(event);
            }
        });
        getApi().registerEventListener(EventType.CONSENT, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.EdgeExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConsentPreferencesUpdate(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE, EventSource.UPDATE_CONSENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.EdgeExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConsentUpdate(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE_IDENTITY, EventSource.RESET_COMPLETE, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.EdgeExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleResetComplete(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.EdgeExtension$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleGetLocationHint(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE, EventSource.UPDATE_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.EdgeExtension$$ExternalSyntheticLambda5
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleSetLocationHint(event);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onUnregistered() {
        super.onUnregistered();
        this.hitQueue.close();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        if (!this.state.bootupIfNeeded()) {
            return false;
        }
        if (EventUtils.isExperienceEvent(event) || EventUtils.isUpdateConsentEvent(event)) {
            return (getConfigurationState(event) == null || getIdentityXDMState(event) == null) ? false : true;
        }
        if (EventUtils.isResetComplete(event)) {
            return (getConfigurationState(event) == null || getIdentityXDMState(event, true) == null) ? false : true;
        }
        return true;
    }

    void handleExperienceEventRequest(Event event) {
        if (MapUtils.isNullOrEmpty(event.getEventData())) {
            Log.trace("Edge", "EdgeExtension", "Event with id %s contained no data, ignoring.", event.getUniqueIdentifier());
        } else {
            if (shouldIgnore(event)) {
                return;
            }
            processAndQueueEvent(event);
        }
    }

    void handleConsentUpdate(Event event) {
        if (MapUtils.isNullOrEmpty(event.getEventData())) {
            Log.trace("Edge", "EdgeExtension", "Consent update request with id %s contained no data, ignoring.", event.getUniqueIdentifier());
        } else {
            processAndQueueEvent(event);
        }
    }

    void handleConsentPreferencesUpdate(Event event) {
        if (MapUtils.isNullOrEmpty(event.getEventData())) {
            Log.trace("Edge", "EdgeExtension", "Consent preferences with id %s contained no data, ignoring.", event.getUniqueIdentifier());
        } else {
            this.state.updateCurrentConsent(ConsentStatus.getCollectConsentOrDefault(event.getEventData()));
        }
    }

    void handleResetComplete(Event event) {
        getNetworkResponseHandler().setLastResetDate(event.getTimestamp());
        if (this.hitQueue == null) {
            Log.warning("Edge", "EdgeExtension", "Hit queue is null, unable to queue reset complete event with id (%s).", event.getUniqueIdentifier());
        } else {
            this.hitQueue.queue(new EdgeDataEntity(event).toDataEntity());
        }
    }

    void handleGetLocationHint(Event event) {
        getApi().dispatch(new Event.Builder("Edge Location Hint Response", EventType.EDGE, EventSource.RESPONSE_IDENTITY).setEventData(new HashMap<String, Object>() { // from class: com.adobe.marketing.mobile.EdgeExtension.2
            {
                put("locationHint", EdgeExtension.this.state.getLocationHint());
            }
        }).inResponseToEvent(event).build());
    }

    void handleSetLocationHint(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (MapUtils.isNullOrEmpty(eventData)) {
            Log.trace("Edge", "EdgeExtension", "Location Hint update request event with id %s contained no data, ignoring.", event.getUniqueIdentifier());
            return;
        }
        try {
            this.state.setLocationHint(DataReader.getString(eventData, "locationHint"), 1800);
        } catch (DataReaderException e) {
            Log.debug("Edge", "EdgeExtension", "Failed to update location hint for request event '%s' with error '%s'.", event.getUniqueIdentifier(), e.getLocalizedMessage());
        }
    }

    void processAndQueueEvent(Event event) {
        Map<String, Object> configurationState = getConfigurationState(event);
        if (configurationState == null) {
            Log.warning("Edge", "EdgeExtension", "Unable to process the event '%s', Configuration shared state is null.", event.getUniqueIdentifier());
            return;
        }
        Map<String, Object> edgeConfiguration = EventUtils.getEdgeConfiguration(configurationState);
        if (StringUtils.isNullOrEmpty(DataReader.optString(edgeConfiguration, "edge.configId", (String) null))) {
            Log.debug("Edge", "EdgeExtension", "Missing edge.configId in Configuration, dropping event with unique id (%s)", event.getUniqueIdentifier());
            return;
        }
        Map<String, Object> identityXDMState = getIdentityXDMState(event);
        if (identityXDMState == null) {
            Log.warning("Edge", "EdgeExtension", "Unable to process the event '%s', Identity shared state is null.", event.getUniqueIdentifier());
        } else if (this.hitQueue == null) {
            Log.warning("Edge", "EdgeExtension", "Hit queue is null, unable to queue Edge event with id (%s).", event.getUniqueIdentifier());
        } else {
            this.hitQueue.queue(new EdgeDataEntity(event, edgeConfiguration, identityXDMState).toDataEntity());
        }
    }

    private Map<String, Object> getConfigurationState(Event event) {
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            return null;
        }
        return sharedState.getValue();
    }

    private Map<String, Object> getIdentityXDMState(Event event) {
        return getIdentityXDMState(event, false);
    }

    private Map<String, Object> getIdentityXDMState(Event event, boolean z) {
        SharedStateResult xDMSharedState = getApi().getXDMSharedState("com.adobe.edge.identity", event, z, SharedStateResolution.ANY);
        if (xDMSharedState == null || xDMSharedState.getStatus() != SharedStateStatus.SET) {
            return null;
        }
        return xDMSharedState.getValue();
    }

    private boolean shouldIgnore(Event event) {
        if (getConsentForEvent(event) != ConsentStatus.NO) {
            return false;
        }
        Log.debug("Edge", "EdgeExtension", "Ignoring event with id %s due to collect consent setting (n).", event.getUniqueIdentifier());
        return true;
    }

    private ConsentStatus getConsentForEvent(Event event) {
        SharedStateResult xDMSharedState = getApi().getXDMSharedState("com.adobe.edge.consent", event, false, SharedStateResolution.ANY);
        if (xDMSharedState == null || xDMSharedState.getStatus() != SharedStateStatus.SET) {
            Log.debug("Edge", "EdgeExtension", "Consent XDM Shared state is unavailable for event %s, using current consent.", event.getUniqueIdentifier());
            return this.state.getCurrentCollectConsent();
        }
        return ConsentStatus.getCollectConsentOrDefault(xDMSharedState.getValue());
    }

    private NamedCollection getNamedCollection() {
        if (this.dataStore == null) {
            this.dataStore = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("EdgeDataStorage");
        }
        return this.dataStore;
    }

    private NetworkResponseHandler getNetworkResponseHandler() {
        synchronized (this.networkResponseHandlerMutex) {
            try {
                if (this.networkResponseHandler == null) {
                    this.networkResponseHandler = new NetworkResponseHandler(getNamedCollection(), new EdgeExtensionStateCallback());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.networkResponseHandler;
    }

    private class EdgeExtensionStateCallback implements EdgeStateCallback {
        private EdgeExtensionStateCallback() {
        }

        @Override // com.adobe.marketing.mobile.EdgeStateCallback
        public Map<String, Object> getImplementationDetails() {
            EdgeState edgeState = EdgeExtension.this.state;
            if (edgeState != null) {
                return edgeState.getImplementationDetails();
            }
            return null;
        }

        @Override // com.adobe.marketing.mobile.EdgeStateCallback
        public String getLocationHint() {
            EdgeState edgeState = EdgeExtension.this.state;
            if (edgeState != null) {
                return edgeState.getLocationHint();
            }
            return null;
        }

        @Override // com.adobe.marketing.mobile.EdgeStateCallback
        public void setLocationHint(String str, int i) {
            EdgeState edgeState = EdgeExtension.this.state;
            if (edgeState != null) {
                edgeState.setLocationHint(str, i);
            }
        }
    }
}
