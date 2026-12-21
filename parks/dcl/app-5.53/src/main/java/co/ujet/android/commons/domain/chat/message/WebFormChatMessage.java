package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.WebForm;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebFormChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B9\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/WebFormChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "webForm", "Lco/ujet/android/commons/domain/chat/WebForm;", "memberIdentity", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/chat/WebForm;Ljava/lang/String;J)V", "getMemberIdentity", "()Ljava/lang/String;", "getWebForm", "()Lco/ujet/android/commons/domain/chat/WebForm;", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WebFormChatMessage extends ChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String memberIdentity;
    private final WebForm webForm;

    public /* synthetic */ WebFormChatMessage(int i, String str, Date date, WebForm webForm, String str2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, webForm, str2, j);
    }

    public final WebForm getWebForm() {
        return this.webForm;
    }

    public final String getMemberIdentity() {
        return this.memberIdentity;
    }

    private WebFormChatMessage(int i, String str, Date date, WebForm webForm, String str2, long j) {
        super(i, str, date, j);
        this.webForm = webForm;
        this.memberIdentity = str2;
    }

    /* JADX INFO: compiled from: WebFormChatMessage.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/WebFormChatMessage$Companion;", "", "()V", "createSent", "Lco/ujet/android/commons/domain/chat/message/WebFormChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "webForm", "Lco/ujet/android/commons/domain/chat/WebForm;", "memberIdentity", "messageIndex", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebFormChatMessage createSent(int localId, String sid, Date timestamp, WebForm webForm, String memberIdentity, long messageIndex) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(webForm, "webForm");
            Intrinsics.checkNotNullParameter(memberIdentity, "memberIdentity");
            return new WebFormChatMessage(localId, sid, timestamp, webForm, memberIdentity, messageIndex, null);
        }
    }
}
