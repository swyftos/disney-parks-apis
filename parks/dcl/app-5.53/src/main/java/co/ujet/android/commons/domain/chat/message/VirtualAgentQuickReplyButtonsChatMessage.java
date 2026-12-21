package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.agent.VirtualAgent;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAgentQuickReplyChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001BI\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/VirtualAgentQuickReplyButtonsChatMessage;", "Lco/ujet/android/commons/domain/chat/message/VirtualAgentQuickReplyChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "body", "quickReplyButtons", "", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "virtualAgent", "Lco/ujet/android/commons/domain/agent/VirtualAgent;", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/List;Lco/ujet/android/commons/domain/agent/VirtualAgent;J)V", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VirtualAgentQuickReplyButtonsChatMessage extends VirtualAgentQuickReplyChatMessage {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VirtualAgentQuickReplyButtonsChatMessage(int i, String str, Date date, String str2, List<? extends QuickReplyButton> list, VirtualAgent virtualAgent, long j) {
        super(i, str, date, str2, list, virtualAgent, j, null);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(list, "quickReplyButtons");
    }
}
