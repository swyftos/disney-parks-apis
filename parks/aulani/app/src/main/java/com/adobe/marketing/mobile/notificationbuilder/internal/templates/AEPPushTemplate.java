package com.adobe.marketing.mobile.notificationbuilder.internal.templates;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationPriority;
import com.adobe.marketing.mobile.notificationbuilder.NotificationVisibility;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateType;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.IntentData;
import com.adobe.marketing.mobile.notificationbuilder.internal.util.NotificationData;
import com.disney.id.android.Guest;
import com.disney.id.android.error.InternalSDKError;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AEPPushTemplate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 J2\u00020\u0001:\u0001JB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010G\u001a\u00020\u0010H\u0007J\b\u0010H\u001a\u00020IH\u0002R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\nX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fR\u0014\u0010!\u001a\u00020\"X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\"X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\fR\u001a\u0010)\u001a\u00020\nX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010\u0016R\u0014\u0010,\u001a\u00020-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\fR\u0016\u00102\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\fR\u0016\u00104\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\fR\u0016\u00106\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\fR\u0016\u00108\u001a\u0004\u0018\u000109X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0016\u0010<\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\fR\u001a\u0010>\u001a\u00020\nX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\f\"\u0004\b@\u0010\u0016R\u0016\u0010A\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\fR\u0014\u0010C\u001a\u00020DX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010F\u0082\u0001\bKLMNOPQR¨\u0006S"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate;", "", Guest.DATA, "Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "(Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;)V", "actionType", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "getActionType$notificationbuilder_phoneRelease", "()Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", PushTemplateConstants.TrackingKeys.ACTION_URI, "", "getActionUri$notificationbuilder_phoneRelease", "()Ljava/lang/String;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "getBackgroundColor$notificationbuilder_phoneRelease", "badgeCount", "", "getBadgeCount$notificationbuilder_phoneRelease", "()I", "body", "getBody$notificationbuilder_phoneRelease", "setBody$notificationbuilder_phoneRelease", "(Ljava/lang/String;)V", "bodyTextColor", "getBodyTextColor$notificationbuilder_phoneRelease", "channelId", "getChannelId$notificationbuilder_phoneRelease", "getData", "()Lcom/adobe/marketing/mobile/notificationbuilder/internal/util/NotificationData;", "expandedBodyText", "getExpandedBodyText$notificationbuilder_phoneRelease", "imageUrl", "getImageUrl$notificationbuilder_phoneRelease", "isFromIntent", "", "isFromIntent$notificationbuilder_phoneRelease", "()Z", "isNotificationSticky", "isNotificationSticky$notificationbuilder_phoneRelease", "largeIcon", "getLargeIcon$notificationbuilder_phoneRelease", "payloadVersion", "getPayloadVersion$notificationbuilder_phoneRelease", "setPayloadVersion$notificationbuilder_phoneRelease", "priority", "Lcom/adobe/marketing/mobile/notificationbuilder/NotificationPriority;", "getPriority$notificationbuilder_phoneRelease", "()Lcom/adobe/marketing/mobile/notificationbuilder/NotificationPriority;", "smallIcon", "getSmallIcon$notificationbuilder_phoneRelease", "smallIconColor", "getSmallIconColor$notificationbuilder_phoneRelease", "sound", "getSound$notificationbuilder_phoneRelease", "tag", "getTag$notificationbuilder_phoneRelease", "templateType", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/PushTemplateType;", "getTemplateType$notificationbuilder_phoneRelease", "()Lcom/adobe/marketing/mobile/notificationbuilder/internal/PushTemplateType;", "ticker", "getTicker$notificationbuilder_phoneRelease", "title", "getTitle$notificationbuilder_phoneRelease", "setTitle$notificationbuilder_phoneRelease", "titleTextColor", "getTitleTextColor$notificationbuilder_phoneRelease", "visibility", "Lcom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility;", "getVisibility$notificationbuilder_phoneRelease", "()Lcom/adobe/marketing/mobile/notificationbuilder/NotificationVisibility;", "getNotificationImportance", "initRequiredValues", "", "Companion", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/CarouselPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/InputBoxPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductCatalogPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ProductRatingPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/TimerPushTemplate;", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/ZeroBezelPushTemplate;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class AEPPushTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, Integer> notificationImportanceMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(NotificationPriority.PRIORITY_MIN.toString(), 1), TuplesKt.to(NotificationPriority.PRIORITY_LOW.toString(), 2), TuplesKt.to(NotificationPriority.PRIORITY_DEFAULT.toString(), 3), TuplesKt.to(NotificationPriority.PRIORITY_HIGH.toString(), 4), TuplesKt.to(NotificationPriority.PRIORITY_MAX.toString(), 5)});
    private final PushTemplateConstants.ActionType actionType;
    private final String actionUri;
    private final String backgroundColor;
    private final int badgeCount;
    public String body;
    private final String bodyTextColor;
    private final String channelId;
    private final NotificationData data;
    private final String expandedBodyText;
    private final String imageUrl;
    private final boolean isFromIntent;
    private final boolean isNotificationSticky;
    private final String largeIcon;
    public String payloadVersion;
    private final NotificationPriority priority;
    private final String smallIcon;
    private final String smallIconColor;
    private final String sound;
    private final String tag;
    private final PushTemplateType templateType;
    private final String ticker;
    public String title;
    private final String titleTextColor;
    private final NotificationVisibility visibility;

    public /* synthetic */ AEPPushTemplate(NotificationData notificationData, DefaultConstructorMarker defaultConstructorMarker) {
        this(notificationData);
    }

    private AEPPushTemplate(NotificationData notificationData) {
        this.data = notificationData;
        this.templateType = PushTemplateType.INSTANCE.fromString(notificationData.getString(PushTemplateConstants.PushPayloadKeys.TEMPLATE_TYPE));
        initRequiredValues();
        this.expandedBodyText = notificationData.getString(PushTemplateConstants.PushPayloadKeys.EXPANDED_BODY_TEXT);
        this.ticker = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TICKER);
        this.isFromIntent = notificationData instanceof IntentData;
        this.imageUrl = notificationData.getString("adb_image");
        this.actionUri = notificationData.getString("adb_uri");
        String string = notificationData.getString("adb_a_type");
        this.actionType = PushTemplateConstants.ActionType.valueOf(string == null ? InternalSDKError.ErrorCodeNames.NONE : string);
        String string2 = notificationData.getString(PushTemplateConstants.PushPayloadKeys.SMALL_ICON);
        this.smallIcon = string2 == null ? notificationData.getString("adb_icon") : string2;
        this.largeIcon = notificationData.getString(PushTemplateConstants.PushPayloadKeys.LARGE_ICON);
        this.titleTextColor = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TITLE_TEXT_COLOR);
        this.bodyTextColor = notificationData.getString(PushTemplateConstants.PushPayloadKeys.BODY_TEXT_COLOR);
        this.backgroundColor = notificationData.getString(PushTemplateConstants.PushPayloadKeys.BACKGROUND_COLOR);
        this.smallIconColor = notificationData.getString(PushTemplateConstants.PushPayloadKeys.SMALL_ICON_COLOR);
        this.tag = notificationData.getString(PushTemplateConstants.PushPayloadKeys.TAG);
        this.sound = notificationData.getString("adb_sound");
        this.channelId = notificationData.getString("adb_channel_id");
        Integer integer = notificationData.getInteger("adb_n_count");
        this.badgeCount = integer != null ? integer.intValue() : 0;
        Boolean bool = notificationData.getBoolean(PushTemplateConstants.PushPayloadKeys.STICKY);
        this.isNotificationSticky = bool != null ? bool.booleanValue() : false;
        this.priority = NotificationPriority.INSTANCE.fromString(notificationData.getString("adb_n_priority"));
        this.visibility = NotificationVisibility.INSTANCE.fromString(notificationData.getString("adb_n_visibility"));
    }

    public final NotificationData getData() {
        return this.data;
    }

    public final String getTitle$notificationbuilder_phoneRelease() {
        String str = this.title;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("title");
        return null;
    }

    public final void setTitle$notificationbuilder_phoneRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final String getBody$notificationbuilder_phoneRelease() {
        String str = this.body;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("body");
        return null;
    }

    public final void setBody$notificationbuilder_phoneRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.body = str;
    }

    public final String getPayloadVersion$notificationbuilder_phoneRelease() {
        String str = this.payloadVersion;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payloadVersion");
        return null;
    }

    public final void setPayloadVersion$notificationbuilder_phoneRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payloadVersion = str;
    }

    /* JADX INFO: renamed from: getSound$notificationbuilder_phoneRelease, reason: from getter */
    public final String getSound() {
        return this.sound;
    }

    /* JADX INFO: renamed from: getBadgeCount$notificationbuilder_phoneRelease, reason: from getter */
    public final int getBadgeCount() {
        return this.badgeCount;
    }

    /* JADX INFO: renamed from: getPriority$notificationbuilder_phoneRelease, reason: from getter */
    public final NotificationPriority getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: getVisibility$notificationbuilder_phoneRelease, reason: from getter */
    public final NotificationVisibility getVisibility() {
        return this.visibility;
    }

    /* JADX INFO: renamed from: getChannelId$notificationbuilder_phoneRelease, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: getSmallIcon$notificationbuilder_phoneRelease, reason: from getter */
    public final String getSmallIcon() {
        return this.smallIcon;
    }

    /* JADX INFO: renamed from: getLargeIcon$notificationbuilder_phoneRelease, reason: from getter */
    public final String getLargeIcon() {
        return this.largeIcon;
    }

    /* JADX INFO: renamed from: getImageUrl$notificationbuilder_phoneRelease, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: getActionType$notificationbuilder_phoneRelease, reason: from getter */
    public final PushTemplateConstants.ActionType getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: getActionUri$notificationbuilder_phoneRelease, reason: from getter */
    public final String getActionUri() {
        return this.actionUri;
    }

    /* JADX INFO: renamed from: getExpandedBodyText$notificationbuilder_phoneRelease, reason: from getter */
    public final String getExpandedBodyText() {
        return this.expandedBodyText;
    }

    /* JADX INFO: renamed from: getBodyTextColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getBodyTextColor() {
        return this.bodyTextColor;
    }

    /* JADX INFO: renamed from: getTitleTextColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    /* JADX INFO: renamed from: getSmallIconColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getSmallIconColor() {
        return this.smallIconColor;
    }

    /* JADX INFO: renamed from: getBackgroundColor$notificationbuilder_phoneRelease, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: getTag$notificationbuilder_phoneRelease, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: getTicker$notificationbuilder_phoneRelease, reason: from getter */
    public final String getTicker() {
        return this.ticker;
    }

    /* JADX INFO: renamed from: getTemplateType$notificationbuilder_phoneRelease, reason: from getter */
    public final PushTemplateType getTemplateType() {
        return this.templateType;
    }

    /* JADX INFO: renamed from: isNotificationSticky$notificationbuilder_phoneRelease, reason: from getter */
    public final boolean getIsNotificationSticky() {
        return this.isNotificationSticky;
    }

    /* JADX INFO: renamed from: isFromIntent$notificationbuilder_phoneRelease, reason: from getter */
    public final boolean getIsFromIntent() {
        return this.isFromIntent;
    }

    private final void initRequiredValues() {
        setPayloadVersion$notificationbuilder_phoneRelease(this.data.getRequiredString(PushTemplateConstants.PushPayloadKeys.VERSION));
        if (this.templateType == PushTemplateType.MULTI_ICON) {
            setTitle$notificationbuilder_phoneRelease("");
            setBody$notificationbuilder_phoneRelease("");
        } else {
            setTitle$notificationbuilder_phoneRelease(this.data.getRequiredString("adb_title"));
            setBody$notificationbuilder_phoneRelease(this.data.getRequiredString("adb_body"));
        }
    }

    public final int getNotificationImportance() {
        Integer num = notificationImportanceMap.get(this.priority.getStringValue());
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    /* JADX INFO: compiled from: AEPPushTemplate.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/AEPPushTemplate$Companion;", "", "()V", "notificationImportanceMap", "", "", "", "getNotificationImportanceMap$notificationbuilder_phoneRelease", "()Ljava/util/Map;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, Integer> getNotificationImportanceMap$notificationbuilder_phoneRelease() {
            return AEPPushTemplate.notificationImportanceMap;
        }
    }
}
