package hd;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.RingtoneManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/app/NotificationManager;", "Landroid/content/Context;", "context", "Lid/a;", "template", "", "a", "(Landroid/app/NotificationManager;Landroid/content/Context;Lid/a;)Ljava/lang/String;", "notificationbuilder_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class c {
    @NotNull
    public static final String a(@NotNull NotificationManager notificationManager, @NotNull Context context, @NotNull id.a aVar) {
        String channelId;
        String str;
        Intrinsics.checkNotNullParameter(notificationManager, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "template");
        if (aVar.getIsFromIntent()) {
            channelId = "AEPSDKSilentPushChannel";
        } else {
            channelId = aVar.getChannelId();
            if (channelId == null) {
                channelId = "AEPSDKPushChannel";
            }
        }
        if (notificationManager.getNotificationChannel(channelId) != null) {
            t.e("PushTemplates", "NotificationManagerExtensions", "Using previously created notification channel: " + channelId + '.', new Object[0]);
            return channelId;
        }
        NotificationChannel notificationChannel = new NotificationChannel(channelId, aVar.getIsFromIntent() ? "Silent Notifications" : "General Notifications", aVar.l());
        if (aVar.getIsFromIntent()) {
            notificationChannel.setSound(null, null);
        } else {
            String sound = aVar.getSound();
            notificationChannel.setSound((sound == null || sound.length() == 0) ? RingtoneManager.getDefaultUri(2) : a.c(context, aVar.getSound()), null);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Creating a new notification channel with ID: ");
        sb2.append(aVar.getChannelId());
        sb2.append(". ");
        String sound2 = aVar.getSound();
        if (sound2 == null || sound2.length() == 0) {
            str = "and default sound.";
        } else {
            str = "and custom sound: " + aVar.getSound() + '.';
        }
        sb2.append(str);
        t.e("PushTemplates", "NotificationManagerExtensions", sb2.toString(), new Object[0]);
        notificationManager.createNotificationChannel(notificationChannel);
        return channelId;
    }
}
