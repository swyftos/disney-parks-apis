package co.ujet.android.ui.domain.json;

import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UjetStyles.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lco/ujet/android/ui/domain/json/UjetStyles;", "Ljava/io/Serializable;", "chat", "Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "(Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;)V", "getChat", "()Lco/ujet/android/modulemanager/common/ui/domain/ChatStyles;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UjetStyles implements Serializable {

    @SerializedName("chat")
    private final ChatStyles chat;

    /* JADX WARN: Illegal instructions before constructor call */
    public UjetStyles() {
        ChatStyles chatStyles = null;
        this(chatStyles, 1, chatStyles);
    }

    public static /* synthetic */ UjetStyles copy$default(UjetStyles ujetStyles, ChatStyles chatStyles, int i, Object obj) {
        if ((i & 1) != 0) {
            chatStyles = ujetStyles.chat;
        }
        return ujetStyles.copy(chatStyles);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatStyles getChat() {
        return this.chat;
    }

    public final UjetStyles copy(ChatStyles chat) {
        return new UjetStyles(chat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UjetStyles) && Intrinsics.areEqual(this.chat, ((UjetStyles) other).chat);
    }

    public int hashCode() {
        ChatStyles chatStyles = this.chat;
        if (chatStyles == null) {
            return 0;
        }
        return chatStyles.hashCode();
    }

    public String toString() {
        return "UjetStyles(chat=" + this.chat + ")";
    }

    public UjetStyles(ChatStyles chatStyles) {
        this.chat = chatStyles;
    }

    public /* synthetic */ UjetStyles(ChatStyles chatStyles, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : chatStyles);
    }

    public final ChatStyles getChat() {
        return this.chat;
    }
}
