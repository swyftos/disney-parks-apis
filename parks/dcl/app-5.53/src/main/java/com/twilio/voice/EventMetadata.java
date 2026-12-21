package com.twilio.voice;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class EventMetadata {
    String callSid;
    String eventName;
    String groupName;
    boolean isPrivate = false;
    Constants.SeverityLevel level;
    String payloadType;
    String productName;
    String timeStamp;
    long timestampMS;

    EventMetadata() {
    }

    String getTimeStamp() {
        return this.timeStamp;
    }

    Object getPayloadType() {
        return this.payloadType;
    }

    String getProductName() {
        return this.productName;
    }

    Constants.SeverityLevel getLevel() {
        return this.level;
    }

    boolean isPrivate() {
        return this.isPrivate;
    }

    String getGroupName() {
        return this.groupName;
    }

    String getEventName() {
        return this.eventName;
    }

    String getCallSid() {
        return this.callSid;
    }

    long getTimestampMillis() {
        return this.timestampMS;
    }

    JSONObject jsonEnvelopePreparation(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.eventName);
        jSONObject.put(EventKeys.EVENT_GROUP, this.groupName);
        jSONObject.put("timestamp", this.timeStamp);
        jSONObject.put("level", this.level);
        jSONObject.put(EventKeys.PRIVATE, this.isPrivate);
        jSONObject.put(EventKeys.PAYLOAD_TYPE, this.payloadType);
        jSONObject.put(EventKeys.PUBLISHER, this.productName);
        return jSONObject;
    }

    JSONObject jsonPublisherMetadataPreparation(Context context) throws JSONException {
        PackageInfo packageInfo;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PublisherMetadata.CLIENT_ADDRESS, Utils.getIPAddress(false));
        jSONObject.put(PublisherMetadata.OS_NAME, Constants.PLATFORM_ANDROID);
        jSONObject.put(PublisherMetadata.OS_VERSION, Build.VERSION.RELEASE);
        String str = Build.MODEL;
        jSONObject.put(PublisherMetadata.DEVICE_MODEL, str);
        jSONObject.put(PublisherMetadata.DEVICE_VENDOR, Build.MANUFACTURER);
        jSONObject.put(PublisherMetadata.DEVICE_TYPE, str);
        jSONObject.put(PublisherMetadata.CPU_ARCHITECTURE, Build.CPU_ABI);
        if (context != null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            String str2 = packageInfo.versionName;
            String strValueOf = String.valueOf(packageInfo.versionCode);
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            if (i != 0) {
                jSONObject.put(PublisherMetadata.APP_NAME, context.getString(i));
            }
            jSONObject.put(PublisherMetadata.APP_ID, applicationInfo.packageName);
            jSONObject.put(PublisherMetadata.APP_VERSION, str2);
            jSONObject.put(PublisherMetadata.APP_BUILD_NUMBER, strValueOf);
            jSONObject.put(PublisherMetadata.APP_MIN_OS_VERSION, applicationInfo.minSdkVersion);
            jSONObject.put(PublisherMetadata.APP_TARGET_OS_VERSION, applicationInfo.targetSdkVersion);
        }
        return jSONObject;
    }
}
