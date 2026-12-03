package com.braze;

import android.content.Context;
import android.content.Intent;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.BrazePushEventType;
import com.braze.enums.GeofenceTransitionType;
import com.braze.events.InAppMessageEvent;
import com.braze.models.IBrazeLocation;
import com.braze.models.push.BrazeNotificationPayload;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010\u0012J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0012J\u001d\u0010)\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b)\u0010$J%\u0010.\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J%\u00103\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000b2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u0012J\u001d\u00106\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000b¢\u0006\u0004\b6\u00107J\u001d\u00109\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u000b¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020;2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/braze/BrazeInternal;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "ignoreRateLimit", "Lza/G;", "requestGeofenceRefresh", "(Landroid/content/Context;Z)V", "", "geofenceId", "Lcom/braze/enums/GeofenceTransitionType;", "transitionType", "recordGeofenceTransition", "(Landroid/content/Context;Ljava/lang/String;Lcom/braze/enums/GeofenceTransitionType;)V", "refreshFeatureFlags", "(Landroid/content/Context;)V", "refreshBanners", "serializedCardJson", "userId", "addSerializedContentCardToStorage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/braze/models/IBrazeLocation;", "location", "logLocationRecordedEvent", "(Landroid/content/Context;Lcom/braze/models/IBrazeLocation;)V", "Landroid/content/Intent;", "intent", "handleInAppMessageTestPush", "(Landroid/content/Context;Landroid/content/Intent;)V", "applyPendingRuntimeConfiguration", "Lcom/braze/events/InAppMessageEvent;", "inAppMessageEvent", "retryInAppMessage", "(Landroid/content/Context;Lcom/braze/events/InAppMessageEvent;)V", "Lcom/braze/Braze;", "getInstance", "(Landroid/content/Context;)Lcom/braze/Braze;", "deleteRegisteredGeofenceCache", "reenqueueInAppMessage", "Lcom/braze/enums/BrazePushEventType;", "pushActionType", "Lcom/braze/models/push/BrazeNotificationPayload;", "payload", "publishBrazePushAction", "(Landroid/content/Context;Lcom/braze/enums/BrazePushEventType;Lcom/braze/models/push/BrazeNotificationPayload;)V", "campaignId", "", "waitTimeMs", "logPushDelivery", "(Landroid/content/Context;Ljava/lang/String;J)V", "performPushDeliveryFlush", "logPushCampaign", "(Landroid/content/Context;Ljava/lang/String;)V", "pushId", "validateAndStorePushId", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProvider", "(Landroid/content/Context;)Lcom/braze/configuration/BrazeConfigurationProvider;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeInternal {
    public static final BrazeInternal INSTANCE = new BrazeInternal();

    private BrazeInternal() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void addSerializedContentCardToStorage(Context context, String serializedCardJson, String userId) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(serializedCardJson, "serializedCardJson");
        INSTANCE.getInstance(context).addSerializedCardJsonToStorage$android_sdk_base_release(serializedCardJson, userId);
    }

    public static final void applyPendingRuntimeConfiguration(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        INSTANCE.getInstance(context).applyPendingRuntimeConfiguration$android_sdk_base_release();
    }

    private final Braze getInstance(Context context) {
        return Braze.INSTANCE.getInstance(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void handleInAppMessageTestPush(Context context, Intent intent) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(intent, "intent");
        INSTANCE.getInstance(context).handleInAppMessageTestPush$android_sdk_base_release(intent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void logLocationRecordedEvent(Context context, IBrazeLocation location) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(location, "location");
        INSTANCE.getInstance(context).logLocationRecordedEventFromLocationUpdate$android_sdk_base_release(location);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void recordGeofenceTransition(Context context, String geofenceId, GeofenceTransitionType transitionType) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(geofenceId, "geofenceId");
        kotlin.jvm.internal.t.f(transitionType, "transitionType");
        INSTANCE.getInstance(context).recordGeofenceTransition$android_sdk_base_release(geofenceId, transitionType);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void refreshBanners(Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        INSTANCE.getInstance(context).handleInternalBannerRefresh$android_sdk_base_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void refreshFeatureFlags(Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        INSTANCE.getInstance(context).refreshFeatureFlags();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void requestGeofenceRefresh(Context context, boolean ignoreRateLimit) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        INSTANCE.getInstance(context).requestGeofenceRefresh$android_sdk_base_release(ignoreRateLimit);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void retryInAppMessage(Context context, InAppMessageEvent inAppMessageEvent) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(inAppMessageEvent, "inAppMessageEvent");
        INSTANCE.getInstance(context).retryInAppMessage$android_sdk_base_release(inAppMessageEvent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void deleteRegisteredGeofenceCache(Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        getInstance(context).deleteRegisteredGeofenceCache$android_sdk_base_release();
    }

    public final BrazeConfigurationProvider getConfigurationProvider(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return getInstance(context).getConfigurationProviderSafe$android_sdk_base_release(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logPushCampaign(Context context, String campaignId) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(campaignId, "campaignId");
        getInstance(context).logPushMaxCampaign$android_sdk_base_release(campaignId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logPushDelivery(Context context, String campaignId, long waitTimeMs) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(campaignId, "campaignId");
        getInstance(context).logPushDelivery$android_sdk_base_release(campaignId, waitTimeMs);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void performPushDeliveryFlush(Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        getInstance(context).performPushDeliveryFlush$android_sdk_base_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void publishBrazePushAction(Context context, BrazePushEventType pushActionType, BrazeNotificationPayload payload) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(pushActionType, "pushActionType");
        kotlin.jvm.internal.t.f(payload, "payload");
        getInstance(context).publishBrazePushAction$android_sdk_base_release(pushActionType, payload);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void reenqueueInAppMessage(Context context, InAppMessageEvent inAppMessageEvent) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(inAppMessageEvent, "inAppMessageEvent");
        getInstance(context).reenqueueInAppMessage$android_sdk_base_release(inAppMessageEvent);
    }

    public final /* synthetic */ boolean validateAndStorePushId(Context context, String pushId) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(pushId, "pushId");
        return getInstance(context).validateAndStorePushId$android_sdk_base_release(pushId);
    }
}
