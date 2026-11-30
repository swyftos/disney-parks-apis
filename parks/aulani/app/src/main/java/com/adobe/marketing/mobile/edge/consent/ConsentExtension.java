package com.adobe.marketing.mobile.edge.consent;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class ConsentExtension extends Extension {
    private static final String LOG_SOURCE = "ConsentExtension";
    private final ConsentManager consentManager;
    private long lastConsentUpdateTime;

    protected ConsentExtension(ExtensionApi extensionApi) {
        this(extensionApi, ServiceProvider.getInstance().getDataStoreService().getNamedCollection("com.adobe.edge.consent"));
    }

    protected ConsentExtension(ExtensionApi extensionApi, NamedCollection namedCollection) {
        this(extensionApi, new ConsentManager(namedCollection));
    }

    protected ConsentExtension(ExtensionApi extensionApi, ConsentManager consentManager) {
        super(extensionApi);
        this.lastConsentUpdateTime = 0L;
        this.consentManager = consentManager;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.edge.consent";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Consent";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return "3.0.3";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.EDGE, EventSource.CONSENT_PREFERENCE, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.ConsentExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleEdgeConsentPreferenceHandle(event);
            }
        });
        getApi().registerEventListener(EventType.CONSENT, EventSource.UPDATE_CONSENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.ConsentExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConsentUpdate(event);
            }
        });
        getApi().registerEventListener(EventType.CONSENT, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.ConsentExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRequestContent(event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.consent.ConsentExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleConfigurationResponse(event);
            }
        });
        handleInitialization();
    }

    void handleInitialization() {
        if (this.consentManager.getCurrentConsents().isEmpty()) {
            return;
        }
        shareCurrentConsents(null);
    }

    void handleConsentUpdate(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "Consent data not found in consent update event. Dropping event.", new Object[0]);
            return;
        }
        Consents consents = new Consents(eventData);
        if (consents.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "Unable to find valid data from consent update event. Dropping event.", new Object[0]);
            return;
        }
        boolean z = event.getTimestamp() > this.lastConsentUpdateTime + 1000;
        consents.setTimestamp(event.getTimestamp());
        if (!this.consentManager.mergeAndPersist(consents) && !z) {
            Log.debug("Consent", LOG_SOURCE, "Consent update request did not change preferences and is within %d ms of the previous update request, dropping event.", 1000L);
            return;
        }
        shareCurrentConsents(event);
        dispatchEdgeConsentUpdateEvent(consents);
        this.lastConsentUpdateTime = event.getTimestamp();
    }

    void handleEdgeConsentPreferenceHandle(Event event) {
        List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, event.getEventData(), AssuranceConstants.AssuranceEventKeys.PAYLOAD, null);
        if (listOptTypedListOfMap == null || listOptTypedListOfMap.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "Ignoring the consent:preferences handle event from Edge Network, empty/missing payload.", new Object[0]);
            return;
        }
        Consents consents = new Consents(prepareConsentXDMMapWithPayload((Map) listOptTypedListOfMap.get(0)));
        if (consents.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "Ignoring the consent:preferences handle event from Edge Network, no valid consent data found.", new Object[0]);
            return;
        }
        Consents currentConsents = this.consentManager.getCurrentConsents();
        if ((consents.getTimestamp() == null || consents.getTimestamp().equals(currentConsents.getTimestamp())) && consents.equalsIgnoreTimestamp(currentConsents)) {
            Log.debug("Consent", LOG_SOURCE, "Ignoring the consent:preferences handle event from Edge Network. There is no modification from existing consent data", new Object[0]);
            return;
        }
        consents.setTimestamp(event.getTimestamp());
        this.consentManager.mergeAndPersist(consents);
        shareCurrentConsents(event);
    }

    void handleRequestContent(Event event) {
        getApi().dispatch(new Event.Builder("Get Consents Response", EventType.CONSENT, EventSource.RESPONSE_CONTENT).setEventData(this.consentManager.getCurrentConsents().asXDMMap()).inResponseToEvent(event).build());
    }

    void handleConfigurationResponse(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "Event data configuration response event is empty, unable to read configuration consent.default. Dropping event.", new Object[0]);
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, eventData, "consent.default", null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "consent.default not found in configuration. Make sure Consent extension is installed in your mobile property", new Object[0]);
        }
        if (this.consentManager.updateDefaultConsents(new Consents((Map<String, Object>) mapOptTypedMap))) {
            shareCurrentConsents(event);
        }
    }

    private void shareCurrentConsents(Event event) {
        Map<String, Object> mapAsXDMMap = this.consentManager.getCurrentConsents().asXDMMap();
        getApi().createXDMSharedState(mapAsXDMMap, event);
        if (this.consentManager.evaluateCollectConsentTransition()) {
            mapAsXDMMap.put("collectConsentResyncRequired", true);
        }
        getApi().dispatch(new Event.Builder("Consent Preferences Updated", EventType.CONSENT, EventSource.RESPONSE_CONTENT).setEventData(mapAsXDMMap).build());
    }

    private void dispatchEdgeConsentUpdateEvent(Consents consents) {
        if (consents == null || consents.isEmpty()) {
            Log.debug("Consent", LOG_SOURCE, "Consent data is null/empty, not dispatching Edge Consent Update event.", new Object[0]);
        } else {
            getApi().dispatch(new Event.Builder("Edge Consent Update Request", EventType.EDGE, EventSource.UPDATE_CONSENT).setEventData(consents.asXDMMap()).build());
        }
    }

    private Map<String, Object> prepareConsentXDMMapWithPayload(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("consents", map);
        return map2;
    }
}
