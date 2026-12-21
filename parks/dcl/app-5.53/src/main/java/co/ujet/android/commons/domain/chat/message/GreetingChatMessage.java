package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.domain.chat.message.base.ChatMessage;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GreetingChatMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/GreetingChatMessage;", "Lco/ujet/android/commons/domain/chat/message/base/ChatMessage;", "localId", "", "sid", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Ljava/util/Date;", "message", "messageIndex", "", "userRole", "isMarkDownSupported", "", "(ILjava/lang/String;Ljava/util/Date;Ljava/lang/String;JLjava/lang/String;Z)V", "()Z", "getMessage", "()Ljava/lang/String;", "getUserRole", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GreetingChatMessage extends ChatMessage {
    private final boolean isMarkDownSupported;
    private final String message;
    private final String userRole;

    public final String getMessage() {
        return this.message;
    }

    public /* synthetic */ GreetingChatMessage(int i, String str, Date date, String str2, long j, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, date, str2, j, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? false : z);
    }

    public final String getUserRole() {
        return this.userRole;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GreetingChatMessage(int i, String str, Date date, String str2, long j, String str3, boolean z) {
        super(i, str, date, j);
        Intrinsics.checkNotNullParameter(str, "sid");
        Intrinsics.checkNotNullParameter(date, AssuranceConstants.AssuranceEventKeys.TIMESTAMP);
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "userRole");
        this.message = str2;
        this.userRole = str3;
        this.isMarkDownSupported = z;
    }

    /* JADX INFO: renamed from: isMarkDownSupported, reason: from getter */
    public final boolean getIsMarkDownSupported() {
        return this.isMarkDownSupported;
    }
}
