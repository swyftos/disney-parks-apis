package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.adobe.marketing.mobile.services.Log;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProductRatingPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductRatingPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "SELF_TAG", "", "ratingActionList", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductRatingPushTemplate$RatingAction;", "getRatingActionList$notificationbuilder_phoneRelease", "()Ljava/util/List;", "ratingActionString", "getRatingActionString$notificationbuilder_phoneRelease", "()Ljava/lang/String;", PushTemplateConstants.IntentKeys.RATING_SELECTED, "", "getRatingSelected$notificationbuilder_phoneRelease", "()I", "ratingSelectedIcon", "getRatingSelectedIcon$notificationbuilder_phoneRelease", "ratingUnselectedIcon", "getRatingUnselectedIcon$notificationbuilder_phoneRelease", "getRatingActionsFromString", "ratingActionJsonString", "RatingAction", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ProductRatingPushTemplate extends AEPPushTemplate {
    private final String SELF_TAG;
    private final List<RatingAction> ratingActionList;
    private final String ratingActionString;
    private final int ratingSelected;
    private final String ratingSelectedIcon;
    private final String ratingUnselectedIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductRatingPushTemplate(NotificationData notificationData) {
        super(notificationData, null);
        Intrinsics.checkNotNullParameter(notificationData, Guest.DATA);
        this.SELF_TAG = "ProductRatingPushTemplate";
        this.ratingUnselectedIcon = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.RATING_UNSELECTED_ICON);
        this.ratingSelectedIcon = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.RATING_SELECTED_ICON);
        String requiredString = notificationData.getRequiredString(PushTemplateConstants.PushPayloadKeys.RATING_ACTIONS);
        this.ratingActionString = requiredString;
        List<RatingAction> ratingActionsFromString = getRatingActionsFromString(requiredString);
        if (ratingActionsFromString == null) {
            throw new IllegalArgumentException("Required field \"adb_rate_act\" is invalid.");
        }
        this.ratingActionList = ratingActionsFromString;
        if (ratingActionsFromString.size() < 3 || ratingActionsFromString.size() > 5) {
            throw new IllegalArgumentException("\"adb_rate_act\" field must have 3 to 5 rating actions");
        }
        Integer integer = notificationData.getInteger(PushTemplateConstants.IntentKeys.RATING_SELECTED);
        this.ratingSelected = integer != null ? integer.intValue() : -1;
    }

    /* JADX INFO: compiled from: ProductRatingPushTemplate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductRatingPushTemplate$RatingAction;", "", "type", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "link", "", "(Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;Ljava/lang/String;)V", "getLink", "()Ljava/lang/String;", "getType", "()Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "Companion", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class RatingAction {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String SELF_TAG = "RatingAction";
        private final String link;
        private final PushTemplateConstants.ActionType type;

        /* JADX INFO: compiled from: ProductRatingPushTemplate.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductRatingPushTemplate$RatingAction$Companion;", "", "()V", "SELF_TAG", "", "from", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductRatingPushTemplate$RatingAction;", "jsonObject", "Lorg/json/JSONObject;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final RatingAction from(JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String string = jsonObject.getString("type");
                    Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(Pus…stants.RatingAction.TYPE)");
                    PushTemplateConstants.ActionType actionTypeValueOf = PushTemplateConstants.ActionType.valueOf(string);
                    String string2 = (actionTypeValueOf == PushTemplateConstants.ActionType.WEBURL || actionTypeValueOf == PushTemplateConstants.ActionType.DEEPLINK) ? jsonObject.getString("uri") : null;
                    Log.trace(PushTemplateConstants.LOG_TAG, RatingAction.SELF_TAG, "Creating a rating action with uri (" + string2 + "), and type (" + actionTypeValueOf + ").", new Object[0]);
                    return new RatingAction(actionTypeValueOf, string2);
                } catch (Exception e) {
                    Log.warning(PushTemplateConstants.LOG_TAG, RatingAction.SELF_TAG, "Exception in converting rating action json string to json object, Error : " + e.getLocalizedMessage() + '.', new Object[0]);
                    return null;
                }
            }
        }

        public RatingAction(PushTemplateConstants.ActionType actionType, String str) {
            Intrinsics.checkNotNullParameter(actionType, "type");
            this.type = actionType;
            this.link = str;
        }

        public final String getLink() {
            return this.link;
        }

        public final PushTemplateConstants.ActionType getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: getRatingUnselectedIcon$notificationbuilder_phoneRelease, reason: from getter */
    public final String getRatingUnselectedIcon() {
        return this.ratingUnselectedIcon;
    }

    /* JADX INFO: renamed from: getRatingSelectedIcon$notificationbuilder_phoneRelease, reason: from getter */
    public final String getRatingSelectedIcon() {
        return this.ratingSelectedIcon;
    }

    /* JADX INFO: renamed from: getRatingActionString$notificationbuilder_phoneRelease, reason: from getter */
    public final String getRatingActionString() {
        return this.ratingActionString;
    }

    public final List<RatingAction> getRatingActionList$notificationbuilder_phoneRelease() {
        return this.ratingActionList;
    }

    /* JADX INFO: renamed from: getRatingSelected$notificationbuilder_phoneRelease, reason: from getter */
    public final int getRatingSelected() {
        return this.ratingSelected;
    }

    private final List<RatingAction> getRatingActionsFromString(String ratingActionJsonString) {
        String str = ratingActionJsonString;
        if (str == null || str.length() == 0) {
            Log.debug(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Exception in converting rating uri json string to json array, Error : rating uris is null", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(ratingActionJsonString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                RatingAction.Companion companion = RatingAction.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject");
                RatingAction ratingActionFrom = companion.from(jSONObject);
                if (ratingActionFrom == null) {
                    return null;
                }
                arrayList.add(ratingActionFrom);
            }
            return arrayList;
        } catch (Exception e) {
            Log.debug(PushTemplateConstants.LOG_TAG, this.SELF_TAG, "Exception in converting rating uri json string to json array, Error : " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }
}
