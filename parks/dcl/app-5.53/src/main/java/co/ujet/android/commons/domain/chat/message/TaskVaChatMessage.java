package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: TaskVaChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/TaskVaChatMessage;", "", "()V", "id", "", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "participantId", "getParticipantId", "taskVaId", "getTaskVaId", "taskVaMessageContent", "Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;", "getTaskVaMessageContent", "()Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TaskVaChatMessage {

    @SerializedName("id")
    private final Integer id;

    @SerializedName("participant_id")
    private final Integer participantId;

    @SerializedName("task_va_id")
    private final Integer taskVaId;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.CONTENT)
    private final ChatMessageContent taskVaMessageContent;

    public final Integer getTaskVaId() {
        return this.taskVaId;
    }

    public final Integer getParticipantId() {
        return this.participantId;
    }

    public final Integer getId() {
        return this.id;
    }

    public final ChatMessageContent getTaskVaMessageContent() {
        return this.taskVaMessageContent;
    }
}
