package co.ujet.android.service.chat;

import android.app.Notification;
import androidx.core.app.NotificationCompat;
import co.ujet.android.R;
import co.ujet.android.app.common.UjetNotificationManager;
import co.ujet.android.service.UjetChatService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/service/chat/ChatNotificationManager;", "Lco/ujet/android/app/common/UjetNotificationManager;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ChatNotificationManager extends UjetNotificationManager {
    public final UjetChatService d;
    public boolean e;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lco/ujet/android/service/chat/ChatNotificationManager$Companion;", "", "", "CHAT_NOTIFICATION_ID", "I", "CHAT_STICKY_NOTIFICATION_ID", "", "UJET_CHAT_IN_PROGRESS_CHANNEL", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatNotificationManager(UjetChatService ujetChatService) {
        super(ujetChatService);
        Intrinsics.checkNotNullParameter(ujetChatService, "service");
        this.d = ujetChatService;
        a("ujet_chat_channel", R.string.ujet_channel_menu_chat, 3);
    }

    public final void a() {
        b(100001);
        if (this.e) {
            this.d.stopForeground(true);
            this.e = false;
        }
    }

    public final void b() {
        if (this.e) {
            return;
        }
        String string = this.c.getString(R.string.ujet_chat_notification_sticky_ongoing_chat);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…tion_sticky_ongoing_chat)");
        NotificationCompat.Builder category = a("ujet_chat_channel").setContentText(string).setVisibility(1).setPriority(2).setSmallIcon(R.drawable.ujet_ic_chat_white_img).setOngoing(true).setContentIntent(a(100002)).setCategory("msg");
        Intrinsics.checkNotNullExpressionValue(category, "createNotificationCompat…ication.CATEGORY_MESSAGE)");
        Notification notificationBuild = category.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "builder.build()");
        this.d.startForeground(100002, notificationBuild, 512);
        this.e = true;
    }
}
