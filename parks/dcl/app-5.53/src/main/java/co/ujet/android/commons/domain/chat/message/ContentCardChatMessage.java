package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B?\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ContentCardChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "contentCards", "", "Lco/ujet/android/commons/domain/chat/ContentCard;", "memberIdentity", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;J)V", "getContentCards", "()Ljava/util/List;", "getMemberIdentity", "()Ljava/lang/String;", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContentCardChatMessage extends ChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ContentCard> contentCards;
    private final String memberIdentity;

    public /* synthetic */ ContentCardChatMessage(int i, String str, Date date, List list, String str2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, list, str2, j);
    }

    public final List<ContentCard> getContentCards() {
        return this.contentCards;
    }

    public final String getMemberIdentity() {
        return this.memberIdentity;
    }

    private ContentCardChatMessage(int i, String str, Date date, List<ContentCard> list, String str2, long j) {
        super(i, str, date, j);
        this.contentCards = list;
        this.memberIdentity = str2;
    }

    /* JADX INFO: compiled from: ContentCardChatMessage.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ContentCardChatMessage$Companion;", "", "()V", "createSent", "Lco/ujet/android/commons/domain/chat/message/ContentCardChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "contentCards", "", "Lco/ujet/android/commons/domain/chat/ContentCard;", "memberIdentity", "messageIndex", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ContentCardChatMessage createSent(int localId, String sid, Date timestamp, List<ContentCard> contentCards, String memberIdentity, long messageIndex) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(contentCards, "contentCards");
            Intrinsics.checkNotNullParameter(memberIdentity, "memberIdentity");
            return new ContentCardChatMessage(localId, sid, timestamp, contentCards, memberIdentity, messageIndex, null);
        }
    }
}
