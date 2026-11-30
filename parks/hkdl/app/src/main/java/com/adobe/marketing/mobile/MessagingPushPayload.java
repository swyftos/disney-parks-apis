package com.adobe.marketing.mobile;

import com.google.firebase.messaging.RemoteMessage;
import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class MessagingPushPayload {
    static final Map<String, Integer> q = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.1
        {
            put("PRIORITY_MIN", 1);
            put("PRIORITY_LOW", 2);
            put("PRIORITY_DEFAULT", 3);
            put("PRIORITY_HIGH", 4);
            put("PRIORITY_MAX", 5);
        }
    };
    static final Map<String, Integer> r = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.2
        {
            put("PRIVATE", 0);
            put("PUBLIC", 1);
            put("SECRET", -1);
        }
    };
    static final Map<String, Integer> s = new HashMap<String, Integer>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.3
        {
            put("PRIORITY_MIN", -2);
            put("PRIORITY_LOW", -1);
            put("PRIORITY_DEFAULT", 0);
            put("PRIORITY_HIGH", 1);
            put("PRIORITY_MAX", 2);
        }
    };
    private static final List<String> t = new ArrayList<String>() { // from class: com.adobe.marketing.mobile.MessagingPushPayload.4
        {
            add("adb_title");
            add("adb_body");
            add("adb_sound");
            add("adb_n_count");
            add("adb_n_visibility");
            add("adb_n_priority");
            add("adb_channel_id");
            add("adb_icon");
            add("adb_image");
            add("adb_a_type");
            add("adb_uri");
            add("adb_act");
            add("adb_iam_id");
        }
    };
    private String a;
    private String b;
    private String c;
    private int d;
    private String h;
    private String i;
    private String j;
    private ActionType k;
    private String l;
    private Map<String, String> n;
    private String o;
    private String p;
    private int e = 0;
    private int f = 3;
    private int g = 0;
    private List<ActionButton> m = new ArrayList(3);

    public class ActionButton {
        private final String a;
        private final String b;
        private final ActionType c;

        public ActionButton(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = MessagingPushPayload.this.d(str3);
        }
    }

    static final class ActionButtonType {
        ActionButtonType() {
        }
    }

    static final class ActionButtons {
        ActionButtons() {
        }
    }

    public enum ActionType {
        DEEPLINK,
        WEBURL,
        DISMISS,
        OPENAPP,
        NONE
    }

    static final class NotificationPriorities {
        NotificationPriorities() {
        }
    }

    static final class NotificationVisibility {
        NotificationVisibility() {
        }
    }

    public MessagingPushPayload(RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            t.b("Messaging", "MessagingPushPayload", "Failed to create MessagingPushPayload, remote message is null", new Object[0]);
            return;
        }
        if (remoteMessage.getData().isEmpty()) {
            t.b("Messaging", "MessagingPushPayload", "Failed to create MessagingPushPayload, remote message data payload is null", new Object[0]);
            return;
        }
        String messageId = remoteMessage.getMessageId();
        if (m.a(messageId)) {
            t.b("Messaging", "MessagingPushPayload", "Failed to create MessagingPushPayload, message id is null or empty", new Object[0]);
        } else {
            this.o = messageId;
            j(remoteMessage.getData());
        }
    }

    private ActionButton b(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("label");
            if (string.isEmpty()) {
                t.a("Messaging", "MessagingPushPayload", "Label is empty", new Object[0]);
                return null;
            }
            String string2 = jSONObject.getString("type");
            String strOptString = (string2.equals("WEBURL") || string2.equals("DEEPLINK")) ? jSONObject.optString("uri") : null;
            t.e("Messaging", "MessagingPushPayload", "Creating an ActionButton with label (%s), uri (%s), and type (%s)", string, strOptString, string2);
            return new ActionButton(string, strOptString, string2);
        } catch (JSONException e) {
            t.f("Messaging", "MessagingPushPayload", "Exception in converting actionButtons json string to json object, Error : %s", e.getLocalizedMessage());
            return null;
        }
    }

    private List<ActionButton> c(String str) {
        if (str == null) {
            t.a("Messaging", "MessagingPushPayload", "Exception in converting actionButtons json string to json object, Error : actionButtons is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                ActionButton actionButtonB = b(jSONArray.getJSONObject(i));
                if (actionButtonB != null) {
                    arrayList.add(actionButtonB);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            t.f("Messaging", "MessagingPushPayload", "Exception in converting actionButtons json string to json object, Error : %s", e.getLocalizedMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ActionType d(String str) {
        if (m.a(str)) {
            return ActionType.NONE;
        }
        str.getClass();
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

    private int g(String str) {
        Integer num;
        if (m.a(str) || (num = q.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    private int h(String str) {
        Integer num;
        if (m.a(str) || (num = r.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    private void j(Map<String, String> map) {
        this.n = map;
        if (map == null) {
            t.a("Messaging", "MessagingPushPayload", "Payload extraction failed because data provided is null", new Object[0]);
            return;
        }
        this.a = map.get("adb_title");
        this.b = map.get("adb_body");
        this.c = map.get("adb_sound");
        this.h = map.get("adb_channel_id");
        this.i = map.get("adb_icon");
        this.l = map.get("adb_uri");
        this.j = map.get("adb_image");
        this.p = map.get("adb_iam_id");
        try {
            String str = map.get("adb_n_count");
            if (str != null) {
                this.d = Integer.parseInt(str);
            }
        } catch (NumberFormatException e) {
            t.a("Messaging", "MessagingPushPayload", "Exception in converting notification badge count to int - %s", e.getLocalizedMessage());
        }
        this.f = g(map.get("adb_n_priority"));
        this.g = h(map.get("adb_n_visibility"));
        this.k = d(map.get("adb_a_type"));
        this.m = c(map.get("adb_act"));
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.j;
    }

    public String i() {
        return this.a;
    }

    public MessagingPushPayload(Map<String, String> map) {
        j(map);
    }
}
