package com.adobe.marketing.mobile.campaignclassic.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationManagerCompat;
import ed.a;
import ed.b;
import ed.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "a", "Ljava/lang/String;", "SELF_TAG", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CampaignClassicPushBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String SELF_TAG = "CampaignClassicPushBroadcastReceiver";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null || action.length() == 0) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        String stringExtra = intent.getStringExtra("adb_tag");
        if (stringExtra == null || stringExtra.length() == 0) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Ignoring notification action " + action + " since tag is null or empty", new Object[0]);
            return;
        }
        try {
            switch (action.hashCode()) {
                case -1458945299:
                    if (action.equals("remind_clicked")) {
                        i.a(intent, CampaignClassicPushBroadcastReceiver.class);
                        return;
                    }
                    return;
                case -1037590429:
                    if (!action.equals("manual_right")) {
                        return;
                    }
                    break;
                case -310747936:
                    if (!action.equals("manual_left")) {
                        return;
                    }
                    break;
                case -219227180:
                    if (!action.equals("thumbnail_clicked")) {
                        return;
                    }
                    break;
                case 141897279:
                    if (!action.equals("scheduled_notification_broadcast")) {
                        return;
                    }
                    break;
                case 284878518:
                    if (!action.equals("input_received")) {
                        return;
                    }
                    break;
                case 464414034:
                    if (!action.equals("filmstrip_left")) {
                        return;
                    }
                    break;
                case 1065216451:
                    if (!action.equals("rating_icon_clicked")) {
                        return;
                    }
                    break;
                case 1184186411:
                    if (!action.equals("timer_expired")) {
                        return;
                    }
                    break;
                case 1517594161:
                    if (!action.equals("filmstrip_right")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            notificationManagerCompatFrom.notify(stringExtra.hashCode(), a.a(intent, CampaignClassicPushTrackerActivity.class, CampaignClassicPushBroadcastReceiver.class).build());
        } catch (b e) {
            t.b("CampaignClassicExtension", this.SELF_TAG, "Failed to create a push notification, a notification construction failed:" + e.getLocalizedMessage() + " exception occurred", new Object[0]);
        } catch (IllegalArgumentException e2) {
            t.b("CampaignClassicExtension", this.SELF_TAG, "Failed to create a push notification, an illegal argument exception occurred:" + e2.getLocalizedMessage() + " exception occurred", new Object[0]);
        }
    }
}
