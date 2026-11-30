package apptentive.com.android.feedback.message;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.serialization.json.JsonException;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.UUIDUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.MMEConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.eme.element.ExplicitMessageEncryptionElement;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: compiled from: MessageRepository.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/message/DefaultMessageRepository;", "Lapptentive/com/android/feedback/message/MessageRepository;", "messageSerializer", "Lapptentive/com/android/feedback/message/MessageSerializer;", "(Lapptentive/com/android/feedback/message/MessageSerializer;)V", "messageEntries", "", "Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "getMessageSerializer", "()Lapptentive/com/android/feedback/message/MessageSerializer;", "addOrUpdateMessages", "", MMEConstants.INAUTHENTICATE_MESSAGES, "", "Lapptentive/com/android/feedback/model/Message;", "buildMessageFromJson", JsonPacketExtension.ELEMENT, "", "deleteMessage", "nonce", "findEntry", "getAllMessages", "getLastReceivedMessageIDFromEntries", AnalyticsConstants.LOG_OUT, "saveMessages", "updateConversationRoster", "conversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "updateEncryption", ExplicitMessageEncryptionElement.ELEMENT, "Lapptentive/com/android/encryption/Encryption;", "MessageEntry", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultMessageRepository implements MessageRepository {
    private final List<MessageEntry> messageEntries;
    private final MessageSerializer messageSerializer;

    public DefaultMessageRepository(MessageSerializer messageSerializer) {
        Intrinsics.checkNotNullParameter(messageSerializer, "messageSerializer");
        this.messageSerializer = messageSerializer;
        this.messageEntries = CollectionsKt.toMutableList((Collection) messageSerializer.loadMessages());
    }

    public final MessageSerializer getMessageSerializer() {
        return this.messageSerializer;
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public String getLastReceivedMessageIDFromEntries() {
        MessageEntry messageEntryPrevious;
        String id;
        List<MessageEntry> list = this.messageEntries;
        ListIterator<MessageEntry> listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                messageEntryPrevious = null;
                break;
            }
            messageEntryPrevious = listIterator.previous();
        } while (!Intrinsics.areEqual(messageEntryPrevious.getMessageState(), "Saved"));
        MessageEntry messageEntry = messageEntryPrevious;
        return (messageEntry == null || (id = messageEntry.getId()) == null) ? "" : id;
    }

    private final MessageEntry findEntry(String nonce) {
        Object next;
        Iterator<T> it = this.messageEntries.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((MessageEntry) next).getNonce(), nonce)) {
                return (MessageEntry) next;
            }
        }
        next = null;
        return (MessageEntry) next;
    }

    private final Message buildMessageFromJson(String json) throws JsonException {
        Object objFromJson = JsonConverter.INSTANCE.fromJson(json, Message.class);
        if (objFromJson != null) {
            return (Message) objFromJson;
        }
        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.model.Message");
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void addOrUpdateMessages(List<Message> messages) throws JsonException {
        Object next;
        Intrinsics.checkNotNullParameter(messages, "messages");
        for (Message message : messages) {
            MessageEntry messageEntryFindEntry = findEntry(message.getNonce());
            if (messageEntryFindEntry != null) {
                Object objFromJson = JsonConverter.INSTANCE.fromJson(messageEntryFindEntry.getMessageJson(), Message.class);
                if (objFromJson == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.model.Message");
                }
                Message message2 = (Message) objFromJson;
                List<Message.Attachment> attachments = message2.getAttachments();
                List<Message.Attachment> list = null;
                if (attachments != null) {
                    List<Message.Attachment> list2 = attachments;
                    for (Message.Attachment attachment : list2) {
                        List<Message.Attachment> attachments2 = message.getAttachments();
                        if (attachments2 != null) {
                            Iterator<T> it = attachments2.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((Message.Attachment) next).getId(), attachment.getId()));
                            Message.Attachment attachment2 = (Message.Attachment) next;
                            if (attachment2 != null) {
                                String contentType = attachment2.getContentType();
                                if (contentType != null && !StringsKt.isBlank(contentType)) {
                                    attachment.setContentType(attachment2.getContentType());
                                }
                                String localFilePath = attachment2.getLocalFilePath();
                                if (localFilePath != null && !StringsKt.isBlank(localFilePath)) {
                                    attachment.setLocalFilePath(attachment2.getLocalFilePath());
                                }
                                String url = attachment2.getUrl();
                                if (url != null && !StringsKt.isBlank(url)) {
                                    attachment.setUrl(attachment2.getUrl());
                                }
                                String originalName = attachment2.getOriginalName();
                                if (originalName != null && !StringsKt.isBlank(originalName)) {
                                    attachment.setOriginalName(attachment2.getOriginalName());
                                }
                                if (attachment2.getSize() != 0) {
                                    attachment.setSize(attachment2.getSize());
                                }
                                attachment.setLoading(attachment2.isLoading());
                            }
                        }
                    }
                    list = list2;
                }
                message.setAttachments(list);
                Boolean read = message2.getRead();
                if (read == null) {
                    read = message.getRead();
                }
                message.setRead(read);
                messageEntryFindEntry.setId(message.getId());
                messageEntryFindEntry.setMessageState(message.getMessageStatus().name());
                messageEntryFindEntry.setMessageJson(JsonConverter.INSTANCE.toJson(message));
            } else {
                List<Message.Attachment> attachments3 = message.getAttachments();
                if (attachments3 != null) {
                    for (Message.Attachment attachment3 : attachments3) {
                        String id = attachment3.getId();
                        if (id == null) {
                            id = UUIDUtils.generateUUID();
                        }
                        attachment3.setId(id);
                    }
                }
                this.messageEntries.add(new MessageEntry(message.getId(), message.getCreatedAt(), message.getNonce(), message.getMessageStatus().name(), JsonConverter.INSTANCE.toJson(message)));
            }
        }
        saveMessages();
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public List<Message> getAllMessages() throws JsonException {
        ArrayList arrayList = new ArrayList();
        try {
            for (MessageEntry messageEntry : this.messageSerializer.loadMessages()) {
                Message messageBuildMessageFromJson = buildMessageFromJson(messageEntry.getMessageJson());
                messageBuildMessageFromJson.setMessageStatus(Message.Status.INSTANCE.parse(messageEntry.getMessageState()));
                arrayList.add(messageBuildMessageFromJson);
                CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: apptentive.com.android.feedback.message.DefaultMessageRepository$getAllMessages$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((Message) t).getCreatedAt()), Double.valueOf(((Message) t2).getCreatedAt()));
                    }
                });
            }
            return arrayList;
        } catch (MessageSerializerException e) {
            Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "There was an exception while deserializing the messages " + e.getMessage());
            return arrayList;
        }
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void saveMessages() {
        try {
            this.messageSerializer.saveMessages(CollectionsKt.sortedWith(this.messageEntries, new Comparator() { // from class: apptentive.com.android.feedback.message.DefaultMessageRepository$saveMessages$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((DefaultMessageRepository.MessageEntry) t).getCreatedAt()), Double.valueOf(((DefaultMessageRepository.MessageEntry) t2).getCreatedAt()));
                }
            }));
        } catch (MessageSerializerException e) {
            Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Cannot save messages. A Serialization issue occurred " + e.getMessage());
        }
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void updateEncryption(Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.messageSerializer.updateEncryption(encryption);
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void updateConversationRoster(ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.messageSerializer.updateConversionRoster(conversationRoster);
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void logout() {
        saveMessages();
        this.messageEntries.clear();
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void deleteMessage(String nonce) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        List<MessageEntry> list = this.messageEntries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((MessageEntry) obj).getNonce(), nonce)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            this.messageEntries.removeAll(arrayList);
            saveMessages();
            return;
        }
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Cannot delete message. Message with nonce " + nonce + " not found.");
    }

    /* JADX INFO: compiled from: MessageRepository.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\r\u0010\u001a\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "", "id", "", "createdAt", "", "Lapptentive/com/android/core/TimeInterval;", "nonce", "messageState", "messageJson", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreatedAt", "()D", "setCreatedAt", "(D)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMessageJson", "setMessageJson", "getMessageState", "setMessageState", "getNonce", "setNonce", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class MessageEntry {
        private double createdAt;
        private String id;
        private String messageJson;
        private String messageState;
        private String nonce;

        public static /* synthetic */ MessageEntry copy$default(MessageEntry messageEntry, String str, double d, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = messageEntry.id;
            }
            if ((i & 2) != 0) {
                d = messageEntry.createdAt;
            }
            if ((i & 4) != 0) {
                str2 = messageEntry.nonce;
            }
            if ((i & 8) != 0) {
                str3 = messageEntry.messageState;
            }
            if ((i & 16) != 0) {
                str4 = messageEntry.messageJson;
            }
            String str5 = str4;
            String str6 = str2;
            return messageEntry.copy(str, d, str6, str3, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNonce() {
            return this.nonce;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMessageState() {
            return this.messageState;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMessageJson() {
            return this.messageJson;
        }

        public final MessageEntry copy(String id, double createdAt, String nonce, String messageState, String messageJson) {
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(messageJson, "messageJson");
            return new MessageEntry(id, createdAt, nonce, messageState, messageJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageEntry)) {
                return false;
            }
            MessageEntry messageEntry = (MessageEntry) other;
            return Intrinsics.areEqual(this.id, messageEntry.id) && Double.compare(this.createdAt, messageEntry.createdAt) == 0 && Intrinsics.areEqual(this.nonce, messageEntry.nonce) && Intrinsics.areEqual(this.messageState, messageEntry.messageState) && Intrinsics.areEqual(this.messageJson, messageEntry.messageJson);
        }

        public int hashCode() {
            String str = this.id;
            return ((((((((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.createdAt)) * 31) + this.nonce.hashCode()) * 31) + this.messageState.hashCode()) * 31) + this.messageJson.hashCode();
        }

        public String toString() {
            return "MessageEntry(id=" + this.id + ", createdAt=" + this.createdAt + ", nonce=" + this.nonce + ", messageState=" + this.messageState + ", messageJson=" + this.messageJson + ')';
        }

        public MessageEntry(String str, double d, String nonce, String messageState, String messageJson) {
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(messageJson, "messageJson");
            this.id = str;
            this.createdAt = d;
            this.nonce = nonce;
            this.messageState = messageState;
            this.messageJson = messageJson;
        }

        public final String getId() {
            return this.id;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final double getCreatedAt() {
            return this.createdAt;
        }

        public final void setCreatedAt(double d) {
            this.createdAt = d;
        }

        public final String getNonce() {
            return this.nonce;
        }

        public final void setNonce(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.nonce = str;
        }

        public final String getMessageState() {
            return this.messageState;
        }

        public final void setMessageState(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.messageState = str;
        }

        public final String getMessageJson() {
            return this.messageJson;
        }

        public final void setMessageJson(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.messageJson = str;
        }
    }
}
