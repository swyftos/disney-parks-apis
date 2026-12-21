package com.go.disney.disneycruise.athome.um;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomePushNotificationMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Jc\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lcom/go/disney/disneycruise/athome/um/AtHomePushNotificationMessage;", "", "messageId", "", OnBoardMetricsAnalyticsConstants.ACTION, "priority", "typeOfAlert", "type", "alert", "sound", "title", OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getAction", "getPriority", "getTypeOfAlert", "getType", "getAlert", "getSound", "getTitle", "getDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AtHomePushNotificationMessage {
    public static final int $stable = 0;
    private final String action;
    private final String alert;
    private final String deeplink;
    private final String messageId;
    private final String priority;
    private final String sound;
    private final String title;
    private final String type;
    private final String typeOfAlert;

    public static /* synthetic */ AtHomePushNotificationMessage copy$default(AtHomePushNotificationMessage atHomePushNotificationMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = atHomePushNotificationMessage.messageId;
        }
        if ((i & 2) != 0) {
            str2 = atHomePushNotificationMessage.action;
        }
        if ((i & 4) != 0) {
            str3 = atHomePushNotificationMessage.priority;
        }
        if ((i & 8) != 0) {
            str4 = atHomePushNotificationMessage.typeOfAlert;
        }
        if ((i & 16) != 0) {
            str5 = atHomePushNotificationMessage.type;
        }
        if ((i & 32) != 0) {
            str6 = atHomePushNotificationMessage.alert;
        }
        if ((i & 64) != 0) {
            str7 = atHomePushNotificationMessage.sound;
        }
        if ((i & 128) != 0) {
            str8 = atHomePushNotificationMessage.title;
        }
        if ((i & 256) != 0) {
            str9 = atHomePushNotificationMessage.deeplink;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return atHomePushNotificationMessage.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTypeOfAlert() {
        return this.typeOfAlert;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAlert() {
        return this.alert;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSound() {
        return this.sound;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final AtHomePushNotificationMessage copy(String messageId, String action, String priority, String typeOfAlert, String type, String alert, String sound, String title, String deeplink) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(typeOfAlert, "typeOfAlert");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(alert, "alert");
        Intrinsics.checkNotNullParameter(sound, "sound");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(deeplink, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK);
        return new AtHomePushNotificationMessage(messageId, action, priority, typeOfAlert, type, alert, sound, title, deeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AtHomePushNotificationMessage)) {
            return false;
        }
        AtHomePushNotificationMessage atHomePushNotificationMessage = (AtHomePushNotificationMessage) other;
        return Intrinsics.areEqual(this.messageId, atHomePushNotificationMessage.messageId) && Intrinsics.areEqual(this.action, atHomePushNotificationMessage.action) && Intrinsics.areEqual(this.priority, atHomePushNotificationMessage.priority) && Intrinsics.areEqual(this.typeOfAlert, atHomePushNotificationMessage.typeOfAlert) && Intrinsics.areEqual(this.type, atHomePushNotificationMessage.type) && Intrinsics.areEqual(this.alert, atHomePushNotificationMessage.alert) && Intrinsics.areEqual(this.sound, atHomePushNotificationMessage.sound) && Intrinsics.areEqual(this.title, atHomePushNotificationMessage.title) && Intrinsics.areEqual(this.deeplink, atHomePushNotificationMessage.deeplink);
    }

    public int hashCode() {
        return (((((((((((((((this.messageId.hashCode() * 31) + this.action.hashCode()) * 31) + this.priority.hashCode()) * 31) + this.typeOfAlert.hashCode()) * 31) + this.type.hashCode()) * 31) + this.alert.hashCode()) * 31) + this.sound.hashCode()) * 31) + this.title.hashCode()) * 31) + this.deeplink.hashCode();
    }

    public String toString() {
        return "AtHomePushNotificationMessage(messageId=" + this.messageId + ", action=" + this.action + ", priority=" + this.priority + ", typeOfAlert=" + this.typeOfAlert + ", type=" + this.type + ", alert=" + this.alert + ", sound=" + this.sound + ", title=" + this.title + ", deeplink=" + this.deeplink + ")";
    }

    public AtHomePushNotificationMessage(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(str, "messageId");
        Intrinsics.checkNotNullParameter(str2, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(str3, "priority");
        Intrinsics.checkNotNullParameter(str4, "typeOfAlert");
        Intrinsics.checkNotNullParameter(str5, "type");
        Intrinsics.checkNotNullParameter(str6, "alert");
        Intrinsics.checkNotNullParameter(str7, "sound");
        Intrinsics.checkNotNullParameter(str8, "title");
        Intrinsics.checkNotNullParameter(str9, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK);
        this.messageId = str;
        this.action = str2;
        this.priority = str3;
        this.typeOfAlert = str4;
        this.type = str5;
        this.alert = str6;
        this.sound = str7;
        this.title = str8;
        this.deeplink = str9;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final String getTypeOfAlert() {
        return this.typeOfAlert;
    }

    public final String getType() {
        return this.type;
    }

    public final String getAlert() {
        return this.alert;
    }

    public final String getSound() {
        return this.sound;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }
}
