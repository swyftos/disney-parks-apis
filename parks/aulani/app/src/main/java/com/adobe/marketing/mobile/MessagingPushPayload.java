package com.adobe.marketing.mobile;

import android.content.Intent;
import android.os.Bundle;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import com.google.firebase.messaging.RemoteMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MessagingPushPayload {
    private static final int ACTION_BUTTON_CAPACITY = 3;
    static final String SELF_TAG = "MessagingPushPayload";
    private ActionType actionType;
    private String actionUri;
    private int badgeCount;
    private String body;
    private String channelId;
    private Map<String, String> data;
    private String icon;
    private String imageUrl;
    private String inappMessageId;
    private String messageId;
    private String sound;
    private String title;
    static final Map<String, Integer> notificationImportanceMap = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.1
        {
            put("PRIORITY_MIN", 1);
            put("PRIORITY_LOW", 2);
            put("PRIORITY_DEFAULT", 3);
            put("PRIORITY_HIGH", 4);
            put("PRIORITY_MAX", 5);
        }
    };
    static final Map<String, Integer> notificationVisibilityMap = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.2
        {
            put("PRIVATE", 0);
            put("PUBLIC", 1);
            put("SECRET", -1);
        }
    };
    static final Map<String, Integer> notificationPriorityMap = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.3
        {
            put("PRIORITY_MIN", -2);
            put("PRIORITY_LOW", -1);
            put("PRIORITY_DEFAULT", 0);
            put("PRIORITY_HIGH", 1);
            put("PRIORITY_MAX", 2);
        }
    };
    private int notificationPriority = 0;
    private int notificationImportance = 3;
    private int notificationVisibility = 0;
    private List<ActionButton> actionButtons = new ArrayList(3);

    public enum ActionType {
        DEEPLINK,
        WEBURL,
        DISMISS,
        OPENAPP,
        NONE
    }

    static final class NotificationPriorities {
        static final String PRIORITY_DEFAULT = "PRIORITY_DEFAULT";
        static final String PRIORITY_HIGH = "PRIORITY_HIGH";
        static final String PRIORITY_LOW = "PRIORITY_LOW";
        static final String PRIORITY_MAX = "PRIORITY_MAX";
        static final String PRIORITY_MIN = "PRIORITY_MIN";

        NotificationPriorities() {
        }
    }

    static final class NotificationVisibility {
        static final String PRIVATE = "PRIVATE";
        static final String PUBLIC = "PUBLIC";
        static final String SECRET = "SECRET";

        NotificationVisibility() {
        }
    }

    static final class ActionButtonType {
        static final String DEEPLINK = "DEEPLINK";
        static final String OPENAPP = "OPENAPP";
        static final String WEBURL = "WEBURL";

        ActionButtonType() {
        }
    }

    static final class ActionButtons {
        static final String LABEL = "label";
        static final String TYPE = "type";
        static final String URI = "uri";

        ActionButtons() {
        }
    }

    public MessagingPushPayload(RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, remote message is null", new Object[0]);
            return;
        }
        if (remoteMessage.getData().isEmpty()) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, remote message data payload is null", new Object[0]);
            return;
        }
        String messageId = remoteMessage.getMessageId();
        if (StringUtils.isNullOrEmpty(messageId)) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, message id is null or empty", new Object[0]);
        } else {
            this.messageId = messageId;
            init(remoteMessage.getData());
        }
    }

    public MessagingPushPayload(Map<String, String> map) {
        init(map);
    }

    public MessagingPushPayload(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create MessagingPushPayload, intent has no extras", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        for (String str : extras.keySet()) {
            try {
                Object obj = extras.get(str);
                if (obj instanceof String) {
                    map.put(str, (String) obj);
                }
            } catch (Exception unused) {
            }
        }
        init(map);
        String str2 = map.get(MessagingConstants.Push.TrackingKeys.MESSAGE_ID);
        str2 = StringUtils.isNullOrEmpty(str2) ? map.get(MessagingConstants.Push.TrackingKeys.GOOGLE_MESSAGE_ID) : str2;
        if (StringUtils.isNullOrEmpty(str2)) {
            return;
        }
        this.messageId = str2;
    }

    public String getTitle() {
        return this.title;
    }

    public String getBody() {
        return this.body;
    }

    public String getSound() {
        return this.sound;
    }

    public int getBadgeCount() {
        return this.badgeCount;
    }

    public int getNotificationPriority() {
        return this.notificationPriority;
    }

    public int getNotificationVisibility() {
        return this.notificationVisibility;
    }

    public int getNotificationImportance() {
        return this.notificationImportance;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public ActionType getActionType() {
        return this.actionType;
    }

    public String getActionUri() {
        return this.actionUri;
    }

    public List<ActionButton> getActionButtons() {
        return this.actionButtons;
    }

    public Map<String, String> getData() {
        return this.data;
    }

    private void init(Map<String, String> map) {
        this.data = map;
        if (map == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Payload extraction failed because data provided is null", new Object[0]);
            return;
        }
        this.title = map.get("adb_title");
        this.body = map.get("adb_body");
        this.sound = map.get("adb_sound");
        this.channelId = map.get("adb_channel_id");
        this.icon = map.get("adb_icon");
        this.actionUri = map.get("adb_uri");
        this.imageUrl = map.get("adb_image");
        this.inappMessageId = map.get(MessagingConstants.Push.PayloadKeys.INAPP_MESSAGE_ID);
        try {
            String str = map.get("adb_n_count");
            if (str != null) {
                this.badgeCount = Integer.parseInt(str);
            }
        } catch (NumberFormatException e) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting notification badge count to int - %s", e.getLocalizedMessage());
        }
        this.notificationImportance = getNotificationImportanceFromString(map.get("adb_n_priority"));
        this.notificationVisibility = getNotificationVisibilityFromString(map.get("adb_n_visibility"));
        this.actionType = getActionTypeFromString(map.get("adb_a_type"));
        this.actionButtons = getActionButtonsFromString(map.get("adb_act"));
    }

    public void putDataInExtras(Intent intent) {
        Map<String, String> map = this.data;
        if (map == null || intent == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!StringUtils.isNullOrEmpty(entry.getValue())) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
    }

    private int getNotificationPriorityFromString(String str) {
        Integer num;
        if (str == null || (num = notificationPriorityMap.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    private int getNotificationImportanceFromString(String str) {
        Integer num;
        if (StringUtils.isNullOrEmpty(str) || (num = notificationImportanceMap.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    private int getNotificationVisibilityFromString(String str) {
        Integer num;
        if (StringUtils.isNullOrEmpty(str) || (num = notificationVisibilityMap.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ActionType getActionTypeFromString(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return ActionType.NONE;
        }
        str.hashCode();
        switch (str) {
            case "WEBURL":
                return ActionType.WEBURL;
            case "OPENAPP":
                return ActionType.OPENAPP;
            case "DEEPLINK":
                return ActionType.DEEPLINK;
            default:
                return ActionType.NONE;
        }
    }

    private List<ActionButton> getActionButtonsFromString(String str) {
        if (str == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting actionButtons json string to json object, Error : actionButtons is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                ActionButton actionButton = getActionButton(jSONArray.getJSONObject(i));
                if (actionButton != null) {
                    arrayList.add(actionButton);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting actionButtons json string to json object, Error : %s", e.getLocalizedMessage());
            return null;
        }
    }

    private ActionButton getActionButton(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("label");
            if (string.isEmpty()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Label is empty", new Object[0]);
                return null;
            }
            String string2 = jSONObject.getString("type");
            String strOptString = (string2.equals("WEBURL") || string2.equals("DEEPLINK")) ? jSONObject.optString("uri") : null;
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Creating an ActionButton with label (%s), uri (%s), and type (%s)", string, strOptString, string2);
            return new ActionButton(string, strOptString, string2);
        } catch (JSONException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Exception in converting actionButtons json string to json object, Error : %s", e.getLocalizedMessage());
            return null;
        }
    }

    public class ActionButton {
        private final String label;
        private final String link;
        private final ActionType type;

        public ActionButton(String str, String str2, String str3) {
            this.label = str;
            this.link = str2;
            this.type = MessagingPushPayload.this.getActionTypeFromString(str3);
        }

        public String getLabel() {
            return this.label;
        }

        public String getLink() {
            return this.link;
        }

        public ActionType getType() {
            return this.type;
        }
    }

    boolean isSilentPushMessage() {
        return this.data != null && this.title == null && this.body == null;
    }
}
