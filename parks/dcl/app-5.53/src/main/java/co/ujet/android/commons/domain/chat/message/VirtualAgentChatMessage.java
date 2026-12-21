package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.agent.VirtualAgent;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAgentChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0017\u001a\u00020\u0005J\n\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0015R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/VirtualAgentChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "message", "virtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "messageIndex", "", "isMarkDownSupported", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;Lco/ujet/android/commons/domain/agent/VirtualAgent;JZ)V", "agentName", "getAgentName", "()Ljava/lang/String;", "setAgentName", "(Ljava/lang/String;)V", "()Z", "getAgentAvatarUrl", "getMessage", "getSenderAgent", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class VirtualAgentChatMessage extends ChatMessage {
    private String agentName;
    private final boolean isMarkDownSupported;
    private final String message;
    private final VirtualAgent virtualAgent;

    public /* synthetic */ VirtualAgentChatMessage(int i, String str, Date date, String str2, VirtualAgent virtualAgent, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, str2, virtualAgent, j, (i2 & 64) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: isMarkDownSupported, reason: from getter */
    public final boolean getIsMarkDownSupported() {
        return this.isMarkDownSupported;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualAgentChatMessage(int i, String str, Date date, String str2, VirtualAgent virtualAgent, long j, boolean z) {
        super(i, str, date, j);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        this.message = str2;
        this.virtualAgent = virtualAgent;
        this.isMarkDownSupported = z;
        this.agentName = virtualAgent != null ? virtualAgent.getDisplayName() : null;
    }

    public final String getMessage() {
        String str = this.message;
        return str == null ? "" : str;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final void setAgentName(String str) {
        this.agentName = str;
    }

    public final String getAgentAvatarUrl() {
        VirtualAgent virtualAgent = this.virtualAgent;
        if (virtualAgent != null) {
            return virtualAgent.getAvatarUrl();
        }
        return null;
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    /* JADX INFO: renamed from: getSenderAgent, reason: from getter */
    public VirtualAgent getVirtualAgent() {
        return this.virtualAgent;
    }
}
