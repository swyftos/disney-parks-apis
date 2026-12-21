package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.agent.VirtualAgent;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VirtualAgentQuickReplyChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001BK\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\n\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0002\u001a\u001b¨\u0006\u001c"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/VirtualAgentQuickReplyChatMessage;", "Lco/ujet/android/commons/domain/chat/message/VirtualAgentChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "body", "quickReplyButtons", "", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "virtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/List;Lco/ujet/android/commons/domain/agent/VirtualAgent;J)V", "getQuickReplyButtons", "()Ljava/util/List;", "quickReplyButtonsVisible", "", "getQuickReplyButtonsVisible", "()Z", "setQuickReplyButtonsVisible", "(Z)V", "getSenderAgent", "Lco/ujet/android/commons/domain/chat/message/VirtualAgentQuickReplyButtonsChatMessage;", "Lco/ujet/android/commons/domain/chat/message/VirtualAgentQuickReplyListChatMessage;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class VirtualAgentQuickReplyChatMessage extends VirtualAgentChatMessage {
    private final List<QuickReplyButton> quickReplyButtons;
    private boolean quickReplyButtonsVisible;
    private final VirtualAgent virtualAgent;

    public /* synthetic */ VirtualAgentQuickReplyChatMessage(int i, String str, Date date, String str2, List list, VirtualAgent virtualAgent, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, str2, list, virtualAgent, j);
    }

    public final List<QuickReplyButton> getQuickReplyButtons() {
        return this.quickReplyButtons;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private VirtualAgentQuickReplyChatMessage(int i, String str, Date date, String str2, List<? extends QuickReplyButton> list, VirtualAgent virtualAgent, long j) {
        super(i, str, date, str2, virtualAgent, j, false, 64, null);
        this.quickReplyButtons = list;
        this.virtualAgent = virtualAgent;
        this.quickReplyButtonsVisible = true;
    }

    public final boolean getQuickReplyButtonsVisible() {
        return this.quickReplyButtonsVisible;
    }

    public final void setQuickReplyButtonsVisible(boolean z) {
        this.quickReplyButtonsVisible = z;
    }

    @Override // co.ujet.android.commons.domain.chat.message.VirtualAgentChatMessage, co.ujet.android.commons.domain.chat.message.base.ChatMessage
    /* JADX INFO: renamed from: getSenderAgent, reason: from getter */
    public VirtualAgent getVirtualAgent() {
        return this.virtualAgent;
    }
}
