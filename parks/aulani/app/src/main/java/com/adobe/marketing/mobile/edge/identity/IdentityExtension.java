package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class IdentityExtension extends Extension {
    private static final String LOG_SOURCE = "IdentityExtension";
    private final SharedStateCallback sharedStateHandle;
    private final IdentityState state;

    protected IdentityExtension(ExtensionApi extensionApi) {
        this(extensionApi, new IdentityState());
    }

    IdentityExtension(ExtensionApi extensionApi, IdentityState identityState) {
        super(extensionApi);
        this.sharedStateHandle = new SharedStateCallback() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension.1
            @Override // com.adobe.marketing.mobile.edge.identity.SharedStateCallback
            public SharedStateResult getSharedState(String str, Event event) {
                return IdentityExtension.this.getApi().getSharedState(str, event, false, SharedStateResolution.LAST_SET);
            }

            @Override // com.adobe.marketing.mobile.edge.identity.SharedStateCallback
            public void createXDMSharedState(Map<String, Object> map, Event event) {
                IdentityExtension.this.getApi().createXDMSharedState(map, event);
            }
        };
        this.state = identityState;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.edge.identity";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Edge Identity";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return "3.1.0";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        super.onRegistered();
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRequestContent(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRequestReset(event);
            }
        });
        getApi().registerEventListener(EventType.PROFILE_ATTRIBUTE, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleProfileAttributes(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE_IDENTITY, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRequestIdentity(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE_IDENTITY, EventSource.UPDATE_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda4
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleUpdateIdentities(event);
            }
        });
        getApi().registerEventListener(EventType.EDGE_IDENTITY, EventSource.REMOVE_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda5
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRemoveIdentity(event);
            }
        });
        getApi().registerEventListener(EventType.HUB, EventSource.SHARED_STATE, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension$$ExternalSyntheticLambda6
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleIdentityDirectECIDUpdate(event);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        if (!this.state.bootupIfReady(this.sharedStateHandle)) {
            return false;
        }
        if (!EventUtils.isGetUrlVariablesRequestEvent(event)) {
            return true;
        }
        SharedStateResult sharedState = this.sharedStateHandle.getSharedState("com.adobe.module.configuration", event);
        return sharedState != null && sharedState.getStatus() == SharedStateStatus.SET;
    }

    void handleRequestIdentity(Event event) {
        if (EventUtils.isGetUrlVariablesRequestEvent(event)) {
            handleUrlVariablesRequest(event);
        } else {
            handleGetIdentifiersRequest(event);
        }
    }

    void handleUrlVariablesRequest(Event event) {
        SharedStateResult sharedState = this.sharedStateHandle.getSharedState("com.adobe.module.configuration", event);
        String orgId = EventUtils.getOrgId(sharedState != null ? sharedState.getValue() : null);
        if (StringUtils.isNullOrEmpty(orgId)) {
            handleUrlVariableResponse(event, null, "Cannot process getUrlVariables request Identity event, Experience Cloud Org ID not found in configuration.");
            return;
        }
        ECID ecid = this.state.getIdentityProperties().getECID();
        String string = ecid != null ? ecid.toString() : null;
        if (StringUtils.isNullOrEmpty(string)) {
            handleUrlVariableResponse(event, null, "Cannot process getUrlVariables request Identity event, ECID not found.");
        } else {
            handleUrlVariableResponse(event, URLUtils.generateURLVariablesPayload(String.valueOf(TimeUtils.getUnixTimeInSeconds()), string, orgId));
        }
    }

    private void handleUrlVariableResponse(Event event, String str) {
        handleUrlVariableResponse(event, str, null);
    }

    private void handleUrlVariableResponse(Event event, String str, String str2) {
        Event eventBuild = new Event.Builder("Edge Identity Response URL Variables", EventType.EDGE_IDENTITY, EventSource.RESPONSE_IDENTITY).setEventData(new HashMap<String, Object>(str) { // from class: com.adobe.marketing.mobile.edge.identity.IdentityExtension.2
            final /* synthetic */ String val$urlVariables;

            {
                this.val$urlVariables = str;
                put("urlvariables", str);
            }
        }).inResponseToEvent(event).build();
        if (StringUtils.isNullOrEmpty(str) && !StringUtils.isNullOrEmpty(str2)) {
            Log.warning("EdgeIdentity", LOG_SOURCE, str2, new Object[0]);
        }
        getApi().dispatch(eventBuild);
    }

    void handleUpdateIdentities(Event event) {
        SharedStateResolver sharedStateResolverCreatePendingXDMSharedState = getApi().createPendingXDMSharedState(event);
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null) {
            Log.trace("EdgeIdentity", LOG_SOURCE, "Cannot update identifiers, event data is null.", new Object[0]);
            sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
            return;
        }
        IdentityMap identityMapFromXDMMap = IdentityMap.fromXDMMap(eventData);
        if (identityMapFromXDMMap == null) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Failed to update identifiers as no identifiers were found in the event data.", new Object[0]);
            sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
        } else {
            this.state.updateCustomerIdentifiers(identityMapFromXDMMap);
            sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
        }
    }

    void handleRemoveIdentity(Event event) {
        SharedStateResolver sharedStateResolverCreatePendingXDMSharedState = getApi().createPendingXDMSharedState(event);
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null) {
            Log.trace("EdgeIdentity", LOG_SOURCE, "Cannot remove identifiers, event data is null.", new Object[0]);
            sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
            return;
        }
        IdentityMap identityMapFromXDMMap = IdentityMap.fromXDMMap(eventData);
        if (identityMapFromXDMMap == null) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Failed to remove identifiers as no identifiers were found in the event data.", new Object[0]);
            sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
        } else {
            this.state.removeCustomerIdentifiers(identityMapFromXDMMap);
            sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
        }
    }

    private void handleGetIdentifiersRequest(Event event) {
        getApi().dispatch(new Event.Builder("Edge Identity Response Content One Time", EventType.EDGE_IDENTITY, EventSource.RESPONSE_IDENTITY).setEventData(this.state.getIdentityProperties().toXDMData(true)).inResponseToEvent(event).build());
    }

    void handleRequestReset(Event event) {
        SharedStateResolver sharedStateResolverCreatePendingXDMSharedState = getApi().createPendingXDMSharedState(event);
        this.state.resetIdentifiers();
        this.state.clearProfileAttributes(this.sharedStateHandle, event);
        sharedStateResolverCreatePendingXDMSharedState.resolve(this.state.getIdentityProperties().toXDMData());
        getApi().dispatch(new Event.Builder("Edge Identity Reset Identities Complete", EventType.EDGE_IDENTITY, EventSource.RESET_COMPLETE).inResponseToEvent(event).build());
    }

    void handleIdentityDirectECIDUpdate(Event event) {
        if (EventUtils.isSharedStateUpdateFor("com.adobe.module.identity", event)) {
            SharedStateResult sharedState = this.sharedStateHandle.getSharedState("com.adobe.module.identity", event);
            Map<String, Object> value = sharedState != null ? sharedState.getValue() : null;
            if (value == null) {
                return;
            }
            if (this.state.updateLegacyExperienceCloudId(EventUtils.getECID(value))) {
                shareIdentityXDMSharedState(event);
            }
        }
    }

    void handleRequestContent(Event event) {
        if (EventUtils.isAdIdEvent(event)) {
            this.state.updateAdvertisingIdentifier(event, this.sharedStateHandle);
        }
    }

    void handleProfileAttributes(Event event) {
        this.state.updateProfileAttributes(event, this.sharedStateHandle);
    }

    private void shareIdentityXDMSharedState(Event event) {
        this.sharedStateHandle.createXDMSharedState(this.state.buildXDMSharedState(), event);
    }
}
