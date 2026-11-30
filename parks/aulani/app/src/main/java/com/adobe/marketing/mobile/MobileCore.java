package com.adobe.marketing.mobile;

import android.app.Activity;
import android.app.Application;
import com.adobe.marketing.mobile.internal.AppResourceStore;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.DataMarshaller;
import com.adobe.marketing.mobile.internal.eventhub.EventHub;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class MobileCore {
    private static final long API_TIMEOUT_MS = 5000;
    private static final String LOG_TAG = "MobileCore";

    private MobileCore() {
    }

    public static void initialize(Application application, InitOptions initOptions, AdobeCallback<?> adobeCallback) {
        if (application == null) {
            Log.error("MobileCore", "MobileCore", "initialize failed - application is null.", new Object[0]);
        } else if (initOptions == null) {
            Log.error("MobileCore", "MobileCore", "initialize failed - initOptions is null.", new Object[0]);
        } else {
            MobileCoreInitializer.INSTANCE.initialize(application, initOptions, adobeCallback);
        }
    }

    public static void initialize(Application application, String str, AdobeCallback<?> adobeCallback) {
        if (str == null) {
            Log.error("MobileCore", "MobileCore", "initialize failed - appId is null.", new Object[0]);
        } else {
            initialize(application, InitOptions.configureWithAppID(str), adobeCallback);
        }
    }

    public static void initialize(Application application, String str) {
        if (str == null) {
            Log.error("MobileCore", "MobileCore", "initialize failed - appId is null.", new Object[0]);
        } else {
            initialize(application, InitOptions.configureWithAppID(str), (AdobeCallback<?>) null);
        }
    }

    public static String extensionVersion() {
        WrapperType wrapperType = EventHub.INSTANCE.getShared().getWrapperType();
        if (wrapperType == WrapperType.NONE) {
            return "3.8.0";
        }
        return "3.8.0-" + wrapperType.getWrapperTag();
    }

    public static void setWrapperType(WrapperType wrapperType) {
        if (wrapperType == null) {
            Log.error("MobileCore", "MobileCore", "setWrapperType failed - wrapperType is null.", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().setWrapperType(wrapperType);
        }
    }

    public static void setApplication(Application application) {
        if (application == null) {
            Log.error("MobileCore", "MobileCore", "setApplication failed - application is null", new Object[0]);
        } else {
            MobileCoreInitializer.INSTANCE.setApplication(application);
        }
    }

    public static Application getApplication() {
        return ServiceProvider.getInstance().getAppContextService().getApplication();
    }

    public static void setLogLevel(LoggingMode loggingMode) {
        if (loggingMode == null) {
            Log.error("MobileCore", "MobileCore", "setLogLevel failed - mode is null", new Object[0]);
        } else {
            Log.setLogLevel(loggingMode);
        }
    }

    public static LoggingMode getLogLevel() {
        return Log.getLogLevel();
    }

    public static void registerExtensions(List<Class<? extends Extension>> list, AdobeCallback<?> adobeCallback) {
        MobileCoreInitializer.INSTANCE.registerExtensions(list, adobeCallback);
    }

    public static void registerEventListener(String str, String str2, AdobeCallback<Event> adobeCallback) {
        if (adobeCallback == null) {
            Log.error("MobileCore", "MobileCore", "Failed to registerEventListener - callback is null", Log.UNEXPECTED_NULL_VALUE);
        } else if (str == null || str2 == null) {
            Log.error("MobileCore", "MobileCore", "Failed to registerEventListener - event type/source is null", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().registerListener(str, str2, adobeCallback);
        }
    }

    public static void dispatchEvent(Event event) {
        if (event == null) {
            Log.error("MobileCore", "MobileCore", "Failed to dispatchEvent - event is null", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().dispatch(event);
        }
    }

    public static void dispatchEventWithResponseCallback(Event event, long j, AdobeCallbackWithError<Event> adobeCallbackWithError) {
        if (adobeCallbackWithError == null) {
            Log.error("MobileCore", "MobileCore", "Failed to dispatchEventWithResponseCallback - callback is null", new Object[0]);
        } else if (event == null) {
            Log.error("MobileCore", "MobileCore", "Failed to dispatchEventWithResponseCallback - event is null", new Object[0]);
            adobeCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
        } else {
            EventHub.INSTANCE.getShared().registerResponseListener(event, j, adobeCallbackWithError);
            EventHub.INSTANCE.getShared().dispatch(event);
        }
    }

    public static void setSmallIconResourceID(int i) {
        AppResourceStore.INSTANCE.setSmallIconResourceID(i);
    }

    public static int getSmallIconResourceID() {
        return AppResourceStore.INSTANCE.getSmallIconResourceID();
    }

    public static void setLargeIconResourceID(int i) {
        AppResourceStore.INSTANCE.setLargeIconResourceID(i);
    }

    public static int getLargeIconResourceID() {
        return AppResourceStore.INSTANCE.getLargeIconResourceID();
    }

    public static void setAdvertisingIdentifier(String str) {
        HashMap map = new HashMap();
        map.put("advertisingidentifier", str);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.SET_ADVERTISING_IDENTIFIER, EventType.GENERIC_IDENTITY, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void setPushIdentifier(String str) {
        HashMap map = new HashMap();
        map.put("pushidentifier", str);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.SET_PUSH_IDENTIFIER, EventType.GENERIC_IDENTITY, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void updateProfileAttributes(ProfileAttributes profileAttributes) {
        if (profileAttributes == null) {
            Log.error("MobileCore", "MobileCore", "Failed to updateProfileAttributes - attributes is null", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        TimeZone timeZone = profileAttributes.getTimeZone();
        if (timeZone != null) {
            map.put(CoreConstants.EventDataKeys.ProfileAttributes.TIMEZONE, timeZone.getID());
        }
        if (map.isEmpty()) {
            Log.debug("MobileCore", "MobileCore", "Failed to updateProfileAttributes - no profile attributes were set", new Object[0]);
        } else {
            dispatchEvent(new Event.Builder(CoreConstants.EventNames.UPDATE_PROFILE_ATTRIBUTES, EventType.PROFILE_ATTRIBUTE, EventSource.REQUEST_CONTENT).setEventData(map).build());
        }
    }

    public static void collectPii(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            Log.error("MobileCore", "MobileCore", "Could not trigger PII, the data is null or empty.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("contextdata", map);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.COLLECT_PII, EventType.GENERIC_PII, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    public static void collectMessageInfo(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            Log.error("MobileCore", "MobileCore", "collectData: Could not dispatch generic data event, data is null or empty.", new Object[0]);
        } else {
            dispatchEvent(new Event.Builder(CoreConstants.EventNames.COLLECT_DATA, EventType.GENERIC_DATA, EventSource.OS).setEventData(map).build());
        }
    }

    static void collectLaunchInfo(Activity activity) {
        Map<String, Object> mapMarshal = DataMarshaller.marshal(activity);
        if (mapMarshal == null || mapMarshal.isEmpty()) {
            Log.debug("MobileCore", "MobileCore", "collectData: Could not dispatch generic data event, data is null or empty.", new Object[0]);
        } else {
            dispatchEvent(new Event.Builder(CoreConstants.EventNames.COLLECT_DATA, EventType.GENERIC_DATA, EventSource.OS).setEventData(mapMarshal).build());
        }
    }

    public static void configureWithAppID(String str) {
        if (str == null) {
            Log.error("MobileCore", "MobileCore", "configureWithAppID failed - appId is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("config.appId", str);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.CONFIGURE_WITH_APP_ID, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void configureWithFileInAssets(String str) {
        if (str == null) {
            Log.error("MobileCore", "MobileCore", "configureWithFileInAssets failed - fileName is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("config.assetFile", str);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.CONFIGURE_WITH_FILE_PATH, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void configureWithFileInPath(String str) {
        if (str == null) {
            Log.error("MobileCore", "MobileCore", "configureWithFileInPath failed - filePath is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("config.filePath", str);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.CONFIGURE_WITH_FILE_PATH, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void updateConfiguration(Map<String, Object> map) {
        if (map == null) {
            Log.error("MobileCore", "MobileCore", "updateConfiguration failed - configMap is null.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("config.update", map);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.CONFIGURATION_UPDATE, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    public static void clearUpdatedConfiguration() {
        HashMap map = new HashMap();
        map.put("config.clearUpdates", true);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.CLEAR_UPDATED_CONFIGURATION, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void setPrivacyStatus(MobilePrivacyStatus mobilePrivacyStatus) {
        if (mobilePrivacyStatus == null) {
            Log.error("MobileCore", "MobileCore", "setPrivacyStatus failed - privacyStatus is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("global.privacy", mobilePrivacyStatus.getValue());
        updateConfiguration(map);
    }

    public static void getPrivacyStatus(final AdobeCallback<MobilePrivacyStatus> adobeCallback) {
        if (adobeCallback == null) {
            Log.error("MobileCore", "MobileCore", "Failed to retrieve the privacy status - callback is null", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("config.getData", true);
        dispatchEventWithResponseCallback(new Event.Builder(CoreConstants.EventNames.PRIVACY_STATUS_REQUEST, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(map).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.MobileCore.1
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallback adobeCallback2 = adobeCallback;
                if (adobeCallback2 instanceof AdobeCallbackWithError) {
                    ((AdobeCallbackWithError) adobeCallback2).fail(AdobeError.CALLBACK_TIMEOUT);
                } else {
                    adobeCallback2.call(null);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                adobeCallback.call(MobilePrivacyStatus.fromString(DataReader.optString(event.getEventData(), "global.privacy", null)));
            }
        });
    }

    public static void getSdkIdentities(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            Log.error("MobileCore", "MobileCore", "Failed to get SDK identities - callback is null", new Object[0]);
        } else {
            dispatchEventWithResponseCallback(new Event.Builder(CoreConstants.EventNames.GET_SDK_IDENTITIES, EventType.CONFIGURATION, EventSource.REQUEST_IDENTITY).build(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.MobileCore.2
                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError adobeError) {
                    AdobeCallback adobeCallback2 = adobeCallback;
                    if (adobeCallback2 instanceof AdobeCallbackWithError) {
                        ((AdobeCallbackWithError) adobeCallback2).fail(AdobeError.CALLBACK_TIMEOUT);
                    } else {
                        adobeCallback2.call("{}");
                    }
                }

                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Event event) {
                    adobeCallback.call(DataReader.optString(event.getEventData(), "config.allIdentifiers", "{}"));
                }
            });
        }
    }

    public static void resetIdentities() {
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.RESET_IDENTITIES_REQUEST, EventType.GENERIC_IDENTITY, EventSource.REQUEST_RESET).build());
    }

    public static void lifecycleStart(Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("action", "start");
        map2.put(CoreConstants.EventDataKeys.Lifecycle.ADDITIONAL_CONTEXT_DATA, map);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.LIFECYCLE_RESUME, EventType.GENERIC_LIFECYCLE, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    public static void lifecyclePause() {
        HashMap map = new HashMap();
        map.put("action", "pause");
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.LIFECYCLE_PAUSE, EventType.GENERIC_LIFECYCLE, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public static void trackAction(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (str == null) {
            str = "";
        }
        map2.put("action", str);
        if (map == null) {
            map = new HashMap<>();
        }
        map2.put("contextdata", map);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.ANALYTICS_TRACK, EventType.GENERIC_TRACK, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    public static void trackState(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (str == null) {
            str = "";
        }
        map2.put("state", str);
        if (map == null) {
            map = new HashMap<>();
        }
        map2.put("contextdata", map);
        dispatchEvent(new Event.Builder(CoreConstants.EventNames.ANALYTICS_TRACK, EventType.GENERIC_TRACK, EventSource.REQUEST_CONTENT).setEventData(map2).build());
    }

    static void resetSDK() {
        EventHub.INSTANCE.getShared().shutdown();
        EventHub.INSTANCE.setShared(new EventHub());
        MobileCoreInitializer.INSTANCE.reset();
    }
}
