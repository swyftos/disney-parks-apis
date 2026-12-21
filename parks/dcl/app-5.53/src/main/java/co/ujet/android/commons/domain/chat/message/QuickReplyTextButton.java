package co.ujet.android.commons.domain.chat.message;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickReplyButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/QuickReplyTextButton;", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "title", "", "(Ljava/lang/String;)V", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class QuickReplyTextButton extends QuickReplyButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickReplyTextButton(String str) {
        super(str, null, null, 6, null);
        Intrinsics.checkNotNullParameter(str, "title");
    }
}
