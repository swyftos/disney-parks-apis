package apptentive.com.android.feedback.utils;

import apptentive.com.android.core.ApptentiveException;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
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
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.UUIDUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RosterUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0002J \u0010#\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0007J\u000e\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0013R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006*"}, d2 = {"Lapptentive/com/android/feedback/utils/RosterUtils;", "", "()V", "conversationRepository", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "getConversationRepository", "()Lapptentive/com/android/feedback/conversation/ConversationRepository;", "conversationRepository$delegate", "Lkotlin/Lazy;", "messageRepository", "Lapptentive/com/android/feedback/message/MessageRepository;", "getMessageRepository", "()Lapptentive/com/android/feedback/message/MessageRepository;", "messageRepository$delegate", "findAndRemoveMatchingLoggedOutConversation", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "loggedOut", "", "subject", "", "getActiveConversationMetaData", "hasNoConversationCache", "", "initializeRoster", "", "mergeLegacyRoster", "legacyRoster", "Lapptentive/com/android/feedback/conversation/ConversationRoster;", "updateEncryptionForLoggedInConversation", "loggedInState", "Lapptentive/com/android/feedback/conversation/ConversationState$LoggedIn;", "updateRepositories", "conversationRoster", "encryption", "Lapptentive/com/android/encryption/Encryption;", "updateRosterForLogin", "encryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "wrapperEncryption", "", "updateRosterForLogout", "conversationId", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RosterUtils {
    public static final RosterUtils INSTANCE = new RosterUtils();

    /* JADX INFO: renamed from: conversationRepository$delegate, reason: from kotlin metadata */
    private static final Lazy conversationRepository = LazyKt.lazy(new Function0<ConversationRepository>() { // from class: apptentive.com.android.feedback.utils.RosterUtils$conversationRepository$2
        /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ConversationRepository m217invoke() throws MissingProviderException {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(ConversationRepository.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + ConversationRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj != null) {
                return (ConversationRepository) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationRepository");
        }
    });

    /* JADX INFO: renamed from: messageRepository$delegate, reason: from kotlin metadata */
    private static final Lazy messageRepository = LazyKt.lazy(new Function0<MessageRepository>() { // from class: apptentive.com.android.feedback.utils.RosterUtils$messageRepository$2
        /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final MessageRepository m218invoke() throws MissingProviderException {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(MessageRepository.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + MessageRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj != null) {
                return (MessageRepository) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageRepository");
        }
    });

    private RosterUtils() {
    }

    private final ConversationRepository getConversationRepository() {
        return (ConversationRepository) conversationRepository.getValue();
    }

    private final MessageRepository getMessageRepository() {
        return (MessageRepository) messageRepository.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.ApptentiveException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    public final void initializeRoster() throws ApptentiveException {
        try {
            ConversationRoster conversationRosterInitializeRepositoryWithRoster = getConversationRepository().initializeRepositoryWithRoster();
            ConversationMetaData activeConversation = conversationRosterInitializeRepositoryWithRoster.getActiveConversation();
            ConversationState state = activeConversation != null ? activeConversation.getState() : null;
            ConversationState.LoggedIn loggedIn = state instanceof ConversationState.LoggedIn ? (ConversationState.LoggedIn) state : null;
            if (loggedIn != null) {
                INSTANCE.updateEncryptionForLoggedInConversation(loggedIn);
            }
            DefaultStateMachine.INSTANCE.setConversationRoster(conversationRosterInitializeRepositoryWithRoster);
            getConversationRepository().updateConversationRoster(conversationRosterInitializeRepositoryWithRoster);
        } catch (Exception e) {
            if (!ThrottleUtils.INSTANCE.shouldThrottleReset(ThrottleUtils.ROSTER_TYPE)) {
                LogTags logTags = LogTags.INSTANCE;
                Log.e(logTags.getCONVERSATION(), "Cannot load existing roster", e);
                Log.d(logTags.getCONVERSATION(), "Deserialization failure, deleting the conversation files");
                FileUtil fileUtil = FileUtil.INSTANCE;
                fileUtil.deleteUnrecoverableStorageFiles(FileUtil.getInternalDir$default(fileUtil, FileStorageUtil.CONVERSATION_DIR, false, 2, null));
                ConversationRoster conversationRosterInitializeRepositoryWithRoster2 = getConversationRepository().initializeRepositoryWithRoster();
                DefaultStateMachine.INSTANCE.setConversationRoster(conversationRosterInitializeRepositoryWithRoster2);
                getConversationRepository().updateConversationRoster(conversationRosterInitializeRepositoryWithRoster2);
                return;
            }
            throw new ConversationSerializationException("Cannot load existing roster, roster reset throttled", e);
        }
    }

    public final void mergeLegacyRoster(ConversationRoster legacyRoster) {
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
        getConversationRepository().updateConversationRoster(conversationRoster);
    }

    private final void updateEncryptionForLoggedInConversation(ConversationState.LoggedIn loggedInState) {
        if (RosterUtilsKt.isMarshmallowOrGreater()) {
            EncryptionKey encryptionKey = EncryptionUtilsKt.getEncryptionKey(loggedInState.getEncryptionWrapperBytes(), loggedInState.getSubject());
            DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
            defaultStateMachine.setEncryption(new AESEncryption23(encryptionKey));
            getConversationRepository().updateEncryption(defaultStateMachine.getEncryption());
        }
    }

    public final void updateRosterForLogout(String conversationId) {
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
        getConversationRepository().saveRoster(conversationRoster);
    }

    public final void updateRosterForLogin(String subject, EncryptionKey encryptionKey, byte[] wrapperEncryption) {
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
        } else if (activeConversation != null && (activeConversation.getState() instanceof ConversationState.LoggedIn)) {
            conversationRoster.setActiveConversation(ConversationMetaData.copy$default(conversationMetaData, null, activeConversation.getPath(), 1, null));
        } else {
            conversationRoster.setActiveConversation(ConversationMetaData.copy$default(conversationMetaData, null, "conversations/" + UUIDUtils.generateUUID(), 1, null));
        }
        AESEncryption23 aESEncryption23 = new AESEncryption23(encryptionKey);
        conversationRoster.setLoggedOut(mutableList);
        defaultStateMachine.setEncryption(aESEncryption23);
        defaultStateMachine.setConversationRoster(conversationRoster);
        updateRepositories(conversationRoster, aESEncryption23);
        getConversationRepository().saveRoster(conversationRoster);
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

    private final void updateRepositories(ConversationRoster conversationRoster, Encryption encryption) {
        DefaultStateMachine.INSTANCE.setConversationRoster(conversationRoster);
        getConversationRepository().updateConversationRoster(conversationRoster);
        getConversationRepository().updateEncryption(encryption);
        getMessageRepository().updateConversationRoster(conversationRoster);
        getMessageRepository().updateEncryption(encryption);
    }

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
}
