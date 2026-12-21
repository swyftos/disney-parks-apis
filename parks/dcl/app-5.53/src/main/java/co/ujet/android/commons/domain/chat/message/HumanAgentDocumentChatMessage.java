package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.agent.Agent;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HumanAgentDocumentChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BC\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u001a"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/HumanAgentDocumentChatMessage;", "Lco/ujet/android/commons/domain/chat/message/DocumentChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "uploadMedia", "Lco/ujet/android/commons/domain/MediaFile;", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "messageIndex", "", "groupMessageId", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;Lco/ujet/android/commons/domain/agent/Agent;JLjava/lang/Integer;)V", "agentAvatarUrl", "getAgentAvatarUrl", "()Ljava/lang/String;", "setAgentAvatarUrl", "(Ljava/lang/String;)V", "agentName", "getAgentName", "setAgentName", "getSenderAgent", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HumanAgentDocumentChatMessage extends DocumentChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Agent agent;
    private String agentAvatarUrl;
    private String agentName;

    public /* synthetic */ HumanAgentDocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, Agent agent, long j, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, mediaFile, agent, j, num);
    }

    private HumanAgentDocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, Agent agent, long j, Integer num) {
        super(i, str, date, mediaFile, j, num);
        this.agent = agent;
        this.agentAvatarUrl = agent != null ? agent.getAvatarUrl() : null;
        this.agentName = agent != null ? agent.getDisplayName() : null;
    }

    public final String getAgentAvatarUrl() {
        return this.agentAvatarUrl;
    }

    public final void setAgentAvatarUrl(String str) {
        this.agentAvatarUrl = str;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final void setAgentName(String str) {
        this.agentName = str;
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    /* JADX INFO: renamed from: getSenderAgent, reason: from getter */
    public Agent getAgent() {
        return this.agent;
    }

    /* JADX INFO: compiled from: HumanAgentDocumentChatMessage.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JG\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/HumanAgentDocumentChatMessage$Companion;", "", "()V", "createSent", "Lco/ujet/android/commons/domain/chat/message/HumanAgentDocumentChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFile", "Lco/ujet/android/commons/domain/MediaFile;", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "messageIndex", "", "groupMessageId", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;Lco/ujet/android/commons/domain/agent/Agent;JLjava/lang/Integer;)Lco/ujet/android/commons/domain/chat/message/HumanAgentDocumentChatMessage;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HumanAgentDocumentChatMessage createSent(int localId, String sid, Date timestamp, MediaFile mediaFile, Agent agent, long messageIndex, Integer groupMessageId) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            return new HumanAgentDocumentChatMessage(localId, sid, timestamp, mediaFile, agent, messageIndex, groupMessageId, null);
        }
    }
}
