package com.adobe.marketing.mobile.campaignclassic.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.notificationbuilder.NotificationBuilder;
import com.adobe.marketing.mobile.notificationbuilder.NotificationConstructionFailedException;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.notificationbuilder.RemindLaterHandler;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CampaignClassicPushBroadcastReceiver.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "SELF_TAG", "", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class CampaignClassicPushBroadcastReceiver extends BroadcastReceiver {
    private final String SELF_TAG = "CampaignClassicPushBroadcastReceiver";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        String str = action;
        if (str == null || str.length() == 0) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        String stringExtra = intent.getStringExtra(PushTemplateConstants.PushPayloadKeys.TAG);
        String str2 = stringExtra;
        if (str2 == null || str2.length() == 0) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "Ignoring notification action " + action + " since tag is null or empty", new Object[0]);
            return;
        }
        try {
            switch (action.hashCode()) {
                case -1458945299:
                    if (action.equals(PushTemplateConstants.IntentActions.REMIND_LATER_CLICKED)) {
                        RemindLaterHandler.handleRemindIntent(intent, CampaignClassicPushBroadcastReceiver.class);
                        return;
                    }
                    return;
                case -1037590429:
                    if (!action.equals(PushTemplateConstants.IntentActions.MANUAL_CAROUSEL_RIGHT_CLICKED)) {
                        return;
                    }
                    break;
                case -310747936:
                    if (!action.equals(PushTemplateConstants.IntentActions.MANUAL_CAROUSEL_LEFT_CLICKED)) {
                        return;
                    }
                    break;
                case -219227180:
                    if (!action.equals(PushTemplateConstants.IntentActions.CATALOG_THUMBNAIL_CLICKED)) {
                        return;
                    }
                    break;
                case 141897279:
                    if (!action.equals(PushTemplateConstants.IntentActions.SCHEDULED_NOTIFICATION_BROADCAST)) {
                        return;
                    }
                    break;
                case 284878518:
                    if (!action.equals(PushTemplateConstants.IntentActions.INPUT_RECEIVED)) {
                        return;
                    }
                    break;
                case 464414034:
                    if (!action.equals(PushTemplateConstants.IntentActions.FILMSTRIP_LEFT_CLICKED)) {
                        return;
                    }
                    break;
                case 1065216451:
                    if (!action.equals(PushTemplateConstants.IntentActions.RATING_ICON_CLICKED)) {
                        return;
                    }
                    break;
                case 1184186411:
                    if (!action.equals(PushTemplateConstants.IntentActions.TIMER_EXPIRED)) {
                        return;
                    }
                    break;
                case 1517594161:
                    if (!action.equals(PushTemplateConstants.IntentActions.FILMSTRIP_RIGHT_CLICKED)) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            notificationManagerCompatFrom.notify(stringExtra.hashCode(), NotificationBuilder.constructNotificationBuilder(intent, (Class<? extends Activity>) CampaignClassicPushTrackerActivity.class, (Class<? extends BroadcastReceiver>) CampaignClassicPushBroadcastReceiver.class).build());
        } catch (NotificationConstructionFailedException e) {
            Log.error("CampaignClassicExtension", this.SELF_TAG, "Failed to create a push notification, a notification construction failed:" + e.getLocalizedMessage() + " exception occurred", new Object[0]);
        } catch (IllegalArgumentException e2) {
            Log.error("CampaignClassicExtension", this.SELF_TAG, "Failed to create a push notification, an illegal argument exception occurred:" + e2.getLocalizedMessage() + " exception occurred", new Object[0]);
        }
    }
}
