package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.g;
import apptentive.com.android.core.p;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.encryption.EncryptionNoOp;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRepository;
import apptentive.com.android.feedback.conversation.ConversationRoster;
import apptentive.com.android.feedback.conversation.ConversationSerializationException;
import apptentive.com.android.feedback.conversation.ConversationState;
import apptentive.com.android.feedback.message.MessageRepository;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import fb.d;
import fb.n;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\b¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/utils/RosterUtils;", "", "()V", "findAndRemoveMatchingLoggedOutConversation", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "loggedOut", "", "subject", "", "getActiveConversationMetaData", "hasNoConversationCache", "", "initializeRoster", "", "mergeLegacyRoster", "legacyRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "updateEncryptionForLoggedInConversation", "loggedInState", "Lapptentive/com/android/feedback/conversation/ConversationState$LoggedIn;", "updateRepositories", "conversationRoster", "encryption", "Lapptentive/com/android/encryption/Encryption;", "updateRosterForLogin", "encryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "wrapperEncryption", "", "updateRosterForLogout", "conversationId", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RosterUtils {

    @NotNull
    public static final RosterUtils INSTANCE = new RosterUtils();

    private RosterUtils() {
    }

    private final ConversationMetaData findAndRemoveMatchingLoggedOutConversation(List<ConversationMetaData> loggedOut, String subject) {
        Object next;
        Iterator<T> it = loggedOut.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ConversationMetaData conversationMetaData = (ConversationMetaData) next;
            if (conversationMetaData.getState() instanceof ConversationState.LoggedOut) {
                ConversationState state = conversationMetaData.getState();
                Intrinsics.checkNotNull(state, "null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationState.LoggedOut");
                if (Intrinsics.areEqual(((ConversationState.LoggedOut) state).getSubject(), subject)) {
                    break;
                }
            }
        }
        ConversationMetaData conversationMetaData2 = (ConversationMetaData) next;
        if (conversationMetaData2 == null) {
            return null;
        }
        loggedOut.remove(conversationMetaData2);
        return conversationMetaData2;
    }

    private final void updateEncryptionForLoggedInConversation(ConversationState.LoggedIn loggedInState) {
        EncryptionKey encryptionKey = EncryptionUtilsKt.getEncryptionKey(loggedInState.getEncryptionWrapperBytes(), loggedInState.getSubject());
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        defaultStateMachine.setEncryption(new AESEncryption23(encryptionKey));
        ApptentiveKitSDKState.INSTANCE.getConversationRepository$apptentive_feedback_release().updateEncryption(defaultStateMachine.getEncryption());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    private final void updateRepositories(ConversationRoster conversationRoster, Encryption encryption) throws p {
        ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
        ConversationRepository conversationRepository$apptentive_feedback_release = apptentiveKitSDKState.getConversationRepository$apptentive_feedback_release();
        MessageRepository messageRepository = apptentiveKitSDKState.getMessageRepository();
        DefaultStateMachine.INSTANCE.setConversationRoster(conversationRoster);
        conversationRepository$apptentive_feedback_release.updateConversationRoster(conversationRoster);
        conversationRepository$apptentive_feedback_release.updateEncryption(encryption);
        messageRepository.updateConversationRoster(conversationRoster);
        messageRepository.updateEncryption(encryption);
    }

    @Nullable
    public final ConversationMetaData getActiveConversationMetaData() {
        return DefaultStateMachine.INSTANCE.getConversationRoster().getActiveConversation();
    }

    public final boolean hasNoConversationCache() {
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        if (defaultStateMachine.getConversationRoster().getActiveConversation() != null) {
            ConversationMetaData activeConversation = defaultStateMachine.getConversationRoster().getActiveConversation();
            if (!((activeConversation != null ? activeConversation.getState() : null) instanceof ConversationState.Undefined)) {
                return false;
            }
        }
        return defaultStateMachine.getConversationRoster().getLoggedOut().isEmpty();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    public final void initializeRoster() throws p, g {
        ConversationRepository conversationRepository$apptentive_feedback_release = ApptentiveKitSDKState.INSTANCE.getConversationRepository$apptentive_feedback_release();
        try {
            ConversationRoster conversationRosterInitializeRepositoryWithRoster = conversationRepository$apptentive_feedback_release.initializeRepositoryWithRoster();
            ConversationMetaData activeConversation = conversationRosterInitializeRepositoryWithRoster.getActiveConversation();
            ConversationState state = activeConversation != null ? activeConversation.getState() : null;
            ConversationState.LoggedIn loggedIn = state instanceof ConversationState.LoggedIn ? (ConversationState.LoggedIn) state : null;
            if (loggedIn != null) {
                INSTANCE.updateEncryptionForLoggedInConversation(loggedIn);
            }
            DefaultStateMachine.INSTANCE.setConversationRoster(conversationRosterInitializeRepositoryWithRoster);
            conversationRepository$apptentive_feedback_release.updateConversationRoster(conversationRosterInitializeRepositoryWithRoster);
        } catch (Exception e) {
            if (ThrottleUtils.INSTANCE.shouldThrottleReset(ThrottleUtils.ROSTER_TYPE)) {
                throw new ConversationSerializationException("Cannot load existing roster, roster reset throttled", e);
            }
            fb.g gVar = fb.g.a;
            d.e(gVar.c(), "Cannot load existing roster", e);
            d.b(gVar.c(), "Deserialization failure, deleting the conversation files");
            FileUtil fileUtil = FileUtil.INSTANCE;
            fileUtil.deleteUnrecoverableStorageFiles(FileUtil.getInternalDir$default(fileUtil, FileStorageUtil.CONVERSATION_DIR, false, 2, null));
            ConversationRoster conversationRosterInitializeRepositoryWithRoster2 = conversationRepository$apptentive_feedback_release.initializeRepositoryWithRoster();
            DefaultStateMachine.INSTANCE.setConversationRoster(conversationRosterInitializeRepositoryWithRoster2);
            conversationRepository$apptentive_feedback_release.updateConversationRoster(conversationRosterInitializeRepositoryWithRoster2);
        }
    }

    public final void mergeLegacyRoster(@NotNull ConversationRoster legacyRoster) {
        Intrinsics.checkNotNullParameter(legacyRoster, "legacyRoster");
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        ConversationRoster conversationRoster = defaultStateMachine.getConversationRoster();
        conversationRoster.setActiveConversation(legacyRoster.getActiveConversation());
        conversationRoster.setLoggedOut(CollectionsKt.plus(legacyRoster.getLoggedOut(), conversationRoster.getLoggedOut()));
        ConversationMetaData activeConversation = conversationRoster.getActiveConversation();
        if (activeConversation != null && (activeConversation.getState() instanceof ConversationState.LoggedIn)) {
            RosterUtils rosterUtils = INSTANCE;
            ConversationState state = activeConversation.getState();
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationState.LoggedIn");
            rosterUtils.updateEncryptionForLoggedInConversation((ConversationState.LoggedIn) state);
        }
        defaultStateMachine.setConversationRoster(conversationRoster);
        ApptentiveKitSDKState.INSTANCE.getConversationRepository$apptentive_feedback_release().updateConversationRoster(conversationRoster);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void updateRosterForLogin(@NotNull String subject, @NotNull EncryptionKey encryptionKey, @NotNull byte[] wrapperEncryption) throws p {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(encryptionKey, "encryptionKey");
        Intrinsics.checkNotNullParameter(wrapperEncryption, "wrapperEncryption");
        if (AndroidSDKVersion.INSTANCE.getSDKVersion() < 23) {
            return;
        }
        DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
        ConversationRoster conversationRoster = defaultStateMachine.getConversationRoster();
        ConversationMetaData activeConversation = conversationRoster.getActiveConversation();
        List<ConversationMetaData> mutableList = CollectionsKt.toMutableList(conversationRoster.getLoggedOut());
        ConversationMetaData conversationMetaData = new ConversationMetaData(new ConversationState.LoggedIn(subject, wrapperEncryption), "");
        ConversationMetaData conversationMetaDataFindAndRemoveMatchingLoggedOutConversation = findAndRemoveMatchingLoggedOutConversation(mutableList, subject);
        if (activeConversation != null && (activeConversation.getState() instanceof ConversationState.Anonymous)) {
            conversationRoster.setActiveConversation(ConversationMetaData.copy$default(conversationMetaData, null, activeConversation.getPath(), 1, null));
        } else if (activeConversation == null && conversationMetaDataFindAndRemoveMatchingLoggedOutConversation != null && !FileUtil.INSTANCE.isConversationCacheStoredInLegacyFormat(conversationMetaDataFindAndRemoveMatchingLoggedOutConversation.getPath())) {
            conversationRoster.setActiveConversation(ConversationMetaData.copy$default(conversationMetaData, null, conversationMetaDataFindAndRemoveMatchingLoggedOutConversation.getPath(), 1, null));
        } else if (activeConversation == null || !(activeConversation.getState() instanceof ConversationState.LoggedIn)) {
            conversationRoster.setActiveConversation(ConversationMetaData.copy$default(conversationMetaData, null, "conversations/" + n.a(), 1, null));
        } else {
            conversationRoster.setActiveConversation(ConversationMetaData.copy$default(conversationMetaData, null, activeConversation.getPath(), 1, null));
        }
        AESEncryption23 aESEncryption23 = new AESEncryption23(encryptionKey);
        conversationRoster.setLoggedOut(mutableList);
        defaultStateMachine.setEncryption(aESEncryption23);
        defaultStateMachine.setConversationRoster(conversationRoster);
        updateRepositories(conversationRoster, aESEncryption23);
        ApptentiveKitSDKState.INSTANCE.getConversationRepository$apptentive_feedback_release().saveRoster(conversationRoster);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void updateRosterForLogout(@NotNull String conversationId) throws p {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConversationRoster conversationRoster = DefaultStateMachine.INSTANCE.getConversationRoster();
        ConversationMetaData activeConversation = conversationRoster.getActiveConversation();
        List<ConversationMetaData> mutableList = CollectionsKt.toMutableList(conversationRoster.getLoggedOut());
        if (activeConversation != null) {
            ConversationState state = activeConversation.getState();
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationState.LoggedIn");
            mutableList.add(new ConversationMetaData(new ConversationState.LoggedOut(conversationId, ((ConversationState.LoggedIn) state).getSubject()), activeConversation.getPath()));
        }
        conversationRoster.setActiveConversation(null);
        conversationRoster.setLoggedOut(mutableList);
        updateRepositories(conversationRoster, new EncryptionNoOp());
        ApptentiveKitSDKState.INSTANCE.getConversationRepository$apptentive_feedback_release().saveRoster(conversationRoster);
    }
}
