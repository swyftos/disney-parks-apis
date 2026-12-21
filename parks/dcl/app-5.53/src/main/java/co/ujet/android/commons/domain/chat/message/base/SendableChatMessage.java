package co.ujet.android.commons.domain.chat.message.base;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SendableChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB1\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eB\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/base/SendableChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "()V", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "messageIndex", "", "(ILjava/lang/String;Ljava/util/Date;J)V", "groupMessageId", "(ILjava/lang/String;Ljava/util/Date;JLjava/lang/Integer;)V", "(ILjava/util/Date;)V", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class SendableChatMessage extends ChatMessage implements co.ujet.android.modulemanager.entrypoints.chat.ChatMessage {
    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatMessage
    public HashMap<String, Object> toMap() {
        return co.ujet.android.modulemanager.entrypoints.chat.ChatMessage.DefaultImpls.toMap(this);
    }

    public SendableChatMessage() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendableChatMessage(int i, String str, Date date, long j) {
        super(i, str, date, j);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendableChatMessage(int i, String str, Date date, long j, Integer num) {
        super(i, str, date, j, num);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendableChatMessage(int i, Date date) {
        super(i, date);
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
    }
}
