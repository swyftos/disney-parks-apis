package com.adobe.marketing.mobile.userprofile;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.UserProfile;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class UserProfileExtension extends Extension {
    static final String CLASS_NAME = "UserProfileExtension";
    private ProfileData profileData;

    protected UserProfileExtension(ExtensionApi extensionApi) {
        super(extensionApi);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        return UserProfile.extensionVersion();
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.userProfile";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "UserProfile";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.USERPROFILE, EventSource.REQUEST_PROFILE, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.userprofile.UserProfileExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleProfileRequestEvent(event);
            }
        });
        getApi().registerEventListener(EventType.USERPROFILE, EventSource.REQUEST_RESET, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.userprofile.UserProfileExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleProfileResetEvent(event);
            }
        });
        getApi().registerEventListener(EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.userprofile.UserProfileExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRulesEvent(event);
            }
        });
        if (!loadProfileDataIfNeeded() || this.profileData.getMap().isEmpty()) {
            return;
        }
        updateSharedStateAndDispatchEvent(null);
    }

    void handleProfileRequestEvent(Event event) {
        if (this.profileData == null) {
            Log.debug("UserProfile", CLASS_NAME, "Unable to work with Persisted profile data.", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("UserProfile", CLASS_NAME, "Unexpected Null/empty Value (Event data). Ignoring event", new Object[0]);
            return;
        }
        if (eventData.containsKey("userprofileupdatekey")) {
            handleProfileUpdateEvent(event);
        } else if (eventData.containsKey("userprofilegetattributes")) {
            handleProfileGetAttributesEvent(event);
        } else {
            Log.debug("UserProfile", CLASS_NAME, "No update/get request key in eventData. Ignoring event", new Object[0]);
        }
    }

    void handleProfileResetEvent(Event event) {
        if (this.profileData == null) {
            Log.debug("UserProfile", CLASS_NAME, "Unable to work with Persisted profile data.", new Object[0]);
            return;
        }
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || eventData.isEmpty()) {
            Log.debug("UserProfile", CLASS_NAME, "Unexpected Null Value (event data), discarding the user profile request reset event.", new Object[0]);
        } else if (!eventData.containsKey("userprofileremovekeys")) {
            Log.debug("UserProfile", CLASS_NAME, "No remove request key in eventData. Ignoring event", new Object[0]);
        } else {
            handleProfileDeleteEvent(event);
        }
    }

    void handleProfileUpdateEvent(Event event) {
        try {
            Map<String, Object> typedMap = DataReader.getTypedMap(Object.class, event.getEventData(), "userprofileupdatekey");
            if (typedMap.size() > 0) {
                updateProfilesAndDispatchSharedState(typedMap, event);
            }
        } catch (Exception unused) {
            Log.error("UserProfile", CLASS_NAME, "Could not extract the profile update request data from the Event.", new Object[0]);
        }
    }

    void handleProfileGetAttributesEvent(Event event) {
        HashMap map = new HashMap();
        try {
            List<String> typedList = DataReader.getTypedList(String.class, event.getEventData(), "userprofilegetattributes");
            if (typedList == null || typedList.size() <= 0) {
                return;
            }
            for (String str : typedList) {
                Object obj = this.profileData.get(str);
                if (obj != null) {
                    map.put(str, obj);
                }
            }
            HashMap map2 = new HashMap();
            map2.put("userprofilegetattributes", map);
            getApi().dispatch(new Event.Builder("UserProfile Response Event", EventType.USERPROFILE, EventSource.RESPONSE_PROFILE).setEventData(map2).inResponseToEvent(event).build());
        } catch (Exception e) {
            Log.error("UserProfile", CLASS_NAME, "Could not find specific data from persisted profile data - (%s)", e);
        }
    }

    void handleProfileDeleteEvent(Event event) {
        try {
            List<String> typedList = DataReader.getTypedList(String.class, event.getEventData(), "userprofileremovekeys");
            if (typedList.size() > 0) {
                deleteProfileAndDispatchSharedState(typedList, event);
            }
        } catch (Exception e) {
            Log.error("UserProfile", CLASS_NAME, "Could not extract the profile request data from the Event - (%s)", e);
        }
    }

    void handleRulesEvent(Event event) {
        if (this.profileData == null) {
            Log.debug("UserProfile", CLASS_NAME, "Unable to work with Persisted profile data.", new Object[0]);
            return;
        }
        try {
            Map typedMap = DataReader.getTypedMap(Object.class, event.getEventData(), "triggeredconsequence");
            if (typedMap != null && !typedMap.isEmpty() && "csp".equals(DataReader.getString(typedMap, "type"))) {
                String string = DataReader.getString(typedMap, "id");
                Map<String, Object> typedMap2 = DataReader.getTypedMap(Object.class, typedMap, "detail");
                if (typedMap2 != null && !typedMap2.isEmpty()) {
                    Log.debug("UserProfile", CLASS_NAME, "Processing UserProfileExtension Consequence with id (%s)", string);
                    String string2 = DataReader.getString(typedMap2, "operation");
                    if ("write".equals(string2)) {
                        handleWriteConsequence(typedMap2, event);
                        return;
                    } else if ("delete".equals(string2)) {
                        handleDeleteConsequence(typedMap2, event);
                        return;
                    } else {
                        Log.debug("UserProfile", CLASS_NAME, "Invalid UserProfileExtension consequence operation", new Object[0]);
                        return;
                    }
                }
                Log.debug("UserProfile", CLASS_NAME, "Unable to process UserProfileExtension Consequence. Invalid detail provided for consequence id (%s)", string);
            }
        } catch (Exception e) {
            Log.error("UserProfile", CLASS_NAME, "Could not extract the consequence information from the rules response event - (%s)", e);
        }
    }

    private void handleWriteConsequence(Map<String, Object> map, Event event) {
        try {
            String string = DataReader.getString(map, "key");
            Object obj = map.get("value");
            if (StringUtils.isNullOrEmpty(string)) {
                Log.debug("UserProfile", CLASS_NAME, "Invalid write key from the user profile consequence", new Object[0]);
                return;
            }
            Object objReplaceValueForIAMKey = obj == null ? null : replaceValueForIAMKey(string, obj);
            HashMap map2 = new HashMap();
            map2.put(string, objReplaceValueForIAMKey);
            updateProfilesAndDispatchSharedState(map2, event);
        } catch (Exception unused) {
            Log.error("UserProfile", CLASS_NAME, "Could not extract the profile update request data from the rule consequence details.", new Object[0]);
        }
    }

    private void handleDeleteConsequence(Map<String, Object> map, Event event) {
        try {
            String string = DataReader.getString(map, "key");
            if (StringUtils.isNullOrEmpty(string)) {
                Log.debug("UserProfile", CLASS_NAME, "Invalid delete key from the user profile consequence", new Object[0]);
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(string);
            deleteProfileAndDispatchSharedState(arrayList, event);
        } catch (Exception unused) {
            Log.error("UserProfile", CLASS_NAME, "Could not extract the profile update request data from the rule consequence details.", new Object[0]);
        }
    }

    private void updateProfilesAndDispatchSharedState(Map<String, Object> map, Event event) {
        this.profileData.updateOrDelete(map);
        if (this.profileData.persist()) {
            updateSharedStateAndDispatchEvent(event);
        }
    }

    private void deleteProfileAndDispatchSharedState(List<String> list, Event event) {
        this.profileData.delete(list);
        if (this.profileData.persist()) {
            updateSharedStateAndDispatchEvent(event);
        }
    }

    private Object replaceValueForIAMKey(String str, Object obj) {
        if (!str.equals("a.triggered") && !str.equals("a.clicked") && !str.equals("a.viewed")) {
            return obj;
        }
        Map<String, Object> map = this.profileData.getMap(str);
        if (map == null) {
            map = new HashMap<>();
        }
        String strValueOf = String.valueOf(obj);
        map.put(strValueOf, Integer.valueOf(DataReader.optInt(map, strValueOf, 0) + 1));
        return map;
    }

    private void updateSharedStateAndDispatchEvent(Event event) {
        HashMap map = new HashMap();
        ProfileData profileData = this.profileData;
        if (profileData != null) {
            map.put("userprofiledata", profileData.getMap());
        }
        getApi().createSharedState(map, event);
        getApi().dispatch(new Event.Builder("UserProfile Response Event", EventType.USERPROFILE, EventSource.RESPONSE_PROFILE).setEventData(map).build());
    }

    private boolean loadProfileDataIfNeeded() {
        if (this.profileData != null) {
            return true;
        }
        try {
            ProfileData profileData = new ProfileData();
            this.profileData = profileData;
            return profileData.loadPersistenceData();
        } catch (MissingPlatformServicesException e) {
            Log.debug("UserProfile", CLASS_NAME, "Unable to work with Persisted profile data - (%s)", e);
            return false;
        }
    }
}
