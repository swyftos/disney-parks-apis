package apptentive.com.android.feedback.conversation;

import apptentive.com.android.core.ApptentiveException;
import apptentive.com.android.core.BehaviorSubject;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Observable;
import apptentive.com.android.core.Provider;
import apptentive.com.android.core.TypeAliasesKt;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.encryption.EncryptionKeyKt;
import apptentive.com.android.encryption.KeyResolver23;
import apptentive.com.android.feedback.Constants;
import apptentive.com.android.feedback.LoginResult;
import apptentive.com.android.feedback.PrefetchManager;
import apptentive.com.android.feedback.backend.ConversationFetchResponse;
import apptentive.com.android.feedback.backend.ConversationService;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.criteria.DateTime;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.model.AppRelease;
import apptentive.com.android.feedback.model.Configuration;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.model.VersionHistory;
import apptentive.com.android.feedback.model.VersionHistoryItem;
import apptentive.com.android.feedback.platform.AndroidUtils;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.feedback.platform.SDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.EncryptionUtilsKt;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.JwtUtils;
import apptentive.com.android.feedback.utils.RosterUtils;
import apptentive.com.android.feedback.utils.RosterUtilsKt;
import apptentive.com.android.feedback.utils.ThrottleUtils;
import apptentive.com.android.network.UnexpectedResponseException;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.serialization.json.JsonException;
import apptentive.com.android.util.GeneralUtilsKt;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTag;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.Result;
import com.apptentive.android.sdk.conversation.ConversationData;
import com.apptentive.android.sdk.conversation.ConversationDataConverterKt;
import com.apptentive.android.sdk.conversation.LegacyConversationManager;
import com.apptentive.android.sdk.conversation.LegacyConversationMetadata;
import com.apptentive.android.sdk.conversation.LegacyConversationMetadataItem;
import java.io.File;
import java.util.Map;
import java.util.Set;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000eJ\u000e\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000eJ\u0006\u0010$\u001a\u00020!J \u0010%\u001a\u00020\u000e2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0002JD\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'2%\b\u0002\u0010,\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020!\u0018\u00010-H\u0001¢\u0006\u0002\b2J\u0018\u00103\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002J1\u00104\u001a\u00020!2'\u00105\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020!06¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020!0-H\u0002J\u0006\u00107\u001a\u00020\u000eJ \u00108\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020\u000eH\u0003J\u000f\u0010<\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b=JX\u0010>\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010'2%\b\u0002\u0010,\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020!\u0018\u00010-H\u0001¢\u0006\u0002\b@J'\u0010A\u001a\u00020!2\u0018\u00105\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020!06\u0012\u0004\u0012\u00020!0-H\u0000¢\u0006\u0002\bBJ\u0006\u0010C\u001a\u00020!J*\u0010D\u001a\u00020!2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G0F2\b\b\u0002\u0010I\u001a\u00020\nJ\u000e\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020LJ\u000e\u0010M\u001a\u00020!2\u0006\u0010N\u001a\u00020'J \u0010O\u001a\u00020!2\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G0FJ\u0010\u0010P\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000eH\u0003J\r\u0010Q\u001a\u00020!H\u0000¢\u0006\u0002\bRJ\u000e\u0010S\u001a\u00020!2\u0006\u0010T\u001a\u00020'J\b\u0010U\u001a\u00020!H\u0007J1\u0010V\u001a\u00020!2'\u00105\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020!06¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020!0-H\u0007J\b\u0010W\u001a\u00020!H\u0007J\u0010\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020ZH\u0002J\n\u0010[\u001a\u0004\u0018\u00010\u000eH\u0002J\u001e\u0010\\\u001a\u00020!2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020bJ&\u0010c\u001a\u00020!2\b\u0010d\u001a\u0004\u0018\u00010'2\b\u0010e\u001a\u0004\u0018\u00010'2\b\u0010f\u001a\u0004\u0018\u00010gH\u0002J\u000e\u0010h\u001a\u00020!2\u0006\u0010i\u001a\u00020jJ\u000e\u0010k\u001a\u00020!2\u0006\u0010l\u001a\u00020mJ\u000e\u0010n\u001a\u00020!2\u0006\u0010o\u001a\u00020pJ@\u0010q\u001a\u00020!2\n\u0010*\u001a\u00060'j\u0002`r2%\b\u0002\u00105\u001a\u001f\u0012\u0013\u0012\u00110.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020!\u0018\u00010-H\u0000¢\u0006\u0002\bsR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationManager;", "", "conversationRepository", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "conversationService", "Lapptentive/com/android/feedback/backend/ConversationService;", "legacyConversationManagerProvider", "Lapptentive/com/android/core/Provider;", "Lcom/apptentive/android/sdk/conversation/LegacyConversationManager;", "isDebuggable", "", "(Lapptentive/com/android/feedback/conversation/ConversationRepository;Lapptentive/com/android/feedback/backend/ConversationService;Lapptentive/com/android/core/Provider;Z)V", "activeConversation", "Lapptentive/com/android/core/Observable;", "Lapptentive/com/android/feedback/model/Conversation;", "getActiveConversation", "()Lapptentive/com/android/core/Observable;", "activeConversationSubject", "Lapptentive/com/android/core/BehaviorSubject;", "deviceUpdateSubject", "deviceupdate", "getDeviceupdate", "isDeviceUpdateCheckDone", "()Z", "setDeviceUpdateCheckDone", "(Z)V", "isSDKAppReleaseCheckDone", "setSDKAppReleaseCheckDone", "isUsingLocalManifest", "sdkAppReleaseUpdate", "getSdkAppReleaseUpdate", "sdkAppReleaseUpdateSubject", "checkForDeviceUpdates", "", "conversation", "checkForSDKAppReleaseUpdates", "clear", "createConversation", "conversationId", "", "conversationToken", "createConversationAndLogin", "jwtToken", "subject", "loginCallback", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/LoginResult;", "Lkotlin/ParameterName;", "name", "result", "createConversationAndLogin$apptentive_feedback_release", "fetchEngagementManifest", "fetchNewConversationToken", "callback", "Lapptentive/com/android/util/Result;", "getConversation", "handleConversationLoadedFromCache", "state", "Lapptentive/com/android/feedback/conversation/ConversationState;", "loadActiveConversation", "loadExistingConversation", "loadExistingConversation$apptentive_feedback_release", "loginSession", "legacyConversationPath", "loginSession$apptentive_feedback_release", "logoutSession", "logoutSession$apptentive_feedback_release", "onEncryptionSetupComplete", "recordCurrentResponse", "interactionResponses", "", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "reset", "recordEvent", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "recordInteraction", "interactionId", "recordInteractionResponses", "saveConversation", "setManifestExpired", "setManifestExpired$apptentive_feedback_release", "setTestManifestFromLocal", "json", "tryFetchAppConfiguration", "tryFetchConversationToken", "tryFetchEngagementManifest", "tryMigrateEncryptedLoggedOutLegacyConversation", "conversationMetaDataItem", "Lcom/apptentive/android/sdk/conversation/LegacyConversationMetadataItem;", "tryMigrateLegacyConversation", "updateAppReleaseSDK", "sdk", "Lapptentive/com/android/feedback/model/SDK;", "appRelease", "Lapptentive/com/android/feedback/model/AppRelease;", "versionHistory", "Lapptentive/com/android/feedback/model/VersionHistory;", "updateConversationCredentialProvider", "id", "token", "payloadEncryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "updateDevice", "device", "Lapptentive/com/android/feedback/model/Device;", "updateEncryption", "encryption", "Lapptentive/com/android/encryption/Encryption;", "updatePerson", "person", "Lapptentive/com/android/feedback/model/Person;", "updateToken", "Lapptentive/com/android/feedback/utils/JwtString;", "updateToken$apptentive_feedback_release", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConversationManager {
    private final BehaviorSubject<Conversation> activeConversationSubject;
    private final ConversationRepository conversationRepository;
    private final ConversationService conversationService;
    private final BehaviorSubject<Boolean> deviceUpdateSubject;
    private final boolean isDebuggable;
    private boolean isDeviceUpdateCheckDone;
    private boolean isSDKAppReleaseCheckDone;
    private boolean isUsingLocalManifest;
    private final Provider<LegacyConversationManager> legacyConversationManagerProvider;
    private final BehaviorSubject<Boolean> sdkAppReleaseUpdateSubject;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.ApptentiveException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public ConversationManager(ConversationRepository conversationRepository, ConversationService conversationService, Provider<LegacyConversationManager> provider, boolean z) throws ApptentiveException, MissingProviderException {
        Intrinsics.checkNotNullParameter(conversationRepository, "conversationRepository");
        Intrinsics.checkNotNullParameter(conversationService, "conversationService");
        Intrinsics.checkNotNullParameter(provider, "legacyConversationManagerProvider");
        this.conversationRepository = conversationRepository;
        this.conversationService = conversationService;
        this.legacyConversationManagerProvider = provider;
        this.isDebuggable = z;
        Boolean bool = Boolean.FALSE;
        this.sdkAppReleaseUpdateSubject = new BehaviorSubject<>(bool);
        this.deviceUpdateSubject = new BehaviorSubject<>(bool);
        Conversation conversationLoadActiveConversation = loadActiveConversation();
        Provider provider2 = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider2 == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider2.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        ((AndroidSharedPrefDataStore) obj).putString("com.apptentive.sdk.coreinfo", "sdk_version", Constants.SDK_VERSION);
        updateConversationCredentialProvider(conversationLoadActiveConversation.getConversationId(), conversationLoadActiveConversation.getConversationToken(), null);
        this.activeConversationSubject = new BehaviorSubject<>(conversationLoadActiveConversation);
    }

    public final Observable<Conversation> getActiveConversation() {
        return this.activeConversationSubject;
    }

    public final Observable<Boolean> getSdkAppReleaseUpdate() {
        return this.sdkAppReleaseUpdateSubject;
    }

    public final Observable<Boolean> getDeviceupdate() {
        return this.deviceUpdateSubject;
    }

    /* JADX INFO: renamed from: isSDKAppReleaseCheckDone, reason: from getter */
    public final boolean getIsSDKAppReleaseCheckDone() {
        return this.isSDKAppReleaseCheckDone;
    }

    public final void setSDKAppReleaseCheckDone(boolean z) {
        this.isSDKAppReleaseCheckDone = z;
    }

    /* JADX INFO: renamed from: isDeviceUpdateCheckDone, reason: from getter */
    public final boolean getIsDeviceUpdateCheckDone() {
        return this.isDeviceUpdateCheckDone;
    }

    public final void setDeviceUpdateCheckDone(boolean z) {
        this.isDeviceUpdateCheckDone = z;
    }

    /* JADX INFO: renamed from: apptentive.com.android.feedback.conversation.ConversationManager$onEncryptionSetupComplete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class C00701 extends FunctionReferenceImpl implements Function1<Conversation, Unit> {
        C00701(Object obj) {
            super(1, obj, ConversationManager.class, "saveConversation", "saveConversation(Lapptentive/com/android/feedback/model/Conversation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Conversation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "p0");
            ((ConversationManager) ((CallableReference) this).receiver).saveConversation(conversation);
        }
    }

    /* JADX INFO: renamed from: apptentive.com.android.feedback.conversation.ConversationManager$onEncryptionSetupComplete$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Conversation, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, ConversationManager.class, "checkForSDKAppReleaseUpdates", "checkForSDKAppReleaseUpdates(Lapptentive/com/android/feedback/model/Conversation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Conversation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "p0");
            ((ConversationManager) ((CallableReference) this).receiver).checkForSDKAppReleaseUpdates(conversation);
        }
    }

    public final void onEncryptionSetupComplete() {
        this.activeConversationSubject.observe(new C00701(this));
        getActiveConversation().observe(new AnonymousClass2(this));
        getActiveConversation().observe(new AnonymousClass3(this));
    }

    /* JADX INFO: renamed from: apptentive.com.android.feedback.conversation.ConversationManager$onEncryptionSetupComplete$3, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Conversation, Unit> {
        AnonymousClass3(Object obj) {
            super(1, obj, ConversationManager.class, "checkForDeviceUpdates", "checkForDeviceUpdates(Lapptentive/com/android/feedback/model/Conversation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Conversation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "p0");
            ((ConversationManager) ((CallableReference) this).receiver).checkForDeviceUpdates(conversation);
        }
    }

    public final void tryFetchConversationToken(Function1<? super Result<Unit>, Unit> callback) {
        ConversationState state;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversation = (Conversation) getActiveConversation().getValue();
        String conversationToken = conversation.getConversationToken();
        String conversationId = conversation.getConversationId();
        if (conversationToken != null && conversationId != null) {
            ConversationMetaData activeConversationMetaData = RosterUtils.INSTANCE.getActiveConversationMetaData();
            if (activeConversationMetaData == null || (state = activeConversationMetaData.getState()) == null) {
                return;
            }
            handleConversationLoadedFromCache(conversationId, conversationToken, state);
            callback.invoke(new Result.Success(Unit.INSTANCE));
            return;
        }
        if (GeneralUtilsKt.isAllNull(conversationId, conversationToken)) {
            DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
            if (!defaultStateMachine.getConversationRoster().getLoggedOut().isEmpty()) {
                defaultStateMachine.onEvent(SDKEvent.SDKLaunchedAsLoggedOut.INSTANCE);
                callback.invoke(new Result.Success(Unit.INSTANCE));
                return;
            }
        }
        fetchNewConversationToken(callback);
    }

    private final void handleConversationLoadedFromCache(String conversationId, String conversationToken, ConversationState state) {
        EncryptionKey encryptionKey;
        if ((state instanceof ConversationState.LoggedIn) && RosterUtilsKt.isMarshmallowOrGreater()) {
            ConversationState.LoggedIn loggedIn = (ConversationState.LoggedIn) state;
            encryptionKey = EncryptionUtilsKt.getEncryptionKey(loggedIn.getEncryptionWrapperBytes(), loggedIn.getSubject());
            DefaultStateMachine.INSTANCE.onEvent(SDKEvent.SDKLaunchedAsLoggedIn.INSTANCE);
        } else {
            DefaultStateMachine.INSTANCE.onEvent(SDKEvent.ConversationAnonymous.INSTANCE);
            encryptionKey = null;
        }
        updateConversationCredentialProvider(conversationId, conversationToken, encryptionKey);
    }

    private final void fetchNewConversationToken(final Function1<? super Result<Unit>, Unit> callback) {
        Log.v(LogTags.INSTANCE.getCONVERSATION(), "Fetching new conversation token...");
        DefaultStateMachine.INSTANCE.onEvent(SDKEvent.PendingToken.INSTANCE);
        final Conversation conversation = (Conversation) getActiveConversation().getValue();
        this.conversationService.fetchConversationToken(conversation.getDevice(), conversation.getSdk(), conversation.getAppRelease(), conversation.getPerson(), new Function1<Result<? extends ConversationFetchResponse>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.fetchNewConversationToken.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Result<ConversationFetchResponse>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Result<ConversationFetchResponse> result) {
                Intrinsics.checkNotNullParameter(result, "it");
                if (result instanceof Result.Error) {
                    Log.e(LogTags.INSTANCE.getCONVERSATION(), "Unable to fetch conversation token: " + ((Result.Error) result).getError());
                    DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                    callback.invoke(result);
                    return;
                }
                if (result instanceof Result.Success) {
                    Log.v(LogTags.INSTANCE.getCONVERSATION(), "Conversation token fetched successfully");
                    DefaultStateMachine.INSTANCE.onEvent(SDKEvent.ConversationAnonymous.INSTANCE);
                    Result.Success success = (Result.Success) result;
                    this.updateConversationCredentialProvider(((ConversationFetchResponse) success.getData()).getId(), ((ConversationFetchResponse) success.getData()).getToken(), null);
                    this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, ((ConversationFetchResponse) success.getData()).getToken(), ((ConversationFetchResponse) success.getData()).getId(), null, Person.copy$default(conversation.getPerson(), ((ConversationFetchResponse) success.getData()).getPersonId(), null, null, null, null, 30, null), null, null, null, null, null, null, 2025, null));
                    callback.invoke(new Result.Success(Unit.INSTANCE));
                }
            }
        });
    }

    public final Conversation getConversation() {
        return (Conversation) getActiveConversation().getValue();
    }

    public final void updateEncryption(Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.conversationRepository.updateEncryption(encryption);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.ApptentiveException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    private final Conversation loadActiveConversation() throws ApptentiveException {
        DefaultStateMachine.INSTANCE.onEvent(SDKEvent.LoadingConversation.INSTANCE);
        Conversation conversationLoadExistingConversation$apptentive_feedback_release = loadExistingConversation$apptentive_feedback_release();
        if (conversationLoadExistingConversation$apptentive_feedback_release != null) {
            Log.i(LogTags.INSTANCE.getCONVERSATION(), "Loaded an existing conversation");
            return conversationLoadExistingConversation$apptentive_feedback_release;
        }
        Conversation conversationTryMigrateLegacyConversation = tryMigrateLegacyConversation();
        if (conversationTryMigrateLegacyConversation != null) {
            Log.i(LogTags.INSTANCE.getCONVERSATION(), "Migrated 'legacy' conversation");
            return conversationTryMigrateLegacyConversation;
        }
        if (RosterUtils.INSTANCE.hasNoConversationCache()) {
            Log.i(LogTags.INSTANCE.getCONVERSATION(), "No active conversation found in the roster, creating an anonymous conversation...");
        }
        return createConversation$default(this, null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loginSession$apptentive_feedback_release$default(ConversationManager conversationManager, String str, String str2, String str3, String str4, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        conversationManager.loginSession$apptentive_feedback_release(str, str2, str3, str4, function1);
    }

    public final void loginSession$apptentive_feedback_release(final String conversationId, final String jwtToken, final String subject, final String legacyConversationPath, final Function1<? super LoginResult, Unit> loginCallback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.conversationService.loginSession(conversationId, jwtToken, new Function1<Result<? extends ConversationFetchResponse>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager$loginSession$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.ApptentiveException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws ApptentiveException {
                invoke((Result<ConversationFetchResponse>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.ApptentiveException */
            public final void invoke(Result<ConversationFetchResponse> result) throws ApptentiveException {
                Conversation conversationTryMigrateEncryptedLoggedOutLegacyConversation;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof Result.Error) {
                    Result.Error error = (Result.Error) result;
                    Throwable error2 = error.getError();
                    if (error2 instanceof UnexpectedResponseException) {
                        UnexpectedResponseException unexpectedResponseException = (UnexpectedResponseException) error2;
                        int statusCode = unexpectedResponseException.getStatusCode();
                        String errorMessage = unexpectedResponseException.getErrorMessage();
                        Function1<LoginResult, Unit> function1 = loginCallback;
                        if (function1 != null) {
                            if (errorMessage == null) {
                                errorMessage = "Failed to login";
                            }
                            function1.invoke(new LoginResult.Failure(errorMessage, statusCode));
                            return;
                        }
                        return;
                    }
                    Function1<LoginResult, Unit> function2 = loginCallback;
                    if (function2 != null) {
                        function2.invoke(new LoginResult.Exception(error.getError()));
                        return;
                    }
                    return;
                }
                if (result instanceof Result.Success) {
                    Log.v(LogTags.INSTANCE.getCONVERSATION(), "Login session successful");
                    DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
                    SDKState state = defaultStateMachine.getState();
                    SecretKey keyFromHexString = EncryptionKeyKt.getKeyFromHexString(((ConversationFetchResponse) ((Result.Success) result).getData()).getEncryptionKey());
                    EncryptionKey encryptionKey = new EncryptionKey(keyFromHexString, KeyResolver23.Companion.getTransformation());
                    defaultStateMachine.onEvent(new SDKEvent.LoggedIn(subject, encryptionKey, EncryptionUtilsKt.toSecretKeyBytes(keyFromHexString, subject), false, 8, null));
                    if (state == SDKState.LOGGED_OUT) {
                        try {
                            if (legacyConversationPath != null) {
                                conversationTryMigrateEncryptedLoggedOutLegacyConversation = this.tryMigrateEncryptedLoggedOutLegacyConversation(new LegacyConversationMetadataItem(conversationId, jwtToken, new File(legacyConversationPath), ((ConversationFetchResponse) ((Result.Success) result).getData()).getEncryptionKey(), subject));
                            } else {
                                conversationTryMigrateEncryptedLoggedOutLegacyConversation = this.loadExistingConversation$apptentive_feedback_release();
                                if (conversationTryMigrateEncryptedLoggedOutLegacyConversation == null) {
                                    conversationTryMigrateEncryptedLoggedOutLegacyConversation = this.createConversation(conversationId, jwtToken);
                                }
                            }
                            Conversation conversation = conversationTryMigrateEncryptedLoggedOutLegacyConversation;
                            this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, jwtToken, conversation.getConversationId(), null, null, null, null, null, null, null, null, 2041, null));
                            this.tryFetchEngagementManifest();
                            this.tryFetchAppConfiguration();
                        } catch (ConversationSerializationException e) {
                            Log.e(LogTags.INSTANCE.getCONVERSATION(), "Failed to load conversation from cache", e);
                            DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                            Function1<LoginResult, Unit> function3 = loginCallback;
                            if (function3 != null) {
                                function3.invoke(new LoginResult.Exception(e));
                            }
                        }
                    } else {
                        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.getActiveConversation().getValue(), null, jwtToken, null, null, null, null, null, null, null, null, null, 2045, null));
                    }
                    this.updateConversationCredentialProvider(conversationId, jwtToken, encryptionKey);
                    Function1<LoginResult, Unit> function4 = loginCallback;
                    if (function4 != null) {
                        function4.invoke(LoginResult.Success.INSTANCE);
                    }
                }
            }
        });
    }

    public final void logoutSession$apptentive_feedback_release(Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String conversationId = ((Conversation) getActiveConversation().getValue()).getConversationId();
        if (conversationId == null) {
            Log.e(LogTags.INSTANCE.getCONVERSATION(), "Cannot logout session, conversation id is null");
            callback.invoke(new Result.Error("Cannot logout session, conversation id is null", new Exception()));
            return;
        }
        callback.invoke(new Result.Success(Unit.INSTANCE));
        DefaultStateMachine.INSTANCE.onEvent(new SDKEvent.Logout(conversationId));
        this.activeConversationSubject.setValue(ConversationRepository.DefaultImpls.createConversation$default(this.conversationRepository, null, null, 3, null));
        updateConversationCredentialProvider(null, null, null);
        Log.v(LogTags.INSTANCE.getCONVERSATION(), "Logout session successful, logged out conversation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createConversationAndLogin$apptentive_feedback_release$default(ConversationManager conversationManager, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        conversationManager.createConversationAndLogin$apptentive_feedback_release(str, str2, function1);
    }

    public final void createConversationAndLogin$apptentive_feedback_release(final String jwtToken, final String subject, final Function1<? super LoginResult, Unit> loginCallback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        Intrinsics.checkNotNullParameter(subject, "subject");
        final Conversation conversationCreateConversation$default = createConversation$default(this, null, null, 3, null);
        this.conversationService.fetchLoginConversation(conversationCreateConversation$default.getDevice(), conversationCreateConversation$default.getSdk(), conversationCreateConversation$default.getAppRelease(), conversationCreateConversation$default.getPerson(), jwtToken, new Function1<Result<? extends ConversationFetchResponse>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager$createConversationAndLogin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Result<ConversationFetchResponse>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Result<ConversationFetchResponse> result) {
                Intrinsics.checkNotNullParameter(result, "it");
                if (result instanceof Result.Error) {
                    Result.Error error = (Result.Error) result;
                    Throwable error2 = error.getError();
                    if (error2 instanceof UnexpectedResponseException) {
                        UnexpectedResponseException unexpectedResponseException = (UnexpectedResponseException) error2;
                        int statusCode = unexpectedResponseException.getStatusCode();
                        String errorMessage = unexpectedResponseException.getErrorMessage();
                        Function1<LoginResult, Unit> function1 = loginCallback;
                        if (function1 != null) {
                            if (errorMessage == null) {
                                errorMessage = "Failed to login";
                            }
                            function1.invoke(new LoginResult.Failure(errorMessage, statusCode));
                            return;
                        }
                        return;
                    }
                    Function1<LoginResult, Unit> function2 = loginCallback;
                    if (function2 != null) {
                        function2.invoke(new LoginResult.Exception(error.getError()));
                        return;
                    }
                    return;
                }
                if (result instanceof Result.Success) {
                    Result.Success success = (Result.Success) result;
                    SecretKey keyFromHexString = EncryptionKeyKt.getKeyFromHexString(((ConversationFetchResponse) success.getData()).getEncryptionKey());
                    EncryptionKey encryptionKey = new EncryptionKey(keyFromHexString, KeyResolver23.Companion.getTransformation());
                    DefaultStateMachine.INSTANCE.onEvent(new SDKEvent.LoggedIn(subject, encryptionKey, EncryptionUtilsKt.toSecretKeyBytes(keyFromHexString, subject), false, 8, null));
                    this.updateConversationCredentialProvider(((ConversationFetchResponse) success.getData()).getId(), jwtToken, encryptionKey);
                    this.activeConversationSubject.setValue(Conversation.copy$default(conversationCreateConversation$default, null, jwtToken, ((ConversationFetchResponse) success.getData()).getId(), null, Person.copy$default(conversationCreateConversation$default.getPerson(), ((ConversationFetchResponse) success.getData()).getPersonId(), null, null, null, null, 30, null), null, null, null, null, null, null, 2025, null));
                    this.tryFetchEngagementManifest();
                    this.tryFetchAppConfiguration();
                    Function1<LoginResult, Unit> function3 = loginCallback;
                    if (function3 != null) {
                        function3.invoke(LoginResult.Success.INSTANCE);
                    }
                }
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateToken$apptentive_feedback_release$default(ConversationManager conversationManager, String str, Function1 function1, int i, Object obj) throws MissingProviderException {
        if ((i & 2) != 0) {
            function1 = null;
        }
        conversationManager.updateToken$apptentive_feedback_release(str, function1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void updateToken$apptentive_feedback_release(String jwtToken, Function1<? super LoginResult, Unit> callback) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        String strExtractSub = JwtUtils.INSTANCE.extractSub(jwtToken);
        if (strExtractSub == null) {
            if (callback != null) {
                callback.invoke(new LoginResult.Error("Invalid JWT token"));
                return;
            }
            return;
        }
        ConversationMetaData activeConversationMetaData = RosterUtils.INSTANCE.getActiveConversationMetaData();
        ConversationState state = activeConversationMetaData != null ? activeConversationMetaData.getState() : null;
        ConversationState.LoggedIn loggedIn = state instanceof ConversationState.LoggedIn ? (ConversationState.LoggedIn) state : null;
        if (loggedIn != null && Intrinsics.areEqual(loggedIn.getSubject(), strExtractSub)) {
            Log.d(LogTags.INSTANCE.getCONVERSATION(), "Refreshing the auth token for the user with subject: " + strExtractSub);
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(ConversationCredentialProvider.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationCredentialProvider");
            }
            ConversationCredentialProvider conversationCredentialProvider = (ConversationCredentialProvider) obj;
            updateConversationCredentialProvider(conversationCredentialProvider.getConversationId(), jwtToken, conversationCredentialProvider.getPayloadEncryptionKey());
            this.activeConversationSubject.setValue(Conversation.copy$default(getConversation(), null, jwtToken, null, null, null, null, null, null, null, null, null, 2045, null));
            if (callback != null) {
                callback.invoke(LoginResult.Success.INSTANCE);
                return;
            }
            return;
        }
        Log.d(LogTags.INSTANCE.getCONVERSATION(), "Cannot refresh the auth token for the user with subject: " + strExtractSub);
        if (callback != null) {
            callback.invoke(new LoginResult.Error("Cannot refresh the auth token for the user with subject: " + strExtractSub));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateConversationCredentialProvider(String id, String token, EncryptionKey payloadEncryptionKey) {
        String path;
        DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
        ConversationMetaData activeConversation = DefaultStateMachine.INSTANCE.getConversationRoster().getActiveConversation();
        if (activeConversation == null || (path = activeConversation.getPath()) == null) {
            path = "logged-out";
        }
        final ConversationCredential conversationCredential = new ConversationCredential(token, id, payloadEncryptionKey, path);
        dependencyProvider.getLookup().put(ConversationCredentialProvider.class, new Provider<ConversationCredentialProvider>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager$updateConversationCredentialProvider$$inlined$register$1
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.ConversationCredentialProvider, java.lang.Object] */
            public ConversationCredentialProvider get() {
                return conversationCredential;
            }
        });
    }

    public final void setManifestExpired$apptentive_feedback_release() {
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, null, EngagementManifest.copy$default(conversation.getEngagementManifest(), null, null, 0.0d, null, 11, null), 1023, null));
        Log.v(LogTags.INSTANCE.getCONVERSATION(), "Engagement manifest is set to expire " + ((Conversation) this.activeConversationSubject.getValue()).getEngagementManifest().getExpiry());
    }

    static /* synthetic */ Conversation createConversation$default(ConversationManager conversationManager, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return conversationManager.createConversation(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Conversation createConversation(String conversationId, String conversationToken) {
        return this.conversationRepository.createConversation(conversationId, conversationToken);
    }

    public final void checkForDeviceUpdates(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.isDeviceUpdateCheckDone) {
            return;
        }
        this.isDeviceUpdateCheckDone = true;
        LogTags logTags = LogTags.INSTANCE;
        Log.i(logTags.getCONVERSATION(), "Checking for device updates");
        Device currentDevice = this.conversationRepository.getCurrentDevice();
        if (Intrinsics.areEqual(conversation.getDevice(), currentDevice)) {
            return;
        }
        this.deviceUpdateSubject.setValue(Boolean.TRUE);
        Log.d(logTags.getCONVERSATION(), "Device updated: " + conversation.getDevice() + " => " + currentDevice);
        updateDevice(Device.copy$default(currentDevice, null, null, null, 0, null, null, null, null, null, null, null, conversation.getDevice().getUuid(), null, null, null, null, null, null, null, null, null, null, 0, null, null, 33552383, null));
    }

    public final void checkForSDKAppReleaseUpdates(Conversation conversation) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.isSDKAppReleaseCheckDone) {
            return;
        }
        boolean z2 = true;
        this.isSDKAppReleaseCheckDone = true;
        LogTags logTags = LogTags.INSTANCE;
        Log.i(logTags.getCONVERSATION(), "Checking for SDK & AppRelease updates");
        VersionHistoryItem lastVersionSeen = conversation.getEngagementData().getVersionHistory().getLastVersionSeen();
        Long lValueOf = lastVersionSeen != null ? Long.valueOf(lastVersionSeen.getVersionCode()) : null;
        String versionName = lastVersionSeen != null ? lastVersionSeen.getVersionName() : null;
        AppRelease currentAppRelease = this.conversationRepository.getCurrentAppRelease();
        SDK currentSdk = this.conversationRepository.getCurrentSdk();
        long versionCode = currentAppRelease.getVersionCode();
        String versionName2 = currentAppRelease.getVersionName();
        if (lastVersionSeen == null || lValueOf == null || versionCode != lValueOf.longValue() || !Intrinsics.areEqual(versionName2, versionName)) {
            Log.d(logTags.getCONVERSATION(), "Application version was changed: Name: " + versionName + " => " + versionName2 + ", Code: " + lValueOf + " => " + versionCode);
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(conversation.getSdk(), currentSdk)) {
            z2 = false;
        } else {
            Log.d(logTags.getCONVERSATION(), "SDK updated: " + conversation.getSdk().getVersion() + " (" + conversation.getSdk().getDistribution() + ' ' + conversation.getSdk().getDistributionVersion() + ") => " + currentSdk.getVersion() + " (" + currentSdk.getDistribution() + ' ' + currentSdk.getDistributionVersion() + ')');
            LogTag conversation2 = logTags.getCONVERSATION();
            StringBuilder sb = new StringBuilder();
            sb.append("SDK full changes: ");
            sb.append(conversation.getSdk());
            sb.append(" => ");
            sb.append(currentSdk);
            Log.v(conversation2, sb.toString());
        }
        if (z || z2) {
            this.sdkAppReleaseUpdateSubject.setValue(Boolean.TRUE);
            updateAppReleaseSDK(currentSdk, currentAppRelease, conversation.getEngagementData().getVersionHistory().updateVersionHistory(AndroidUtils.INSTANCE.currentTimeSeconds(), versionCode, versionName2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveConversation(Conversation conversation) {
        try {
            this.conversationRepository.saveConversation(conversation);
            Log.d(LogTags.INSTANCE.getCONVERSATION(), "Conversation saved successfully");
        } catch (ConversationLoggedOutException unused) {
            Log.w(LogTags.INSTANCE.getCONVERSATION(), "No active conversation found in the roster, cannot save conversation");
        } catch (Exception unused2) {
            Log.e(LogTags.INSTANCE.getCONVERSATION(), "Exception while saving conversation");
        }
    }

    public final void setTestManifestFromLocal(String json) throws JsonException {
        Intrinsics.checkNotNullParameter(json, "json");
        if (this.isDebuggable) {
            Object objFromJson = JsonConverter.INSTANCE.fromJson(json, EngagementManifest.class);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type apptentive.com.android.feedback.model.EngagementManifest");
            EngagementManifest engagementManifest = (EngagementManifest) objFromJson;
            LogTags logTags = LogTags.INSTANCE;
            Log.d(logTags.getCONVERSATION(), "Parsed engagement manifest " + engagementManifest);
            this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) getActiveConversation().getValue(), null, null, null, null, null, null, null, null, null, null, engagementManifest, 1023, null));
            Log.d(logTags.getCONVERSATION(), "USING LOCALLY DOWNLOADED MANIFEST");
            this.isUsingLocalManifest = true;
            PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
            prefetchManager.initPrefetchDirectory();
            prefetchManager.downloadPrefetchableResources(getConversation().getEngagementManifest().getPrefetch());
        }
    }

    public final void tryFetchEngagementManifest() {
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        if (TypeAliasesKt.isInThePast(conversation.getEngagementManifest().getExpiry()) || (this.isDebuggable && !this.isUsingLocalManifest)) {
            LogTags logTags = LogTags.INSTANCE;
            Log.d(logTags.getCONVERSATION(), "Fetching engagement manifest");
            String conversationToken = conversation.getConversationToken();
            String conversationId = conversation.getConversationId();
            if (conversationToken != null && conversationId != null) {
                fetchEngagementManifest(conversationId, conversationToken);
                return;
            }
            Log.d(logTags.getCONVERSATION(), "Fetch engagement manifest is not called. Conversation token is " + conversationToken + ", conversation id is " + conversationId);
            return;
        }
        Log.d(LogTags.INSTANCE.getCONVERSATION(), "Engagement manifest up to date");
    }

    private final void fetchEngagementManifest(String conversationId, String conversationToken) {
        this.conversationService.fetchEngagementManifest(conversationToken, conversationId, new Function1<Result<? extends EngagementManifest>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.fetchEngagementManifest.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Result<EngagementManifest>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Result<EngagementManifest> result) {
                Intrinsics.checkNotNullParameter(result, "it");
                if (result instanceof Result.Success) {
                    LogTags logTags = LogTags.INSTANCE;
                    Log.d(logTags.getCONVERSATION(), "Engagement manifest successfully fetched");
                    Result.Success success = (Result.Success) result;
                    Log.v(logTags.getENGAGEMENT_MANIFEST(), ((EngagementManifest) success.getData()).toString());
                    ConversationManager.this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) ConversationManager.this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, null, null, null, (EngagementManifest) success.getData(), 1023, null));
                    return;
                }
                if (result instanceof Result.Error) {
                    Log.e(LogTags.INSTANCE.getCONVERSATION(), "Error while fetching engagement manifest", ((Result.Error) result).getError());
                }
            }
        });
    }

    public final void tryFetchAppConfiguration() {
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        if (TypeAliasesKt.isInThePast(conversation.getConfiguration().getExpiry()) || this.isDebuggable) {
            LogTags logTags = LogTags.INSTANCE;
            Log.d(logTags.getCONVERSATION(), "Fetching configuration");
            String conversationToken = conversation.getConversationToken();
            String conversationId = conversation.getConversationId();
            if (conversationToken != null && conversationId != null) {
                this.conversationService.fetchConfiguration(conversationToken, conversationId, new Function1<Result<? extends Configuration>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.tryFetchAppConfiguration.1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Result<Configuration>) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Result<Configuration> result) {
                        Intrinsics.checkNotNullParameter(result, "it");
                        if (result instanceof Result.Success) {
                            LogTags logTags2 = LogTags.INSTANCE;
                            Log.d(logTags2.getCONVERSATION(), "Configuration successfully fetched");
                            Result.Success success = (Result.Success) result;
                            Log.v(logTags2.getCONFIGURATION(), ((Configuration) success.getData()).toString());
                            ConversationManager.this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) ConversationManager.this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, (Configuration) success.getData(), null, null, null, 1919, null));
                            return;
                        }
                        if (result instanceof Result.Error) {
                            Log.e(LogTags.INSTANCE.getCONVERSATION(), "Error while fetching configuration", ((Result.Error) result).getError());
                        }
                    }
                });
                return;
            }
            Log.d(logTags.getCONVERSATION(), "Fetch configuration is not called. Conversation token is " + conversationToken + ", conversation id is " + conversationId);
            return;
        }
        Log.d(LogTags.INSTANCE.getCONVERSATION(), "Configuration up to date");
    }

    public final void recordEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Log.v(LogTags.INSTANCE.getEVENT(), "Recording event: " + event);
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, conversation.getEngagementData().addInvoke(event, conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now()), null, 1535, null));
    }

    public final void updatePerson(Person person) {
        Intrinsics.checkNotNullParameter(person, "person");
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, null, person, null, null, null, null, null, null, 2031, null));
    }

    public final void updateDevice(Device device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, device, null, null, null, null, null, null, null, 2039, null));
    }

    public final void updateAppReleaseSDK(SDK sdk, AppRelease appRelease, VersionHistory versionHistory) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(versionHistory, "versionHistory");
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, null, null, sdk, appRelease, null, null, EngagementData.copy$default(((Conversation) getActiveConversation().getValue()).getEngagementData(), null, null, null, versionHistory, 7, null), null, 1439, null));
    }

    public final void clear() {
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, null, null, new EngagementData(null, null, null, null, 15, null), null, 1535, null));
    }

    public final void recordInteraction(String interactionId) {
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        Log.v(LogTags.INSTANCE.getINTERACTIONS(), "Recording interaction for id: " + interactionId);
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, conversation.getEngagementData().addInvoke(interactionId, conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now()), null, 1535, null));
    }

    public final void recordInteractionResponses(Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses) {
        Intrinsics.checkNotNullParameter(interactionResponses, "interactionResponses");
        Log.v(LogTags.INSTANCE.getINTERACTIONS(), "Recording interaction responses");
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        BehaviorSubject<Conversation> behaviorSubject = this.activeConversationSubject;
        EngagementData engagementData = conversation.getEngagementData();
        for (Map.Entry<String, ? extends Set<? extends InteractionResponse>> entry : interactionResponses.entrySet()) {
            engagementData.addInvoke(entry.getKey(), entry.getValue(), conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now());
        }
        Unit unit = Unit.INSTANCE;
        behaviorSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, engagementData, null, 1535, null));
    }

    public static /* synthetic */ void recordCurrentResponse$default(ConversationManager conversationManager, Map map, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        conversationManager.recordCurrentResponse(map, z);
    }

    public final void recordCurrentResponse(Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses, boolean reset) {
        Intrinsics.checkNotNullParameter(interactionResponses, "interactionResponses");
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        BehaviorSubject<Conversation> behaviorSubject = this.activeConversationSubject;
        EngagementData engagementData = conversation.getEngagementData();
        for (Map.Entry<String, ? extends Set<? extends InteractionResponse>> entry : interactionResponses.entrySet()) {
            Log.v(LogTags.INSTANCE.getINTERACTIONS(), "Recording interaction responses " + TuplesKt.to(entry.getKey(), entry.getValue()));
            engagementData.updateCurrentAnswer(entry.getKey(), entry.getValue(), conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now(), reset);
        }
        Unit unit = Unit.INSTANCE;
        behaviorSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, engagementData, null, 1535, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.ApptentiveException */
    public final Conversation loadExistingConversation$apptentive_feedback_release() throws ApptentiveException {
        try {
            return this.conversationRepository.loadConversation();
        } catch (ConversationSerializationException e) {
            if (!ThrottleUtils.INSTANCE.shouldThrottleReset(ThrottleUtils.CONVERSATION_TYPE)) {
                LogTags logTags = LogTags.INSTANCE;
                Log.e(logTags.getCONVERSATION(), "Cannot load existing conversation", e);
                Log.d(logTags.getCONVERSATION(), "Deserialization failure, deleting the conversation files");
                FileUtil fileUtil = FileUtil.INSTANCE;
                fileUtil.deleteUnrecoverableStorageFiles(FileUtil.getInternalDir$default(fileUtil, FileStorageUtil.CONVERSATION_DIR, false, 2, null));
                return null;
            }
            throw new ConversationSerializationException("Cannot load existing conversation, conversation reset throttled", e);
        }
    }

    private final Conversation tryMigrateLegacyConversation() {
        try {
            LegacyConversationManager legacyConversationManager = (LegacyConversationManager) this.legacyConversationManagerProvider.get();
            LegacyConversationMetadata legacyConversationMetadataLoadLegacyConversationMetadata = legacyConversationManager.loadLegacyConversationMetadata();
            if (legacyConversationMetadataLoadLegacyConversationMetadata == null || !legacyConversationMetadataLoadLegacyConversationMetadata.hasItems()) {
                return null;
            }
            DefaultStateMachine.INSTANCE.onEvent(new SDKEvent.FoundLegacyConversation(ConversationDataConverterKt.toConversationRoster(legacyConversationMetadataLoadLegacyConversationMetadata)));
            ConversationData conversationDataLoadLegacyConversationData = legacyConversationManager.loadLegacyConversationData(legacyConversationMetadataLoadLegacyConversationMetadata);
            if (conversationDataLoadLegacyConversationData == null) {
                Log.e(LogTags.INSTANCE.getCONVERSATION(), "Unable to migrate legacy conversation");
                return null;
            }
            return ConversationDataConverterKt.toConversation(conversationDataLoadLegacyConversationData);
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getCONVERSATION(), "Unable to migrate legacy conversation", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Conversation tryMigrateEncryptedLoggedOutLegacyConversation(LegacyConversationMetadataItem conversationMetaDataItem) {
        try {
            ConversationData conversationDataLoadEncryptedLegacyConversationData = ((LegacyConversationManager) this.legacyConversationManagerProvider.get()).loadEncryptedLegacyConversationData(conversationMetaDataItem);
            if (conversationDataLoadEncryptedLegacyConversationData == null) {
                Log.e(LogTags.INSTANCE.getCONVERSATION(), "Unable to login legacy conversation, creating a new conversation");
                return createConversation(conversationMetaDataItem.getConversationId(), conversationMetaDataItem.getConversationToken());
            }
            return ConversationDataConverterKt.toConversation(conversationDataLoadEncryptedLegacyConversationData);
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getCONVERSATION(), "Unable to login legacy conversation, creating a new conversation", e);
        }
    }
}
