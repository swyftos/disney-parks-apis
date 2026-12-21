package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MultiIconPushTemplate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001a\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "data", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "SELF_TAG", "", "cancelIcon", "getCancelIcon$notificationbuilder_phoneRelease", "()Ljava/lang/String;", "setCancelIcon$notificationbuilder_phoneRelease", "(Ljava/lang/String;)V", "templateItemList", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate$MultiIconTemplateItem;", "getTemplateItemList$notificationbuilder_phoneRelease", "()Ljava/util/List;", "getIconItemFromJsonObject", "jsonObject", "Lorg/json/JSONObject;", "getTemplateItemList", "templateIconListJsonString", "MultiIconTemplateItem", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiIconPushTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiIconPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class MultiIconPushTemplate extends AEPPushTemplate {
    private final String SELF_TAG;
    private String cancelIcon;
    private final List<MultiIconTemplateItem> templateItemList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiIconPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, "data");
        this.SELF_TAG = "MultiIconNotificationTemplate";
        List<MultiIconTemplateItem> templateItemList = getTemplateItemList(notificationData.getRequiredString("adb_items"));
        if (templateItemList == null) {
            throw new IllegalArgumentException("Required field \"adb_items\" is invalid.");
        }
        this.templateItemList = templateItemList;
        if (templateItemList.size() < 3 || templateItemList.size() > 5) {
            throw new IllegalArgumentException("\"adb_items\" field must have 3 to 5 valid items");
        }
        String string = notificationData.getString(PushTemplateConstants.PushPayloadKeys.MULTI_ICON_CLOSE_BUTTON);
        this.cancelIcon = string;
        if (string == null || string.length() == 0) {
            this.cancelIcon = PushTemplateConstants.DEFAULT_DELETE_ICON_NAME;
        }
    }

    /* JADX INFO: compiled from: MultiIconPushTemplate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate$MultiIconTemplateItem;", "", "iconUrl", "", "actionType", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", PushTemplateConstants.TrackingKeys.ACTION_URI, "(Ljava/lang/String;Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;Ljava/lang/String;)V", "getActionType", "()Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "getActionUri", "()Ljava/lang/String;", "getIconUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class MultiIconTemplateItem {
        private final PushTemplateConstants.ActionType actionType;
        private final String actionUri;
        private final String iconUrl;

        public static /* synthetic */ MultiIconTemplateItem copy$default(MultiIconTemplateItem multiIconTemplateItem, String str, PushTemplateConstants.ActionType actionType, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = multiIconTemplateItem.iconUrl;
            }
            if ((i & 2) != 0) {
                actionType = multiIconTemplateItem.actionType;
            }
            if ((i & 4) != 0) {
                str2 = multiIconTemplateItem.actionUri;
            }
            return multiIconTemplateItem.copy(str, actionType, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PushTemplateConstants.ActionType getActionType() {
            return this.actionType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getActionUri() {
            return this.actionUri;
        }

        public final MultiIconTemplateItem copy(String iconUrl, PushTemplateConstants.ActionType actionType, String actionUri) {
            Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            return new MultiIconTemplateItem(iconUrl, actionType, actionUri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiIconTemplateItem)) {
                return false;
            }
            MultiIconTemplateItem multiIconTemplateItem = (MultiIconTemplateItem) other;
            return Intrinsics.areEqual(this.iconUrl, multiIconTemplateItem.iconUrl) && this.actionType == multiIconTemplateItem.actionType && Intrinsics.areEqual(this.actionUri, multiIconTemplateItem.actionUri);
        }

        public int hashCode() {
            int iHashCode = ((this.iconUrl.hashCode() * 31) + this.actionType.hashCode()) * 31;
            String str = this.actionUri;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "MultiIconTemplateItem(iconUrl=" + this.iconUrl + ", actionType=" + this.actionType + ", actionUri=" + this.actionUri + ')';
        }

        public MultiIconTemplateItem(String str, PushTemplateConstants.ActionType actionType, String str2) {
            Intrinsics.checkNotNullParameter(str, "iconUrl");
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            this.iconUrl = str;
            this.actionType = actionType;
            this.actionUri = str2;
        }

        public final String getIconUrl() {
            return this.iconUrl;
        }

        public final PushTemplateConstants.ActionType getActionType() {
            return this.actionType;
        }

        public final String getActionUri() {
            return this.actionUri;
        }
    }

    public final List<MultiIconTemplateItem> getTemplateItemList$notificationbuilder_phoneRelease() {
        return this.templateItemList;
    }

    /* JADX INFO: renamed from: getCancelIcon$notificationbuilder_phoneRelease, reason: from getter */
    public final String getCancelIcon() {
        return this.cancelIcon;
    }

    public final void setCancelIcon$notificationbuilder_phoneRelease(String str) {
        this.cancelIcon = str;
    }

    private final List<MultiIconTemplateItem> getTemplateItemList(String templateIconListJsonString) {
        if (templateIconListJsonString == null || templateIconListJsonString.length() == 0) {
            Log.warning(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Exception in converting rating uri json string to json array, Error : templateIconList Json String is null or empty", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(templateIconListJsonString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject");
                MultiIconTemplateItem iconItemFromJsonObject = getIconItemFromJsonObject(jSONObject);
                if (iconItemFromJsonObject != null) {
                    arrayList.add(iconItemFromJsonObject);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            Log.debug(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Exception in converting template action json string to json array, Error : " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    private final MultiIconTemplateItem getIconItemFromJsonObject(JSONObject jsonObject) {
        PushTemplateConstants.ActionType actionTypeValueOf;
        String string;
        try {
            String string2 = jsonObject.getString("img");
            if (string2 != null && string2.length() != 0) {
                String string3 = jsonObject.getString("type");
                if (string3 == null || string3.length() == 0) {
                    actionTypeValueOf = PushTemplateConstants.ActionType.NONE;
                } else {
                    Intrinsics.checkNotNullExpressionValue(string3, "actionTypeString");
                    actionTypeValueOf = PushTemplateConstants.ActionType.valueOf(string3);
                }
                if (actionTypeValueOf == PushTemplateConstants.ActionType.WEBURL || actionTypeValueOf == PushTemplateConstants.ActionType.DEEPLINK) {
                    string = jsonObject.getString("uri");
                    if (string != null) {
                        if (string.length() == 0) {
                        }
                    }
                    Log.debug(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Uri is empty for action type " + actionTypeValueOf + ", cannot create icon item.", new Object[0]);
                    return null;
                }
                string = null;
                Intrinsics.checkNotNullExpressionValue(string2, "imageUri");
                return new MultiIconTemplateItem(string2, actionTypeValueOf, string);
            }
            Log.debug(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Image uri is empty, cannot create icon item.", new Object[0]);
        } catch (Exception unused) {
        }
        return null;
    }
}
