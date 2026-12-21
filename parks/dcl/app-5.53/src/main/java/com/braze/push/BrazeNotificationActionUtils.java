package com.braze.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.braze.Braze;
import com.braze.Constants;
import com.braze.IBrazeDeeplinkHandler;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.support.BrazeLogger;
import com.braze.support.IntentUtils;
import com.braze.ui.BrazeDeeplinkHandler;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BrazeNotificationActionUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J \u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¨\u0006\u0014"}, d2 = {"Lcom/braze/push/BrazeNotificationActionUtils;", "", "()V", "addNotificationAction", "", "notificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "payload", "Lcom/braze/models/push/BrazeNotificationPayload;", "actionButton", "Lcom/braze/models/push/BrazeNotificationPayload$ActionButton;", "addNotificationActions", "handleNotificationActionClicked", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "logNotificationActionClicked", "actionType", "", "android-sdk-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BrazeNotificationActionUtils {
    public static final BrazeNotificationActionUtils INSTANCE = new BrazeNotificationActionUtils();

    private BrazeNotificationActionUtils() {
    }

    @JvmStatic
    public static final void addNotificationActions(NotificationCompat.Builder notificationBuilder, BrazeNotificationPayload payload) {
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (payload.getContext() == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationActions.1
                public final String invoke() {
                    return "Context cannot be null when adding notification buttons.";
                }
            }, 3, (Object) null);
            return;
        }
        List<BrazeNotificationPayload.ActionButton> actionButtons = payload.getActionButtons();
        if (actionButtons.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, INSTANCE, (BrazeLogger.Priority) null, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationActions.2
                public final String invoke() {
                    return "No action buttons present. Not adding notification actions";
                }
            }, 3, (Object) null);
            return;
        }
        for (final BrazeNotificationPayload.ActionButton actionButton : actionButtons) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeNotificationActionUtils brazeNotificationActionUtils = INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, brazeNotificationActionUtils, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationActions.3
                {
                    super(0);
                }

                public final String invoke() {
                    return "Adding action button: " + actionButton;
                }
            }, 2, (Object) null);
            brazeNotificationActionUtils.addNotificationAction(notificationBuilder, payload, actionButton);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098 A[Catch: Exception -> 0x00d6, TryCatch #0 {Exception -> 0x00d6, blocks: (B:3:0x000f, B:5:0x0017, B:8:0x001f, B:10:0x002e, B:18:0x0045, B:29:0x0062, B:32:0x006e, B:34:0x0074, B:36:0x007b, B:38:0x0088, B:40:0x008e, B:42:0x009b, B:44:0x00a9, B:46:0x00ad, B:41:0x0098, B:21:0x004e, B:24:0x0057, B:26:0x005b, B:48:0x00ba, B:50:0x00c7), top: B:55:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9 A[Catch: Exception -> 0x00d6, TryCatch #0 {Exception -> 0x00d6, blocks: (B:3:0x000f, B:5:0x0017, B:8:0x001f, B:10:0x002e, B:18:0x0045, B:29:0x0062, B:32:0x006e, B:34:0x0074, B:36:0x007b, B:38:0x0088, B:40:0x008e, B:42:0x009b, B:44:0x00a9, B:46:0x00ad, B:41:0x0098, B:21:0x004e, B:24:0x0057, B:26:0x005b, B:48:0x00ba, B:50:0x00c7), top: B:55:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad A[Catch: Exception -> 0x00d6, TryCatch #0 {Exception -> 0x00d6, blocks: (B:3:0x000f, B:5:0x0017, B:8:0x001f, B:10:0x002e, B:18:0x0045, B:29:0x0062, B:32:0x006e, B:34:0x0074, B:36:0x007b, B:38:0x0088, B:40:0x008e, B:42:0x009b, B:44:0x00a9, B:46:0x00ad, B:41:0x0098, B:21:0x004e, B:24:0x0057, B:26:0x005b, B:48:0x00ba, B:50:0x00c7), top: B:55:0x000f }] */
    @JvmStatic
    public static final void handleNotificationActionClicked(Context context, Intent intent) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            String stringExtra = intent.getStringExtra(Constants.BRAZE_ACTION_TYPE_KEY);
            if (stringExtra != null && !StringsKt.isBlank(stringExtra)) {
                int intExtra = intent.getIntExtra(Constants.BRAZE_PUSH_NOTIFICATION_ID, -1);
                BrazeNotificationActionUtils brazeNotificationActionUtils = INSTANCE;
                brazeNotificationActionUtils.logNotificationActionClicked(context, intent, stringExtra);
                if (stringExtra != null) {
                    int iHashCode = stringExtra.hashCode();
                    if (iHashCode == -1424488370) {
                        if (!stringExtra.equals(Constants.BRAZE_PUSH_ACTION_TYPE_URI)) {
                        }
                        BrazeNotificationUtils.cancelNotification(context, intExtra);
                        if (!Intrinsics.areEqual(stringExtra, Constants.BRAZE_PUSH_ACTION_TYPE_URI)) {
                            intent.removeExtra("uri");
                        } else {
                            intent.removeExtra("uri");
                        }
                        BrazeNotificationUtils.sendNotificationOpenedBroadcast(context, intent);
                        if (new BrazeConfigurationProvider(context).getDoesHandlePushDeepLinksAutomatically()) {
                            BrazeNotificationUtils.routeUserWithNotificationOpenedIntent(context, intent);
                            return;
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, brazeNotificationActionUtils, BrazeLogger.Priority.I, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.handleNotificationActionClicked.2
                                public final String invoke() {
                                    return "Not handling deep links automatically, skipping deep link handling";
                                }
                            }, 2, (Object) null);
                            return;
                        }
                    }
                    if (iHashCode != -1209677674) {
                        if (iHashCode == -1209647192 && stringExtra.equals(Constants.BRAZE_PUSH_ACTION_TYPE_OPEN)) {
                            BrazeNotificationUtils.cancelNotification(context, intExtra);
                            if (!Intrinsics.areEqual(stringExtra, Constants.BRAZE_PUSH_ACTION_TYPE_URI) && (extras = intent.getExtras()) != null && extras.containsKey(Constants.BRAZE_ACTION_URI_KEY)) {
                                intent.putExtra("uri", intent.getStringExtra(Constants.BRAZE_ACTION_URI_KEY));
                                Bundle extras2 = intent.getExtras();
                                if (extras2 != null && extras2.containsKey(Constants.BRAZE_ACTION_USE_WEBVIEW_KEY)) {
                                    intent.putExtra(Constants.BRAZE_PUSH_OPEN_URI_IN_WEBVIEW_KEY, intent.getStringExtra(Constants.BRAZE_ACTION_USE_WEBVIEW_KEY));
                                }
                            } else {
                                intent.removeExtra("uri");
                            }
                            BrazeNotificationUtils.sendNotificationOpenedBroadcast(context, intent);
                            if (new BrazeConfigurationProvider(context).getDoesHandlePushDeepLinksAutomatically()) {
                                BrazeNotificationUtils.routeUserWithNotificationOpenedIntent(context, intent);
                                return;
                            } else {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, brazeNotificationActionUtils, BrazeLogger.Priority.I, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.handleNotificationActionClicked.2
                                    public final String invoke() {
                                        return "Not handling deep links automatically, skipping deep link handling";
                                    }
                                }, 2, (Object) null);
                                return;
                            }
                        }
                    } else if (stringExtra.equals(Constants.BRAZE_PUSH_ACTION_TYPE_NONE)) {
                        BrazeNotificationUtils.cancelNotification(context, intExtra);
                        return;
                    }
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, brazeNotificationActionUtils, BrazeLogger.Priority.W, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.handleNotificationActionClicked.3
                    public final String invoke() {
                        return "Unknown notification action button clicked. Doing nothing.";
                    }
                }, 2, (Object) null);
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, INSTANCE, BrazeLogger.Priority.W, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.handleNotificationActionClicked.1
                public final String invoke() {
                    return "Notification action button type was blank or null. Doing nothing.";
                }
            }, 2, (Object) null);
        } catch (Exception e) {
            BrazeLogger.INSTANCE.brazelog(INSTANCE, BrazeLogger.Priority.E, e, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.handleNotificationActionClicked.4
                public final String invoke() {
                    return "Caught exception while handling notification action button click.";
                }
            });
        }
    }

    public final void addNotificationAction(NotificationCompat.Builder notificationBuilder, BrazeNotificationPayload payload, BrazeNotificationPayload.ActionButton actionButton) {
        PendingIntent activity;
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(actionButton, "actionButton");
        Context context = payload.getContext();
        if (context == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationAction.1
                public final String invoke() {
                    return "Cannot add notification action with null context from payload";
                }
            }, 3, (Object) null);
            return;
        }
        final Bundle bundle = new Bundle(payload.getNotificationExtras());
        actionButton.putIntoBundle(bundle);
        final String type = actionButton.getType();
        int immutablePendingIntentFlags = 134217728 | IntentUtils.getImmutablePendingIntentFlags();
        if (Intrinsics.areEqual(Constants.BRAZE_PUSH_ACTION_TYPE_NONE, type)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationAction.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Adding notification action with type: " + type + "Setting intent class to notification receiver: " + BrazeNotificationUtils.getNotificationReceiverClass();
                }
            }, 2, (Object) null);
            Intent intent = new Intent(Constants.BRAZE_ACTION_CLICKED_ACTION).setClass(context, BrazeNotificationUtils.getNotificationReceiverClass());
            Intrinsics.checkNotNullExpressionValue(intent, "Intent(Constants.BRAZE_A…ceiverClass\n            )");
            intent.putExtras(bundle);
            activity = PendingIntent.getBroadcast(context, IntentUtils.getRequestCode(), intent, immutablePendingIntentFlags);
            Intrinsics.checkNotNullExpressionValue(activity, "getBroadcast(\n          …IntentFlags\n            )");
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationAction.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final String invoke() {
                    return "Adding notification action with type: " + type + " Setting intent class to trampoline activity";
                }
            }, 2, (Object) null);
            Intent intent2 = new Intent(Constants.BRAZE_ACTION_CLICKED_ACTION).setClass(context, NotificationTrampolineActivity.class);
            Intrinsics.checkNotNullExpressionValue(intent2, "Intent(Constants.BRAZE_A…lineActivity::class.java)");
            intent2.setFlags(intent2.getFlags() | BrazeDeeplinkHandler.INSTANCE.getInstance().getIntentFlags(IBrazeDeeplinkHandler.IntentFlagPurpose.NOTIFICATION_ACTION_WITH_DEEPLINK));
            intent2.putExtras(bundle);
            activity = PendingIntent.getActivity(context, IntentUtils.getRequestCode(), intent2, immutablePendingIntentFlags);
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(\n           …IntentFlags\n            )");
        }
        NotificationCompat.Action.Builder builder = new NotificationCompat.Action.Builder(0, actionButton.getText(), activity);
        builder.addExtras(new Bundle(bundle));
        notificationBuilder.addAction(builder.build());
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.BrazeNotificationActionUtils.addNotificationAction.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final String invoke() {
                return "Added action with bundle: " + bundle;
            }
        }, 2, (Object) null);
    }

    public final void logNotificationActionClicked(Context context, Intent intent, String actionType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Braze.INSTANCE.getInstance(context).logPushNotificationActionClicked(intent.getStringExtra(Constants.BRAZE_PUSH_CAMPAIGN_ID_KEY), intent.getStringExtra(Constants.BRAZE_ACTION_ID_KEY), actionType);
    }
}
