package co.ujet.android.clean.entity.deflectedevent;

import android.text.TextUtils;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class DeflectedEventData {

    @SerializedName(AssuranceConstants.AssuranceEventKeys.PAYLOAD)
    private EventData eventData = new EventData();

    @SerializedName("name")
    private String eventName;

    public static class EventData {

        @SerializedName("call_id")
        private Integer callId;

        @SerializedName("deflection_mode")
        private String deflectionMode;

        @SerializedName("deflection_type")
        private String deflectionType;

        @SerializedName("enhanced")
        private Boolean isEmailEnhancementEnabled;

        @SerializedName("lang")
        private String language;

        @SerializedName("menu_id")
        private Integer menuId;

        @SerializedName("to_email")
        private String toEmail;

        @SerializedName("to_menu_id")
        private Integer toMenuId;

        @SerializedName("to_phone_number")
        private String toPhoneNumber;

        @SerializedName("to_url")
        private String toUrl;
    }

    public static DeflectedEventData a(String str, int i, int i2, String str2) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "call_scheduled";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.callId = Integer.valueOf(i2);
        deflectedEventData.eventData.deflectionType = a(str2);
        return deflectedEventData;
    }

    public static DeflectedEventData b(String str, int i, int i2, String str2) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "deflected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.toMenuId = Integer.valueOf(i2);
        deflectedEventData.eventData.deflectionType = a(str2);
        deflectedEventData.eventData.deflectionMode = "queue";
        return deflectedEventData;
    }

    public static DeflectedEventData c(String str, int i, String str2, String str3) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "link_clicked";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.toUrl = str2;
        eventData2.deflectionType = a(str3);
        deflectedEventData.eventData.deflectionMode = "message";
        return deflectedEventData;
    }

    public static DeflectedEventData d(String str, int i, String str2, String str3) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "phone_dialed";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.toPhoneNumber = str2;
        eventData2.deflectionType = a(str3);
        return deflectedEventData;
    }

    public static DeflectedEventData a(int i, String str, String str2, String str3) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "deflected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.deflectionType = a("manual_redirection");
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.deflectionMode = str2;
        eventData2.toUrl = str3;
        return deflectedEventData;
    }

    public static DeflectedEventData b(String str, int i, String str2, String str3, boolean z) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "email_sent";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.toEmail = str2;
        eventData2.isEmailEnhancementEnabled = Boolean.valueOf(z);
        if (!TextUtils.isEmpty(str3)) {
            deflectedEventData.eventData.deflectionType = a(str3);
        }
        return deflectedEventData;
    }

    public static DeflectedEventData c(String str, int i, int i2, String str2) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "voicemail_left";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.callId = Integer.valueOf(i2);
        deflectedEventData.eventData.deflectionType = a(str2);
        return deflectedEventData;
    }

    public static DeflectedEventData a(String str, int i, String str2, String str3) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "deflected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.deflectionType = a(str2);
        deflectedEventData.eventData.deflectionMode = str3;
        return deflectedEventData;
    }

    public static DeflectedEventData b(String str, int i, String str2, String str3) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "external_deflection_link_selected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.toUrl = str2;
        if (!TextUtils.isEmpty(str3)) {
            deflectedEventData.eventData.deflectionType = a(str3);
        }
        return deflectedEventData;
    }

    public static DeflectedEventData a(String str, int i, String str2, String str3, String str4) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "deflected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.deflectionType = a(str2);
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.deflectionMode = str3;
        eventData2.toPhoneNumber = str4;
        return deflectedEventData;
    }

    public static DeflectedEventData a(String str, String str2, String str3, int i) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "deflected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        deflectedEventData.eventData.deflectionType = a(str2);
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.deflectionMode = "email";
        eventData2.toEmail = str3;
        return deflectedEventData;
    }

    public static DeflectedEventData a(String str, int i, String str2, String str3, boolean z) {
        DeflectedEventData deflectedEventData = new DeflectedEventData();
        deflectedEventData.eventName = "email_selected";
        EventData eventData = deflectedEventData.eventData;
        eventData.language = str;
        eventData.menuId = Integer.valueOf(i);
        EventData eventData2 = deflectedEventData.eventData;
        eventData2.toEmail = str2;
        eventData2.isEmailEnhancementEnabled = Boolean.valueOf(z);
        if (!TextUtils.isEmpty(str3)) {
            deflectedEventData.eventData.deflectionType = a(str3);
        }
        return deflectedEventData;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("temporary_redirection")) {
            return "manual_redirection";
        }
        if (str.equals("over_capacity_deflection")) {
            return "over_capacity";
        }
        return str.equals("after_hour_deflection") ? "after_hours" : str;
    }
}
