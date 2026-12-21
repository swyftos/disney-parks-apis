package com.disney.wdpro.commons.adobe;

import android.content.Intent;
import android.os.Bundle;
import com.adobe.marketing.mobile.CampaignClassic;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.dlog.DLog;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AdobeNotificationTrackingHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u00070\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0014\u0010#\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010\u001a¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commons/adobe/AdobeNotificationTrackingHelper;", "", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "", "", Guest.DATA, "trackValue", "", "trackMessageImpression", "(Ljava/util/Map;Ljava/lang/String;)V", "sendingSystem", "messageId", "kotlin.jvm.PlatformType", "getBroadlogId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", "handleLocalPushTracking", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "NOTIFICATION_USER_INFO", "Ljava/lang/String;", "KEY_DELIVERY_ID", "KEY_BROAD_LOG_ID", "KEY_LOCAL_DELIVERY_ID", "KEY_LOCAL_BROAD_LOG_ID", "KEY_SENDING_SYSTEM", "SENDING_SYSTEM_ACC", "ACTION_TRACKING_ACS", "ACTION_TRACKING_ACC", "KEY_AJO_XDM", "KEY_AJO_TITLE", "ACTION_CLICKED", "ACTION_OPENED", "ACTION_IMPRESSION", "ACTION_DISMISS", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAdobeNotificationTrackingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdobeNotificationTrackingHelper.kt\ncom/disney/wdpro/commons/adobe/AdobeNotificationTrackingHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,188:1\n1271#2,2:189\n1285#2,4:191\n125#3:195\n152#3,3:196\n*S KotlinDebug\n*F\n+ 1 AdobeNotificationTrackingHelper.kt\ncom/disney/wdpro/commons/adobe/AdobeNotificationTrackingHelper\n*L\n128#1:189,2\n128#1:191,4\n163#1:195\n163#1:196,3\n*E\n"})
public final class AdobeNotificationTrackingHelper {
    private final String ACTION_CLICKED;
    private final String ACTION_DISMISS;
    private final String ACTION_IMPRESSION;
    private final String ACTION_OPENED;
    private final String ACTION_TRACKING_ACC;
    private final String ACTION_TRACKING_ACS;
    private final String KEY_AJO_TITLE;
    private final String KEY_AJO_XDM;
    private final String KEY_BROAD_LOG_ID;
    private final String KEY_DELIVERY_ID;
    private final String KEY_LOCAL_BROAD_LOG_ID;
    private final String KEY_LOCAL_DELIVERY_ID;
    private final String KEY_SENDING_SYSTEM;
    private final String NOTIFICATION_USER_INFO;
    private final String SENDING_SYSTEM_ACC;
    private final AnalyticsHelper analyticsHelper;

    @Inject
    public AdobeNotificationTrackingHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
        this.NOTIFICATION_USER_INFO = "NOTIFICATION_USER_INFO";
        this.KEY_DELIVERY_ID = "_dId";
        this.KEY_BROAD_LOG_ID = "_mId";
        this.KEY_LOCAL_DELIVERY_ID = "deliveryId";
        this.KEY_LOCAL_BROAD_LOG_ID = "broadlogId";
        this.KEY_SENDING_SYSTEM = "sendingSystem";
        this.SENDING_SYSTEM_ACC = "ACC";
        this.ACTION_TRACKING_ACS = "tracking";
        this.ACTION_TRACKING_ACC = "trackingACC";
        this.KEY_AJO_XDM = "_xdm";
        this.KEY_AJO_TITLE = "adb_title";
        this.ACTION_CLICKED = "2";
        this.ACTION_OPENED = "1";
        this.ACTION_IMPRESSION = "7";
        this.ACTION_DISMISS = "Dismiss";
    }

    public final void handleLocalPushTracking(Intent intent) {
        Object obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras == null || (obj = extras.get(this.NOTIFICATION_USER_INFO)) == null) {
            return;
        }
        Map<String, String> map = (Map) obj;
        trackMessageImpression(map, this.ACTION_CLICKED);
        trackMessageImpression(map, this.ACTION_OPENED);
    }

    private final void trackMessageImpression(Map<String, String> data, String trackValue) {
        if (data == null || data.isEmpty()) {
            return;
        }
        String str = data.get(this.KEY_DELIVERY_ID);
        if (str == null) {
            str = data.get(this.KEY_LOCAL_DELIVERY_ID);
        }
        String str2 = data.get(this.KEY_BROAD_LOG_ID);
        if (str2 == null) {
            str2 = data.get(this.KEY_LOCAL_BROAD_LOG_ID);
        }
        String str3 = data.get(this.KEY_SENDING_SYSTEM);
        boolean z = str3 != null && Intrinsics.areEqual(str3, this.SENDING_SYSTEM_ACC);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str2 == null) {
            return;
        }
        linkedHashMap.put("deliveryId", str);
        linkedHashMap.put("broadlogId", getBroadlogId(str3, str2));
        linkedHashMap.put("sendingSystem", str3);
        linkedHashMap.put("action", trackValue);
        linkedHashMap.put("actionType", trackValue);
        this.analyticsHelper.trackAction(z ? this.ACTION_TRACKING_ACS : this.ACTION_TRACKING_ACC, linkedHashMap);
        if (z) {
            linkedHashMap.put(this.KEY_DELIVERY_ID, str);
            linkedHashMap.put(this.KEY_BROAD_LOG_ID, str2);
            if (Intrinsics.areEqual(trackValue, this.ACTION_CLICKED)) {
                CampaignClassic.trackNotificationClick(linkedHashMap);
            } else if (Intrinsics.areEqual(trackValue, this.ACTION_IMPRESSION)) {
                CampaignClassic.trackNotificationReceive(linkedHashMap);
            }
            DLog.d("ACC", "Notification tracked to ACC. Event: " + trackValue);
            return;
        }
        DLog.d("ACC", "Notification tracked to ACS. Event: " + trackValue);
    }

    private final String getBroadlogId(String sendingSystem, String messageId) {
        try {
            if (Intrinsics.areEqual(this.SENDING_SYSTEM_ACC, sendingSystem)) {
                return Integer.toHexString(Integer.parseInt(messageId));
            }
        } catch (NumberFormatException unused) {
        }
        return messageId;
    }
}
