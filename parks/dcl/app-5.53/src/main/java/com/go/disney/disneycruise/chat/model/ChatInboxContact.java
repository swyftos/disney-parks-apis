package com.go.disney.disneycruise.chat.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatInboxContact.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010/\u001a\u0004\b4\u00101\"\u0004\b5\u00103R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010!\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u0010$R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010!\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010$R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010$R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010$R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010!\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u0010$R\"\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010/\u001a\u0004\b@\u00101\"\u0004\bA\u00103R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010!\u001a\u0004\bB\u0010\u0019\"\u0004\bC\u0010$R\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010/\u001a\u0004\bD\u00101\"\u0004\bE\u00103R\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010/\u001a\u0004\bF\u00101\"\u0004\bG\u00103R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010!\u001a\u0004\bH\u0010\u0019\"\u0004\bI\u0010$R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\bJ\u0010\u0019\"\u0004\bK\u0010$¨\u0006L"}, d2 = {"Lcom/go/disney/disneycruise/chat/model/ChatInboxContact;", "Ljava/io/Serializable;", "", "chatId", "", "timestamp", "", "contactList", "", "contactBlocked", "coppaRestricted", "contactType", "contactStatus", "messageBody", "messageType", "messageStatus", "ownMessage", "conversationType", "chatConversationStatus", "guestPrimary", "workgroupId", "workgroupState", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChatId", "setChatId", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/util/List;", "getContactList", "()Ljava/util/List;", "setContactList", "(Ljava/util/List;)V", "Z", "getContactBlocked", "()Z", "setContactBlocked", "(Z)V", "getCoppaRestricted", "setCoppaRestricted", "getContactType", "setContactType", "getContactStatus", "setContactStatus", "getMessageBody", "setMessageBody", "getMessageType", "setMessageType", "getMessageStatus", "setMessageStatus", "getOwnMessage", "setOwnMessage", "getConversationType", "setConversationType", "getChatConversationStatus", "setChatConversationStatus", "getGuestPrimary", "setGuestPrimary", "getWorkgroupId", "setWorkgroupId", "getWorkgroupState", "setWorkgroupState", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ChatInboxContact implements Serializable {
    private boolean chatConversationStatus;
    private String chatId;
    private boolean contactBlocked;
    private List<String> contactList;
    private String contactStatus;
    private String contactType;
    private String conversationType;
    private boolean coppaRestricted;
    private boolean guestPrimary;
    private String messageBody;
    private String messageStatus;
    private String messageType;
    private boolean ownMessage;
    private Long timestamp;
    private String workgroupId;
    private String workgroupState;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatInboxContact)) {
            return false;
        }
        ChatInboxContact chatInboxContact = (ChatInboxContact) other;
        return Intrinsics.areEqual(this.chatId, chatInboxContact.chatId) && Intrinsics.areEqual(this.timestamp, chatInboxContact.timestamp) && Intrinsics.areEqual(this.contactList, chatInboxContact.contactList) && this.contactBlocked == chatInboxContact.contactBlocked && this.coppaRestricted == chatInboxContact.coppaRestricted && Intrinsics.areEqual(this.contactType, chatInboxContact.contactType) && Intrinsics.areEqual(this.contactStatus, chatInboxContact.contactStatus) && Intrinsics.areEqual(this.messageBody, chatInboxContact.messageBody) && Intrinsics.areEqual(this.messageType, chatInboxContact.messageType) && Intrinsics.areEqual(this.messageStatus, chatInboxContact.messageStatus) && this.ownMessage == chatInboxContact.ownMessage && Intrinsics.areEqual(this.conversationType, chatInboxContact.conversationType) && this.chatConversationStatus == chatInboxContact.chatConversationStatus && this.guestPrimary == chatInboxContact.guestPrimary && Intrinsics.areEqual(this.workgroupId, chatInboxContact.workgroupId) && Intrinsics.areEqual(this.workgroupState, chatInboxContact.workgroupState);
    }

    public int hashCode() {
        int iHashCode = this.chatId.hashCode() * 31;
        Long l = this.timestamp;
        int iHashCode2 = (((((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.contactList.hashCode()) * 31) + Boolean.hashCode(this.contactBlocked)) * 31) + Boolean.hashCode(this.coppaRestricted)) * 31) + this.contactType.hashCode()) * 31;
        String str = this.contactStatus;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.messageBody;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.messageType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.messageStatus;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.ownMessage)) * 31;
        String str5 = this.conversationType;
        int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.chatConversationStatus)) * 31) + Boolean.hashCode(this.guestPrimary)) * 31;
        String str6 = this.workgroupId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.workgroupState;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "ChatInboxContact(chatId=" + this.chatId + ", timestamp=" + this.timestamp + ", contactList=" + this.contactList + ", contactBlocked=" + this.contactBlocked + ", coppaRestricted=" + this.coppaRestricted + ", contactType=" + this.contactType + ", contactStatus=" + this.contactStatus + ", messageBody=" + this.messageBody + ", messageType=" + this.messageType + ", messageStatus=" + this.messageStatus + ", ownMessage=" + this.ownMessage + ", conversationType=" + this.conversationType + ", chatConversationStatus=" + this.chatConversationStatus + ", guestPrimary=" + this.guestPrimary + ", workgroupId=" + this.workgroupId + ", workgroupState=" + this.workgroupState + ")";
    }

    public ChatInboxContact(String str, Long l, List<String> list, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6, boolean z3, String str7, boolean z4, boolean z5, String str8, String str9) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        Intrinsics.checkNotNullParameter(list, "contactList");
        Intrinsics.checkNotNullParameter(str2, "contactType");
        this.chatId = str;
        this.timestamp = l;
        this.contactList = list;
        this.contactBlocked = z;
        this.coppaRestricted = z2;
        this.contactType = str2;
        this.contactStatus = str3;
        this.messageBody = str4;
        this.messageType = str5;
        this.messageStatus = str6;
        this.ownMessage = z3;
        this.conversationType = str7;
        this.chatConversationStatus = z4;
        this.guestPrimary = z5;
        this.workgroupId = str8;
        this.workgroupState = str9;
    }

    public /* synthetic */ ChatInboxContact(String str, Long l, List list, boolean z, boolean z2, String str2, String str3, String str4, String str5, String str6, boolean z3, String str7, boolean z4, boolean z5, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : l, list, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? true : z4, (i & 8192) != 0 ? false : z5, (i & 16384) != 0 ? null : str8, (i & 32768) != 0 ? null : str9);
    }

    public final String getChatId() {
        return this.chatId;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final List<String> getContactList() {
        return this.contactList;
    }

    public final void setContactList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contactList = list;
    }

    public final boolean getContactBlocked() {
        return this.contactBlocked;
    }

    public final boolean getCoppaRestricted() {
        return this.coppaRestricted;
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final String getContactStatus() {
        return this.contactStatus;
    }

    public final String getMessageBody() {
        return this.messageBody;
    }

    public final String getMessageStatus() {
        return this.messageStatus;
    }

    public final boolean getOwnMessage() {
        return this.ownMessage;
    }

    public final String getConversationType() {
        return this.conversationType;
    }

    public final boolean getChatConversationStatus() {
        return this.chatConversationStatus;
    }

    public final boolean getGuestPrimary() {
        return this.guestPrimary;
    }

    public final String getWorkgroupId() {
        return this.workgroupId;
    }

    public final String getWorkgroupState() {
        return this.workgroupState;
    }

    public final void setWorkgroupState(String str) {
        this.workgroupState = str;
    }
}
