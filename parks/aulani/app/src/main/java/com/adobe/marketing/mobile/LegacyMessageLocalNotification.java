package com.adobe.marketing.mobile;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class LegacyMessageLocalNotification extends LegacyMessage {
    private static final String JSON_CONFIG_CONTENT = "content";
    private static final String JSON_CONFIG_WAIT = "wait";
    protected String content;
    protected String deeplink;
    protected Integer localNotificationDelay;
    protected String userInfo;

    LegacyMessageLocalNotification() {
    }

    @Override // com.adobe.marketing.mobile.LegacyMessage
    protected boolean initWithPayloadObject(JSONObject jSONObject) {
        String string;
        if (jSONObject == null || jSONObject.length() <= 0 || !super.initWithPayloadObject(jSONObject)) {
            return false;
        }
        LegacyStaticMethods.logDebugFormat("Messages -  Building Local Notification message.", new Object[0]);
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AssuranceConstants.AssuranceEventKeys.PAYLOAD);
            if (jSONObject2.length() <= 0) {
                LegacyStaticMethods.logDebugFormat("Messages - Unable to create local notification message \"%s\", payload is empty", this.messageId);
                return false;
            }
            try {
                String string2 = jSONObject2.getString("content");
                this.content = string2;
                if (string2.length() <= 0) {
                    LegacyStaticMethods.logDebugFormat("Messages - Unable to create local notification message \"%s\", content is empty", this.messageId);
                    return false;
                }
                try {
                    this.localNotificationDelay = Integer.valueOf(jSONObject2.getInt(JSON_CONFIG_WAIT));
                    try {
                        this.deeplink = jSONObject2.getString("adb_deeplink");
                    } catch (JSONException unused) {
                        LegacyStaticMethods.logDebugFormat("Messages - Tried to read deeplink for local notification message but found none.  This is not a required field", new Object[0]);
                    }
                    try {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("userData");
                        if (jSONObject3 instanceof JSONObject) {
                            string = JSONObjectInstrumentation.toString(jSONObject3);
                        } else {
                            string = jSONObject3.toString();
                        }
                        this.userInfo = string;
                    } catch (NullPointerException unused2) {
                        LegacyStaticMethods.logDebugFormat("Messages - Tried to read userData for local notification message but found none.  This is not a required field", new Object[0]);
                    } catch (JSONException unused3) {
                        LegacyStaticMethods.logDebugFormat("Messages - Tried to read userData for local notification message but found none.  This is not a required field", new Object[0]);
                    }
                    LegacyStaticMethods.logDebugFormat("Message created with: \n MessageID: \"%s\" \n Content: \"%s\" \n Delay: \"%d\" \n Deeplink: \"%s\" \n User Data: \"%s\"", this.messageId, this.content, this.localNotificationDelay, this.deeplink, this.userInfo);
                    return true;
                } catch (JSONException unused4) {
                    LegacyStaticMethods.logDebugFormat("Messages - Unable to create local notification message \"%s\", localNotificationDelay is required", this.messageId);
                    return false;
                }
            } catch (JSONException unused5) {
                LegacyStaticMethods.logDebugFormat("Messages - Unable to create local notification message \"%s\", content is required", this.messageId);
                return false;
            }
        } catch (JSONException unused6) {
            LegacyStaticMethods.logDebugFormat("Messages - Unable to create local notification message \"%s\", payload is required", this.messageId);
            return false;
        }
    }

    @Override // com.adobe.marketing.mobile.LegacyMessage
    protected void show() {
        super.show();
        messageTriggered();
        try {
            Activity currentActivity = LegacyStaticMethods.getCurrentActivity();
            int iNextInt = new SecureRandom().nextInt();
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, this.localNotificationDelay.intValue());
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setClass(currentActivity, MessageNotificationHandler.class);
            intent.putExtra("adbMessageCode", LegacyMessages.MESSAGE_LOCAL_IDENTIFIER);
            intent.putExtra("NOTIFICATION_IDENTIFIER", this.messageId);
            intent.putExtra("requestCode", iNextInt);
            intent.putExtra("userData", this.userInfo);
            intent.putExtra("adb_deeplink", this.deeplink);
            intent.putExtra("alarm_message", this.content);
            try {
                Field field = PendingIntent.class.getField("FLAG_IMMUTABLE");
                field.setAccessible(true);
                ((AlarmManager) LegacyStaticMethods.getSharedContext().getSystemService("alarm")).set(0, calendar.getTimeInMillis(), PendingIntent.getBroadcast(LegacyStaticMethods.getSharedContext(), iNextInt, intent, ((Integer) field.get(null)).intValue() | 134217728));
            } catch (LegacyStaticMethods.NullContextException e) {
                LegacyStaticMethods.logErrorFormat("Messaging - Error scheduling local notification (%s)", e.getMessage());
            } catch (IllegalAccessException e2) {
                LegacyStaticMethods.logErrorFormat("Messaging - Error accessing FLAG_IMMUTABLE field (%s)", e2, e2.getMessage());
            } catch (NoSuchFieldException e3) {
                LegacyStaticMethods.logErrorFormat("Messaging - PendingIntent class does not contain the FLAG_IMMUTABLE field (%s)", e3, e3.getMessage());
            }
        } catch (LegacyStaticMethods.NullActivityException e4) {
            LegacyStaticMethods.logErrorFormat(e4.getMessage(), new Object[0]);
        }
    }
}
