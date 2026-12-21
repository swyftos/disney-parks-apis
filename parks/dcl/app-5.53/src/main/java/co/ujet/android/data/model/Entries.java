package co.ujet.android.data.model;

import androidx.annotation.Keep;
import co.ujet.android.commons.domain.chat.message.ChatMessageContent;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lco/ujet/android/data/model/Entries;", "", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;", "body", "", "role", "Lco/ujet/android/data/model/UserData;", "userData", "<init>", "(Ljava/lang/Long;Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;Ljava/lang/String;Lco/ujet/android/data/model/UserData;)V", "Ljava/lang/Long;", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;", "a", "()Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;", "setBody", "(Lco/ujet/android/commons/domain/chat/message/ChatMessageContent;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setRole", "(Ljava/lang/String;)V", "Lco/ujet/android/data/model/UserData;", "d", "()Lco/ujet/android/data/model/UserData;", "setUserData", "(Lco/ujet/android/data/model/UserData;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class Entries {

    @SerializedName("body")
    private ChatMessageContent body;

    @SerializedName("role")
    private String role;

    @SerializedName(AssuranceConstants.AssuranceEventKeys.TIMESTAMP)
    private Long timestamp;

    @SerializedName("user_data")
    private UserData userData;

    @Keep
    public Entries() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ChatMessageContent getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final UserData getUserData() {
        return this.userData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entries)) {
            return false;
        }
        Entries entries = (Entries) obj;
        return Intrinsics.areEqual(this.timestamp, entries.timestamp) && Intrinsics.areEqual(this.body, entries.body) && Intrinsics.areEqual(this.role, entries.role) && Intrinsics.areEqual(this.userData, entries.userData);
    }

    public final int hashCode() {
        Long l = this.timestamp;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ChatMessageContent chatMessageContent = this.body;
        int iHashCode2 = (iHashCode + (chatMessageContent == null ? 0 : chatMessageContent.hashCode())) * 31;
        String str = this.role;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UserData userData = this.userData;
        return iHashCode3 + (userData != null ? userData.hashCode() : 0);
    }

    public final String toString() {
        return "Entries(timestamp=" + this.timestamp + ", body=" + this.body + ", role=" + this.role + ", userData=" + this.userData + ")";
    }

    @Keep
    public Entries(Long l, ChatMessageContent chatMessageContent, String str, UserData userData) {
        this.timestamp = l;
        this.body = chatMessageContent;
        this.role = str;
        this.userData = userData;
    }

    public /* synthetic */ Entries(Long l, ChatMessageContent chatMessageContent, String str, UserData userData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : chatMessageContent, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : userData);
    }
}
