package co.ujet.android.commons.domain.chat.message;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickReplyButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/DeflectToVirtualAgentButton;", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "title", "", "escalationId", "", "(Ljava/lang/String;I)V", "getEscalationId", "()I", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DeflectToVirtualAgentButton extends QuickReplyButton {
    private final int escalationId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeflectToVirtualAgentButton(String str, int i) {
        super(str, null, null, 6, null);
        Intrinsics.checkNotNullParameter(str, "title");
        this.escalationId = i;
    }

    public final int getEscalationId() {
        return this.escalationId;
    }
}
