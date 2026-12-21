package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.SendableChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000b"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ServerMessage;", "Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "messageId", "", "localId", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "(IILjava/util/Date;)V", "Ljava/lang/Integer;", "toJson", "Lorg/json/JSONObject;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ServerMessage extends SendableChatMessage {
    private Integer messageId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerMessage(int i, int i2, Date date) {
        super(i2, date);
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.messageId = Integer.valueOf(i);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "server_message");
            jSONObject.put("visibility", "task_virtual_agent");
            jSONObject.put("message_id", this.messageId);
            return jSONObject;
        } catch (JSONException e) {
            getLogger().w(e, "failed convert task va message to json", new Object[0]);
            return jSONObject;
        }
    }
}
