package co.ujet.android.commons.domain.chat.message;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickReplyButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/DeflectToEmailButton;", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "title", "", "deflectionType", "menuPath", "escalationId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getDeflectionType", "()Ljava/lang/String;", "getEscalationId", "()I", "getMenuPath", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DeflectToEmailButton extends QuickReplyButton {
    private final String deflectionType;
    private final int escalationId;
    private final String menuPath;

    public final String getDeflectionType() {
        return this.deflectionType;
    }

    public final String getMenuPath() {
        return this.menuPath;
    }

    public final int getEscalationId() {
        return this.escalationId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeflectToEmailButton(String str, String str2, String str3, int i) {
        super(str, null, null, 6, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "deflectionType");
        this.deflectionType = str2;
        this.menuPath = str3;
        this.escalationId = i;
    }
}
