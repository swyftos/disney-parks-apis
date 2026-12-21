package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.MediaFile;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndUserDocumentChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB/\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0011"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/EndUserDocumentChatMessage;", "Lco/ujet/android/commons/domain/chat/message/DocumentChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "uploadMedia", "Lco/ujet/android/commons/domain/MediaFile;", "(ILjava/util/Date;Lco/ujet/android/commons/domain/MediaFile;)V", "sid", "", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;J)V", "messageByEndUser", "", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EndUserDocumentChatMessage extends DocumentChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ EndUserDocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, mediaFile, j);
    }

    public /* synthetic */ EndUserDocumentChatMessage(int i, Date date, MediaFile mediaFile, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, date, mediaFile);
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    public boolean messageByEndUser() {
        return true;
    }

    private EndUserDocumentChatMessage(int i, Date date, MediaFile mediaFile) {
        super(i, date, mediaFile);
    }

    private EndUserDocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, long j) {
        super(i, str, date, mediaFile, j);
    }

    /* JADX INFO: compiled from: EndUserDocumentChatMessage.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ.\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/EndUserDocumentChatMessage$Companion;", "", "()V", "createPending", "Lco/ujet/android/commons/domain/chat/message/EndUserDocumentChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFile", "Lco/ujet/android/commons/domain/MediaFile;", "createSent", "sid", "", "messageIndex", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EndUserDocumentChatMessage createPending(int localId, Date timestamp, MediaFile mediaFile) {
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            return new EndUserDocumentChatMessage(localId, timestamp, mediaFile, null);
        }

        public final EndUserDocumentChatMessage createSent(int localId, String sid, Date timestamp, MediaFile mediaFile, long messageIndex) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            return new EndUserDocumentChatMessage(localId, sid, timestamp, mediaFile, messageIndex, null);
        }
    }
}
