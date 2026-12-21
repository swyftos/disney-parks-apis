package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.userprofile.UserProfileExtension;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UserProfile {
    private static final long API_TIMEOUT = 5000;
    private static final String CLASS_NAME = "UserProfile";
    public static final Class<? extends Extension> EXTENSION = UserProfileExtension.class;
    private static final String EXTENSION_VERSION = "3.0.1";
    private static final String GET_DATA_ATTRIBUTES = "userprofilegetattributes";
    private static final String LOG_TAG = "UserProfile";
    private static final String REMOVE_DATA_KEYS = "userprofileremovekeys";
    private static final String UPDATE_DATA_KEY = "userprofileupdatekey";

    private UserProfile() {
    }

    public static String extensionVersion() {
        return EXTENSION_VERSION;
    }

    public static void updateUserAttributes(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            Log.debug("UserProfile", "UserProfile", "updateUserAttributes - the given attribute map is null or empty, no event was dispatched", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(UPDATE_DATA_KEY, map);
        MobileCore.dispatchEvent(new Event.Builder("UserProfileUpdate", EventType.USERPROFILE, EventSource.REQUEST_PROFILE).setEventData(map2).build());
    }

    public static void removeUserAttributes(List<String> list) {
        if (list == null || list.isEmpty()) {
            Log.debug("UserProfile", "UserProfile", "removeUserAttributes - the given attribute map is null or empty, no event was dispatched", new Object[0]);
            return;
        }
        Log.trace("UserProfile", "UserProfile", "Removing user attributes", new Object[0]);
        HashMap map = new HashMap();
        map.put(REMOVE_DATA_KEYS, list);
        MobileCore.dispatchEvent(new Event.Builder("RemoveUserProfile", EventType.USERPROFILE, EventSource.REQUEST_RESET).setEventData(map).build());
    }

    public static void getUserAttributes(List<String> list, final AdobeCallback<Map<String, Object>> adobeCallback) {
        if (adobeCallback == null) {
            Log.debug("UserProfile", "UserProfile", "getUserAttributes - the given AdobeCallback is null, no event was dispatched", new Object[0]);
            return;
        }
        if (list == null || list.size() == 0) {
            Log.debug("UserProfile", "UserProfile", "getUserAttributes - the given key map is null or empty, no event was dispatched", new Object[0]);
            adobeCallback.call(new HashMap());
            return;
        }
        Log.trace("UserProfile", "UserProfile", "Getting user attributes", new Object[0]);
        HashMap map = new HashMap();
        map.put(GET_DATA_ATTRIBUTES, list);
        Event eventBuild = new Event.Builder("getUserAttributes", EventType.USERPROFILE, EventSource.REQUEST_PROFILE).setEventData(map).build();
        final AdobeCallbackWithError<Map<String, Object>> adobeCallbackWithError = new AdobeCallbackWithError<Map<String, Object>>() { // from class: com.adobe.marketing.mobile.UserProfile.1
            final AdobeCallbackWithError userCallbackWithError;

            {
                this.userCallbackWithError = this.val$callback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) this.val$callback : null;
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = this.userCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.fail(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Map<String, Object> map2) {
                this.val$callback.call(map2);
            }
        };
        MobileCore.dispatchEventWithResponseCallback(eventBuild, 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.UserProfile.2
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError adobeError) {
                adobeCallbackWithError.fail(adobeError);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Event event) {
                try {
                    adobeCallback.call(DataReader.getTypedMap(Object.class, event.getEventData(), UserProfile.GET_DATA_ATTRIBUTES));
                } catch (DataReaderException unused) {
                    Log.error("UserProfile", "UserProfile", "Failed to retrieve user attributes from given user profile event.", new Object[0]);
                    adobeCallbackWithError.fail(AdobeError.UNEXPECTED_ERROR);
                }
            }
        });
    }
}
