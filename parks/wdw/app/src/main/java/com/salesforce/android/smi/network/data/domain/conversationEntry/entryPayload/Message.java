package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006,-./01R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0005\"\u0004\b\u0015\u0010\u0016R&\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0005\"\u0004\b\u001f\u0010\u0016R\u001a\u0010 \u001a\u0004\u0018\u00010!X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R \u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+\u0082\u0001\u0006234567¨\u00068"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "", "id", "", "getId", "()Ljava/lang/String;", "inReplyToMessageId", "getInReplyToMessageId", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat;", "reply", "getReply", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "channelAddressIdentifier", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "routingAttributes", "", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "language", "getLanguage", "setLanguage", "isNewMessagingSession", "", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "context", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "ConversationEntryMessageType", "StaticContentMessage", "ChoicesMessage", "ChoicesResponseMessage", "FormMessage", "FormResponseMessage", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesResponseMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormResponseMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Message {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u001bR(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "id", "", "inReplyToMessageId", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat;", "reply", "channelAddressIdentifier", "routingAttributes", "", "", "language", "context", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getInReplyToMessageId", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat;", "getReply", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "getLanguage", "setLanguage", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "isNewMessagingSession", "", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChoicesMessage implements Message {

        @Nullable
        private String channelAddressIdentifier;

        @NotNull
        private final ChoicesFormat content;

        @Nullable
        private List<EntryPayload.SessionContextPayload> context;

        @NotNull
        private final String id;

        @Nullable
        private final String inReplyToMessageId;

        @Nullable
        private Boolean isNewMessagingSession;

        @Nullable
        private String language;

        @NotNull
        private final ConversationEntryMessageType messageType;

        @Nullable
        private final transient Message reply;

        @Nullable
        private Map<String, ? extends Object> routingAttributes;

        public ChoicesMessage(@NotNull String str, @Nullable String str2, @Json(name = "choices") @NotNull ChoicesFormat choicesFormat, @Nullable Message message, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable String str4, @Nullable List<EntryPayload.SessionContextPayload> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(choicesFormat, "content");
            this.id = str;
            this.inReplyToMessageId = str2;
            this.content = choicesFormat;
            this.reply = message;
            this.channelAddressIdentifier = str3;
            this.routingAttributes = map;
            this.language = str4;
            this.context = list;
            this.messageType = ConversationEntryMessageType.ChoicesMessage;
            this.isNewMessagingSession = Boolean.FALSE;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public List<EntryPayload.SessionContextPayload> getContext() {
            return this.context;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getInReplyToMessageId() {
            return this.inReplyToMessageId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getLanguage() {
            return this.language;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ConversationEntryMessageType getMessageType() {
            return this.messageType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Message getReply() {
            return this.reply;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Map<String, Object> getRoutingAttributes() {
            return this.routingAttributes;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        /* JADX INFO: renamed from: isNewMessagingSession, reason: from getter */
        public Boolean getIsNewMessagingSession() {
            return this.isNewMessagingSession;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setChannelAddressIdentifier(@Nullable String str) {
            this.channelAddressIdentifier = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setContext(@Nullable List<EntryPayload.SessionContextPayload> list) {
            this.context = list;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setLanguage(@Nullable String str) {
            this.language = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setNewMessagingSession(@Nullable Boolean bool) {
            this.isNewMessagingSession = bool;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
            this.routingAttributes = map;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ChoicesFormat getContent() {
            return this.content;
        }

        public /* synthetic */ ChoicesMessage(String str, String str2, ChoicesFormat choicesFormat, Message message, String str3, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, choicesFormat, (i & 8) != 0 ? null : message, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : list);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u001bR(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesResponseMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "id", "", "inReplyToMessageId", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat;", "reply", "channelAddressIdentifier", "routingAttributes", "", "", "language", "context", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getInReplyToMessageId", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesResponseFormat;", "getReply", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "getLanguage", "setLanguage", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "isNewMessagingSession", "", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ChoicesResponseMessage implements Message {

        @Nullable
        private String channelAddressIdentifier;

        @NotNull
        private final ChoicesResponseFormat content;

        @Nullable
        private List<EntryPayload.SessionContextPayload> context;

        @NotNull
        private final String id;

        @Nullable
        private final String inReplyToMessageId;

        @Nullable
        private Boolean isNewMessagingSession;

        @Nullable
        private String language;

        @NotNull
        private final ConversationEntryMessageType messageType;

        @Nullable
        private final transient Message reply;

        @Nullable
        private Map<String, ? extends Object> routingAttributes;

        public ChoicesResponseMessage(@NotNull String str, @Nullable String str2, @Json(name = "choicesResponse") @NotNull ChoicesResponseFormat choicesResponseFormat, @Nullable Message message, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable String str4, @Nullable List<EntryPayload.SessionContextPayload> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(choicesResponseFormat, "content");
            this.id = str;
            this.inReplyToMessageId = str2;
            this.content = choicesResponseFormat;
            this.reply = message;
            this.channelAddressIdentifier = str3;
            this.routingAttributes = map;
            this.language = str4;
            this.context = list;
            this.messageType = ConversationEntryMessageType.ChoicesResponseMessage;
            this.isNewMessagingSession = Boolean.FALSE;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public List<EntryPayload.SessionContextPayload> getContext() {
            return this.context;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getInReplyToMessageId() {
            return this.inReplyToMessageId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getLanguage() {
            return this.language;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ConversationEntryMessageType getMessageType() {
            return this.messageType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Message getReply() {
            return this.reply;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Map<String, Object> getRoutingAttributes() {
            return this.routingAttributes;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        /* JADX INFO: renamed from: isNewMessagingSession, reason: from getter */
        public Boolean getIsNewMessagingSession() {
            return this.isNewMessagingSession;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setChannelAddressIdentifier(@Nullable String str) {
            this.channelAddressIdentifier = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setContext(@Nullable List<EntryPayload.SessionContextPayload> list) {
            this.context = list;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setLanguage(@Nullable String str) {
            this.language = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setNewMessagingSession(@Nullable Boolean bool) {
            this.isNewMessagingSession = bool;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
            this.routingAttributes = map;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ChoicesResponseFormat getContent() {
            return this.content;
        }

        public /* synthetic */ ChoicesResponseMessage(String str, String str2, ChoicesResponseFormat choicesResponseFormat, Message message, String str3, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, choicesResponseFormat, (i & 8) != 0 ? null : message, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : list);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "", "<init>", "(Ljava/lang/String;I)V", "StaticContentMessage", "ChoicesMessage", "ChoicesResponseMessage", "FormMessage", "FormResponseMessage", "StreamingToken", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum ConversationEntryMessageType {
        StaticContentMessage,
        ChoicesMessage,
        ChoicesResponseMessage,
        FormMessage,
        FormResponseMessage,
        StreamingToken;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ConversationEntryMessageType> getEntries() {
            return $ENTRIES;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u001bR(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "id", "", "inReplyToMessageId", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "reply", "channelAddressIdentifier", "routingAttributes", "", "", "language", "context", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getInReplyToMessageId", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat;", "getReply", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "getLanguage", "setLanguage", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "isNewMessagingSession", "", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FormMessage implements Message {

        @Nullable
        private String channelAddressIdentifier;

        @NotNull
        private final FormFormat content;

        @Nullable
        private List<EntryPayload.SessionContextPayload> context;

        @NotNull
        private final String id;

        @Nullable
        private final String inReplyToMessageId;

        @Nullable
        private Boolean isNewMessagingSession;

        @Nullable
        private String language;

        @NotNull
        private final ConversationEntryMessageType messageType;

        @Nullable
        private final transient Message reply;

        @Nullable
        private Map<String, ? extends Object> routingAttributes;

        public FormMessage(@NotNull String str, @Nullable String str2, @Json(name = "form") @NotNull FormFormat formFormat, @Nullable Message message, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable String str4, @Nullable List<EntryPayload.SessionContextPayload> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(formFormat, "content");
            this.id = str;
            this.inReplyToMessageId = str2;
            this.content = formFormat;
            this.reply = message;
            this.channelAddressIdentifier = str3;
            this.routingAttributes = map;
            this.language = str4;
            this.context = list;
            this.messageType = ConversationEntryMessageType.FormMessage;
            this.isNewMessagingSession = Boolean.FALSE;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public List<EntryPayload.SessionContextPayload> getContext() {
            return this.context;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getInReplyToMessageId() {
            return this.inReplyToMessageId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getLanguage() {
            return this.language;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ConversationEntryMessageType getMessageType() {
            return this.messageType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Message getReply() {
            return this.reply;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Map<String, Object> getRoutingAttributes() {
            return this.routingAttributes;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        /* JADX INFO: renamed from: isNewMessagingSession, reason: from getter */
        public Boolean getIsNewMessagingSession() {
            return this.isNewMessagingSession;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setChannelAddressIdentifier(@Nullable String str) {
            this.channelAddressIdentifier = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setContext(@Nullable List<EntryPayload.SessionContextPayload> list) {
            this.context = list;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setLanguage(@Nullable String str) {
            this.language = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setNewMessagingSession(@Nullable Boolean bool) {
            this.isNewMessagingSession = bool;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
            this.routingAttributes = map;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public FormFormat getContent() {
            return this.content;
        }

        public /* synthetic */ FormMessage(String str, String str2, FormFormat formFormat, Message message, String str3, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, formFormat, (i & 8) != 0 ? null : message, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : list);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u001bR(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormResponseMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "id", "", "inReplyToMessageId", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;", "reply", "channelAddressIdentifier", "routingAttributes", "", "", "language", "context", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getInReplyToMessageId", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormResponseFormat;", "getReply", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "getLanguage", "setLanguage", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "isNewMessagingSession", "", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FormResponseMessage implements Message {

        @Nullable
        private String channelAddressIdentifier;

        @NotNull
        private final FormResponseFormat content;

        @Nullable
        private List<EntryPayload.SessionContextPayload> context;

        @NotNull
        private final String id;

        @Nullable
        private final String inReplyToMessageId;

        @Nullable
        private Boolean isNewMessagingSession;

        @Nullable
        private String language;

        @NotNull
        private final ConversationEntryMessageType messageType;

        @Nullable
        private final transient Message reply;

        @Nullable
        private Map<String, ? extends Object> routingAttributes;

        public FormResponseMessage(@NotNull String str, @Nullable String str2, @Json(name = "formResponse") @NotNull FormResponseFormat formResponseFormat, @Nullable Message message, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable String str4, @Nullable List<EntryPayload.SessionContextPayload> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(formResponseFormat, "content");
            this.id = str;
            this.inReplyToMessageId = str2;
            this.content = formResponseFormat;
            this.reply = message;
            this.channelAddressIdentifier = str3;
            this.routingAttributes = map;
            this.language = str4;
            this.context = list;
            this.messageType = ConversationEntryMessageType.FormResponseMessage;
            this.isNewMessagingSession = Boolean.FALSE;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public List<EntryPayload.SessionContextPayload> getContext() {
            return this.context;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getInReplyToMessageId() {
            return this.inReplyToMessageId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getLanguage() {
            return this.language;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ConversationEntryMessageType getMessageType() {
            return this.messageType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Message getReply() {
            return this.reply;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Map<String, Object> getRoutingAttributes() {
            return this.routingAttributes;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        /* JADX INFO: renamed from: isNewMessagingSession, reason: from getter */
        public Boolean getIsNewMessagingSession() {
            return this.isNewMessagingSession;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setChannelAddressIdentifier(@Nullable String str) {
            this.channelAddressIdentifier = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setContext(@Nullable List<EntryPayload.SessionContextPayload> list) {
            this.context = list;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setLanguage(@Nullable String str) {
            this.language = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setNewMessagingSession(@Nullable Boolean bool) {
            this.isNewMessagingSession = bool;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
            this.routingAttributes = map;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public FormResponseFormat getContent() {
            return this.content;
        }

        public /* synthetic */ FormResponseMessage(String str, String str2, FormResponseFormat formResponseFormat, Message message, String str3, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, formResponseFormat, (i & 8) != 0 ? null : message, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : list);
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u001bR(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u001bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$StaticContentMessage;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "id", "", "inReplyToMessageId", "content", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "reply", "channelAddressIdentifier", "routingAttributes", "", "", "language", "context", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getInReplyToMessageId", "getContent", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat;", "getReply", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "getChannelAddressIdentifier", "setChannelAddressIdentifier", "(Ljava/lang/String;)V", "getRoutingAttributes", "()Ljava/util/Map;", "setRoutingAttributes", "(Ljava/util/Map;)V", "getLanguage", "setLanguage", "getContext", "()Ljava/util/List;", "setContext", "(Ljava/util/List;)V", "messageType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "getMessageType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ConversationEntryMessageType;", "isNewMessagingSession", "", "()Ljava/lang/Boolean;", "setNewMessagingSession", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StaticContentMessage implements Message {

        @Nullable
        private String channelAddressIdentifier;

        @NotNull
        private final StaticContentFormat content;

        @Nullable
        private List<EntryPayload.SessionContextPayload> context;

        @NotNull
        private final String id;

        @Nullable
        private final String inReplyToMessageId;

        @Nullable
        private Boolean isNewMessagingSession;

        @Nullable
        private String language;

        @NotNull
        private final ConversationEntryMessageType messageType;

        @Nullable
        private final transient Message reply;

        @Nullable
        private Map<String, ? extends Object> routingAttributes;

        public StaticContentMessage(@NotNull String str, @Nullable String str2, @Json(name = "staticContent") @NotNull StaticContentFormat staticContentFormat, @Nullable Message message, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable String str4, @Nullable List<EntryPayload.SessionContextPayload> list) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(staticContentFormat, "content");
            this.id = str;
            this.inReplyToMessageId = str2;
            this.content = staticContentFormat;
            this.reply = message;
            this.channelAddressIdentifier = str3;
            this.routingAttributes = map;
            this.language = str4;
            this.context = list;
            this.messageType = ConversationEntryMessageType.StaticContentMessage;
            this.isNewMessagingSession = Boolean.FALSE;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getChannelAddressIdentifier() {
            return this.channelAddressIdentifier;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public List<EntryPayload.SessionContextPayload> getContext() {
            return this.context;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message, com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload
        @NotNull
        public String getId() {
            return this.id;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getInReplyToMessageId() {
            return this.inReplyToMessageId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public String getLanguage() {
            return this.language;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public ConversationEntryMessageType getMessageType() {
            return this.messageType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Message getReply() {
            return this.reply;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        public Map<String, Object> getRoutingAttributes() {
            return this.routingAttributes;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @Nullable
        /* JADX INFO: renamed from: isNewMessagingSession, reason: from getter */
        public Boolean getIsNewMessagingSession() {
            return this.isNewMessagingSession;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setChannelAddressIdentifier(@Nullable String str) {
            this.channelAddressIdentifier = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setContext(@Nullable List<EntryPayload.SessionContextPayload> list) {
            this.context = list;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setLanguage(@Nullable String str) {
            this.language = str;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setNewMessagingSession(@Nullable Boolean bool) {
            this.isNewMessagingSession = bool;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        public void setRoutingAttributes(@Nullable Map<String, ? extends Object> map) {
            this.routingAttributes = map;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message
        @NotNull
        public StaticContentFormat getContent() {
            return this.content;
        }

        public /* synthetic */ StaticContentMessage(String str, String str2, StaticContentFormat staticContentFormat, Message message, String str3, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, staticContentFormat, (i & 8) != 0 ? null : message, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : list);
        }
    }

    @Nullable
    String getChannelAddressIdentifier();

    @NotNull
    MessageFormat getContent();

    @Nullable
    List<EntryPayload.SessionContextPayload> getContext();

    @NotNull
    String getId();

    @Nullable
    String getInReplyToMessageId();

    @Nullable
    String getLanguage();

    @NotNull
    ConversationEntryMessageType getMessageType();

    @Nullable
    Message getReply();

    @Nullable
    Map<String, Object> getRoutingAttributes();

    @Nullable
    /* JADX INFO: renamed from: isNewMessagingSession */
    Boolean getIsNewMessagingSession();

    void setChannelAddressIdentifier(@Nullable String str);

    void setContext(@Nullable List<EntryPayload.SessionContextPayload> list);

    void setLanguage(@Nullable String str);

    void setNewMessagingSession(@Nullable Boolean bool);

    void setRoutingAttributes(@Nullable Map<String, ? extends Object> map);
}
