package apptentive.com.android.feedback.conversation;

import apptentive.com.android.core.g;
import apptentive.com.android.core.i;
import apptentive.com.android.core.l;
import apptentive.com.android.core.p;
import apptentive.com.android.core.q;
import apptentive.com.android.core.s;
import apptentive.com.android.core.w;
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
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.EngagementData;
import apptentive.com.android.feedback.model.EngagementManifest;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDK;
import apptentive.com.android.feedback.model.SDKStatus;
import apptentive.com.android.feedback.model.VersionHistory;
import apptentive.com.android.feedback.model.VersionHistoryItem;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.platform.AndroidUtils;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.feedback.platform.SDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.EncryptionUtilsKt;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.JwtUtils;
import apptentive.com.android.feedback.utils.RosterUtils;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.feedback.utils.ThrottleUtils;
import bb.y;
import cb.a;
import com.apptentive.android.sdk.conversation.ConversationData;
import com.apptentive.android.sdk.conversation.ConversationDataConverterKt;
import com.apptentive.android.sdk.conversation.LegacyConversationManager;
import com.apptentive.android.sdk.conversation.LegacyConversationMetadata;
import com.apptentive.android.sdk.conversation.LegacyConversationMetadataItem;
import eb.b;
import fb.ResponseMetadata;
import fb.d;
import fb.f;
import java.io.File;
import java.util.Map;
import java.util.Set;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u001b\u001a\u00020\u00122'\u0010\u001a\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010$\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u001d2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u001dH\u0003¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0012¢\u0006\u0004\b5\u00106J6\u00107\u001a\u00020\u00122'\u0010\u001a\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\u0004\b7\u0010\u001cJ\r\u00108\u001a\u00020\u001d¢\u0006\u0004\b8\u0010\u001fJ\u0015\u0010;\u001a\u00020\u00122\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<JZ\u0010D\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\r2%\b\u0002\u0010A\u001a\u001f\u0012\u0013\u0012\u00110@¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0015H\u0000¢\u0006\u0004\bB\u0010CJ)\u0010F\u001a\u00020\u00122\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0012\u0004\u0012\u00020\u00120\u0015H\u0000¢\u0006\u0004\bE\u0010\u001cJF\u0010I\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020\r2%\b\u0002\u0010A\u001a\u001f\u0012\u0013\u0012\u00110@¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0015H\u0000¢\u0006\u0004\bG\u0010HJB\u0010M\u001a\u00020\u00122\n\u0010=\u001a\u00060\rj\u0002`J2%\b\u0002\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110@¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0015H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010O\u001a\u00020\u0012H\u0000¢\u0006\u0004\bN\u00106J\u0015\u0010P\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u001d¢\u0006\u0004\bP\u0010*J\u0015\u0010Q\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u001d¢\u0006\u0004\bQ\u0010*J\u0015\u0010S\u001a\u00020\u00122\u0006\u0010R\u001a\u00020\r¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120+H\u0007¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0012H\u0007¢\u0006\u0004\bW\u00106J\u0015\u0010Z\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\u00020\u00122\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ%\u0010j\u001a\u00020\u00122\u0006\u0010e\u001a\u00020d2\u0006\u0010g\u001a\u00020f2\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020\u0012¢\u0006\u0004\bl\u00106J\u0015\u0010n\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\r¢\u0006\u0004\bn\u0010TJ'\u0010s\u001a\u00020\u00122\u0018\u0010r\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0p0o¢\u0006\u0004\bs\u0010tJ1\u0010v\u001a\u00020\u00122\u0018\u0010r\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0p0o2\b\b\u0002\u0010u\u001a\u00020\t¢\u0006\u0004\bv\u0010wJ\u0011\u0010y\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0004\bx\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010zR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010{R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010|R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010}R\u0016\u0010~\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010}R\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0081\u0001R\u001d\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0081\u0001R'\u0010\u0084\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0084\u0001\u0010}\u001a\u0005\b\u0084\u0001\u0010/\"\u0006\b\u0085\u0001\u0010\u0086\u0001R'\u0010\u0087\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0087\u0001\u0010}\u001a\u0005\b\u0087\u0001\u0010/\"\u0006\b\u0088\u0001\u0010\u0086\u0001R\u001f\u0010\u008b\u0001\u001a\b0\u0089\u0001j\u0003`\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u008d\u00018F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u008d\u00018F¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u008f\u0001R\u001b\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u008d\u00018F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u008f\u0001¨\u0006\u0095\u0001"}, d2 = {"Lapptentive/com/android/feedback/conversation/ConversationManager;", "", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "conversationRepository", "Lapptentive/com/android/feedback/backend/ConversationService;", "conversationService", "Lapptentive/com/android/core/s;", "Lcom/apptentive/android/sdk/conversation/LegacyConversationManager;", "legacyConversationManagerProvider", "", "isDebuggable", "<init>", "(Lapptentive/com/android/feedback/conversation/ConversationRepository;Lapptentive/com/android/feedback/backend/ConversationService;Lapptentive/com/android/core/s;Z)V", "", "conversationId", "conversationToken", "Lapptentive/com/android/feedback/conversation/ConversationState;", "state", "", "handleConversationLoadedFromCache", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/conversation/ConversationState;)V", "Lkotlin/Function1;", "Lfb/l;", "Lkotlin/ParameterName;", "name", "result", "callback", "fetchNewConversationToken", "(Lkotlin/jvm/functions/Function1;)V", "Lapptentive/com/android/feedback/model/Conversation;", "loadActiveConversation", "()Lapptentive/com/android/feedback/model/Conversation;", "id", NotificationUtils.KEY_TOKEN, "Lapptentive/com/android/encryption/EncryptionKey;", "payloadEncryptionKey", "updateConversationCredentialProvider", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/encryption/EncryptionKey;)V", "createConversation", "(Ljava/lang/String;Ljava/lang/String;)Lapptentive/com/android/feedback/model/Conversation;", "conversation", "saveConversation", "(Lapptentive/com/android/feedback/model/Conversation;)V", "Lkotlin/Function0;", "fetchEngagementManifest", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "checkStatusForUpdate", "()Z", "tryMigrateLegacyConversation", "Lcom/apptentive/android/sdk/conversation/LegacyConversationMetadataItem;", "conversationMetaDataItem", "tryMigrateEncryptedLoggedOutLegacyConversation", "(Lcom/apptentive/android/sdk/conversation/LegacyConversationMetadataItem;)Lapptentive/com/android/feedback/model/Conversation;", "onEncryptionSetupComplete", "()V", "tryFetchConversationToken", "getConversation", "Lapptentive/com/android/encryption/Encryption;", "encryption", "updateEncryption", "(Lapptentive/com/android/encryption/Encryption;)V", "jwtToken", "subject", "legacyConversationPath", "Lapptentive/com/android/feedback/LoginResult;", "loginCallback", "loginSession$apptentive_feedback_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "loginSession", "logoutSession$apptentive_feedback_release", "logoutSession", "createConversationAndLogin$apptentive_feedback_release", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "createConversationAndLogin", "Lapptentive/com/android/feedback/utils/JwtString;", "updateToken$apptentive_feedback_release", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "updateToken", "setManifestExpired$apptentive_feedback_release", "setManifestExpired", "checkForDeviceUpdates", "checkForSDKAppReleaseUpdates", "json", "setTestManifestFromLocal", "(Ljava/lang/String;)V", "tryFetchEngagementManifest", "(Lkotlin/jvm/functions/Function0;)V", "tryFetchAppStatus", "Lapptentive/com/android/feedback/engagement/Event;", TextModalViewModel.CODE_POINT_EVENT, "recordEvent", "(Lapptentive/com/android/feedback/engagement/Event;)V", "Lapptentive/com/android/feedback/model/Person;", "person", "updatePerson", "(Lapptentive/com/android/feedback/model/Person;)V", "Lapptentive/com/android/feedback/model/Device;", "device", "updateDevice", "(Lapptentive/com/android/feedback/model/Device;)V", "Lapptentive/com/android/feedback/model/SDK;", "sdk", "Lapptentive/com/android/feedback/model/AppRelease;", "appRelease", "Lapptentive/com/android/feedback/model/VersionHistory;", "versionHistory", "updateAppReleaseSDK", "(Lapptentive/com/android/feedback/model/SDK;Lapptentive/com/android/feedback/model/AppRelease;Lapptentive/com/android/feedback/model/VersionHistory;)V", "clear", "interactionId", "recordInteraction", "", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "interactionResponses", "recordInteractionResponses", "(Ljava/util/Map;)V", "reset", "recordCurrentResponse", "(Ljava/util/Map;Z)V", "loadExistingConversation$apptentive_feedback_release", "loadExistingConversation", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "Lapptentive/com/android/feedback/backend/ConversationService;", "Lapptentive/com/android/core/s;", "Z", "isUsingLocalManifest", "Lapptentive/com/android/core/i;", "activeConversationSubject", "Lapptentive/com/android/core/i;", "sdkAppReleaseUpdateSubject", "deviceUpdateSubject", "isSDKAppReleaseCheckDone", "setSDKAppReleaseCheckDone", "(Z)V", "isDeviceUpdateCheckDone", "setDeviceUpdateCheckDone", "", "Lapptentive/com/android/core/TimeInterval;", "latestLastUpdateFromStatus", "D", "Lapptentive/com/android/core/q;", "getActiveConversation", "()Lapptentive/com/android/core/q;", "activeConversation", "getSdkAppReleaseUpdate", "sdkAppReleaseUpdate", "getDeviceupdate", "deviceupdate", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConversationManager {

    @NotNull
    private final i<Conversation> activeConversationSubject;

    @NotNull
    private final ConversationRepository conversationRepository;

    @NotNull
    private final ConversationService conversationService;

    @NotNull
    private final i<Boolean> deviceUpdateSubject;
    private final boolean isDebuggable;
    private boolean isDeviceUpdateCheckDone;
    private boolean isSDKAppReleaseCheckDone;
    private boolean isUsingLocalManifest;
    private double latestLastUpdateFromStatus;

    @NotNull
    private final s<LegacyConversationManager> legacyConversationManagerProvider;

    @NotNull
    private final i<Boolean> sdkAppReleaseUpdateSubject;

    /* JADX INFO: renamed from: apptentive.com.android.feedback.conversation.ConversationManager$onEncryptionSetupComplete$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class C01411 extends FunctionReferenceImpl implements Function1<Conversation, Unit> {
        C01411(Object obj) {
            super(1, obj, ConversationManager.class, "saveConversation", "saveConversation(Lapptentive/com/android/feedback/model/Conversation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Conversation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "p0");
            ((ConversationManager) ((CallableReference) this).receiver).saveConversation(conversation);
        }
    }

    /* JADX INFO: renamed from: apptentive.com.android.feedback.conversation.ConversationManager$onEncryptionSetupComplete$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class C01422 extends FunctionReferenceImpl implements Function1<Conversation, Unit> {
        C01422(Object obj) {
            super(1, obj, ConversationManager.class, "checkForSDKAppReleaseUpdates", "checkForSDKAppReleaseUpdates(Lapptentive/com/android/feedback/model/Conversation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Conversation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "p0");
            ((ConversationManager) ((CallableReference) this).receiver).checkForSDKAppReleaseUpdates(conversation);
        }
    }

    /* JADX INFO: renamed from: apptentive.com.android.feedback.conversation.ConversationManager$onEncryptionSetupComplete$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Conversation, Unit> {
        AnonymousClass3(Object obj) {
            super(1, obj, ConversationManager.class, "checkForDeviceUpdates", "checkForDeviceUpdates(Lapptentive/com/android/feedback/model/Conversation;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Conversation) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@NotNull Conversation conversation) {
            Intrinsics.checkNotNullParameter(conversation, "p0");
            ((ConversationManager) ((CallableReference) this).receiver).checkForDeviceUpdates(conversation);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    public ConversationManager(@NotNull ConversationRepository conversationRepository, @NotNull ConversationService conversationService, @NotNull s<LegacyConversationManager> sVar, boolean z) throws g {
        Intrinsics.checkNotNullParameter(conversationRepository, "conversationRepository");
        Intrinsics.checkNotNullParameter(conversationService, "conversationService");
        Intrinsics.checkNotNullParameter(sVar, "legacyConversationManagerProvider");
        this.conversationRepository = conversationRepository;
        this.conversationService = conversationService;
        this.legacyConversationManagerProvider = sVar;
        this.isDebuggable = z;
        Boolean bool = Boolean.FALSE;
        this.sdkAppReleaseUpdateSubject = new i<>(bool);
        this.deviceUpdateSubject = new i<>(bool);
        Conversation conversationLoadActiveConversation = loadActiveConversation();
        ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().i("com.apptentive.sdk.coreinfo", "sdk_version", Constants.SDK_VERSION);
        updateConversationCredentialProvider(conversationLoadActiveConversation.getConversationId(), conversationLoadActiveConversation.getConversationToken(), null);
        this.activeConversationSubject = new i<>(conversationLoadActiveConversation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final boolean checkStatusForUpdate() throws p {
        s sVar = (s) l.a.b().get(a.class);
        if (sVar != null) {
            Object obj = sVar.get();
            if (obj != null) {
                return StringUtilsKt.shouldRefreshManifest(((a) obj).e("com.apptentive.sdk.coreinfo", "manifest_update_time", ""), this.latestLastUpdateFromStatus);
            }
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Conversation createConversation(String conversationId, String conversationToken) {
        return this.conversationRepository.createConversation(conversationId, conversationToken);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void createConversationAndLogin$apptentive_feedback_release$default(ConversationManager conversationManager, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        conversationManager.createConversationAndLogin$apptentive_feedback_release(str, str2, function1);
    }

    private final void fetchEngagementManifest(String conversationId, String conversationToken, final Function0<Unit> callback) {
        this.conversationService.fetchEngagementManifest(conversationToken, conversationId, new Function1<fb.l<? extends EngagementManifest>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.fetchEngagementManifest.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((fb.l<EngagementManifest>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull fb.l<EngagementManifest> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (!(lVar instanceof fb.l.Success)) {
                    if (lVar instanceof fb.l.Error) {
                        d.e(fb.g.a.c(), "Error while fetching engagement manifest", ((fb.l.Error) lVar).getError());
                        return;
                    }
                    return;
                }
                fb.g gVar = fb.g.a;
                d.b(gVar.c(), "Engagement manifest successfully fetched");
                fb.l.Success success = (fb.l.Success) lVar;
                d.l(gVar.i(), ((EngagementManifest) success.a()).toString());
                boolean zAreEqual = Intrinsics.areEqual(((Conversation) ConversationManager.this.activeConversationSubject.getValue()).getEngagementManifest().getApplicationId(), "");
                ResponseMetadata metadata = success.getMetadata();
                if (metadata == null || !metadata.getNotModified()) {
                    ConversationManager.this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) ConversationManager.this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, null, null, null, (EngagementManifest) success.a(), 1023, null));
                } else {
                    d.b(gVar.c(), "No change in engagement manifest, only update expiry");
                    ConversationManager.this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) ConversationManager.this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, null, null, null, EngagementManifest.copy$default(((Conversation) ConversationManager.this.activeConversationSubject.getValue()).getEngagementManifest(), null, null, null, ((EngagementManifest) success.a()).getExpiry(), null, 23, null), 1023, null));
                }
                callback.invoke();
                d.l(gVar.c(), "Engagement manifest expiry is " + ((Conversation) ConversationManager.this.activeConversationSubject.getValue()).getEngagementManifest().getExpiry());
                if (zAreEqual) {
                    ConversationManager.this.tryFetchAppStatus();
                }
                s sVar = (s) l.a.b().get(a.class);
                if (sVar == null) {
                    throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
                Object obj = sVar.get();
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                }
                ((a) obj).i("com.apptentive.sdk.coreinfo", "manifest_update_time", String.valueOf(w.c()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void fetchEngagementManifest$default(ConversationManager conversationManager, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0<Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.fetchEngagementManifest.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m47invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m47invoke();
                    return Unit.INSTANCE;
                }
            };
        }
        conversationManager.fetchEngagementManifest(str, str2, function0);
    }

    private final void fetchNewConversationToken(final Function1<? super fb.l<Unit>, Unit> callback) {
        d.l(fb.g.a.c(), "Fetching new conversation token...");
        DefaultStateMachine.INSTANCE.onEvent(SDKEvent.PendingToken.INSTANCE);
        final Conversation conversation = (Conversation) getActiveConversation().getValue();
        this.conversationService.fetchConversationToken(conversation.getDevice(), conversation.getSdk(), conversation.getAppRelease(), conversation.getPerson(), new Function1<fb.l<? extends ConversationFetchResponse>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.fetchNewConversationToken.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((fb.l<ConversationFetchResponse>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull fb.l<ConversationFetchResponse> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (lVar instanceof fb.l.Error) {
                    d.d(fb.g.a.c(), "Unable to fetch conversation token: " + ((fb.l.Error) lVar).getError());
                    DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                    callback.invoke(lVar);
                    return;
                }
                if (lVar instanceof fb.l.Success) {
                    d.l(fb.g.a.c(), "Conversation token fetched successfully");
                    DefaultStateMachine.INSTANCE.onEvent(SDKEvent.ConversationAnonymous.INSTANCE);
                    fb.l.Success success = (fb.l.Success) lVar;
                    this.updateConversationCredentialProvider(((ConversationFetchResponse) success.a()).getId(), ((ConversationFetchResponse) success.a()).getToken(), null);
                    this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, ((ConversationFetchResponse) success.a()).getToken(), ((ConversationFetchResponse) success.a()).getId(), null, Person.copy$default(conversation.getPerson(), ((ConversationFetchResponse) success.a()).getPersonId(), null, null, null, null, 30, null), null, null, null, null, null, null, 2025, null));
                    ((Conversation) this.getActiveConversation().getValue()).logConversation$apptentive_feedback_release();
                    ConversationManager.tryFetchEngagementManifest$default(this, null, 1, null);
                    this.tryFetchAppStatus();
                    callback.invoke(new fb.l.Success(Unit.INSTANCE, null, 2, null));
                }
            }
        });
    }

    private final void handleConversationLoadedFromCache(String conversationId, String conversationToken, ConversationState state) {
        EncryptionKey encryptionKey;
        if (state instanceof ConversationState.LoggedIn) {
            ConversationState.LoggedIn loggedIn = (ConversationState.LoggedIn) state;
            encryptionKey = EncryptionUtilsKt.getEncryptionKey(loggedIn.getEncryptionWrapperBytes(), loggedIn.getSubject());
            DefaultStateMachine.INSTANCE.onEvent(SDKEvent.SDKLaunchedAsLoggedIn.INSTANCE);
        } else {
            DefaultStateMachine.INSTANCE.onEvent(SDKEvent.ConversationAnonymous.INSTANCE);
            encryptionKey = null;
        }
        updateConversationCredentialProvider(conversationId, conversationToken, encryptionKey);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [apptentive.com.android.feedback.conversation.ConversationSerializationException] */
    private final Conversation loadActiveConversation() throws g {
        DefaultStateMachine.INSTANCE.onEvent(SDKEvent.LoadingConversation.INSTANCE);
        Conversation conversationLoadExistingConversation$apptentive_feedback_release = loadExistingConversation$apptentive_feedback_release();
        if (conversationLoadExistingConversation$apptentive_feedback_release != null) {
            d.h(fb.g.a.c(), "Loaded an existing conversation");
            return conversationLoadExistingConversation$apptentive_feedback_release;
        }
        Conversation conversationTryMigrateLegacyConversation = tryMigrateLegacyConversation();
        if (conversationTryMigrateLegacyConversation != null) {
            d.h(fb.g.a.c(), "Migrated 'legacy' conversation");
            return conversationTryMigrateLegacyConversation;
        }
        if (RosterUtils.INSTANCE.hasNoConversationCache()) {
            d.h(fb.g.a.c(), "No active conversation found in the roster, creating an anonymous conversation...");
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

    public static /* synthetic */ void recordCurrentResponse$default(ConversationManager conversationManager, Map map, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        conversationManager.recordCurrentResponse(map, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveConversation(Conversation conversation) {
        try {
            this.conversationRepository.saveConversation(conversation);
            d.b(fb.g.a.c(), "Conversation saved successfully");
        } catch (ConversationLoggedOutException unused) {
            d.n(fb.g.a.c(), "No active conversation found in the roster, cannot save conversation");
        } catch (Exception unused2) {
            d.d(fb.g.a.c(), "Exception while saving conversation");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void tryFetchEngagementManifest$default(ConversationManager conversationManager, Function0 function0, int i, Object obj) throws p {
        if ((i & 1) != 0) {
            function0 = new Function0<Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.tryFetchEngagementManifest.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m48invoke() {
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m48invoke();
                    return Unit.INSTANCE;
                }
            };
        }
        conversationManager.tryFetchEngagementManifest(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Conversation tryMigrateEncryptedLoggedOutLegacyConversation(LegacyConversationMetadataItem conversationMetaDataItem) {
        try {
            ConversationData conversationDataLoadEncryptedLegacyConversationData = ((LegacyConversationManager) this.legacyConversationManagerProvider.get()).loadEncryptedLegacyConversationData(conversationMetaDataItem);
            if (conversationDataLoadEncryptedLegacyConversationData != null) {
                return ConversationDataConverterKt.toConversation(conversationDataLoadEncryptedLegacyConversationData);
            }
            d.d(fb.g.a.c(), "Unable to login legacy conversation, creating a new conversation");
            return createConversation(conversationMetaDataItem.getConversationId(), conversationMetaDataItem.getConversationToken());
        } catch (Exception e) {
            d.e(fb.g.a.c(), "Unable to login legacy conversation, creating a new conversation", e);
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
            if (conversationDataLoadLegacyConversationData != null) {
                return ConversationDataConverterKt.toConversation(conversationDataLoadLegacyConversationData);
            }
            d.d(fb.g.a.c(), "Unable to migrate legacy conversation");
            return null;
        } catch (Exception e) {
            d.e(fb.g.a.c(), "Unable to migrate legacy conversation", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateConversationCredentialProvider(String id2, String token, EncryptionKey payloadEncryptionKey) {
        String path;
        ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
        ConversationMetaData activeConversation = DefaultStateMachine.INSTANCE.getConversationRoster().getActiveConversation();
        if (activeConversation == null || (path = activeConversation.getPath()) == null) {
            path = "logged-out";
        }
        apptentiveKitSDKState.addConversationCredentialProvider(new ConversationCredential(token, id2, payloadEncryptionKey, path));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateToken$apptentive_feedback_release$default(ConversationManager conversationManager, String str, Function1 function1, int i, Object obj) throws p {
        if ((i & 2) != 0) {
            function1 = null;
        }
        conversationManager.updateToken$apptentive_feedback_release(str, function1);
    }

    public final void checkForDeviceUpdates(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.isDeviceUpdateCheckDone) {
            return;
        }
        this.isDeviceUpdateCheckDone = true;
        fb.g gVar = fb.g.a;
        d.h(gVar.c(), "Checking for device updates");
        Device deviceCopy$default = Device.copy$default(this.conversationRepository.getCurrentDevice(), null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, conversation.getDevice().getCustomData(), null, 25165823, null);
        if (Intrinsics.areEqual(conversation.getDevice(), deviceCopy$default)) {
            return;
        }
        this.deviceUpdateSubject.setValue(Boolean.TRUE);
        d.b(gVar.c(), "Device updated: " + conversation.getDevice() + " => " + deviceCopy$default);
        updateDevice(Device.copy$default(deviceCopy$default, null, null, null, 0, null, null, null, null, null, null, null, conversation.getDevice().getUuid(), null, null, null, null, null, null, null, null, null, null, 0, null, null, 33552383, null));
    }

    public final void checkForSDKAppReleaseUpdates(@NotNull Conversation conversation) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.isSDKAppReleaseCheckDone) {
            return;
        }
        boolean z2 = true;
        this.isSDKAppReleaseCheckDone = true;
        fb.g gVar = fb.g.a;
        d.h(gVar.c(), "Checking for SDK & AppRelease updates");
        VersionHistoryItem lastVersionSeen = conversation.getEngagementData().getVersionHistory().getLastVersionSeen();
        Long lValueOf = lastVersionSeen != null ? Long.valueOf(lastVersionSeen.getVersionCode()) : null;
        String versionName = lastVersionSeen != null ? lastVersionSeen.getVersionName() : null;
        AppRelease currentAppRelease = this.conversationRepository.getCurrentAppRelease();
        SDK currentSdk = this.conversationRepository.getCurrentSdk();
        long versionCode = currentAppRelease.getVersionCode();
        String versionName2 = currentAppRelease.getVersionName();
        if (lastVersionSeen == null || lValueOf == null || versionCode != lValueOf.longValue() || !Intrinsics.areEqual(versionName2, versionName)) {
            d.b(gVar.c(), "Application version was changed: Name: " + versionName + " => " + versionName2 + ", Code: " + lValueOf + " => " + versionCode);
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(conversation.getSdk(), currentSdk)) {
            z2 = false;
        } else {
            d.b(gVar.c(), "SDK updated: " + conversation.getSdk().getVersion() + " (" + conversation.getSdk().getDistribution() + ' ' + conversation.getSdk().getDistributionVersion() + ") => " + currentSdk.getVersion() + " (" + currentSdk.getDistribution() + ' ' + currentSdk.getDistributionVersion() + ')');
            f fVarC = gVar.c();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SDK full changes: ");
            sb2.append(conversation.getSdk());
            sb2.append(" => ");
            sb2.append(currentSdk);
            d.l(fVarC, sb2.toString());
        }
        if (z || z2) {
            this.sdkAppReleaseUpdateSubject.setValue(Boolean.TRUE);
            updateAppReleaseSDK(currentSdk, currentAppRelease, conversation.getEngagementData().getVersionHistory().updateVersionHistory(AndroidUtils.INSTANCE.currentTimeSeconds(), versionCode, versionName2));
        }
    }

    public final void clear() {
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, null, null, new EngagementData(null, null, null, null, 15, null), null, 1535, null));
        ((Conversation) getActiveConversation().getValue()).logEngagementData$apptentive_feedback_release();
    }

    public final void createConversationAndLogin$apptentive_feedback_release(@NotNull final String jwtToken, @NotNull final String subject, @Nullable final Function1<? super LoginResult, Unit> loginCallback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        Intrinsics.checkNotNullParameter(subject, "subject");
        final Conversation conversationCreateConversation$default = createConversation$default(this, null, null, 3, null);
        this.conversationService.fetchLoginConversation(conversationCreateConversation$default.getDevice(), conversationCreateConversation$default.getSdk(), conversationCreateConversation$default.getAppRelease(), conversationCreateConversation$default.getPerson(), jwtToken, new Function1<fb.l<? extends ConversationFetchResponse>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager$createConversationAndLogin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((fb.l<ConversationFetchResponse>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull fb.l<ConversationFetchResponse> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (!(lVar instanceof fb.l.Error)) {
                    if (lVar instanceof fb.l.Success) {
                        fb.l.Success success = (fb.l.Success) lVar;
                        SecretKey keyFromHexString = EncryptionKeyKt.getKeyFromHexString(((ConversationFetchResponse) success.a()).getEncryptionKey());
                        EncryptionKey encryptionKey = new EncryptionKey(keyFromHexString, KeyResolver23.Companion.getTransformation());
                        DefaultStateMachine.INSTANCE.onEvent(new SDKEvent.LoggedIn(subject, encryptionKey, EncryptionUtilsKt.toSecretKeyBytes(keyFromHexString, subject), false, 8, null));
                        this.updateConversationCredentialProvider(((ConversationFetchResponse) success.a()).getId(), jwtToken, encryptionKey);
                        this.activeConversationSubject.setValue(Conversation.copy$default(conversationCreateConversation$default, null, jwtToken, ((ConversationFetchResponse) success.a()).getId(), null, Person.copy$default(conversationCreateConversation$default.getPerson(), ((ConversationFetchResponse) success.a()).getPersonId(), null, null, null, null, 30, null), null, null, null, null, null, null, 2025, null));
                        ((Conversation) this.getActiveConversation().getValue()).logConversation$apptentive_feedback_release();
                        ConversationManager.tryFetchEngagementManifest$default(this, null, 1, null);
                        this.tryFetchAppStatus();
                        Function1<LoginResult, Unit> function1 = loginCallback;
                        if (function1 != null) {
                            function1.invoke(LoginResult.Success.INSTANCE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                fb.l.Error error = (fb.l.Error) lVar;
                Throwable error2 = error.getError();
                if (!(error2 instanceof y)) {
                    Function1<LoginResult, Unit> function2 = loginCallback;
                    if (function2 != null) {
                        function2.invoke(new LoginResult.Exception(error.getError()));
                        return;
                    }
                    return;
                }
                y yVar = (y) error2;
                int statusCode = yVar.getStatusCode();
                String errorMessage = yVar.getErrorMessage();
                Function1<LoginResult, Unit> function3 = loginCallback;
                if (function3 != null) {
                    if (errorMessage == null) {
                        errorMessage = "Failed to login";
                    }
                    function3.invoke(new LoginResult.Failure(errorMessage, statusCode));
                }
            }
        });
    }

    @NotNull
    public final q<Conversation> getActiveConversation() {
        return this.activeConversationSubject;
    }

    @NotNull
    public final Conversation getConversation() {
        return (Conversation) getActiveConversation().getValue();
    }

    @NotNull
    public final q<Boolean> getDeviceupdate() {
        return this.deviceUpdateSubject;
    }

    @NotNull
    public final q<Boolean> getSdkAppReleaseUpdate() {
        return this.sdkAppReleaseUpdateSubject;
    }

    /* JADX INFO: renamed from: isDeviceUpdateCheckDone, reason: from getter */
    public final boolean getIsDeviceUpdateCheckDone() {
        return this.isDeviceUpdateCheckDone;
    }

    /* JADX INFO: renamed from: isSDKAppReleaseCheckDone, reason: from getter */
    public final boolean getIsSDKAppReleaseCheckDone() {
        return this.isSDKAppReleaseCheckDone;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
    @Nullable
    public final Conversation loadExistingConversation$apptentive_feedback_release() throws g {
        try {
            return this.conversationRepository.loadConversation();
        } catch (ConversationSerializationException e) {
            if (ThrottleUtils.INSTANCE.shouldThrottleReset(ThrottleUtils.CONVERSATION_TYPE)) {
                throw new ConversationSerializationException("Cannot load existing conversation, conversation reset throttled", e);
            }
            fb.g gVar = fb.g.a;
            d.e(gVar.c(), "Cannot load existing conversation", e);
            d.b(gVar.c(), "Deserialization failure, deleting the conversation files");
            FileUtil fileUtil = FileUtil.INSTANCE;
            fileUtil.deleteUnrecoverableStorageFiles(FileUtil.getInternalDir$default(fileUtil, FileStorageUtil.CONVERSATION_DIR, false, 2, null));
            return null;
        }
    }

    public final void loginSession$apptentive_feedback_release(@NotNull final String conversationId, @NotNull final String jwtToken, @NotNull final String subject, @Nullable final String legacyConversationPath, @Nullable final Function1<? super LoginResult, Unit> loginCallback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.conversationService.loginSession(conversationId, jwtToken, new Function1<fb.l<? extends ConversationFetchResponse>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager$loginSession$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p, g {
                invoke((fb.l<ConversationFetchResponse>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.g */
            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull fb.l<ConversationFetchResponse> lVar) throws p, g {
                Conversation conversationTryMigrateEncryptedLoggedOutLegacyConversation;
                Intrinsics.checkNotNullParameter(lVar, "result");
                if (lVar instanceof fb.l.Error) {
                    fb.l.Error error = (fb.l.Error) lVar;
                    Throwable error2 = error.getError();
                    if (!(error2 instanceof y)) {
                        Function1<LoginResult, Unit> function1 = loginCallback;
                        if (function1 != null) {
                            function1.invoke(new LoginResult.Exception(error.getError()));
                            return;
                        }
                        return;
                    }
                    y yVar = (y) error2;
                    int statusCode = yVar.getStatusCode();
                    String errorMessage = yVar.getErrorMessage();
                    Function1<LoginResult, Unit> function2 = loginCallback;
                    if (function2 != null) {
                        if (errorMessage == null) {
                            errorMessage = "Failed to login";
                        }
                        function2.invoke(new LoginResult.Failure(errorMessage, statusCode));
                        return;
                    }
                    return;
                }
                if (lVar instanceof fb.l.Success) {
                    d.l(fb.g.a.c(), "Login session successful");
                    DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
                    SDKState state = defaultStateMachine.getState();
                    SecretKey keyFromHexString = EncryptionKeyKt.getKeyFromHexString(((ConversationFetchResponse) ((fb.l.Success) lVar).a()).getEncryptionKey());
                    EncryptionKey encryptionKey = new EncryptionKey(keyFromHexString, KeyResolver23.Companion.getTransformation());
                    defaultStateMachine.onEvent(new SDKEvent.LoggedIn(subject, encryptionKey, EncryptionUtilsKt.toSecretKeyBytes(keyFromHexString, subject), false, 8, null));
                    if (state == SDKState.LOGGED_OUT) {
                        try {
                            if (legacyConversationPath == null) {
                                conversationTryMigrateEncryptedLoggedOutLegacyConversation = this.loadExistingConversation$apptentive_feedback_release();
                                if (conversationTryMigrateEncryptedLoggedOutLegacyConversation == null) {
                                    conversationTryMigrateEncryptedLoggedOutLegacyConversation = this.createConversation(conversationId, jwtToken);
                                }
                            } else {
                                conversationTryMigrateEncryptedLoggedOutLegacyConversation = this.tryMigrateEncryptedLoggedOutLegacyConversation(new LegacyConversationMetadataItem(conversationId, jwtToken, new File(legacyConversationPath), ((ConversationFetchResponse) ((fb.l.Success) lVar).a()).getEncryptionKey(), subject));
                            }
                            Conversation conversation = conversationTryMigrateEncryptedLoggedOutLegacyConversation;
                            this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, jwtToken, conversation.getConversationId(), null, null, null, null, null, null, null, null, 2041, null));
                            ((Conversation) this.getActiveConversation().getValue()).logConversation$apptentive_feedback_release();
                            ConversationManager.tryFetchEngagementManifest$default(this, null, 1, null);
                            this.tryFetchAppStatus();
                        } catch (ConversationSerializationException e) {
                            d.e(fb.g.a.c(), "Failed to load conversation from cache", e);
                            DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                            Function1<LoginResult, Unit> function3 = loginCallback;
                            if (function3 != null) {
                                function3.invoke(new LoginResult.Exception(e));
                            }
                        }
                    } else {
                        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.getActiveConversation().getValue(), null, jwtToken, null, null, null, null, null, null, null, null, null, 2045, null));
                        ((Conversation) this.getActiveConversation().getValue()).logConversation$apptentive_feedback_release();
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

    public final void logoutSession$apptentive_feedback_release(@NotNull Function1<? super fb.l<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String conversationId = ((Conversation) getActiveConversation().getValue()).getConversationId();
        if (conversationId == null) {
            d.d(fb.g.a.c(), "Cannot logout session, conversation id is null");
            callback.invoke(new fb.l.Error("Cannot logout session, conversation id is null", new Exception()));
            return;
        }
        callback.invoke(new fb.l.Success(Unit.INSTANCE, null, 2, null));
        DefaultStateMachine.INSTANCE.onEvent(new SDKEvent.Logout(conversationId));
        this.activeConversationSubject.setValue(ConversationRepository.DefaultImpls.createConversation$default(this.conversationRepository, null, null, 3, null));
        ((Conversation) getActiveConversation().getValue()).logConversation$apptentive_feedback_release();
        updateConversationCredentialProvider(null, null, null);
        d.l(fb.g.a.c(), "Logout session successful, logged out conversation");
    }

    public final void onEncryptionSetupComplete() {
        this.activeConversationSubject.observe(new C01411(this));
        this.activeConversationSubject.observe(new C01422(this));
        this.activeConversationSubject.observe(new AnonymousClass3(this));
    }

    public final void recordCurrentResponse(@NotNull Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses, boolean reset) {
        Intrinsics.checkNotNullParameter(interactionResponses, "interactionResponses");
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        i<Conversation> iVar = this.activeConversationSubject;
        EngagementData engagementData = conversation.getEngagementData();
        for (Map.Entry<String, ? extends Set<? extends InteractionResponse>> entry : interactionResponses.entrySet()) {
            d.l(fb.g.a.m(), "Recording interaction responses " + TuplesKt.to(entry.getKey(), entry.getValue()));
            engagementData.updateCurrentAnswer(entry.getKey(), entry.getValue(), conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now(), reset);
        }
        Unit unit = Unit.INSTANCE;
        iVar.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, engagementData, null, 1535, null));
        ((Conversation) getActiveConversation().getValue()).logEngagementData$apptentive_feedback_release();
    }

    public final void recordEvent(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        d.l(fb.g.a.j(), "Recording event: " + event);
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, conversation.getEngagementData().addInvoke(event, conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now()), null, 1535, null));
        ((Conversation) getActiveConversation().getValue()).logEngagementData$apptentive_feedback_release();
    }

    public final void recordInteraction(@NotNull String interactionId) {
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        d.l(fb.g.a.m(), "Recording interaction for id: " + interactionId);
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, conversation.getEngagementData().addInvoke(interactionId, conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now()), null, 1535, null));
        ((Conversation) getActiveConversation().getValue()).logEngagementData$apptentive_feedback_release();
    }

    public final void recordInteractionResponses(@NotNull Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses) {
        Intrinsics.checkNotNullParameter(interactionResponses, "interactionResponses");
        d.l(fb.g.a.m(), "Recording interaction responses");
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        i<Conversation> iVar = this.activeConversationSubject;
        EngagementData engagementData = conversation.getEngagementData();
        for (Map.Entry<String, ? extends Set<? extends InteractionResponse>> entry : interactionResponses.entrySet()) {
            engagementData.addInvoke(entry.getKey(), entry.getValue(), conversation.getAppRelease().getVersionName(), conversation.getAppRelease().getVersionCode(), DateTime.INSTANCE.now());
        }
        Unit unit = Unit.INSTANCE;
        iVar.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, engagementData, null, 1535, null));
        ((Conversation) getActiveConversation().getValue()).logEngagementData$apptentive_feedback_release();
    }

    public final void setDeviceUpdateCheckDone(boolean z) {
        this.isDeviceUpdateCheckDone = z;
    }

    public final void setManifestExpired$apptentive_feedback_release() {
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        this.activeConversationSubject.setValue(Conversation.copy$default(conversation, null, null, null, null, null, null, null, null, null, null, EngagementManifest.copy$default(conversation.getEngagementManifest(), null, null, null, 0.0d, null, 23, null), 1023, null));
        d.l(fb.g.a.c(), "Engagement manifest is set to expire " + ((Conversation) this.activeConversationSubject.getValue()).getEngagementManifest().getExpiry());
    }

    public final void setSDKAppReleaseCheckDone(boolean z) {
        this.isSDKAppReleaseCheckDone = z;
    }

    public final void setTestManifestFromLocal(@NotNull String json) throws b {
        Intrinsics.checkNotNullParameter(json, "json");
        if (this.isDebuggable) {
            Object objA = eb.a.a.a(json, EngagementManifest.class);
            Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type apptentive.com.android.feedback.model.EngagementManifest");
            EngagementManifest engagementManifest = (EngagementManifest) objA;
            fb.g gVar = fb.g.a;
            d.b(gVar.c(), "Parsed engagement manifest " + engagementManifest);
            this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) getActiveConversation().getValue(), null, null, null, null, null, null, null, null, null, null, engagementManifest, 1023, null));
            d.b(gVar.c(), "USING LOCALLY DOWNLOADED MANIFEST");
            this.isUsingLocalManifest = true;
            PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
            prefetchManager.initPrefetchDirectory();
            prefetchManager.downloadPrefetchableResources(getConversation().getEngagementManifest().getPrefetch());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void tryFetchAppStatus() throws p {
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        s sVar = (s) l.a.b().get(a.class);
        if (sVar == null) {
            throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = sVar.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        final a aVar = (a) obj;
        String conversationToken = conversation.getConversationToken();
        String applicationId = conversation.getEngagementManifest().getApplicationId();
        if (conversation.getEngagementManifest().getApplicationId().length() == 0) {
            d.n(fb.g.a.b(), "Fetch status is not called as application id is empty");
            return;
        }
        if (conversationToken == null || applicationId.length() == 0) {
            d.n(fb.g.a.b(), "Fetch status is not called. Conversation token is " + conversationToken + ", conversation id is " + applicationId);
            return;
        }
        if (!w.e(conversation.getSdkStatus().getExpiry())) {
            d.b(fb.g.a.b(), "Status is up to date");
            return;
        }
        d.b(fb.g.a.b(), "Fetching status as expiry time is in the past");
        this.conversationService.fetchStatus(conversation.getConversationToken(), conversation.getEngagementManifest().getApplicationId(), new Function1<fb.l<? extends SDKStatus>, Unit>() { // from class: apptentive.com.android.feedback.conversation.ConversationManager.tryFetchAppStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws p {
                invoke((fb.l<SDKStatus>) obj2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull fb.l<SDKStatus> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (!(lVar instanceof fb.l.Success)) {
                    if (lVar instanceof fb.l.Error) {
                        d.e(fb.g.a.b(), "Error while fetching status", ((fb.l.Error) lVar).getError());
                        return;
                    }
                    return;
                }
                fb.g gVar = fb.g.a;
                d.b(gVar.b(), "Status is successfully fetched");
                fb.l.Success success = (fb.l.Success) lVar;
                d.l(gVar.b(), ((SDKStatus) success.a()).toString());
                ConversationManager.this.latestLastUpdateFromStatus = ((SDKStatus) success.a()).getLastUpdate();
                ConversationManager.this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) ConversationManager.this.activeConversationSubject.getValue(), null, null, null, null, null, null, null, (SDKStatus) success.a(), null, null, null, 1919, null));
                ((Conversation) ConversationManager.this.getActiveConversation().getValue()).logConfiguration$apptentive_feedback_release();
                if (ConversationManager.this.checkStatusForUpdate()) {
                    ConversationManager.tryFetchEngagementManifest$default(ConversationManager.this, null, 1, null);
                } else {
                    d.b(gVar.b(), "No update is dectected from status call");
                }
                aVar.i("com.apptentive.sdk.coreinfo", "manifest_update_time", String.valueOf(((SDKStatus) success.a()).getLastUpdate()));
            }
        });
    }

    public final void tryFetchConversationToken(@NotNull Function1<? super fb.l<Unit>, Unit> callback) {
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
            callback.invoke(new fb.l.Success(Unit.INSTANCE, null, 2, null));
            return;
        }
        if (fb.b.a(conversationId, conversationToken)) {
            DefaultStateMachine defaultStateMachine = DefaultStateMachine.INSTANCE;
            if (!defaultStateMachine.getConversationRoster().getLoggedOut().isEmpty()) {
                defaultStateMachine.onEvent(SDKEvent.SDKLaunchedAsLoggedOut.INSTANCE);
                callback.invoke(new fb.l.Success(Unit.INSTANCE, null, 2, null));
                return;
            }
        }
        fetchNewConversationToken(callback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void tryFetchEngagementManifest(@NotNull Function0<Unit> callback) throws p {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversation = (Conversation) this.activeConversationSubject.getValue();
        EngagementManifest engagementManifest = conversation.getEngagementManifest();
        l lVar = l.a;
        s sVar = (s) lVar.b().get(a.class);
        if (sVar == null) {
            throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = sVar.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        String strE = ((a) obj).e("com.apptentive.sdk.coreinfo", "fan_signal_update_time", "");
        boolean z = strE.length() > 0 && StringUtilsKt.hasItBeenAnHour(strE);
        boolean zE = w.e(engagementManifest.getExpiry());
        boolean zCheckStatusForUpdate = checkStatusForUpdate();
        String conversationToken = conversation.getConversationToken();
        String conversationId = conversation.getConversationId();
        fb.g gVar = fb.g.a;
        d.b(gVar.c(), "Manifest expiry " + engagementManifest.getExpiry());
        if (this.isUsingLocalManifest) {
            d.b(gVar.c(), "Using locally downloaded manifest, skipping the fetch");
            return;
        }
        if (conversationToken == null || conversationId == null) {
            d.n(gVar.c(), "Fetch engagement manifest is not called as conversation token or id is null");
            return;
        }
        if (!zE && !z && !zCheckStatusForUpdate && !this.isDebuggable) {
            d.b(gVar.c(), "Engagement manifest is up to date");
            return;
        }
        d.b(gVar.c(), "Fetching engagement manifest isFanSignalUpdate: " + z + ", isStatusUpdatedForManifest: " + zCheckStatusForUpdate + ", isDebuggable: " + this.isDebuggable + ", hasExpired: " + zE);
        if (z) {
            s sVar2 = (s) lVar.b().get(a.class);
            if (sVar2 == null) {
                throw new p("Provider is not registered: " + a.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj2 = sVar2.get();
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
            ((a) obj2).i("com.apptentive.sdk.coreinfo", "fan_signal_update_time", "");
        }
        fetchEngagementManifest(conversationId, conversationToken, callback);
    }

    public final void updateAppReleaseSDK(@NotNull SDK sdk, @NotNull AppRelease appRelease, @NotNull VersionHistory versionHistory) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(appRelease, "appRelease");
        Intrinsics.checkNotNullParameter(versionHistory, "versionHistory");
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, null, null, sdk, appRelease, null, null, EngagementData.copy$default(((Conversation) getActiveConversation().getValue()).getEngagementData(), null, null, null, versionHistory, 7, null), null, 1439, null));
        ((Conversation) getActiveConversation().getValue()).logAppReleaseSDK$apptentive_feedback_release();
    }

    public final void updateDevice(@NotNull Device device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, device, null, null, null, null, null, null, null, 2039, null));
        ((Conversation) getActiveConversation().getValue()).logDevice$apptentive_feedback_release();
    }

    public final void updateEncryption(@NotNull Encryption encryption) {
        Intrinsics.checkNotNullParameter(encryption, "encryption");
        this.conversationRepository.updateEncryption(encryption);
    }

    public final void updatePerson(@NotNull Person person) {
        Intrinsics.checkNotNullParameter(person, "person");
        this.activeConversationSubject.setValue(Conversation.copy$default((Conversation) this.activeConversationSubject.getValue(), null, null, null, null, person, null, null, null, null, null, null, 2031, null));
        ((Conversation) getActiveConversation().getValue()).logPerson$apptentive_feedback_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void updateToken$apptentive_feedback_release(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback) throws p {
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
        if (loggedIn == null || !Intrinsics.areEqual(loggedIn.getSubject(), strExtractSub)) {
            d.b(fb.g.a.c(), "Cannot refresh the auth token for the user with subject: " + strExtractSub);
            if (callback != null) {
                callback.invoke(new LoginResult.Error("Cannot refresh the auth token for the user with subject: " + strExtractSub));
                return;
            }
            return;
        }
        d.b(fb.g.a.c(), "Refreshing the auth token for the user with subject: " + strExtractSub);
        ConversationCredentialProvider conversationCredentialProvider = ApptentiveKitSDKState.INSTANCE.getConversationCredentialProvider();
        updateConversationCredentialProvider(conversationCredentialProvider.getConversationId(), jwtToken, conversationCredentialProvider.getPayloadEncryptionKey());
        this.activeConversationSubject.setValue(Conversation.copy$default(getConversation(), null, jwtToken, null, null, null, null, null, null, null, null, null, 2045, null));
        ((Conversation) getActiveConversation().getValue()).logConversation$apptentive_feedback_release();
        if (callback != null) {
            callback.invoke(LoginResult.Success.INSTANCE);
        }
    }
}
