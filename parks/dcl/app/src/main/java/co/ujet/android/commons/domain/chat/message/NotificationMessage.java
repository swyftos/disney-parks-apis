package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationMessage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/NotificationMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", "timestamp", "Ljava/util/Date;", "message", "memberIdentity", "messageIndex", "", "isMarkDownSupported", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;JZ)V", "()Z", "getMemberIdentity", "()Ljava/lang/String;", "getMessage", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NotificationMessage extends ChatMessage {
    private final boolean isMarkDownSupported;
    private final String memberIdentity;
    private final String message;

    public /* synthetic */ NotificationMessage(int i, String str, Date date, String str2, String str3, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, str2, str3, j, (i2 & 64) != 0 ? false : z);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMemberIdentity() {
        return this.memberIdentity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationMessage(int i, String sid, Date timestamp, String message, String memberIdentity, long j, boolean z) {
        super(i, sid, timestamp, j);
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(memberIdentity, "memberIdentity");
        this.message = message;
        this.memberIdentity = memberIdentity;
        this.isMarkDownSupported = z;
    }

    /* JADX INFO: renamed from: isMarkDownSupported, reason: from getter */
    public final boolean getIsMarkDownSupported() {
        return this.isMarkDownSupported;
    }
}
