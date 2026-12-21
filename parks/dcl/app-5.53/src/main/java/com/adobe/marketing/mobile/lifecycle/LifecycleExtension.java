package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.Lifecycle;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class LifecycleExtension extends Extension {
    private static final String SELF_LOG_TAG = "LifecycleExtension";
    private final NamedCollection lifecycleDataStore;
    private final LifecycleV1Extension lifecycleV1;
    private final LifecycleV2Extension lifecycleV2;

    protected LifecycleExtension(ExtensionApi extensionApi) {
        this(extensionApi, ServiceProvider.getInstance().getDataStoreService().getNamedCollection(MigrationConstants.V5.Lifecycle.DATASTORE_NAME), ServiceProvider.getInstance().getDeviceInfoService());
    }

    protected LifecycleExtension(ExtensionApi extensionApi, NamedCollection namedCollection, DeviceInforming deviceInforming) {
        this(extensionApi, namedCollection, new LifecycleV1Extension(namedCollection, deviceInforming, extensionApi), new LifecycleV2Extension(namedCollection, deviceInforming, extensionApi));
    }

    protected LifecycleExtension(ExtensionApi extensionApi, NamedCollection namedCollection, LifecycleV1Extension lifecycleV1Extension, LifecycleV2Extension lifecycleV2Extension) {
        super(extensionApi);
        this.lifecycleDataStore = namedCollection;
        this.lifecycleV1 = lifecycleV1Extension;
        this.lifecycleV2 = lifecycleV2Extension;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.lifecycle";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return Lifecycle.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.GENERIC_LIFECYCLE, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleLifecycleRequestEvent(event);
            }
        });
        getApi().registerEventListener(EventType.WILDCARD, EventSource.WILDCARD, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.lifecycle.LifecycleExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.updateLastKnownTimestamp(event);
            }
        });
        this.lifecycleV1.onRegistered();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        if (!event.getType().equalsIgnoreCase(EventType.GENERIC_LIFECYCLE) || !event.getSource().equalsIgnoreCase(EventSource.REQUEST_CONTENT)) {
            return true;
        }
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        return sharedState != null && sharedState.getStatus() == SharedStateStatus.SET;
    }

    void handleLifecycleRequestEvent(Event event) {
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedState == null || sharedState.getStatus() == SharedStateStatus.PENDING) {
            Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Waiting for configuration to process lifecycle request event", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null) {
            Log.trace(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Failed to process lifecycle event '%s for event data'", Log.UNEXPECTED_NULL_VALUE);
            return;
        }
        String strOptString = DataReader.optString(eventData, "action", "");
        if ("start".equals(strOptString)) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Starting lifecycle", new Object[0]);
            startApplicationLifecycle(event, sharedState.getValue());
        } else if ("pause".equals(strOptString)) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Pausing lifecycle", new Object[0]);
            pauseApplicationLifecycle(event);
        } else {
            Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Invalid action for lifecycle request event", new Object[0]);
        }
    }

    void updateLastKnownTimestamp(Event event) {
        this.lifecycleV2.updateLastKnownTimestamp(event);
    }

    private void startApplicationLifecycle(Event event, Map<String, Object> map) {
        boolean zIsInstall = isInstall();
        this.lifecycleV1.start(event, map, zIsInstall);
        this.lifecycleV2.start(event, zIsInstall);
        if (zIsInstall) {
            persistInstallDate(event);
        }
    }

    private void pauseApplicationLifecycle(Event event) {
        this.lifecycleV1.pause(event);
        this.lifecycleV2.pause(event);
    }

    private boolean isInstall() {
        NamedCollection namedCollection = this.lifecycleDataStore;
        return (namedCollection == null || namedCollection.contains(MigrationConstants.V5.Lifecycle.INSTALL_DATE)) ? false : true;
    }

    private void persistInstallDate(Event event) {
        if (this.lifecycleDataStore == null) {
            return;
        }
        this.lifecycleDataStore.setLong(MigrationConstants.V5.Lifecycle.INSTALL_DATE, event.getTimestampInSeconds());
    }
}
