package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDismissedChatMessage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ChatDismissedChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", "timestamp", "Ljava/util/Date;", "messageIndex", "", "status", "(ILjava/lang/String;Ljava/util/Date;JLjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChatDismissedChatMessage extends ChatMessage {
    private final String status;

    public final String getStatus() {
        return this.status;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatDismissedChatMessage(int i, String sid, Date timestamp, long j, String str) {
        super(i, sid, timestamp, j);
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.status = str;
    }
}
