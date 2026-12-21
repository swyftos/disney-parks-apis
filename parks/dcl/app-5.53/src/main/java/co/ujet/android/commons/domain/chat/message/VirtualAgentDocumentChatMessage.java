package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.agent.VirtualAgent;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAgentDocumentChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/VirtualAgentDocumentChatMessage;", "Lco/ujet/android/commons/domain/chat/message/DocumentChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "uploadMedia", "Lco/ujet/android/commons/domain/MediaFile;", "virtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Lco/ujet/android/commons/domain/MediaFile;Lco/ujet/android/commons/domain/agent/VirtualAgent;J)V", "agentName", "getAgentName", "()Ljava/lang/String;", "setAgentName", "(Ljava/lang/String;)V", "getAgentAvatarUrl", "getSenderAgent", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VirtualAgentDocumentChatMessage extends DocumentChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String agentName;
    private final VirtualAgent virtualAgent;

    public /* synthetic */ VirtualAgentDocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, VirtualAgent virtualAgent, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, mediaFile, virtualAgent, j);
    }

    private VirtualAgentDocumentChatMessage(int i, String str, Date date, MediaFile mediaFile, VirtualAgent virtualAgent, long j) {
        super(i, str, date, mediaFile, j);
        this.virtualAgent = virtualAgent;
        this.agentName = virtualAgent != null ? virtualAgent.getDisplayName() : null;
    }

    public final String getAgentAvatarUrl() {
        VirtualAgent virtualAgent = this.virtualAgent;
        if (virtualAgent != null) {
            return virtualAgent.getAvatarUrl();
        }
        return null;
    }

    public final String getAgentName() {
        return this.agentName;
    }

    public final void setAgentName(String str) {
        this.agentName = str;
    }

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    /* JADX INFO: renamed from: getSenderAgent, reason: from getter */
    public VirtualAgent getVirtualAgent() {
        return this.virtualAgent;
    }

    /* JADX INFO: compiled from: VirtualAgentDocumentChatMessage.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/VirtualAgentDocumentChatMessage$Companion;", "", "()V", "createSent", "Lco/ujet/android/commons/domain/chat/message/VirtualAgentDocumentChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFile", "Lco/ujet/android/commons/domain/MediaFile;", "virtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "messageIndex", "", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VirtualAgentDocumentChatMessage createSent(int localId, String sid, Date timestamp, MediaFile mediaFile, VirtualAgent virtualAgent, long messageIndex) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
            return new VirtualAgentDocumentChatMessage(localId, sid, timestamp, mediaFile, virtualAgent, messageIndex, null);
        }
    }
}
