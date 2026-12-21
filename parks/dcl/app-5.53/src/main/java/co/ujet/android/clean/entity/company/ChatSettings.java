package co.ujet.android.clean.entity.company;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lco/ujet/android/clean/entity/company/ChatSettings;", "", "", "emailTranscripts", "messagePreview", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEmailTranscripts", "()Ljava/lang/Boolean;", "a", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ChatSettings {

    @SerializedName("email_transcripts")
    private final Boolean emailTranscripts;

    @SerializedName("message_preview")
    private final Boolean messagePreview;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatSettings() {
        Boolean bool = null;
        this(bool, bool, 3, bool);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getMessagePreview() {
        return this.messagePreview;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatSettings)) {
            return false;
        }
        ChatSettings chatSettings = (ChatSettings) obj;
        return Intrinsics.areEqual(this.emailTranscripts, chatSettings.emailTranscripts) && Intrinsics.areEqual(this.messagePreview, chatSettings.messagePreview);
    }

    public final int hashCode() {
        Boolean bool = this.emailTranscripts;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.messagePreview;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "ChatSettings(emailTranscripts=" + this.emailTranscripts + ", messagePreview=" + this.messagePreview + ")";
    }

    public ChatSettings(Boolean bool, Boolean bool2) {
        this.emailTranscripts = bool;
        this.messagePreview = bool2;
    }

    public /* synthetic */ ChatSettings(Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2);
    }
}
