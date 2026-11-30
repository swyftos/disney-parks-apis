package co.ujet.android.service.call;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import co.ujet.android.R;
import co.ujet.android.app.common.UjetNotificationManager;
import co.ujet.android.data.call.InCallState;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/service/call/CallNotificationManager;", "Lco/ujet/android/app/common/UjetNotificationManager;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallNotificationManager extends UjetNotificationManager {
    public final UjetCallService d;
    public boolean e;
    public final CallNotificationManager$stickyNotificationReceiver$1 f;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lco/ujet/android/service/call/CallNotificationManager$Companion;", "", "", "CALL_NOTIFICATION_ID", "I", "CALL_STICKY_NOTIFICATION_ID", "", "INTERNAL_BROADCAST_MUTE", "Ljava/lang/String;", "INTERNAL_BROADCAST_SPEAKER", "UJET_CALL_IN_PROGRESS_CHANNEL", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v2, types: [co.ujet.android.service.call.CallNotificationManager$stickyNotificationReceiver$1] */
    public CallNotificationManager(UjetCallService service) {
        super(service);
        Intrinsics.checkNotNullParameter(service, "service");
        this.d = service;
        a("ujet_call_channel", R.string.ujet_common_call, 3);
        this.f = new BroadcastReceiver() { // from class: co.ujet.android.service.call.CallNotificationManager$stickyNotificationReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("b_mute_internal", intent.getAction())) {
                    UjetCallService ujetCallService = this.a.d;
                    InCallState inCallState = ujetCallService.h;
                    inCallState.b = !inCallState.b;
                    ujetCallService.k();
                    return;
                }
                if (Intrinsics.areEqual("b_speaker_internal", intent.getAction())) {
                    UjetCallService ujetCallService2 = this.a.d;
                    InCallState inCallState2 = ujetCallService2.h;
                    inCallState2.c = !inCallState2.c;
                    ujetCallService2.l();
                }
            }
        };
    }

    public final Notification b(String str) {
        NotificationCompat.Builder category = a("ujet_call_channel").setContentText(str).setPriority(2).setVisibility(1).setOngoing(true).setSmallIcon(R.drawable.ujet_ic_call_white_img).setCategory("call");
        Intrinsics.checkNotNullExpressionValue(category, "createNotificationCompat…tification.CATEGORY_CALL)");
        int i = Build.VERSION.SDK_INT >= 31 ? 201326592 : 134217728;
        category.addAction(R.drawable.ujet_ic_mute_img, this.d.getString(R.string.ujet_incall_mute), PendingIntent.getBroadcast(this.c, 1, new Intent("b_mute_internal"), i));
        category.addAction(R.drawable.ujet_ic_volume_img, this.d.getString(R.string.ujet_incall_speaker), PendingIntent.getBroadcast(this.c, 2, new Intent("b_speaker_internal"), i));
        category.setContentIntent(a(100012));
        Notification notificationBuild = category.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "builder.build()");
        return notificationBuild;
    }

    public final void c(String contentText) {
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        if (this.e) {
            return;
        }
        Notification notificationB = b(contentText);
        int i = Build.VERSION.SDK_INT;
        UjetCallService ujetCallService = this.d;
        if (i > 33) {
            ujetCallService.startForeground(100012, notificationB, 128);
        } else {
            ujetCallService.startForeground(100012, notificationB);
        }
        Logger.d("Start CallService as a foreground", new Object[0]);
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("b_mute_internal");
            intentFilter.addAction("b_speaker_internal");
            if (i > 33) {
                this.c.registerReceiver(this.f, intentFilter, 4);
            } else {
                this.c.registerReceiver(this.f, intentFilter);
            }
        } catch (IllegalArgumentException unused) {
        }
        this.e = true;
    }
}
