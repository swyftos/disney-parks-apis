package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SendableNotificationMessage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\tH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/SendableNotificationMessage;", "Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "localId", "", "timestamp", "Ljava/util/Date;", "event", "", "detail", "Lorg/json/JSONObject;", "(ILjava/util/Date;Ljava/lang/String;Lorg/json/JSONObject;)V", "toJson", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SendableNotificationMessage extends SendableChatMessage {
    private final JSONObject detail;
    private final String event;

    public /* synthetic */ SendableNotificationMessage(int i, Date date, String str, JSONObject jSONObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, date, str, (i2 & 8) != 0 ? null : jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendableNotificationMessage(int i, Date timestamp, String event, JSONObject jSONObject) {
        super(i, timestamp);
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.detail = jSONObject;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "noti");
            jSONObject.put("event", this.event);
            JSONObject jSONObject2 = this.detail;
            if (jSONObject2 == null) {
                return jSONObject;
            }
            jSONObject.put("detail", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            getLogger().w(e, "failed convert notification message to json", new Object[0]);
            return jSONObject;
        }
    }
}
