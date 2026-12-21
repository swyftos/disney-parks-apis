package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import co.ujet.android.commons.util.Preconditions;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u001f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB/\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rB9\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/MediaChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFile", "Lco/ujet/android/commons/domain/MediaFile;", "(ILjava/util/Date;Lco/ujet/android/commons/domain/MediaFile;)V", "sid", "", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;J)V", "groupMessageId", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;JLjava/lang/Integer;)V", "getMediaFile", "()Lco/ujet/android/commons/domain/MediaFile;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MediaChatMessage extends SendableChatMessage {
    private final MediaFile mediaFile;

    public final MediaFile getMediaFile() {
        return this.mediaFile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChatMessage(int i, Date date, MediaFile mediaFile) {
        super(i, date);
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Object objCheckNotNull = Preconditions.checkNotNull(mediaFile);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(mediaFile)");
        this.mediaFile = (MediaFile) objCheckNotNull;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChatMessage(int i, String str, Date date, MediaFile mediaFile, long j) {
        super(i, str, date, j);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Object objCheckNotNull = Preconditions.checkNotNull(mediaFile);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(mediaFile)");
        this.mediaFile = (MediaFile) objCheckNotNull;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChatMessage(int i, String str, Date date, MediaFile mediaFile, long j, Integer num) {
        super(i, str, date, j, num);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        Object objCheckNotNull = Preconditions.checkNotNull(mediaFile);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(mediaFile)");
        this.mediaFile = (MediaFile) objCheckNotNull;
    }
}
