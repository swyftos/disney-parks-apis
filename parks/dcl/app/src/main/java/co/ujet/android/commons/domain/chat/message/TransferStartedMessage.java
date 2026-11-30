package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransferStartedMessage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/TransferStartedMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", "timestamp", "Ljava/util/Date;", "message", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;J)V", "getMessage", "()Ljava/lang/String;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TransferStartedMessage extends ChatMessage {
    private final String message;

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferStartedMessage(int i, String sid, Date timestamp, String message, long j) {
        super(i, sid, timestamp, j);
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }
}
