package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatEndedMessage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bB?\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ChatEndedMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "timestamp", "Ljava/util/Date;", "timeout", "", "message", "", "hideEndChatButtonView", "(ILjava/util/Date;ZLjava/lang/String;Z)V", "sid", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;ZLjava/lang/String;JZ)V", "getHideEndChatButtonView", "()Z", "isDownloadTranscriptButtonVisible", "setDownloadTranscriptButtonVisible", "(Z)V", "isTimeout", "getMessage", "()Ljava/lang/String;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChatEndedMessage extends ChatMessage {
    private final boolean hideEndChatButtonView;
    private boolean isDownloadTranscriptButtonVisible;
    private final boolean isTimeout;
    private final String message;

    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: isTimeout, reason: from getter */
    public final boolean getIsTimeout() {
        return this.isTimeout;
    }

    public final boolean getHideEndChatButtonView() {
        return this.hideEndChatButtonView;
    }

    /* JADX INFO: renamed from: isDownloadTranscriptButtonVisible, reason: from getter */
    public final boolean getIsDownloadTranscriptButtonVisible() {
        return this.isDownloadTranscriptButtonVisible;
    }

    public final void setDownloadTranscriptButtonVisible(boolean z) {
        this.isDownloadTranscriptButtonVisible = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatEndedMessage(int i, Date timestamp, boolean z, String message, boolean z2) {
        super(i, timestamp);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(message, "message");
        this.isDownloadTranscriptButtonVisible = true;
        this.isTimeout = z;
        this.message = message;
        this.hideEndChatButtonView = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatEndedMessage(int i, String sid, Date timestamp, boolean z, String message, long j, boolean z2) {
        super(i, sid, timestamp, j);
        Intrinsics.checkNotNullParameter(sid, "sid");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(message, "message");
        this.isDownloadTranscriptButtonVisible = true;
        this.isTimeout = z;
        this.message = message;
        this.hideEndChatButtonView = z2;
    }
}
