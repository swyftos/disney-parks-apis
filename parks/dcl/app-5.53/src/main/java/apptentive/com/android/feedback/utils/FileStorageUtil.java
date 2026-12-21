package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTag;
import apptentive.com.android.util.LogTags;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileStorageUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\tH\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\tH\u0007J\b\u0010\u000f\u001a\u00020\tH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0007J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/feedback/utils/FileStorageUtil;", "", "()V", "CONVERSATION_DIR", "", "PREFETCH_DIR", "deleteMessageFile", "", "getConversationDir", "Ljava/io/File;", "getConversationDirForActiveUser", "directory", "getConversationFile", "getConversationFileForActiveUser", "getManifestFile", "getMessagesFile", "getMessagesFileForActiveUser", "getPrefetchDirForActiveUser", "getPrefetchFileForActiveUser", "fileName", "getRosterFile", "id", "getStoredMessagesFile", "roster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "hasStoragePriorToMultiUserSupport", "", "hasStoragePriorToSkipLogic", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FileStorageUtil {
    public static final String CONVERSATION_DIR = "conversations";
    public static final FileStorageUtil INSTANCE = new FileStorageUtil();
    public static final String PREFETCH_DIR = "prefetch";

    private FileStorageUtil() {
    }

    public final File getConversationFile() {
        return new File(getConversationDir(), "conversation.bin");
    }

    public final File getConversationFileForActiveUser(String directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return new File(getConversationDirForActiveUser(directory), "conversation.bin");
    }

    public final File getPrefetchFileForActiveUser(String directory, String fileName) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new File(getPrefetchDirForActiveUser(directory), fileName);
    }

    public final File getManifestFile() {
        return new File(getConversationDir(), "manifest.bin");
    }

    public final File getConversationDir() {
        return FileUtil.INSTANCE.getInternalDir(CONVERSATION_DIR, true);
    }

    public final File getPrefetchDirForActiveUser(String directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return FileUtil.INSTANCE.getInternalDir(directory + "/prefetch", true);
    }

    private final File getConversationDirForActiveUser(String directory) {
        return FileUtil.INSTANCE.getInternalDir(directory, true);
    }

    public final File getMessagesFile() {
        return new File(getConversationDir(), "messages.bin");
    }

    public final File getMessagesFileForActiveUser(String directory) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        return new File(getConversationDirForActiveUser(directory), "messages.bin");
    }

    public final File getRosterFile(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new File(getConversationDir(), "roster" + EncryptionUtilsKt.sha256(id) + ".bin");
    }

    public final File getStoredMessagesFile(ConversationRoster roster) {
        String path;
        Intrinsics.checkNotNullParameter(roster, "roster");
        if (hasStoragePriorToMultiUserSupport()) {
            return getMessagesFile();
        }
        LogTag message_center = LogTags.INSTANCE.getMESSAGE_CENTER();
        StringBuilder sb = new StringBuilder();
        sb.append("Setting message file from roster meta data: ");
        ConversationMetaData activeConversation = roster.getActiveConversation();
        sb.append(activeConversation != null ? activeConversation.getPath() : null);
        Log.d(message_center, sb.toString());
        ConversationMetaData activeConversation2 = roster.getActiveConversation();
        if (activeConversation2 == null || (path = activeConversation2.getPath()) == null) {
            return null;
        }
        return INSTANCE.getMessagesFileForActiveUser(path);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final boolean hasStoragePriorToMultiUserSupport() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        String string$default = AndroidSharedPrefDataStore.DefaultImpls.getString$default((AndroidSharedPrefDataStore) obj, "com.apptentive.sdk.coreinfo", "sdk_version", null, 4, null);
        String str = string$default.length() != 0 ? string$default : null;
        return (FileUtil.INSTANCE.hasOldConversationStorage() && str == null) || Intrinsics.areEqual(str, "6.1.0");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final boolean hasStoragePriorToSkipLogic() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        String string$default = AndroidSharedPrefDataStore.DefaultImpls.getString$default((AndroidSharedPrefDataStore) obj, "com.apptentive.sdk.coreinfo", "sdk_version", null, 4, null);
        return (string$default.length() != 0 ? string$default : null) == null && FileUtil.INSTANCE.containsFiles(CONVERSATION_DIR);
    }

    public final void deleteMessageFile() {
        Log.w(LogTags.INSTANCE.getCRYPTOGRAPHY(), "Message cache is deleted to support the new encryption setting");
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
}
