package apptentive.com.android.feedback.utils;

import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import cb.a;
import fb.d;
import fb.f;
import fb.g;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\tH\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\tH\u0007J\b\u0010\u000f\u001a\u00020\tH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0007J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/feedback/utils/FileStorageUtil;", "", "()V", "CONVERSATION_DIR", "", "PREFETCH_DIR", "deleteMessageFile", "", "getConversationDir", "Ljava/io/File;", "getConversationDirForActiveUser", "directory", "getConversationFile", "getConversationFileForActiveUser", "getManifestFile", "getMessagesFile", "getMessagesFileForActiveUser", "getPrefetchDirForActiveUser", "getPrefetchFileForActiveUser", "fileName", "getRosterFile", "id", "getStoredMessagesFile", "roster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "hasStoragePriorToMultiUserSupport", "", "hasStoragePriorToSkipLogic", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FileStorageUtil {

    @NotNull
    public static final String CONVERSATION_DIR = "conversations";

    @NotNull
    public static final FileStorageUtil INSTANCE = new FileStorageUtil();

    @NotNull
    private static final String PREFETCH_DIR = "prefetch";

    private FileStorageUtil() {
    }

    private final File getConversationDirForActiveUser(String directory) {
        return FileUtil.INSTANCE.getInternalDir(directory, true);
    }

    public final void deleteMessageFile() {
        d.n(g.a.f(), "Message cache is deleted to support the new encryption setting");
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        File storedMessagesFile = getStoredMessagesFile(defaultStateMachine.getConversationRoster());
        File messagesFile = getMessagesFile();
        FileUtil fileUtil = FileUtil.INSTANCE;
        fileUtil.deleteFile(messagesFile.getPath());
        File storedMessagesFile2 = getStoredMessagesFile(defaultStateMachine.getConversationRoster());
        if (storedMessagesFile != null) {
            fileUtil.deleteFile(storedMessagesFile2 != null ? storedMessagesFile2.getPath() : null);
        }
    }

    @NotNull
    public final File getConversationDir() {
        return FileUtil.INSTANCE.getInternalDir(CONVERSATION_DIR, true);
    }

    @NotNull
    public final File getConversationFile() {
        return new File(getConversationDir(), "conversation.bin");
    }

    @NotNull
    public final File getConversationFileForActiveUser(@NotNull String directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return new File(getConversationDirForActiveUser(directory), "conversation.bin");
    }

    @NotNull
    public final File getManifestFile() {
        return new File(getConversationDir(), "manifest.bin");
    }

    @NotNull
    public final File getMessagesFile() {
        return new File(getConversationDir(), "messages.bin");
    }

    @NotNull
    public final File getMessagesFileForActiveUser(@NotNull String directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return new File(getConversationDirForActiveUser(directory), "messages.bin");
    }

    @NotNull
    public final File getPrefetchDirForActiveUser(@NotNull String directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return FileUtil.INSTANCE.getInternalDir(directory + "/prefetch", true);
    }

    @NotNull
    public final File getPrefetchFileForActiveUser(@NotNull String directory, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new File(getPrefetchDirForActiveUser(directory), fileName);
    }

    @NotNull
    public final File getRosterFile(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new File(getConversationDir(), "roster" + EncryptionUtilsKt.sha256(id2) + ".bin");
    }

    @Nullable
    public final File getStoredMessagesFile(@NotNull ConversationRoster roster) {
        String path;
        Intrinsics.checkNotNullParameter(roster, "roster");
        if (hasStoragePriorToMultiUserSupport()) {
            return getMessagesFile();
        }
        f fVarP = g.a.p();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Setting message file from roster meta data: ");
        ConversationMetaData activeConversation = roster.getActiveConversation();
        sb2.append(activeConversation != null ? activeConversation.getPath() : null);
        d.b(fVarP, sb2.toString());
        ConversationMetaData activeConversation2 = roster.getActiveConversation();
        if (activeConversation2 == null || (path = activeConversation2.getPath()) == null) {
            return null;
        }
        return INSTANCE.getMessagesFileForActiveUser(path);
    }

    public final boolean hasStoragePriorToMultiUserSupport() {
        String strC = a.C0013a.c(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore(), "com.apptentive.sdk.coreinfo", "sdk_version", null, 4, null);
        if (strC.length() == 0) {
            strC = null;
        }
        return (FileUtil.INSTANCE.hasOldConversationStorage() && strC == null) || Intrinsics.areEqual(strC, "6.1.0");
    }

    public final boolean hasStoragePriorToSkipLogic() {
        String strC = a.C0013a.c(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore(), "com.apptentive.sdk.coreinfo", "sdk_version", null, 4, null);
        if (strC.length() == 0) {
            strC = null;
        }
        return strC == null && FileUtil.INSTANCE.containsFiles(CONVERSATION_DIR);
    }
}
