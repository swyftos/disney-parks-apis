package com.adobe.marketing.mobile.notificationbuilder.internal.extensions;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.internal.PendingIntentUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils;
import com.adobe.marketing.mobile.notificationbuilder.internal.templates.BasicPushTemplate;
import com.adobe.marketing.mobile.services.Log;
import com.disney.myaulanimobile_goo.OreFirebaseMessagingService;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationCompatBuilderExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a@\u0010\u0006\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000\u001a*\u0010\u0012\u001a\u00020\u0007*\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0000\u001aD\u0010\u0016\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000\u001a&\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000bH\u0000\u001a(\u0010\u001b\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0016\u0010\u001e\u001a\u00020\u001f*\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u001e\u0010!\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"SELF_TAG", "", "isValidIcon", "", "icon", "", "addActionButtons", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "trackerActivityClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "actionButtons", "", "Lcom/adobe/marketing/mobile/notificationbuilder/internal/templates/BasicPushTemplate$ActionButton;", "intentExtras", "Landroid/os/Bundle;", "setLargeIcon", "imageUrl", "title", OreFirebaseMessagingService.BODY_TEXT, "setNotificationClickAction", PushTemplateConstants.TrackingKeys.ACTION_URI, "actionType", "Lcom/adobe/marketing/mobile/notificationbuilder/PushTemplateConstants$ActionType;", "setNotificationDeleteAction", "setSmallIcon", "smallIcon", OTUXParamsKeys.OT_UX_ICON_COLOR, "setSmallIconColor", "", "iconColorHex", "setSound", "customSound", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NotificationCompatBuilderExtensionsKt {
    private static final String SELF_TAG = "RemoteViewExtensions";

    private static final boolean isValidIcon(int i) {
        return i > 0;
    }

    public static final NotificationCompat.Builder setSmallIcon(NotificationCompat.Builder builder, Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int iconWithResourceName = AppResourceExtensionsKt.getIconWithResourceName(context, str);
        int smallIconResourceID = MobileCore.getSmallIconResourceID();
        if (!isValidIcon(iconWithResourceName)) {
            if (isValidIcon(smallIconResourceID)) {
                iconWithResourceName = smallIconResourceID;
            } else {
                iconWithResourceName = AppResourceExtensionsKt.getDefaultAppIcon(context);
                if (!isValidIcon(iconWithResourceName)) {
                    Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "No valid small icon found. Notification will not be displayed.", new Object[0]);
                    return builder;
                }
            }
        }
        builder.setSmallIcon(iconWithResourceName);
        setSmallIconColor(builder, str2);
        return builder;
    }

    private static final void setSmallIconColor(NotificationCompat.Builder builder, String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Empty icon color hex string found, custom color will not be applied to the notification icon.", new Object[0]);
            return;
        }
        try {
            builder.setColorized(true).setColor(Color.parseColor("#" + str));
        } catch (IllegalArgumentException unused) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Unrecognized hex string passed to Color.parseColor(), custom color will not be applied to the notification icon.", new Object[0]);
        }
    }

    public static final NotificationCompat.Builder setSound(NotificationCompat.Builder builder, Context context, String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "No custom sound found in the push template, using the default notification sound.", new Object[0]);
            builder.setSound(RingtoneManager.getDefaultUri(2));
            return builder;
        }
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Setting sound from bundle named " + str + '.', new Object[0]);
        builder.setSound(AppResourceExtensionsKt.getSoundUriForResourceName(context, str));
        return builder;
    }

    public static final NotificationCompat.Builder setLargeIcon(NotificationCompat.Builder builder, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        String str4 = str;
        if (str4 == null || str4.length() == 0 || PushTemplateImageUtils.INSTANCE.cacheImages$notificationbuilder_phoneRelease(CollectionsKt.listOf(str)) == 0) {
            return builder;
        }
        Bitmap cachedImage$notificationbuilder_phoneRelease = PushTemplateImageUtils.INSTANCE.getCachedImage$notificationbuilder_phoneRelease(str);
        builder.setLargeIcon(cachedImage$notificationbuilder_phoneRelease);
        NotificationCompat.Style bigPictureStyle = new NotificationCompat.BigPictureStyle();
        bigPictureStyle.bigPicture(cachedImage$notificationbuilder_phoneRelease);
        bigPictureStyle.bigLargeIcon((Bitmap) null);
        bigPictureStyle.setBigContentTitle(str2);
        bigPictureStyle.setSummaryText(str3);
        builder.setStyle(bigPictureStyle);
        return builder;
    }

    public static final NotificationCompat.Builder setNotificationClickAction(NotificationCompat.Builder builder, Context context, Class<? extends Activity> cls, String str, PushTemplateConstants.ActionType actionType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        builder.setContentIntent(PendingIntentUtils.INSTANCE.createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(context, cls, str, null, actionType, bundle));
        return builder;
    }

    public static final NotificationCompat.Builder setNotificationDeleteAction(NotificationCompat.Builder builder, Context context, Class<? extends Activity> cls) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(PushTemplateConstants.NotificationAction.DISMISSED);
        if (cls != null) {
            intent.setClass(context.getApplicationContext(), cls);
        }
        intent.setFlags(536870912);
        builder.setDeleteIntent(PendingIntent.getActivity(context, new Random().nextInt(), intent, 201326592));
        return builder;
    }

    public static final NotificationCompat.Builder addActionButtons(NotificationCompat.Builder builder, Context context, Class<? extends Activity> cls, List<BasicPushTemplate.ActionButton> list, Bundle bundle) {
        Context context2;
        Class<? extends Activity> cls2;
        Bundle bundle2;
        PendingIntent pendingIntentCreatePendingIntentForTrackerActivity$notificationbuilder_phoneRelease;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        List<BasicPushTemplate.ActionButton> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            for (BasicPushTemplate.ActionButton actionButton : list) {
                if (actionButton.getType() == PushTemplateConstants.ActionType.DEEPLINK || actionButton.getType() == PushTemplateConstants.ActionType.WEBURL) {
                    context2 = context;
                    cls2 = cls;
                    bundle2 = bundle;
                    pendingIntentCreatePendingIntentForTrackerActivity$notificationbuilder_phoneRelease = PendingIntentUtils.INSTANCE.createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(context2, cls2, actionButton.getLink(), actionButton.getLabel(), actionButton.getType(), bundle2);
                } else {
                    Context context3 = context;
                    Class<? extends Activity> cls3 = cls;
                    Bundle bundle3 = bundle;
                    pendingIntentCreatePendingIntentForTrackerActivity$notificationbuilder_phoneRelease = PendingIntentUtils.INSTANCE.createPendingIntentForTrackerActivity$notificationbuilder_phoneRelease(context3, cls3, null, actionButton.getLabel(), actionButton.getType(), bundle3);
                    context2 = context3;
                    cls2 = cls3;
                    bundle2 = bundle3;
                }
                builder.addAction(0, actionButton.getLabel(), pendingIntentCreatePendingIntentForTrackerActivity$notificationbuilder_phoneRelease);
                context = context2;
                cls = cls2;
                bundle = bundle2;
            }
        }
        return builder;
    }
}
