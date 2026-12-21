package apptentive.com.android.feedback;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.concurrent.Executors;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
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
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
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
import apptentive.com.android.feedback.message.MessageManagerFactory;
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
import apptentive.com.android.feedback.payload.AuthenticationFailureException;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.payload.PayloadSender;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.feedback.payload.PersistentPayloadQueue;
import apptentive.com.android.feedback.payload.SerialPayloadSender;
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
import apptentive.com.android.network.HttpClient;
import apptentive.com.android.network.UnexpectedResponseException;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonException;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogLevel;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.Result;
import apptentive.com.android.util.UUIDUtils;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.apptentive.android.sdk.conversation.DefaultLegacyConversationManager;
import com.apptentive.android.sdk.conversation.LegacyConversationManager;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ª\u00012\u00020\u0001:\u0002ª\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020\rH\u0016J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0003J\b\u0010E\u001a\u00020FH\u0002J\b\u0010G\u001a\u00020\u0017H\u0002J\u0010\u0010H\u001a\u00020#2\u0006\u0010I\u001a\u00020JH\u0002J\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020<H\u0002J(\u0010N\u001a\u00020O2\u0006\u0010>\u001a\u00020?2\u0016\u0010P\u001a\u0012\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010%H\u0016J\u0010\u0010R\u001a\u00020<2\u0006\u0010S\u001a\u00020TH\u0002J0\u0010U\u001a\u0012\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010%2\u0016\u0010P\u001a\u0012\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010%H\u0002J\b\u0010V\u001a\u00020<H\u0002J\u0016\u0010W\u001a\u0004\u0018\u00010X2\n\u0010Y\u001a\u00060-j\u0002`ZH\u0002J\u000f\u0010[\u001a\u0004\u0018\u00010-H\u0000¢\u0006\u0002\b\\J-\u0010]\u001a\u00020<2#\u0010^\u001a\u001f\u0012\u0013\u0012\u00110`¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_H\u0003J\u0006\u0010d\u001a\u00020eJ\n\u0010f\u001a\u0004\u0018\u00010-H\u0016J\n\u0010g\u001a\u0004\u0018\u00010-H\u0016J\b\u0010h\u001a\u00020iH\u0016J?\u0010j\u001a\u00020<2\u0006\u0010c\u001a\u00020k2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110k¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_2\b\b\u0002\u0010m\u001a\u00020\rH\u0002JA\u0010n\u001a\u00020<2\n\u0010Y\u001a\u00060-j\u0002`Z2\u0006\u0010o\u001a\u00020-2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110k¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_H\u0003J\u0015\u0010p\u001a\u00020<2\u0006\u0010C\u001a\u00020DH\u0000¢\u0006\u0002\bqJ\u001a\u0010r\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0.0%H\u0002J9\u0010s\u001a\u00020<2\n\u0010o\u001a\u00060-j\u0002`Z2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110k¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_H\u0017JC\u0010t\u001a\u00020<2\n\u0010o\u001a\u00060-j\u0002`Z2\u0006\u0010u\u001a\u00020-2%\b\u0002\u0010v\u001a\u001f\u0012\u0013\u0012\u00110k¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_H\u0003J\b\u0010w\u001a\u00020<H\u0016J\b\u0010x\u001a\u00020<H\u0002J\u0016\u0010y\u001a\u00020<2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020{0zH\u0003J+\u0010|\u001a\u00020<2\u0018\u0010}\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0~0%2\u0007\u0010\u0080\u0001\u001a\u00020\rH\u0003J`\u0010\u0081\u0001\u001a\u00020<2\u0006\u0010>\u001a\u00020?2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010-2\u0017\u0010\u0083\u0001\u001a\u0012\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010%2\u0016\u0010P\u001a\u0012\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010%2\u0011\u0010\u0084\u0001\u001a\f\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0085\u0001H\u0003J\u0012\u0010\u0087\u0001\u001a\u00020<2\u0007\u0010\u0088\u0001\u001a\u00020'H\u0003J#\u0010\u0089\u0001\u001a\u00020<2\u0018\u0010}\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0~0%H\u0003J\u001c\u0010\u008a\u0001\u001a\u00020<2\b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020-H\u0016J\u001c\u0010\u008e\u0001\u001a\u00020<2\b\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u008d\u0001\u001a\u00020-H\u0016J\u0012\u0010\u0091\u0001\u001a\u00020<2\u0007\u0010\u0092\u0001\u001a\u00020-H\u0016J\u0012\u0010\u0093\u0001\u001a\u00020<2\u0007\u0010\u0094\u0001\u001a\u00020-H\u0016J\u0012\u0010\u0095\u0001\u001a\u00020<2\u0007\u0010\u0096\u0001\u001a\u00020\u000bH\u0016J\t\u0010\u0097\u0001\u001a\u00020\u0019H\u0002J\u0012\u0010\u0098\u0001\u001a\u00020<2\u0007\u0010\u0099\u0001\u001a\u00020-H\u0016J\u001b\u0010\u009a\u0001\u001a\u00020<2\u0007\u0010\u009b\u0001\u001a\u00020i2\u0007\u0010\u009c\u0001\u001a\u00020-H\u0016J!\u0010\u009d\u0001\u001a\u00020O2\u0016\u0010P\u001a\u0012\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010%H\u0016J<\u0010\u009e\u0001\u001a\u00020<2\u0006\u0010C\u001a\u00020D2#\u0010^\u001a\u001f\u0012\u0013\u0012\u00110`¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_H\u0001¢\u0006\u0003\b\u009f\u0001J-\u0010 \u0001\u001a\u00020<2\u0017\u0010P\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010¡\u00012\t\u0010¢\u0001\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010£\u0001\u001a\u00020<2\u0007\u0010¤\u0001\u001a\u00020-H\u0016J\u000f\u0010¥\u0001\u001a\u00020<H\u0000¢\u0006\u0003\b¦\u0001JB\u0010§\u0001\u001a\u00020<2\b\u0010b\u001a\u0004\u0018\u00010-2\t\u0010¨\u0001\u001a\u0004\u0018\u00010-2\u0017\u0010P\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010¡\u00012\t\u0010¢\u0001\u001a\u0004\u0018\u00010-H\u0016J:\u0010©\u0001\u001a\u00020<2\n\u0010o\u001a\u00060-j\u0002`Z2#\u0010l\u001a\u001f\u0012\u0013\u0012\u00110k¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0004\u0012\u00020<\u0018\u00010_H\u0016R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R3\u0010$\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0(0%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b)\u0010*R \u0010,\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0.0%X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000206X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006«\u0001"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveDefaultClient;", "Lapptentive/com/android/feedback/ApptentiveClient;", "configuration", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "httpClient", "Lapptentive/com/android/network/HttpClient;", "executors", "Lapptentive/com/android/concurrent/Executors;", "(Lapptentive/com/android/feedback/ApptentiveConfiguration;Lapptentive/com/android/network/HttpClient;Lapptentive/com/android/concurrent/Executors;)V", "authenticationFailedListener", "Ljava/lang/ref/WeakReference;", "Lapptentive/com/android/feedback/AuthenticationFailedListener;", "clearPayloadCache", "", "getConfiguration$apptentive_feedback_release", "()Lapptentive/com/android/feedback/ApptentiveConfiguration;", "conversationManager", "Lapptentive/com/android/feedback/conversation/ConversationManager;", "getConversationManager$apptentive_feedback_release", "()Lapptentive/com/android/feedback/conversation/ConversationManager;", "setConversationManager$apptentive_feedback_release", "(Lapptentive/com/android/feedback/conversation/ConversationManager;)V", "conversationService", "Lapptentive/com/android/feedback/backend/ConversationService;", "encryption", "Lapptentive/com/android/encryption/Encryption;", "engagement", "Lapptentive/com/android/feedback/engagement/Engagement;", "interactionConverter", "Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;", "getInteractionConverter", "()Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;", "interactionConverter$delegate", "Lkotlin/Lazy;", "interactionDataProvider", "Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "interactionLaunchersLookup", "", "Ljava/lang/Class;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionLauncher;", "getInteractionLaunchersLookup", "()Ljava/util/Map;", "interactionLaunchersLookup$delegate", "interactionModules", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionModule;", "messageManager", "Lapptentive/com/android/feedback/message/MessageManager;", "getMessageManager$apptentive_feedback_release", "()Lapptentive/com/android/feedback/message/MessageManager;", "setMessageManager$apptentive_feedback_release", "(Lapptentive/com/android/feedback/message/MessageManager;)V", "payloadSender", "Lapptentive/com/android/feedback/payload/PayloadSender;", "getPayloadSender$apptentive_feedback_release", "()Lapptentive/com/android/feedback/payload/PayloadSender;", "setPayloadSender$apptentive_feedback_release", "(Lapptentive/com/android/feedback/payload/PayloadSender;)V", "addObservers", "", "canShowInteraction", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/engagement/Event;", "canShowMessageCenter", "createConversationRepository", "Lapptentive/com/android/feedback/conversation/ConversationRepository;", "context", "Landroid/content/Context;", "createConversationSerializer", "Lapptentive/com/android/feedback/conversation/ConversationSerializer;", "createConversationService", "createInteractionDataProvider", "conversation", "Lapptentive/com/android/feedback/model/Conversation;", "createInteractionEngagement", "Lapptentive/com/android/feedback/engagement/InteractionEngagement;", "createMessageManager", "engage", "Lapptentive/com/android/feedback/EngagementResult;", "customData", "", "enqueuePayload", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/model/payloads/Payload;", "filterCustomData", "finalizeEncryption", "findMatchingMetaData", "Lapptentive/com/android/feedback/conversation/ConversationMetaData;", "subClaim", "Lapptentive/com/android/feedback/utils/JwtString;", "getConversationId", "getConversationId$apptentive_feedback_release", "getConversationToken", "registerCallback", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/RegisterResult;", "Lkotlin/ParameterName;", "name", "result", "getOldEncryptionSetting", "Lapptentive/com/android/encryption/EncryptionStatus;", "getPersonEmail", "getPersonName", "getUnreadMessageCount", "", "handleLoginResult", "Lapptentive/com/android/feedback/LoginResult;", "callback", "transitioningFromAnonymous", "handleNoActiveConversation", "jwtToken", "initialize", "initialize$apptentive_feedback_release", "loadInteractionModules", "login", "loginAnonymousConversation", "subject", "loginCallback", "logout", "onFinalEncryptionSettingsChanged", "onPayloadSendFinish", "Lapptentive/com/android/util/Result;", "Lapptentive/com/android/feedback/payload/PayloadData;", "recordCurrentAnswer", "interactionResponses", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "reset", "recordEvent", "interactionId", "data", "extendedData", "", "Lapptentive/com/android/feedback/model/payloads/ExtendedData;", "recordInteraction", TextModalViewModel.CODE_POINT_INTERACTION, "recordInteractionResponses", "sendHiddenAttachmentFileBytes", "bytes", "", "mimeType", "sendHiddenAttachmentFileStream", "inputStream", "Ljava/io/InputStream;", "sendHiddenAttachmentFileUri", "uri", "sendHiddenTextMessage", "message", "setAuthenticationFailedListener", "listener", "setInitialEncryptionFromPastSession", "setLocalManifest", "json", "setPushIntegration", "pushProvider", "token", "showMessageCenter", "start", "start$apptentive_feedback_release", "updateDevice", "Lkotlin/Pair;", "deleteKey", "updateMParticleID", "id", "updateMessageCenterNotification", "updateMessageCenterNotification$apptentive_feedback_release", "updatePerson", "email", "updateToken", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApptentiveDefaultClient implements ApptentiveClient {
    public static final int MAX_AUTH_FAILURE_COUNT = 3;
    private static int authFailureCounter;
    private WeakReference<AuthenticationFailedListener> authenticationFailedListener;
    private boolean clearPayloadCache;
    private final ApptentiveConfiguration configuration;
    public ConversationManager conversationManager;
    private ConversationService conversationService;
    private Encryption encryption;
    private Engagement engagement;
    private final Executors executors;
    private final HttpClient httpClient;

    /* JADX INFO: renamed from: interactionConverter$delegate, reason: from kotlin metadata */
    private final Lazy interactionConverter;
    private InteractionDataProvider interactionDataProvider;

    /* JADX INFO: renamed from: interactionLaunchersLookup$delegate, reason: from kotlin metadata */
    private final Lazy interactionLaunchersLookup;
    private Map<String, ? extends InteractionModule<Interaction>> interactionModules;
    private MessageManager messageManager;
    public PayloadSender payloadSender;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String sessionId = UUIDUtils.generateUUID();

    public ApptentiveDefaultClient(ApptentiveConfiguration apptentiveConfiguration, HttpClient httpClient, Executors executors) {
        Intrinsics.checkNotNullParameter(apptentiveConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(executors, "executors");
        this.configuration = apptentiveConfiguration;
        this.httpClient = httpClient;
        this.executors = executors;
        this.engagement = new NullEngagement();
        this.encryption = setInitialEncryptionFromPastSession();
        this.interactionLaunchersLookup = LazyKt.lazy(new Function0<Map<Class<Interaction>, ? extends InteractionLauncher<? super Interaction>>>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$interactionLaunchersLookup$2
            {
                super(0);
            }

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

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final DefaultInteractionDataConverter m36invoke() {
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

    /* JADX INFO: renamed from: getConfiguration$apptentive_feedback_release, reason: from getter */
    public final ApptentiveConfiguration getConfiguration() {
        return this.configuration;
    }

    public final ConversationManager getConversationManager$apptentive_feedback_release() {
        ConversationManager conversationManager = this.conversationManager;
        if (conversationManager != null) {
            return conversationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conversationManager");
        return null;
    }

    public final void setConversationManager$apptentive_feedback_release(ConversationManager conversationManager) {
        Intrinsics.checkNotNullParameter(conversationManager, "<set-?>");
        this.conversationManager = conversationManager;
    }

    public final PayloadSender getPayloadSender$apptentive_feedback_release() {
        PayloadSender payloadSender = this.payloadSender;
        if (payloadSender != null) {
            return payloadSender;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payloadSender");
        return null;
    }

    public final void setPayloadSender$apptentive_feedback_release(PayloadSender payloadSender) {
        Intrinsics.checkNotNullParameter(payloadSender, "<set-?>");
        this.payloadSender = payloadSender;
    }

    /* JADX INFO: renamed from: getMessageManager$apptentive_feedback_release, reason: from getter */
    public final MessageManager getMessageManager() {
        return this.messageManager;
    }

    public final void setMessageManager$apptentive_feedback_release(MessageManager messageManager) {
        this.messageManager = messageManager;
    }

    public final void initialize$apptentive_feedback_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.interactionModules = loadInteractionModules();
        this.conversationService = createConversationService();
        DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
        final ConversationRepository conversationRepositoryCreateConversationRepository = createConversationRepository(context);
        dependencyProvider.getLookup().put(ConversationRepository.class, new Provider<ConversationRepository>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$initialize$$inlined$register$1
            /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.conversation.ConversationRepository, java.lang.Object] */
            public ConversationRepository get() {
                return conversationRepositoryCreateConversationRepository;
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void start$apptentive_feedback_release(final Context context, Function1<? super RegisterResult, Unit> registerCallback) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(context, "context");
        DefaultStateMachine.INSTANCE.onEvent(SDKEvent.ClientStarted.INSTANCE);
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(ConversationRepository.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + ConversationRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationRepository");
        }
        ConversationRepository conversationRepository = (ConversationRepository) obj;
        ConversationService conversationService = this.conversationService;
        if (conversationService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationService");
            conversationService = null;
        }
        setConversationManager$apptentive_feedback_release(new ConversationManager(conversationRepository, conversationService, new Provider<LegacyConversationManager>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$start$1
            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DefaultLegacyConversationManager m38get() {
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
        ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.APP_LAUNCH.getLabelName(), null, 2, null), null, 2, null);
    }

    private final void getConversationToken(final Function1<? super RegisterResult, Unit> registerCallback) {
        getConversationManager$apptentive_feedback_release().tryFetchConversationToken(new Function1<Result<? extends Unit>, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.getConversationToken.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                invoke((Result<Unit>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(Result<Unit> result) throws MissingProviderException {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof Result.Error) {
                    DefaultStateMachine.INSTANCE.onEvent(SDKEvent.Error.INSTANCE);
                    Result.Error error = (Result.Error) result;
                    Throwable error2 = error.getError();
                    if (error2 instanceof UnexpectedResponseException) {
                        UnexpectedResponseException unexpectedResponseException = (UnexpectedResponseException) error2;
                        int statusCode = unexpectedResponseException.getStatusCode();
                        String errorMessage = unexpectedResponseException.getErrorMessage();
                        Function1<RegisterResult, Unit> function1 = registerCallback;
                        if (function1 != null) {
                            if (errorMessage == null) {
                                errorMessage = "Failed to fetch conversation token";
                            }
                            function1.invoke(new RegisterResult.Failure(errorMessage, statusCode));
                            return;
                        }
                        return;
                    }
                    Function1<RegisterResult, Unit> function2 = registerCallback;
                    if (function2 != null) {
                        function2.invoke(new RegisterResult.Exception(error.getError()));
                        return;
                    }
                    return;
                }
                if (result instanceof Result.Success) {
                    this.getConversationManager$apptentive_feedback_release().tryFetchEngagementManifest();
                    this.getConversationManager$apptentive_feedback_release().tryFetchAppConfiguration();
                    this.createMessageManager();
                    Function1<RegisterResult, Unit> function3 = registerCallback;
                    if (function3 != null) {
                        function3.invoke(RegisterResult.Success.INSTANCE);
                    }
                    Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(ConversationCredentialProvider.class);
                    if (provider == null) {
                        throw new MissingProviderException("Provider is not registered: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                    }
                    Object obj = provider.get();
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationCredentialProvider");
                    }
                    this.getPayloadSender$apptentive_feedback_release().updateCredential((ConversationCredentialProvider) obj);
                    PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
                    ApptentiveDefaultClient apptentiveDefaultClient = this;
                    prefetchManager.initPrefetchDirectory();
                    prefetchManager.downloadPrefetchableResources(apptentiveDefaultClient.getConversationManager$apptentive_feedback_release().getConversation().getEngagementManifest().getPrefetch());
                }
            }
        });
    }

    private final void addObservers() {
        getConversationManager$apptentive_feedback_release().getActiveConversation().observe(new Function1<Conversation, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Conversation) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Conversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                if (Log.canLog(LogLevel.Verbose)) {
                    conversation.logConversation$apptentive_feedback_release();
                }
                ApptentiveDefaultClient apptentiveDefaultClient = ApptentiveDefaultClient.this;
                apptentiveDefaultClient.interactionDataProvider = apptentiveDefaultClient.createInteractionDataProvider(conversation);
                ApptentiveDefaultClient apptentiveDefaultClient2 = ApptentiveDefaultClient.this;
                InteractionDataProvider interactionDataProvider = apptentiveDefaultClient2.interactionDataProvider;
                if (interactionDataProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactionDataProvider");
                    interactionDataProvider = null;
                }
                apptentiveDefaultClient2.engagement = new DefaultEngagement(interactionDataProvider, ApptentiveDefaultClient.this.getInteractionConverter(), ApptentiveDefaultClient.this.createInteractionEngagement(), new C00011(ApptentiveDefaultClient.this), new AnonymousClass2(ApptentiveDefaultClient.this), new AnonymousClass3(ApptentiveDefaultClient.this), new AnonymousClass4(ApptentiveDefaultClient.this));
                DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
                dependencyProvider.getLookup().put(EngagementContextFactory.class, new EngagementContextProvider(ApptentiveDefaultClient.this.engagement, ApptentiveDefaultClient.this.getPayloadSender$apptentive_feedback_release(), ApptentiveDefaultClient.this.executors));
                MessageManager messageManager = ApptentiveDefaultClient.this.getMessageManager();
                if (messageManager != null) {
                    messageManager.onConversationChanged(conversation);
                }
                ApptentiveDefaultClient.this.updateMessageCenterNotification$apptentive_feedback_release();
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class C00011 extends FunctionReferenceImpl implements Function5<Event, String, Map<String, ? extends Object>, Map<String, ? extends Object>, List<? extends ExtendedData>, Unit> {
                C00011(Object obj) {
                    super(5, obj, ApptentiveDefaultClient.class, "recordEvent", "recordEvent(Lapptentive/com/android/feedback/engagement/Event;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", 0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws MissingProviderException {
                    invoke((Event) obj, (String) obj2, (Map<String, ? extends Object>) obj3, (Map<String, ? extends Object>) obj4, (List<ExtendedData>) obj5);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public final void invoke(Event event, String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, List<ExtendedData> list) throws MissingProviderException {
                    Intrinsics.checkNotNullParameter(event, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordEvent(event, str, map, map2, list);
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Interaction, Unit> {
                AnonymousClass2(Object obj) {
                    super(1, obj, ApptentiveDefaultClient.class, "recordInteraction", "recordInteraction(Lapptentive/com/android/feedback/engagement/interactions/Interaction;)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Interaction) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Interaction interaction) {
                    Intrinsics.checkNotNullParameter(interaction, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordInteraction(interaction);
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Map<String, ? extends Set<? extends InteractionResponse>>, Unit> {
                AnonymousClass3(Object obj) {
                    super(1, obj, ApptentiveDefaultClient.class, "recordInteractionResponses", "recordInteractionResponses(Ljava/util/Map;)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Map<String, ? extends Set<? extends InteractionResponse>>) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Map<String, ? extends Set<? extends InteractionResponse>> map) {
                    Intrinsics.checkNotNullParameter(map, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordInteractionResponses(map);
                }
            }

            /* JADX INFO: renamed from: apptentive.com.android.feedback.ApptentiveDefaultClient$addObservers$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<Map<String, ? extends Set<? extends InteractionResponse>>, Boolean, Unit> {
                AnonymousClass4(Object obj) {
                    super(2, obj, ApptentiveDefaultClient.class, "recordCurrentAnswer", "recordCurrentAnswer(Ljava/util/Map;Z)V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Map<String, ? extends Set<? extends InteractionResponse>>) obj, ((Boolean) obj2).booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Map<String, ? extends Set<? extends InteractionResponse>> map, boolean z) {
                    Intrinsics.checkNotNullParameter(map, "p0");
                    ((ApptentiveDefaultClient) ((CallableReference) this).receiver).recordCurrentAnswer(map, z);
                }
            }
        });
        getConversationManager$apptentive_feedback_release().getSdkAppReleaseUpdate().observe(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.2
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                invoke(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(boolean z) throws MissingProviderException {
                if (z) {
                    ApptentiveDefaultClient.this.enqueuePayload(AppReleaseAndSDKPayload.INSTANCE.buildPayload(ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().getConversation().getSdk(), ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().getConversation().getAppRelease()));
                }
            }
        });
        getConversationManager$apptentive_feedback_release().getDeviceupdate().observe(new Function1<Boolean, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.3
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                invoke(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(boolean z) throws MissingProviderException {
                if (z) {
                    ApptentiveDefaultClient.this.enqueuePayload(ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().getConversation().getDevice().toDevicePayload$apptentive_feedback_release());
                }
            }
        });
        this.executors.getMain().execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.4
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m31invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m31invoke() {
                Log.i(LogTags.INSTANCE.getLIFE_CYCLE_OBSERVER(), "Observing App lifecycle");
                Lifecycle lifecycle = ProcessLifecycleOwner.get().getLifecycle();
                ApptentiveDefaultClient apptentiveDefaultClient = ApptentiveDefaultClient.this;
                Executor state = apptentiveDefaultClient.executors.getState();
                final ApptentiveDefaultClient apptentiveDefaultClient2 = ApptentiveDefaultClient.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.4.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m32invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m32invoke() {
                        apptentiveDefaultClient2.getConversationManager$apptentive_feedback_release().tryFetchEngagementManifest();
                        apptentiveDefaultClient2.getConversationManager$apptentive_feedback_release().tryFetchAppConfiguration();
                        MessageManager messageManager = apptentiveDefaultClient2.getMessageManager();
                        if (messageManager != null) {
                            messageManager.onAppForeground();
                        }
                    }
                };
                final ApptentiveDefaultClient apptentiveDefaultClient3 = ApptentiveDefaultClient.this;
                lifecycle.addObserver(new ApptentiveLifecycleObserver(apptentiveDefaultClient, state, function0, new Function0<Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.addObservers.4.2
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m33invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m33invoke() {
                        MessageManager messageManager = apptentiveDefaultClient3.getMessageManager();
                        if (messageManager != null) {
                            messageManager.onAppBackground();
                        }
                    }
                }));
            }
        });
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void login(String jwtToken, Function1<? super LoginResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        ConversationMetaData activeConversationMetaData = RosterUtils.INSTANCE.getActiveConversationMetaData();
        String strExtractSub = JwtUtils.INSTANCE.extractSub(jwtToken);
        if (strExtractSub == null) {
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Invalid JWT token"));
            return;
        }
        if (activeConversationMetaData == null) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "No active conversation found");
            handleNoActiveConversation(strExtractSub, jwtToken, callback);
            return;
        }
        if (activeConversationMetaData.getState() instanceof ConversationState.Anonymous) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "Active conversation is anonymous");
            loginAnonymousConversation(jwtToken, strExtractSub, callback);
            return;
        }
        if (activeConversationMetaData.getState() instanceof ConversationState.LoggedIn) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "Already logged in. Logout before calling login");
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Already logged in. Logout before calling login"));
            return;
        }
        Log.v(LogTags.INSTANCE.getCONVERSATION(), "Cannot login while SDK is in " + activeConversationMetaData.getState());
        Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Cannot login while SDK is in " + activeConversationMetaData.getState()));
    }

    private final void handleNoActiveConversation(String subClaim, String jwtToken, final Function1<? super LoginResult, Unit> callback) {
        ConversationMetaData conversationMetaDataFindMatchingMetaData = findMatchingMetaData(subClaim);
        String path = null;
        ConversationState state = conversationMetaDataFindMatchingMetaData != null ? conversationMetaDataFindMatchingMetaData.getState() : null;
        ConversationState.LoggedOut loggedOut = state instanceof ConversationState.LoggedOut ? (ConversationState.LoggedOut) state : null;
        String id = loggedOut != null ? loggedOut.getId() : null;
        if (id != null) {
            LogTags logTags = LogTags.INSTANCE;
            Log.v(logTags.getCONVERSATION(), "Found matching conversation ID in logged out list");
            if (FileUtil.INSTANCE.isConversationCacheStoredInLegacyFormat(conversationMetaDataFindMatchingMetaData.getPath())) {
                Log.v(logTags.getCONVERSATION(), "Conversation cache is in legacy format.");
                path = conversationMetaDataFindMatchingMetaData.getPath();
            }
            getConversationManager$apptentive_feedback_release().loginSession$apptentive_feedback_release(id, jwtToken, subClaim, path, new Function1<LoginResult, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.handleNoActiveConversation.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                    invoke((LoginResult) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public final void invoke(LoginResult loginResult) throws MissingProviderException {
                    Intrinsics.checkNotNullParameter(loginResult, "result");
                    ApptentiveDefaultClient.handleLoginResult$default(ApptentiveDefaultClient.this, loginResult, callback, false, 4, null);
                }
            });
            return;
        }
        getConversationManager$apptentive_feedback_release().createConversationAndLogin$apptentive_feedback_release(jwtToken, subClaim, new Function1<LoginResult, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.handleNoActiveConversation.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                invoke((LoginResult) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(LoginResult loginResult) throws MissingProviderException {
                Intrinsics.checkNotNullParameter(loginResult, "result");
                ApptentiveDefaultClient.handleLoginResult$default(ApptentiveDefaultClient.this, loginResult, callback, false, 4, null);
            }
        });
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

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loginAnonymousConversation$default(ApptentiveDefaultClient apptentiveDefaultClient, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        apptentiveDefaultClient.loginAnonymousConversation(str, str2, function1);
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

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                    invoke((LoginResult) obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
                public final void invoke(LoginResult loginResult) throws MissingProviderException {
                    Intrinsics.checkNotNullParameter(loginResult, "result");
                    this.this$0.handleLoginResult(loginResult, loginCallback, true);
                }
            }, 8, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    static /* synthetic */ void handleLoginResult$default(ApptentiveDefaultClient apptentiveDefaultClient, LoginResult loginResult, Function1 function1, boolean z, int i, Object obj) throws MissingProviderException {
        if ((i & 4) != 0) {
            z = false;
        }
        apptentiveDefaultClient.handleLoginResult(loginResult, function1, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void handleLoginResult(LoginResult result, Function1<? super LoginResult, Unit> callback, boolean transitioningFromAnonymous) throws MissingProviderException {
        if (result instanceof LoginResult.Success) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "Successfully logged in");
            if (!transitioningFromAnonymous) {
                INSTANCE.updateSessionIdForNewLoginSession();
                ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.APP_LAUNCH.getLabelName(), null, 2, null), null, 2, null);
                if (this.messageManager == null) {
                    createMessageManager();
                    Unit unit = Unit.INSTANCE;
                }
                MessageManager messageManager = this.messageManager;
                if (messageManager != null) {
                    messageManager.login();
                    messageManager.addUnreadMessageListener(new ApptentiveDefaultClient$handleLoginResult$1$1(this));
                }
            } else {
                MessageManager messageManager2 = this.messageManager;
                if (messageManager2 != null) {
                    messageManager2.resetForAnonymousToLogin();
                }
            }
            ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.SDK_LOGIN.getLabelName(), null, 2, null), null, 2, null);
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
            }
            AndroidSharedPrefDataStore androidSharedPrefDataStore = (AndroidSharedPrefDataStore) obj;
            setPushIntegration(AndroidSharedPrefDataStore.DefaultImpls.getInt$default(androidSharedPrefDataStore, "APPTENTIVE", "pushProvider", 0, 4, null), AndroidSharedPrefDataStore.DefaultImpls.getString$default(androidSharedPrefDataStore, "APPTENTIVE", "pushToken", null, 4, null));
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, LoginResult.Success.INSTANCE);
            PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
            prefetchManager.initPrefetchDirectory();
            prefetchManager.downloadPrefetchableResources(getConversationManager$apptentive_feedback_release().getConversation().getEngagementManifest().getPrefetch());
            return;
        }
        if (result instanceof LoginResult.Error) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "Failed to login");
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Error("Failed to login"));
        } else if (result instanceof LoginResult.Failure) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "Failed to login");
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Failure("Failed to login", ((LoginResult.Failure) result).getResponseCode()));
        } else if (result instanceof LoginResult.Exception) {
            Log.v(LogTags.INSTANCE.getCONVERSATION(), "Failed to login");
            Apptentive.INSTANCE.executeCallbackInMainExecutor$apptentive_feedback_release(callback, new LoginResult.Exception(((LoginResult.Exception) result).getError()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void createMessageManager() throws MissingProviderException {
        DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
        if (dependencyProvider.getLookup().get(MessageRepository.class) == null) {
            final DefaultMessageRepository defaultMessageRepository = new DefaultMessageRepository(new DefaultMessageSerializer(this.encryption, DefaultStateMachine.INSTANCE.getConversationRoster()));
            dependencyProvider.getLookup().put(MessageRepository.class, new Provider<MessageRepository>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient$createMessageManager$$inlined$register$1
                /* JADX WARN: Type inference failed for: r0v1, types: [apptentive.com.android.feedback.message.MessageRepository, java.lang.Object] */
                public MessageRepository get() {
                    return defaultMessageRepository;
                }
            });
            Log.d(LogTags.INSTANCE.getCONVERSATION(), "MessageRepository registered");
        }
        ConversationService conversationService = this.conversationService;
        if (conversationService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationService");
            conversationService = null;
        }
        Executor state = this.executors.getState();
        Provider provider = (Provider) dependencyProvider.getLookup().get(MessageRepository.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + MessageRepository.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.message.MessageRepository");
        }
        MessageManager messageManager = new MessageManager(conversationService, state, (MessageRepository) obj);
        this.messageManager = messageManager;
        dependencyProvider.getLookup().put(MessageManagerFactory.class, new MessageManagerFactoryProvider(messageManager));
        messageManager.addUnreadMessageListener(new ApptentiveDefaultClient$createMessageManager$1$1(this));
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void logout() {
        getConversationManager$apptentive_feedback_release().logoutSession$apptentive_feedback_release(new Function1<Result<? extends Unit>, Unit>() { // from class: apptentive.com.android.feedback.ApptentiveDefaultClient.logout.1
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MissingProviderException {
                invoke((Result<Unit>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(Result<Unit> result) throws MissingProviderException {
                Intrinsics.checkNotNullParameter(result, "it");
                if (result instanceof Result.Success) {
                    String str = null;
                    ApptentiveClient.DefaultImpls.engage$default(ApptentiveDefaultClient.this, Event.Companion.internal$default(Event.INSTANCE, InternalEvent.SDK_LOGOUT.getLabelName(), null, 2, null), null, 2, null);
                    ApptentiveDefaultClient.this.enqueuePayload(new LogoutPayload(str, 1, str));
                    ApptentiveDefaultClient.this.getConversationManager$apptentive_feedback_release().setManifestExpired$apptentive_feedback_release();
                    MessageManager messageManager = ApptentiveDefaultClient.this.getMessageManager();
                    if (messageManager != null) {
                        messageManager.logout();
                    }
                }
            }
        });
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setAuthenticationFailedListener(AuthenticationFailedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.authenticationFailedListener = new WeakReference<>(listener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateToken(String jwtToken, Function1<? super LoginResult, Unit> callback) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        getConversationManager$apptentive_feedback_release().updateToken$apptentive_feedback_release(jwtToken, callback);
        DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
        if (dependencyProvider.getLookup().get(ConversationCredentialProvider.class) != null) {
            PayloadSender payloadSender$apptentive_feedback_release = getPayloadSender$apptentive_feedback_release();
            Provider provider = (Provider) dependencyProvider.getLookup().get(ConversationCredentialProvider.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationCredentialProvider");
            }
            payloadSender$apptentive_feedback_release.updateCredential((ConversationCredentialProvider) obj);
            return;
        }
        Log.w(LogTags.INSTANCE.getPAYLOADS(), "Attempting to update token without conversation credentials.");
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
        return new DefaultConversationService(this.httpClient, this.configuration.getApptentiveKey(), this.configuration.getApptentiveSignature(), 15, Constants.SDK_VERSION, Constants.SERVER_URL);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public EngagementResult engage(Event event, Map<String, ? extends Object> customData) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        try {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            try {
                if (provider == null) {
                    throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
                Object obj = provider.get();
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
                }
                return EngagementContext.engage$default(((EngagementContextFactory) obj).engagementContext(), event, null, null, filterCustomData(customData), null, null, 54, null);
            } catch (IllegalStateException unused) {
            }
        } catch (IllegalStateException unused2) {
        }
        return new EngagementResult.Error("Apptentive SDK is not initialized. Cannot engage event: " + event.getName());
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public boolean canShowInteraction(Event event) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updatePerson(String name, String email, Pair<String, ? extends Object> customData, String deleteKey) throws MissingProviderException {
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
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateMParticleID(String id) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(id, "id");
        Person person = getConversationManager$apptentive_feedback_release().getConversation().getPerson();
        Person personCopy$default = Person.copy$default(person, null, null, null, id, null, 23, null);
        if (Intrinsics.areEqual(person, personCopy$default)) {
            return;
        }
        getConversationManager$apptentive_feedback_release().updatePerson(personCopy$default);
        enqueuePayload(personCopy$default.toPersonPayload$apptentive_feedback_release());
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public String getPersonName() {
        return getConversationManager$apptentive_feedback_release().getConversation().getPerson().getName();
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public String getPersonEmail() {
        return getConversationManager$apptentive_feedback_release().getConversation().getPerson().getEmail();
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public EngagementResult showMessageCenter(Map<String, ? extends Object> customData) {
        MessageManager messageManager;
        Map<String, ? extends Object> mapFilterCustomData = filterCustomData(customData);
        if (mapFilterCustomData != null && (messageManager = this.messageManager) != null) {
            messageManager.setCustomData(mapFilterCustomData);
        }
        return ApptentiveClient.DefaultImpls.engage$default(this, Event.Companion.internal$default(Event.INSTANCE, MessageCenterInteractionKt.EVENT_MESSAGE_CENTER, null, 2, null), null, 2, null);
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public int getUnreadMessageCount() {
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            return messageManager.getUnreadMessageCount();
        }
        return 0;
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

    public final void updateMessageCenterNotification$apptentive_feedback_release() {
        MessageCenterNotification messageCenterNotification = new MessageCenterNotification(canShowMessageCenter(), getUnreadMessageCount(), getPersonName(), getPersonEmail());
        Apptentive apptentive2 = Apptentive.INSTANCE;
        if (Intrinsics.areEqual(messageCenterNotification, apptentive2.getMessageCenterNotificationSubject$apptentive_feedback_release().getValue())) {
            return;
        }
        apptentive2.getMessageCenterNotificationSubject$apptentive_feedback_release().setValue(messageCenterNotification);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenTextMessage(String message) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(message, "message");
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            MessageManager.sendMessage$default(messageManager, message, null, Boolean.TRUE, 2, null);
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileUri(String uri) throws Throwable {
        Intrinsics.checkNotNullParameter(uri, "uri");
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            messageManager.sendAttachment(uri, Boolean.TRUE);
        }
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void sendHiddenAttachmentFileBytes(byte[] bytes, String mimeType) throws Throwable {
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
                    Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Exception when sending attachment. Closing input stream.", e);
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
    public void sendHiddenAttachmentFileStream(InputStream inputStream, String mimeType) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        MessageManager messageManager = this.messageManager;
        if (messageManager != null) {
            messageManager.sendHiddenAttachmentFromInputStream(inputStream, mimeType);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setPushIntegration(int pushProvider, String token) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(token, "token");
        LogTags logTags = LogTags.INSTANCE;
        Log.d(logTags.getPUSH_NOTIFICATION(), "Setting push provider with token " + token);
        Device device = getConversationManager$apptentive_feedback_release().getConversation().getDevice();
        IntegrationConfig integrationConfig = device.getIntegrationConfig();
        IntegrationConfigItem integrationConfigItem = new IntegrationConfigItem(MapsKt.mapOf(TuplesKt.to("token", token)));
        if (pushProvider == 0) {
            integrationConfig.setApptentive(integrationConfigItem);
        } else if (pushProvider == 1) {
            integrationConfig.setParse(integrationConfigItem);
        } else if (pushProvider == 2) {
            integrationConfig.setUrbanAirship(integrationConfigItem);
        } else if (pushProvider == 3) {
            integrationConfig.setAmazonAwsSns(integrationConfigItem);
        } else {
            Log.e(logTags.getCONVERSATION(), "Invalid pushProvider: " + pushProvider);
        }
        getConversationManager$apptentive_feedback_release().updateDevice(device);
        enqueuePayload(device.toDevicePayload$apptentive_feedback_release());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void updateDevice(Pair<String, ? extends Object> customData, String deleteKey) throws MissingProviderException {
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

    private final Map<Class<Interaction>, InteractionLauncher<Interaction>> getInteractionLaunchersLookup() {
        return (Map) this.interactionLaunchersLookup.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InteractionDataConverter getInteractionConverter() {
        return (InteractionDataConverter) this.interactionConverter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InteractionEngagement createInteractionEngagement() {
        return new DefaultInteractionEngagement(getInteractionLaunchersLookup());
    }

    private final Map<String, InteractionModule<Interaction>> loadInteractionModules() {
        return InteractionModuleComponent.INSTANCE.m39default().getModules();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void recordEvent(Event event, String interactionId, Map<String, ? extends Object> data, Map<String, ? extends Object> customData, List<ExtendedData> extendedData) throws MissingProviderException {
        getConversationManager$apptentive_feedback_release().recordEvent(event);
        enqueuePayload(new EventPayload(null, event.getFullName(), interactionId, data, customData, extendedData, 1, null));
    }

    @Override // apptentive.com.android.feedback.ApptentiveClient
    public void setLocalManifest(String json) throws JsonException {
        Intrinsics.checkNotNullParameter(json, "json");
        getConversationManager$apptentive_feedback_release().setTestManifestFromLocal(json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInteraction(Interaction interaction) {
        getConversationManager$apptentive_feedback_release().recordInteraction(interaction.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordInteractionResponses(Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses) {
        getConversationManager$apptentive_feedback_release().recordInteractionResponses(interactionResponses);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordCurrentAnswer(Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses, boolean reset) {
        getConversationManager$apptentive_feedback_release().recordCurrentResponse(interactionResponses, reset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPayloadSendFinish(Result<PayloadData> result) {
        int i;
        AuthenticationFailedListener authenticationFailedListener;
        MessageManager messageManager;
        if (result instanceof Result.Success) {
            PayloadData payloadData = (PayloadData) ((Result.Success) result).getData();
            if (payloadData.getType() == PayloadType.Message && (messageManager = this.messageManager) != null) {
                messageManager.updateMessageStatus(true, payloadData);
            }
            Log.d(LogTags.INSTANCE.getPAYLOADS(), "Payload of type '" + payloadData.getType() + "' successfully sent");
            return;
        }
        if (result instanceof Result.Error) {
            Result.Error error = (Result.Error) result;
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
            Log.e(LogTags.INSTANCE.getPAYLOADS(), "Payload failed to send: " + error.getError().getCause());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    private final Encryption setInitialEncryptionFromPastSession() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        Encryption encryption$default = EncryptionFactory.Companion.getEncryption$default(EncryptionFactory.Companion, this.configuration.getShouldEncryptStorage(), getOldEncryptionSetting(), (EncryptionKey) null, 4, (Object) null);
        ((AndroidSharedPrefDataStore) obj).putBoolean("com.apptentive.sdk.coreinfo", "should_encrypt", encryption$default instanceof AESEncryption23);
        Log.d(LogTags.INSTANCE.getCRYPTOGRAPHY(), "Initial encryption setting is " + encryption$default.getClass().getSimpleName());
        return encryption$default;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    private final void finalizeEncryption() throws MissingProviderException {
        ConversationMetaData activeConversation = DefaultStateMachine.INSTANCE.getConversationRoster().getActiveConversation();
        ConversationState state = activeConversation != null ? activeConversation.getState() : null;
        if (state instanceof ConversationState.LoggedIn) {
            ConversationState.LoggedIn loggedIn = (ConversationState.LoggedIn) state;
            this.encryption = new AESEncryption23(EncryptionUtilsKt.toEncryptionKey(new AESEncryption23(KeyResolverFactory.Companion.getKeyResolver().resolveMultiUserWrapperKey(loggedIn.getSubject())).decrypt(loggedIn.getEncryptionWrapperBytes())));
        } else if ((this.configuration.getShouldEncryptStorage() && (this.encryption instanceof EncryptionNoOp)) || (!this.configuration.getShouldEncryptStorage() && (this.encryption instanceof AESEncryption23))) {
            onFinalEncryptionSettingsChanged();
        }
        Log.d(LogTags.INSTANCE.getCRYPTOGRAPHY(), "Final encryption setting is " + this.encryption.getClass().getSimpleName());
        getConversationManager$apptentive_feedback_release().onEncryptionSetupComplete();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    private final void onFinalEncryptionSettingsChanged() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        ((AndroidSharedPrefDataStore) obj).putBoolean("com.apptentive.sdk.coreinfo", "should_encrypt", this.configuration.getShouldEncryptStorage());
        this.encryption = EncryptionFactory.Companion.getEncryption$default(EncryptionFactory.Companion, this.configuration.getShouldEncryptStorage(), getOldEncryptionSetting(), (EncryptionKey) null, 4, (Object) null);
        getConversationManager$apptentive_feedback_release().updateEncryption(this.encryption);
        FileStorageUtil.INSTANCE.deleteMessageFile();
        this.clearPayloadCache = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final EncryptionStatus getOldEncryptionSetting() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
        }
        AndroidSharedPrefDataStore androidSharedPrefDataStore = (AndroidSharedPrefDataStore) obj;
        if (!FileUtil.INSTANCE.containsFiles(FileStorageUtil.CONVERSATION_DIR) || androidSharedPrefDataStore.containsKey("com.apptentive.sdk.coreinfo", "should_encrypt")) {
            return androidSharedPrefDataStore.containsKey("com.apptentive.sdk.coreinfo", "should_encrypt") ? EncryptionStatusKt.getEncryptionStatus(AndroidSharedPrefDataStore.DefaultImpls.getBoolean$default(androidSharedPrefDataStore, "com.apptentive.sdk.coreinfo", "should_encrypt", false, 4, null)) : NoEncryptionStatus.INSTANCE;
        }
        return NotEncrypted.INSTANCE;
    }

    public final String getConversationId$apptentive_feedback_release() {
        return getConversationManager$apptentive_feedback_release().getConversation().getConversationId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void enqueuePayload(Payload payload) throws MissingProviderException {
        DependencyProvider dependencyProvider = DependencyProvider.INSTANCE;
        if (dependencyProvider.getLookup().get(ConversationCredentialProvider.class) != null) {
            PayloadSender payloadSender$apptentive_feedback_release = getPayloadSender$apptentive_feedback_release();
            Provider provider = (Provider) dependencyProvider.getLookup().get(ConversationCredentialProvider.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationCredentialProvider");
            }
            payloadSender$apptentive_feedback_release.enqueuePayload(payload, (ConversationCredentialProvider) obj);
            return;
        }
        Log.w(LogTags.INSTANCE.getPAYLOADS(), "Attempting to enqueue payload without conversation credential.");
    }

    /* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/feedback/ApptentiveDefaultClient$Companion;", "", "()V", "MAX_AUTH_FAILURE_COUNT", "", "authFailureCounter", AssuranceConstants.SocketURLKeys.SESSION_ID, "", "getSessionId", "updateSessionIdForNewLoginSession", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getSessionId() {
            return ApptentiveDefaultClient.sessionId;
        }

        public final void updateSessionIdForNewLoginSession() {
            LogTags logTags = LogTags.INSTANCE;
            Log.d(logTags.getCONVERSATION(), "Old session ID: " + ApptentiveDefaultClient.sessionId);
            ApptentiveDefaultClient.sessionId = UUIDUtils.generateUUID();
            Log.d(logTags.getCONVERSATION(), "New session ID generated: " + ApptentiveDefaultClient.sessionId);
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
        Log.w(LogTags.INSTANCE.getEVENT(), "Not setting custom data. No supported types found.");
        return null;
    }
}
