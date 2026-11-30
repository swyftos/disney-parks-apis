package qi0;

import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversation.CoreConversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayloadExtKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.remote.internal.dto.request.CreateConversationRequest;
import com.salesforce.android.smi.remote.internal.dto.request.FileEntryRequest;
import com.salesforce.android.smi.remote.internal.dto.request.QueryConversationEntriesRequest;
import com.salesforce.android.smi.remote.internal.dto.request.QueryConversationsRequest;
import com.salesforce.android.smi.remote.internal.dto.request.RegisterDeviceRequest;
import com.salesforce.android.smi.remote.internal.dto.request.TypingStartedIndicatorRequest;
import com.salesforce.android.smi.remote.internal.dto.request.acknowledgement.AcknowledgementEntry;
import com.salesforce.android.smi.remote.internal.dto.request.acknowledgement.DeliveryAcknowledgeEntriesRequest;
import com.salesforce.android.smi.remote.internal.dto.request.acknowledgement.ReadAcknowledgeEntriesRequest;
import com.salesforce.android.smi.remote.internal.dto.response.ConversationEntriesQueryResponse;
import com.salesforce.android.smi.remote.internal.dto.response.ConversationEntrySerializedPayloadResponse;
import com.salesforce.android.smi.remote.internal.dto.response.ConversationsQueryResponse;
import com.salesforce.android.smi.remote.internal.dto.response.InternalCoreConversation;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.HttpException;
import retrofit2.Response;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 T2\u00020\u0001:\u0002\u008d\u0001BW\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b \u0010!J$\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b#\u0010$J\u001b\u0010(\u001a\u00060&j\u0002`'2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J=\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.\"\u0004\b\u0000\u0010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00028\u00000,H\u0002¢\u0006\u0004\b/\u00100J\u001e\u00102\u001a\b\u0012\u0004\u0012\u0002010.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b2\u0010$J>\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000208070.2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u00104\u001a\u0002032\n\b\u0002\u00106\u001a\u0004\u0018\u000105H\u0086@¢\u0006\u0004\b9\u0010:JD\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c070.2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u00104\u001a\u0002032\n\b\u0002\u0010;\u001a\u0004\u0018\u0001052\b\b\u0002\u0010=\u001a\u00020<H\u0086@¢\u0006\u0004\b>\u0010?J(\u0010B\u001a\b\u0012\u0004\u0012\u0002080.2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010A\u001a\u00020@H\u0086@¢\u0006\u0004\bB\u0010CJ\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001c0.2\u0006\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0004\bD\u0010EJ\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020G0.2\u0006\u0010F\u001a\u00020\u0004H\u0086@¢\u0006\u0004\bH\u0010IJ\u001e\u0010J\u001a\b\u0012\u0004\u0012\u00020G0.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\bJ\u0010$J&\u0010L\u001a\b\u0012\u0004\u0012\u0002010.2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u0004H\u0086@¢\u0006\u0004\bL\u0010MJ&\u0010N\u001a\b\u0012\u0004\u0012\u0002010.2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u0004H\u0086@¢\u0006\u0004\bN\u0010MJ\u001e\u0010O\u001a\b\u0012\u0004\u0012\u0002010.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\bO\u0010$J\r\u0010P\u001a\u000201¢\u0006\u0004\bP\u0010QJ\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020&0.H\u0086@¢\u0006\u0004\bR\u0010SJ\u0016\u0010T\u001a\b\u0012\u0004\u0012\u0002010.H\u0086@¢\u0006\u0004\bT\u0010SJ\u0016\u0010U\u001a\b\u0012\u0004\u0012\u0002010.H\u0086@¢\u0006\u0004\bU\u0010SR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001c\u0010e\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020{0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R?\u0010\u0083\u0001\u001a*\u0012\u000e\u0012\f b*\u0005\u0018\u00010\u0080\u00010\u0080\u0001 b*\u0014\u0012\u000e\u0012\f b*\u0005\u0018\u00010\u0080\u00010\u0080\u0001\u0018\u00010\u007f0\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R$\u0010\u0087\u0001\u001a\u000f\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010\u0089\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u0002010\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010\u0086\u0001R%\u0010\u008c\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008a\u0001\u0012\u0004\u0012\u0002010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0086\u0001¨\u0006\u008e\u0001"}, d2 = {"Lqi0/e;", "Lni0/a;", "Ljava/net/URL;", "baseUrl", "", "channelAddressId", "developerName", "Lgh0/e;", "deviceRegistrationStore", "Lgh0/d;", "conversationStore", "Loi0/c;", "authorizationService", "", "remoteLocaleMap", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Lgh0/e;Lgh0/d;Loi0/c;Ljava/util/Map;Lkotlinx/coroutines/l0;)V", "Ljava/util/UUID;", "conversationId", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;", "entryResponse", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "H", "(Ljava/util/UUID;Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntrySerializedPayloadResponse;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;", "fileAsset", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "N", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "G", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/DeviceRegistration;", "J", "(Ljava/lang/String;)Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "T", "response", "Lkotlin/Function1;", "success", "Lcom/salesforce/android/smi/common/api/Result;", "I", "(Lretrofit2/Response;Lkotlin/jvm/functions/Function1;)Lcom/salesforce/android/smi/common/api/Result;", "", "z", "", "limit", "", "olderThanTimestamp", "", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "F", "(Ljava/util/UUID;ILjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timestamp", "Lii0/a;", "comparison", "E", "(Ljava/util/UUID;ILjava/lang/Long;Lii0/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "mode", "v", "(Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ItineraryHybridActivity.URL_PARAM, "Ljava/io/InputStream;", "A", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "conversationEntryId", "M", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "R", "L", "()V", "K", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "y", "g", "Ljava/lang/String;", "h", "i", "Lgh0/e;", "j", "Lgh0/d;", "k", "Ljava/util/Map;", "l", "Lkotlinx/coroutines/l0;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "m", "Ljava/util/logging/Logger;", "logger", "Lri0/d;", "n", "Lri0/d;", "retryInterceptor", "Lri0/c;", "o", "Lri0/c;", "deviceRegistrationInterceptor", "Lri0/a;", "p", "Lri0/a;", "createConversationInterceptor", "Lokhttp3/OkHttpClient;", "q", "Lokhttp3/OkHttpClient;", "httpClient", "Lqi0/a;", "r", "Lqi0/a;", "api", "", "Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/AcknowledgementEntry;", "s", "Ljava/util/List;", "deliveryAckList", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "t", "Lcom/squareup/moshi/h;", "networkConversationEntryPayloadAdapter", "Lzg0/j;", "u", "Lzg0/j;", "sendDeliveryAckThrottled", "Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/ReadAcknowledgeEntriesRequest;", "sendReadAckThrottled", "Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest;", "w", "sendTypingEventThrottled", "a", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,495:1\n1#2:496\n1193#3,2:497\n1267#3,4:499\n*S KotlinDebug\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService\n*L\n305#1:497,2\n305#1:499,4\n*E\n"})
public final class e extends ni0.a {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String y = e.class.getName();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final String channelAddressId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final String developerName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final gh0.e deviceRegistrationStore;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final gh0.d conversationStore;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> remoteLocaleMap;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final ri0.d retryInterceptor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final ri0.c deviceRegistrationInterceptor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final ri0.a createConversationInterceptor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final OkHttpClient httpClient;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final a api;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final List<AcknowledgementEntry> deliveryAckList;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final com.squareup.moshi.h<EntryPayload> networkConversationEntryPayloadAdapter;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final ym0.j<Unit, Unit> sendDeliveryAckThrottled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private final ym0.j<ReadAcknowledgeEntriesRequest, Unit> sendReadAckThrottled;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    private final ym0.j<TypingStartedIndicatorRequest, Unit> sendTypingEventThrottled;

    /* JADX INFO: renamed from: qi0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\n \u0016*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lqi0/e$a;", "", "<init>", "()V", "Ljava/net/URL;", "baseUrl", "", "channelAddressId", "developerName", "Lgh0/e;", "deviceRegistrationStore", "Lgh0/d;", "conversationStore", "Loi0/c;", "authorizationService", "", "remoteLocaleMap", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lqi0/e;", "a", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Lgh0/e;Lgh0/d;Loi0/c;Ljava/util/Map;Lkotlinx/coroutines/l0;)Lqi0/e;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "CONTENT_TYPE_JSON", "FILE_DATA", "", "THROTTLE_DELAY_ACK", "J", "THROTTLE_DELAY_TYPING", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ e b(Companion companion, URL url, String str, String str2, gh0.e eVar, gh0.d dVar, oi0.c cVar, Map map, l0 l0Var, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.a(url, str, str2, eVar, dVar, cVar, map, (i & 128) != 0 ? g1.b() : l0Var);
        }

        @NotNull
        public final e a(@NotNull URL baseUrl, @Nullable String channelAddressId, @NotNull String developerName, @NotNull gh0.e deviceRegistrationStore, @NotNull gh0.d conversationStore, @NotNull oi0.c authorizationService, @NotNull Map<String, String> remoteLocaleMap, @NotNull l0 ioDispatcher) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(deviceRegistrationStore, "deviceRegistrationStore");
            Intrinsics.checkNotNullParameter(conversationStore, "conversationStore");
            Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
            Intrinsics.checkNotNullParameter(remoteLocaleMap, "remoteLocaleMap");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            return new e(baseUrl, channelAddressId, developerName, deviceRegistrationStore, conversationStore, authorizationService, remoteLocaleMap, ioDispatcher, null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$createConversation$2", f = "RestService.kt", i = {2, 3}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_NEW_GROUP_ADDED, 215, 224, 228}, m = "invokeSuspend", n = {"result", "e"}, s = {"L$0", "L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends CoreConversation>>, Object> {
        Object o;
        Object p;
        int q;
        final /* synthetic */ UUID r;
        final /* synthetic */ e s;
        final /* synthetic */ Modality t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(UUID uuid, e eVar, Modality modality, Continuation<? super b> continuation) {
            super(2, continuation);
            this.r = uuid;
            this.s = eVar;
            this.t = modality;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.r, this.s, this.t, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00da  */
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            Exception exc2;
            UUID uuid;
            String str;
            Object objG;
            Object objH;
            CoreConversation coreConversation$remote_release;
            gh0.d dVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.q;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    uuid = this.r;
                    str = this.s.channelAddressId;
                    e eVar = this.s;
                    UUID uuid2 = this.r;
                    this.o = uuid;
                    this.p = str;
                    this.q = 1;
                    objG = eVar.G(uuid2, this);
                    if (objG == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    str = (String) this.p;
                    uuid = (UUID) this.o;
                    ResultKt.throwOnFailure(obj);
                    objG = obj;
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    objH = obj;
                    InternalCoreConversation internalCoreConversation = (InternalCoreConversation) objH;
                    Set mutableSet = CollectionsKt.toMutableSet(internalCoreConversation.getActiveModalities());
                    mutableSet.add(Modality.Messaging);
                    coreConversation$remote_release = InternalCoreConversation.copy$default(internalCoreConversation, null, null, null, null, CollectionsKt.toList(mutableSet), 15, null).toCoreConversation$remote_release(this.s.developerName, CollectionsKt.listOf(this.t));
                    dVar = this.s.conversationStore;
                    this.o = coreConversation$remote_release;
                    this.q = 3;
                    if (dVar.i(coreConversation$remote_release, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        exc2 = (Exception) this.o;
                        ResultKt.throwOnFailure(obj);
                        exc = exc2;
                        return new Result.Error(exc);
                    }
                    coreConversation$remote_release = (CoreConversation) this.o;
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(coreConversation$remote_release);
                CreateConversationRequest createConversationRequest = new CreateConversationRequest(uuid, str, (Map) objG, ti0.b.e(ti0.b.a, this.s.remoteLocaleMap, null, 1, null), CollectionsKt.listOf(this.t));
                a aVar = this.s.api;
                this.o = null;
                this.p = null;
                this.q = 2;
                objH = aVar.h(createConversationRequest, this);
                if (objH != coroutine_suspended) {
                    InternalCoreConversation internalCoreConversation2 = (InternalCoreConversation) objH;
                    Set mutableSet2 = CollectionsKt.toMutableSet(internalCoreConversation2.getActiveModalities());
                    mutableSet2.add(Modality.Messaging);
                    coreConversation$remote_release = InternalCoreConversation.copy$default(internalCoreConversation2, null, null, null, null, CollectionsKt.toList(mutableSet2), 15, null).toCoreConversation$remote_release(this.s.developerName, CollectionsKt.listOf(this.t));
                    dVar = this.s.conversationStore;
                    this.o = coreConversation$remote_release;
                    this.q = 3;
                    if (dVar.i(coreConversation$remote_release, this) == coroutine_suspended) {
                    }
                    return new Result.Success(coreConversation$remote_release);
                }
            } catch (Exception e) {
                exc = e;
                HttpException httpException = exc instanceof HttpException ? (HttpException) exc : null;
                Integer numBoxInt = httpException != null ? Boxing.boxInt(httpException.code()) : null;
                if (numBoxInt != null && numBoxInt.intValue() == 409) {
                    gh0.d dVar2 = this.s.conversationStore;
                    UUID uuid3 = this.r;
                    this.o = exc;
                    this.p = null;
                    this.q = 4;
                    if (gh0.d.a.d(dVar2, uuid3, 0L, null, this, 6, null) != coroutine_suspended) {
                        exc2 = exc;
                    }
                    return coroutine_suspended;
                }
                Unit unit = Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<CoreConversation>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$deregisterDevice$2", f = "RestService.kt", i = {}, l = {375, 376, 377}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        Object o;
        int p;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new c(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
        
            if (r6 == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            e eVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    gh0.e eVar2 = e.this.deviceRegistrationStore;
                    String str = e.this.developerName;
                    this.p = 1;
                    obj = eVar2.b(str, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    eVar = (e) this.o;
                    ResultKt.throwOnFailure(obj);
                    this.o = null;
                    this.p = 3;
                    obj = eVar.y(this);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result result = (Result) obj;
                return result == null ? Result.Empty.INSTANCE : result;
                if (((String) obj) != null) {
                    eVar = e.this;
                    gh0.e eVar3 = eVar.deviceRegistrationStore;
                    this.o = eVar;
                    this.p = 2;
                    if (eVar3.a(this) != coroutine_suspended) {
                        this.o = null;
                        this.p = 3;
                        obj = eVar.y(this);
                    }
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                e.this.logger.log(Level.WARNING, e.getMessage());
                return new Result.Error(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService", f = "RestService.kt", i = {}, l = {386}, m = "deviceRegistrationResult", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return e.this.y(this);
        }
    }

    /* JADX INFO: renamed from: qi0.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$endSession$2", f = "RestService.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0068e extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
        int o;
        final /* synthetic */ UUID q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0068e(UUID uuid, Continuation<? super C0068e> continuation) {
            super(2, continuation);
            this.q = uuid;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0068e(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = e.this.api;
                    UUID uuid = this.q;
                    String str = e.this.developerName;
                    this.o = 1;
                    if (aVar.a(uuid, str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(Unit.INSTANCE);
            } catch (Exception e) {
                return new Result.Error(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService", f = "RestService.kt", i = {}, l = {310}, m = "fetchAttachment", n = {}, s = {}, v = 1)
    static final class f extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return e.this.A(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService", f = "RestService.kt", i = {}, l = {318}, m = "fetchTranscript", n = {}, s = {}, v = 1)
    static final class g extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return e.this.C(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$getConversationEntries$2", f = "RestService.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nRestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService$getConversationEntries$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n774#2:496\n865#2,2:497\n1617#2,9:499\n1869#2:508\n1870#2:510\n1626#2:511\n1#3:509\n*S KotlinDebug\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService$getConversationEntries$2\n*L\n164#1:496\n164#1:497,2\n165#1:499,9\n165#1:508\n165#1:510\n165#1:511\n165#1:509\n*E\n"})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends ConversationEntry>>>, Object> {
        int o;
        final /* synthetic */ UUID q;
        final /* synthetic */ int r;
        final /* synthetic */ Long s;
        final /* synthetic */ ii0.a t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(UUID uuid, int i, Long l, ii0.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.q = uuid;
            this.r = i;
            this.s = l;
            this.t = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(ConversationEntrySerializedPayloadResponse conversationEntrySerializedPayloadResponse) {
            return conversationEntrySerializedPayloadResponse.getEntryType().name();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new h(this.q, this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Logger logger = e.this.logger;
                    Level level = Level.INFO;
                    logger.log(level, "Fetching conversationEntries: " + this.q + ", " + this.r + ", " + this.s + ", " + this.t);
                    QueryConversationEntriesRequest queryConversationEntriesRequest = new QueryConversationEntriesRequest(this.r, null, this.s, this.t, 2, null);
                    e.this.logger.log(level, queryConversationEntriesRequest.toString());
                    a aVar = e.this.api;
                    UUID uuid = this.q;
                    this.o = 1;
                    obj = aVar.b(queryConversationEntriesRequest, uuid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ConversationEntriesQueryResponse conversationEntriesQueryResponse = (ConversationEntriesQueryResponse) obj;
                e.this.logger.log(Level.INFO, "Response conversationEntries: " + CollectionsKt.joinToString$default(conversationEntriesQueryResponse.getConversationEntries(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: qi0.f
                    public final Object invoke(Object obj2) {
                        return e.h.c((ConversationEntrySerializedPayloadResponse) obj2);
                    }
                }, 31, (Object) null));
                List<ConversationEntrySerializedPayloadResponse> conversationEntries = conversationEntriesQueryResponse.getConversationEntries();
                ArrayList<ConversationEntrySerializedPayloadResponse> arrayList = new ArrayList();
                for (Object obj2 : conversationEntries) {
                    if (((ConversationEntrySerializedPayloadResponse) obj2).getEntryType() != ConversationEntryType.UnknownEntry) {
                        arrayList.add(obj2);
                    }
                }
                e eVar = e.this;
                UUID uuid2 = this.q;
                ArrayList arrayList2 = new ArrayList();
                for (ConversationEntrySerializedPayloadResponse conversationEntrySerializedPayloadResponse : arrayList) {
                    eVar.logger.log(Level.INFO, "Deserializing entry: " + conversationEntrySerializedPayloadResponse.getEntryType());
                    CoreConversationEntry coreConversationEntryH = eVar.H(uuid2, conversationEntrySerializedPayloadResponse);
                    if (coreConversationEntryH != null) {
                        arrayList2.add(coreConversationEntryH);
                    }
                }
                e.this.logger.log(Level.WARNING, "Returning result of size: " + arrayList2.size());
                return arrayList2.isEmpty() ? Result.Empty.INSTANCE : new Result.Success(arrayList2);
            } catch (Exception e) {
                e.this.logger.log(Level.WARNING, "Response conversationEntries: " + e.getMessage());
                return new Result.Error(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<? extends ConversationEntry>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "Lcom/salesforce/android/smi/network/data/domain/conversation/CoreConversation;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$getConversations$3", f = "RestService.kt", i = {0}, l = {121}, m = "invokeSuspend", n = {"conversationQuery"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nRestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService$getConversations$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,495:1\n1#2:496\n1563#3:497\n1634#3,3:498\n*S KotlinDebug\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService$getConversations$3\n*L\n133#1:497\n133#1:498,3\n*E\n"})
    static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends CoreConversation>>>, Object> {
        Object o;
        int p;
        final /* synthetic */ UUID q;
        final /* synthetic */ int r;
        final /* synthetic */ e s;
        final /* synthetic */ Long t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(UUID uuid, int i, e eVar, Long l, Continuation<? super i> continuation) {
            super(2, continuation);
            this.q = uuid;
            this.r = i;
            this.s = eVar;
            this.t = l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(InternalCoreConversation internalCoreConversation) {
            String string = internalCoreConversation.getIdentifier().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.q, this.r, this.s, this.t, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objJ;
            QueryConversationsRequest queryConversationsRequest;
            List<InternalCoreConversation> conversations;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.q != null ? 1 : this.r;
                    this.s.logger.log(Level.INFO, "Fetching conversations: " + this.q + ", " + this.r + ", " + this.t);
                    QueryConversationsRequest queryConversationsRequest2 = new QueryConversationsRequest(i2, this.q, this.t);
                    a aVar = this.s.api;
                    this.o = queryConversationsRequest2;
                    this.p = 1;
                    objJ = aVar.j(queryConversationsRequest2, this);
                    if (objJ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    queryConversationsRequest = queryConversationsRequest2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    queryConversationsRequest = (QueryConversationsRequest) this.o;
                    ResultKt.throwOnFailure(obj);
                    objJ = obj;
                }
                ConversationsQueryResponse conversationsQueryResponse = (ConversationsQueryResponse) objJ;
                this.s.logger.log(Level.INFO, "Response conversations: " + CollectionsKt.joinToString$default(conversationsQueryResponse.getConversations(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: qi0.g
                    public final Object invoke(Object obj2) {
                        return e.i.c((InternalCoreConversation) obj2);
                    }
                }, 31, (Object) null));
                if (queryConversationsRequest.getLimit() == 1) {
                    InternalCoreConversation internalCoreConversation = (InternalCoreConversation) CollectionsKt.firstOrNull(conversationsQueryResponse.getConversations());
                    if (internalCoreConversation == null || (conversations = CollectionsKt.listOf(internalCoreConversation)) == null) {
                        conversations = CollectionsKt.emptyList();
                    }
                } else {
                    conversations = conversationsQueryResponse.getConversations();
                }
                boolean zIsEmpty = conversations.isEmpty();
                if (zIsEmpty) {
                    return Result.Empty.INSTANCE;
                }
                if (zIsEmpty) {
                    throw new NoWhenBranchMatchedException();
                }
                List<InternalCoreConversation> list = conversations;
                e eVar = this.s;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(InternalCoreConversation.toCoreConversation$remote_release$default((InternalCoreConversation) it.next(), eVar.developerName, null, 2, null));
                }
                return new Result.Success(arrayList);
            } catch (Exception e) {
                this.s.logger.log(Level.WARNING, "Response conversations: " + e.getMessage());
                return new Result.Error(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<CoreConversation>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService", f = "RestService.kt", i = {}, l = {304}, m = "getRoutingAttributes", n = {}, s = {}, v = 1)
    static final class j extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return e.this.G(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RegisterDeviceRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/DeviceRegistration;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$registerDevice$2", f = "RestService.kt", i = {1, 2, 3, 4}, l = {356, 359, 360, 362, 363}, m = "invokeSuspend", n = {"deviceRegistrationRequest", "deviceRegistrationRequest", "deviceRegistrationRequest", "deviceRegistrationRequest"}, s = {"L$1", "L$1", "L$1", "L$0"}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends RegisterDeviceRequest>>, Object> {
        Object o;
        Object p;
        int q;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new k(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:34:0x007c  */
        /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            e eVar;
            RegisterDeviceRequest registerDeviceRequest;
            gh0.e eVar2;
            e eVar3;
            gh0.e eVar4;
            RegisterDeviceRequest registerDeviceRequest2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.q;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    gh0.e eVar5 = e.this.deviceRegistrationStore;
                    this.q = 1;
                    obj = eVar5.f(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2 || i == 3) {
                        registerDeviceRequest = (RegisterDeviceRequest) this.p;
                        eVar = (e) this.o;
                        ResultKt.throwOnFailure(obj);
                        eVar2 = eVar.deviceRegistrationStore;
                        this.o = eVar;
                        this.p = registerDeviceRequest;
                        this.q = 4;
                        if (eVar2.d(this) != coroutine_suspended) {
                            eVar3 = eVar;
                            eVar4 = eVar3.deviceRegistrationStore;
                            this.o = registerDeviceRequest;
                            this.p = null;
                            this.q = 5;
                            if (eVar4.e(this) != coroutine_suspended) {
                                registerDeviceRequest2 = registerDeviceRequest;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 4) {
                        registerDeviceRequest = (RegisterDeviceRequest) this.p;
                        eVar3 = (e) this.o;
                        ResultKt.throwOnFailure(obj);
                        eVar4 = eVar3.deviceRegistrationStore;
                        this.o = registerDeviceRequest;
                        this.p = null;
                        this.q = 5;
                        if (eVar4.e(this) != coroutine_suspended) {
                            registerDeviceRequest2 = registerDeviceRequest;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    registerDeviceRequest2 = (RegisterDeviceRequest) this.o;
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(registerDeviceRequest2);
                String str = (String) obj;
                if (str == null) {
                    return Result.Empty.INSTANCE;
                }
                e eVar6 = e.this;
                RegisterDeviceRequest registerDeviceRequestJ = eVar6.J(str);
                if (registerDeviceRequestJ instanceof RegisterDeviceRequest.RegisterPushNotificationsRequest) {
                    this.o = eVar6;
                    this.p = registerDeviceRequestJ;
                    this.q = 2;
                    if (eVar6.api.c((RegisterDeviceRequest.RegisterPushNotificationsRequest) registerDeviceRequestJ, this) != coroutine_suspended) {
                        eVar = eVar6;
                        registerDeviceRequest = registerDeviceRequestJ;
                        eVar2 = eVar.deviceRegistrationStore;
                        this.o = eVar;
                        this.p = registerDeviceRequest;
                        this.q = 4;
                        if (eVar2.d(this) != coroutine_suspended) {
                            eVar3 = eVar;
                            eVar4 = eVar3.deviceRegistrationStore;
                            this.o = registerDeviceRequest;
                            this.p = null;
                            this.q = 5;
                            if (eVar4.e(this) != coroutine_suspended) {
                                registerDeviceRequest2 = registerDeviceRequest;
                                return new Result.Success(registerDeviceRequest2);
                            }
                        }
                    }
                } else {
                    if (!(registerDeviceRequestJ instanceof RegisterDeviceRequest.RegisterCapabilitiesRequest)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.o = eVar6;
                    this.p = registerDeviceRequestJ;
                    this.q = 3;
                    if (eVar6.api.f((RegisterDeviceRequest.RegisterCapabilitiesRequest) registerDeviceRequestJ, this) != coroutine_suspended) {
                        eVar = eVar6;
                        registerDeviceRequest = registerDeviceRequestJ;
                        eVar2 = eVar.deviceRegistrationStore;
                        this.o = eVar;
                        this.p = registerDeviceRequest;
                        this.q = 4;
                        if (eVar2.d(this) != coroutine_suspended) {
                            eVar3 = eVar;
                            eVar4 = eVar3.deviceRegistrationStore;
                            this.o = registerDeviceRequest;
                            this.p = null;
                            this.q = 5;
                            if (eVar4.e(this) != coroutine_suspended) {
                                registerDeviceRequest2 = registerDeviceRequest;
                                return new Result.Success(registerDeviceRequest2);
                            }
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Exception e) {
                e.this.logger.log(Level.WARNING, e.getMessage());
                return new Result.Error(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends RegisterDeviceRequest>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$sendDeliveryAckThrottled$1", f = "RestService.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<Unit, Continuation<? super Result<? extends Unit>>, Object> {
        int o;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$sendDeliveryAckThrottled$1$1", f = "RestService.kt", i = {}, l = {423}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nRestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService$sendDeliveryAckThrottled$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n1491#2:496\n1516#2,3:497\n1519#2,3:507\n382#3,7:500\n640#4:510\n1#5:511\n*S KotlinDebug\n*F\n+ 1 RestService.kt\ncom/salesforce/android/smi/remote/internal/api/rest/RestService$sendDeliveryAckThrottled$1$1\n*L\n420#1:496\n420#1:497,3\n420#1:507,3\n420#1:500,7\n420#1:510\n420#1:511\n*E\n"})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
            Object o;
            Object p;
            Object q;
            int r;
            final /* synthetic */ e s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.s = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.s, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Map map;
                Iterator it;
                e eVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.r;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        List list = CollectionsKt.toList(this.s.deliveryAckList);
                        this.s.deliveryAckList.clear();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj2 : list) {
                            UUID conversationId = ((AcknowledgementEntry) obj2).getConversationId();
                            Object arrayList = linkedHashMap.get(conversationId);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(conversationId, arrayList);
                            }
                            ((List) arrayList).add(obj2);
                        }
                        e eVar2 = this.s;
                        map = linkedHashMap;
                        it = linkedHashMap.entrySet().iterator();
                        eVar = eVar2;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = (Iterator) this.q;
                        map = (Map) this.p;
                        eVar = (e) this.o;
                        ResultKt.throwOnFailure(obj);
                    }
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        UUID uuid = (UUID) entry.getKey();
                        if (uuid != null) {
                            DeliveryAcknowledgeEntriesRequest deliveryAcknowledgeEntriesRequest = new DeliveryAcknowledgeEntriesRequest((List) entry.getValue(), uuid);
                            qi0.a aVar = eVar.api;
                            this.o = eVar;
                            this.p = map;
                            this.q = it;
                            this.r = 1;
                            if (aVar.l(deliveryAcknowledgeEntriesRequest, uuid, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return new Result.Success(Unit.INSTANCE);
                } catch (Exception e) {
                    this.s.logger.log(Level.WARNING, e.getMessage());
                    return new Result.Error(e);
                }
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, Continuation<? super Result<Unit>> continuation) {
            return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new l(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            l0 l0Var = e.this.ioDispatcher;
            a aVar = new a(e.this, null);
            this.o = 1;
            Object objG = kotlinx.coroutines.i.g(l0Var, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService", f = "RestService.kt", i = {}, l = {291}, m = "sendFileAttachment", n = {}, s = {}, v = 1)
    static final class m extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return e.this.N(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService", f = "RestService.kt", i = {0, 0, 1, 2}, l = {243, 250, 254}, m = "sendMessage", n = {"conversationEntry", "payload", "conversationEntry", "conversationEntry"}, s = {"L$0", "L$1", "L$0", "L$0"}, v = 1)
    static final class n extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return e.this.O(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "", "it", "Lcom/salesforce/android/smi/remote/internal/dto/request/acknowledgement/ReadAcknowledgeEntriesRequest;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$sendReadAckThrottled$1", f = "RestService.kt", i = {}, l = {436}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<ReadAcknowledgeEntriesRequest, Continuation<? super Result<? extends Unit>>, Object> {
        int o;
        /* synthetic */ Object p;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$sendReadAckThrottled$1$1", f = "RestService.kt", i = {}, l = {439}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
            int o;
            final /* synthetic */ ReadAcknowledgeEntriesRequest p;
            final /* synthetic */ e q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ReadAcknowledgeEntriesRequest readAcknowledgeEntriesRequest, e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = readAcknowledgeEntriesRequest;
                this.q = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        UUID conversationId = this.p.getConversationId();
                        if (conversationId == null) {
                            return new Result.Error(new Exception("Missing required argument: conversationId"));
                        }
                        e eVar = this.q;
                        ReadAcknowledgeEntriesRequest readAcknowledgeEntriesRequest = this.p;
                        qi0.a aVar = eVar.api;
                        this.o = 1;
                        if (aVar.k(readAcknowledgeEntriesRequest, conversationId, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return new Result.Success(Unit.INSTANCE);
                } catch (Exception e) {
                    this.q.logger.log(Level.WARNING, e.getMessage());
                    return new Result.Error(e);
                }
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ReadAcknowledgeEntriesRequest readAcknowledgeEntriesRequest, Continuation<? super Result<Unit>> continuation) {
            return create(readAcknowledgeEntriesRequest, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = e.this.new o(continuation);
            oVar.p = obj;
            return oVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ReadAcknowledgeEntriesRequest readAcknowledgeEntriesRequest = (ReadAcknowledgeEntriesRequest) this.p;
            l0 l0Var = e.this.ioDispatcher;
            a aVar = new a(readAcknowledgeEntriesRequest, e.this, null);
            this.o = 1;
            Object objG = kotlinx.coroutines.i.g(l0Var, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "", "it", "Lcom/salesforce/android/smi/remote/internal/dto/request/TypingStartedIndicatorRequest;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$sendTypingEventThrottled$1", f = "RestService.kt", i = {}, l = {453}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function2<TypingStartedIndicatorRequest, Continuation<? super Result<? extends Unit>>, Object> {
        int o;
        /* synthetic */ Object p;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.rest.RestService$sendTypingEventThrottled$1$1", f = "RestService.kt", i = {}, l = {456}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
            int o;
            final /* synthetic */ TypingStartedIndicatorRequest p;
            final /* synthetic */ e q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(TypingStartedIndicatorRequest typingStartedIndicatorRequest, e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = typingStartedIndicatorRequest;
                this.q = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        UUID conversationId = this.p.getConversationId();
                        if (conversationId == null) {
                            return new Result.Error(new Exception("Missing required argument: conversationId"));
                        }
                        e eVar = this.q;
                        TypingStartedIndicatorRequest typingStartedIndicatorRequest = this.p;
                        qi0.a aVar = eVar.api;
                        this.o = 1;
                        if (aVar.d(typingStartedIndicatorRequest, conversationId, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Unit unit = Unit.INSTANCE;
                    new Result.Success(unit);
                    return new Result.Success(unit);
                } catch (Exception e) {
                    this.q.logger.log(Level.WARNING, e.getMessage());
                    return new Result.Error(e);
                }
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TypingStartedIndicatorRequest typingStartedIndicatorRequest, Continuation<? super Result<Unit>> continuation) {
            return create(typingStartedIndicatorRequest, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = e.this.new p(continuation);
            pVar.p = obj;
            return pVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            TypingStartedIndicatorRequest typingStartedIndicatorRequest = (TypingStartedIndicatorRequest) this.p;
            l0 l0Var = e.this.ioDispatcher;
            a aVar = new a(typingStartedIndicatorRequest, e.this, null);
            this.o = 1;
            Object objG = kotlinx.coroutines.i.g(l0Var, aVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }
    }

    public /* synthetic */ e(URL url, String str, String str2, gh0.e eVar, gh0.d dVar, oi0.c cVar, Map map, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, str, str2, eVar, dVar, cVar, map, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream B(ResponseBody responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "it");
        return responseBody.byteStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream D(ResponseBody responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "it");
        return responseBody.byteStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(UUID uuid, Continuation<? super Map<String, ? extends Object>> continuation) {
        j jVar;
        List<PreChatField> listEmptyList;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.q = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objH = jVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objH);
            gh0.d dVar = this.conversationStore;
            jVar.q = 1;
            objH = dVar.h(uuid, jVar);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objH);
        }
        Conversation conversation = (Conversation) objH;
        if (conversation == null || (listEmptyList = conversation.getPreChatFields()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<PreChatField> list = listEmptyList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (PreChatField preChatField : list) {
            Pair pair = TuplesKt.to(preChatField.getName(), preChatField.getUserInput());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoreConversationEntry H(UUID conversationId, ConversationEntrySerializedPayloadResponse entryResponse) {
        try {
            EntryPayload entryPayload = (EntryPayload) this.networkConversationEntryPayloadAdapter.fromJson(entryResponse.getPayload());
            if (entryPayload == null) {
                return null;
            }
            this.logger.log(Level.INFO, "Deserializing payload for: " + entryResponse.getEntryType());
            if (!(entryPayload instanceof EntryPayload.ParticipantChangedPayload)) {
                return entryResponse.toCoreConversationEntry$remote_release(conversationId, entryPayload, ConversationEntryStatus.Delivered);
            }
            EntryPayload.ParticipantChangedPayload participantChangedPayloadFilterInvalid = EntryPayloadExtKt.filterInvalid((EntryPayload.ParticipantChangedPayload) entryPayload);
            if (participantChangedPayloadFilterInvalid != null) {
                return entryResponse.toCoreConversationEntry$remote_release(conversationId, participantChangedPayloadFilterInvalid, ConversationEntryStatus.Delivered);
            }
            return null;
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "Failed to parse payload: " + e.getMessage());
            return CoreConversationEntry.copy$default(entryResponse.toCoreConversationEntry$remote_release(conversationId, new EntryPayload.UnknownEntryPayload(entryResponse.getIdentifier()), ConversationEntryStatus.Delivered), null, null, null, null, ConversationEntryType.UnknownEntry, null, null, 0L, null, null, null, 2031, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final <T> Result<T> I(Response<ResponseBody> response, Function1<? super ResponseBody, ? extends T> success) throws NoWhenBranchMatchedException {
        boolean zIsSuccessful = response.isSuccessful();
        if (zIsSuccessful) {
            ResponseBody responseBody = (ResponseBody) response.body();
            return responseBody != null ? new Result.Success(success.invoke(responseBody)) : Result.Empty.INSTANCE;
        }
        if (zIsSuccessful) {
            throw new NoWhenBranchMatchedException();
        }
        return new Result.Error(NetworkError.INSTANCE.fromCode(a(response.errorBody()), Integer.valueOf(response.code())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final RegisterDeviceRequest J(String deviceToken) throws NoWhenBranchMatchedException {
        boolean z = deviceToken.length() > 0;
        if (z) {
            return new RegisterDeviceRequest.RegisterPushNotificationsRequest(deviceToken, null, 2, null);
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return new RegisterDeviceRequest.RegisterCapabilitiesRequest(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object N(FileAsset fileAsset, ConversationEntry conversationEntry, Continuation<? super Response<ResponseBody>> continuation) throws Exception {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i2 = mVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.q = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objG = mVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            EntryPayload payload = conversationEntry.getPayload();
            EntryPayload.MessagePayload messagePayload = payload instanceof EntryPayload.MessagePayload ? (EntryPayload.MessagePayload) payload : null;
            if (messagePayload == null) {
                throw new Exception("Conversation Entry was not of type Message");
            }
            File file = fileAsset.getFile();
            if (file != null) {
                if (!file.exists() || !file.canRead()) {
                    throw new Exception("File does not exist or cannot be read: " + file.getAbsolutePath());
                }
                String entryId = conversationEntry.getEntryId();
                String id = fileAsset.getId();
                String channelAddressIdentifier = messagePayload.getChannelAddressIdentifier();
                MessageFormat content = messagePayload.getAbstractMessage().getContent();
                StaticContentFormat.AttachmentsFormat attachmentsFormat = content instanceof StaticContentFormat.AttachmentsFormat ? (StaticContentFormat.AttachmentsFormat) content : null;
                FileEntryRequest fileEntryRequest = new FileEntryRequest(entryId, id, channelAddressIdentifier, attachmentsFormat != null ? attachmentsFormat.getText() : null, null, messagePayload.getRoutingAttributes(), ti0.b.e(ti0.b.a, this.remoteLocaleMap, null, 1, null), messagePayload.getIsNewMessagingSession(), 16, null);
                RequestBody.Companion companion = RequestBody.Companion;
                MediaType.Companion companion2 = MediaType.Companion;
                RequestBody requestBodyCreate = companion.create(file, companion2.parse(fileAsset.getFileMimeType()));
                a aVar = this.api;
                String json = c().c(FileEntryRequest.class).toJson(fileEntryRequest);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                RequestBody requestBodyCreate2 = companion.create(json, companion2.parse("application/json"));
                MultipartBody.Part partCreateFormData = MultipartBody.Part.Companion.createFormData("fileData", file.getName(), requestBodyCreate);
                UUID conversationId = conversationEntry.getConversationId();
                mVar.q = 1;
                objG = aVar.g(requestBodyCreate2, partCreateFormData, conversationId, mVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new Exception("Cannot make request because file is null.");
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objG);
        Response response = (Response) objG;
        if (response != null) {
            return response;
        }
        throw new Exception("Cannot make request because file is null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationEntry P(ConversationEntry conversationEntry, ResponseBody responseBody) {
        Intrinsics.checkNotNullParameter(responseBody, "it");
        return conversationEntry;
    }

    public static /* synthetic */ Object w(e eVar, UUID uuid, Modality modality, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            modality = Modality.Messaging;
        }
        return eVar.v(uuid, modality, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object A(@NotNull String str, @NotNull Continuation<? super Result<? extends InputStream>> continuation) {
        f fVar;
        e eVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.r = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objI = fVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.r;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objI);
                a aVar = this.api;
                fVar.o = this;
                fVar.r = 1;
                objI = aVar.i(str, fVar);
                if (objI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                eVar = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar = (e) fVar.o;
                ResultKt.throwOnFailure(objI);
            }
            return eVar.I((Response) objI, new Function1() { // from class: qi0.d
                public final Object invoke(Object obj) {
                    return e.B((ResponseBody) obj);
                }
            });
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "Fetch Attachment Failed: " + e.getMessage());
            return new Result.Error(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object C(@NotNull UUID uuid, @NotNull Continuation<? super Result<? extends InputStream>> continuation) {
        g gVar;
        e eVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.r = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objM = gVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.r;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objM);
                a aVar = this.api;
                gVar.o = this;
                gVar.r = 1;
                objM = aVar.m(uuid, gVar);
                if (objM == coroutine_suspended) {
                    return coroutine_suspended;
                }
                eVar = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar = (e) gVar.o;
                ResultKt.throwOnFailure(objM);
            }
            return eVar.I((Response) objM, new Function1() { // from class: qi0.c
                public final Object invoke(Object obj) {
                    return e.D((ResponseBody) obj);
                }
            });
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "Fetch Transcript Failed: " + e.getMessage());
            return new Result.Error(e);
        }
    }

    @Nullable
    public final Object E(@NotNull UUID uuid, int i2, @Nullable Long l2, @NotNull ii0.a aVar, @NotNull Continuation<? super Result<? extends List<? extends ConversationEntry>>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new h(uuid, i2, l2, aVar, null), continuation);
    }

    @Nullable
    public final Object F(@Nullable UUID uuid, int i2, @Nullable Long l2, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new i(uuid, i2, this, l2, null), continuation);
    }

    @Nullable
    public final Object K(@NotNull Continuation<? super Result<? extends RegisterDeviceRequest>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new k(null), continuation);
    }

    public final void L() {
        this.sendTypingEventThrottled.h();
    }

    @Nullable
    public final Object M(@NotNull UUID uuid, @NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        this.deliveryAckList.add(new AcknowledgementEntry(str, uuid));
        return this.sendDeliveryAckThrottled.c(Unit.INSTANCE, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:14:0x0030, B:56:0x0112, B:57:0x0114, B:21:0x0044, B:48:0x00ea, B:51:0x00ef, B:52:0x00f6, B:24:0x0055, B:35:0x00ae, B:36:0x00b4, B:38:0x00c3, B:40:0x00d1, B:45:0x00db, B:53:0x00f7, B:27:0x005c, B:29:0x0064, B:31:0x0093, B:59:0x011e), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:14:0x0030, B:56:0x0112, B:57:0x0114, B:21:0x0044, B:48:0x00ea, B:51:0x00ef, B:52:0x00f6, B:24:0x0055, B:35:0x00ae, B:36:0x00b4, B:38:0x00c3, B:40:0x00d1, B:45:0x00db, B:53:0x00f7, B:27:0x005c, B:29:0x0064, B:31:0x0093, B:59:0x011e), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:14:0x0030, B:56:0x0112, B:57:0x0114, B:21:0x0044, B:48:0x00ea, B:51:0x00ef, B:52:0x00f6, B:24:0x0055, B:35:0x00ae, B:36:0x00b4, B:38:0x00c3, B:40:0x00d1, B:45:0x00db, B:53:0x00f7, B:27:0x005c, B:29:0x0064, B:31:0x0093, B:59:0x011e), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:14:0x0030, B:56:0x0112, B:57:0x0114, B:21:0x0044, B:48:0x00ea, B:51:0x00ef, B:52:0x00f6, B:24:0x0055, B:35:0x00ae, B:36:0x00b4, B:38:0x00c3, B:40:0x00d1, B:45:0x00db, B:53:0x00f7, B:27:0x005c, B:29:0x0064, B:31:0x0093, B:59:0x011e), top: B:63:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
    
        if (r12 == r1) goto L55;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(@NotNull final ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        n nVar;
        EntryPayload payload;
        ConversationEntry conversationEntry2;
        EntryPayload.MessagePayload messagePayload;
        MessageFormat content;
        FileAsset fileAsset;
        Response<ResponseBody> response;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i2 = nVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.t = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        } else {
            nVar = new n(continuation);
        }
        Object objE = nVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = nVar.t;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objE);
                payload = conversationEntry.getPayload();
                if (!(payload instanceof EntryPayload.MessagePayload)) {
                    return new Result.Error(new Exception("Conversation Entry was not of type Message"));
                }
                ((EntryPayload.MessagePayload) payload).setNewMessagingSession(Boxing.boxBoolean(conversationEntry.getError() instanceof NetworkError.ExpectationFailedError));
                ((EntryPayload.MessagePayload) payload).setLanguage(ti0.b.e(ti0.b.a, this.remoteLocaleMap, null, 1, null));
                if (Intrinsics.areEqual(((EntryPayload.MessagePayload) payload).getIsNewMessagingSession(), Boxing.boxBoolean(true))) {
                    EntryPayload.MessagePayload messagePayload2 = (EntryPayload.MessagePayload) payload;
                    UUID conversationId = conversationEntry.getConversationId();
                    nVar.o = conversationEntry;
                    nVar.p = payload;
                    nVar.q = messagePayload2;
                    nVar.t = 1;
                    Object objG = G(conversationId, nVar);
                    if (objG != coroutine_suspended) {
                        conversationEntry2 = conversationEntry;
                        messagePayload = messagePayload2;
                        objE = objG;
                    }
                } else {
                    content = ((EntryPayload.MessagePayload) payload).getAbstractMessage().getContent();
                    if (content instanceof StaticContentFormat.AttachmentsFormat) {
                        fileAsset = (FileAsset) CollectionsKt.firstOrNull(((StaticContentFormat.AttachmentsFormat) content).getAttachments());
                        if (fileAsset != null) {
                            if (fileAsset.getFile() != null) {
                                fileAsset = null;
                            }
                            if (fileAsset != null) {
                                nVar.o = conversationEntry;
                                nVar.p = null;
                                nVar.q = null;
                                nVar.t = 2;
                                objE = N(fileAsset, conversationEntry, nVar);
                                if (objE == coroutine_suspended) {
                                }
                                response = (Response) objE;
                                if (response != null) {
                                    return I(response, new Function1() { // from class: qi0.b
                                        public final Object invoke(Object obj) {
                                            return e.P(conversationEntry, (ResponseBody) obj);
                                        }
                                    });
                                }
                            }
                        }
                        throw new Exception("Missing attachment file. Please send new attachment.");
                    }
                    a aVar = this.api;
                    Message abstractMessage = ((EntryPayload.MessagePayload) payload).getAbstractMessage();
                    UUID conversationId2 = conversationEntry.getConversationId();
                    nVar.o = conversationEntry;
                    nVar.p = null;
                    nVar.q = null;
                    nVar.t = 3;
                    objE = aVar.e(abstractMessage, conversationId2, nVar);
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    conversationEntry = (ConversationEntry) nVar.o;
                    ResultKt.throwOnFailure(objE);
                    response = (Response) objE;
                    return I(response, new Function1() { // from class: qi0.b
                        public final Object invoke(Object obj) {
                            return e.P(conversationEntry, (ResponseBody) obj);
                        }
                    });
                }
                conversationEntry = (ConversationEntry) nVar.o;
                ResultKt.throwOnFailure(objE);
                response = (Response) objE;
                if (response != null) {
                    return I(response, new Function1() { // from class: qi0.b
                        public final Object invoke(Object obj) {
                            return e.P(conversationEntry, (ResponseBody) obj);
                        }
                    });
                }
                throw new Exception("Missing attachment file. Please send new attachment.");
            }
            messagePayload = (EntryPayload.MessagePayload) nVar.q;
            payload = (EntryPayload) nVar.p;
            conversationEntry2 = (ConversationEntry) nVar.o;
            ResultKt.throwOnFailure(objE);
            messagePayload.setRoutingAttributes((Map) objE);
            conversationEntry = conversationEntry2;
            content = ((EntryPayload.MessagePayload) payload).getAbstractMessage().getContent();
            if (content instanceof StaticContentFormat.AttachmentsFormat) {
                fileAsset = (FileAsset) CollectionsKt.firstOrNull(((StaticContentFormat.AttachmentsFormat) content).getAttachments());
                if (fileAsset != null) {
                    if (fileAsset.getFile() != null) {
                        fileAsset = null;
                    }
                    if (fileAsset != null) {
                        nVar.o = conversationEntry;
                        nVar.p = null;
                        nVar.q = null;
                        nVar.t = 2;
                        objE = N(fileAsset, conversationEntry, nVar);
                        if (objE == coroutine_suspended) {
                        }
                        response = (Response) objE;
                        if (response != null) {
                            return I(response, new Function1() { // from class: qi0.b
                                public final Object invoke(Object obj) {
                                    return e.P(conversationEntry, (ResponseBody) obj);
                                }
                            });
                        }
                    }
                }
                throw new Exception("Missing attachment file. Please send new attachment.");
            }
            a aVar2 = this.api;
            Message abstractMessage2 = ((EntryPayload.MessagePayload) payload).getAbstractMessage();
            UUID conversationId3 = conversationEntry.getConversationId();
            nVar.o = conversationEntry;
            nVar.p = null;
            nVar.q = null;
            nVar.t = 3;
            objE = aVar2.e(abstractMessage2, conversationId3, nVar);
            return coroutine_suspended;
        } catch (Exception e) {
            this.logger.log(Level.WARNING, "Send Message Failed: " + e.getMessage(), (Throwable) e);
            return new Result.Error(e);
        }
    }

    @Nullable
    public final Object Q(@NotNull UUID uuid, @NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return this.sendReadAckThrottled.c(new ReadAcknowledgeEntriesRequest(str, uuid), continuation);
    }

    @Nullable
    public final Object R(@NotNull UUID uuid, @NotNull Continuation<? super Result<Unit>> continuation) {
        return this.sendTypingEventThrottled.c(new TypingStartedIndicatorRequest(uuid, null, null, 6, null), continuation);
    }

    @Nullable
    public final Object v(@NotNull UUID uuid, @NotNull Modality modality, @NotNull Continuation<? super Result<? extends Conversation>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new b(uuid, this, modality, null), continuation);
    }

    @Nullable
    public final Object x(@NotNull Continuation<? super Result<Unit>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new c(null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object y(@NotNull Continuation<? super Result<Unit>> continuation) throws NoWhenBranchMatchedException {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.q = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objK = dVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.q;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objK);
            dVar.q = 1;
            objK = K(dVar);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objK);
        }
        Result result = (Result) objK;
        if (result instanceof Result.Success) {
            return new Result.Success(Unit.INSTANCE);
        }
        Result.Empty empty = Result.Empty.INSTANCE;
        if (Intrinsics.areEqual(result, empty)) {
            return empty;
        }
        if (result instanceof Result.Error) {
            return new Result.Error(((Result.Error) result).getException());
        }
        Result.Loading loading = Result.Loading.INSTANCE;
        if (Intrinsics.areEqual(result, loading)) {
            return loading;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final Object z(@NotNull UUID uuid, @NotNull Continuation<? super Result<Unit>> continuation) {
        return kotlinx.coroutines.i.g(this.ioDispatcher, new C0068e(uuid, null), continuation);
    }

    private e(URL url, String str, String str2, gh0.e eVar, gh0.d dVar, oi0.c cVar, Map<String, String> map, l0 l0Var) {
        this.channelAddressId = str;
        this.developerName = str2;
        this.deviceRegistrationStore = eVar;
        this.conversationStore = dVar;
        this.remoteLocaleMap = map;
        this.ioDispatcher = l0Var;
        this.logger = Logger.getLogger(y);
        ri0.d dVarC = ri0.d.Companion.c(ri0.d.INSTANCE, 0, 0, 3, null);
        this.retryInterceptor = dVarC;
        ri0.c cVarA = ri0.c.INSTANCE.a(this);
        this.deviceRegistrationInterceptor = cVarA;
        ri0.a aVarA = ri0.a.d.a(this);
        this.createConversationInterceptor = aVarA;
        OkHttpClient okHttpClientBuild = getOkHttpClientBuilder().addInterceptor(getLoggingInterceptor()).addInterceptor(cVar.getAuthorizationInterceptor()).addInterceptor(cVarA).addInterceptor(aVarA).addInterceptor(dVarC).build();
        this.httpClient = okHttpClientBuild;
        Object objCreate = getRetrofitBuilder().baseUrl(url).addConverterFactory(MoshiConverterFactory.create(c())).client(okHttpClientBuild).build().create(a.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.api = (a) objCreate;
        this.deliveryAckList = new ArrayList();
        this.networkConversationEntryPayloadAdapter = c().c(EntryPayload.class);
        ym0.j.Companion companion = ym0.j.INSTANCE;
        this.sendDeliveryAckThrottled = companion.c(1000L, new l(null));
        this.sendReadAckThrottled = companion.c(1000L, new o(null));
        this.sendTypingEventThrottled = companion.b(4500L, new p(null));
    }
}
