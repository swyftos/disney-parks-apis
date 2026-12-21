package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HumanAgentChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0006\u0010\u001f\u001a\u00020\u0005J\n\u0010 \u001a\u0004\u0018\u00010\nH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001eR\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/HumanAgentChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "message", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "messageIndex", "", "groupMessageId", "isMarkDownSupported", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;Lco/ujet/android/commons/domain/agent/Agent;JLjava/lang/Integer;Z)V", "agentAvatarUrl", "getAgentAvatarUrl", "()Ljava/lang/String;", "setAgentAvatarUrl", "(Ljava/lang/String;)V", "agentId", "getAgentId", "()I", "setAgentId", "(I)V", "agentName", "getAgentName", "setAgentName", "()Z", "getMessage", "getSenderAgent", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HumanAgentChatMessage extends ChatMessage {
    private final Agent agent;
    private String agentAvatarUrl;
    private int agentId;
    private String agentName;
    private final boolean isMarkDownSupported;
    private final String message;

    public /* synthetic */ HumanAgentChatMessage(int i, String str, Date date, String str2, Agent agent, long j, Integer num, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, str2, agent, j, num, (i2 & 128) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: isMarkDownSupported, reason: from getter */
    public final boolean getIsMarkDownSupported() {
        return this.isMarkDownSupported;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HumanAgentChatMessage(int i, String str, Date date, String str2, Agent agent, long j, Integer num, boolean z) {
        super(i, str, date, j, num);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.message = str2;
        this.agent = agent;
        this.isMarkDownSupported = z;
        this.agentId = agent != null ? agent.getId() : 0;
        this.agentName = agent != null ? agent.getDisplayName() : null;
        this.agentAvatarUrl = agent != null ? agent.getAvatarUrl() : null;
    }

    public final int getAgentId() {
        return this.agentId;
    }

    public final void setAgentId(int i) {
        this.agentId = i;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final void setAgentName(String str) {
        this.agentName = str;
    }

    public final String getAgentAvatarUrl() {
        return this.agentAvatarUrl;
    }

    public final void setAgentAvatarUrl(String str) {
        this.agentAvatarUrl = str;
    }

    public final String getMessage() {
        String str = this.message;
        return str == null ? "" : str;
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    /* JADX INFO: renamed from: getSenderAgent, reason: from getter */
    public Agent getAgent() {
        return this.agent;
    }
}
