package com.go.disney.disneycruise.onboard.remote;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessagesStatusBody.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/remote/MessageStatus;", "", AnalyticsConstants.EVENT_ID, "", "sender", "receiver", "timestamp", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSender", "getReceiver", "getTimestamp", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MessageStatus {
    public static final String PN_RECEIVED = "PN_RECEIVED";
    public static final String PN_TAPPED = "PN_TAPPED";
    private final String id;
    private final String receiver;
    private final String sender;
    private final String status;
    private final String timestamp;

    public static /* synthetic */ MessageStatus copy$default(MessageStatus messageStatus, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageStatus.id;
        }
        if ((i & 2) != 0) {
            str2 = messageStatus.sender;
        }
        if ((i & 4) != 0) {
            str3 = messageStatus.receiver;
        }
        if ((i & 8) != 0) {
            str4 = messageStatus.timestamp;
        }
        if ((i & 16) != 0) {
            str5 = messageStatus.status;
        }
        String str6 = str5;
        String str7 = str3;
        return messageStatus.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReceiver() {
        return this.receiver;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final MessageStatus copy(String id, String sender, String receiver, String timestamp, String status) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(status, "status");
        return new MessageStatus(id, sender, receiver, timestamp, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageStatus)) {
            return false;
        }
        MessageStatus messageStatus = (MessageStatus) other;
        return Intrinsics.areEqual(this.id, messageStatus.id) && Intrinsics.areEqual(this.sender, messageStatus.sender) && Intrinsics.areEqual(this.receiver, messageStatus.receiver) && Intrinsics.areEqual(this.timestamp, messageStatus.timestamp) && Intrinsics.areEqual(this.status, messageStatus.status);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.sender.hashCode()) * 31) + this.receiver.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "MessageStatus(id=" + this.id + ", sender=" + this.sender + ", receiver=" + this.receiver + ", timestamp=" + this.timestamp + ", status=" + this.status + ")";
    }

    public MessageStatus(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
        Intrinsics.checkNotNullParameter(str2, "sender");
        Intrinsics.checkNotNullParameter(str3, "receiver");
        Intrinsics.checkNotNullParameter(str4, "timestamp");
        Intrinsics.checkNotNullParameter(str5, "status");
        this.id = str;
        this.sender = str2;
        this.receiver = str3;
        this.timestamp = str4;
        this.status = str5;
    }

    public final String getId() {
        return this.id;
    }

    public final String getReceiver() {
        return this.receiver;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }
}
