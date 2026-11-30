package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.adobe.marketing.mobile.services.Log;
import com.disney.id.android.Guest;
import com.disney.id.android.error.InternalSDKError;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BasicPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0002\b\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "SELF_TAG", "", "actionButtonsList", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate$ActionButton;", "getActionButtonsList$notificationbuilder_phoneRelease", "()Ljava/util/List;", "actionButtonsString", "getActionButtonsString$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "remindLaterDuration", "", "getRemindLaterDuration$notificationbuilder_phoneRelease", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "remindLaterText", "getRemindLaterText$notificationbuilder_phoneRelease", "remindLaterTimestamp", "", "getRemindLaterTimestamp$notificationbuilder_phoneRelease", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getActionButtonsFromString", "actionButtons", "getActionButtonsFromString$notificationbuilder_phoneRelease", "ActionButton", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class BasicPushTemplate extends AEPPushTemplate {
    private final String SELF_TAG;
    private final List<ActionButton> actionButtonsList;
    private final String actionButtonsString;
    private final Integer remindLaterDuration;
    private final String remindLaterText;
    private final Long remindLaterTimestamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, Guest.DATA);
        this.SELF_TAG = "BasicPushTemplate";
        String string = notificationData.getString("adb_act");
        this.actionButtonsString = string;
        this.actionButtonsList = getActionButtonsFromString$notificationbuilder_phoneRelease(string);
        this.remindLaterText = notificationData.getString(PushTemplateConstants.PushPayloadKeys.REMIND_LATER_TEXT);
        this.remindLaterTimestamp = notificationData.getLong(PushTemplateConstants.PushPayloadKeys.REMIND_LATER_TIMESTAMP);
        this.remindLaterDuration = notificationData.getInteger(PushTemplateConstants.PushPayloadKeys.REMIND_LATER_DURATION);
    }

    /* JADX INFO: compiled from: BasicPushTemplate.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate$ActionButton;", "", "label", "", "link", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getLink", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "getType", "()Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class ActionButton {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String SELF_TAG = "ActionButton";
        private final String label;
        private final String link;
        private final PushTemplateConstants.ActionType type;

        public ActionButton(String str, String str2, String str3) {
            PushTemplateConstants.ActionType actionTypeValueOf;
            Intrinsics.checkNotNullParameter(str, "label");
            this.label = str;
            this.link = str2;
            try {
                actionTypeValueOf = PushTemplateConstants.ActionType.valueOf(str3 == null ? InternalSDKError.ErrorCodeNames.NONE : str3);
            } catch (IllegalArgumentException e) {
                Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Invalid action button type provided, defaulting to NONE. Error : " + e.getLocalizedMessage(), new Object[0]);
                actionTypeValueOf = PushTemplateConstants.ActionType.NONE;
            }
            this.type = actionTypeValueOf;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getLink() {
            return this.link;
        }

        public final PushTemplateConstants.ActionType getType() {
            return this.type;
        }

        /* JADX INFO: compiled from: BasicPushTemplate.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate$ActionButton$Companion;", "", "()V", "SELF_TAG", "", "getActionButtonFromJSONObject", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate$ActionButton;", "jsonObject", "Lorg/json/JSONObject;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ActionButton getActionButtonFromJSONObject(JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String string = jsonObject.getString("label");
                    Intrinsics.checkNotNullExpressionValue(string, "label");
                    if (string.length() == 0) {
                        Log.debug(PushTemplateConstants.LOG_TAG, ActionButton.SELF_TAG, "Label is empty", new Object[0]);
                        return null;
                    }
                    String string2 = jsonObject.getString("type");
                    String strOptString = (Intrinsics.areEqual(string2, "WEBURL") || Intrinsics.areEqual(string2, "DEEPLINK")) ? jsonObject.optString("uri") : null;
                    Log.trace(PushTemplateConstants.LOG_TAG, ActionButton.SELF_TAG, "Creating an ActionButton with label (" + string + "), uri (" + strOptString + "), and type (" + string2 + ").", new Object[0]);
                    return new ActionButton(string, strOptString, string2);
                } catch (JSONException e) {
                    Log.warning(PushTemplateConstants.LOG_TAG, ActionButton.SELF_TAG, "Exception in converting actionButtons json string to json object, Error : " + e.getLocalizedMessage() + '.', new Object[0]);
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: getActionButtonsString$notificationbuilder_phoneRelease, reason: from getter */
    public final String getActionButtonsString() {
        return this.actionButtonsString;
    }

    public final List<ActionButton> getActionButtonsList$notificationbuilder_phoneRelease() {
        return this.actionButtonsList;
    }

    /* JADX INFO: renamed from: getRemindLaterText$notificationbuilder_phoneRelease, reason: from getter */
    public final String getRemindLaterText() {
        return this.remindLaterText;
    }

    /* JADX INFO: renamed from: getRemindLaterTimestamp$notificationbuilder_phoneRelease, reason: from getter */
    public final Long getRemindLaterTimestamp() {
        return this.remindLaterTimestamp;
    }

    /* JADX INFO: renamed from: getRemindLaterDuration$notificationbuilder_phoneRelease, reason: from getter */
    public final Integer getRemindLaterDuration() {
        return this.remindLaterDuration;
    }

    public final List<ActionButton> getActionButtonsFromString$notificationbuilder_phoneRelease(String actionButtons) {
        if (actionButtons == null) {
            Log.debug(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Exception in converting actionButtons json string to json object, Error : actionButtons is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(actionButtons);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                ActionButton.Companion companion = ActionButton.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject");
                ActionButton actionButtonFromJSONObject = companion.getActionButtonFromJSONObject(jSONObject);
                if (actionButtonFromJSONObject != null) {
                    arrayList.add(actionButtonFromJSONObject);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            Log.warning(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Exception in converting actionButtons json string to json object, Error : " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }
}
