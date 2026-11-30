package apptentive.com.android.feedback;

import ab.e;
import ab.g;
import android.content.Context;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import apptentive.com.android.core.l;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.Encryption;
import apptentive.com.android.encryption.EncryptionFactory;
import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.encryption.EncryptionNoOp;
import apptentive.com.android.encryption.EncryptionStatus;
import apptentive.com.android.encryption.EncryptionStatusKt;
import apptentive.com.android.encryption.KeyResolverFactory;
import apptentive.com.android.encryption.NoEncryptionStatus;
import apptentive.com.android.encryption.NotEncrypted;
import apptentive.com.android.feedback.backend.ConversationPayloadService;
import apptentive.com.android.feedback.backend.ConversationService;
import apptentive.com.android.feedback.backend.DefaultConversationService;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.conversation.ConversationManager;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.conversation.ConversationRepository;
import apptentive.com.android.feedback.conversation.ConversationSerializer;
import apptentive.com.android.feedback.conversation.ConversationState;
import apptentive.com.android.feedback.conversation.DefaultConversationRepository;
import apptentive.com.android.feedback.conversation.DefaultConversationSerializer;
import apptentive.com.android.feedback.engagement.DefaultEngagement;
import apptentive.com.android.feedback.engagement.DefaultInteractionEngagement;
import apptentive.com.android.feedback.engagement.Engagement;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextProvider;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.InteractionDataProvider;
import apptentive.com.android.feedback.engagement.InteractionEngagement;
import apptentive.com.android.feedback.engagement.InternalEvent;
import apptentive.com.android.feedback.engagement.NullEngagement;
import apptentive.com.android.feedback.engagement.criteria.CachedInvocationProvider;
import apptentive.com.android.feedback.engagement.criteria.CriteriaInteractionDataProvider;
import apptentive.com.android.feedback.engagement.criteria.DefaultTargetingState;
import apptentive.com.android.feedback.engagement.criteria.InvocationConverter;
import apptentive.com.android.feedback.engagement.interactions.DefaultInteractionDataConverter;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionDataConverter;
import apptentive.com.android.feedback.engagement.interactions.InteractionLauncher;
import apptentive.com.android.feedback.engagement.interactions.InteractionModule;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.engagement.interactions.InteractionType;
import apptentive.com.android.feedback.lifecycle.ApptentiveLifecycleObserver;
import apptentive.com.android.feedback.message.DefaultMessageRepository;
import apptentive.com.android.feedback.message.DefaultMessageSerializer;
import apptentive.com.android.feedback.message.MessageCenterInteractionKt;
import apptentive.com.android.feedback.message.MessageManager;
import apptentive.com.android.feedback.message.MessageManagerFactoryProvider;
import apptentive.com.android.feedback.message.MessageRepository;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.CustomData;
import apptentive.com.android.feedback.model.Device;
import apptentive.com.android.feedback.model.IntegrationConfig;
import apptentive.com.android.feedback.model.IntegrationConfigItem;
import apptentive.com.android.feedback.model.MessageCenterNotification;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.payloads.AppReleaseAndSDKPayload;
import apptentive.com.android.feedback.model.payloads.EventPayload;
import apptentive.com.android.feedback.model.payloads.ExtendedData;
import apptentive.com.android.feedback.model.payloads.LogoutPayload;
import apptentive.com.android.feedback.model.payloads.Payload;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.payload.AuthenticationFailureException;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.payload.PayloadSender;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.feedback.payload.PersistentPayloadQueue;
import apptentive.com.android.feedback.payload.SerialPayloadSender;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.platform.DefaultAppReleaseFactory;
import apptentive.com.android.feedback.platform.DefaultDeviceFactory;
import apptentive.com.android.feedback.platform.DefaultEngagementDataFactory;
import apptentive.com.android.feedback.platform.DefaultEngagementManifestFactory;
import apptentive.com.android.feedback.platform.DefaultPersonFactory;
import apptentive.com.android.feedback.platform.DefaultSDKFactory;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.platform.SDKEvent;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.EncryptionUtilsKt;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.JwtUtils;
import apptentive.com.android.feedback.utils.RosterUtils;
import apptentive.com.android.feedback.utils.RuntimeUtils;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.feedback.utils.ThrottleUtils;
import bb.y;
import cb.a;
import com.apptentive.android.sdk.conversation.DefaultLegacyConversationManager;
import com.apptentive.android.sdk.conversation.LegacyConversationManager;
import eb.b;
import fb.d;
import fb.n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000Ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Þ\u00012\u00020\u0001:\u0002Þ\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ4\u0010\u0011\u001a\u00020\u000f2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JH\u0010\u001b\u001a\u00020\u000f2\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0018\u001a\u00020\u00152#\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJJ\u0010\"\u001a\u00020\u000f2\n\u0010\u0018\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010 \u001a\u00020\u00152%\b\u0002\u0010!\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002¢\u0006\u0004\b\"\u0010\u001cJF\u0010%\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00192#\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\b\b\u0002\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u0014J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b6\u00107J7\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u0001082\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u000108H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@08H\u0002¢\u0006\u0004\bB\u0010CJa\u0010K\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010\u00152\u0016\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u0001082\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u0001082\u000e\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0003¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020AH\u0003¢\u0006\u0004\bN\u0010OJ)\u0010S\u001a\u00020\u000f2\u0018\u0010R\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P08H\u0003¢\u0006\u0004\bS\u0010TJ1\u0010V\u001a\u00020\u000f2\u0018\u0010R\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0P082\u0006\u0010U\u001a\u00020#H\u0003¢\u0006\u0004\bV\u0010WJ\u001d\u0010Z\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0003¢\u0006\u0004\bZ\u0010[J\u000f\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u000fH\u0002¢\u0006\u0004\b_\u0010\u0014J\u000f\u0010`\u001a\u00020\u000fH\u0002¢\u0006\u0004\b`\u0010\u0014J\u0017\u0010c\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\be\u0010fJ<\u0010j\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0001¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020\u000fH\u0016¢\u0006\u0004\bk\u0010\u0014J@\u0010l\u001a\u00020\u000f2\n\u0010\u0018\u001a\u00060\u0015j\u0002`\u00162#\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u000fH\u0016¢\u0006\u0004\bn\u0010\u0014J\u0017\u0010q\u001a\u00020\u000f2\u0006\u0010p\u001a\u00020oH\u0016¢\u0006\u0004\bq\u0010rJ@\u0010s\u001a\u00020\u000f2\n\u0010\u0018\u001a\u00060\u0015j\u0002`\u00162#\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0016¢\u0006\u0004\bs\u0010mJ\u001d\u0010t\u001a\u00020\u000f2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00150HH\u0016¢\u0006\u0004\bt\u0010uJ/\u0010w\u001a\u00020v2\u0006\u0010E\u001a\u00020D2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u000108H\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020#2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\by\u0010zJE\u0010~\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00152\b\u0010{\u001a\u0004\u0018\u00010\u00152\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\u000f2\u0007\u0010\u0080\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0014\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0084\u0001J*\u0010\u0086\u0001\u001a\u00020v2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u000108H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0013\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u00020#H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u008d\u0001\u0010\u0014J\u001b\u0010\u0090\u0001\u001a\u00020\u000f2\u0007\u0010\u008f\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0082\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u000f2\u0007\u0010\u0091\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0082\u0001J%\u0010\u0096\u0001\u001a\u00020\u000f2\b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u0095\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J%\u0010\u009a\u0001\u001a\u00020\u000f2\b\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u0095\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J%\u0010\u009e\u0001\u001a\u00020\u000f2\b\u0010\u009c\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J4\u0010 \u0001\u001a\u00020\u000f2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001b\u0010£\u0001\u001a\u00020\u000f2\u0007\u0010¢\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\b£\u0001\u0010\u0082\u0001J\u0011\u0010¥\u0001\u001a\u00030¤\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0014\u0010¨\u0001\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b§\u0001\u0010\u0084\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u0003\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¬\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R\u0019\u0010¼\u0001\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R+\u0010¾\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0@088\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010À\u0001\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R,\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R\u001a\u0010Ê\u0001\u001a\u00030É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0019\u0010Ì\u0001\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010Î\u0001\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\"\u0010Ñ\u0001\u001a\u000b\u0012\u0004\u0012\u00020o\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R9\u0010Ø\u0001\u001a\u001c\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020A0Ó\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020A0Ô\u0001088BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0005\b×\u0001\u0010CR!\u0010Ý\u0001\u001a\u00030Ù\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Ö\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006ß\u0001"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveDefaultClient;", "Lapptentive/com/android/feedback/ApptentiveClient;", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "configuration", "Lbb/g;", "httpClient", "Lab/g;", "executors", "<init>", "(Lapptentive/com/android/feedback/ApptentiveConfiguration;Lbb/g;Lab/g;)V", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/RegisterResult;", "Lkotlin/ParameterName;", "name", "result", "", "registerCallback", "getConversationToken", "(Lkotlin/jvm/functions/Function1;)V", "addObservers", "()V", "", "Lapptentive/com/android/feedback/utils/JwtString;", "subClaim", "jwtToken", "Lapptentive/com/android/feedback/LoginResult;", "callback", "handleNoActiveConversation", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "findMatchingMetaData", "(Ljava/lang/String;)Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "subject", "loginCallback", "loginAnonymousConversation", "", "transitioningFromAnonymous", "handleLoginResult", "(Lapptentive/com/android/feedback/LoginResult;Lkotlin/jvm/functions/Function1;Z)V", "createMessageManager", "Landroid/content/Context;", "context", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "createConversationRepository", "(Landroid/content/Context;)Lapptentive/com/android/feedback/conversation/ConversationRepository;", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "createConversationSerializer", "()Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "Lapptentive/com/android/feedback/backend/ConversationService;", "createConversationService", "()Lapptentive/com/android/feedback/backend/ConversationService;", "Lapptentive/com/android/feedback/model/Conversation;", "conversation", "Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "createInteractionDataProvider", "(Lapptentive/com/android/feedback/model/Conversation;)Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "", "", "customData", "filterCustomData", "(Ljava/util/Map;)Ljava/util/Map;", "Lapptentive/com/android/feedback/engagement/InteractionEngagement;", "createInteractionEngagement", "()Lapptentive/com/android/feedback/engagement/InteractionEngagement;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionModule;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "loadInteractionModules", "()Ljava/util/Map;", "Lapptentive/com/android/feedback/engagement/Event;", TextModalViewModel.CODE_POINT_EVENT, "interactionId", "data", "", "Lapptentive/com/android/feedback/model/payloads/ExtendedData;", "extendedData", "recordEvent", "(Lapptentive/com/android/feedback/engagement/Event;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", TextModalViewModel.CODE_POINT_INTERACTION, "recordInteraction", "(Lapptentive/com/android/feedback/engagement/interactions/Interaction;)V", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "interactionResponses", "recordInteractionResponses", "(Ljava/util/Map;)V", "reset", "recordCurrentAnswer", "(Ljava/util/Map;Z)V", "Lfb/l;", "Lapptentive/com/android/feedback/payload/PayloadData;", "onPayloadSendFinish", "(Lfb/l;)V", "Lapptentive/com/android/encryption/Encryption;", "setInitialEncryptionFromPastSession", "()Lapptentive/com/android/encryption/Encryption;", "finalizeEncryption", "onFinalEncryptionSettingsChanged", "Lapptentive/com/android/feedback/model/payloads/Payload;", "payload", "enqueuePayload", "(Lapptentive/com/android/feedback/model/payloads/Payload;)V", "initialize$apptentive_feedback_release", "(Landroid/content/Context;)V", "initialize", "start$apptentive_feedback_release", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "start", "clearDependencies", "login", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "logout", "Lapptentive/com/android/feedback/AuthenticationFailedListener;", "listener", "setAuthenticationFailedListener", "(Lapptentive/com/android/feedback/AuthenticationFailedListener;)V", "updateToken", "excludeEventsFromThrottling", "(Ljava/util/List;)V", "Lapptentive/com/android/feedback/EngagementResult;", "engage", "(Lapptentive/com/android/feedback/engagement/Event;Ljava/util/Map;)Lapptentive/com/android/feedback/EngagementResult;", "canShowInteraction", "(Lapptentive/com/android/feedback/engagement/Event;)Z", "email", "Lkotlin/Pair;", "deleteKey", "updatePerson", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Ljava/lang/String;)V", "id", "updateMParticleID", "(Ljava/lang/String;)V", "getPersonName", "()Ljava/lang/String;", "getPersonEmail", "showMessageCenter", "(Ljava/util/Map;)Lapptentive/com/android/feedback/EngagementResult;", "", "getUnreadMessageCount", "()I", "canShowMessageCenter", "()Z", "updateMessageCenterNotification$apptentive_feedback_release", "updateMessageCenterNotification", "message", "sendHiddenTextMessage", "uri", "sendHiddenAttachmentFileUri", "", "bytes", "mimeType", "sendHiddenAttachmentFileBytes", "([BLjava/lang/String;)V", "Ljava/io/InputStream;", "inputStream", "sendHiddenAttachmentFileStream", "(Ljava/io/InputStream;Ljava/lang/String;)V", "pushProvider", NotificationUtils.KEY_TOKEN, "setPushIntegration", "(ILjava/lang/String;)V", "updateDevice", "(Lkotlin/Pair;Ljava/lang/String;)V", "json", "setLocalManifest", "Lapptentive/com/android/encryption/EncryptionStatus;", "getOldEncryptionSetting", "()Lapptentive/com/android/encryption/EncryptionStatus;", "getConversationId$apptentive_feedback_release", "getConversationId", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "getConfiguration$apptentive_feedback_release", "()Lapptentive/com/android/feedback/ApptentiveConfiguration;", "Lbb/g;", "Lab/g;", "Lapptentive/com/android/feedback/conversation/ConversationManager;", "conversationManager", "Lapptentive/com/android/feedback/conversation/ConversationManager;", "getConversationManager$apptentive_feedback_release", "()Lapptentive/com/android/feedback/conversation/ConversationManager;", "setConversationManager$apptentive_feedback_release", "(Lapptentive/com/android/feedback/conversation/ConversationManager;)V", "Lapptentive/com/android/feedback/payload/PayloadSender;", "payloadSender", "Lapptentive/com/android/feedback/payload/PayloadSender;", "getPayloadSender$apptentive_feedback_release", "()Lapptentive/com/android/feedback/payload/PayloadSender;", "setPayloadSender$apptentive_feedback_release", "(Lapptentive/com/android/feedback/payload/PayloadSender;)V", "interactionDataProvider", "Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "interactionModules", "Ljava/util/Map;", "conversationService", "Lapptentive/com/android/feedback/backend/ConversationService;", "Lapptentive/com/android/feedback/message/MessageManager;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "getMessageManager$apptentive_feedback_release", "()Lapptentive/com/android/feedback/message/MessageManager;", "setMessageManager$apptentive_feedback_release", "(Lapptentive/com/android/feedback/message/MessageManager;)V", "Lapptentive/com/android/feedback/engagement/Engagement;", "engagement", "Lapptentive/com/android/feedback/engagement/Engagement;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "clearPayloadCache", "Z", "Ljava/lang/ref/WeakReference;", "authenticationFailedListener", "Ljava/lang/ref/WeakReference;", "Ljava/lang/Class;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionLauncher;", "interactionLaunchersLookup$delegate", "Lkotlin/Lazy;", "getInteractionLaunchersLookup", "interactionLaunchersLookup", "Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;", "interactionConverter$delegate", "getInteractionConverter", "()Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;", "interactionConverter", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApptentiveDefaultClient implements ApptentiveClient {
    public static final int MAX_AUTH_FAILURE_COUNT = 3;
    private static int authFailureCounter;

    @Nullable
    private WeakReference<AuthenticationFailedListener> authenticationFailedListener;
    private boolean clearPayloadCache;

    @NotNull
    private final ApptentiveConfiguration configuration;
    public ConversationManager conversationManager;
    private ConversationService conversationService;

    @NotNull
    private Encryption encryption;

    @NotNull
    private Engagement engagement;

    @NotNull
    private final g executors;

    @NotNull
    private final bb.g httpClient;

    /* JADX INFO: renamed from: interactionConverter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy interactionConverter;
    private InteractionDataProvider interactionDataProvider;

    /* JADX INFO: renamed from: interactionLaunchersLookup$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy interactionLaunchersLookup;
    private Map<String, ? extends InteractionModule<Interaction>> interactionModules;

    @Nullable
    private MessageManager messageManager;
    public PayloadSender payloadSender;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String sessionId = n.a();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveDefaultClient$Companion;", "", "()V", "MAX_AUTH_FAILURE_COUNT", "", "authFailureCounter", "sessionId", "", "getSessionId", "updateSessionIdForNewLoginSession", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getSessionId() {
            return ApptentiveDefaultClient.sessionId;
        }

        public final void updateSessionIdForNewLoginSession() {
            fb.g gVar = fb.g.a;
            d.b(gVar.c(), "Old session ID: " + ApptentiveDefaultClient.sessionId);
            ApptentiveDefaultClient.sessionId = n.a();
            d.b(gVar.c(), "New session ID generated: " + ApptentiveDefaultClient.sessionId);
        }

        private Companion() {
        }
    }

    public ApptentiveDefaultClient(@NotNull ApptentiveConfiguration apptentiveConfiguration, @NotNull bb.g gVar, @NotNull g gVar2) {
        Intrinsics.checkNotNullParameter(apptentiveConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(gVar, "httpClient");
        Intrinsics.checkNotNullParameter(gVar2, "executors");
        this.configuration = apptentiveConfiguration;
        this.httpClient = gVar;
        this.executors = gVar2;
        this.engagement = new NullEngagement();
        this.encryption = setInitialEncryptionFromPastSession();
        this.interactionLaunchersLookup = LazyKt.lazy(new Function0<Map<Class<Interaction>, ? extends InteractionLauncher<? super Interaction>>>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$interactionLaunchersLookup$2
            {
                super(0);
            }

            @NotNull
            public final Map<Class<Interaction>, InteractionLauncher<Interaction>> invoke() {
                Map map = this.this$0.interactionModules;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactionModules");
                    map = null;
                }
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    InteractionModule interactionModule = (InteractionModule) ((Map.Entry) it.next()).getValue();
                    arrayList.add(new Pair(interactionModule.getInteractionClass(), interactionModule.provideInteractionLauncher()));
                }
                return MapsKt.toMap(arrayList);
            }
        });
        this.interactionConverter = LazyKt.lazy(new Function0<DefaultInteractionDataConverter>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$interactionConverter$2
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final DefaultInteractionDataConverter m40invoke() {
                Map map = this.this$0.interactionModules;
                if (map == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactionModules");
                    map = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((InteractionModule) entry.getValue()).provideInteractionTypeConverter());
                }
                return new DefaultInteractionDataConverter(linkedHashMap);
            }
        });
    }

    private final void addObservers() {
        getConversationManager$apptentive_feedback_release().getActiveConversation().observe(new Function1<Conversation, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.1

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class C00031 extends FunctionReferenceImpl implements Function5<Event, String, Map<String, ? extends Object>, Map<String, ? extends Object>, List<? extends ExtendedData>, Unit> {
                C00031(Object obj) {
                    super(5, obj, ApptentiveDefaultClient.class, "recordEvent", "recordEvent(Lapptentive/com/android/feedback/engagement/Event;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke((Event) obj, (String) obj2, (Map<String, ? extends Object>) obj3, (Map<String, ? extends Object>) obj4, (List<ExtendedData>) obj5);
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull Event event, @Nullable String str, @Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2, @Nullable List<ExtendedData> list) {
                    Intrinsics.checkNotNullParameter(event, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordEvent(event, str, map, map2, list);
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Interaction, Unit> {
                AnonymousClass2(Object obj) {
                    super(1, obj, ApptentiveDefaultClient.class, "recordInteraction", "recordInteraction(Lapptentive/com/android/feedback/engagement/interactions/Interaction;)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Interaction) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull Interaction interaction) {
                    Intrinsics.checkNotNullParameter(interaction, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordInteraction(interaction);
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$3, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Map<String, ? extends Set<? extends InteractionResponse>>, Unit> {
                AnonymousClass3(Object obj) {
                    super(1, obj, ApptentiveDefaultClient.class, "recordInteractionResponses", "recordInteractionResponses(Ljava/util/Map;)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map<String, ? extends Set<? extends InteractionResponse>>) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull Map<String, ? extends Set<? extends InteractionResponse>> map) {
                    Intrinsics.checkNotNullParameter(map, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordInteractionResponses(map);
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$4, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<Map<String, ? extends Set<? extends InteractionResponse>>, Boolean, Unit> {
                AnonymousClass4(Object obj) {
                    super(2, obj, ApptentiveDefaultClient.class, "recordCurrentAnswer", "recordCurrentAnswer(Ljava/util/Map;Z)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Map<String, ? extends Set<? extends InteractionResponse>>) obj, ((Boolean) obj2).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull Map<String, ? extends Set<? extends InteractionResponse>> map, boolean z) {
                    Intrinsics.checkNotNullParameter(map, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordCurrentAnswer(map, z);
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Conversation) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                ApptentiveDefaultClient apptentiveDefaultClient = ApptentiveDefaultClient.this;
                apptentiveDefaultClient.interactionDataProvider = apptentiveDefaultClient.createInteractionDataProvider(conversation);
                ApptentiveDefaultClient apptentiveDefaultClient2 = ApptentiveDefaultClient.this;
                InteractionDataProvider interactionDataProvider = apptentiveDefaultClient2.interactionDataProvider;
                if (interactionDataProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactionDataProvider");
                    interactionDataProvider = null;
                }
                apptentiveDefaultClient2.engagement = new DefaultEngagement(interactionDataProvider, ApptentiveDefaultClient.this.getInteractionConverter(), ApptentiveDefaultClient.this.createInteractionEngagement(), new C00031(ApptentiveDefaultClient.this), new AnonymousClass2(ApptentiveDefaultClient.this), new AnonymousClass3(ApptentiveDefaultClient.this), new AnonymousClass4(ApptentiveDefaultClient.this));
                ApptentiveKitSDKState.INSTANCE.addEngagementContextFactory(new EngagementContextProvider(ApptentiveDefaultClient.this.engagement, ApptentiveDefaultClient.this.getPayloadSender$apptentive_feedback_release(), ApptentiveDefaultClient.this.executors));
                MessageManager messageManager = ApptentiveDefaultClient.this.getMessageManager();
                if (messageManager != null) {
                    messageManager.onConversationChanged(conversation);
                }
            }
        });
        getConversationManager$apptentive_feedback_release().getSdkAppReleaseUpdate().observe(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    ApptentiveDefaultClient.this.enqueuePayload(AppReleaseAndSDKPayload.INSTANCE.buildPayload(ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().getConversation().getSdk(), ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().getConversation().getAppRelease()));
                }
            }
        });
        getConversationManager$apptentive_feedback_release().getDeviceupdate().observe(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    ApptentiveDefaultClient.this.enqueuePayload(ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().getConversation().getDevice().toDevicePayload$apptentive_feedback_release());
                }
            }
        });
        this.executors.a().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.4
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m34invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m34invoke() {
                d.h(fb.g.a.o(), "Observing App lifecycle");
                u lifecycle = x0.i.a().getLifecycle();
                ApptentiveDefaultClient apptentiveDefaultClient = ApptentiveDefaultClient.this;
                e eVarB = apptentiveDefaultClient.executors.b();
                final ApptentiveDefaultClient apptentiveDefaultClient2 = ApptentiveDefaultClient.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.4.1

                    /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$4$1$1, reason: invalid class name and collision with other inner class name */
                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                    /* synthetic */ class C00041 extends FunctionReferenceImpl implements Function0<Unit> {
                        C00041(Object obj) {
                            super(0, obj, ApptentiveDefaultClient.class, "updateMessageCenterNotification", "updateMessageCenterNotification$apptentive_feedback_release()V", 0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m36invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m36invoke() {
                            ((ApptentiveDefaultClient) ((CallableReference) this).receiver).updateMessageCenterNotification$apptentive_feedback_release();
                        }
                    }

                    {
                        super(0);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                    public /* bridge */ /* synthetic */ Object invoke() throws p {
                        m35invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m35invoke() throws p {
                        apptentiveDefaultClient2.getConversationManager$apptentive_feedback_release().tryFetchAppStatus();
                        apptentiveDefaultClient2.getConversationManager$apptentive_feedback_release().tryFetchEngagementManifest(new C00041(apptentiveDefaultClient2));
                        MessageManager messageManager = apptentiveDefaultClient2.getMessageManager();
                        if (messageManager != null) {
                            messageManager.onAppForeground();
                        }
                    }
                };
                final ApptentiveDefaultClient apptentiveDefaultClient3 = ApptentiveDefaultClient.this;
                lifecycle.a(new ApptentiveLifecycleObserver(apptentiveDefaultClient, eVarB, function0, new Function0<Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.4.2
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m37invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m37invoke() {
                        MessageManager messageManager = apptentiveDefaultClient3.getMessageManager();
                        if (messageManager != null) {
                            messageManager.onAppBackground();
                        }
                    }
                }));
            }
        });
    }

    private final ConversationRepository createConversationRepository(Context context) {
        return new DefaultConversationRepository(createConversationSerializer(), new DefaultAppReleaseFactory(context), new DefaultPersonFactory(), new DefaultDeviceFactory(context), new DefaultSDKFactory(Constants.SDK_VERSION, this.configuration.getDistributionName(), this.configuration.getDistributionVersion()), new DefaultEngagementManifestFactory(), new DefaultEngagementDataFactory());
    }

    private final ConversationSerializer createConversationSerializer() {
        DefaultConversationSerializer defaultConversationSerializer = new DefaultConversationSerializer(FileStorageUtil.INSTANCE.getRosterFile(this.configuration.getApptentiveKey()));
        defaultConversationSerializer.setEncryption(this.encryption);
        return defaultConversationSerializer;
    }

    private final ConversationService createConversationService() {
        return new DefaultConversationService(this.httpClient, this.configuration.getApptentiveKey(), this.configuration.getApptentiveSignature(), 15, Constants.SDK_VERSION, StringUtilsKt.getBaseUrl(this.configuration));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InteractionDataProvider createInteractionDataProvider(Conversation conversation) {
        Object next;
        List<InteractionData> interactions = conversation.getEngagementManifest().getInteractions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(interactions, 10));
        for (InteractionData interactionData : interactions) {
            arrayList.add(TuplesKt.to(interactionData.getId(), interactionData));
        }
        Map map = MapsKt.toMap(arrayList);
        String str = null;
        if (conversation.getAppRelease().getCustomAppStoreURL() != null) {
            Iterator it = map.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((InteractionData) ((Map.Entry) next).getValue()).getType(), InteractionType.INSTANCE.getGoogleInAppReview().getName()));
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                str = (String) entry.getKey();
            }
        }
        return new CriteriaInteractionDataProvider(map, new CachedInvocationProvider(conversation.getEngagementManifest().getTargets(), InvocationConverter.INSTANCE), new DefaultTargetingState(conversation.getPerson(), conversation.getDevice(), conversation.getSdk(), conversation.getAppRelease(), conversation.getRandomSampling(), conversation.getEngagementData(), null, 64, null), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InteractionEngagement createInteractionEngagement() {
        return new DefaultInteractionEngagement(getInteractionLaunchersLookup());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createMessageManager() {
        if (l.a.b().get(MessageRepository.class) == null) {
            ApptentiveKitSDKState.INSTANCE.addMessageRepository(new DefaultMessageRepository(new DefaultMessageSerializer(this.encryption, DefaultStateMachine.INSTANCE.getConversationRoster())));
            d.b(fb.g.a.c(), "MessageRepository registered");
        }
        ConversationService conversationService = this.conversationService;
        if (conversationService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationService");
            conversationService = null;
        }
        e eVarB = this.executors.b();
        ApptentiveKitSDKState apptentiveKitSDKState = ApptentiveKitSDKState.INSTANCE;
        MessageManager messageManager = new MessageManager(conversationService, eVarB, apptentiveKitSDKState.getMessageRepository());
        apptentiveKitSDKState.addMessageManager(new MessageManagerFactoryProvider(messageManager));
        messageManager.addUnreadMessageListener(new ApptentiveDefaultClient$createMessageManager$1$1(this));
        this.messageManager = messageManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueuePayload(Payload payload) {
        if (l.a.b().get(ConversationCredentialProvider.class) != null) {
            getPayloadSender$apptentive_feedback_release().enqueuePayload(payload, ApptentiveKitSDKState.INSTANCE.getConversationCredentialProvider());
        } else {
            d.n(fb.g.a.s(), "Attempting to enqueue payload without conversation credential.");
        }
    }

    private final Map<String, Object> filterCustomData(Map<String, ? extends Object> customData) {
        if (customData == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : customData.entrySet()) {
            if ((entry.getValue() instanceof String) || (entry.getValue() instanceof Number) || (entry.getValue() instanceof Boolean)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!linkedHashMap.isEmpty()) {
            return linkedHashMap;
        }
        d.n(fb.g.a.j(), "Not setting custom data. No supported types found.");
        return null;
    }

    private final void finalizeEncryption() {
        ConversationMetaData activeConversation = DefaultStateMachine.INSTANCE.getConversationRoster().getActiveConversation();
        ConversationState state = activeConversation != null ? activeConversation.getState() : null;
        if (state instanceof ConversationState.LoggedIn) {
            ConversationState.LoggedIn loggedIn = (ConversationState.LoggedIn) state;
            this.encryption = new AESEncryption23(EncryptionUtilsKt.toEncryptionKey(new AESEncryption23(KeyResolverFactory.Companion.getKeyResolver().resolveMultiUserWrapperKey(loggedIn.getSubject())).decrypt(loggedIn.getEncryptionWrapperBytes())));
        } else if ((this.configuration.getShouldEncryptStorage() && (this.encryption instanceof EncryptionNoOp)) || (!this.configuration.getShouldEncryptStorage() && (this.encryption instanceof AESEncryption23))) {
            onFinalEncryptionSettingsChanged();
        }
        d.b(fb.g.a.f(), "Final encryption setting is " + this.encryption.getClass().getSimpleName());
        getConversationManager$apptentive_feedback_release().onEncryptionSetupComplete();
    }

    private final ConversationMetaData findMatchingMetaData(String subClaim) {
        Object next;
        Iterator<T> it = DefaultStateMachine.INSTANCE.getConversationRoster().getLoggedOut().iterator();
        while (it.hasNext()) {
            next = it.next();
            ConversationMetaData conversationMetaData = (ConversationMetaData) next;
            if (conversationMetaData.getState() instanceof ConversationState.LoggedOut) {
                ConversationState state = conversationMetaData.getState();
                Intrinsics.checkNotNull(state, "null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationState.LoggedOut");
                if (Intrinsics.areEqual(((ConversationState.LoggedOut) state).getSubject(), subClaim)) {
                    return (ConversationMetaData) next;
                }
            }
        }
        next = null;
        return (ConversationMetaData) next;
    }

    private final void getConversationToken(final Function1<? super RegisterResult, Unit> registerCallback) {
        getConversationManager$apptentive_feedback_release().tryFetchConversationToken(new Function1<fb.l<? extends Unit>, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.getConversationToken.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((fb.l<Unit>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull fb.l<Unit> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "result");
                if (!(lVar instanceof fb.l.Error)) {
                    if (lVar instanceof fb.l.Success) {
                        this.createMessageManager();
                        Function1<RegisterResult, Unit> function1 = registerCallback;
                        if (function1 != null) {
                            function1.invoke(RegisterResult.Success.INSTANCE);
                        }
                        this.getPayloadSender$apptentive_feedback_release().updateCredential(ApptentiveKitSDKState.INSTANCE.getConversationCredentialProvider());
                        PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
                        ApptentiveDefaultClient apptentiveDefaultClient = this;
                        prefetchManager.initPrefetchDirectory();
                        prefetchManager.downloadPrefetchableResources(apptentiveDefaultClient.getConversationManager$apptentive_feedback_release().getConversation().getEngagementManifest().getPrefetch());
                        return;
                    }
                    return;
                }
                DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                fb.l.Error error = (fb.l.Error) lVar;
                Throwable error2 = error.getError();
                if (!(error2 instanceof y)) {
                    Function1<RegisterResult, Unit> function2 = registerCallback;
                    if (function2 != null) {
                        function2.invoke(new RegisterResult.Exception(error.getError()));
                        return;
                    }
                    return;
                }
                y yVar = (y) error2;
                int statusCode = yVar.getStatusCode();
                String errorMessage = yVar.getErrorMessage();
                Function1<RegisterResult, Unit> function3 = registerCallback;
                if (function3 != null) {
                    if (errorMessage == null) {
                        errorMessage = "Failed to fetch conversation token";
                    }
                    function3.invoke(new RegisterResult.Failure(errorMessage, statusCode));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InteractionDataConverter getInteractionConverter() {
        return (InteractionDataConverter) this.interactionConverter.getValue();
    }

    private final Map<Class<Interaction>, InteractionLauncher<Interaction>> getInteractionLaunchersLookup() {
        return (Map) this.interactionLaunchersLookup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void handleLoginResult(LoginResult result, Function1<? super LoginResult, Unit> callback, boolean transitioningFromAnonymous) throws p {
        if (!(result instanceof LoginResult.Success)) {
            if (result instanceof LoginResult.Error) {
                d.l(fb.g.a.c(), "Failed to login");
                Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Failed to login"));
                return;
            } else if (result instanceof LoginResult.Failure) {
                d.l(fb.g.a.c(), "Failed to login");
                Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Failure("Failed to login", ((LoginResult.Failure) result).getResponseCode()));
                return;
            } else {
                if (result instanceof LoginResult.Exception) {
                    d.l(fb.g.a.c(), "Failed to login");
                    Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Exception(((LoginResult.Exception) result).getError()));
                    return;
                }
                return;
            }
        }
        d.l(fb.g.a.c(), "Successfully logged in");
        if (transitioningFromAnonymous) {
            MessageManager messageManager = this.messageManager;
            if (messageManager != null) {
                messageManager.resetForAnonymousToLogin();
            }
        } else {
            INSTANCE.updateSessionIdForNewLoginSession();
            ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.APP_LAUNCH.getLabelName(), null, 2, null), null, 2, null);
            if (this.messageManager == null) {
                createMessageManager();
                Unit unit = Unit.INSTANCE;
            }
            MessageManager messageManager2 = this.messageManager;
            if (messageManager2 != null) {
                messageManager2.login();
                messageManager2.addUnreadMessageListener(new ApptentiveDefaultClient$handleLoginResult$1$1(this));
            }
        }
        ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.SDK_LOGIN.getLabelName(), null, 2, null), null, 2, null);
        a sharedPrefDataStore = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore();
        setPushIntegration(a.C0013a.b(sharedPrefDataStore, "APPTENTIVE", "pushProvider", 0, 4, null), a.C0013a.c(sharedPrefDataStore, "APPTENTIVE", "pushToken", null, 4, null));
        Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, LoginResult.Success.INSTANCE);
        PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
        prefetchManager.initPrefetchDirectory();
        prefetchManager.downloadPrefetchableResources(getConversationManager$apptentive_feedback_release().getConversation().getEngagementManifest().getPrefetch());
        updateMessageCenterNotification$apptentive_feedback_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    static /* synthetic */ void handleLoginResult$default(ApptentiveDefaultClient apptentiveDefaultClient, LoginResult loginResult, Function1 function1, boolean z, int i, Object obj) throws p {
        if ((i & 4) != 0) {
            z = false;
        }
        apptentiveDefaultClient.handleLoginResult(loginResult, function1, z);
    }

    private final void handleNoActiveConversation(String subClaim, String jwtToken, final Function1<? super LoginResult, Unit> callback) {
        ConversationMetaData conversationMetaDataFindMatchingMetaData = findMatchingMetaData(subClaim);
        String path = null;
        ConversationState state = conversationMetaDataFindMatchingMetaData != null ? conversationMetaDataFindMatchingMetaData.getState() : null;
        ConversationState.LoggedOut loggedOut = state instanceof ConversationState.LoggedOut ? (ConversationState.LoggedOut) state : null;
        String id2 = loggedOut != null ? loggedOut.getId() : null;
        if (id2 == null) {
            getConversationManager$apptentive_feedback_release().createConversationAndLogin$apptentive_feedback_release(jwtToken, subClaim, new Function1<LoginResult, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.handleNoActiveConversation.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                    invoke((LoginResult) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                public final void invoke(@NotNull LoginResult loginResult) throws p {
                    Intrinsics.checkNotNullParameter(loginResult, "result");
                    ApptentiveDefaultClient.handleLoginResult$default(ApptentiveDefaultClient.this, loginResult, callback, false, 4, null);
                }
            });
            return;
        }
        fb.g gVar = fb.g.a;
        d.l(gVar.c(), "Found matching conversation ID in logged out list");
        if (FileUtil.INSTANCE.isConversationCacheStoredInLegacyFormat(conversationMetaDataFindMatchingMetaData.getPath())) {
            d.l(gVar.c(), "Conversation cache is in legacy format.");
            path = conversationMetaDataFindMatchingMetaData.getPath();
        }
        getConversationManager$apptentive_feedback_release().loginSession$apptentive_feedback_release(id2, jwtToken, subClaim, path, new Function1<LoginResult, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.handleNoActiveConversation.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((LoginResult) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull LoginResult loginResult) throws p {
                Intrinsics.checkNotNullParameter(loginResult, "result");
                ApptentiveDefaultClient.handleLoginResult$default(ApptentiveDefaultClient.this, loginResult, callback, false, 4, null);
            }
        });
    }

    private final Map<String, InteractionModule<Interaction>> loadInteractionModules() {
        return InteractionModuleComponent.INSTANCE.m43default().getModules();
    }

    private final void loginAnonymousConversation(String jwtToken, String subject, final Function1<? super LoginResult, Unit> loginCallback) {
        String conversationId = getConversationManager$apptentive_feedback_release().getConversation().getConversationId();
        if (conversationId != null) {
            ConversationManager.loginSession$apptentive_feedback_release$default(getConversationManager$apptentive_feedback_release(), conversationId, jwtToken, subject, null, new Function1<LoginResult, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$loginAnonymousConversation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                    invoke((LoginResult) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
                public final void invoke(@NotNull LoginResult loginResult) throws p {
                    Intrinsics.checkNotNullParameter(loginResult, "result");
                    this.this$0.handleLoginResult(loginResult, loginCallback, true);
                }
            }, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loginAnonymousConversation$default(ApptentiveDefaultClient apptentiveDefaultClient, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        apptentiveDefaultClient.loginAnonymousConversation(str, str2, function1);
    }

    private final void onFinalEncryptionSettingsChanged() {
        ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().d("com.apptentive.sdk.coreinfo", "should_encrypt", this.configuration.getShouldEncryptStorage());
        this.encryption = EncryptionFactory.Companion.getEncryption$default(EncryptionFactory.Companion, this.configuration.getShouldEncryptStorage(), getOldEncryptionSetting(), (EncryptionKey) null, 4, (Object) null);
        getConversationManager$apptentive_feedback_release().updateEncryption(this.encryption);
        FileStorageUtil.INSTANCE.deleteMessageFile();
        this.clearPayloadCache = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPayloadSendFinish(fb.l<PayloadData> result) {
        int i;
        AuthenticationFailedListener authenticationFailedListener;
        MessageManager messageManager;
        if (result instanceof fb.l.Success) {
            PayloadData payloadData = (PayloadData) ((fb.l.Success) result).a();
            if (payloadData.getType() == PayloadType.Message && (messageManager = this.messageManager) != null) {
                messageManager.updateMessageStatus(true, payloadData);
            }
            d.b(fb.g.a.s(), "Payload of type '" + payloadData.getType() + "' successfully sent");
            return;
        }
        if (result instanceof fb.l.Error) {
            fb.l.Error error = (fb.l.Error) result;
            Object data = error.getData();
            PayloadData payloadData2 = data instanceof PayloadData ? (PayloadData) data : null;
            if ((payloadData2 != null ? payloadData2.getType() : null) == PayloadType.Message) {
                MessageManager messageManager2 = this.messageManager;
                if (messageManager2 != null) {
                    messageManager2.updateMessageStatus(false, payloadData2);
                }
                ApptentiveClient.DefaultImpls.engage$default(this, Event.INSTANCE.internal(InternalEvent.EVENT_MESSAGE_HTTP_ERROR.getLabelName(), InteractionType.INSTANCE.getMessageCenter()), null, 2, null);
            }
            Throwable error2 = error.getError();
            AuthenticationFailureException authenticationFailureException = error2 instanceof AuthenticationFailureException ? (AuthenticationFailureException) error2 : null;
            if (authenticationFailureException != null && (i = authFailureCounter) < 3) {
                authFailureCounter = i + 1;
                AuthenticationFailedReason authenticationFailedReason = AuthenticationFailedReason.INSTANCE.parse(authenticationFailureException.getErrorType(), authenticationFailureException.getErrorMessage());
                WeakReference<AuthenticationFailedListener> weakReference = this.authenticationFailedListener;
                if (weakReference != null && (authenticationFailedListener = weakReference.get()) != null) {
                    authenticationFailedListener.onAuthenticationFailed(authenticationFailedReason);
                }
            }
            d.d(fb.g.a.s(), "Payload failed to send: " + error.getError().getCause());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordCurrentAnswer(Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses, boolean reset) {
        getConversationManager$apptentive_feedback_release().recordCurrentResponse(interactionResponses, reset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordEvent(Event event, String interactionId, Map<String, ? extends Object> data, Map<String, ? extends Object> customData, List<ExtendedData> extendedData) {
        getConversationManager$apptentive_feedback_release().recordEvent(event);
        if (!getConversationManager$apptentive_feedback_release().getConversation().getSdkStatus().getMetricsEnabled() && !Intrinsics.areEqual(event.getVendor(), "com.apptentive")) {
            d.l(fb.g.a.j(), "Metrics are disabled. Not sending event: " + event.getFullName());
            return;
        }
        d.b(fb.g.a.j(), "Recording event: " + event.getFullName());
        enqueuePayload(new EventPayload(null, event.getFullName(), interactionId, data, customData, extendedData, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInteraction(Interaction interaction) {
        getConversationManager$apptentive_feedback_release().recordInteraction(interaction.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInteractionResponses(Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses) {
        getConversationManager$apptentive_feedback_release().recordInteractionResponses(interactionResponses);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    private final Encryption setInitialEncryptionFromPastSession() throws p {
        a sharedPrefDataStore = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore();
        Encryption encryption$default = EncryptionFactory.Companion.getEncryption$default(EncryptionFactory.Companion, this.configuration.getShouldEncryptStorage(), getOldEncryptionSetting(), (EncryptionKey) null, 4, (Object) null);
        sharedPrefDataStore.d("com.apptentive.sdk.coreinfo", "should_encrypt", encryption$default instanceof AESEncryption23);
        d.b(fb.g.a.f(), "Initial encryption setting is " + encryption$default.getClass().getSimpleName());
        return encryption$default;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public boolean canShowInteraction(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        InteractionDataProvider interactionDataProvider = this.interactionDataProvider;
        if (interactionDataProvider != null) {
            if (interactionDataProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactionDataProvider");
                interactionDataProvider = null;
            }
            if (interactionDataProvider.getInteractionData(event) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public boolean canShowMessageCenter() {
        InteractionDataProvider interactionDataProvider = this.interactionDataProvider;
        if (interactionDataProvider != null) {
            if (interactionDataProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactionDataProvider");
                interactionDataProvider = null;
            }
            if (interactionDataProvider.getInteractionData(Event.Companion.internal$default(Event.INSTANCE, MessageCenterInteractionKt.EVENT_MESSAGE_CENTER, null, 2, null)) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void clearDependencies() {
        l.a.a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    @NotNull
    public EngagementResult engage(@NotNull Event event, @Nullable Map<String, ? extends Object> customData) throws p {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            return EngagementContext.engage$default(ApptentiveKitSDKState.INSTANCE.getEngagementContext(), event, null, null, filterCustomData(customData), null, null, 54, null);
        } catch (IllegalStateException unused) {
            return new EngagementResult.Error("Apptentive SDK is not initialized. Cannot engage event: " + event.getName());
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void excludeEventsFromThrottling(@NotNull List<String> event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        ThrottleUtils throttleUtils = ThrottleUtils.INSTANCE;
        throttleUtils.setExemptedEvents$apptentive_feedback_release(SetsKt.plus(throttleUtils.getExemptedEvents$apptentive_feedback_release(), CollectionsKt.toSet(event)));
    }

    @NotNull
    /* JADX INFO: renamed from: getConfiguration$apptentive_feedback_release, reason: from getter */
    public final ApptentiveConfiguration getConfiguration() {
        return this.configuration;
    }

    @Nullable
    public final String getConversationId$apptentive_feedback_release() {
        return getConversationManager$apptentive_feedback_release().getConversation().getConversationId();
    }

    @NotNull
    public final ConversationManager getConversationManager$apptentive_feedback_release() {
        ConversationManager conversationManager = this.conversationManager;
        if (conversationManager != null) {
            return conversationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conversationManager");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getMessageManager$apptentive_feedback_release, reason: from getter */
    public final MessageManager getMessageManager() {
        return this.messageManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @NotNull
    public final EncryptionStatus getOldEncryptionSetting() throws p {
        a sharedPrefDataStore = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore();
        if (!FileUtil.INSTANCE.containsFiles(FileStorageUtil.CONVERSATION_DIR) || sharedPrefDataStore.a("com.apptentive.sdk.coreinfo", "should_encrypt")) {
            return sharedPrefDataStore.a("com.apptentive.sdk.coreinfo", "should_encrypt") ? EncryptionStatusKt.getEncryptionStatus(a.C0013a.a(sharedPrefDataStore, "com.apptentive.sdk.coreinfo", "should_encrypt", false, 4, null)) : NoEncryptionStatus.INSTANCE;
        }
        return NotEncrypted.INSTANCE;
    }

    @NotNull
    public final PayloadSender getPayloadSender$apptentive_feedback_release() {
        PayloadSender payloadSender = this.payloadSender;
        if (payloadSender != null) {
            return payloadSender;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payloadSender");
        return null;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @Nullable
    public String getPersonEmail() {
        return getConversationManager$apptentive_feedback_release().getConversation().getPerson().getEmail();
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @Nullable
    public String getPersonName() {
        return getConversationManager$apptentive_feedback_release().getConversation().getPerson().getName();
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public int getUnreadMessageCount() {
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            return messageManager.getUnreadMessageCount();
        }
        return 0;
    }

    public final void initialize$apptentive_feedback_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.interactionModules = loadInteractionModules();
        this.conversationService = createConversationService();
        ApptentiveKitSDKState.INSTANCE.addConversationRepository$apptentive_feedback_release(createConversationRepository(context));
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void login(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        ConversationMetaData activeConversationMetaData = RosterUtils.INSTANCE.getActiveConversationMetaData();
        String strExtractSub = JwtUtils.INSTANCE.extractSub(jwtToken);
        if (strExtractSub == null) {
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Invalid JWT token"));
            return;
        }
        if (activeConversationMetaData == null) {
            d.l(fb.g.a.c(), "No active conversation found");
            handleNoActiveConversation(strExtractSub, jwtToken, callback);
            return;
        }
        if (activeConversationMetaData.getState() instanceof ConversationState.Anonymous) {
            d.l(fb.g.a.c(), "Active conversation is anonymous");
            loginAnonymousConversation(jwtToken, strExtractSub, callback);
            return;
        }
        if (activeConversationMetaData.getState() instanceof ConversationState.LoggedIn) {
            d.l(fb.g.a.c(), "Already logged in. Logout before calling login");
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Already logged in. Logout before calling login"));
            return;
        }
        d.l(fb.g.a.c(), "Cannot login while SDK is in " + activeConversationMetaData.getState());
        Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Cannot login while SDK is in " + activeConversationMetaData.getState()));
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void logout() {
        getConversationManager$apptentive_feedback_release().logoutSession$apptentive_feedback_release(new Function1<fb.l<? extends Unit>, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.logout.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((fb.l<Unit>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull fb.l<Unit> lVar) {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (lVar instanceof fb.l.Success) {
                    String str = null;
                    ApptentiveClient.DefaultImpls.engage$default(ApptentiveDefaultClient.this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.SDK_LOGOUT.getLabelName(), null, 2, null), null, 2, null);
                    ApptentiveDefaultClient.this.enqueuePayload(new LogoutPayload(str, 1, str));
                    ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().setManifestExpired$apptentive_feedback_release();
                    MessageManager messageManager = ApptentiveDefaultClient.this.getMessageManager();
                    if (messageManager != null) {
                        messageManager.logout();
                    }
                    ApptentiveDefaultClient.this.updateMessageCenterNotification$apptentive_feedback_release();
                    ThrottleUtils.INSTANCE.resetEngagedEvents();
                }
            }
        });
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileBytes(@NotNull byte[] bytes, @NotNull String mimeType) throws Throwable {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bytes);
                try {
                    MessageManager messageManager = this.messageManager;
                    if (messageManager != null) {
                        messageManager.sendHiddenAttachmentFromInputStream(byteArrayInputStream2, mimeType);
                    }
                    FileUtil.INSTANCE.ensureClosed(byteArrayInputStream2);
                } catch (Exception e) {
                    e = e;
                    byteArrayInputStream = byteArrayInputStream2;
                    d.e(fb.g.a.p(), "Exception when sending attachment. Closing input stream.", e);
                    FileUtil.INSTANCE.ensureClosed(byteArrayInputStream);
                } catch (Throwable th) {
                    th = th;
                    byteArrayInputStream = byteArrayInputStream2;
                    FileUtil.INSTANCE.ensureClosed(byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileStream(@NotNull InputStream inputStream, @NotNull String mimeType) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            messageManager.sendHiddenAttachmentFromInputStream(inputStream, mimeType);
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileUri(@NotNull String uri) throws Throwable {
        Intrinsics.checkNotNullParameter(uri, "uri");
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            messageManager.sendAttachment(uri, Boolean.TRUE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenTextMessage(@NotNull String message) throws p {
        Intrinsics.checkNotNullParameter(message, "message");
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            MessageManager.sendMessage$default(messageManager, message, null, Boolean.TRUE, 2, null);
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setAuthenticationFailedListener(@NotNull AuthenticationFailedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.authenticationFailedListener = new WeakReference<>(listener);
    }

    public final void setConversationManager$apptentive_feedback_release(@NotNull ConversationManager conversationManager) {
        Intrinsics.checkNotNullParameter(conversationManager, "<set-?>");
        this.conversationManager = conversationManager;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setLocalManifest(@NotNull String json) throws b {
        Intrinsics.checkNotNullParameter(json, "json");
        getConversationManager$apptentive_feedback_release().setTestManifestFromLocal(json);
    }

    public final void setMessageManager$apptentive_feedback_release(@Nullable MessageManager messageManager) {
        this.messageManager = messageManager;
    }

    public final void setPayloadSender$apptentive_feedback_release(@NotNull PayloadSender payloadSender) {
        Intrinsics.checkNotNullParameter(payloadSender, "<set-?>");
        this.payloadSender = payloadSender;
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setPushIntegration(int pushProvider, @NotNull String token) {
        Intrinsics.checkNotNullParameter(token, NotificationUtils.KEY_TOKEN);
        fb.g gVar = fb.g.a;
        d.b(gVar.x(), "Setting push provider with token " + token);
        Device device = getConversationManager$apptentive_feedback_release().getConversation().getDevice();
        IntegrationConfig integrationConfig = device.getIntegrationConfig();
        IntegrationConfigItem integrationConfigItem = new IntegrationConfigItem(MapsKt.mapOf(TuplesKt.to(NotificationUtils.KEY_TOKEN, token)));
        if (pushProvider == 0) {
            integrationConfig.setApptentive(integrationConfigItem);
        } else if (pushProvider == 1) {
            integrationConfig.setParse(integrationConfigItem);
        } else if (pushProvider == 2) {
            integrationConfig.setUrbanAirship(integrationConfigItem);
        } else if (pushProvider != 3) {
            d.d(gVar.c(), "Invalid pushProvider: " + pushProvider);
        } else {
            integrationConfig.setAmazonAwsSns(integrationConfigItem);
        }
        getConversationManager$apptentive_feedback_release().updateDevice(device);
        enqueuePayload(device.toDevicePayload$apptentive_feedback_release());
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    @NotNull
    public EngagementResult showMessageCenter(@Nullable Map<String, ? extends Object> customData) {
        MessageManager messageManager;
        Map<String, ? extends Object> mapFilterCustomData = filterCustomData(customData);
        if (mapFilterCustomData != null && (messageManager = this.messageManager) != null) {
            messageManager.setCustomData(mapFilterCustomData);
        }
        return ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, MessageCenterInteractionKt.EVENT_MESSAGE_CENTER, null, 2, null), null, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void start$apptentive_feedback_release(@NotNull final Context context, @Nullable Function1<? super RegisterResult, Unit> registerCallback) throws p {
        Intrinsics.checkNotNullParameter(context, "context");
        DefaultStateMachine.INSTANCE.onEvent(SDKEvent.ClientStarted.INSTANCE);
        ConversationRepository conversationRepository$apptentive_feedback_release = ApptentiveKitSDKState.INSTANCE.getConversationRepository$apptentive_feedback_release();
        ConversationService conversationService = this.conversationService;
        if (conversationService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationService");
            conversationService = null;
        }
        setConversationManager$apptentive_feedback_release(new ConversationManager(conversationRepository$apptentive_feedback_release, conversationService, new s<LegacyConversationManager>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$start$1
            @NotNull
            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DefaultLegacyConversationManager m42get() {
                return new DefaultLegacyConversationManager(context);
            }
        }, RuntimeUtils.INSTANCE.getApplicationInfo(context).getDebuggable()));
        finalizeEncryption();
        setPayloadSender$apptentive_feedback_release(new SerialPayloadSender(PersistentPayloadQueue.INSTANCE.create(context, this.encryption, this.clearPayloadCache), new ApptentiveDefaultClient$start$2(this)));
        this.clearPayloadCache = false;
        getConversationToken(registerCallback);
        PayloadSender payloadSender$apptentive_feedback_release = getPayloadSender$apptentive_feedback_release();
        Intrinsics.checkNotNull(payloadSender$apptentive_feedback_release, "null cannot be cast to non-null type apptentive.com.android.feedback.payload.SerialPayloadSender");
        if (!((SerialPayloadSender) payloadSender$apptentive_feedback_release).getHasPayloadService()) {
            PayloadSender payloadSender$apptentive_feedback_release2 = getPayloadSender$apptentive_feedback_release();
            Intrinsics.checkNotNull(payloadSender$apptentive_feedback_release2, "null cannot be cast to non-null type apptentive.com.android.feedback.payload.SerialPayloadSender");
            SerialPayloadSender serialPayloadSender = (SerialPayloadSender) payloadSender$apptentive_feedback_release2;
            ConversationService conversationService2 = this.conversationService;
            if (conversationService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("conversationService");
                conversationService2 = null;
            }
            serialPayloadSender.setPayloadService(new ConversationPayloadService(conversationService2));
        }
        addObservers();
        updateMessageCenterNotification$apptentive_feedback_release();
        ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.APP_LAUNCH.getLabelName(), null, 2, null), null, 2, null);
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateDevice(@Nullable Pair<String, ? extends Object> customData, @Nullable String deleteKey) {
        Device deviceCopy$default;
        Device device = getConversationManager$apptentive_feedback_release().getConversation().getDevice();
        if (customData != null) {
            deviceCopy$default = Device.copy$default(device, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, new CustomData(MapsKt.plus(device.getCustomData().getContent(), customData)), null, 25165823, null);
        } else {
            deviceCopy$default = deleteKey != null ? Device.copy$default(device, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, new CustomData(MapsKt.minus(device.getCustomData().getContent(), deleteKey)), null, 25165823, null) : device;
        }
        if (Intrinsics.areEqual(device, deviceCopy$default)) {
            return;
        }
        getConversationManager$apptentive_feedback_release().updateDevice(deviceCopy$default);
        enqueuePayload(deviceCopy$default.toDevicePayload$apptentive_feedback_release());
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateMParticleID(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Person person = getConversationManager$apptentive_feedback_release().getConversation().getPerson();
        Person personCopy$default = Person.copy$default(person, null, null, null, id2, null, 23, null);
        if (Intrinsics.areEqual(person, personCopy$default)) {
            return;
        }
        getConversationManager$apptentive_feedback_release().updatePerson(personCopy$default);
        enqueuePayload(personCopy$default.toPersonPayload$apptentive_feedback_release());
    }

    public final void updateMessageCenterNotification$apptentive_feedback_release() {
        MessageCenterNotification messageCenterNotification = new MessageCenterNotification(canShowMessageCenter(), getUnreadMessageCount(), getPersonName(), getPersonEmail());
        Apptentive apptentive2 = Apptentive.INSTANCE;
        if (Intrinsics.areEqual(messageCenterNotification, apptentive2.getMessageCenterNotificationSubject$apptentive_feedback_release().getValue())) {
            return;
        }
        apptentive2.getMessageCenterNotificationSubject$apptentive_feedback_release().setValue(messageCenterNotification);
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updatePerson(@Nullable String name, @Nullable String email, @Nullable Pair<String, ? extends Object> customData, @Nullable String deleteKey) {
        Person personCopy$default;
        Person person = getConversationManager$apptentive_feedback_release().getConversation().getPerson();
        if (name != null) {
            personCopy$default = Person.copy$default(person, null, null, name, null, null, 27, null);
        } else if (email != null) {
            personCopy$default = Person.copy$default(person, null, email, null, null, null, 29, null);
        } else if (customData != null) {
            personCopy$default = Person.copy$default(person, null, null, null, null, new CustomData(MapsKt.plus(person.getCustomData().getContent(), customData)), 15, null);
        } else {
            personCopy$default = deleteKey != null ? Person.copy$default(person, null, null, null, null, new CustomData(MapsKt.minus(person.getCustomData().getContent(), deleteKey)), 15, null) : person;
        }
        if (Intrinsics.areEqual(person, personCopy$default)) {
            return;
        }
        getConversationManager$apptentive_feedback_release().updatePerson(personCopy$default);
        enqueuePayload(personCopy$default.toPersonPayload$apptentive_feedback_release());
        updateMessageCenterNotification$apptentive_feedback_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateToken(@NotNull String jwtToken, @Nullable Function1<? super LoginResult, Unit> callback) throws p {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        getConversationManager$apptentive_feedback_release().updateToken$apptentive_feedback_release(jwtToken, callback);
        if (l.a.b().get(ConversationCredentialProvider.class) != null) {
            getPayloadSender$apptentive_feedback_release().updateCredential(ApptentiveKitSDKState.INSTANCE.getConversationCredentialProvider());
        } else {
            d.n(fb.g.a.s(), "Attempting to update token without conversation credentials.");
        }
    }
}
