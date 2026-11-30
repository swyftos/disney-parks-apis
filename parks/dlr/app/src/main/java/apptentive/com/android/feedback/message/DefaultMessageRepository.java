package apptentive.com.android.feedback.message;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.model.Message;
import eb.a;
import eb.b;
import fb.d;
import fb.g;
import fb.n;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/message/DefaultMessageRepository;", "Lapptentive/com/android/feedback/message/MessageRepository;", "messageSerializer", "Lapptentive/com/android/feedback/message/MessageSerializer;", "(Lapptentive/com/android/feedback/message/MessageSerializer;)V", "messageEntries", "", "Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "getMessageSerializer", "()Lapptentive/com/android/feedback/message/MessageSerializer;", "addOrUpdateMessages", "", "messages", "", "Lapptentive/com/android/feedback/model/Message;", "buildMessageFromJson", "json", "", "deleteMessage", "nonce", "findEntry", "getAllMessages", "getLastReceivedMessageIDFromEntries", "logout", "saveMessages", "updateConversationRoster", "conversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "updateEncryption", "encryption", "Lapptentive/com/android/encryption/Encryption;", "MessageEntry", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultMessageRepository implements MessageRepository {

    @NotNull
    private final List<MessageEntry> messageEntries;

    @NotNull
    private final MessageSerializer messageSerializer;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\r\u0010\u001a\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006%"}, d2 = {"Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "", "id", "", "createdAt", "", "Lapptentive/com/android/core/TimeInterval;", "nonce", "messageState", "messageJson", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreatedAt", "()D", "setCreatedAt", "(D)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMessageJson", "setMessageJson", "getMessageState", "setMessageState", "getNonce", "setNonce", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class MessageEntry {
        private double createdAt;

        @Nullable
        private String id;

        @NotNull
        private String messageJson;

        @NotNull
        private String messageState;

        @NotNull
        private String nonce;

        public MessageEntry(@Nullable String str, double d, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str2, "nonce");
            Intrinsics.checkNotNullParameter(str3, "messageState");
            Intrinsics.checkNotNullParameter(str4, "messageJson");
            this.id = str;
            this.createdAt = d;
            this.nonce = str2;
            this.messageState = str3;
            this.messageJson = str4;
        }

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

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getCreatedAt() {
            return this.createdAt;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNonce() {
            return this.nonce;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMessageState() {
            return this.messageState;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMessageJson() {
            return this.messageJson;
        }

        @NotNull
        public final MessageEntry copy(@Nullable String id2, double createdAt, @NotNull String nonce, @NotNull String messageState, @NotNull String messageJson) {
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(messageJson, "messageJson");
            return new MessageEntry(id2, createdAt, nonce, messageState, messageJson);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageEntry)) {
                return false;
            }
            MessageEntry messageEntry = (MessageEntry) other;
            return Intrinsics.areEqual(this.id, messageEntry.id) && Double.compare(this.createdAt, messageEntry.createdAt) == 0 && Intrinsics.areEqual(this.nonce, messageEntry.nonce) && Intrinsics.areEqual(this.messageState, messageEntry.messageState) && Intrinsics.areEqual(this.messageJson, messageEntry.messageJson);
        }

        public final double getCreatedAt() {
            return this.createdAt;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getMessageJson() {
            return this.messageJson;
        }

        @NotNull
        public final String getMessageState() {
            return this.messageState;
        }

        @NotNull
        public final String getNonce() {
            return this.nonce;
        }

        public int hashCode() {
            String str = this.id;
            return ((((((((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.createdAt)) * 31) + this.nonce.hashCode()) * 31) + this.messageState.hashCode()) * 31) + this.messageJson.hashCode();
        }

        public final void setCreatedAt(double d) {
            this.createdAt = d;
        }

        public final void setId(@Nullable String str) {
            this.id = str;
        }

        public final void setMessageJson(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.messageJson = str;
        }

        public final void setMessageState(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.messageState = str;
        }

        public final void setNonce(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.nonce = str;
        }

        @NotNull
        public String toString() {
            return "MessageEntry(id=" + this.id + ", createdAt=" + this.createdAt + ", nonce=" + this.nonce + ", messageState=" + this.messageState + ", messageJson=" + this.messageJson + ')';
        }
    }

    public DefaultMessageRepository(@NotNull MessageSerializer messageSerializer) {
        Intrinsics.checkNotNullParameter(messageSerializer, "messageSerializer");
        this.messageSerializer = messageSerializer;
        this.messageEntries = CollectionsKt.toMutableList(messageSerializer.loadMessages());
    }

    private final Message buildMessageFromJson(String json) throws b {
        Object objA = a.a.a(json, Message.class);
        if (objA != null) {
            return (Message) objA;
        }
        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.model.Message");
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

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void addOrUpdateMessages(@NotNull List<Message> messages) throws b {
        Object next;
        Intrinsics.checkNotNullParameter(messages, "messages");
        for (Message message : messages) {
            MessageEntry messageEntryFindEntry = findEntry(message.getNonce());
            if (messageEntryFindEntry != null) {
                Object objA = a.a.a(messageEntryFindEntry.getMessageJson(), Message.class);
                if (objA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.model.Message");
                }
                Message message2 = (Message) objA;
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
                messageEntryFindEntry.setMessageJson(a.a.c(message));
            } else {
                List<Message.Attachment> attachments3 = message.getAttachments();
                if (attachments3 != null) {
                    for (Message.Attachment attachment3 : attachments3) {
                        String id2 = attachment3.getId();
                        if (id2 == null) {
                            id2 = n.a();
                        }
                        attachment3.setId(id2);
                    }
                }
                this.messageEntries.add(new MessageEntry(message.getId(), message.getCreatedAt(), message.getNonce(), message.getMessageStatus().name(), a.a.c(message)));
            }
        }
        saveMessages();
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void deleteMessage(@NotNull String nonce) {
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
        d.b(g.a.p(), "Cannot delete message. Message with nonce " + nonce + " not found.");
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    @NotNull
    public List<Message> getAllMessages() throws b {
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
            d.d(g.a.p(), "There was an exception while deserializing the messages " + e.getMessage());
            return arrayList;
        }
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    @NotNull
    public String getLastReceivedMessageIDFromEntries() {
        MessageEntry messageEntryPrevious;
        String id2;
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
        return (messageEntry == null || (id2 = messageEntry.getId()) == null) ? "" : id2;
    }

    @NotNull
    public final MessageSerializer getMessageSerializer() {
        return this.messageSerializer;
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void logout() {
        saveMessages();
        this.messageEntries.clear();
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
            d.d(g.a.p(), "Cannot save messages. A Serialization issue occurred " + e.getMessage());
        }
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void updateConversationRoster(@NotNull ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.messageSerializer.updateConversionRoster(conversationRoster);
    }

    @Override // apptentive.com.android.feedback.message.MessageRepository
    public void updateEncryption(@NotNull Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.messageSerializer.updateEncryption(encryption);
    }
}
