package com.adobe.marketing.mobile.media.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Media;
import com.adobe.marketing.mobile.MediaConstants;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MediaExtension extends Extension {
    private static final String LOG_TAG = "MediaExtension";
    MediaOfflineService mediaOfflineService;
    MediaRealTimeService mediaRealTimeService;
    MediaState mediaState;
    final Map<String, MediaTrackerInterface> trackers;

    MediaExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        this.trackers = new HashMap();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.media";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "Media";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Media.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        this.mediaState = new MediaState();
        MediaSessionCreatedDispatcher mediaSessionCreatedDispatcher = new MediaSessionCreatedDispatcher(getApi());
        this.mediaOfflineService = new MediaOfflineService(this.mediaState, mediaSessionCreatedDispatcher);
        this.mediaRealTimeService = new MediaRealTimeService(this.mediaState, mediaSessionCreatedDispatcher);
        getApi().registerEventListener(EventType.HUB, EventSource.SHARED_STATE, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.media.internal.MediaExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleSharedStateUpdate(event);
            }
        });
        getApi().registerEventListener(EventType.GENERIC_IDENTITY, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.media.internal.MediaExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleResetIdentities(event);
            }
        });
        getApi().registerEventListener(EventType.MEDIA, "com.adobe.eventsource.media.requesttracker", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.media.internal.MediaExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleMediaTrackerRequestEvent(event);
            }
        });
        getApi().registerEventListener(EventType.MEDIA, "com.adobe.eventsource.media.trackmedia", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.media.internal.MediaExtension$$ExternalSyntheticLambda3
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleMediaTrackEvent(event);
            }
        });
        notifySharedStateUpdate("com.adobe.module.configuration", null);
        notifySharedStateUpdate("com.adobe.module.identity", null);
        notifySharedStateUpdate("com.adobe.module.analytics", null);
        notifySharedStateUpdate("com.adobe.assurance", null);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onUnregistered() {
        this.mediaOfflineService.destroy();
        this.mediaOfflineService = null;
        this.mediaRealTimeService.destroy();
        this.mediaRealTimeService = null;
    }

    void handleSharedStateUpdate(Event event) {
        if (event.getEventData() == null) {
            Log.debug("Media", LOG_TAG, "handleSharedStateUpdate - Failed to process shared state event (data was null).", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(event.getEventData(), "stateowner", (String) null);
        if (strOptString == null) {
            Log.debug("Media", LOG_TAG, "handleSharedStateUpdate - State owner null, cannot handle shared state update", new Object[0]);
            return;
        }
        if (strOptString.equals("com.adobe.module.configuration") || strOptString.equals("com.adobe.module.identity") || strOptString.equals("com.adobe.module.analytics") || strOptString.equals("com.adobe.assurance")) {
            Log.debug("Media", LOG_TAG, "handleSharedStateUpdate - Processing shared state update event from %s", strOptString);
            notifySharedStateUpdate(strOptString, event);
        }
    }

    void handleMediaTrackerRequestEvent(Event event) {
        if (event.getEventData() == null) {
            Log.debug("Media", LOG_TAG, "handleMediaTrackerRequestEvent - Failed to process tracker request event (data was null).", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(event.getEventData(), "trackerid", (String) null);
        if (strOptString == null) {
            Log.debug("Media", LOG_TAG, "handleMediaTrackerRequestEvent - Tracker id missing in event data", new Object[0]);
        } else {
            createTracker(strOptString, event);
        }
    }

    void handleMediaTrackEvent(Event event) {
        if (event.getEventData() == null) {
            Log.debug("Media", LOG_TAG, "handleMediaTrackEvent - Failed to process media track event (data was null)", new Object[0]);
            return;
        }
        String strOptString = DataReader.optString(event.getEventData(), "trackerid", (String) null);
        if (strOptString == null) {
            Log.debug("Media", LOG_TAG, "handleMediaTrackEvent - Tracker id missing in event data", new Object[0]);
        } else {
            trackMedia(strOptString, event);
        }
    }

    void handleResetIdentities(Event event) {
        if (event == null) {
            Log.debug("Media", LOG_TAG, "handleResetIdentities - Ignoring null event", new Object[0]);
        } else {
            this.mediaOfflineService.reset();
            this.mediaRealTimeService.reset();
        }
    }

    void notifySharedStateUpdate(String str, Event event) {
        SharedStateResult sharedState = getApi().getSharedState(str, event, false, SharedStateResolution.ANY);
        if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
            return;
        }
        this.mediaState.notifyMobileStateChanges(str, sharedState.getValue());
        this.mediaOfflineService.notifyMobileStateChanges();
        this.mediaRealTimeService.notifyMobileStateChanges();
    }

    void createTracker(String str, Event event) {
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "event.param", (Map) null);
        this.trackers.put(str, new MediaCollectionTracker(mapOptTypedMap != null ? DataReader.optBoolean(mapOptTypedMap, MediaConstants.Config.DOWNLOADED_CONTENT, false) : false ? this.mediaOfflineService : this.mediaRealTimeService, mapOptTypedMap));
    }

    boolean trackMedia(String str, Event event) {
        if (!this.trackers.containsKey(str)) {
            Log.debug("Media", LOG_TAG, "trackMedia - Tracker missing in store for id %s", str);
            return false;
        }
        this.trackers.get(str).track(event);
        return true;
    }
}
