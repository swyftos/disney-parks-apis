package apptentive.com.android.feedback.conversation;

import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import db.b;
import db.c;
import eb.a;
import fb.d;
import fb.g;
import fb.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00060\nj\u0002`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lapptentive/com/android/feedback/conversation/DefaultConversationSerializer;", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "conversationRosterFile", "Ljava/io/File;", "(Ljava/io/File;)V", "conversationRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "lastKnownManifestExpiry", "", "Lapptentive/com/android/core/TimeInterval;", "manifestFile", "getConversationFileFromRoster", "roster", "initializeSerializer", "loadConversation", "Lapptentive/com/android/feedback/model/Conversation;", "loadConversationFile", "readConversation", "rosterConversationFile", "readConversationRoster", "readEngagementManifest", "Lapptentive/com/android/feedback/model/EngagementManifest;", "saveConversation", "", "conversation", "saveRoster", "setEncryption", "setRoster", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultConversationSerializer implements ConversationSerializer {
    private ConversationRoster conversationRoster;

    @NotNull
    private final File conversationRosterFile;
    private Encryption encryption;
    private double lastKnownManifestExpiry;

    @NotNull
    private File manifestFile;

    public DefaultConversationSerializer(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "conversationRosterFile");
        this.conversationRosterFile = file;
        this.manifestFile = FileStorageUtil.INSTANCE.getManifestFile();
    }

    private final File getConversationFileFromRoster(ConversationRoster roster) {
        g gVar = g.a;
        d.b(gVar.c(), "Setting conversation file from roster");
        ConversationMetaData activeConversation = roster.getActiveConversation();
        if (activeConversation == null) {
            return null;
        }
        d.b(gVar.c(), "Using conversation file: " + activeConversation.getPath());
        return FileStorageUtil.INSTANCE.getConversationFileForActiveUser(activeConversation.getPath());
    }

    private final File loadConversationFile(ConversationRoster conversationRoster) {
        FileStorageUtil fileStorageUtil = FileStorageUtil.INSTANCE;
        if (fileStorageUtil.hasStoragePriorToMultiUserSupport()) {
            d.b(g.a.c(), "Using old conversation file");
            return fileStorageUtil.getConversationFile();
        }
        if (conversationRoster != null) {
            return getConversationFileFromRoster(conversationRoster);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    private final Conversation readConversation(File rosterConversationFile) throws apptentive.com.android.core.g {
        try {
            Encryption encryption = this.encryption;
            if (encryption == null) {
                Intrinsics.throwUninitializedPropertyAccessException("encryption");
                encryption = null;
            }
            return DefaultSerializers.INSTANCE.getConversationSerializer().decode(new b(new DataInputStream(new ByteArrayInputStream(encryption.decrypt(new FileInputStream(rosterConversationFile))))));
        } catch (Exception e) {
            throw new ConversationSerializationException("Unable to load conversation", e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    private final ConversationRoster readConversationRoster() throws apptentive.com.android.core.g {
        try {
            FileInputStream fileInputStream = new FileInputStream(this.conversationRosterFile);
            try {
                ConversationRoster conversationRosterDecode = DefaultSerializers.INSTANCE.getConversationRosterSerializer().decode(new b(new DataInputStream(fileInputStream)));
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                return conversationRosterDecode;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            throw new ConversationSerializationException("Unable to load conversation roster", e);
        }
    }

    private final EngagementManifest readEngagementManifest() {
        try {
            if (this.manifestFile.exists()) {
                return (EngagementManifest) a.a.a(FilesKt.readText$default(this.manifestFile, (Charset) null, 1, (Object) null), EngagementManifest.class);
            }
        } catch (Exception e) {
            d.e(g.a.c(), "Unable to load engagement manifest: " + this.manifestFile, e);
        }
        return null;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationSerializer
    @NotNull
    public ConversationRoster initializeSerializer() {
        if (this.conversationRosterFile.exists() && this.conversationRosterFile.length() > 0) {
            d.b(g.a.c(), "Conversation roster file exists, loading roster");
            return readConversationRoster();
        }
        String str = "conversations/" + n.a();
        d.b(g.a.c(), "Conversation roster file does not exist, creating new conversation at " + str);
        return new ConversationRoster(new ConversationMetaData(ConversationState.Undefined.INSTANCE, str), null, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationSerializer
    @Nullable
    public Conversation loadConversation() throws apptentive.com.android.core.g, eb.b {
        ConversationRoster conversationRoster = this.conversationRoster;
        if (conversationRoster == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationRoster");
            conversationRoster = null;
        }
        File fileLoadConversationFile = loadConversationFile(conversationRoster);
        if (fileLoadConversationFile == null || !fileLoadConversationFile.exists()) {
            return null;
        }
        Conversation conversation = readConversation(fileLoadConversationFile);
        FileStorageUtil fileStorageUtil = FileStorageUtil.INSTANCE;
        if (fileStorageUtil.hasStoragePriorToMultiUserSupport()) {
            saveConversation(conversation);
            FileUtil.INSTANCE.deleteFile(fileLoadConversationFile.getPath());
        }
        EngagementManifest engagementManifest = fileStorageUtil.hasStoragePriorToSkipLogic() ? null : readEngagementManifest();
        return engagementManifest != null ? Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, null, engagementManifest, 1023, null) : conversation;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    @Override // apptentive.com.android.feedback.conversation.ConversationSerializer
    public void saveConversation(@NotNull Conversation conversation) throws apptentive.com.android.core.g, eb.b {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        ConversationRoster conversationRoster = this.conversationRoster;
        if (conversationRoster == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationRoster");
            conversationRoster = null;
        }
        File conversationFileFromRoster = getConversationFileFromRoster(conversationRoster);
        if (conversationFileFromRoster == null) {
            throw new ConversationLoggedOutException("No active conversation metadata found, unable to save conversation", null);
        }
        ConversationRoster conversationRoster2 = this.conversationRoster;
        if (conversationRoster2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationRoster");
            conversationRoster2 = null;
        }
        saveRoster(conversationRoster2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        x4.a aVar = new x4.a(conversationFileFromRoster);
        FileOutputStream fileOutputStreamD = aVar.d();
        Intrinsics.checkNotNullExpressionValue(fileOutputStreamD, "atomicFile.startWrite()");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DefaultSerializers.INSTANCE.getConversationSerializer().encode(new c(new DataOutputStream(byteArrayOutputStream)), conversation);
            Encryption encryption = this.encryption;
            if (encryption == null) {
                Intrinsics.throwUninitializedPropertyAccessException("encryption");
                encryption = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "byteArrayOutputStream.toByteArray()");
            try {
                fileOutputStreamD.write(encryption.encrypt(byteArray));
                aVar.b(fileOutputStreamD);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStreamD, (Throwable) null);
                d.l(g.a.c(), "Conversation data saved (took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms)");
                double expiry = conversation.getEngagementManifest().getExpiry();
                if (this.lastKnownManifestExpiry == expiry) {
                    return;
                }
                String strC = a.a.c(conversation.getEngagementManifest());
                x4.a aVar2 = new x4.a(this.manifestFile);
                FileOutputStream fileOutputStreamD2 = aVar2.d();
                Intrinsics.checkNotNullExpressionValue(fileOutputStreamD2, "atomicManifestFile.startWrite()");
                try {
                    try {
                        byte[] bytes = strC.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                        fileOutputStreamD2.write(bytes);
                        aVar2.b(fileOutputStreamD2);
                        CloseableKt.closeFinally(fileOutputStreamD2, (Throwable) null);
                        this.lastKnownManifestExpiry = expiry;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStreamD2, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    aVar2.a(fileOutputStreamD2);
                    throw new ConversationSerializationException("Unable to save engagement manifest", e);
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(fileOutputStreamD, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            aVar.a(fileOutputStreamD);
            throw new ConversationSerializationException("Unable to save conversation", e2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    @Override // apptentive.com.android.feedback.conversation.ConversationSerializer
    public void saveRoster(@NotNull ConversationRoster conversationRoster) throws apptentive.com.android.core.g {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        d.b(g.a.c(), "Saving conversation roster: " + SensitiveDataUtils.hideIfSanitized(conversationRoster));
        x4.a aVar = new x4.a(this.conversationRosterFile);
        FileOutputStream fileOutputStreamD = aVar.d();
        Intrinsics.checkNotNullExpressionValue(fileOutputStreamD, "atomicFile.startWrite()");
        try {
            DefaultSerializers.INSTANCE.getConversationRosterSerializer().encode(new c(new DataOutputStream(fileOutputStreamD)), conversationRoster);
            aVar.b(fileOutputStreamD);
        } catch (Exception e) {
            aVar.a(fileOutputStreamD);
            throw new ConversationSerializationException("Unable to save conversation roster", e);
        }
    }

    @Override // apptentive.com.android.feedback.conversation.ConversationSerializer
    public void setEncryption(@NotNull Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.encryption = encryption;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    @Override // apptentive.com.android.feedback.conversation.ConversationSerializer
    public void setRoster(@NotNull ConversationRoster conversationRoster) throws apptentive.com.android.core.g {
        Intrinsics.checkNotNullParameter(conversationRoster, "conversationRoster");
        this.conversationRoster = conversationRoster;
        saveRoster(conversationRoster);
    }
}
