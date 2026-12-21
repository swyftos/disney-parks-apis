package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HumanAgentPhotoChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\u0018\u0000 $2\u00020\u0001:\u0001$B]\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\n\u0010#\u001a\u0004\u0018\u00010\rH\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/HumanAgentPhotoChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFiles", "Ljava/util/ArrayList;", "Lco/ujet/android/commons/domain/MediaFile;", "Lkotlin/collections/ArrayList;", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "messageIndex", "", "groupMessageId", "isVisible", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/util/ArrayList;Lco/ujet/android/commons/domain/agent/Agent;JLjava/lang/Integer;Z)V", "agentAvatarUrl", "getAgentAvatarUrl", "()Ljava/lang/String;", "setAgentAvatarUrl", "(Ljava/lang/String;)V", "agentName", "getAgentName", "setAgentName", "()Z", "setVisible", "(Z)V", "getMediaFiles", "()Ljava/util/ArrayList;", "setMediaFiles", "(Ljava/util/ArrayList;)V", "getSenderAgent", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HumanAgentPhotoChatMessage extends ChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Agent agent;
    private String agentAvatarUrl;
    private String agentName;
    private boolean isVisible;
    private ArrayList<MediaFile> mediaFiles;

    public /* synthetic */ HumanAgentPhotoChatMessage(int i, String str, Date date, ArrayList arrayList, Agent agent, long j, Integer num, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, arrayList, agent, j, num, z);
    }

    public final ArrayList<MediaFile> getMediaFiles() {
        return this.mediaFiles;
    }

    public final void setMediaFiles(ArrayList<MediaFile> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mediaFiles = arrayList;
    }

    /* JADX INFO: renamed from: isVisible, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }

    private HumanAgentPhotoChatMessage(int i, String str, Date date, ArrayList<MediaFile> arrayList, Agent agent, long j, Integer num, boolean z) {
        super(i, str, date, j, num);
        this.mediaFiles = arrayList;
        this.agent = agent;
        this.isVisible = z;
        this.agentName = agent != null ? agent.getDisplayName() : null;
        this.agentAvatarUrl = agent != null ? agent.getAvatarUrl() : null;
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

    @Override // co.ujet.android.commons.domain.chat.message.base.ChatMessage
    /* JADX INFO: renamed from: getSenderAgent, reason: from getter */
    public Agent getAgent() {
        return this.agent;
    }

    /* JADX INFO: compiled from: HumanAgentPhotoChatMessage.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Ja\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/HumanAgentPhotoChatMessage$Companion;", "", "()V", "createSent", "Lco/ujet/android/commons/domain/chat/message/HumanAgentPhotoChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "mediaFiles", "Ljava/util/ArrayList;", "Lco/ujet/android/commons/domain/MediaFile;", "Lkotlin/collections/ArrayList;", "agent", "Lco/ujet/android/commons/domain/agent/Agent;", "messageIndex", "", "groupMessageId", "isVisible", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/util/ArrayList;Lco/ujet/android/commons/domain/agent/Agent;JLjava/lang/Integer;Z)Lco/ujet/android/commons/domain/chat/message/HumanAgentPhotoChatMessage;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HumanAgentPhotoChatMessage createSent(int localId, String sid, Date timestamp, ArrayList<MediaFile> mediaFiles, Agent agent, long messageIndex, Integer groupMessageId, boolean isVisible) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(timestamp, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
            Intrinsics.checkNotNullParameter(mediaFiles, "mediaFiles");
            return new HumanAgentPhotoChatMessage(localId, sid, timestamp, mediaFiles, agent, messageIndex, groupMessageId, isVisible, null);
        }
    }
}
