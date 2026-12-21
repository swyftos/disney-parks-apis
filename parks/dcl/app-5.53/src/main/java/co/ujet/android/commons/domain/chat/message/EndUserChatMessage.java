package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EndUserChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B!\b\u0012\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB1\b\u0012\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/EndUserChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "message", "", "(ILjava/util/Date;Ljava/lang/String;)V", "sid", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;J)V", "<set-?>", "getMessage", "()Ljava/lang/String;", "messageByEndUser", "", "toJson", "Lorg/json/JSONObject;", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EndUserChatMessage extends SendableChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String message;

    public /* synthetic */ EndUserChatMessage(int i, String str, Date date, String str2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, str2, j);
    }

    public /* synthetic */ EndUserChatMessage(int i, Date date, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, date, str);
    }

    @JvmStatic
    public static final EndUserChatMessage createPending(int i, Date date, String str) {
        return INSTANCE.createPending(i, date, str);
    }

    @JvmStatic
    public static final EndUserChatMessage createSent(int i, String str, Date date, String str2, long j) {
        return INSTANCE.createSent(i, str, date, str2, j);
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    public boolean messageByEndUser() {
        return true;
    }

    public final String getMessage() {
        return this.message;
    }

    private EndUserChatMessage(int i, Date date, String str) {
        super(i, date);
        this.message = str;
    }

    private EndUserChatMessage(int i, String str, Date date, String str2, long j) {
        super(i, str, date, j);
        this.message = str2;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", MessagingConstants.ContentCard.UIKeys.TEXT);
            jSONObject.put("local_id", getLocalId());
            jSONObject.put(MessagingConstants.ContentCard.UIKeys.CONTENT, this.message);
            return jSONObject;
        } catch (JSONException e) {
            getLogger().w(e, "failed convert end user message to json", new Object[0]);
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: EndUserChatMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J0\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/EndUserChatMessage$Companion;", "", "()V", "createPending", "Lco/ujet/android/commons/domain/chat/message/EndUserChatMessage;", "localId", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "message", "", "createSent", "sid", "messageIndex", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final EndUserChatMessage createPending(int localId, Date timestamp, String message) {
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(message, "message");
            return new EndUserChatMessage(localId, timestamp, message, null);
        }

        @JvmStatic
        public final EndUserChatMessage createSent(int localId, String sid, Date timestamp, String message, long messageIndex) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(message, "message");
            return new EndUserChatMessage(localId, sid, timestamp, message, messageIndex, null);
        }
    }
}
