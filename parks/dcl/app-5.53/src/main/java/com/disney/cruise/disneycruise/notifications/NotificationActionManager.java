package com.disney.cruise.disneycruise.notifications;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.Messaging;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.deeplink.DeepLinkDispatcherActivity;
import com.disney.wdpro.support.util.JSONUtil;
import com.disney.wdpro.support.video.VideoContentData;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.um.AtHomePNAnalyticsManager;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.go.disney.disneycruise.onboard.analytics.OnBoardPNAnalyticsManager;
import com.go.disney.disneycruise.onboard.feature.notifications.OnBoardPNHelper;
import com.google.common.base.Strings;
import com.google.gson.JsonSyntaxException;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NotificationActionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010&\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/cruise/disneycruise/notifications/NotificationActionManager;", "", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomePNAnalyticsManager", "Lcom/go/disney/disneycruise/athome/um/AtHomePNAnalyticsManager;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "onBoardPNAnalyticsManager", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardPNAnalyticsManager;", "onBoardPNHelper", "Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/um/AtHomePNAnalyticsManager;Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;Lcom/go/disney/disneycruise/onboard/analytics/OnBoardPNAnalyticsManager;Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;)V", "handleDeepLink", "", "context", "Landroid/content/Context;", "notificationData", "Lcom/go/disney/disneycruise/braze/DclPushNotificationData;", "trackVideoPushNotificationAction", "trackAtHomePushNotificationAction", "trackOnBoardPushNotificationAction", "extractVideoContent", "Lcom/disney/wdpro/support/video/VideoContentData;", "handlePushNotificationAnalytics", "handlePushNotificationAnalyticsExperienceType", "handlePushNotificationAnalyticsNotificationType", "getDclNotificationDataForBraze", "intent", "Landroid/content/Intent;", "getDclNotificationDataForAdobe", "handleNewRelicAnalytics", "handleNewRelicAnalyticsExperienceType", "experienceType", "", "handleNewRelicAnalyticsNotificationType", "handlePushNotificationStatusReceived", "handlePushNotificationStatusTapped", "handleAdobePushTracking", "pushIntent", "applicationOpened", "", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NotificationActionManager {
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomePNAnalyticsManager atHomePNAnalyticsManager;
    private final BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private final OnBoardPNAnalyticsManager onBoardPNAnalyticsManager;
    private final OnBoardPNHelper onBoardPNHelper;

    @Inject
    public NotificationActionManager(AtHomeAnalytics atHomeAnalytics, AtHomePNAnalyticsManager atHomePNAnalyticsManager, BrazeNewRelicAnalytics brazeNewRelicAnalytics, OnBoardPNAnalyticsManager onBoardPNAnalyticsManager, OnBoardPNHelper onBoardPNHelper) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(atHomePNAnalyticsManager, "atHomePNAnalyticsManager");
        Intrinsics.checkNotNullParameter(brazeNewRelicAnalytics, "brazeNewRelicAnalytics");
        Intrinsics.checkNotNullParameter(onBoardPNAnalyticsManager, "onBoardPNAnalyticsManager");
        Intrinsics.checkNotNullParameter(onBoardPNHelper, "onBoardPNHelper");
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomePNAnalyticsManager = atHomePNAnalyticsManager;
        this.brazeNewRelicAnalytics = brazeNewRelicAnalytics;
        this.onBoardPNAnalyticsManager = onBoardPNAnalyticsManager;
        this.onBoardPNHelper = onBoardPNHelper;
    }

    public final void handleDeepLink(Context context, DclPushNotificationData notificationData) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        String deeplinkUrl = notificationData.getDeeplinkUrl();
        if (deeplinkUrl == null) {
            deeplinkUrl = "";
        }
        if (StringsKt.startsWith$default(deeplinkUrl, "http", false, 2, (Object) null)) {
            intent = new Intent("android.intent.action.VIEW");
        } else {
            intent = new Intent(context, (Class<?>) DeepLinkDispatcherActivity.class);
            intent.putExtra("push_notification_data", (Serializable) notificationData);
        }
        String deeplinkUrl2 = notificationData.getDeeplinkUrl();
        intent.setData(Uri.parse(deeplinkUrl2 != null ? deeplinkUrl2 : ""));
        intent.addFlags(268566528);
        context.startActivity(intent);
    }

    private final void trackVideoPushNotificationAction(DclPushNotificationData notificationData) {
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.atHomeAnalytics.createBasicAnalytics().addContextData(AnalyticsConstants.BRAZE_LINK_CATEGORY);
        VideoContentData videoContentDataExtractVideoContent = extractVideoContent(notificationData);
        analyticsBuilderAddContextData.addContextData("campaign", videoContentDataExtractVideoContent != null ? videoContentDataExtractVideoContent.getCampaignCode() : null).trackAction("BrazePushNotification");
    }

    private final void trackAtHomePushNotificationAction(DclPushNotificationData notificationData) {
        String str = notificationData.getTypeOfAlert() + "Alert_AtHome";
        String strNullToEmpty = Strings.nullToEmpty(notificationData.getTitle());
        String strNullToEmpty2 = Strings.nullToEmpty(notificationData.getBody());
        AtHomePNAnalyticsManager atHomePNAnalyticsManager = this.atHomePNAnalyticsManager;
        Intrinsics.checkNotNull(strNullToEmpty);
        atHomePNAnalyticsManager.trackNotification(strNullToEmpty, str, strNullToEmpty2);
    }

    private final void trackOnBoardPushNotificationAction(DclPushNotificationData notificationData) {
        String str = notificationData.getTypeOfAlert() + "Alert_AtSea";
        OnBoardPNAnalyticsManager onBoardPNAnalyticsManager = this.onBoardPNAnalyticsManager;
        String title = notificationData.getTitle();
        if (title == null) {
            title = "";
        }
        String body = notificationData.getBody();
        onBoardPNAnalyticsManager.trackNotification(str, title, body != null ? body : "");
    }

    private final VideoContentData extractVideoContent(DclPushNotificationData notificationData) {
        String content = notificationData.getContent();
        if (content == null) {
            return null;
        }
        try {
            return (VideoContentData) JSONUtil.deserialize(content, VideoContentData.class);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public final void handlePushNotificationAnalytics(DclPushNotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        handlePushNotificationAnalyticsNotificationType(notificationData);
        handlePushNotificationAnalyticsExperienceType(notificationData);
    }

    private final void handlePushNotificationAnalyticsExperienceType(DclPushNotificationData notificationData) {
        if (Intrinsics.areEqual(notificationData.getExperienceType(), "Onboard")) {
            trackOnBoardPushNotificationAction(notificationData);
        }
    }

    private final void handlePushNotificationAnalyticsNotificationType(DclPushNotificationData notificationData) {
        String type = notificationData.getType();
        if (Intrinsics.areEqual(type, "video")) {
            trackVideoPushNotificationAction(notificationData);
        } else if (Intrinsics.areEqual(type, "atHome")) {
            trackAtHomePushNotificationAction(notificationData);
        }
    }

    public final DclPushNotificationData getDclNotificationDataForBraze(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle bundleExtra = intent.getBundleExtra(Constants.BRAZE_PUSH_EXTRAS_KEY);
        String stringExtra = intent.getStringExtra("uri");
        String stringExtra2 = intent.getStringExtra(Constants.BRAZE_PUSH_TITLE_KEY);
        String stringExtra3 = intent.getStringExtra(Constants.BRAZE_PUSH_CONTENT_KEY);
        if (stringExtra != null && !StringsKt.isBlank(stringExtra) && bundleExtra != null) {
            bundleExtra.putString("deeplink-url", stringExtra);
        }
        if (stringExtra2 != null && !StringsKt.isBlank(stringExtra2) && bundleExtra != null) {
            bundleExtra.putString("title", stringExtra2);
        }
        if (stringExtra3 != null && !StringsKt.isBlank(stringExtra3) && bundleExtra != null) {
            bundleExtra.putString("body", stringExtra3);
        }
        return new DclPushNotificationData(bundleExtra);
    }

    public final DclPushNotificationData getDclNotificationDataForAdobe(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return new DclPushNotificationData(intent.getExtras());
    }

    public final void handleNewRelicAnalytics(DclPushNotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        handleNewRelicAnalyticsNotificationType(notificationData);
        String experienceType = notificationData.getExperienceType();
        if (experienceType == null) {
            experienceType = "";
        }
        handleNewRelicAnalyticsExperienceType(experienceType);
    }

    private final void handleNewRelicAnalyticsExperienceType(String experienceType) {
        if (Intrinsics.areEqual(experienceType, "Onboard")) {
            return;
        }
        this.brazeNewRelicAnalytics.trackInvalidExperienceType(experienceType);
    }

    private final void handleNewRelicAnalyticsNotificationType(DclPushNotificationData notificationData) {
        String type = notificationData.getType();
        if (type != null) {
            int iHashCode = type.hashCode();
            if (iHashCode != -1408556110) {
                if (iHashCode != 112202875) {
                    if (iHashCode == 358557099 && type.equals("inAppMessage")) {
                        return;
                    }
                } else if (type.equals("video")) {
                    if (notificationData.isVideoPushMissingAttributes()) {
                        this.brazeNewRelicAnalytics.trackMissingRequireAttributes();
                        return;
                    }
                    return;
                }
            } else if (type.equals("atHome")) {
                return;
            }
        }
        BrazeNewRelicAnalytics brazeNewRelicAnalytics = this.brazeNewRelicAnalytics;
        String type2 = notificationData.getType();
        if (type2 == null) {
            type2 = "";
        }
        brazeNewRelicAnalytics.trackInvalidNotificationType(type2);
    }

    public final void handlePushNotificationStatusReceived(DclPushNotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        if (Intrinsics.areEqual(notificationData.getExperienceType(), "Onboard")) {
            this.onBoardPNHelper.trackPushNotificationReceived(notificationData);
        }
    }

    public final void handlePushNotificationStatusTapped(DclPushNotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        if (Intrinsics.areEqual(notificationData.getExperienceType(), "Onboard")) {
            this.onBoardPNHelper.trackPushNotificationTapped(notificationData);
        }
    }

    public final void handleAdobePushTracking(Intent pushIntent, boolean applicationOpened) {
        Intrinsics.checkNotNullParameter(pushIntent, "pushIntent");
        Messaging.handleNotificationResponse(pushIntent, applicationOpened, (String) null);
    }
}
