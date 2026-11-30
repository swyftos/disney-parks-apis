package apptentive.com.android.feedback.message;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import db.b;
import db.c;
import db.d;
import db.f;
import db.g;
import db.l;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x4.a;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010!R'\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lapptentive/com/android/feedback/message/DefaultMessageSerializer;", "Lapptentive/com/android/feedback/message/MessageSerializer;", "Lapptentive/com/android/encryption/Encryption;", "encryption", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "conversationRoster", "<init>", "(Lapptentive/com/android/encryption/Encryption;Lapptentive/com/android/feedback/conversation/ConversationRoster;)V", "", "Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "messageEntries", "", "switchMessageCachingThroughRoster", "(Ljava/util/List;)V", "roster", "Ljava/io/File;", "getMessageFileFromRoster", "(Lapptentive/com/android/feedback/conversation/ConversationRoster;)Ljava/io/File;", "getMessageFileCreatedBeforeMultiUser", "()Ljava/io/File;", "messagesFile", "readMessageEntries", "(Ljava/io/File;)Ljava/util/List;", "loadMessages", "()Ljava/util/List;", "messages", "saveMessages", "messageFile", "deleteMessageFile", "(Ljava/io/File;)V", "updateEncryption", "(Lapptentive/com/android/encryption/Encryption;)V", "updateConversionRoster", "(Lapptentive/com/android/feedback/conversation/ConversationRoster;)V", "Lapptentive/com/android/encryption/Encryption;", "getEncryption", "()Lapptentive/com/android/encryption/Encryption;", "setEncryption", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "getConversationRoster", "()Lapptentive/com/android/feedback/conversation/ConversationRoster;", "setConversationRoster", "Ldb/l;", "messageSerializer$delegate", "Lkotlin/Lazy;", "getMessageSerializer", "()Ldb/l;", "messageSerializer", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultMessageSerializer implements MessageSerializer {

    @NotNull
    private ConversationRoster conversationRoster;

    @NotNull
    private Encryption encryption;

    /* JADX INFO: renamed from: messageSerializer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy messageSerializer;

    public DefaultMessageSerializer(@NotNull Encryption encryption, @NotNull ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.encryption = encryption;
        this.conversationRoster = conversationRoster;
        this.messageSerializer = LazyKt.lazy(new Function0<DefaultMessageSerializer$messageSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.message.DefaultMessageSerializer$messageSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.message.DefaultMessageSerializer$messageSerializer$2$1] */
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m101invoke() {
                return new l<List<? extends DefaultMessageRepository.MessageEntry>>() { // from class: apptentive.com.android.feedback.message.DefaultMessageSerializer$messageSerializer$2.1
                    @Override // db.j
                    @NotNull
                    public List<DefaultMessageRepository.MessageEntry> decode(@NotNull d decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        int iDecodeInt = decoder.decodeInt();
                        ArrayList arrayList = new ArrayList(iDecodeInt);
                        for (int i = 0; i < iDecodeInt; i++) {
                            arrayList.add(new DefaultMessageRepository.MessageEntry(g.d(decoder), decoder.decodeDouble(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString()));
                        }
                        return arrayList;
                    }

                    @Override // db.k
                    public void encode(@NotNull f encoder, @NotNull List<DefaultMessageRepository.MessageEntry> value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeInt(value.size());
                        for (DefaultMessageRepository.MessageEntry messageEntry : value) {
                            g.j(encoder, messageEntry.getId());
                            encoder.encodeDouble(messageEntry.getCreatedAt());
                            encoder.encodeString(messageEntry.getNonce());
                            encoder.encodeString(messageEntry.getMessageState());
                            encoder.encodeString(messageEntry.getMessageJson());
                        }
                    }
                };
            }
        });
    }

    private final File getMessageFileCreatedBeforeMultiUser() {
        File messagesFile = FileStorageUtil.INSTANCE.getMessagesFile();
        if (messagesFile.exists()) {
            return messagesFile;
        }
        return null;
    }

    private final File getMessageFileFromRoster(ConversationRoster roster) throws MessageSerializerException {
        fb.d.b(fb.g.a.p(), "Setting message file from roster: " + roster);
        ConversationMetaData activeConversation = roster.getActiveConversation();
        if (activeConversation != null) {
            return FileStorageUtil.INSTANCE.getMessagesFileForActiveUser(activeConversation.getPath());
        }
        throw new MessageSerializerException("Unable to load messages: no active conversation", new Throwable());
    }

    private final l<List<DefaultMessageRepository.MessageEntry>> getMessageSerializer() {
        return (l) this.messageSerializer.getValue();
    }

    private final List<DefaultMessageRepository.MessageEntry> readMessageEntries(File messagesFile) throws MessageSerializerException {
        try {
            return getMessageSerializer().decode(new b(new DataInputStream(new ByteArrayInputStream(this.encryption.decrypt(new FileInputStream(messagesFile))))));
        } catch (EOFException e) {
            throw new MessageSerializerException("Unable to load messages: file corrupted", e);
        } catch (Exception e2) {
            throw new MessageSerializerException("Unable to load messages", e2);
        }
    }

    private final void switchMessageCachingThroughRoster(List<DefaultMessageRepository.MessageEntry> messageEntries) throws MessageSerializerException {
        saveMessages(messageEntries);
        File messageFileCreatedBeforeMultiUser = getMessageFileCreatedBeforeMultiUser();
        if (messageFileCreatedBeforeMultiUser != null) {
            FileUtil.INSTANCE.deleteFile(messageFileCreatedBeforeMultiUser.getPath());
        }
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void deleteMessageFile(@NotNull File messageFile) {
        Intrinsics.checkNotNullParameter(messageFile, "messageFile");
        FileUtil.INSTANCE.deleteFile(messageFile.getPath());
        fb.d.n(fb.g.a.f(), "Message cache is deleted to support the new encryption setting");
    }

    @NotNull
    public final ConversationRoster getConversationRoster() {
        return this.conversationRoster;
    }

    @NotNull
    public final Encryption getEncryption() {
        return this.encryption;
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    @NotNull
    public List<DefaultMessageRepository.MessageEntry> loadMessages() throws MessageSerializerException {
        if (this.conversationRoster.getActiveConversation() == null) {
            fb.d.n(fb.g.a.p(), "No active conversation found");
            return CollectionsKt.emptyList();
        }
        File messageFileCreatedBeforeMultiUser = getMessageFileCreatedBeforeMultiUser();
        if (messageFileCreatedBeforeMultiUser == null) {
            messageFileCreatedBeforeMultiUser = getMessageFileFromRoster(this.conversationRoster);
        }
        if (!messageFileCreatedBeforeMultiUser.exists()) {
            fb.d.b(fb.g.a.p(), "MessagesFile doesn't exist");
            return CollectionsKt.emptyList();
        }
        fb.d.b(fb.g.a.p(), "Loading messages from MessagesFile");
        List<DefaultMessageRepository.MessageEntry> messageEntries = readMessageEntries(messageFileCreatedBeforeMultiUser);
        if (getMessageFileFromRoster(this.conversationRoster).length() == 0) {
            switchMessageCachingThroughRoster(messageEntries);
        }
        return messageEntries;
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void saveMessages(@NotNull List<DefaultMessageRepository.MessageEntry> messages) throws MessageSerializerException {
        Intrinsics.checkNotNullParameter(messages, "messages");
        File messageFileFromRoster = getMessageFileFromRoster(this.conversationRoster);
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVar = new a(messageFileFromRoster);
        FileOutputStream fileOutputStreamD = aVar.d();
        Intrinsics.checkNotNullExpressionValue(fileOutputStreamD, "atomicFile.startWrite()");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            getMessageSerializer().encode(new c(new DataOutputStream(byteArrayOutputStream)), messages);
            Encryption encryption = this.encryption;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "byteArrayOutputStream.toByteArray()");
            try {
                fileOutputStreamD.write(encryption.encrypt(byteArray));
                aVar.b(fileOutputStreamD);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStreamD, (Throwable) null);
                fb.d.l(fb.g.a.c(), "Messages saved (took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms)");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStreamD, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            aVar.a(fileOutputStreamD);
            throw new MessageSerializerException("Unable to save messages", e);
        }
    }

    public final void setConversationRoster(@NotNull ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "<set-?>");
        this.conversationRoster = conversationRoster;
    }

    public final void setEncryption(@NotNull Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "<set-?>");
        this.encryption = encryption;
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void updateConversionRoster(@NotNull ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationRoster = conversationRoster;
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void updateEncryption(@NotNull Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.encryption = encryption;
    }
}
