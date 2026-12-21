package co.ujet.android.commons.domain.chat.message;

import co.ujet.android.commons.libs.uson.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatButtonMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/ChatButtonMessage;", "Ljava/io/Serializable;", "title", "", "action", "link", "eventParams", "Ljava/util/HashMap;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "getAction", "()Ljava/lang/String;", "getEventParams", "()Ljava/util/HashMap;", "getLink", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ChatButtonMessage implements Serializable {

    @SerializedName("action")
    private final String action;

    @SerializedName("event_params")
    private final HashMap<String, Object> eventParams;

    @SerializedName("link")
    private final String link;

    @SerializedName("title")
    private final String title;

    public ChatButtonMessage() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatButtonMessage copy$default(ChatButtonMessage chatButtonMessage, String str, String str2, String str3, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatButtonMessage.title;
        }
        if ((i & 2) != 0) {
            str2 = chatButtonMessage.action;
        }
        if ((i & 4) != 0) {
            str3 = chatButtonMessage.link;
        }
        if ((i & 8) != 0) {
            map = chatButtonMessage.eventParams;
        }
        return chatButtonMessage.copy(str, str2, str3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public final HashMap<String, Object> component4() {
        return this.eventParams;
    }

    public final ChatButtonMessage copy(String title, String action, String link, HashMap<String, Object> eventParams) {
        return new ChatButtonMessage(title, action, link, eventParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatButtonMessage)) {
            return false;
        }
        ChatButtonMessage chatButtonMessage = (ChatButtonMessage) other;
        return Intrinsics.areEqual(this.title, chatButtonMessage.title) && Intrinsics.areEqual(this.action, chatButtonMessage.action) && Intrinsics.areEqual(this.link, chatButtonMessage.link) && Intrinsics.areEqual(this.eventParams, chatButtonMessage.eventParams);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HashMap<String, Object> map = this.eventParams;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ChatButtonMessage(title=" + this.title + ", action=" + this.action + ", link=" + this.link + ", eventParams=" + this.eventParams + ")";
    }

    public ChatButtonMessage(String str, String str2, String str3, HashMap<String, Object> map) {
        this.title = str;
        this.action = str2;
        this.link = str3;
        this.eventParams = map;
    }

    public /* synthetic */ ChatButtonMessage(String str, String str2, String str3, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getLink() {
        return this.link;
    }

    public final HashMap<String, Object> getEventParams() {
        return this.eventParams;
    }
}
