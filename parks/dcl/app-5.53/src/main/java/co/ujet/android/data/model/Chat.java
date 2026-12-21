package co.ujet.android.data.model;

import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.data.constant.ChatStatus;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lco/ujet/android/data/model/Chat;", "Lco/ujet/android/data/model/Communication;", "", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "statusText", "channelSid", "timeoutAt", "providerType", "providerChannelId", "region", "", "postSessionOptInRequired", "postSessionRequired", "postSessionTransferStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "Ljava/lang/String;", "u", "()Ljava/lang/String;", "r", "s", "Ljava/lang/Boolean;", "o", "()Ljava/lang/Boolean;", "p", "q", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nChat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chat.kt\nco/ujet/android/data/model/Chat\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final /* data */ class Chat extends Communication {
    public final String a;
    public final String b;

    @SerializedName("channel_sid")
    private final String channelSid;

    @SerializedName("post_session_opt_in_required")
    private final Boolean postSessionOptInRequired;

    @SerializedName("post_session_required")
    private final Boolean postSessionRequired;

    @SerializedName("post_session_transfer_status")
    private final String postSessionTransferStatus;

    @SerializedName("provider_channel_id")
    private final String providerChannelId;

    @SerializedName("provider_type")
    private final String providerType;

    @SerializedName("region")
    private final String region;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private String status;

    @SerializedName("status_text")
    private final String statusText;

    @SerializedName("timeout_at")
    private final String timeoutAt;

    @Keep
    public Chat() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public final void a(String str) {
        this.status = str;
    }

    @Override // co.ujet.android.data.model.Communication
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Chat)) {
            return false;
        }
        String strN = n();
        Chat chat = (Chat) obj;
        String strN2 = chat.n();
        return getId() == chat.getId() && t() == chat.t() && (((strN == null || strN.length() == 0) && (strN2 == null || strN2.length() == 0)) || !(strN == null || strN.length() == 0 || !Intrinsics.areEqual(strN, strN2))) && (((getAgent() == null && chat.getAgent() == null) || Intrinsics.areEqual(getAgent(), chat.getAgent())) && Intrinsics.areEqual(this.providerType, chat.providerType));
    }

    public final int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.channelSid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timeoutAt;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.providerType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.providerChannelId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.region;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.postSessionOptInRequired;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.postSessionRequired;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.postSessionTransferStatus;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    @Override // co.ujet.android.data.model.Communication
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final String n() {
        String str = this.providerChannelId;
        return str == null ? this.channelSid : str;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getPostSessionOptInRequired() {
        return this.postSessionOptInRequired;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getPostSessionRequired() {
        return this.postSessionRequired;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getPostSessionTransferStatus() {
        return this.postSessionTransferStatus;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public final ChatStatus t() {
        ChatStatus chatStatus;
        String str = this.status;
        if (str != null) {
            Intrinsics.checkNotNullParameter(str, "key");
            ChatStatus[] chatStatusArrValues = ChatStatus.values();
            int length = chatStatusArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    chatStatus = null;
                    break;
                }
                chatStatus = chatStatusArrValues[i];
                if (Intrinsics.areEqual(chatStatus.a, str)) {
                    break;
                }
                i++;
            }
            if (chatStatus != null) {
                return chatStatus;
            }
        }
        return ChatStatus.Queued;
    }

    public final String toString() {
        return "Chat(status=" + this.status + ", statusText=" + this.statusText + ", channelSid=" + this.channelSid + ", timeoutAt=" + this.timeoutAt + ", providerType=" + this.providerType + ", providerChannelId=" + this.providerChannelId + ", region=" + this.region + ", postSessionOptInRequired=" + this.postSessionOptInRequired + ", postSessionRequired=" + this.postSessionRequired + ", postSessionTransferStatus=" + this.postSessionTransferStatus + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getStatusText() {
        return this.statusText;
    }

    public final boolean v() {
        String str = this.timeoutAt;
        return !(str == null || str.length() == 0);
    }

    @Keep
    public Chat(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, String str8) {
        this.status = str;
        this.statusText = str2;
        this.channelSid = str3;
        this.timeoutAt = str4;
        this.providerType = str5;
        this.providerChannelId = str6;
        this.region = str7;
        this.postSessionOptInRequired = bool;
        this.postSessionRequired = bool2;
        this.postSessionTransferStatus = str8;
        this.a = "chats";
        this.b = "chat";
    }

    public /* synthetic */ Chat(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : str8);
    }
}
