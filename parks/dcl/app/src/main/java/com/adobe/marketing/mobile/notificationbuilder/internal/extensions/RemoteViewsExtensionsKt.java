package com.adobe.marketing.mobile.notificationbuilder.internal.extensions;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.PendingIntentUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteViewsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a.\u0010\b\u001a\u00020\t*\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\u000e\u001a\u00020\t*\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u001e\u0010\u0010\u001a\u00020\t*\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u001e\u0010\u0012\u001a\u00020\t*\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u001e\u0010\u0014\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001aV\u0010\u0016\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0010\u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0000\u001a\u001e\u0010#\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u001e\u0010$\u001a\u00020\t*\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"SELF_TAG", "", "setBundledImage", "", "Landroid/widget/RemoteViews;", MessagingConstants.ContentCard.UIKeys.IMAGE, "containerViewId", "", "setElementColor", "", "elementId", "colorHex", HexAttribute.HEX_ATTR_METHOD_NAME, "viewFriendlyName", "setNotificationBackgroundColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "setNotificationBodyTextColor", "expandedBodyTextColor", "setNotificationTitleTextColor", "titleTextColor", "setRemoteImage", "imageUrl", "setRemoteViewClickAction", "context", "Landroid/content/Context;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "targetViewResourceId", PushTemplateConstants.TrackingKeys.ACTION_URI, PushTemplateConstants.TrackingKeys.ACTION_ID, "actionType", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "intentExtra", "Landroid/os/Bundle;", "setRemoteViewImage", "setTimerTextColor", "timerTextColor", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RemoteViewsExtensionsKt {
    private static final String SELF_TAG = "RemoteViewExtensions";

    public static final void setElementColor(RemoteViews remoteViews, int i, String str, String methodName, String viewFriendlyName) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(viewFriendlyName, "viewFriendlyName");
        if (str == null || str.length() == 0) {
            Log.debug(PushTemplateConstants.LOG_TAG, SELF_TAG, "Empty color hex string found, custom color will not be applied to " + viewFriendlyName + '.', new Object[0]);
            return;
        }
        try {
            remoteViews.setInt(i, methodName, Color.parseColor(str));
        } catch (IllegalArgumentException unused) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Unrecognized hex string passed to Color.parseColor(), custom color will not be applied to " + viewFriendlyName + '.', new Object[0]);
        }
    }

    public static final void setNotificationBackgroundColor(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        setElementColor(remoteViews, i, '#' + str, PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, PushTemplateConstants.FriendlyViewNames.NOTIFICATION_BACKGROUND);
    }

    public static final void setTimerTextColor(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        setElementColor(remoteViews, i, '#' + str, PushTemplateConstants.MethodNames.SET_TEXT_COLOR, PushTemplateConstants.FriendlyViewNames.TIMER_TEXT);
    }

    public static final void setNotificationTitleTextColor(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        setElementColor(remoteViews, i, '#' + str, PushTemplateConstants.MethodNames.SET_TEXT_COLOR, PushTemplateConstants.FriendlyViewNames.NOTIFICATION_TITLE);
    }

    public static final void setNotificationBodyTextColor(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        setElementColor(remoteViews, i, '#' + str, PushTemplateConstants.MethodNames.SET_TEXT_COLOR, PushTemplateConstants.FriendlyViewNames.NOTIFICATION_BODY_TEXT);
    }

    public static final boolean setRemoteViewImage(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        if (str != null && str.length() != 0) {
            return setRemoteImage(remoteViews, str, i) || setBundledImage(remoteViews, str, i);
        }
        Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Null or empty image string found, image will not be applied.", new Object[0]);
        remoteViews.setViewVisibility(i, 8);
        return false;
    }

    public static final void setRemoteViewClickAction(RemoteViews remoteViews, Context context, Class<? extends Activity> cls, int i, String str, String str2, PushTemplateConstants.ActionType actionType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Setting remote view click action uri: " + str + '.', new Object[0]);
        if (actionType != null) {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Setting remote view click action type: " + actionType.name() + '.', new Object[0]);
        }
        remoteViews.setOnClickPendingIntent(i, PendingIntentUtils.INSTANCE.createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(context, cls, str, str2, actionType, bundle));
    }

    public static final boolean setRemoteImage(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        if (!UrlUtils.isValidUrl(str)) {
            return false;
        }
        PushTemplateImageUtils pushTemplateImageUtils = PushTemplateImageUtils.INSTANCE;
        if (pushTemplateImageUtils.cacheImages$notificationbuilder_phoneRelease(CollectionsKt.listOf(str)) == 0) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Unable to download an image from URL " + str + ", image will not be applied.", new Object[0]);
            remoteViews.setViewVisibility(i, 8);
            return false;
        }
        remoteViews.setImageViewBitmap(i, pushTemplateImageUtils.getCachedImage$notificationbuilder_phoneRelease(str));
        return true;
    }

    public static final boolean setBundledImage(RemoteViews remoteViews, String str, int i) {
        Intrinsics.checkNotNullParameter(remoteViews, "<this>");
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        Integer numValueOf = applicationContext != null ? Integer.valueOf(AppResourceExtensionsKt.getIconWithResourceName(applicationContext, str)) : null;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Unable to find a bundled image with name " + str + ", image will not be applied.", new Object[0]);
            remoteViews.setViewVisibility(i, 8);
            return false;
        }
        remoteViews.setImageViewResource(i, numValueOf.intValue());
        return true;
    }
}
