package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransferFailedMessage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/TransferFailedMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "timestamp", "Ljava/util/Date;", "sid", "", "messageIndex", "", "(ILjava/util/Date;Ljava/lang/String;J)V", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TransferFailedMessage extends ChatMessage {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferFailedMessage(int i, Date timestamp, String sid, long j) {
        super(i, sid, timestamp, j);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(sid, "sid");
    }
}
