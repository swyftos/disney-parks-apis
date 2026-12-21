package apptentive.com.android.feedback.message;

import androidx.core.util.AtomicFile;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.serialization.BinaryDecoder;
import apptentive.com.android.serialization.BinaryEncoder;
import apptentive.com.android.serialization.Decoder;
import apptentive.com.android.serialization.Encoder;
import apptentive.com.android.serialization.ExtensionsKt;
import apptentive.com.android.serialization.TypeSerializer;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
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

/* JADX INFO: compiled from: MessageSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010 \u001a\u00020\u001aH\u0002J\u0016\u0010!\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0016\u0010#\u001a\u00020\u00182\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR'\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lapptentive/com/android/feedback/message/DefaultMessageSerializer;", "Lapptentive/com/android/feedback/message/MessageSerializer;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "conversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "(Lapptentive/com/android/encryption/Encryption;Lapptentive/com/android/feedback/conversation/ConversationRoster;)V", "getConversationRoster", "()Lapptentive/com/android/feedback/conversation/ConversationRoster;", "setConversationRoster", "(Lapptentive/com/android/feedback/conversation/ConversationRoster;)V", "getEncryption", "()Lapptentive/com/android/encryption/Encryption;", "setEncryption", "(Lapptentive/com/android/encryption/Encryption;)V", "messageSerializer", "Lapptentive/com/android/serialization/TypeSerializer;", "", "Lapptentive/com/android/feedback/message/DefaultMessageRepository$MessageEntry;", "getMessageSerializer", "()Lapptentive/com/android/serialization/TypeSerializer;", "messageSerializer$delegate", "Lkotlin/Lazy;", "deleteMessageFile", "", "messageFile", "Ljava/io/File;", "getMessageFileCreatedBeforeMultiUser", "getMessageFileFromRoster", "roster", "loadMessages", "readMessageEntries", "messagesFile", "saveMessages", "messages", "switchMessageCachingThroughRoster", "messageEntries", "updateConversionRoster", "updateEncryption", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultMessageSerializer implements MessageSerializer {
    private ConversationRoster conversationRoster;
    private Encryption encryption;

    /* JADX INFO: renamed from: messageSerializer$delegate, reason: from kotlin metadata */
    private final Lazy messageSerializer;

    public DefaultMessageSerializer(Encryption encryption, ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.encryption = encryption;
        this.conversationRoster = conversationRoster;
        this.messageSerializer = LazyKt.lazy(new Function0<DefaultMessageSerializer$messageSerializer$2.AnonymousClass1>() { // from class: apptentive.com.android.feedback.message.DefaultMessageSerializer$messageSerializer$2
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.message.DefaultMessageSerializer$messageSerializer$2$1] */
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AnonymousClass1 m97invoke() {
                return new TypeSerializer<List<? extends DefaultMessageRepository.MessageEntry>>() { // from class: apptentive.com.android.feedback.message.DefaultMessageSerializer$messageSerializer$2.1
                    @Override // apptentive.com.android.serialization.TypeEncoder
                    public void encode(Encoder encoder, List<DefaultMessageRepository.MessageEntry> value) {
                        Intrinsics.checkNotNullParameter(encoder, "encoder");
                        Intrinsics.checkNotNullParameter(value, "value");
                        encoder.encodeInt(value.size());
                        for (DefaultMessageRepository.MessageEntry messageEntry : value) {
                            ExtensionsKt.encodeNullableString(encoder, messageEntry.getId());
                            encoder.encodeDouble(messageEntry.getCreatedAt());
                            encoder.encodeString(messageEntry.getNonce());
                            encoder.encodeString(messageEntry.getMessageState());
                            encoder.encodeString(messageEntry.getMessageJson());
                        }
                    }

                    @Override // apptentive.com.android.serialization.TypeDecoder
                    public List<DefaultMessageRepository.MessageEntry> decode(Decoder decoder) {
                        Intrinsics.checkNotNullParameter(decoder, "decoder");
                        int iDecodeInt = decoder.decodeInt();
                        ArrayList arrayList = new ArrayList(iDecodeInt);
                        for (int i = 0; i < iDecodeInt; i++) {
                            arrayList.add(new DefaultMessageRepository.MessageEntry(ExtensionsKt.decodeNullableString(decoder), decoder.decodeDouble(), decoder.decodeString(), decoder.decodeString(), decoder.decodeString()));
                        }
                        return arrayList;
                    }
                };
            }
        });
    }

    public final ConversationRoster getConversationRoster() {
        return this.conversationRoster;
    }

    public final Encryption getEncryption() {
        return this.encryption;
    }

    public final void setConversationRoster(ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "<set-?>");
        this.conversationRoster = conversationRoster;
    }

    public final void setEncryption(Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "<set-?>");
        this.encryption = encryption;
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public List<DefaultMessageRepository.MessageEntry> loadMessages() throws MessageSerializerException {
        if (this.conversationRoster.getActiveConversation() == null) {
            Log.w(LogTags.INSTANCE.getMESSAGE_CENTER(), "No active conversation found");
            return CollectionsKt.emptyList();
        }
        File messageFileCreatedBeforeMultiUser = getMessageFileCreatedBeforeMultiUser();
        if (messageFileCreatedBeforeMultiUser == null) {
            messageFileCreatedBeforeMultiUser = getMessageFileFromRoster(this.conversationRoster);
        }
        if (messageFileCreatedBeforeMultiUser.exists()) {
            Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Loading messages from MessagesFile");
            List<DefaultMessageRepository.MessageEntry> messageEntries = readMessageEntries(messageFileCreatedBeforeMultiUser);
            if (getMessageFileFromRoster(this.conversationRoster).length() == 0) {
                switchMessageCachingThroughRoster(messageEntries);
            }
            return messageEntries;
        }
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "MessagesFile doesn't exist");
        return CollectionsKt.emptyList();
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void saveMessages(List<DefaultMessageRepository.MessageEntry> messages) throws MessageSerializerException {
        Intrinsics.checkNotNullParameter(messages, "messages");
        File messageFileFromRoster = getMessageFileFromRoster(this.conversationRoster);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicFile atomicFile = new AtomicFile(messageFileFromRoster);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        Intrinsics.checkNotNullExpressionValue(fileOutputStreamStartWrite, "atomicFile.startWrite()");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            getMessageSerializer().encode(new BinaryEncoder(new DataOutputStream(byteArrayOutputStream)), messages);
            Encryption encryption = this.encryption;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "byteArrayOutputStream.toByteArray()");
            try {
                fileOutputStreamStartWrite.write(encryption.encrypt(byteArray));
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStreamStartWrite, (Throwable) null);
                Log.v(LogTags.INSTANCE.getCONVERSATION(), "Messages saved (took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms)");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStreamStartWrite, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw new MessageSerializerException("Unable to save messages", e);
        }
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void deleteMessageFile(File messageFile) {
        Intrinsics.checkNotNullParameter(messageFile, "messageFile");
        FileUtil.INSTANCE.deleteFile(messageFile.getPath());
        Log.w(LogTags.INSTANCE.getCRYPTOGRAPHY(), "Message cache is deleted to support the new encryption setting");
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void updateEncryption(Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.encryption = encryption;
    }

    @Override // apptentive.com.android.feedback.message.MessageSerializer
    public void updateConversionRoster(ConversationRoster conversationRoster) {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationRoster = conversationRoster;
    }

    private final void switchMessageCachingThroughRoster(List<DefaultMessageRepository.MessageEntry> messageEntries) throws MessageSerializerException {
        saveMessages(messageEntries);
        File messageFileCreatedBeforeMultiUser = getMessageFileCreatedBeforeMultiUser();
        if (messageFileCreatedBeforeMultiUser != null) {
            FileUtil.INSTANCE.deleteFile(messageFileCreatedBeforeMultiUser.getPath());
        }
    }

    private final File getMessageFileFromRoster(ConversationRoster roster) throws MessageSerializerException {
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Setting message file from roster: " + roster);
        ConversationMetaData activeConversation = roster.getActiveConversation();
        if (activeConversation == null) {
            throw new MessageSerializerException("Unable to load messages: no active conversation", new Throwable());
        }
        return FileStorageUtil.INSTANCE.getMessagesFileForActiveUser(activeConversation.getPath());
    }

    private final File getMessageFileCreatedBeforeMultiUser() {
        File messagesFile = FileStorageUtil.INSTANCE.getMessagesFile();
        if (messagesFile.exists()) {
            return messagesFile;
        }
        return null;
    }

    private final List<DefaultMessageRepository.MessageEntry> readMessageEntries(File messagesFile) throws MessageSerializerException {
        try {
            return getMessageSerializer().decode(new BinaryDecoder(new DataInputStream(new ByteArrayInputStream(this.encryption.decrypt(new FileInputStream(messagesFile))))));
        } catch (EOFException e) {
            throw new MessageSerializerException("Unable to load messages: file corrupted", e);
        } catch (Exception e2) {
            throw new MessageSerializerException("Unable to load messages", e2);
        }
    }

    private final TypeSerializer<List<DefaultMessageRepository.MessageEntry>> getMessageSerializer() {
        return (TypeSerializer) this.messageSerializer.getValue();
    }
}
