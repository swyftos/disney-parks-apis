package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.content.pm.PackageInfoCompat;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.reflect.TypeToken;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidResponseException;
import com.inmobile.MLScoringLog;
import com.inmobile.MMEUtilities;
import com.inmobile.sse.models.AndroidMessageDigest;
import com.inmobile.sse.models.AndroidMessageDigestContainer;
import com.inmobile.sse.models.AntiReplay;
import com.inmobile.sse.models.DisabledLogs;
import com.inmobile.sse.models.EmulatorData;
import com.inmobile.sse.models.HeaderData;
import com.inmobile.sse.models.HeaderDataAntiReplay;
import com.inmobile.sse.models.HeaderDataCrypto;
import com.inmobile.sse.models.IAppObjectData;
import com.inmobile.sse.models.IApplicationObject;
import com.inmobile.sse.models.ModelVersion;
import com.inmobile.sse.models.NameValuePair;
import com.inmobile.sse.models.OpaqueObject;
import com.inmobile.sse.models.Payload;
import com.inmobile.sse.models.PayloadHeader;
import com.inmobile.sse.models.PayloadIntegrity;
import com.inmobile.sse.models.Response;
import com.inmobile.sse.models.RiskModelRequestPayload;
import com.inmobile.sse.models.appobjectdata.CustomLogAppObjData;
import com.inmobile.sse.models.appobjectdata.DeltaAppObjData;
import com.inmobile.sse.models.appobjectdata.GdisAppObjData;
import com.inmobile.sse.models.appobjectdata.InAuthenticateAppObjData;
import com.inmobile.sse.models.appobjectdata.InAuthenticatePendingMessageAppObjData;
import com.inmobile.sse.models.appobjectdata.InAuthenticateUniqueID;
import com.inmobile.sse.models.appobjectdata.RegistrationAppObjData;
import com.inmobile.sse.models.appobjectdata.SigFileAppObjData;
import com.inmobile.sse.models.appobjects.AFATokenApplicationObject;
import com.inmobile.sse.models.appobjects.AmdApplicationObject;
import com.inmobile.sse.models.appobjects.ApplicationObject;
import com.inmobile.sse.models.appobjects.CustomApplicationObject;
import com.inmobile.sse.models.appobjects.GdisApplicationObject;
import com.inmobile.sse.models.appobjects.LogsApplicationObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.serialization.json.JsonArray;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0001iB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010!\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b$\u0010%Je\u00101\u001a\u00020\u001a2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001d2\u0006\u0010)\u001a\u00020(2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0086@ø\u0001\u0000¢\u0006\u0004\b1\u00102J=\u00105\u001a\u0002042\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b5\u00106J[\u00109\u001a\u00020\u001a2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020\u001a2\b\u0010;\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b<\u0010=J3\u0010?\u001a\u00020\u001a2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010*2\b\u0010>\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bB\u0010CJ1\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001dH\u0080@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001b\u0010H\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bH\u0010=J\u0013\u0010I\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001d\u0010K\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bK\u0010=J\u000f\u0010L\u001a\u00020\u0015H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bR\u0010QJ\u0015\u0010U\u001a\u00020T2\u0006\u0010S\u001a\u00020N¢\u0006\u0004\bU\u0010VJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bZ\u0010[J/\u0010`\u001a\u00020Y2\u0006\u0010\\\u001a\u00020N2\u0006\u0010]\u001a\u00020N2\u0006\u0010_\u001a\u00020^2\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\b`\u0010aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010gR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010h\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006j"}, d2 = {"Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "", "Landroid/content/Context;", "context", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/core/api/EntitlementsService;", "entitlementsService", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/core/crypto/ICrypto;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/sse/core/api/EntitlementsService;Lcom/inmobile/sse/core/InMobileStateManager;)V", "Lcom/inmobile/sse/models/IApplicationObject;", "generateAndroidMessageDigestAppObj", "()Lcom/inmobile/sse/models/IApplicationObject;", "", "confirmationId", "response", "eventId", "priority", "Lcom/inmobile/sse/models/Payload;", "generateCustomerResponsePayload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requestList", "fromVersion", "toVersion", "generateDeltaRequestPayload", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "version", "generateListRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/snapshots/Snapshots;", "snapshots", "", "includeAndroidMessageDigest", "", "customLog", "transactionId", "Lcom/inmobile/sse/models/DisabledLogs;", "instructionSetImpact", "Lcom/inmobile/MLScoringLog;", "mlPayload", "generateLogPayload", "(Ljava/util/List;ZLjava/util/Map;Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Lcom/inmobile/MLScoringLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localLogConfig", "Lcom/inmobile/sse/models/Metadata;", "generateMetadata", "(Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applicationObject", "applicationObjects", "generatePayload", "(Lcom/inmobile/sse/models/IApplicationObject;Ljava/util/List;Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "generateRegistrationPayload", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/models/appobjects/ApplicationObject;", "generateRiskModelRequestPayload", "()Lcom/inmobile/sse/models/appobjects/ApplicationObject;", "generateSnapshots$sse_stNormalRelease", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateSnapshots", "payload", "generateUbaPayload", "generateUnregisterPayload", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateUpdateDeviceTokenPayload", "getRandomString", "()Ljava/lang/String;", "", "data", "gzipCompress", "([B)[B", "gzipDecompress", "opaqueObject", "Lcom/inmobile/sse/models/Response;", "handlePayload", "([B)Lcom/inmobile/sse/models/Response;", "Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "antiReplayObj", "", "runReplayDetection", "(Lcom/inmobile/sse/models/HeaderDataAntiReplay;)V", "serverPubKey", "decryptedBody", "Lcom/inmobile/sse/models/HeaderData;", "headerData", "validatePayload", "([B[BLcom/inmobile/sse/models/HeaderData;Lcom/inmobile/sse/models/Payload;)V", "Landroid/content/Context;", "Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/core/api/EntitlementsService;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Lcom/inmobile/sse/core/InMobileStateManager;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n*L\n1#1,875:1\n1549#2:876\n1620#2,3:877\n1603#2,9:880\n1855#2:889\n1856#2:891\n1612#2:892\n1549#2:893\n1620#2,3:894\n766#2:898\n857#2,2:899\n1549#2:901\n1620#2,3:902\n1549#2:905\n1620#2,3:906\n1549#2:939\n1620#2,3:940\n1747#2,3:943\n748#2,10:946\n1#3:890\n1#3:897\n6#4,10:909\n6#4,10:919\n6#4,10:929\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore\n*L\n248#1:876\n248#1:877,3\n257#1:880,9\n257#1:889\n257#1:891\n257#1:892\n257#1:893\n257#1:894,3\n285#1:898\n285#1:899,2\n286#1:901\n286#1:902,3\n388#1:905\n388#1:906,3\n733#1:939\n733#1:940,3\n858#1:943,3\n866#1:946,10\n257#1:890\n448#1:909,10\n464#1:919,10\n466#1:929,10\n*E\n"})
public final class C0259 {

    /* JADX INFO: renamed from: ББ041104110411ББ, reason: contains not printable characters */
    public static final C0275 f983041104110411;

    /* JADX INFO: renamed from: ББ04110411Б0411Б, reason: contains not printable characters */
    private static final String f984041104110411;

    /* JADX INFO: renamed from: ш044804480448шшш, reason: contains not printable characters */
    public static int f985044804480448 = 2;

    /* JADX INFO: renamed from: ш0448ш0448шшш, reason: contains not printable characters */
    public static int f98604480448 = 91;

    /* JADX INFO: renamed from: ш0448шш0448шш, reason: contains not printable characters */
    public static int f98704480448 = 0;

    /* JADX INFO: renamed from: шш04480448шшш, reason: contains not printable characters */
    public static int f98804480448 = 1;

    /* JADX INFO: renamed from: Б0411041104110411ББ, reason: contains not printable characters */
    private final Context f9890411041104110411;

    /* JADX INFO: renamed from: Б04110411ББ0411Б, reason: contains not printable characters */
    private final C0089 f990041104110411;

    /* JADX INFO: renamed from: Б0411Б0411Б0411Б, reason: contains not printable characters */
    private final C0329 f991041104110411;

    /* JADX INFO: renamed from: Б0411БББ0411Б, reason: contains not printable characters */
    private final C0487 f99204110411;

    /* JADX INFO: renamed from: ББ0411ББ0411Б, reason: contains not printable characters */
    private final C0303 f99304110411;

    /* JADX INFO: renamed from: БББ0411Б0411Б, reason: contains not printable characters */
    private final C0281 f99404110411;

    /* JADX INFO: renamed from: БББББ0411Б, reason: contains not printable characters */
    private final InterfaceC0307 f9950411;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πλλλππλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/core/payload/OpaqueObjectCore$generateRiskModelRequestPayload$modelVersions$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "Lcom/inmobile/sse/models/ModelVersion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0260 extends TypeToken<Map<Integer, ModelVersion>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πλπλππλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/models/Payload;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateRegistrationPayload$2", f = "OpaqueObjectCore.kt", i = {0, 0, 1, 1, 1}, l = {109, 123, 185}, m = "invokeSuspend", n = {"$this$coroutineScope", "appObjects", "appObjects", "idData", "accountGuid"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateRegistrationPayload$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,875:1\n3792#2:876\n4307#2,2:877\n37#3,2:879\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateRegistrationPayload$2\n*L\n140#1:876\n140#1:877,2\n140#1:879,2\n*E\n"})
    public static final class C0261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Payload>, Object> {

        /* JADX INFO: renamed from: М041C041C041CМ041CМ, reason: contains not printable characters */
        public Object f996041C041C041C041C;

        /* JADX INFO: renamed from: М041CМ041C041C041CМ, reason: contains not printable characters */
        public final /* synthetic */ String f998041C041C041C041C;

        /* JADX INFO: renamed from: М041CММ041C041CМ, reason: contains not printable characters */
        public int f999041C041C041C;

        /* JADX INFO: renamed from: ММ041CМ041C041CМ, reason: contains not printable characters */
        private /* synthetic */ Object f1000041C041C041C;

        /* JADX INFO: renamed from: МММ041C041C041CМ, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f1001041C041C041C;

        /* JADX INFO: renamed from: ММММ041C041CМ, reason: contains not printable characters */
        public Object f1002041C041C;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πλπλππλ$ππλλππλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Ljava/security/PublicKey;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateRegistrationPayload$2$clientPubKey$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0262 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublicKey>, Object> {

            /* JADX INFO: renamed from: М041C041C041C041C041CМ, reason: contains not printable characters */
            public final /* synthetic */ C0259 f1003041C041C041C041C041C;

            /* JADX INFO: renamed from: ММ041C041C041C041CМ, reason: contains not printable characters */
            public int f1004041C041C041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0262(C0259 c0259, Continuation<? super C0262> continuation) {
                super(2, continuation);
                this.f1003041C041C041C041C041C = c0259;
            }

            /* JADX INFO: renamed from: Ѩ046804680468Ѩ0468Ѩ, reason: contains not printable characters */
            public static int m28570468046804680468() {
                return 71;
            }

            /* JADX INFO: renamed from: Ѩ0468ѨѨ04680468Ѩ, reason: contains not printable characters */
            public static int m2858046804680468() {
                return 2;
            }

            /* JADX INFO: renamed from: ѨѨ0468Ѩ04680468Ѩ, reason: contains not printable characters */
            public static int m2859046804680468() {
                return 0;
            }

            /* JADX INFO: renamed from: ѨѨѨѨ04680468Ѩ, reason: contains not printable characters */
            public static int m286004680468() {
                return 1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0262 c0262 = new C0262(this.f1003041C041C041C041C041C, continuation);
                int iM28570468046804680468 = m28570468046804680468();
                int iM286004680468 = (iM28570468046804680468 * (m286004680468() + iM28570468046804680468)) % m2858046804680468();
                int iM28570468046804680469 = m28570468046804680468();
                int iM286004680469 = (iM28570468046804680469 * (m286004680468() + iM28570468046804680469)) % m2858046804680468();
                return c0262;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM28570468046804680468 = m28570468046804680468();
                int iM286004680468 = (iM28570468046804680468 * (m286004680468() + iM28570468046804680468)) % m2858046804680468();
                int iM28570468046804680469 = m28570468046804680468();
                int iM286004680469 = (iM28570468046804680469 * (m286004680468() + iM28570468046804680469)) % m2858046804680468();
                return m28610464046404640464((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                if (((m28570468046804680468() + m286004680468()) * m28570468046804680468()) % m2858046804680468() != m2859046804680468()) {
                    int iM28570468046804680468 = m28570468046804680468();
                    int iM286004680468 = (iM28570468046804680468 * (m286004680468() + iM28570468046804680468)) % m2858046804680468();
                }
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1004041C041C041C041C == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0259.m2824046404640464(this.f1003041C041C041C041C041C).mo3100046B046B046B();
                    return C0259.m2824046404640464(this.f1003041C041C041C041C041C).mo3099046B046B046B046B();
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM28570468046804680469 = m28570468046804680468();
                int iM286004680469 = (iM28570468046804680469 * (m286004680468() + iM28570468046804680469)) % m2858046804680468();
                throw illegalStateException;
            }

            /* JADX INFO: renamed from: Ѥ04640464Ѥ04640464Ѥ, reason: contains not printable characters */
            public final Object m28610464046404640464(CoroutineScope coroutineScope, Continuation<? super PublicKey> continuation) {
                int iM28570468046804680468 = m28570468046804680468();
                int iM286004680468 = (iM28570468046804680468 * (m286004680468() + iM28570468046804680468)) % m2858046804680468();
                Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                int iM28570468046804680469 = ((m28570468046804680468() + m286004680468()) * m28570468046804680468()) % m2858046804680468();
                m2859046804680468();
                return objInvokeSuspend;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0261(Map<String, String> map, String str, Continuation<? super C0261> continuation) {
            super(2, continuation);
            this.f1001041C041C041C = map;
            this.f998041C041C041C041C = str;
        }

        /* JADX INFO: renamed from: Ѩ04680468ѨѨ0468Ѩ, reason: contains not printable characters */
        public static int m2852046804680468() {
            return 51;
        }

        /* JADX INFO: renamed from: Ѩ0468Ѩ0468Ѩ0468Ѩ, reason: contains not printable characters */
        public static int m2853046804680468() {
            return 1;
        }

        /* JADX INFO: renamed from: ѨѨ04680468Ѩ0468Ѩ, reason: contains not printable characters */
        public static int m2854046804680468() {
            return 2;
        }

        /* JADX INFO: renamed from: ѨѨѨ0468Ѩ0468Ѩ, reason: contains not printable characters */
        public static int m285504680468() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0261 c0261 = C0259.this.new C0261(this.f1001041C041C041C, this.f998041C041C041C041C, continuation);
            if (((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468() != m285504680468()) {
                int iM2852046804680468 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
                m285504680468();
            }
            c0261.f1000041C041C041C = obj;
            return c0261;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM2856046404640464 = m2856046404640464((CoroutineScope) obj, (Continuation) obj2);
            int iM2852046804680468 = m2852046804680468();
            int iM2853046804680468 = (iM2852046804680468 * (m2853046804680468() + iM2852046804680468)) % m2854046804680468();
            return objM2856046404640464;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0181  */
        /* JADX WARN: Code duplicated, block: B:26:0x0189  */
        /* JADX WARN: Code duplicated, block: B:30:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:33:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:36:0x023a  */
        /* JADX WARN: Code duplicated, block: B:38:0x023e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0282 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x018c A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            List arrayList;
            Object objM209004230423042304230423;
            C0076 c0076;
            Object objAwait;
            String str;
            NameValuePair[] nameValuePairArr;
            ArrayList arrayList2;
            int i;
            String str2;
            Map<String, String> map;
            Object objM2834046404640464;
            String str3;
            NameValuePair nameValuePair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.f999041C041C041C;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.f1000041C041C041C;
                arrayList = new ArrayList();
                C0259 c0259 = C0259.this;
                int iM2852046804680468 = m2852046804680468();
                int iM2853046804680468 = (iM2852046804680468 * (m2853046804680468() + iM2852046804680468)) % m2854046804680468();
                C0089 c0089M283504640464 = C0259.m283504640464(c0259);
                C0058.C0060 c0060 = C0058.C0060.f80046304630463;
                C0114[] c0114Arr = {c0060.m194504540454045404540454(), c0060.m19510454(), c0060.m19480454045404540454(), c0060.m194704540454(), c0060.m1946045404540454(), c0060.m195004540454()};
                int iM2852046804680469 = m2852046804680468();
                int iM2853046804680469 = (iM2852046804680469 * (m2853046804680468() + iM2852046804680469)) % m2854046804680468();
                List<? extends C0114<?>> listListOf = CollectionsKt.listOf(c0114Arr);
                this.f1000041C041C041C = coroutineScope;
                this.f996041C041C041C041C = arrayList;
                this.f999041C041C041C = 1;
                objM209004230423042304230423 = c0089M283504640464.m209004230423042304230423(listListOf, this);
                if (objM209004230423042304230423 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                arrayList = (List) this.f996041C041C041C041C;
                coroutineScope = (CoroutineScope) this.f1000041C041C041C;
                ResultKt.throwOnFailure(obj);
                objM209004230423042304230423 = obj;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                String str4 = (String) this.f1002041C041C;
                c0076 = (C0076) this.f996041C041C041C041C;
                List list = (List) this.f1000041C041C041C;
                ResultKt.throwOnFailure(obj);
                str = str4;
                arrayList = list;
                objAwait = obj;
            }
            byte[] encoded = ((PublicKey) objAwait).getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "clientPubKey.await().encoded");
            String strM3788043B043B043B = C0452.m3788043B043B043B(encoded);
            String strM28210464046404640464 = C0259.m28210464046404640464();
            C0058.C0060 c0061 = C0058.C0060.f80046304630463;
            String str5 = (String) c0076.m2032045404540454(c0061.m1946045404540454());
            nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) c0076.m2032045404540454(c0061.m19510454())), new NameValuePair("ia_id_2", (String) c0076.m2032045404540454(c0061.m19480454045404540454())), new NameValuePair("ia_id_3", (String) c0076.m2032045404540454(c0061.m1946045404540454())), new NameValuePair("anomaly_id_1", (String) c0076.m2032045404540454(c0061.m194704540454())), new NameValuePair("resilientID", (String) c0076.m2033045404540454(c0061.m195004540454()))};
            arrayList2 = new ArrayList();
            int iM28520468046804610 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
            m285504680468();
            for (i = 0; i < 5; i++) {
                nameValuePair = nameValuePairArr[i];
                if (nameValuePair.getValue() != null) {
                    arrayList2.add(nameValuePair);
                }
            }
            ApplicationObject applicationObject = new ApplicationObject("registration_request", new RegistrationAppObjData((String) null, strM3788043B043B043B, strM3788043B043B043B, str, (String) null, Boxing.boxBoolean(true), Boxing.boxBoolean(true), strM28210464046404640464, (String) null, str5, (String) null, Boxing.boxBoolean(true), (NameValuePair[]) arrayList2.toArray(new NameValuePair[0]), 1297, (DefaultConstructorMarker) null));
            C0114<String> c0114M194504540454045404540454 = C0058.C0060.f80046304630463.m194504540454045404540454();
            int iM28520468046804611 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
            m285504680468();
            str2 = (String) c0076.m2032045404540454(c0114M194504540454045404540454);
            if (str2 != null) {
                Boxing.boxBoolean(arrayList.add(AFATokenApplicationObject.Companion.create(str2)));
            }
            map = this.f1001041C041C041C;
            if (map != null) {
                int iM28520468046804612 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
                m285504680468();
                Boxing.boxBoolean(arrayList.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), map, 1, (DefaultConstructorMarker) null))));
            }
            arrayList.add(applicationObject);
            if (C0281.m2955046B(C0259.this.f99404110411, EnumC0311.f1221042B042B, false, 2, null)) {
                str3 = this.f998041C041C041C041C;
                if (str3 == null) {
                    str3 = "deviceToken";
                }
                arrayList.add(new ApplicationObject("inauthenticate_enrollment", new InAuthenticateAppObjData((String) null, str3, (String) null, (String) null, (String) null, (String) null, 61, (DefaultConstructorMarker) null)));
            }
            List list2 = arrayList;
            C0259 c02510 = C0259.this;
            int iM28520468046804613 = m2852046804680468();
            int iM28530468046804610 = (iM28520468046804613 * (m2853046804680468() + iM28520468046804613)) % m2854046804680468();
            this.f1000041C041C041C = null;
            this.f996041C041C041C041C = null;
            this.f1002041C041C = null;
            this.f999041C041C041C = 3;
            objM2834046404640464 = C0259.m2834046404640464(c02510, null, list2, null, null, null, this, 29, null);
            if (objM2834046404640464 != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objM2834046404640464;
            CoroutineScope coroutineScope2 = coroutineScope;
            c0076 = (C0076) objM209004230423042304230423;
            C0262 c0262 = new C0262(C0259.this, null);
            int iM28520468046804614 = m2852046804680468();
            int iM28530468046804611 = (iM28520468046804614 * (m2853046804680468() + iM28520468046804614)) % m2854046804680468();
            Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, c0262, 3, (Object) null);
            String strM3216040704070407 = C0259.m2828046404640464(C0259.this).m31810407040704070407().m3216040704070407();
            this.f1000041C041C041C = arrayList;
            this.f996041C041C041C041C = c0076;
            this.f1002041C041C = strM3216040704070407;
            this.f999041C041C041C = 2;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                str = strM3216040704070407;
                byte[] encoded2 = ((PublicKey) objAwait).getEncoded();
                Intrinsics.checkNotNullExpressionValue(encoded2, "clientPubKey.await().encoded");
                String strM3788043B043B043B2 = C0452.m3788043B043B043B(encoded2);
                String strM28210464046404640465 = C0259.m28210464046404640464();
                C0058.C0060 c0062 = C0058.C0060.f80046304630463;
                String str6 = (String) c0076.m2032045404540454(c0062.m1946045404540454());
                nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) c0076.m2032045404540454(c0062.m19510454())), new NameValuePair("ia_id_2", (String) c0076.m2032045404540454(c0062.m19480454045404540454())), new NameValuePair("ia_id_3", (String) c0076.m2032045404540454(c0062.m1946045404540454())), new NameValuePair("anomaly_id_1", (String) c0076.m2032045404540454(c0062.m194704540454())), new NameValuePair("resilientID", (String) c0076.m2033045404540454(c0062.m195004540454()))};
                arrayList2 = new ArrayList();
                int iM28520468046804615 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
                m285504680468();
                while (i < 5) {
                    nameValuePair = nameValuePairArr[i];
                    if (nameValuePair.getValue() != null) {
                        arrayList2.add(nameValuePair);
                    }
                }
                ApplicationObject applicationObject2 = new ApplicationObject("registration_request", new RegistrationAppObjData((String) null, strM3788043B043B043B2, strM3788043B043B043B2, str, (String) null, Boxing.boxBoolean(true), Boxing.boxBoolean(true), strM28210464046404640465, (String) null, str6, (String) null, Boxing.boxBoolean(true), (NameValuePair[]) arrayList2.toArray(new NameValuePair[0]), 1297, (DefaultConstructorMarker) null));
                C0114<String> c0114M194504540454045404540455 = C0058.C0060.f80046304630463.m194504540454045404540454();
                int iM28520468046804616 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
                m285504680468();
                str2 = (String) c0076.m2032045404540454(c0114M194504540454045404540455);
                if (str2 != null) {
                    Boxing.boxBoolean(arrayList.add(AFATokenApplicationObject.Companion.create(str2)));
                }
                map = this.f1001041C041C041C;
                if (map != null) {
                    int iM28520468046804617 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
                    m285504680468();
                    Boxing.boxBoolean(arrayList.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), map, 1, (DefaultConstructorMarker) null))));
                }
                arrayList.add(applicationObject2);
                if (C0281.m2955046B(C0259.this.f99404110411, EnumC0311.f1221042B042B, false, 2, null)) {
                    str3 = this.f998041C041C041C041C;
                    if (str3 == null) {
                        str3 = "deviceToken";
                    }
                    arrayList.add(new ApplicationObject("inauthenticate_enrollment", new InAuthenticateAppObjData((String) null, str3, (String) null, (String) null, (String) null, (String) null, 61, (DefaultConstructorMarker) null)));
                }
                List list3 = arrayList;
                C0259 c02511 = C0259.this;
                int iM28520468046804618 = m2852046804680468();
                int iM28530468046804612 = (iM28520468046804618 * (m2853046804680468() + iM28520468046804618)) % m2854046804680468();
                this.f1000041C041C041C = null;
                this.f996041C041C041C041C = null;
                this.f1002041C041C = null;
                this.f999041C041C041C = 3;
                objM2834046404640464 = C0259.m2834046404640464(c02511, null, list3, null, null, null, this, 29, null);
                if (objM2834046404640464 != coroutine_suspended) {
                    return objM2834046404640464;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ѤѤѤ046404640464Ѥ, reason: contains not printable characters */
        public final Object m2856046404640464(CoroutineScope coroutineScope, Continuation<? super Payload> continuation) {
            int iM2852046804680468 = m2852046804680468();
            int iM2853046804680468 = (iM2852046804680468 * (m2853046804680468() + iM2852046804680468)) % m2854046804680468();
            C0261 c0261Create = create(coroutineScope, continuation);
            int iM2852046804680469 = m2852046804680468();
            if ((iM2852046804680469 * (m2853046804680468() + iM2852046804680469)) % m2854046804680468() != 0) {
                int iM28520468046804610 = ((m2852046804680468() + m2853046804680468()) * m2852046804680468()) % m2854046804680468();
                m285504680468();
            }
            return c0261Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πλππλλπ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore", f = "OpaqueObjectCore.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {340, 346, 355, 392, 396}, m = "generateLogPayload", n = {"this", "snapshots", "customLog", "transactionId", "instructionSetImpact", "appObjects", "includeAndroidMessageDigest", "this", "snapshots", "customLog", "transactionId", "instructionSetImpact", "appObjects", "idData", "amdDeferred", "includeAndroidMessageDigest", "logTimerStart", "this", "snapshots", "customLog", "transactionId", "instructionSetImpact", "appObjects", "idData", "amdDeferred", "includeAndroidMessageDigest", "logTimerStart", "this", "transactionId", "instructionSetImpact", "appObjects", "localLogConfig"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class C0263 extends ContinuationImpl {

        /* JADX INFO: renamed from: Б04110411041104110411Б, reason: contains not printable characters */
        public boolean f100504110411041104110411;

        /* JADX INFO: renamed from: Б041104110411Б0411Б, reason: contains not printable characters */
        public Object f10060411041104110411;

        /* JADX INFO: renamed from: Б04110411Б04110411Б, reason: contains not printable characters */
        public Object f10070411041104110411;

        /* JADX INFO: renamed from: Б04110411БББ0411, reason: contains not printable characters */
        public int f1008041104110411;

        /* JADX INFO: renamed from: Б0411Б041104110411Б, reason: contains not printable characters */
        public Object f10090411041104110411;

        /* JADX INFO: renamed from: Б0411ББ04110411Б, reason: contains not printable characters */
        public Object f1010041104110411;

        /* JADX INFO: renamed from: Б0411ББББ0411, reason: contains not printable characters */
        public /* synthetic */ Object f101104110411;

        /* JADX INFO: renamed from: ББ0411041104110411Б, reason: contains not printable characters */
        public Object f10120411041104110411;

        /* JADX INFO: renamed from: ББ0411Б04110411Б, reason: contains not printable characters */
        public Object f1013041104110411;

        /* JADX INFO: renamed from: БББ041104110411Б, reason: contains not printable characters */
        public Object f1015041104110411;

        /* JADX INFO: renamed from: ББББ04110411Б, reason: contains not printable characters */
        public Object f101604110411;

        /* JADX INFO: renamed from: ББББББ0411, reason: contains not printable characters */
        public long f10170411;

        public C0263(Continuation<? super C0263> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: ш04480448шш0448ш, reason: contains not printable characters */
        public static int m2862044804480448() {
            return 69;
        }

        /* JADX INFO: renamed from: ш0448ш0448ш0448ш, reason: contains not printable characters */
        public static int m2863044804480448() {
            return 2;
        }

        /* JADX INFO: renamed from: шш04480448ш0448ш, reason: contains not printable characters */
        public static int m2864044804480448() {
            return 0;
        }

        /* JADX INFO: renamed from: шшш0448ш0448ш, reason: contains not printable characters */
        public static int m286504480448() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f101104110411 = obj;
            int iM2862044804480448 = ((m2862044804480448() + m286504480448()) * m2862044804480448()) % m2863044804480448();
            m2864044804480448();
            this.f1008041104110411 |= Integer.MIN_VALUE;
            C0259 c0259 = C0259.this;
            int iM2862044804480449 = m2862044804480448();
            int iM286504480448 = (iM2862044804480449 * (m286504480448() + iM2862044804480449)) % m2863044804480448();
            return c0259.m2847046404640464(null, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/models/Payload;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2", f = "OpaqueObjectCore.kt", i = {0, 0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7}, l = {553, 561, 603, 605, 606, 607, 623, 630}, m = "invokeSuspend", n = {"$this$coroutineScope", "appObjects", "$this$coroutineScope", "$this$coroutineScope", "bodyDigest", "ivEncoded", "encryptedBody", "encryptedAesKey", "headerDataAntiReplay", "pubKeyEncoded", "gzip", "$this$coroutineScope", "bodyDigest", "ivEncoded", "encryptedBody", "headerDataAntiReplay", "gzip", "$this$coroutineScope", "bodyDigest", "encryptedBody", "headerDataAntiReplay", "gzip", "$this$coroutineScope", "encryptedBody", "headerDataAntiReplay", "gzip", "encryptedBody", "headerDigest", "signature", "gzip", "payloadHeader", "payloadIntegrity"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1"})
    public static final class C0264 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Payload>, Object> {

        /* JADX INFO: renamed from: Б041104110411Б04110411, reason: contains not printable characters */
        public Object f101804110411041104110411;

        /* JADX INFO: renamed from: Б04110411Б041104110411, reason: contains not printable characters */
        public Object f101904110411041104110411;

        /* JADX INFO: renamed from: Б0411Б0411041104110411, reason: contains not printable characters */
        public Object f102004110411041104110411;

        /* JADX INFO: renamed from: Б0411ББ041104110411, reason: contains not printable characters */
        public Object f10210411041104110411;

        /* JADX INFO: renamed from: ББ04110411041104110411, reason: contains not printable characters */
        public boolean f102204110411041104110411;

        /* JADX INFO: renamed from: ББ04110411Б04110411, reason: contains not printable characters */
        public Object f10230411041104110411;

        /* JADX INFO: renamed from: ББ0411Б041104110411, reason: contains not printable characters */
        public Object f10240411041104110411;

        /* JADX INFO: renamed from: БББ0411041104110411, reason: contains not printable characters */
        public Object f10250411041104110411;

        /* JADX INFO: renamed from: ББББ041104110411, reason: contains not printable characters */
        public Object f1026041104110411;

        /* JADX INFO: renamed from: М041C041C041CМММ, reason: contains not printable characters */
        public final /* synthetic */ String f1027041C041C041C;

        /* JADX INFO: renamed from: М041C041CММММ, reason: contains not printable characters */
        private /* synthetic */ Object f1028041C041C;

        /* JADX INFO: renamed from: М041CМ041CМММ, reason: contains not printable characters */
        public final /* synthetic */ List<IApplicationObject> f1029041C041C;

        /* JADX INFO: renamed from: М041CММ041CММ, reason: contains not printable characters */
        public final /* synthetic */ List<String> f1030041C041C;

        /* JADX INFO: renamed from: М041CМММММ, reason: contains not printable characters */
        public int f1031041C;

        /* JADX INFO: renamed from: ММ041C041CМММ, reason: contains not printable characters */
        public final /* synthetic */ C0259 f1032041C041C;

        /* JADX INFO: renamed from: ММ041CММММ, reason: contains not printable characters */
        public int f1033041C;

        /* JADX INFO: renamed from: МММ041CМММ, reason: contains not printable characters */
        public final /* synthetic */ IApplicationObject f1034041C;

        /* JADX INFO: renamed from: ММММ041CММ, reason: contains not printable characters */
        public final /* synthetic */ DisabledLogs f1035041C;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ$πλλλλλπ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$bodyDigest$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0265 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: М041C041CМ041CММ, reason: contains not printable characters */
            public final /* synthetic */ byte[] f1036041C041C041C;

            /* JADX INFO: renamed from: ММ041CМ041CММ, reason: contains not printable characters */
            public int f1037041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0265(byte[] bArr, Continuation<? super C0265> continuation) {
                super(2, continuation);
                this.f1036041C041C041C = bArr;
            }

            /* JADX INFO: renamed from: ш0448044804480448ш0448, reason: contains not printable characters */
            public static int m287104480448044804480448() {
                return 1;
            }

            /* JADX INFO: renamed from: ш0448ш04480448ш0448, reason: contains not printable characters */
            public static int m28720448044804480448() {
                return 96;
            }

            /* JADX INFO: renamed from: шш044804480448ш0448, reason: contains not printable characters */
            public static int m28730448044804480448() {
                return 0;
            }

            /* JADX INFO: renamed from: шшшшш04480448, reason: contains not printable characters */
            public static int m287404480448() {
                return 2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0265 c0265 = new C0265(this.f1036041C041C041C, continuation);
                int iM28720448044804480448 = m28720448044804480448();
                int iM287104480448044804480448 = (iM28720448044804480448 * (m287104480448044804480448() + iM28720448044804480448)) % m287404480448();
                return c0265;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation<? super String> continuation = (Continuation) obj2;
                int iM28720448044804480448 = m28720448044804480448();
                int iM287104480448044804480448 = m287104480448044804480448();
                int iM28720448044804480449 = ((m28720448044804480448() + m287104480448044804480448()) * m28720448044804480448()) % m287404480448();
                m28730448044804480448();
                if (((iM28720448044804480448 + iM287104480448044804480448) * m28720448044804480448()) % m287404480448() != m28730448044804480448()) {
                    int iM287204480448044804410 = m28720448044804480448();
                    int iM287104480448044804480449 = (iM287204480448044804410 * (m287104480448044804480448() + iM287204480448044804410)) % m287404480448();
                }
                return m287504640464(coroutineScope, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1037041C041C == 0) {
                    ResultKt.throwOnFailure(obj);
                    int iM28720448044804480448 = m28720448044804480448();
                    int iM287104480448044804480448 = (iM28720448044804480448 * (m287104480448044804480448() + iM28720448044804480448)) % m287404480448();
                    return C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(this.f1036041C041C041C));
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                if (((m28720448044804480448() + m287104480448044804480448()) * m28720448044804480448()) % m287404480448() == m28730448044804480448()) {
                    throw illegalStateException;
                }
                int iM28720448044804480449 = ((m28720448044804480448() + m287104480448044804480448()) * m28720448044804480448()) % m287404480448();
                m28730448044804480448();
                throw illegalStateException;
            }

            /* JADX INFO: renamed from: ѤѤѤ0464Ѥ0464Ѥ, reason: contains not printable characters */
            public final Object m287504640464(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                int iM28720448044804480448 = m28720448044804480448();
                int iM287104480448044804480448 = (iM28720448044804480448 * (m287104480448044804480448() + iM28720448044804480448)) % m287404480448();
                C0265 c0265Create = create(coroutineScope, continuation);
                if (((m28720448044804480448() + m287104480448044804480448()) * m28720448044804480448()) % m287404480448() != m28730448044804480448()) {
                    int iM28720448044804480449 = m28720448044804480448();
                    int iM287104480448044804480449 = (iM28720448044804480449 * (m287104480448044804480448() + iM28720448044804480449)) % m287404480448();
                }
                return c0265Create.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ$πλλπππλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$ivEncoded$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0266 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: М041C041CММ041CМ, reason: contains not printable characters */
            public int f1038041C041C041C;

            /* JADX INFO: renamed from: МММ041CМ041CМ, reason: contains not printable characters */
            public final /* synthetic */ C0300 f1039041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0266(C0300 c0300, Continuation<? super C0266> continuation) {
                super(2, continuation);
                this.f1039041C041C = c0300;
            }

            /* JADX INFO: renamed from: Ѩ04680468Ѩ0468ѨѨ, reason: contains not printable characters */
            public static int m2876046804680468() {
                return 26;
            }

            /* JADX INFO: renamed from: Ѩ0468Ѩ04680468ѨѨ, reason: contains not printable characters */
            public static int m2877046804680468() {
                return 1;
            }

            /* JADX INFO: renamed from: ѨѨ046804680468ѨѨ, reason: contains not printable characters */
            public static int m2878046804680468() {
                return 2;
            }

            /* JADX INFO: renamed from: ѨѨѨ04680468ѨѨ, reason: contains not printable characters */
            public static int m287904680468() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0266 c0266 = new C0266(this.f1039041C041C, continuation);
                int iM2876046804680468 = m2876046804680468();
                int iM2877046804680468 = (iM2876046804680468 * (m2877046804680468() + iM2876046804680468)) % m2878046804680468();
                int iM2876046804680469 = m2876046804680468();
                int iM2877046804680469 = (iM2876046804680469 * (m2877046804680468() + iM2876046804680469)) % m2878046804680468();
                return c0266;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                if (((m2876046804680468() + m2877046804680468()) * m2876046804680468()) % m2878046804680468() != m287904680468()) {
                    int iM2876046804680468 = m2876046804680468();
                    int iM2877046804680468 = (iM2876046804680468 * (m2877046804680468() + iM2876046804680468)) % m2878046804680468();
                }
                return m288004640464((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                int iM2876046804680468 = ((m2876046804680468() + m2877046804680468()) * m2876046804680468()) % m2878046804680468();
                m287904680468();
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1038041C041C041C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                byte[] bArrM3048046B046B046B = this.f1039041C041C.m3048046B046B046B();
                int iM2876046804680469 = ((m2876046804680468() + m2877046804680468()) * m2876046804680468()) % m2878046804680468();
                m287904680468();
                return C0452.m3788043B043B043B(bArrM3048046B046B046B);
            }

            /* JADX INFO: renamed from: ѤѤѤѤ04640464Ѥ, reason: contains not printable characters */
            public final Object m288004640464(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                int iM2876046804680468 = m2876046804680468();
                if ((iM2876046804680468 * (m2877046804680468() + iM2876046804680468)) % m2878046804680468() != 0) {
                    int iM2876046804680469 = m2876046804680468();
                    int iM2877046804680468 = (iM2876046804680469 * (m2877046804680468() + iM2876046804680469)) % m2878046804680468();
                }
                C0266 c0266Create = create(coroutineScope, continuation);
                int iM28760468046804610 = ((m2876046804680468() + m2877046804680468()) * m2876046804680468()) % m2878046804680468();
                m287904680468();
                return c0266Create.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ$πλππππλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$encryptedBody$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0267 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: М041C041C041C041CММ, reason: contains not printable characters */
            public int f1040041C041C041C041C;

            /* JADX INFO: renamed from: МММММ041CМ, reason: contains not printable characters */
            public final /* synthetic */ C0300 f1041041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0267(C0300 c0300, Continuation<? super C0267> continuation) {
                super(2, continuation);
                this.f1041041C = c0300;
            }

            /* JADX INFO: renamed from: ш044804480448ш04480448, reason: contains not printable characters */
            public static int m288104480448044804480448() {
                return 2;
            }

            /* JADX INFO: renamed from: ш0448ш0448ш04480448, reason: contains not printable characters */
            public static int m28820448044804480448() {
                return 10;
            }

            /* JADX INFO: renamed from: шш04480448ш04480448, reason: contains not printable characters */
            public static int m28830448044804480448() {
                return 1;
            }

            /* JADX INFO: renamed from: шшшш044804480448, reason: contains not printable characters */
            public static int m2884044804480448() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused) {
                        int i = 4;
                        while (true) {
                            try {
                                i /= 0;
                            } catch (Exception unused2) {
                                try {
                                    throw null;
                                } catch (Exception unused3) {
                                    C0267 c0267 = new C0267(this.f1041041C, continuation);
                                    if (((m28820448044804480448() + m28830448044804480448()) * m28820448044804480448()) % m288104480448044804480448() != m2884044804480448()) {
                                        int iM28820448044804480448 = ((m28820448044804480448() + m28830448044804480448()) * m28820448044804480448()) % m288104480448044804480448();
                                        m2884044804480448();
                                    }
                                    return c0267;
                                }
                            }
                        }
                    }
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                Object objM2885046404640464 = m2885046404640464((CoroutineScope) obj, (Continuation) obj2);
                int iM28820448044804480448 = m28820448044804480448();
                if ((iM28820448044804480448 * (m28830448044804480448() + iM28820448044804480448)) % m288104480448044804480448() != 0) {
                    int iM28820448044804480449 = m28820448044804480448();
                    int iM28830448044804480448 = (iM28820448044804480449 * (m28830448044804480448() + iM28820448044804480449)) % m288104480448044804480448();
                }
                return objM2885046404640464;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1040041C041C041C041C == 0) {
                    ResultKt.throwOnFailure(obj);
                    return C0452.m3788043B043B043B(this.f1041041C.m3049046B046B());
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM28820448044804480448 = m28820448044804480448();
                int iM28830448044804480448 = (iM28820448044804480448 * (m28830448044804480448() + iM28820448044804480448)) % m288104480448044804480448();
                throw illegalStateException;
            }

            /* JADX INFO: renamed from: ѤѤ04640464Ѥ0464Ѥ, reason: contains not printable characters */
            public final Object m2885046404640464(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                int iM28820448044804480448 = ((m28820448044804480448() + m28830448044804480448()) * m28820448044804480448()) % m288104480448044804480448();
                m2884044804480448();
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ$ππλπππλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$headerDataEncoded$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0268 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: М041CМММ041CМ, reason: contains not printable characters */
            public int f1042041C041C;

            /* JADX INFO: renamed from: ММ041CММ041CМ, reason: contains not printable characters */
            public final /* synthetic */ byte[] f1043041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0268(byte[] bArr, Continuation<? super C0268> continuation) {
                super(2, continuation);
                this.f1043041C041C = bArr;
            }

            /* JADX INFO: renamed from: Ѩ046804680468ѨѨѨ, reason: contains not printable characters */
            public static int m2886046804680468() {
                return 1;
            }

            /* JADX INFO: renamed from: Ѩ0468Ѩ0468ѨѨѨ, reason: contains not printable characters */
            public static int m288704680468() {
                return 55;
            }

            /* JADX INFO: renamed from: ѨѨ04680468ѨѨѨ, reason: contains not printable characters */
            public static int m288804680468() {
                return 0;
            }

            /* JADX INFO: renamed from: ѨѨѨѨ0468ѨѨ, reason: contains not printable characters */
            public static int m28890468() {
                return 2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0268 c0268 = new C0268(this.f1043041C041C, continuation);
                if (((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468() != m288804680468()) {
                    int iM288704680468 = ((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468();
                    m288804680468();
                }
                int iM288704680469 = ((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468();
                m288804680468();
                return c0268;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM288704680468 = ((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468();
                m288804680468();
                int iM288704680469 = m288704680468();
                int iM2886046804680468 = (iM288704680469 * (m2886046804680468() + iM288704680469)) % m28890468();
                return m28900464046404640464((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1042041C041C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int i = 3;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused) {
                        try {
                            throw null;
                        } catch (Exception unused2) {
                            return C0452.m3788043B043B043B(this.f1043041C041C);
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: Ѥ046404640464Ѥ0464Ѥ, reason: contains not printable characters */
            public final Object m28900464046404640464(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                int iM288704680468 = ((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468();
                m288804680468();
                int iM288704680469 = ((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468();
                m288804680468();
                C0268 c0268Create = create(coroutineScope, continuation);
                int iM2887046804610 = ((m288704680468() + m2886046804680468()) * m288704680468()) % m28890468();
                m288804680468();
                return c0268Create.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ$πππλππλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$signingPubKey$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0269 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: М041CМ041CМ041CМ, reason: contains not printable characters */
            public int f1044041C041C041C;

            /* JADX INFO: renamed from: ММ041C041CМ041CМ, reason: contains not printable characters */
            public final /* synthetic */ C0259 f1045041C041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0269(C0259 c0259, Continuation<? super C0269> continuation) {
                super(2, continuation);
                this.f1045041C041C041C = c0259;
            }

            /* JADX INFO: renamed from: Ѩ0468046804680468ѨѨ, reason: contains not printable characters */
            public static int m28910468046804680468() {
                return 31;
            }

            /* JADX INFO: renamed from: Ѩ0468ѨѨѨ0468Ѩ, reason: contains not printable characters */
            public static int m289204680468() {
                return 1;
            }

            /* JADX INFO: renamed from: ѨѨ0468ѨѨ0468Ѩ, reason: contains not printable characters */
            public static int m289304680468() {
                return 2;
            }

            /* JADX INFO: renamed from: ѨѨѨѨѨ0468Ѩ, reason: contains not printable characters */
            public static int m28940468() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0269 c0269 = new C0269(this.f1045041C041C041C, continuation);
                int iM28910468046804680468 = m28910468046804680468();
                int iM289204680468 = m289204680468();
                int iM28910468046804680469 = ((m28910468046804680468() + m289204680468()) * m28910468046804680468()) % m289304680468();
                m28940468();
                int iM289104680468046804610 = (iM28910468046804680468 + iM289204680468) * m28910468046804680468();
                int iM289304680468 = m289304680468();
                int iM289104680468046804611 = ((m28910468046804680468() + m289204680468()) * m28910468046804680468()) % m289304680468();
                m28940468();
                int i = iM289104680468046804610 % iM289304680468;
                m28940468();
                return c0269;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM28910468046804680468 = m28910468046804680468();
                int iM289204680468 = (iM28910468046804680468 * (m289204680468() + iM28910468046804680468)) % m289304680468();
                int iM28910468046804680469 = m28910468046804680468();
                int iM289204680469 = (iM28910468046804680469 * (m289204680468() + iM28910468046804680469)) % m289304680468();
                return m2895046404640464((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1044041C041C041C == 0) {
                    ResultKt.throwOnFailure(obj);
                    return C0452.m3787043B043B043B043B(C0452.m3786043B043B043B043B043B(C0259.m2828046404640464(this.f1045041C041C041C).m31810407040704070407().m32150407040704070407()));
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM28910468046804680468 = m28910468046804680468();
                if (((m28910468046804680468() + m289204680468()) * m28910468046804680468()) % m289304680468() != m28940468()) {
                    int iM28910468046804680469 = ((m28910468046804680468() + m289204680468()) * m28910468046804680468()) % m289304680468();
                    m28940468();
                }
                int iM289204680468 = ((iM28910468046804680468 + m289204680468()) * m28910468046804680468()) % m289304680468();
                m28940468();
                throw illegalStateException;
            }

            /* JADX INFO: renamed from: Ѥ0464ѤѤ04640464Ѥ, reason: contains not printable characters */
            public final Object m2895046404640464(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                C0269 c0269Create = create(coroutineScope, continuation);
                Unit unit = Unit.INSTANCE;
                if (((m28910468046804680468() + m289204680468()) * m28910468046804680468()) % m289304680468() != m28940468()) {
                    int iM28910468046804680468 = ((m28910468046804680468() + m289204680468()) * m28910468046804680468()) % m289304680468();
                    m28940468();
                }
                return c0269Create.invokeSuspend(unit);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλλλλπ$ππππππλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$encryptedAesKey$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0270 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: М041CМ041C041CММ, reason: contains not printable characters */
            public final /* synthetic */ C0259 f1046041C041C041C;

            /* JADX INFO: renamed from: ММ041C041C041CММ, reason: contains not printable characters */
            public final /* synthetic */ SecretKey f1047041C041C041C;

            /* JADX INFO: renamed from: МММ041C041CММ, reason: contains not printable characters */
            public int f1048041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0270(C0259 c0259, SecretKey secretKey, Continuation<? super C0270> continuation) {
                super(2, continuation);
                this.f1046041C041C041C = c0259;
                this.f1047041C041C041C = secretKey;
            }

            /* JADX INFO: renamed from: ш04480448шш04480448, reason: contains not printable characters */
            public static int m28960448044804480448() {
                return 2;
            }

            /* JADX INFO: renamed from: ш0448шшш04480448, reason: contains not printable characters */
            public static int m2897044804480448() {
                return 12;
            }

            /* JADX INFO: renamed from: шш0448шш04480448, reason: contains not printable characters */
            public static int m2898044804480448() {
                return 1;
            }

            /* JADX INFO: renamed from: шшш0448ш04480448, reason: contains not printable characters */
            public static int m2899044804480448() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0270 c0270 = new C0270(this.f1046041C041C041C, this.f1047041C041C041C, continuation);
                int iM2897044804480448 = m2897044804480448();
                int iM2898044804480448 = m2898044804480448() + iM2897044804480448;
                int iM2897044804480449 = m2897044804480448();
                int iM2898044804480449 = (iM2897044804480449 * (m2898044804480448() + iM2897044804480449)) % m28960448044804480448();
                if ((iM2897044804480448 * iM2898044804480448) % m28960448044804480448() != 0) {
                    int iM28970448044804410 = ((m2897044804480448() + m2898044804480448()) * m2897044804480448()) % m28960448044804480448();
                    m2899044804480448();
                }
                return c0270;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                if (((m2897044804480448() + m2898044804480448()) * m2897044804480448()) % m28960448044804480448() != m2899044804480448()) {
                    int iM2897044804480448 = ((m2897044804480448() + m2898044804480448()) * m2897044804480448()) % m28960448044804480448();
                    m2899044804480448();
                }
                return m2900046404640464(coroutineScope, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f1048041C041C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                InterfaceC0307 interfaceC0307M2824046404640464 = C0259.m2824046404640464(this.f1046041C041C041C);
                byte[] bArrM3218040704070407 = C0259.m2828046404640464(this.f1046041C041C041C).m31810407040704070407().m3218040704070407();
                byte[] encoded = this.f1047041C041C041C.getEncoded();
                int iM2897044804480448 = m2897044804480448();
                int iM2898044804480448 = (iM2897044804480448 * (m2898044804480448() + iM2897044804480448)) % m28960448044804480448();
                Intrinsics.checkNotNullExpressionValue(encoded, "aesKey.encoded");
                return C0452.m3788043B043B043B(interfaceC0307M2824046404640464.mo3101046B046B046B(bArrM3218040704070407, encoded));
            }

            /* JADX INFO: renamed from: Ѥ0464Ѥ0464Ѥ0464Ѥ, reason: contains not printable characters */
            public final Object m2900046404640464(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                if (((m2897044804480448() + m2898044804480448()) * m2897044804480448()) % m28960448044804480448() != m2899044804480448()) {
                    int iM2897044804480448 = m2897044804480448();
                    int iM2898044804480448 = (iM2897044804480448 * (m2898044804480448() + iM2897044804480448)) % m28960448044804480448();
                }
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0264(IApplicationObject iApplicationObject, List<? extends IApplicationObject> list, C0259 c0259, String str, DisabledLogs disabledLogs, List<String> list2, Continuation<? super C0264> continuation) {
            super(2, continuation);
            this.f1034041C = iApplicationObject;
            this.f1029041C041C = list;
            this.f1032041C041C = c0259;
            this.f1027041C041C041C = str;
            this.f1035041C = disabledLogs;
            this.f1030041C041C = list2;
        }

        /* JADX INFO: renamed from: ш04480448ш0448ш0448, reason: contains not printable characters */
        public static int m28660448044804480448() {
            return 1;
        }

        /* JADX INFO: renamed from: ш0448шш0448ш0448, reason: contains not printable characters */
        public static int m2867044804480448() {
            return 68;
        }

        /* JADX INFO: renamed from: шш0448ш0448ш0448, reason: contains not printable characters */
        public static int m2868044804480448() {
            return 0;
        }

        /* JADX INFO: renamed from: шшш04480448ш0448, reason: contains not printable characters */
        public static int m2869044804480448() {
            return 2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iM2867044804480448 = m2867044804480448();
            int iM28660448044804480448 = (iM2867044804480448 * (m28660448044804480448() + iM2867044804480448)) % m2869044804480448();
            C0264 c0264 = new C0264(this.f1034041C, this.f1029041C041C, this.f1032041C041C, this.f1027041C041C041C, this.f1035041C, this.f1030041C041C, continuation);
            int iM2867044804480449 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
            m2868044804480448();
            int iM28670448044804410 = m2867044804480448();
            int iM28660448044804480449 = (iM28670448044804410 * (m28660448044804480448() + iM28670448044804410)) % m2869044804480448();
            c0264.f1028041C041C = obj;
            return c0264;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM2867044804480448 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
            m2868044804480448();
            return m2870046404640464((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x014d A[PHI: r2 r7 r8
  0x014d: PHI (r2v7 java.util.List) = (r2v3 java.util.List), (r2v19 java.util.List) binds: [B:32:0x020f, B:13:0x012a] A[DONT_GENERATE, DONT_INLINE]
  0x014d: PHI (r7v6 kotlinx.coroutines.CoroutineScope) = (r7v2 kotlinx.coroutines.CoroutineScope), (r7v14 kotlinx.coroutines.CoroutineScope) binds: [B:32:0x020f, B:13:0x012a] A[DONT_GENERATE, DONT_INLINE]
  0x014d: PHI (r8v23 java.lang.Object) = (r8v16 java.lang.Object), (r8v35 java.lang.Object) binds: [B:32:0x020f, B:13:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:36:0x0269  */
        /* JADX WARN: Code duplicated, block: B:40:0x0333  */
        /* JADX WARN: Code duplicated, block: B:44:0x035f  */
        /* JADX WARN: Code duplicated, block: B:48:0x037d  */
        /* JADX WARN: Code duplicated, block: B:52:0x03a2  */
        /* JADX WARN: Code duplicated, block: B:56:0x043d  */
        /* JADX WARN: Code duplicated, block: B:60:0x0477  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x01bd, code lost:
        
            if (r8 == r1) goto L59;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            List arrayList;
            Object objM209004230423042304230423;
            Object objM28380464;
            byte[] bytes;
            CoroutineScope coroutineScope2;
            Deferred deferredAsync$default;
            boolean z;
            Deferred deferredAsync$default2;
            Deferred deferredAsync$default3;
            Deferred deferredAsync$default4;
            HeaderDataAntiReplay headerDataAntiReplay;
            String strM3788043B043B043B;
            String[] strArr;
            int i;
            Object objAwait;
            Deferred deferred;
            boolean z2;
            Deferred deferred2;
            CoroutineScope coroutineScope3;
            Deferred deferred3;
            HeaderDataAntiReplay headerDataAntiReplay2;
            Deferred deferred4;
            String[] strArr2;
            Object objAwait2;
            Deferred deferred5;
            String str;
            Object objAwait3;
            String str2;
            HeaderDataAntiReplay headerDataAntiReplay3;
            Deferred deferred6;
            String[] strArr3;
            String str3;
            String str4;
            Object objAwait4;
            String str5;
            Deferred deferred7;
            HeaderDataAntiReplay headerDataAntiReplay4;
            String strM3788043B043B043B2;
            String strM3788043B043B043B3;
            Object objAwait5;
            String str6;
            String str7;
            PayloadHeader payloadHeader;
            PayloadIntegrity payloadIntegrity;
            Object objAwait6;
            PayloadIntegrity payloadIntegrity2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String str8 = "this as java.lang.String).getBytes(charset)";
            switch (this.f1033041C) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.f1028041C041C;
                    arrayList = new ArrayList();
                    IApplicationObject iApplicationObject = this.f1034041C;
                    if (iApplicationObject != null) {
                        arrayList.add(iApplicationObject);
                    }
                    List<IApplicationObject> list = this.f1029041C041C;
                    if (list != null && !list.isEmpty()) {
                        arrayList.addAll(this.f1029041C041C);
                        int iM2867044804480448 = m2867044804480448();
                        int iM28660448044804480448 = (iM2867044804480448 * (m28660448044804480448() + iM2867044804480448)) % m2869044804480448();
                    }
                    if (this.f1032041C041C.f99404110411.m2956046B046B(EnumC0311.f1219042B042B042B, false)) {
                        C0089 c0089M283504640464 = C0259.m283504640464(this.f1032041C041C);
                        List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.C0060.f80046304630463.m194904540454());
                        this.f1028041C041C = coroutineScope;
                        this.f10230411041104110411 = arrayList;
                        this.f1033041C = 1;
                        objM209004230423042304230423 = c0089M283504640464.m209004230423042304230423(listListOf, this);
                        break;
                    } else {
                        C0259 c0259 = this.f1032041C041C;
                        String str9 = this.f1027041C041C041C;
                        DisabledLogs disabledLogs = this.f1035041C;
                        int iM2867044804480449 = m2867044804480448();
                        int iM28660448044804480449 = (iM2867044804480449 * (m28660448044804480448() + iM2867044804480449)) % m2869044804480448();
                        List<String> list2 = this.f1030041C041C;
                        this.f1028041C041C = coroutineScope;
                        this.f10230411041104110411 = arrayList;
                        this.f1033041C = 2;
                        objM28380464 = C0259.m28380464(c0259, str9, disabledLogs, list2, this);
                        int iM28670448044804410 = m2867044804480448();
                        int iM286604480448044804410 = (iM28670448044804410 * (m28660448044804480448() + iM28670448044804410)) % m2869044804480448();
                        if (objM28380464 != coroutine_suspended) {
                            OpaqueObject opaqueObject = new OpaqueObject((String) null, arrayList, (com.inmobile.sse.models.Metadata) objM28380464, 1, (DefaultConstructorMarker) null);
                            C0487 c0487M283704640464 = C0259.m283704640464(this.f1032041C041C);
                            int iM28670448044804411 = m2867044804480448();
                            int iM286604480448044804411 = (iM28670448044804411 * (m28660448044804480448() + iM28670448044804411)) % m2869044804480448();
                            bytes = c0487M283704640464.m40000424042404240424(opaqueObject).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                            coroutineScope2 = coroutineScope;
                            deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0265(bytes, null), 3, (Object) null);
                            z = Boolean.parseBoolean(C0303.m30570467046704670467(C0259.m2831046404640464(this.f1032041C041C), EnumC0279.f1080041C041C041C, "gzipSupport", null, 4, null));
                            if (z) {
                                bytes = C0259.m28220464046404640464(this.f1032041C041C, bytes);
                            }
                            C0300 c0300Mo3093046B046B046B046B = C0259.m2824046404640464(this.f1032041C041C).mo3093046B046B046B046B(bytes);
                            deferredAsync$default2 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0266(c0300Mo3093046B046B046B046B, null), 3, (Object) null);
                            deferredAsync$default3 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0267(c0300Mo3093046B046B046B046B, null), 3, (Object) null);
                            SecretKey secretKeyM3047046B046B046B046B = c0300Mo3093046B046B046B046B.m3047046B046B046B046B();
                            Deferred deferredAsync$default5 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0269(this.f1032041C041C, null), 3, (Object) null);
                            deferredAsync$default4 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0270(this.f1032041C041C, secretKeyM3047046B046B046B046B, null), 3, (Object) null);
                            headerDataAntiReplay = new HeaderDataAntiReplay("0." + C0259.m2830046404640464(this.f1032041C041C), MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), (String) null, 4, (DefaultConstructorMarker) null);
                            byte[] encoded = C0259.m2824046404640464(this.f1032041C041C).mo3099046B046B046B046B().getEncoded();
                            int iM28670448044804412 = m2867044804480448();
                            int iM286604480448044804412 = (iM28670448044804412 * (m28660448044804480448() + iM28670448044804412)) % m2869044804480448();
                            int iM28670448044804413 = m2867044804480448();
                            int iM286604480448044804413 = (iM28670448044804413 * (m28660448044804480448() + iM28670448044804413)) % m2869044804480448();
                            Intrinsics.checkNotNullExpressionValue(encoded, "crypto.getRsaPublicKey().encoded");
                            strM3788043B043B043B = C0452.m3788043B043B043B(encoded);
                            strArr = new String[1];
                            this.f1028041C041C = coroutineScope2;
                            this.f10230411041104110411 = deferredAsync$default;
                            this.f101804110411041104110411 = deferredAsync$default2;
                            this.f1026041104110411 = deferredAsync$default3;
                            this.f10210411041104110411 = deferredAsync$default4;
                            this.f10240411041104110411 = headerDataAntiReplay;
                            this.f101904110411041104110411 = strM3788043B043B043B;
                            this.f10250411041104110411 = strArr;
                            this.f102004110411041104110411 = strArr;
                            this.f102204110411041104110411 = z;
                            i = 0;
                            this.f1031041C = 0;
                            this.f1033041C = 3;
                            objAwait = deferredAsync$default5.await(this);
                            if (objAwait != coroutine_suspended) {
                                deferred = deferredAsync$default4;
                                z2 = z;
                                deferred2 = deferredAsync$default3;
                                coroutineScope3 = coroutineScope2;
                                deferred3 = deferredAsync$default2;
                                headerDataAntiReplay2 = headerDataAntiReplay;
                                deferred4 = deferredAsync$default;
                                strArr2 = strArr;
                                strArr[i] = (String) objAwait;
                                this.f1028041C041C = coroutineScope3;
                                this.f10230411041104110411 = deferred4;
                                this.f101804110411041104110411 = deferred3;
                                this.f1026041104110411 = deferred2;
                                this.f10210411041104110411 = headerDataAntiReplay2;
                                this.f10240411041104110411 = strArr2;
                                this.f101904110411041104110411 = strM3788043B043B043B;
                                this.f10250411041104110411 = null;
                                this.f102004110411041104110411 = null;
                                this.f102204110411041104110411 = z2;
                                this.f1033041C = 4;
                                objAwait2 = deferred.await(this);
                                if (objAwait2 != coroutine_suspended) {
                                    deferred5 = deferred4;
                                    str = (String) objAwait2;
                                    this.f1028041C041C = coroutineScope3;
                                    this.f10230411041104110411 = deferred5;
                                    this.f101804110411041104110411 = deferred2;
                                    this.f1026041104110411 = headerDataAntiReplay2;
                                    this.f10210411041104110411 = strArr2;
                                    this.f10240411041104110411 = strM3788043B043B043B;
                                    this.f101904110411041104110411 = str;
                                    this.f102204110411041104110411 = z2;
                                    this.f1033041C = 5;
                                    objAwait3 = deferred3.await(this);
                                    if (objAwait3 != coroutine_suspended) {
                                        String str10 = strM3788043B043B043B;
                                        str2 = str;
                                        headerDataAntiReplay3 = headerDataAntiReplay2;
                                        deferred6 = deferred2;
                                        strArr3 = strArr2;
                                        str3 = str10;
                                        str4 = (String) objAwait3;
                                        this.f1028041C041C = coroutineScope3;
                                        this.f10230411041104110411 = deferred6;
                                        this.f101804110411041104110411 = headerDataAntiReplay3;
                                        this.f1026041104110411 = strArr3;
                                        this.f10210411041104110411 = str3;
                                        this.f10240411041104110411 = str2;
                                        this.f101904110411041104110411 = str4;
                                        this.f102204110411041104110411 = z2;
                                        this.f1033041C = 6;
                                        objAwait4 = deferred5.await(this);
                                        if (objAwait4 != coroutine_suspended) {
                                            str5 = str4;
                                            deferred7 = deferred6;
                                            headerDataAntiReplay4 = headerDataAntiReplay3;
                                            CoroutineScope coroutineScope4 = coroutineScope3;
                                            HeaderDataCrypto headerDataCrypto = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                                            int iM28670448044804414 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                            m2868044804480448();
                                            String strM40000424042404240424 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto));
                                            Charset charset = Charsets.UTF_8;
                                            byte[] bytes2 = strM40000424042404240424.getBytes(charset);
                                            String str11 = str8;
                                            Intrinsics.checkNotNullExpressionValue(bytes2, str11);
                                            Deferred deferredAsync$default6 = BuildersKt.async$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes2, null), 3, (Object) null);
                                            strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes2));
                                            InterfaceC0307 interfaceC0307M2824046404640464 = C0259.m2824046404640464(this.f1032041C041C);
                                            byte[] bytes3 = strM3788043B043B043B2.getBytes(charset);
                                            Intrinsics.checkNotNullExpressionValue(bytes3, str11);
                                            strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M2824046404640464.mo3091046B046B046B046B046B(bytes3));
                                            this.f1028041C041C = deferred7;
                                            this.f10230411041104110411 = strM3788043B043B043B2;
                                            this.f101804110411041104110411 = strM3788043B043B043B3;
                                            this.f1026041104110411 = null;
                                            this.f10210411041104110411 = null;
                                            this.f10240411041104110411 = null;
                                            this.f101904110411041104110411 = null;
                                            this.f102204110411041104110411 = z2;
                                            this.f1033041C = 7;
                                            objAwait5 = deferredAsync$default6.await(this);
                                            if (objAwait5 != coroutine_suspended) {
                                                str6 = strM3788043B043B043B3;
                                                str7 = strM3788043B043B043B2;
                                                payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                                                payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                                                this.f1028041C041C = payloadHeader;
                                                int iM28670448044804415 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                                m2868044804480448();
                                                this.f10230411041104110411 = payloadIntegrity;
                                                this.f101804110411041104110411 = null;
                                                this.f1033041C = 8;
                                                objAwait6 = deferred7.await(this);
                                                if (objAwait6 != coroutine_suspended) {
                                                    payloadIntegrity2 = payloadIntegrity;
                                                    return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    arrayList = (List) this.f10230411041104110411;
                    coroutineScope = (CoroutineScope) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    objM209004230423042304230423 = obj;
                    arrayList.add(new GdisApplicationObject("gdis", new GdisAppObjData((String) ((C0076) objM209004230423042304230423).m2032045404540454(C0058.C0060.f80046304630463.m194904540454()))));
                    C0259 c02510 = this.f1032041C041C;
                    String str12 = this.f1027041C041C041C;
                    DisabledLogs disabledLogs2 = this.f1035041C;
                    int iM28670448044804416 = m2867044804480448();
                    int iM286604480448044804414 = (iM28670448044804416 * (m28660448044804480448() + iM28670448044804416)) % m2869044804480448();
                    List<String> list3 = this.f1030041C041C;
                    this.f1028041C041C = coroutineScope;
                    this.f10230411041104110411 = arrayList;
                    this.f1033041C = 2;
                    objM28380464 = C0259.m28380464(c02510, str12, disabledLogs2, list3, this);
                    int iM28670448044804417 = m2867044804480448();
                    int iM286604480448044804415 = (iM28670448044804417 * (m28660448044804480448() + iM28670448044804417)) % m2869044804480448();
                    if (objM28380464 != coroutine_suspended) {
                        OpaqueObject opaqueObject2 = new OpaqueObject((String) null, arrayList, (com.inmobile.sse.models.Metadata) objM28380464, 1, (DefaultConstructorMarker) null);
                        C0487 c0487M283704640465 = C0259.m283704640464(this.f1032041C041C);
                        int iM28670448044804418 = m2867044804480448();
                        int iM286604480448044804416 = (iM28670448044804418 * (m28660448044804480448() + iM28670448044804418)) % m2869044804480448();
                        bytes = c0487M283704640465.m40000424042404240424(opaqueObject2).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                        coroutineScope2 = coroutineScope;
                        deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0265(bytes, null), 3, (Object) null);
                        z = Boolean.parseBoolean(C0303.m30570467046704670467(C0259.m2831046404640464(this.f1032041C041C), EnumC0279.f1080041C041C041C, "gzipSupport", null, 4, null));
                        if (z) {
                            bytes = C0259.m28220464046404640464(this.f1032041C041C, bytes);
                        }
                        C0300 c0300Mo3093046B046B046B046B2 = C0259.m2824046404640464(this.f1032041C041C).mo3093046B046B046B046B(bytes);
                        deferredAsync$default2 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0266(c0300Mo3093046B046B046B046B2, null), 3, (Object) null);
                        deferredAsync$default3 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0267(c0300Mo3093046B046B046B046B2, null), 3, (Object) null);
                        SecretKey secretKeyM3047046B046B046B046B2 = c0300Mo3093046B046B046B046B2.m3047046B046B046B046B();
                        Deferred deferredAsync$default7 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0269(this.f1032041C041C, null), 3, (Object) null);
                        deferredAsync$default4 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0270(this.f1032041C041C, secretKeyM3047046B046B046B046B2, null), 3, (Object) null);
                        headerDataAntiReplay = new HeaderDataAntiReplay("0." + C0259.m2830046404640464(this.f1032041C041C), MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), (String) null, 4, (DefaultConstructorMarker) null);
                        byte[] encoded2 = C0259.m2824046404640464(this.f1032041C041C).mo3099046B046B046B046B().getEncoded();
                        int iM28670448044804419 = m2867044804480448();
                        int iM286604480448044804417 = (iM28670448044804419 * (m28660448044804480448() + iM28670448044804419)) % m2869044804480448();
                        int iM286704480448044110 = m2867044804480448();
                        int iM286604480448044804418 = (iM286704480448044110 * (m28660448044804480448() + iM286704480448044110)) % m2869044804480448();
                        Intrinsics.checkNotNullExpressionValue(encoded2, "crypto.getRsaPublicKey().encoded");
                        strM3788043B043B043B = C0452.m3788043B043B043B(encoded2);
                        strArr = new String[1];
                        this.f1028041C041C = coroutineScope2;
                        this.f10230411041104110411 = deferredAsync$default;
                        this.f101804110411041104110411 = deferredAsync$default2;
                        this.f1026041104110411 = deferredAsync$default3;
                        this.f10210411041104110411 = deferredAsync$default4;
                        this.f10240411041104110411 = headerDataAntiReplay;
                        this.f101904110411041104110411 = strM3788043B043B043B;
                        this.f10250411041104110411 = strArr;
                        this.f102004110411041104110411 = strArr;
                        this.f102204110411041104110411 = z;
                        i = 0;
                        this.f1031041C = 0;
                        this.f1033041C = 3;
                        objAwait = deferredAsync$default7.await(this);
                        if (objAwait != coroutine_suspended) {
                            deferred = deferredAsync$default4;
                            z2 = z;
                            deferred2 = deferredAsync$default3;
                            coroutineScope3 = coroutineScope2;
                            deferred3 = deferredAsync$default2;
                            headerDataAntiReplay2 = headerDataAntiReplay;
                            deferred4 = deferredAsync$default;
                            strArr2 = strArr;
                            strArr[i] = (String) objAwait;
                            this.f1028041C041C = coroutineScope3;
                            this.f10230411041104110411 = deferred4;
                            this.f101804110411041104110411 = deferred3;
                            this.f1026041104110411 = deferred2;
                            this.f10210411041104110411 = headerDataAntiReplay2;
                            this.f10240411041104110411 = strArr2;
                            this.f101904110411041104110411 = strM3788043B043B043B;
                            this.f10250411041104110411 = null;
                            this.f102004110411041104110411 = null;
                            this.f102204110411041104110411 = z2;
                            this.f1033041C = 4;
                            objAwait2 = deferred.await(this);
                            if (objAwait2 != coroutine_suspended) {
                                deferred5 = deferred4;
                                str = (String) objAwait2;
                                this.f1028041C041C = coroutineScope3;
                                this.f10230411041104110411 = deferred5;
                                this.f101804110411041104110411 = deferred2;
                                this.f1026041104110411 = headerDataAntiReplay2;
                                this.f10210411041104110411 = strArr2;
                                this.f10240411041104110411 = strM3788043B043B043B;
                                this.f101904110411041104110411 = str;
                                this.f102204110411041104110411 = z2;
                                this.f1033041C = 5;
                                objAwait3 = deferred3.await(this);
                                if (objAwait3 != coroutine_suspended) {
                                    String str13 = strM3788043B043B043B;
                                    str2 = str;
                                    headerDataAntiReplay3 = headerDataAntiReplay2;
                                    deferred6 = deferred2;
                                    strArr3 = strArr2;
                                    str3 = str13;
                                    str4 = (String) objAwait3;
                                    this.f1028041C041C = coroutineScope3;
                                    this.f10230411041104110411 = deferred6;
                                    this.f101804110411041104110411 = headerDataAntiReplay3;
                                    this.f1026041104110411 = strArr3;
                                    this.f10210411041104110411 = str3;
                                    this.f10240411041104110411 = str2;
                                    this.f101904110411041104110411 = str4;
                                    this.f102204110411041104110411 = z2;
                                    this.f1033041C = 6;
                                    objAwait4 = deferred5.await(this);
                                    if (objAwait4 != coroutine_suspended) {
                                        str5 = str4;
                                        deferred7 = deferred6;
                                        headerDataAntiReplay4 = headerDataAntiReplay3;
                                        CoroutineScope coroutineScope5 = coroutineScope3;
                                        HeaderDataCrypto headerDataCrypto2 = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                                        int iM286704480448044111 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                        m2868044804480448();
                                        String strM40000424042404240425 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto2));
                                        Charset charset2 = Charsets.UTF_8;
                                        byte[] bytes4 = strM40000424042404240425.getBytes(charset2);
                                        String str14 = str8;
                                        Intrinsics.checkNotNullExpressionValue(bytes4, str14);
                                        Deferred deferredAsync$default8 = BuildersKt.async$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes4, null), 3, (Object) null);
                                        strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes4));
                                        InterfaceC0307 interfaceC0307M2824046404640465 = C0259.m2824046404640464(this.f1032041C041C);
                                        byte[] bytes5 = strM3788043B043B043B2.getBytes(charset2);
                                        Intrinsics.checkNotNullExpressionValue(bytes5, str14);
                                        strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M2824046404640465.mo3091046B046B046B046B046B(bytes5));
                                        this.f1028041C041C = deferred7;
                                        this.f10230411041104110411 = strM3788043B043B043B2;
                                        this.f101804110411041104110411 = strM3788043B043B043B3;
                                        this.f1026041104110411 = null;
                                        this.f10210411041104110411 = null;
                                        this.f10240411041104110411 = null;
                                        this.f101904110411041104110411 = null;
                                        this.f102204110411041104110411 = z2;
                                        this.f1033041C = 7;
                                        objAwait5 = deferredAsync$default8.await(this);
                                        if (objAwait5 != coroutine_suspended) {
                                            str6 = strM3788043B043B043B3;
                                            str7 = strM3788043B043B043B2;
                                            payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                                            payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                                            this.f1028041C041C = payloadHeader;
                                            int iM286704480448044112 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                            m2868044804480448();
                                            this.f10230411041104110411 = payloadIntegrity;
                                            this.f101804110411041104110411 = null;
                                            this.f1033041C = 8;
                                            objAwait6 = deferred7.await(this);
                                            if (objAwait6 != coroutine_suspended) {
                                                payloadIntegrity2 = payloadIntegrity;
                                                return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    arrayList = (List) this.f10230411041104110411;
                    int iM28670448044804420 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                    m2868044804480448();
                    coroutineScope = (CoroutineScope) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    objM28380464 = obj;
                    OpaqueObject opaqueObject3 = new OpaqueObject((String) null, arrayList, (com.inmobile.sse.models.Metadata) objM28380464, 1, (DefaultConstructorMarker) null);
                    C0487 c0487M283704640466 = C0259.m283704640464(this.f1032041C041C);
                    int iM286704480448044113 = m2867044804480448();
                    int iM286604480448044804419 = (iM286704480448044113 * (m28660448044804480448() + iM286704480448044113)) % m2869044804480448();
                    bytes = c0487M283704640466.m40000424042404240424(opaqueObject3).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    coroutineScope2 = coroutineScope;
                    deferredAsync$default = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0265(bytes, null), 3, (Object) null);
                    z = Boolean.parseBoolean(C0303.m30570467046704670467(C0259.m2831046404640464(this.f1032041C041C), EnumC0279.f1080041C041C041C, "gzipSupport", null, 4, null));
                    if (z) {
                        bytes = C0259.m28220464046404640464(this.f1032041C041C, bytes);
                    }
                    C0300 c0300Mo3093046B046B046B046B3 = C0259.m2824046404640464(this.f1032041C041C).mo3093046B046B046B046B(bytes);
                    deferredAsync$default2 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0266(c0300Mo3093046B046B046B046B3, null), 3, (Object) null);
                    deferredAsync$default3 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0267(c0300Mo3093046B046B046B046B3, null), 3, (Object) null);
                    SecretKey secretKeyM3047046B046B046B046B3 = c0300Mo3093046B046B046B046B3.m3047046B046B046B046B();
                    Deferred deferredAsync$default9 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0269(this.f1032041C041C, null), 3, (Object) null);
                    deferredAsync$default4 = BuildersKt.async$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new C0270(this.f1032041C041C, secretKeyM3047046B046B046B046B3, null), 3, (Object) null);
                    headerDataAntiReplay = new HeaderDataAntiReplay("0." + C0259.m2830046404640464(this.f1032041C041C), MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), (String) null, 4, (DefaultConstructorMarker) null);
                    byte[] encoded3 = C0259.m2824046404640464(this.f1032041C041C).mo3099046B046B046B046B().getEncoded();
                    int iM286704480448044114 = m2867044804480448();
                    int iM2866044804480448044110 = (iM286704480448044114 * (m28660448044804480448() + iM286704480448044114)) % m2869044804480448();
                    int iM286704480448044115 = m2867044804480448();
                    int iM2866044804480448044111 = (iM286704480448044115 * (m28660448044804480448() + iM286704480448044115)) % m2869044804480448();
                    Intrinsics.checkNotNullExpressionValue(encoded3, "crypto.getRsaPublicKey().encoded");
                    strM3788043B043B043B = C0452.m3788043B043B043B(encoded3);
                    strArr = new String[1];
                    this.f1028041C041C = coroutineScope2;
                    this.f10230411041104110411 = deferredAsync$default;
                    this.f101804110411041104110411 = deferredAsync$default2;
                    this.f1026041104110411 = deferredAsync$default3;
                    this.f10210411041104110411 = deferredAsync$default4;
                    this.f10240411041104110411 = headerDataAntiReplay;
                    this.f101904110411041104110411 = strM3788043B043B043B;
                    this.f10250411041104110411 = strArr;
                    this.f102004110411041104110411 = strArr;
                    this.f102204110411041104110411 = z;
                    i = 0;
                    this.f1031041C = 0;
                    this.f1033041C = 3;
                    objAwait = deferredAsync$default9.await(this);
                    if (objAwait != coroutine_suspended) {
                        deferred = deferredAsync$default4;
                        z2 = z;
                        deferred2 = deferredAsync$default3;
                        coroutineScope3 = coroutineScope2;
                        deferred3 = deferredAsync$default2;
                        headerDataAntiReplay2 = headerDataAntiReplay;
                        deferred4 = deferredAsync$default;
                        strArr2 = strArr;
                        strArr[i] = (String) objAwait;
                        this.f1028041C041C = coroutineScope3;
                        this.f10230411041104110411 = deferred4;
                        this.f101804110411041104110411 = deferred3;
                        this.f1026041104110411 = deferred2;
                        this.f10210411041104110411 = headerDataAntiReplay2;
                        this.f10240411041104110411 = strArr2;
                        this.f101904110411041104110411 = strM3788043B043B043B;
                        this.f10250411041104110411 = null;
                        this.f102004110411041104110411 = null;
                        this.f102204110411041104110411 = z2;
                        this.f1033041C = 4;
                        objAwait2 = deferred.await(this);
                        if (objAwait2 != coroutine_suspended) {
                            deferred5 = deferred4;
                            str = (String) objAwait2;
                            this.f1028041C041C = coroutineScope3;
                            this.f10230411041104110411 = deferred5;
                            this.f101804110411041104110411 = deferred2;
                            this.f1026041104110411 = headerDataAntiReplay2;
                            this.f10210411041104110411 = strArr2;
                            this.f10240411041104110411 = strM3788043B043B043B;
                            this.f101904110411041104110411 = str;
                            this.f102204110411041104110411 = z2;
                            this.f1033041C = 5;
                            objAwait3 = deferred3.await(this);
                            if (objAwait3 != coroutine_suspended) {
                                String str15 = strM3788043B043B043B;
                                str2 = str;
                                headerDataAntiReplay3 = headerDataAntiReplay2;
                                deferred6 = deferred2;
                                strArr3 = strArr2;
                                str3 = str15;
                                str4 = (String) objAwait3;
                                this.f1028041C041C = coroutineScope3;
                                this.f10230411041104110411 = deferred6;
                                this.f101804110411041104110411 = headerDataAntiReplay3;
                                this.f1026041104110411 = strArr3;
                                this.f10210411041104110411 = str3;
                                this.f10240411041104110411 = str2;
                                this.f101904110411041104110411 = str4;
                                this.f102204110411041104110411 = z2;
                                this.f1033041C = 6;
                                objAwait4 = deferred5.await(this);
                                if (objAwait4 != coroutine_suspended) {
                                    str5 = str4;
                                    deferred7 = deferred6;
                                    headerDataAntiReplay4 = headerDataAntiReplay3;
                                    CoroutineScope coroutineScope6 = coroutineScope3;
                                    HeaderDataCrypto headerDataCrypto3 = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                                    int iM286704480448044116 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                    m2868044804480448();
                                    String strM40000424042404240426 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto3));
                                    Charset charset3 = Charsets.UTF_8;
                                    byte[] bytes6 = strM40000424042404240426.getBytes(charset3);
                                    String str16 = str8;
                                    Intrinsics.checkNotNullExpressionValue(bytes6, str16);
                                    Deferred deferredAsync$default10 = BuildersKt.async$default(coroutineScope6, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes6, null), 3, (Object) null);
                                    strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes6));
                                    InterfaceC0307 interfaceC0307M2824046404640466 = C0259.m2824046404640464(this.f1032041C041C);
                                    byte[] bytes7 = strM3788043B043B043B2.getBytes(charset3);
                                    Intrinsics.checkNotNullExpressionValue(bytes7, str16);
                                    strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M2824046404640466.mo3091046B046B046B046B046B(bytes7));
                                    this.f1028041C041C = deferred7;
                                    this.f10230411041104110411 = strM3788043B043B043B2;
                                    this.f101804110411041104110411 = strM3788043B043B043B3;
                                    this.f1026041104110411 = null;
                                    this.f10210411041104110411 = null;
                                    this.f10240411041104110411 = null;
                                    this.f101904110411041104110411 = null;
                                    this.f102204110411041104110411 = z2;
                                    this.f1033041C = 7;
                                    objAwait5 = deferredAsync$default10.await(this);
                                    if (objAwait5 != coroutine_suspended) {
                                        str6 = strM3788043B043B043B3;
                                        str7 = strM3788043B043B043B2;
                                        payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                                        payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                                        this.f1028041C041C = payloadHeader;
                                        int iM286704480448044117 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                        m2868044804480448();
                                        this.f10230411041104110411 = payloadIntegrity;
                                        this.f101804110411041104110411 = null;
                                        this.f1033041C = 8;
                                        objAwait6 = deferred7.await(this);
                                        if (objAwait6 != coroutine_suspended) {
                                            payloadIntegrity2 = payloadIntegrity;
                                            return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 3:
                    int i2 = this.f1031041C;
                    z2 = this.f102204110411041104110411;
                    strArr = (String[]) this.f102004110411041104110411;
                    int iM28670448044804421 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                    m2868044804480448();
                    strArr2 = (String[]) this.f10250411041104110411;
                    String str17 = (String) this.f101904110411041104110411;
                    headerDataAntiReplay2 = (HeaderDataAntiReplay) this.f10240411041104110411;
                    deferred = (Deferred) this.f10210411041104110411;
                    Deferred deferred8 = (Deferred) this.f1026041104110411;
                    deferred3 = (Deferred) this.f101804110411041104110411;
                    deferred4 = (Deferred) this.f10230411041104110411;
                    CoroutineScope coroutineScope7 = (CoroutineScope) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    i = i2;
                    strM3788043B043B043B = str17;
                    deferred2 = deferred8;
                    coroutineScope3 = coroutineScope7;
                    strArr[i] = (String) objAwait;
                    this.f1028041C041C = coroutineScope3;
                    this.f10230411041104110411 = deferred4;
                    this.f101804110411041104110411 = deferred3;
                    this.f1026041104110411 = deferred2;
                    this.f10210411041104110411 = headerDataAntiReplay2;
                    this.f10240411041104110411 = strArr2;
                    this.f101904110411041104110411 = strM3788043B043B043B;
                    this.f10250411041104110411 = null;
                    this.f102004110411041104110411 = null;
                    this.f102204110411041104110411 = z2;
                    this.f1033041C = 4;
                    objAwait2 = deferred.await(this);
                    if (objAwait2 != coroutine_suspended) {
                        deferred5 = deferred4;
                        str = (String) objAwait2;
                        this.f1028041C041C = coroutineScope3;
                        this.f10230411041104110411 = deferred5;
                        this.f101804110411041104110411 = deferred2;
                        this.f1026041104110411 = headerDataAntiReplay2;
                        this.f10210411041104110411 = strArr2;
                        this.f10240411041104110411 = strM3788043B043B043B;
                        this.f101904110411041104110411 = str;
                        this.f102204110411041104110411 = z2;
                        this.f1033041C = 5;
                        objAwait3 = deferred3.await(this);
                        if (objAwait3 != coroutine_suspended) {
                            String str18 = strM3788043B043B043B;
                            str2 = str;
                            headerDataAntiReplay3 = headerDataAntiReplay2;
                            deferred6 = deferred2;
                            strArr3 = strArr2;
                            str3 = str18;
                            str4 = (String) objAwait3;
                            this.f1028041C041C = coroutineScope3;
                            this.f10230411041104110411 = deferred6;
                            this.f101804110411041104110411 = headerDataAntiReplay3;
                            this.f1026041104110411 = strArr3;
                            this.f10210411041104110411 = str3;
                            this.f10240411041104110411 = str2;
                            this.f101904110411041104110411 = str4;
                            this.f102204110411041104110411 = z2;
                            this.f1033041C = 6;
                            objAwait4 = deferred5.await(this);
                            if (objAwait4 != coroutine_suspended) {
                                str5 = str4;
                                deferred7 = deferred6;
                                headerDataAntiReplay4 = headerDataAntiReplay3;
                                CoroutineScope coroutineScope8 = coroutineScope3;
                                HeaderDataCrypto headerDataCrypto4 = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                                int iM286704480448044118 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                m2868044804480448();
                                String strM40000424042404240427 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto4));
                                Charset charset4 = Charsets.UTF_8;
                                byte[] bytes8 = strM40000424042404240427.getBytes(charset4);
                                String str19 = str8;
                                Intrinsics.checkNotNullExpressionValue(bytes8, str19);
                                Deferred deferredAsync$default11 = BuildersKt.async$default(coroutineScope8, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes8, null), 3, (Object) null);
                                strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes8));
                                InterfaceC0307 interfaceC0307M2824046404640467 = C0259.m2824046404640464(this.f1032041C041C);
                                byte[] bytes9 = strM3788043B043B043B2.getBytes(charset4);
                                Intrinsics.checkNotNullExpressionValue(bytes9, str19);
                                strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M2824046404640467.mo3091046B046B046B046B046B(bytes9));
                                this.f1028041C041C = deferred7;
                                this.f10230411041104110411 = strM3788043B043B043B2;
                                this.f101804110411041104110411 = strM3788043B043B043B3;
                                this.f1026041104110411 = null;
                                this.f10210411041104110411 = null;
                                this.f10240411041104110411 = null;
                                this.f101904110411041104110411 = null;
                                this.f102204110411041104110411 = z2;
                                this.f1033041C = 7;
                                objAwait5 = deferredAsync$default11.await(this);
                                if (objAwait5 != coroutine_suspended) {
                                    str6 = strM3788043B043B043B3;
                                    str7 = strM3788043B043B043B2;
                                    payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                                    payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                                    this.f1028041C041C = payloadHeader;
                                    int iM286704480448044119 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                    m2868044804480448();
                                    this.f10230411041104110411 = payloadIntegrity;
                                    this.f101804110411041104110411 = null;
                                    this.f1033041C = 8;
                                    objAwait6 = deferred7.await(this);
                                    if (objAwait6 != coroutine_suspended) {
                                        payloadIntegrity2 = payloadIntegrity;
                                        return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    z2 = this.f102204110411041104110411;
                    String str20 = (String) this.f101904110411041104110411;
                    String[] strArr4 = (String[]) this.f10240411041104110411;
                    HeaderDataAntiReplay headerDataAntiReplay5 = (HeaderDataAntiReplay) this.f10210411041104110411;
                    deferred2 = (Deferred) this.f1026041104110411;
                    int iM28670448044804422 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                    m2868044804480448();
                    Deferred deferred9 = (Deferred) this.f101804110411041104110411;
                    deferred5 = (Deferred) this.f10230411041104110411;
                    coroutineScope3 = (CoroutineScope) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    str8 = "this as java.lang.String).getBytes(charset)";
                    deferred3 = deferred9;
                    headerDataAntiReplay2 = headerDataAntiReplay5;
                    strArr2 = strArr4;
                    strM3788043B043B043B = str20;
                    objAwait2 = obj;
                    str = (String) objAwait2;
                    this.f1028041C041C = coroutineScope3;
                    this.f10230411041104110411 = deferred5;
                    this.f101804110411041104110411 = deferred2;
                    this.f1026041104110411 = headerDataAntiReplay2;
                    this.f10210411041104110411 = strArr2;
                    this.f10240411041104110411 = strM3788043B043B043B;
                    this.f101904110411041104110411 = str;
                    this.f102204110411041104110411 = z2;
                    this.f1033041C = 5;
                    objAwait3 = deferred3.await(this);
                    if (objAwait3 != coroutine_suspended) {
                        String str110 = strM3788043B043B043B;
                        str2 = str;
                        headerDataAntiReplay3 = headerDataAntiReplay2;
                        deferred6 = deferred2;
                        strArr3 = strArr2;
                        str3 = str110;
                        str4 = (String) objAwait3;
                        this.f1028041C041C = coroutineScope3;
                        this.f10230411041104110411 = deferred6;
                        this.f101804110411041104110411 = headerDataAntiReplay3;
                        this.f1026041104110411 = strArr3;
                        this.f10210411041104110411 = str3;
                        this.f10240411041104110411 = str2;
                        this.f101904110411041104110411 = str4;
                        this.f102204110411041104110411 = z2;
                        this.f1033041C = 6;
                        objAwait4 = deferred5.await(this);
                        if (objAwait4 != coroutine_suspended) {
                            str5 = str4;
                            deferred7 = deferred6;
                            headerDataAntiReplay4 = headerDataAntiReplay3;
                            CoroutineScope coroutineScope9 = coroutineScope3;
                            HeaderDataCrypto headerDataCrypto5 = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                            int iM2867044804480441110 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                            m2868044804480448();
                            String strM40000424042404240428 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto5));
                            Charset charset5 = Charsets.UTF_8;
                            byte[] bytes10 = strM40000424042404240428.getBytes(charset5);
                            String str111 = str8;
                            Intrinsics.checkNotNullExpressionValue(bytes10, str111);
                            Deferred deferredAsync$default12 = BuildersKt.async$default(coroutineScope9, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes10, null), 3, (Object) null);
                            strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes10));
                            InterfaceC0307 interfaceC0307M2824046404640468 = C0259.m2824046404640464(this.f1032041C041C);
                            byte[] bytes11 = strM3788043B043B043B2.getBytes(charset5);
                            Intrinsics.checkNotNullExpressionValue(bytes11, str111);
                            strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M2824046404640468.mo3091046B046B046B046B046B(bytes11));
                            this.f1028041C041C = deferred7;
                            this.f10230411041104110411 = strM3788043B043B043B2;
                            this.f101804110411041104110411 = strM3788043B043B043B3;
                            this.f1026041104110411 = null;
                            this.f10210411041104110411 = null;
                            this.f10240411041104110411 = null;
                            this.f101904110411041104110411 = null;
                            this.f102204110411041104110411 = z2;
                            this.f1033041C = 7;
                            objAwait5 = deferredAsync$default12.await(this);
                            if (objAwait5 != coroutine_suspended) {
                                str6 = strM3788043B043B043B3;
                                str7 = strM3788043B043B043B2;
                                payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                                payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                                this.f1028041C041C = payloadHeader;
                                int iM2867044804480441111 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                                m2868044804480448();
                                this.f10230411041104110411 = payloadIntegrity;
                                this.f101804110411041104110411 = null;
                                this.f1033041C = 8;
                                objAwait6 = deferred7.await(this);
                                if (objAwait6 != coroutine_suspended) {
                                    payloadIntegrity2 = payloadIntegrity;
                                    return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 5:
                    z2 = this.f102204110411041104110411;
                    String str21 = (String) this.f101904110411041104110411;
                    String str22 = (String) this.f10240411041104110411;
                    String[] strArr5 = (String[]) this.f10210411041104110411;
                    HeaderDataAntiReplay headerDataAntiReplay6 = (HeaderDataAntiReplay) this.f1026041104110411;
                    deferred6 = (Deferred) this.f101804110411041104110411;
                    deferred5 = (Deferred) this.f10230411041104110411;
                    coroutineScope3 = (CoroutineScope) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    str2 = str21;
                    headerDataAntiReplay3 = headerDataAntiReplay6;
                    strArr3 = strArr5;
                    str3 = str22;
                    str8 = "this as java.lang.String).getBytes(charset)";
                    objAwait3 = obj;
                    str4 = (String) objAwait3;
                    this.f1028041C041C = coroutineScope3;
                    this.f10230411041104110411 = deferred6;
                    this.f101804110411041104110411 = headerDataAntiReplay3;
                    this.f1026041104110411 = strArr3;
                    this.f10210411041104110411 = str3;
                    this.f10240411041104110411 = str2;
                    this.f101904110411041104110411 = str4;
                    this.f102204110411041104110411 = z2;
                    this.f1033041C = 6;
                    objAwait4 = deferred5.await(this);
                    if (objAwait4 != coroutine_suspended) {
                        str5 = str4;
                        deferred7 = deferred6;
                        headerDataAntiReplay4 = headerDataAntiReplay3;
                        CoroutineScope coroutineScope10 = coroutineScope3;
                        HeaderDataCrypto headerDataCrypto6 = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                        int iM2867044804480441112 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                        m2868044804480448();
                        String strM40000424042404240429 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto6));
                        Charset charset6 = Charsets.UTF_8;
                        byte[] bytes12 = strM40000424042404240429.getBytes(charset6);
                        String str112 = str8;
                        Intrinsics.checkNotNullExpressionValue(bytes12, str112);
                        Deferred deferredAsync$default13 = BuildersKt.async$default(coroutineScope10, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes12, null), 3, (Object) null);
                        strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes12));
                        InterfaceC0307 interfaceC0307M2824046404640469 = C0259.m2824046404640464(this.f1032041C041C);
                        byte[] bytes13 = strM3788043B043B043B2.getBytes(charset6);
                        Intrinsics.checkNotNullExpressionValue(bytes13, str112);
                        strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M2824046404640469.mo3091046B046B046B046B046B(bytes13));
                        this.f1028041C041C = deferred7;
                        this.f10230411041104110411 = strM3788043B043B043B2;
                        this.f101804110411041104110411 = strM3788043B043B043B3;
                        this.f1026041104110411 = null;
                        this.f10210411041104110411 = null;
                        this.f10240411041104110411 = null;
                        this.f101904110411041104110411 = null;
                        this.f102204110411041104110411 = z2;
                        this.f1033041C = 7;
                        objAwait5 = deferredAsync$default13.await(this);
                        if (objAwait5 != coroutine_suspended) {
                            str6 = strM3788043B043B043B3;
                            str7 = strM3788043B043B043B2;
                            payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                            payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                            this.f1028041C041C = payloadHeader;
                            int iM2867044804480441113 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                            m2868044804480448();
                            this.f10230411041104110411 = payloadIntegrity;
                            this.f101804110411041104110411 = null;
                            this.f1033041C = 8;
                            objAwait6 = deferred7.await(this);
                            if (objAwait6 != coroutine_suspended) {
                                payloadIntegrity2 = payloadIntegrity;
                                return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                            }
                        }
                    }
                    return coroutine_suspended;
                case 6:
                    z2 = this.f102204110411041104110411;
                    String str23 = (String) this.f101904110411041104110411;
                    str2 = (String) this.f10240411041104110411;
                    str3 = (String) this.f10210411041104110411;
                    strArr3 = (String[]) this.f1026041104110411;
                    headerDataAntiReplay4 = (HeaderDataAntiReplay) this.f101804110411041104110411;
                    Deferred deferred10 = (Deferred) this.f10230411041104110411;
                    coroutineScope3 = (CoroutineScope) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    objAwait4 = obj;
                    str5 = str23;
                    str8 = "this as java.lang.String).getBytes(charset)";
                    deferred7 = deferred10;
                    CoroutineScope coroutineScope11 = coroutineScope3;
                    HeaderDataCrypto headerDataCrypto7 = new HeaderDataCrypto(strArr3, str3, str2, str5, (String) objAwait4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, 8160, (DefaultConstructorMarker) null);
                    int iM2867044804480441114 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                    m2868044804480448();
                    String strM400004240424042404210 = C0259.m283704640464(this.f1032041C041C).m40000424042404240424(new HeaderData(headerDataAntiReplay4, headerDataCrypto7));
                    Charset charset7 = Charsets.UTF_8;
                    byte[] bytes14 = strM400004240424042404210.getBytes(charset7);
                    String str113 = str8;
                    Intrinsics.checkNotNullExpressionValue(bytes14, str113);
                    Deferred deferredAsync$default14 = BuildersKt.async$default(coroutineScope11, (CoroutineContext) null, (CoroutineStart) null, new C0268(bytes14, null), 3, (Object) null);
                    strM3788043B043B043B2 = C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bytes14));
                    InterfaceC0307 interfaceC0307M28240464046404610 = C0259.m2824046404640464(this.f1032041C041C);
                    byte[] bytes15 = strM3788043B043B043B2.getBytes(charset7);
                    Intrinsics.checkNotNullExpressionValue(bytes15, str113);
                    strM3788043B043B043B3 = C0452.m3788043B043B043B(interfaceC0307M28240464046404610.mo3091046B046B046B046B046B(bytes15));
                    this.f1028041C041C = deferred7;
                    this.f10230411041104110411 = strM3788043B043B043B2;
                    this.f101804110411041104110411 = strM3788043B043B043B3;
                    this.f1026041104110411 = null;
                    this.f10210411041104110411 = null;
                    this.f10240411041104110411 = null;
                    this.f101904110411041104110411 = null;
                    this.f102204110411041104110411 = z2;
                    this.f1033041C = 7;
                    objAwait5 = deferredAsync$default14.await(this);
                    if (objAwait5 != coroutine_suspended) {
                        str6 = strM3788043B043B043B3;
                        str7 = strM3788043B043B043B2;
                        payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                        payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                        this.f1028041C041C = payloadHeader;
                        int iM2867044804480441115 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                        m2868044804480448();
                        this.f10230411041104110411 = payloadIntegrity;
                        this.f101804110411041104110411 = null;
                        this.f1033041C = 8;
                        objAwait6 = deferred7.await(this);
                        if (objAwait6 != coroutine_suspended) {
                            payloadIntegrity2 = payloadIntegrity;
                            return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                        }
                    }
                    return coroutine_suspended;
                case 7:
                    z2 = this.f102204110411041104110411;
                    String str24 = (String) this.f101804110411041104110411;
                    str7 = (String) this.f10230411041104110411;
                    deferred7 = (Deferred) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    objAwait5 = obj;
                    str6 = str24;
                    payloadHeader = new PayloadHeader((String) objAwait5, str7, z2);
                    payloadIntegrity = new PayloadIntegrity(str6, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
                    this.f1028041C041C = payloadHeader;
                    int iM2867044804480441116 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
                    m2868044804480448();
                    this.f10230411041104110411 = payloadIntegrity;
                    this.f101804110411041104110411 = null;
                    this.f1033041C = 8;
                    objAwait6 = deferred7.await(this);
                    if (objAwait6 != coroutine_suspended) {
                        payloadIntegrity2 = payloadIntegrity;
                        return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                    }
                    return coroutine_suspended;
                case 8:
                    payloadIntegrity2 = (PayloadIntegrity) this.f10230411041104110411;
                    PayloadHeader payloadHeader2 = (PayloadHeader) this.f1028041C041C;
                    ResultKt.throwOnFailure(obj);
                    payloadHeader = payloadHeader2;
                    objAwait6 = obj;
                    return new Payload((String) objAwait6, payloadHeader, payloadIntegrity2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: ѤѤ0464Ѥ04640464Ѥ, reason: contains not printable characters */
        public final Object m2870046404640464(CoroutineScope coroutineScope, Continuation<? super Payload> continuation) {
            Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            int iM2867044804480448 = m2867044804480448();
            int iM28660448044804480448 = m28660448044804480448();
            int iM2867044804480449 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
            m2868044804480448();
            int i = iM2867044804480448 * (iM28660448044804480448 + iM2867044804480448);
            int iM28670448044804410 = ((m2867044804480448() + m28660448044804480448()) * m2867044804480448()) % m2869044804480448();
            m2868044804480448();
            int iM2869044804480448 = i % m2869044804480448();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλπλλπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateLogPayload$2", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Б041104110411ББ0411, reason: contains not printable characters */
        public final /* synthetic */ C0259 f10490411041104110411;

        /* JADX INFO: renamed from: Б0411Б0411ББ0411, reason: contains not printable characters */
        private /* synthetic */ Object f1050041104110411;

        /* JADX INFO: renamed from: ББ04110411ББ0411, reason: contains not printable characters */
        public final /* synthetic */ Ref.ObjectRef<Deferred<IApplicationObject>> f1051041104110411;

        /* JADX INFO: renamed from: БББ0411ББ0411, reason: contains not printable characters */
        public int f105204110411;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλπλλπ$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/models/IApplicationObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateLogPayload$2$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IApplicationObject>, Object> {

            /* JADX INFO: renamed from: Б0411ББ0411Б0411, reason: contains not printable characters */
            public final /* synthetic */ C0259 f1053041104110411;

            /* JADX INFO: renamed from: ББББ0411Б0411, reason: contains not printable characters */
            public int f105404110411;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C0259 c0259, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.f1053041104110411 = c0259;
            }

            /* JADX INFO: renamed from: ш04480448044804480448ш, reason: contains not printable characters */
            public static int m290604480448044804480448() {
                return 1;
            }

            /* JADX INFO: renamed from: ш0448ш044804480448ш, reason: contains not printable characters */
            public static int m29070448044804480448() {
                return 60;
            }

            /* JADX INFO: renamed from: шш0448044804480448ш, reason: contains not printable characters */
            public static int m29080448044804480448() {
                return 0;
            }

            /* JADX INFO: renamed from: шшшшшш0448, reason: contains not printable characters */
            public static int m29090448() {
                return 2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f1053041104110411, continuation);
                int iM29070448044804480448 = ((m29070448044804480448() + m290604480448044804480448()) * m29070448044804480448()) % m29090448();
                m29080448044804480448();
                int iM29070448044804480449 = m29070448044804480448();
                if ((iM29070448044804480449 * (m290604480448044804480448() + iM29070448044804480449)) % m29090448() != 0) {
                    int iM290704480448044804410 = m29070448044804480448();
                    int iM290604480448044804480448 = (iM290704480448044804410 * (m290604480448044804480448() + iM290704480448044804410)) % m29090448();
                }
                return anonymousClass1;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM29070448044804480448 = m29070448044804480448();
                int iM290604480448044804480448 = iM29070448044804480448 * (m290604480448044804480448() + iM29070448044804480448);
                int iM29090448 = m29090448();
                int iM29070448044804480449 = ((m29070448044804480448() + m290604480448044804480448()) * m29070448044804480448()) % m29090448();
                m29080448044804480448();
                int i = iM290604480448044804480448 % iM29090448;
                return m29100464((CoroutineScope) obj, (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                if (((m29070448044804480448() + m290604480448044804480448()) * m29070448044804480448()) % m29090448() != m29080448044804480448()) {
                    int iM29070448044804480448 = m29070448044804480448();
                    int iM290604480448044804480448 = (iM29070448044804480448 * (m290604480448044804480448() + iM29070448044804480448)) % m29090448();
                }
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f105404110411 != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused) {
                        return C0259.m282004640464046404640464(this.f1053041104110411);
                    }
                }
            }

            /* JADX INFO: renamed from: ѤѤѤѤѤ0464Ѥ, reason: contains not printable characters */
            public final Object m29100464(CoroutineScope coroutineScope, Continuation<? super IApplicationObject> continuation) {
                int iM29070448044804480448 = m29070448044804480448();
                int iM290604480448044804480448 = (iM29070448044804480448 * (m290604480448044804480448() + iM29070448044804480448)) % m29090448();
                if (((m29070448044804480448() + m290604480448044804480448()) * m29070448044804480448()) % m29090448() != m29080448044804480448()) {
                    int iM29070448044804480449 = ((m29070448044804480448() + m290604480448044804480448()) * m29070448044804480448()) % m29090448();
                    m29080448044804480448();
                }
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0271(Ref.ObjectRef<Deferred<IApplicationObject>> objectRef, C0259 c0259, Continuation<? super C0271> continuation) {
            super(2, continuation);
            this.f1051041104110411 = objectRef;
            this.f10490411041104110411 = c0259;
        }

        /* JADX INFO: renamed from: ш044804480448ш0448ш, reason: contains not printable characters */
        public static int m29010448044804480448() {
            return 23;
        }

        /* JADX INFO: renamed from: ш0448шш04480448ш, reason: contains not printable characters */
        public static int m2902044804480448() {
            return 1;
        }

        /* JADX INFO: renamed from: шш0448ш04480448ш, reason: contains not printable characters */
        public static int m2903044804480448() {
            return 2;
        }

        /* JADX INFO: renamed from: шшшш04480448ш, reason: contains not printable characters */
        public static int m290404480448() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0271 c0271 = new C0271(this.f1051041104110411, this.f10490411041104110411, continuation);
            c0271.f1050041104110411 = obj;
            return c0271;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objM290504640464 = m290504640464((CoroutineScope) obj, (Continuation) obj2);
            int iM29010448044804480448 = m29010448044804480448();
            int iM2902044804480448 = (iM29010448044804480448 * (m2902044804480448() + iM29010448044804480448)) % m2903044804480448();
            int iM29010448044804480449 = m29010448044804480448();
            int iM2902044804480449 = (iM29010448044804480449 * (m2902044804480448() + iM29010448044804480449)) % m2903044804480448();
            return objM290504640464;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM29010448044804480448 = m29010448044804480448();
            int iM2902044804480448 = (iM29010448044804480448 * (m2902044804480448() + iM29010448044804480448)) % m2903044804480448();
            int iM29010448044804480449 = m29010448044804480448();
            int iM2902044804480449 = (iM29010448044804480449 * (m2902044804480448() + iM29010448044804480449)) % m2903044804480448();
            if (this.f105204110411 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f1050041104110411;
            Ref.ObjectRef<Deferred<IApplicationObject>> objectRef = this.f1051041104110411;
            int iM290104480448044804410 = ((m29010448044804480448() + m2902044804480448()) * m29010448044804480448()) % m2903044804480448();
            m290404480448();
            objectRef.element = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.f10490411041104110411, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ѥ0464ѤѤѤ0464Ѥ, reason: contains not printable characters */
        public final Object m290504640464(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            int iM29010448044804480448 = m29010448044804480448();
            int iM2902044804480448 = (iM29010448044804480448 * (m2902044804480448() + iM29010448044804480448)) % m2903044804480448();
            int iM29010448044804480449 = m29010448044804480448();
            if ((iM29010448044804480449 * (m2902044804480448() + iM29010448044804480449)) % m2903044804480448() != 0) {
                int iM290104480448044804410 = m29010448044804480448();
                int iM2902044804480449 = (iM290104480448044804410 * (m2902044804480448() + iM290104480448044804410)) % m2903044804480448();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλπλπλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/payload/OpaqueObjectCore$runReplayDetection$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/ArrayDeque;", "Lcom/inmobile/sse/models/AntiReplay;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0272 extends TypeToken<ArrayDeque<AntiReplay>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πππλλλπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/models/Metadata;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateMetadata$2", f = "OpaqueObjectCore.kt", i = {0, 1, 1, 1, 2, 2}, l = {496, 510, 511}, m = "invokeSuspend", n = {"$this$coroutineScope", "idData", "emulatorData", "appId", "idData", "appId"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateMetadata$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,875:1\n3792#2:876\n4307#2,2:877\n37#3,2:879\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateMetadata$2\n*L\n519#1:876\n519#1:877,2\n519#1:879,2\n*E\n"})
    public static final class C0273 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.inmobile.sse.models.Metadata>, Object> {

        /* JADX INFO: renamed from: Б0411041104110411Б0411, reason: contains not printable characters */
        private /* synthetic */ Object f105504110411041104110411;

        /* JADX INFO: renamed from: Б04110411Б0411Б0411, reason: contains not printable characters */
        public Object f10560411041104110411;

        /* JADX INFO: renamed from: Б04110411ББ04110411, reason: contains not printable characters */
        public final /* synthetic */ List<String> f10570411041104110411;

        /* JADX INFO: renamed from: Б0411Б04110411Б0411, reason: contains not printable characters */
        public int f10580411041104110411;

        /* JADX INFO: renamed from: Б0411БББ04110411, reason: contains not printable characters */
        public final /* synthetic */ String f1059041104110411;

        /* JADX INFO: renamed from: ББ041104110411Б0411, reason: contains not printable characters */
        public int f10600411041104110411;

        /* JADX INFO: renamed from: ББ0411Б0411Б0411, reason: contains not printable characters */
        public Object f1061041104110411;

        /* JADX INFO: renamed from: ББ0411ББ04110411, reason: contains not printable characters */
        public final /* synthetic */ DisabledLogs f1062041104110411;

        /* JADX INFO: renamed from: БББ04110411Б0411, reason: contains not printable characters */
        public Object f1063041104110411;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πππλλλπ$πλπλλλπ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/sse/models/EmulatorData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateMetadata$2$emulatorData$1", f = "OpaqueObjectCore.kt", i = {}, l = {503}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0274 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EmulatorData>, Object> {

            /* JADX INFO: renamed from: Б0411Б0411Б04110411, reason: contains not printable characters */
            public final /* synthetic */ C0259 f10650411041104110411;

            /* JADX INFO: renamed from: БББ0411Б04110411, reason: contains not printable characters */
            public int f1066041104110411;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0274(C0259 c0259, Continuation<? super C0274> continuation) {
                super(2, continuation);
                this.f10650411041104110411 = c0259;
            }

            /* JADX INFO: renamed from: ш044804480448шш0448, reason: contains not printable characters */
            public static int m29160448044804480448() {
                return 2;
            }

            /* JADX INFO: renamed from: ш0448ш0448шш0448, reason: contains not printable characters */
            public static int m2917044804480448() {
                return 76;
            }

            /* JADX INFO: renamed from: шш04480448шш0448, reason: contains not printable characters */
            public static int m2918044804480448() {
                return 1;
            }

            /* JADX INFO: renamed from: шшшш0448ш0448, reason: contains not printable characters */
            public static int m291904480448() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                int iM2917044804480448 = m2917044804480448();
                int iM2918044804480448 = (iM2917044804480448 * (m2918044804480448() + iM2917044804480448)) % m29160448044804480448();
                return new C0274(this.f10650411041104110411, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM2917044804480448 = m2917044804480448();
                int iM2918044804480448 = (iM2917044804480448 * (m2918044804480448() + iM2917044804480448)) % m29160448044804480448();
                int iM2917044804480449 = ((m2917044804480448() + m2918044804480448()) * m2917044804480448()) % m29160448044804480448();
                m291904480448();
                Object objM292004640464 = m292004640464((CoroutineScope) obj, (Continuation) obj2);
                int iM29170448044804410 = ((m2917044804480448() + m2918044804480448()) * m2917044804480448()) % m29160448044804480448();
                m291904480448();
                return objM292004640464;
            }

            public final Object invokeSuspend(Object obj) {
                int iM2917044804480448 = m2917044804480448();
                int iM2918044804480448 = (iM2917044804480448 * (m2918044804480448() + iM2917044804480448)) % m29160448044804480448();
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f1066041104110411;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                C0478 c0478 = C0478.f19530478047804780478;
                C0259 c0259 = this.f10650411041104110411;
                int iM2917044804480449 = m2917044804480448();
                int iM2918044804480449 = (iM2917044804480449 * (m2918044804480448() + iM2917044804480449)) % m29160448044804480448();
                Context contextM283204640464 = C0259.m283204640464(c0259);
                this.f1066041104110411 = 1;
                Object objM39690403040304030403 = c0478.m39690403040304030403(contextM283204640464, this);
                return objM39690403040304030403 == coroutine_suspended ? coroutine_suspended : objM39690403040304030403;
            }

            /* JADX INFO: renamed from: ѤѤ0464ѤѤ0464Ѥ, reason: contains not printable characters */
            public final Object m292004640464(CoroutineScope coroutineScope, Continuation<? super EmulatorData> continuation) {
                C0274 c0274Create = create(coroutineScope, continuation);
                int iM2917044804480448 = (m2917044804480448() + m2918044804480448()) * m2917044804480448();
                int iM2917044804480449 = ((m2917044804480448() + m2918044804480448()) * m2917044804480448()) % m29160448044804480448();
                m291904480448();
                int iM29160448044804480448 = iM2917044804480448 % m29160448044804480448();
                m291904480448();
                return c0274Create.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0273(String str, DisabledLogs disabledLogs, List<String> list, Continuation<? super C0273> continuation) {
            super(2, continuation);
            this.f1059041104110411 = str;
            this.f1062041104110411 = disabledLogs;
            this.f10570411041104110411 = list;
        }

        /* JADX INFO: renamed from: ш04480448шшш0448, reason: contains not printable characters */
        public static int m2911044804480448() {
            return 2;
        }

        /* JADX INFO: renamed from: ш0448шшшш0448, reason: contains not printable characters */
        public static int m291204480448() {
            return 47;
        }

        /* JADX INFO: renamed from: шш0448шшш0448, reason: contains not printable characters */
        public static int m291304480448() {
            return 1;
        }

        /* JADX INFO: renamed from: шшш0448шш0448, reason: contains not printable characters */
        public static int m291404480448() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0273 c0273 = C0259.this.new C0273(this.f1059041104110411, this.f1062041104110411, this.f10570411041104110411, continuation);
            int iM291204480448 = m291204480448();
            int iM291304480448 = (iM291204480448 * (m291304480448() + iM291204480448)) % m2911044804480448();
            if (((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448() != m291404480448()) {
                int iM291204480449 = ((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448();
                m291404480448();
            }
            c0273.f105504110411041104110411 = obj;
            return c0273;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM291204480448 = m291204480448();
            int iM291304480448 = (iM291204480448 * (m291304480448() + iM291204480448)) % m2911044804480448();
            Object objM2915046404640464 = m2915046404640464((CoroutineScope) obj, (Continuation) obj2);
            if (((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448() != m291404480448()) {
                int iM291204480449 = m291204480448();
                int iM291304480449 = (iM291204480449 * (m291304480448() + iM291204480449)) % m2911044804480448();
            }
            return objM2915046404640464;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:27:0x017e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0186  */
        /* JADX WARN: Code duplicated, block: B:35:0x0189 A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object objM209004230423042304230423;
            Deferred deferredAsync$default;
            Object objAwait;
            String str;
            String str2;
            C0076 c0076;
            int emulatorScore;
            Object objAwait2;
            String str3;
            C0076 c0077;
            NameValuePair[] nameValuePairArr;
            ArrayList arrayList;
            int i;
            NameValuePair nameValuePair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.f10600411041104110411;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.f105504110411041104110411;
                int iM291204480448 = m291204480448();
                int iM291304480448 = (iM291204480448 * (m291304480448() + iM291204480448)) % m2911044804480448();
                C0089 c0089M283504640464 = C0259.m283504640464(C0259.this);
                C0058.C0060 c0060 = C0058.C0060.f80046304630463;
                List<? extends C0114<?>> listListOf = CollectionsKt.listOf(new C0114[]{c0060.m19510454(), c0060.m194704540454(), c0060.m19480454045404540454(), c0060.m194904540454(), c0060.m1946045404540454(), c0060.m195004540454()});
                this.f105504110411041104110411 = coroutineScope;
                this.f10600411041104110411 = 1;
                objM209004230423042304230423 = c0089M283504640464.m209004230423042304230423(listListOf, this);
                if (objM209004230423042304230423 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                coroutineScope = (CoroutineScope) this.f105504110411041104110411;
                ResultKt.throwOnFailure(obj);
                objM209004230423042304230423 = obj;
            } else {
                if (i2 == 2) {
                    str2 = (String) this.f1063041104110411;
                    str = (String) this.f10560411041104110411;
                    deferredAsync$default = (Deferred) this.f1061041104110411;
                    c0076 = (C0076) this.f105504110411041104110411;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    emulatorScore = ((EmulatorData) objAwait).getEmulatorScore();
                    this.f105504110411041104110411 = c0076;
                    this.f1061041104110411 = str;
                    this.f10560411041104110411 = str2;
                    this.f1063041104110411 = null;
                    this.f10580411041104110411 = emulatorScore;
                    this.f10600411041104110411 = 3;
                    objAwait2 = deferredAsync$default.await(this);
                    if (objAwait2 != coroutine_suspended) {
                        str3 = str;
                        c0077 = c0076;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.f10580411041104110411;
                str2 = (String) this.f10560411041104110411;
                String str4 = (String) this.f1061041104110411;
                c0077 = (C0076) this.f105504110411041104110411;
                ResultKt.throwOnFailure(obj);
                emulatorScore = i3;
                str3 = str4;
                objAwait2 = obj;
            }
            String str5 = str2;
            String emulatorName = ((EmulatorData) objAwait2).getEmulatorName();
            C0058.C0060 c0061 = C0058.C0060.f80046304630463;
            nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) c0077.m2032045404540454(c0061.m19510454())), new NameValuePair("ia_id_2", (String) c0077.m2032045404540454(c0061.m19480454045404540454())), new NameValuePair("ia_id_3", (String) c0077.m2032045404540454(c0061.m1946045404540454())), new NameValuePair("anomaly_id_1", (String) c0077.m2032045404540454(c0061.m194704540454())), new NameValuePair("device_id_1", (String) c0077.m2032045404540454(c0061.m194904540454())), new NameValuePair("resilientID", (String) c0077.m2033045404540454(c0061.m195004540454()))};
            arrayList = new ArrayList();
            for (i = 0; i < 6; i++) {
                nameValuePair = nameValuePairArr[i];
                if (nameValuePair.getValue() != null) {
                    arrayList.add(nameValuePair);
                }
            }
            NameValuePair[] nameValuePairArr2 = (NameValuePair[]) arrayList.toArray(new NameValuePair[0]);
            NameValuePair nameValuePair2 = new NameValuePair("api_level", String.valueOf(Build.VERSION.SDK_INT));
            int iM291204480449 = ((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448();
            m291404480448();
            NameValuePair nameValuePair3 = new NameValuePair("manufacturer", Build.MANUFACTURER);
            int iM2912044804410 = ((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448();
            m291404480448();
            int iM2912044804411 = m291204480448();
            int iM291304480449 = (iM2912044804411 * (m291304480448() + iM2912044804411)) % m2911044804480448();
            int iM2912044804412 = m291204480448();
            int iM2913044804410 = (iM2912044804412 * (m291304480448() + iM2912044804412)) % m2911044804480448();
            NameValuePair[] nameValuePairArr3 = {nameValuePair2, nameValuePair3, new NameValuePair("os_rom", C0448.f184204780478.m37680403040304030403(C0259.m283204640464(C0259.this))), new NameValuePair("model", Build.MODEL), new NameValuePair("device_type", Build.ID), new NameValuePair("architecture", Build.SUPPORTED_ABIS[0])};
            int iM2912044804413 = m291204480448();
            int iM2913044804411 = (iM2912044804413 * (m291304480448() + iM2912044804413)) % m2911044804480448();
            return new com.inmobile.sse.models.Metadata(str3, "ARXAN", emulatorScore, emulatorName, str5, (String) null, nameValuePairArr2, nameValuePairArr3, this.f1059041104110411, this.f1062041104110411, this.f10570411041104110411, C0442.f1820041E.m375404030403(C0259.m2831046404640464(C0259.this)), 32, (DefaultConstructorMarker) null);
            C0076 c0078 = (C0076) objM209004230423042304230423;
            deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C0274(C0259.this, null), 3, (Object) null);
            String strM32140407040704070407 = C0259.m2828046404640464(C0259.this).m31810407040704070407().m32140407040704070407();
            String strM28210464046404640464 = C0259.m28210464046404640464();
            this.f105504110411041104110411 = c0078;
            this.f1061041104110411 = deferredAsync$default;
            this.f10560411041104110411 = strM32140407040704070407;
            this.f1063041104110411 = strM28210464046404640464;
            this.f10600411041104110411 = 2;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                str = strM32140407040704070407;
                str2 = strM28210464046404640464;
                c0076 = c0078;
                emulatorScore = ((EmulatorData) objAwait).getEmulatorScore();
                this.f105504110411041104110411 = c0076;
                this.f1061041104110411 = str;
                this.f10560411041104110411 = str2;
                this.f1063041104110411 = null;
                this.f10580411041104110411 = emulatorScore;
                this.f10600411041104110411 = 3;
                objAwait2 = deferredAsync$default.await(this);
                if (objAwait2 != coroutine_suspended) {
                    str3 = str;
                    c0077 = c0076;
                    String str6 = str2;
                    String emulatorName2 = ((EmulatorData) objAwait2).getEmulatorName();
                    C0058.C0060 c0062 = C0058.C0060.f80046304630463;
                    nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) c0077.m2032045404540454(c0062.m19510454())), new NameValuePair("ia_id_2", (String) c0077.m2032045404540454(c0062.m19480454045404540454())), new NameValuePair("ia_id_3", (String) c0077.m2032045404540454(c0062.m1946045404540454())), new NameValuePair("anomaly_id_1", (String) c0077.m2032045404540454(c0062.m194704540454())), new NameValuePair("device_id_1", (String) c0077.m2032045404540454(c0062.m194904540454())), new NameValuePair("resilientID", (String) c0077.m2033045404540454(c0062.m195004540454()))};
                    arrayList = new ArrayList();
                    while (i < 6) {
                        nameValuePair = nameValuePairArr[i];
                        if (nameValuePair.getValue() != null) {
                            arrayList.add(nameValuePair);
                        }
                    }
                    NameValuePair[] nameValuePairArr4 = (NameValuePair[]) arrayList.toArray(new NameValuePair[0]);
                    NameValuePair nameValuePair4 = new NameValuePair("api_level", String.valueOf(Build.VERSION.SDK_INT));
                    int iM2912044804414 = ((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448();
                    m291404480448();
                    NameValuePair nameValuePair5 = new NameValuePair("manufacturer", Build.MANUFACTURER);
                    int iM2912044804415 = ((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448();
                    m291404480448();
                    int iM2912044804416 = m291204480448();
                    int iM2913044804412 = (iM2912044804416 * (m291304480448() + iM2912044804416)) % m2911044804480448();
                    int iM2912044804417 = m291204480448();
                    int iM2913044804413 = (iM2912044804417 * (m291304480448() + iM2912044804417)) % m2911044804480448();
                    NameValuePair[] nameValuePairArr5 = {nameValuePair4, nameValuePair5, new NameValuePair("os_rom", C0448.f184204780478.m37680403040304030403(C0259.m283204640464(C0259.this))), new NameValuePair("model", Build.MODEL), new NameValuePair("device_type", Build.ID), new NameValuePair("architecture", Build.SUPPORTED_ABIS[0])};
                    int iM2912044804418 = m291204480448();
                    int iM2913044804414 = (iM2912044804418 * (m291304480448() + iM2912044804418)) % m2911044804480448();
                    return new com.inmobile.sse.models.Metadata(str3, "ARXAN", emulatorScore, emulatorName2, str6, (String) null, nameValuePairArr4, nameValuePairArr5, this.f1059041104110411, this.f1062041104110411, this.f10570411041104110411, C0442.f1820041E.m375404030403(C0259.m2831046404640464(C0259.this)), 32, (DefaultConstructorMarker) null);
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: Ѥ04640464ѤѤ0464Ѥ, reason: contains not printable characters */
        public final Object m2915046404640464(CoroutineScope coroutineScope, Continuation<? super com.inmobile.sse.models.Metadata> continuation) {
            int iM291204480448 = ((m291204480448() + m291304480448()) * m291204480448()) % m2911044804480448();
            m291404480448();
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππππλλπ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/inmobile/sse/core/payload/OpaqueObjectCore$Companion;", "", "()V", "sdkVersion", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0275 {
        private C0275() {
        }

        public /* synthetic */ C0275(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππππλπλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "", "Lkotlinx/serialization/json/JsonArray;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateSnapshots$2", f = "OpaqueObjectCore.kt", i = {0, 0}, l = {432}, m = "invokeSuspend", n = {"logsByDataId", "startTime"}, s = {"L$0", "J$0"})
    @SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateSnapshots$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,875:1\n1603#2,9:876\n1855#2:885\n1856#2:888\n1612#2:889\n1179#2,2:894\n1253#2,4:896\n1#3:886\n1#3:887\n125#4:890\n152#4,3:891\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateSnapshots$2\n*L\n429#1:876,9\n429#1:885\n429#1:888\n429#1:889\n441#1:894,2\n441#1:896,4\n429#1:887\n433#1:890\n433#1:891,3\n*E\n"})
    public static final class C0276 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends JsonArray>>, Object> {

        /* JADX INFO: renamed from: М041C041CМММ041C, reason: contains not printable characters */
        public final /* synthetic */ List<EnumC0085> f1067041C041C041C;

        /* JADX INFO: renamed from: М041CММММ041C, reason: contains not printable characters */
        public Object f1068041C041C;

        /* JADX INFO: renamed from: ММ041CМММ041C, reason: contains not printable characters */
        public int f1069041C041C;

        /* JADX INFO: renamed from: МММ041CММ041C, reason: contains not printable characters */
        public final /* synthetic */ C0259 f1070041C041C;

        /* JADX INFO: renamed from: ММММММ041C, reason: contains not printable characters */
        public long f1071041C;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππππλπλ$πλππλπλ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonArray;", "err", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0277 extends Lambda implements Function1<InterfaceC0064, JsonArray> {

            /* JADX INFO: renamed from: М041CМ041CММ041C, reason: contains not printable characters */
            public final /* synthetic */ EnumC0085 f1072041C041C041C;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0277(EnumC0085 enumC0085) {
                super(1);
                this.f1072041C041C041C = enumC0085;
            }

            /* JADX INFO: renamed from: Ѩ04680468046804680468Ѩ, reason: contains not printable characters */
            public static int m292604680468046804680468() {
                return 81;
            }

            /* JADX INFO: renamed from: Ѩ0468ѨѨѨѨ0468, reason: contains not printable characters */
            public static int m292704680468() {
                return 2;
            }

            /* JADX INFO: renamed from: ѨѨ0468ѨѨѨ0468, reason: contains not printable characters */
            public static int m292804680468() {
                return 0;
            }

            /* JADX INFO: renamed from: ѨѨѨѨѨѨ0468, reason: contains not printable characters */
            public static int m29290468() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                if (((m292604680468046804680468() + m29290468()) * m292604680468046804680468()) % m292704680468() != m292804680468()) {
                    int iM292604680468046804680468 = (m292604680468046804680468() + m29290468()) * m292604680468046804680468();
                    int iM292604680468046804680469 = ((m292604680468046804680468() + m29290468()) * m292604680468046804680468()) % m292704680468();
                    m292804680468();
                    int iM292704680468 = iM292604680468046804680468 % m292704680468();
                    m292804680468();
                }
                return m29300464046404640464((InterfaceC0064) obj);
            }

            /* JADX INFO: renamed from: Ѥ0464Ѥ046404640464Ѥ, reason: contains not printable characters */
            public final JsonArray m29300464046404640464(InterfaceC0064 interfaceC0064) {
                Intrinsics.checkNotNullParameter(interfaceC0064, "err");
                C0456.f1863043E043E.m3807047F047F047F047F(this.f1072041C041C041C.name() + " capture failed: " + interfaceC0064, new Object[0]);
                int iM292604680468046804680468 = m292604680468046804680468();
                int iM29290468 = (iM292604680468046804680468 * (m29290468() + iM292604680468046804680468)) % m292704680468();
                return new JsonArray(CollectionsKt.emptyList());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0276(List<? extends EnumC0085> list, C0259 c0259, Continuation<? super C0276> continuation) {
            super(2, continuation);
            this.f1067041C041C041C = list;
            this.f1070041C041C = c0259;
        }

        /* JADX INFO: renamed from: Ѩ04680468Ѩ04680468Ѩ, reason: contains not printable characters */
        public static int m29210468046804680468() {
            return 66;
        }

        /* JADX INFO: renamed from: Ѩ0468Ѩ046804680468Ѩ, reason: contains not printable characters */
        public static int m29220468046804680468() {
            return 1;
        }

        /* JADX INFO: renamed from: ѨѨ0468046804680468Ѩ, reason: contains not printable characters */
        public static int m29230468046804680468() {
            return 2;
        }

        /* JADX INFO: renamed from: ѨѨѨ046804680468Ѩ, reason: contains not printable characters */
        public static int m2924046804680468() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0276 c0276 = new C0276(this.f1067041C041C041C, this.f1070041C041C, continuation);
            int iM29210468046804680468 = m29210468046804680468();
            int iM29220468046804680468 = (iM29210468046804680468 * (m29220468046804680468() + iM29210468046804680468)) % m29230468046804680468();
            int iM29210468046804680469 = m29210468046804680468();
            int iM29220468046804680469 = iM29210468046804680469 * (m29220468046804680468() + iM29210468046804680469);
            int iM292104680468046804610 = ((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468();
            m2924046804680468();
            int iM29230468046804680468 = iM29220468046804680469 % m29230468046804680468();
            return c0276;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM29210468046804680468 = ((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468();
            m2924046804680468();
            Object objM29250464046404640464 = m29250464046404640464((CoroutineScope) obj, (Continuation) obj2);
            int iM29210468046804680469 = ((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468();
            m2924046804680468();
            return objM29250464046404640464;
        }

        public final Object invokeSuspend(Object obj) {
            Map map;
            long j;
            Pair pair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1069041C041C;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<EnumC0085> list = this.f1067041C041C041C;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    int iM29210468046804680468 = m29210468046804680468();
                    int iM29220468046804680468 = (iM29210468046804680468 * (m29220468046804680468() + iM29210468046804680468)) % m29230468046804680468();
                    EnumC0085 enumC0085 = (EnumC0085) obj2;
                    C0114<JsonArray> c0114M2074043B = enumC0085.m2074043B();
                    if (c0114M2074043B != null) {
                        pair = TuplesKt.to(enumC0085, c0114M2074043B);
                        int iM29210468046804680469 = ((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468();
                        m2924046804680468();
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                Map map2 = MapsKt.toMap(arrayList);
                C0089 c0089M283504640464 = C0259.m283504640464(this.f1070041C041C);
                List<? extends C0114<?>> list2 = CollectionsKt.toList(map2.values());
                this.f1068041C041C = map2;
                this.f1071041C = jCurrentTimeMillis;
                int iM292104680468046804610 = m29210468046804680468();
                int iM29220468046804680469 = (iM292104680468046804610 * (m29220468046804680468() + iM292104680468046804610)) % m29230468046804680468();
                this.f1069041C041C = 1;
                Object objM209004230423042304230423 = c0089M283504640464.m209004230423042304230423(list2, this);
                if (objM209004230423042304230423 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objM209004230423042304230423;
                map = map2;
                j = jCurrentTimeMillis;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.f1071041C;
                map = (Map) this.f1068041C041C;
                ResultKt.throwOnFailure(obj);
            }
            C0076 c0076 = (C0076) obj;
            ArrayList<Pair> arrayList2 = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                int iM292104680468046804611 = ((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468();
                m2924046804680468();
                int iM292104680468046804612 = ((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468();
                m2924046804680468();
                EnumC0085 enumC0086 = (EnumC0085) entry.getKey();
                arrayList2.add(TuplesKt.to(enumC0086, c0076.m203404540454((C0114) entry.getValue(), new C0277(enumC0086))));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C0456.f1863043E043E.m3811047F047F(3, "GEN_LOG", "Log collection took: " + (jCurrentTimeMillis2 - j) + "ms", new Object[0]);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (Pair pair2 : arrayList2) {
                Pair pair3 = TuplesKt.to(((EnumC0085) pair2.getFirst()).m2073043B043B(), pair2.getSecond());
                linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
            }
            return linkedHashMap;
        }

        /* JADX INFO: renamed from: ѤѤ0464046404640464Ѥ, reason: contains not printable characters */
        public final Object m29250464046404640464(CoroutineScope coroutineScope, Continuation<? super Map<String, JsonArray>> continuation) {
            if (((m29210468046804680468() + m29220468046804680468()) * m29210468046804680468()) % m29230468046804680468() != m2924046804680468()) {
                int iM29210468046804680468 = m29210468046804680468();
                int iM29220468046804680468 = (iM29210468046804680468 * (m29220468046804680468() + iM29210468046804680468)) % m29230468046804680468();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        int i = f98604480448;
        int i2 = f98804480448;
        int i3 = i + i2;
        if (((i2 + i) * i) % f985044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
            int iM28190448 = m28190448();
            if ((iM28190448 * (f98804480448 + iM28190448)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = 58;
            }
        }
        if ((i3 * i) % f985044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = 50;
        }
        f983041104110411 = new C0275(null);
        f984041104110411 = StringsKt.replace$default("Android-MME-ST-10.8.0", "-SNAPSHOT", "", false, 4, (Object) null);
    }

    public C0259(Context context, InterfaceC0307 interfaceC0307, C0487 c0487, C0303 c0303, C0089 c0089, C0281 c0281, C0329 c0329) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interfaceC0307, "crypto");
        Intrinsics.checkNotNullParameter(c0487, "serializer");
        Intrinsics.checkNotNullParameter(c0303, "storage");
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        Intrinsics.checkNotNullParameter(c0281, "entitlementsService");
        Intrinsics.checkNotNullParameter(c0329, "stateManager");
        this.f9890411041104110411 = context;
        this.f9950411 = interfaceC0307;
        this.f99204110411 = c0487;
        this.f99304110411 = c0303;
        this.f990041104110411 = c0089;
        this.f99404110411 = c0281;
        this.f991041104110411 = c0329;
    }

    /* JADX INFO: renamed from: ш04480448ш0448шш, reason: contains not printable characters */
    public static int m2816044804480448() {
        return 2;
    }

    /* JADX INFO: renamed from: шш0448ш0448шш, reason: contains not printable characters */
    public static int m281704480448() {
        return 1;
    }

    /* JADX INFO: renamed from: шшш04480448шш, reason: contains not printable characters */
    public static int m281804480448() {
        return 0;
    }

    /* JADX INFO: renamed from: шшшш0448шш, reason: contains not printable characters */
    public static int m28190448() {
        return 59;
    }

    /* JADX INFO: renamed from: Ѥ04640464046404640464Ѥ, reason: contains not printable characters */
    public static final /* synthetic */ IApplicationObject m282004640464046404640464(C0259 c0259) {
        int i = f98604480448;
        if (((f98804480448 + i) * i) % f985044804480448 != m281804480448()) {
            if (((m28190448() + f98804480448) * m28190448()) % m2816044804480448() != m281804480448()) {
                f98604480448 = 45;
                f98704480448 = m28190448();
            }
            f98604480448 = 25;
            f98704480448 = m28190448();
        }
        return c0259.m2833046404640464();
    }

    /* JADX INFO: renamed from: Ѥ046404640464ѤѤ0464, reason: contains not printable characters */
    public static final /* synthetic */ String m28210464046404640464() {
        int i = 1;
        while (true) {
            try {
                i /= 0;
                if (((f98604480448 + m281704480448()) * f98604480448) % f985044804480448 != f98704480448) {
                    f98604480448 = 9;
                    f98704480448 = 83;
                }
            } catch (Exception unused) {
                f98604480448 = 95;
                return f984041104110411;
            }
        }
    }

    /* JADX INFO: renamed from: Ѥ04640464Ѥ0464Ѥ0464, reason: contains not printable characters */
    public static final /* synthetic */ byte[] m28220464046404640464(C0259 c0259, byte[] bArr) {
        int i = f98604480448;
        if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
            f98604480448 = 13;
            int iM28190448 = m28190448();
            f98704480448 = iM28190448;
            int i2 = f98604480448;
            if (((f98804480448 + i2) * i2) % f985044804480448 != iM28190448) {
                f98604480448 = m28190448();
                f98704480448 = 65;
            }
        }
        int i3 = f98604480448;
        if ((i3 * (f98804480448 + i3)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        return c0259.m282904640464046404640464(bArr);
    }

    /* JADX INFO: renamed from: Ѥ04640464ѤѤ04640464, reason: contains not printable characters */
    private final Object m28230464046404640464(String str, DisabledLogs disabledLogs, List<String> list, Continuation<? super com.inmobile.sse.models.Metadata> continuation) {
        try {
            throw null;
        } catch (Exception unused) {
            f98604480448 = 65;
            try {
                throw null;
            } catch (Exception unused2) {
                f98604480448 = 87;
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                        int i = f98604480448;
                        if (((f98804480448 + i) * i) % m2816044804480448() != f98704480448) {
                            if (((m28190448() + m281704480448()) * m28190448()) % f985044804480448 != f98704480448) {
                                f98604480448 = 29;
                                f98704480448 = 58;
                            }
                            f98604480448 = 28;
                            f98704480448 = m28190448();
                        }
                    } catch (Exception unused3) {
                        f98604480448 = 0;
                        return CoroutineScopeKt.coroutineScope(new C0273(str, disabledLogs, list, null), continuation);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ѥ04640464ѤѤѤ0464, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC0307 m2824046404640464(C0259 c0259) {
        int i = f98604480448;
        if ((i * (m281704480448() + i)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        InterfaceC0307 interfaceC0307 = c0259.f9950411;
        int i2 = f98604480448;
        if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
            f98604480448 = 39;
            f98704480448 = m28190448();
            int i3 = f98604480448;
            if ((i3 * (f98804480448 + i3)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
        }
        return interfaceC0307;
    }

    /* JADX INFO: renamed from: Ѥ0464Ѥ0464046404640464, reason: contains not printable characters */
    private final String m282504640464046404640464() {
        List listPlus = CollectionsKt.plus(new CharRange('a', 'z'), new CharRange('A', 'Z'));
        CharRange charRange = new CharRange('0', '9');
        int i = f98604480448;
        if ((i * (f98804480448 + i)) % m2816044804480448() != 0) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        List listPlus2 = CollectionsKt.plus(listPlus, charRange);
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        IntRange indices = ArraysKt.getIndices(bArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        IntIterator it = indices.iterator();
        while (it.hasNext()) {
            Character ch = (Character) listPlus2.get((byte) (bArr[it.nextInt()] & ((byte) (listPlus2.size() - 1))));
            ch.charValue();
            int i2 = f98604480448;
            if ((i2 * (f98804480448 + i2)) % m2816044804480448() != 0) {
                f98604480448 = m28190448();
                f98704480448 = 79;
            }
            arrayList.add(ch);
        }
        return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: renamed from: Ѥ0464Ѥ0464Ѥ04640464, reason: contains not printable characters */
    private final Object m28260464046404640464(IApplicationObject iApplicationObject, List<? extends IApplicationObject> list, String str, DisabledLogs disabledLogs, List<String> list2, Continuation<? super Payload> continuation) {
        C0264 c0264 = new C0264(iApplicationObject, list, this, str, disabledLogs, list2, null);
        int i = f98604480448;
        int i2 = f98804480448;
        if (((i + i2) * i) % f985044804480448 != 0) {
            f98604480448 = 93;
            f98704480448 = m28190448();
        }
        if (((i + i2) * f98604480448) % f985044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = 85;
        }
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(c0264, continuation);
        int i3 = f98604480448;
        if (((f98804480448 + i3) * i3) % f985044804480448 != f98704480448) {
            f98604480448 = 64;
            f98704480448 = m28190448();
        }
        return objCoroutineScope;
    }

    /* JADX INFO: renamed from: Ѥ0464ѤѤ0464Ѥ0464, reason: contains not printable characters */
    public static final /* synthetic */ C0329 m2828046404640464(C0259 c0259) {
        C0329 c0329 = c0259.f991041104110411;
        int i = f98604480448;
        if (((f98804480448 + i) * i) % f985044804480448 != f98704480448) {
            if (((m28190448() + m281704480448()) * m28190448()) % f985044804480448 != f98704480448) {
                f98604480448 = 31;
                f98704480448 = m28190448();
            }
            f98604480448 = 21;
            f98704480448 = 6;
            if (((f98804480448 + 21) * 21) % f985044804480448 != m281804480448()) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
        }
        return c0329;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ѤѤ04640464046404640464, reason: contains not printable characters */
    private final byte[] m282904640464046404640464(byte[] bArr) throws InMobileFailedException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                int i = f98604480448;
                if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
                    f98604480448 = 44;
                    f98704480448 = m28190448();
                }
                try {
                    gZIPOutputStream.write(bArr, 0, bArr.length);
                    Unit unit = Unit.INSTANCE;
                    if (((f98604480448 + m281704480448()) * f98604480448) % f985044804480448 != f98704480448) {
                        f98604480448 = 43;
                        f98704480448 = m28190448();
                    }
                    CloseableKt.closeFinally(gZIPOutputStream, (Throwable) null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "out.toByteArray()");
                    CloseableKt.closeFinally(byteArrayOutputStream, (Throwable) null);
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(gZIPOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(byteArrayOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Exception e) {
            C0456.f1863043E043E.m3807047F047F047F047F("GZIP_COMPRESS_ERROR", e);
            throw new InMobileFailedException("ERROR_GENERATING_OBJECT", "Failed to compress payload");
        }
    }

    /* JADX INFO: renamed from: ѤѤ04640464ѤѤ0464, reason: contains not printable characters */
    public static final /* synthetic */ String m2830046404640464(C0259 c0259) {
        int i = f98604480448;
        if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = 41;
        }
        String strM282504640464046404640464 = c0259.m282504640464046404640464();
        int i2 = f98604480448;
        int iM2816044804480448 = ((f98804480448 + i2) * i2) % m2816044804480448();
        int i3 = f98604480448;
        if (((f98804480448 + i3) * i3) % f985044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = 65;
        }
        if (iM2816044804480448 != f98704480448) {
            f98604480448 = 1;
            f98704480448 = 8;
        }
        return strM282504640464046404640464;
    }

    /* JADX INFO: renamed from: ѤѤ0464Ѥ0464Ѥ0464, reason: contains not printable characters */
    public static final /* synthetic */ C0303 m2831046404640464(C0259 c0259) {
        int i = f98604480448;
        if (((f98804480448 + i) * i) % f985044804480448 != f98704480448) {
            f98604480448 = 21;
            f98704480448 = m28190448();
        }
        return c0259.f99304110411;
    }

    /* JADX INFO: renamed from: ѤѤ0464ѤѤѤ0464, reason: contains not printable characters */
    public static final /* synthetic */ Context m283204640464(C0259 c0259) {
        int i = f98604480448;
        int i2 = f98804480448;
        int i3 = f985044804480448;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f98704480448;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
            f98604480448 = m28190448();
            f98704480448 = 50;
        }
        Context context = c0259.f9890411041104110411;
        int i6 = f98604480448;
        if ((i6 * (f98804480448 + i6)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        return context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ѤѤѤ04640464Ѥ0464, reason: contains not printable characters */
    private final IApplicationObject m2833046404640464() throws Throwable {
        String strValueOf;
        String str;
        List listEmptyList;
        String packageName = this.f9890411041104110411.getPackageName();
        int i = f98604480448;
        if (((f98804480448 + i) * i) % f985044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        String strM3787043B043B043B043B = null;
        try {
            try {
                PackageInfo packageInfo = ((PackageManager) Class.forName(C0237.m27820472047204720472("7tY\u0018~+\u0013\u000b>zd\u001by1$\u0010~\u001cI=Z`\t", (char) (C0328.m31720415041504150415() ^ 326587106), (char) (C0327.m317104150415() ^ (-125442567)), (char) (C0325.m3165041504150415() ^ (-1960808923)))).getMethod(C0237.m277804720472047204720472("\u000bN1s~-?\u0010`\u0001h\u0019tc_}_", (char) (C0326.m3169041504150415() ^ 1675860222), (char) (C0326.m3169041504150415() ^ 1675860049)), null).invoke(this.f9890411041104110411, null)).getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L));
                int i2 = f98604480448;
                if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
                    f98604480448 = m28190448();
                    f98704480448 = m28190448();
                }
                strValueOf = String.valueOf(PackageInfoCompat.getLongVersionCode(packageInfo));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (PackageManager.NameNotFoundException unused) {
            strValueOf = null;
        } catch (Exception e2) {
            C0458.m3817047F047F047F(e2);
            strValueOf = null;
        }
        if (strValueOf == null || strValueOf.length() == 0) {
            throw new InMobileFailedException("ERROR_GENERATING_OBJECT", "Failed to generate message digest, version code invalid");
        }
        int i3 = f98604480448;
        if ((i3 * (f98804480448 + i3)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = 17;
        }
        try {
            str = this.f9890411041104110411.getApplicationInfo().sourceDir;
        } catch (PackageManager.NameNotFoundException unused2) {
            str = null;
        } catch (Exception e3) {
            C0458.m3817047F047F047F(e3);
            str = null;
        }
        if (str != null) {
            try {
                File file = new File(str);
                strM3787043B043B043B043B = file.exists() ? C0452.m3787043B043B043B043B(C0452.m3786043B043B043B043B043B(FilesKt.readBytes(file))) : "";
            } catch (PackageManager.NameNotFoundException unused3) {
            } catch (Exception e4) {
                C0458.m3817047F047F047F(e4);
            }
        }
        if (strM3787043B043B043B043B == null || (listEmptyList = CollectionsKt.listOf(strM3787043B043B043B043B)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new AmdApplicationObject("android_message_digest", new AndroidMessageDigestContainer(CollectionsKt.listOf(new AndroidMessageDigest(packageName, strValueOf, listEmptyList))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ѤѤѤ0464Ѥ04640464, reason: contains not printable characters */
    public static /* synthetic */ Object m2834046404640464(C0259 c0259, IApplicationObject iApplicationObject, List list, String str, DisabledLogs disabledLogs, List list2, Continuation continuation, int i, Object obj) {
        List list3;
        if ((i & 1) != 0) {
            int i2 = f98604480448;
            if ((i2 * (f98804480448 + i2)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
            iApplicationObject = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            disabledLogs = null;
        }
        if ((i & 16) != 0) {
            int i3 = f98604480448;
            if (((f98804480448 + i3) * i3) % f985044804480448 != f98704480448) {
                f98604480448 = 39;
                f98704480448 = m28190448();
            }
            list3 = null;
        } else {
            list3 = list2;
        }
        return c0259.m28260464046404640464(iApplicationObject, list, str, disabledLogs, list3, continuation);
    }

    /* JADX INFO: renamed from: ѤѤѤ0464ѤѤ0464, reason: contains not printable characters */
    public static final /* synthetic */ C0089 m283504640464(C0259 c0259) {
        int i = f98604480448;
        int i2 = f98804480448;
        if (((i + i2) * i) % f985044804480448 != f98704480448) {
            f98604480448 = 54;
            f98704480448 = 10;
        }
        int i3 = f98604480448;
        int i4 = i2 + i3;
        int iM28190448 = m28190448();
        if ((iM28190448 * (f98804480448 + iM28190448)) % f985044804480448 != 0) {
            f98604480448 = 48;
            f98704480448 = m28190448();
        }
        if ((i4 * i3) % f985044804480448 != f98704480448) {
            f98604480448 = 82;
            f98704480448 = 6;
        }
        return c0259.f990041104110411;
    }

    /* JADX INFO: renamed from: ѤѤѤѤ046404640464, reason: contains not printable characters */
    private final ApplicationObject m2836046404640464() {
        Map linkedHashMap;
        String strM3059046704670467 = C0303.m3059046704670467(this.f99304110411, "modelVersion", null, 2, null);
        if (strM3059046704670467 != null) {
            Type type = new C0260().getType();
            C0487 c0487 = this.f99204110411;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            linkedHashMap = (Map) c0487.m4001042404240424(strM3059046704670467, type);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            ModelVersion modelVersion = (ModelVersion) obj;
            if (!Intrinsics.areEqual(modelVersion.getVersion(), modelVersion.getRemoteVersion())) {
                int i = f98604480448;
                if (((f98804480448 + i) * i) % m2816044804480448() != f98704480448) {
                    f98604480448 = m28190448();
                    f98704480448 = m28190448();
                }
                arrayList.add(obj);
            }
        }
        int i2 = f98604480448;
        if ((i2 * (f98804480448 + i2)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = 97;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((ModelVersion) it.next()).getId()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new ApplicationObject("mobile_risk_model_request", new RiskModelRequestPayload("model", arrayList2));
    }

    /* JADX INFO: renamed from: ѤѤѤѤ0464Ѥ0464, reason: contains not printable characters */
    public static final /* synthetic */ C0487 m283704640464(C0259 c0259) {
        int i = f98604480448;
        if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = 79;
        }
        if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
            int iM28190448 = m28190448();
            f98604480448 = iM28190448;
            f98704480448 = 62;
            if (((f98804480448 + iM28190448) * iM28190448) % f985044804480448 != 62) {
                f98604480448 = 53;
                f98704480448 = 34;
            }
        }
        return c0259.f99204110411;
    }

    /* JADX INFO: renamed from: ѤѤѤѤѤѤ0464, reason: contains not printable characters */
    public static final /* synthetic */ Object m28380464(C0259 c0259, String str, DisabledLogs disabledLogs, List list, Continuation continuation) {
        int i = f98604480448;
        if (((f98804480448 + i) * i) % m2816044804480448() != f98704480448) {
            int i2 = f98604480448;
            if ((i2 * (f98804480448 + i2)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = 45;
            }
            f98604480448 = 62;
            f98704480448 = 11;
        }
        return c0259.m28230464046404640464(str, disabledLogs, list, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX INFO: renamed from: ѧ04670467ѧѧѧѧ, reason: contains not printable characters */
    private final void m283904670467(HeaderDataAntiReplay headerDataAntiReplay) throws InvalidResponseException {
        List listEmptyList;
        List listSplit$default = StringsKt.split$default(headerDataAntiReplay.getMessageId(), new String[]{"."}, false, 0, 6, (Object) null);
        boolean z = false;
        if (Integer.parseInt((String) listSplit$default.get(0)) < 0) {
            InvalidResponseException invalidResponseException = new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Replay detection message version outdated");
            int i = f98604480448;
            if (((f98804480448 + i) * i) % f985044804480448 == f98704480448) {
                throw invalidResponseException;
            }
            f98604480448 = 24;
            f98704480448 = m28190448();
            throw invalidResponseException;
        }
        C0303 c0303 = this.f99304110411;
        EnumC0279 enumC0279 = EnumC0279.f1082041C041C;
        String strM30570467046704670467 = C0303.m30570467046704670467(c0303, enumC0279, "replayDetectionThreshold", null, 4, null);
        int i2 = strM30570467046704670467 != null ? Integer.parseInt(strM30570467046704670467) : 43200000;
        long epochFromDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getEpochFromDateTime$sse_stNormalRelease(headerDataAntiReplay.getTime());
        long j = i2;
        if (System.currentTimeMillis() - epochFromDateTime$sse_stNormalRelease >= j) {
            throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Replay detection message expired");
        }
        Type type = new C0272().getType();
        String strM30570467046704670468 = C0303.m30570467046704670467(this.f99304110411, enumC0279, "replayDetectionList", null, 4, null);
        if (strM30570467046704670468 != null) {
            C0487 c0487 = this.f99204110411;
            Intrinsics.checkNotNullExpressionValue(type, "typeToken");
            listEmptyList = (ArrayDeque) c0487.m4001042404240424(strM30570467046704670468, type);
            int i3 = f98604480448;
            if (((f98804480448 + i3) * i3) % f985044804480448 != m281804480448()) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        String str = (String) listSplit$default.get(1);
        Iterable<AntiReplay> iterable = listEmptyList;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (AntiReplay antiReplay : iterable) {
                if (((f98604480448 + m281704480448()) * f98604480448) % f985044804480448 != f98704480448) {
                    f98604480448 = m28190448();
                    f98704480448 = 9;
                }
                if (Intrinsics.areEqual(antiReplay.getMessageId(), str)) {
                    throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Replay detection duplicate message ID");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (z) {
                arrayList.add(obj);
            } else {
                AntiReplay antiReplay2 = (AntiReplay) obj;
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i4 = f98604480448;
                if ((i4 * (i4 + f98804480448)) % f985044804480448 != 0) {
                    f98604480448 = 33;
                    f98704480448 = 40;
                }
                if (jCurrentTimeMillis - antiReplay2.getMessageTs() >= j) {
                    int i5 = f98604480448;
                    if ((i5 * (f98804480448 + i5)) % f985044804480448 != 0) {
                        f98604480448 = 85;
                        f98704480448 = m28190448();
                    }
                } else {
                    arrayList.add(obj);
                    z = true;
                }
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        mutableList.add(new AntiReplay(str, epochFromDateTime$sse_stNormalRelease));
        this.f99304110411.m307804670467(EnumC0279.f1082041C041C, "replayDetectionList", this.f99204110411.m40000424042404240424(mutableList));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ѧ0467ѧѧѧѧѧ, reason: contains not printable characters */
    private final byte[] m28400467(byte[] bArr) throws InMobileFailedException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = f98604480448;
            if (((f98804480448 + i) * i) % f985044804480448 != f98704480448) {
                f98604480448 = 57;
                f98704480448 = 46;
            }
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
                int i2 = f98604480448;
                if ((i2 * (f98804480448 + i2)) % f985044804480448 != 0) {
                    f98604480448 = m28190448();
                    f98704480448 = 90;
                }
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i3 = gZIPInputStream.read(bArr2);
                        if (i3 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i3);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(byteArrayOutputStream, th);
                            throw th;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    int i4 = f98604480448;
                    if (((f98804480448 + i4) * i4) % f985044804480448 != m281804480448()) {
                        f98604480448 = 96;
                        f98704480448 = m28190448();
                    }
                    CloseableKt.closeFinally(gZIPInputStream, (Throwable) null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "out.toByteArray()");
                    CloseableKt.closeFinally(byteArrayOutputStream, (Throwable) null);
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(gZIPInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Exception e) {
            C0456.f1863043E043E.m3807047F047F047F047F("GZIP_DECOMPRESS_ERROR", e);
            throw new InMobileFailedException("INVALID_OPAQUE_OBJECT", "Failed to decompress payload");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX INFO: renamed from: ѧѧѧ0467ѧѧѧ, reason: contains not printable characters */
    private final void m28410467(byte[] bArr, byte[] bArr2, HeaderData headerData, Payload payload) throws InvalidResponseException {
        byte[] bytes = payload.getHeader().getDigest().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        int i = f98604480448;
        if (((f98804480448 + i) * i) % f985044804480448 != m281804480448()) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        byte[] bArrM3937047F047F047F = C0476.m3937047F047F047F(payload.getIntegrity().getSignature());
        String strM30570467046704670467 = C0303.m30570467046704670467(this.f99304110411, EnumC0279.f1082041C041C, "replayDetectionStatus", null, 4, null);
        if (strM30570467046704670467 == null || StringsKt.isBlank(strM30570467046704670467)) {
            strM30570467046704670467 = "enable";
        }
        if (Intrinsics.areEqual(strM30570467046704670467, "enable") && !headerData.getHeaderDataCrypto().getBroadcastMessage()) {
            m283904670467(headerData.getHeaderDataAntiReplay());
        }
        if (!this.f9950411.mo3096046B046B046B046B(bArr, bytes, bArrM3937047F047F047F)) {
            InvalidResponseException invalidResponseException = new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Failed to validate response payload signature");
            int i2 = f98604480448;
            if ((i2 * (f98804480448 + i2)) % f985044804480448 == 0) {
                throw invalidResponseException;
            }
            f98604480448 = 27;
            f98704480448 = 88;
            throw invalidResponseException;
        }
        if (Intrinsics.areEqual(headerData.getHeaderDataCrypto().getBodyMd(), C0452.m3788043B043B043B(C0452.m3786043B043B043B043B043B(bArr2)))) {
            return;
        }
        InvalidResponseException invalidResponseException2 = new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Failed to validate response digest");
        int i3 = f98604480448;
        if ((i3 * (f98804480448 + i3)) % f985044804480448 == 0) {
            throw invalidResponseException2;
        }
        f98604480448 = 33;
        f98704480448 = m28190448();
        throw invalidResponseException2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX INFO: renamed from: Ѥ0464046404640464Ѥ0464, reason: contains not printable characters */
    public final Object m284204640464046404640464(List<String> list, String str, Continuation<? super Payload> continuation) {
        ApplicationObject applicationObjectM2836046404640464;
        List<String> list2 = list;
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i = f98604480448;
        if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
            f98604480448 = 11;
            f98704480448 = m28190448();
        }
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = f98604480448;
                if (((f98804480448 + i2) * i2) % m2816044804480448() != f98704480448) {
                    f98604480448 = m28190448();
                    f98704480448 = m28190448();
                }
                for (String str3 : arrayList) {
                    if (str3 != null) {
                        arrayList2.add(str3);
                    }
                }
                int i3 = f98604480448;
                if ((i3 * (f98804480448 + i3)) % m2816044804480448() != 0) {
                    f98604480448 = m28190448();
                    f98704480448 = 74;
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                int i4 = f98604480448;
                if (((f98804480448 + i4) * i4) % f985044804480448 != f98704480448) {
                    f98604480448 = m28190448();
                    f98704480448 = m28190448();
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new ApplicationObject("request", new SigFileAppObjData((String) it2.next(), list.size() == 1 ? str : null)));
                }
                List mutableList = CollectionsKt.toMutableList(arrayList3);
                if (list.contains("model") && (applicationObjectM2836046404640464 = m2836046404640464()) != null) {
                    Boxing.boxBoolean(mutableList.add(applicationObjectM2836046404640464));
                }
                return m2834046404640464(this, null, mutableList, null, null, null, continuation, 29, null);
            }
            String str4 = (String) it.next();
            switch (str4.hashCode()) {
                case -2007264100:
                    int iM28190448 = m28190448();
                    if ((iM28190448 * (f98804480448 + iM28190448)) % m2816044804480448() != 0) {
                        f98604480448 = 91;
                        f98704480448 = m28190448();
                    }
                    if (str4.equals("MW_SIG")) {
                        str2 = "malware";
                    }
                    break;
                case 3506402:
                    if (str4.equals("root")) {
                        str2 = "root";
                    }
                    break;
                case 617064404:
                    if (str4.equals("ROOT_SIG")) {
                        str2 = "root";
                    }
                    break;
                case 782351549:
                    if (str4.equals("LOG_CONFIG")) {
                        str2 = "log_config";
                    }
                    break;
                case 834063317:
                    if (str4.equals("malware")) {
                        str2 = "malware";
                    }
                    break;
            }
            arrayList.add(str2);
        }
    }

    /* JADX INFO: renamed from: Ѥ046404640464Ѥ04640464, reason: contains not printable characters */
    public final Object m284304640464046404640464(Map<String, String> map, String str, Continuation<? super Payload> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C0261(map, str, null), continuation);
        int i = f98604480448;
        if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98804480448 = m28190448();
        }
        return objCoroutineScope;
    }

    /* JADX INFO: renamed from: Ѥ04640464Ѥ046404640464, reason: contains not printable characters */
    public final Object m284404640464046404640464(Continuation<? super Payload> continuation) {
        ApplicationObject applicationObject = new ApplicationObject("unregister", (IAppObjectData) null, 2, (DefaultConstructorMarker) null);
        int i = f98604480448;
        int i2 = (f98804480448 + i) * i;
        int iM2816044804480448 = m2816044804480448();
        int i3 = f98604480448;
        if ((i3 * (f98804480448 + i3)) % f985044804480448 != 0) {
            f98604480448 = 66;
            f98704480448 = 3;
        }
        if (i2 % iM2816044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
            int i4 = f98604480448;
            if ((i4 * (f98804480448 + i4)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = 89;
            }
        }
        return m2834046404640464(this, applicationObject, null, null, null, null, continuation, 30, null);
    }

    /* JADX INFO: renamed from: Ѥ0464Ѥ04640464Ѥ0464, reason: contains not printable characters */
    public final Object m28450464046404640464(String str, String str2, String str3, String str4, Continuation<? super Payload> continuation) {
        InAuthenticateAppObjData inAuthenticateAppObjData = new InAuthenticateAppObjData((String) null, (String) null, str, str2, str4, str3, 3, (DefaultConstructorMarker) null);
        int i = f98604480448;
        if ((i * (m281704480448() + i)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        int i2 = f98604480448;
        if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
            f98604480448 = 83;
            f98704480448 = m28190448();
            if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
                f98604480448 = 26;
                f98704480448 = 94;
            }
        }
        return m2834046404640464(this, new ApplicationObject("acknowledge_inauthenticate_message", inAuthenticateAppObjData), null, null, null, null, continuation, 30, null);
    }

    /* JADX INFO: renamed from: Ѥ0464ѤѤ046404640464, reason: contains not printable characters */
    public final Object m28460464046404640464(List<? extends EnumC0085> list, Continuation<? super Map<String, ? extends List<?>>> continuation) {
        List<EnumC0085> listM251204000400 = C0177.f624040E040E040E040E.m251204000400(list);
        int i = f98604480448;
        if (((f98804480448 + i) * i) % f985044804480448 != f98704480448) {
            f98604480448 = 56;
            f98704480448 = m28190448();
        }
        int i2 = f98604480448;
        if ((i2 * (f98804480448 + i2)) % f985044804480448 != 0) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C0276(listM251204000400, this, null), continuation);
        if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
            f98604480448 = m28190448();
            f98704480448 = m28190448();
        }
        return objCoroutineScope;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x0203  */
    /* JADX WARN: Code duplicated, block: B:60:0x0239  */
    /* JADX WARN: Code duplicated, block: B:63:0x025a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0267  */
    /* JADX WARN: Code duplicated, block: B:70:0x02d1 A[LOOP:0: B:68:0x02cb->B:70:0x02d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:78:0x0321  */
    /* JADX WARN: Code duplicated, block: B:81:0x032f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0351 A[RETURN] */
    /* JADX INFO: renamed from: Ѥ0464ѤѤѤ04640464, reason: contains not printable characters */
    public final Object m2847046404640464(List<? extends EnumC0085> list, boolean z, Map<String, String> map, String str, DisabledLogs disabledLogs, MLScoringLog mLScoringLog, Continuation<? super Payload> continuation) {
        C0263 c0263;
        int i;
        Map<String, String> map2;
        DisabledLogs disabledLogs2;
        boolean z2;
        List list2;
        List<? extends EnumC0085> list3;
        String str2;
        C0259 c0259;
        Ref.ObjectRef objectRef;
        long jCurrentTimeMillis;
        Map<String, String> map3;
        List<? extends EnumC0085> list4;
        C0076 c0076;
        boolean z3;
        String str3;
        List<? extends EnumC0085> list5;
        List list6;
        long j;
        C0076 c0077;
        Map<String, String> map4;
        C0259 c02510;
        DisabledLogs disabledLogs3;
        String str4;
        Ref.ObjectRef objectRef2;
        String str5;
        Object objM28460464046404640464;
        List<? extends EnumC0085> list7;
        Ref.ObjectRef objectRef3;
        String formattedDateTime$sse_stNormalRelease;
        String str6;
        ArrayList arrayList;
        Iterator<T> it;
        List mutableList;
        int i2;
        Object obj;
        List list8;
        List list9;
        C0259 c02511;
        Object objAwait;
        List list10;
        C0259 c02512;
        int i3;
        Object objM2834046404640464;
        if (continuation instanceof C0263) {
            c0263 = (C0263) continuation;
            int i4 = c0263.f1008041104110411;
            int i5 = f98604480448;
            if ((i5 * (f98804480448 + i5)) % f985044804480448 != 0) {
                f98604480448 = 38;
                f98704480448 = m28190448();
            }
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0263.f1008041104110411 -= Integer.MIN_VALUE;
            } else {
                c0263 = new C0263(continuation);
            }
        } else {
            c0263 = new C0263(continuation);
        }
        C0263 c0264 = c0263;
        Object obj2 = c0264.f101104110411;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c0264.f1008041104110411;
        if (i6 == 0) {
            i = 43;
            ResultKt.throwOnFailure(obj2);
            ArrayList arrayList2 = new ArrayList();
            int i7 = f98604480448;
            if ((i7 * (m281704480448() + i7)) % f985044804480448 != 0) {
                f98604480448 = 23;
                f98704480448 = m28190448();
            }
            C0089 c0089 = this.f990041104110411;
            C0058.C0060 c0060 = C0058.C0060.f80046304630463;
            List<? extends C0114<?>> listListOf = CollectionsKt.listOf(new C0114[]{c0060.m194504540454045404540454(), c0060.m1946045404540454()});
            c0264.f10060411041104110411 = this;
            c0264.f101604110411 = list;
            map2 = map;
            c0264.f1010041104110411 = map2;
            c0264.f1013041104110411 = str;
            disabledLogs2 = disabledLogs;
            c0264.f10070411041104110411 = disabledLogs2;
            c0264.f1015041104110411 = arrayList2;
            z2 = z;
            c0264.f100504110411041104110411 = z2;
            c0264.f1008041104110411 = 1;
            Object objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0264);
            int i8 = f98604480448;
            if (((f98804480448 + i8) * i8) % f985044804480448 != f98704480448) {
                f98604480448 = m28190448();
                f98704480448 = 1;
            }
            if (objM209004230423042304230423 != coroutine_suspended) {
                list2 = arrayList2;
                obj2 = objM209004230423042304230423;
                list3 = list;
                str2 = str;
                c0259 = this;
            }
            return coroutine_suspended;
        }
        if (i6 == 1) {
            i = 43;
            boolean z4 = c0264.f100504110411041104110411;
            list2 = (List) c0264.f1015041104110411;
            DisabledLogs disabledLogs4 = (DisabledLogs) c0264.f10070411041104110411;
            str2 = (String) c0264.f1013041104110411;
            int i9 = f98604480448;
            if ((i9 * (f98804480448 + i9)) % f985044804480448 != 0) {
                f98604480448 = 58;
                f98704480448 = 43;
            }
            map2 = (Map) c0264.f1010041104110411;
            list3 = (List) c0264.f101604110411;
            c0259 = (C0259) c0264.f10060411041104110411;
            ResultKt.throwOnFailure(obj2);
            z2 = z4;
            disabledLogs2 = disabledLogs4;
        } else {
            if (i6 == 2) {
                i = 43;
                j = c0264.f10170411;
                z3 = c0264.f100504110411041104110411;
                objectRef2 = (Ref.ObjectRef) c0264.f10120411041104110411;
                c0077 = (C0076) c0264.f10090411041104110411;
                list6 = (List) c0264.f1015041104110411;
                disabledLogs3 = (DisabledLogs) c0264.f10070411041104110411;
                str4 = (String) c0264.f1013041104110411;
                map4 = (Map) c0264.f1010041104110411;
                list5 = (List) c0264.f101604110411;
                c02510 = (C0259) c0264.f10060411041104110411;
                ResultKt.throwOnFailure(obj2);
                List list11 = list6;
                c0076 = c0077;
                jCurrentTimeMillis = j;
                list2 = list11;
                objectRef = objectRef2;
                list4 = list5;
                map3 = map4;
                str3 = str4;
                disabledLogs2 = disabledLogs3;
                c0259 = c02510;
                str5 = (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m194504540454045404540454());
                if (str5 != null) {
                    if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
                        f98604480448 = 98;
                        f98704480448 = m28190448();
                    }
                    Boxing.boxBoolean(list2.add(AFATokenApplicationObject.Companion.create(str5)));
                }
                c0264.f10060411041104110411 = c0259;
                c0264.f101604110411 = list4;
                c0264.f1010041104110411 = map3;
                c0264.f1013041104110411 = str3;
                c0264.f10070411041104110411 = disabledLogs2;
                c0264.f1015041104110411 = list2;
                c0264.f10090411041104110411 = c0076;
                c0264.f10120411041104110411 = objectRef;
                c0264.f100504110411041104110411 = z3;
                c0264.f10170411 = jCurrentTimeMillis;
                c0264.f1008041104110411 = 3;
                objM28460464046404640464 = c0259.m28460464046404640464(list4, c0264);
                if (objM28460464046404640464 != coroutine_suspended) {
                    list7 = list4;
                    objectRef3 = objectRef;
                    obj2 = objM28460464046404640464;
                    List<? extends EnumC0085> list12 = list7;
                    String str7 = str3;
                    Map map5 = (Map) obj2;
                    formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                    float fCurrentTimeMillis = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                    if (map3 != null) {
                        i3 = f98604480448;
                        if ((i3 * (f98804480448 + i3)) % m2816044804480448() != 0) {
                            f98604480448 = 68;
                            f98704480448 = 84;
                        }
                        Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                    }
                    str6 = str7;
                    list2.add(new LogsApplicationObject((String) null, map5, (String) null, (String) null, str7, formattedDateTime$sse_stNormalRelease, f984041104110411, (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m1946045404540454()), fCurrentTimeMillis, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                    List<? extends EnumC0085> list13 = list12;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list13, 10));
                    it = list13.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((EnumC0085) it.next()).m2072043B043B043B043B043B());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    i2 = f98604480448;
                    if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
                        f98604480448 = i;
                        f98704480448 = m28190448();
                    }
                    if (z3) {
                        mutableList.add("android_message_digest");
                        Object obj3 = objectRef3.element;
                        Intrinsics.checkNotNull(obj3);
                        c0264.f10060411041104110411 = c0259;
                        c0264.f101604110411 = str6;
                        c0264.f1010041104110411 = disabledLogs2;
                        c0264.f1013041104110411 = list2;
                        c0264.f10070411041104110411 = mutableList;
                        obj = null;
                        c0264.f1015041104110411 = null;
                        c0264.f10090411041104110411 = null;
                        c0264.f10120411041104110411 = null;
                        c0264.f1008041104110411 = 4;
                        objAwait = ((Deferred) obj3).await(c0264);
                        if (objAwait != coroutine_suspended) {
                            obj2 = objAwait;
                            list10 = mutableList;
                            c02512 = c0259;
                        }
                    } else {
                        obj = null;
                        list8 = mutableList;
                        list9 = list2;
                        c02511 = c0259;
                        DisabledLogs disabledLogs5 = disabledLogs2;
                        c0264.f10060411041104110411 = obj;
                        c0264.f101604110411 = obj;
                        c0264.f1010041104110411 = obj;
                        c0264.f1013041104110411 = obj;
                        c0264.f10070411041104110411 = obj;
                        c0264.f1015041104110411 = obj;
                        c0264.f10090411041104110411 = obj;
                        c0264.f10120411041104110411 = obj;
                        c0264.f1008041104110411 = 5;
                        objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs5, list8, c0264, 1, null);
                        if (objM2834046404640464 == coroutine_suspended) {
                            return objM2834046404640464;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i6 == 3) {
                jCurrentTimeMillis = c0264.f10170411;
                z3 = c0264.f100504110411041104110411;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) c0264.f10120411041104110411;
                c0076 = (C0076) c0264.f10090411041104110411;
                int i10 = f98604480448;
                if ((i10 * (m281704480448() + i10)) % f985044804480448 != 0) {
                    f98604480448 = m28190448();
                    f98704480448 = m28190448();
                }
                List list14 = (List) c0264.f1015041104110411;
                disabledLogs2 = (DisabledLogs) c0264.f10070411041104110411;
                str3 = (String) c0264.f1013041104110411;
                map3 = (Map) c0264.f1010041104110411;
                i = 43;
                List<? extends EnumC0085> list15 = (List) c0264.f101604110411;
                C0259 c02513 = (C0259) c0264.f10060411041104110411;
                ResultKt.throwOnFailure(obj2);
                list7 = list15;
                objectRef3 = objectRef4;
                list2 = list14;
                c0259 = c02513;
                List<? extends EnumC0085> list16 = list7;
                String str8 = str3;
                Map map6 = (Map) obj2;
                formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                float fCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                if (map3 != null) {
                    i3 = f98604480448;
                    if ((i3 * (f98804480448 + i3)) % m2816044804480448() != 0) {
                        f98604480448 = 68;
                        f98704480448 = 84;
                    }
                    Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                }
                str6 = str8;
                list2.add(new LogsApplicationObject((String) null, map6, (String) null, (String) null, str8, formattedDateTime$sse_stNormalRelease, f984041104110411, (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m1946045404540454()), fCurrentTimeMillis2, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                List<? extends EnumC0085> list17 = list16;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
                it = list17.iterator();
                while (it.hasNext()) {
                    arrayList.add(((EnumC0085) it.next()).m2072043B043B043B043B043B());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                i2 = f98604480448;
                if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
                    f98604480448 = i;
                    f98704480448 = m28190448();
                }
                if (z3) {
                    mutableList.add("android_message_digest");
                    Object obj4 = objectRef3.element;
                    Intrinsics.checkNotNull(obj4);
                    c0264.f10060411041104110411 = c0259;
                    c0264.f101604110411 = str6;
                    c0264.f1010041104110411 = disabledLogs2;
                    c0264.f1013041104110411 = list2;
                    c0264.f10070411041104110411 = mutableList;
                    obj = null;
                    c0264.f1015041104110411 = null;
                    c0264.f10090411041104110411 = null;
                    c0264.f10120411041104110411 = null;
                    c0264.f1008041104110411 = 4;
                    objAwait = ((Deferred) obj4).await(c0264);
                    if (objAwait != coroutine_suspended) {
                        obj2 = objAwait;
                        list10 = mutableList;
                        c02512 = c0259;
                    }
                } else {
                    obj = null;
                    list8 = mutableList;
                    list9 = list2;
                    c02511 = c0259;
                    DisabledLogs disabledLogs6 = disabledLogs2;
                    c0264.f10060411041104110411 = obj;
                    c0264.f101604110411 = obj;
                    c0264.f1010041104110411 = obj;
                    c0264.f1013041104110411 = obj;
                    c0264.f10070411041104110411 = obj;
                    c0264.f1015041104110411 = obj;
                    c0264.f10090411041104110411 = obj;
                    c0264.f10120411041104110411 = obj;
                    c0264.f1008041104110411 = 5;
                    objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs6, list8, c0264, 1, null);
                    if (objM2834046404640464 == coroutine_suspended) {
                        return objM2834046404640464;
                    }
                }
                return coroutine_suspended;
            }
            if (i6 != 4) {
                if (i6 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return obj2;
            }
            list10 = (List) c0264.f10070411041104110411;
            list2 = (List) c0264.f1013041104110411;
            DisabledLogs disabledLogs7 = (DisabledLogs) c0264.f1010041104110411;
            str6 = (String) c0264.f101604110411;
            c02512 = (C0259) c0264.f10060411041104110411;
            ResultKt.throwOnFailure(obj2);
            disabledLogs2 = disabledLogs7;
            obj = null;
        }
        list2.add((IApplicationObject) obj2);
        list8 = list10;
        list9 = list2;
        c02511 = c02512;
        DisabledLogs disabledLogs8 = disabledLogs2;
        c0264.f10060411041104110411 = obj;
        c0264.f101604110411 = obj;
        c0264.f1010041104110411 = obj;
        c0264.f1013041104110411 = obj;
        c0264.f10070411041104110411 = obj;
        c0264.f1015041104110411 = obj;
        c0264.f10090411041104110411 = obj;
        c0264.f10120411041104110411 = obj;
        c0264.f1008041104110411 = 5;
        objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs8, list8, c0264, 1, null);
        if (objM2834046404640464 == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objM2834046404640464;
        C0076 c0078 = (C0076) obj2;
        objectRef = new Ref.ObjectRef();
        jCurrentTimeMillis = System.currentTimeMillis();
        if (z2) {
            C0271 c0271 = new C0271(objectRef, c0259, null);
            c0264.f10060411041104110411 = c0259;
            c0264.f101604110411 = list3;
            c0264.f1010041104110411 = map2;
            c0264.f1013041104110411 = str2;
            c0264.f10070411041104110411 = disabledLogs2;
            c0264.f1015041104110411 = list2;
            c0264.f10090411041104110411 = c0078;
            c0264.f10120411041104110411 = objectRef;
            c0264.f100504110411041104110411 = z2;
            c0264.f10170411 = jCurrentTimeMillis;
            c0264.f1008041104110411 = 2;
            if (CoroutineScopeKt.coroutineScope(c0271, c0264) != coroutine_suspended) {
                list5 = list3;
                list6 = list2;
                j = jCurrentTimeMillis;
                c0077 = c0078;
                z3 = z2;
                map4 = map2;
                c02510 = c0259;
                disabledLogs3 = disabledLogs2;
                str4 = str2;
                objectRef2 = objectRef;
                List list18 = list6;
                c0076 = c0077;
                jCurrentTimeMillis = j;
                list2 = list18;
                objectRef = objectRef2;
                list4 = list5;
                map3 = map4;
                str3 = str4;
                disabledLogs2 = disabledLogs3;
                c0259 = c02510;
                str5 = (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m194504540454045404540454());
                if (str5 != null) {
                    if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
                        f98604480448 = 98;
                        f98704480448 = m28190448();
                    }
                    Boxing.boxBoolean(list2.add(AFATokenApplicationObject.Companion.create(str5)));
                }
                c0264.f10060411041104110411 = c0259;
                c0264.f101604110411 = list4;
                c0264.f1010041104110411 = map3;
                c0264.f1013041104110411 = str3;
                c0264.f10070411041104110411 = disabledLogs2;
                c0264.f1015041104110411 = list2;
                c0264.f10090411041104110411 = c0076;
                c0264.f10120411041104110411 = objectRef;
                c0264.f100504110411041104110411 = z3;
                c0264.f10170411 = jCurrentTimeMillis;
                c0264.f1008041104110411 = 3;
                objM28460464046404640464 = c0259.m28460464046404640464(list4, c0264);
                if (objM28460464046404640464 != coroutine_suspended) {
                    list7 = list4;
                    objectRef3 = objectRef;
                    obj2 = objM28460464046404640464;
                    List<? extends EnumC0085> list19 = list7;
                    String str9 = str3;
                    Map map7 = (Map) obj2;
                    formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                    float fCurrentTimeMillis3 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                    if (map3 != null) {
                        i3 = f98604480448;
                        if ((i3 * (f98804480448 + i3)) % m2816044804480448() != 0) {
                            f98604480448 = 68;
                            f98704480448 = 84;
                        }
                        Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                    }
                    str6 = str9;
                    list2.add(new LogsApplicationObject((String) null, map7, (String) null, (String) null, str9, formattedDateTime$sse_stNormalRelease, f984041104110411, (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m1946045404540454()), fCurrentTimeMillis3, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                    List<? extends EnumC0085> list110 = list19;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list110, 10));
                    it = list110.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((EnumC0085) it.next()).m2072043B043B043B043B043B());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    i2 = f98604480448;
                    if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
                        f98604480448 = i;
                        f98704480448 = m28190448();
                    }
                    if (z3) {
                        mutableList.add("android_message_digest");
                        Object obj5 = objectRef3.element;
                        Intrinsics.checkNotNull(obj5);
                        c0264.f10060411041104110411 = c0259;
                        c0264.f101604110411 = str6;
                        c0264.f1010041104110411 = disabledLogs2;
                        c0264.f1013041104110411 = list2;
                        c0264.f10070411041104110411 = mutableList;
                        obj = null;
                        c0264.f1015041104110411 = null;
                        c0264.f10090411041104110411 = null;
                        c0264.f10120411041104110411 = null;
                        c0264.f1008041104110411 = 4;
                        objAwait = ((Deferred) obj5).await(c0264);
                        if (objAwait != coroutine_suspended) {
                            obj2 = objAwait;
                            list10 = mutableList;
                            c02512 = c0259;
                            list2.add((IApplicationObject) obj2);
                            list8 = list10;
                            list9 = list2;
                            c02511 = c02512;
                            DisabledLogs disabledLogs9 = disabledLogs2;
                            c0264.f10060411041104110411 = obj;
                            c0264.f101604110411 = obj;
                            c0264.f1010041104110411 = obj;
                            c0264.f1013041104110411 = obj;
                            c0264.f10070411041104110411 = obj;
                            c0264.f1015041104110411 = obj;
                            c0264.f10090411041104110411 = obj;
                            c0264.f10120411041104110411 = obj;
                            c0264.f1008041104110411 = 5;
                            objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs9, list8, c0264, 1, null);
                            if (objM2834046404640464 == coroutine_suspended) {
                                return objM2834046404640464;
                            }
                        }
                    } else {
                        obj = null;
                        list8 = mutableList;
                        list9 = list2;
                        c02511 = c0259;
                        DisabledLogs disabledLogs10 = disabledLogs2;
                        c0264.f10060411041104110411 = obj;
                        c0264.f101604110411 = obj;
                        c0264.f1010041104110411 = obj;
                        c0264.f1013041104110411 = obj;
                        c0264.f10070411041104110411 = obj;
                        c0264.f1015041104110411 = obj;
                        c0264.f10090411041104110411 = obj;
                        c0264.f10120411041104110411 = obj;
                        c0264.f1008041104110411 = 5;
                        objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs10, list8, c0264, 1, null);
                        if (objM2834046404640464 == coroutine_suspended) {
                            return objM2834046404640464;
                        }
                    }
                }
            }
        } else {
            map3 = map2;
            list4 = list3;
            c0076 = c0078;
            z3 = z2;
            str3 = str2;
            str5 = (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m194504540454045404540454());
            if (str5 != null) {
                if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
                    f98604480448 = 98;
                    f98704480448 = m28190448();
                }
                Boxing.boxBoolean(list2.add(AFATokenApplicationObject.Companion.create(str5)));
            }
            c0264.f10060411041104110411 = c0259;
            c0264.f101604110411 = list4;
            c0264.f1010041104110411 = map3;
            c0264.f1013041104110411 = str3;
            c0264.f10070411041104110411 = disabledLogs2;
            c0264.f1015041104110411 = list2;
            c0264.f10090411041104110411 = c0076;
            c0264.f10120411041104110411 = objectRef;
            c0264.f100504110411041104110411 = z3;
            c0264.f10170411 = jCurrentTimeMillis;
            c0264.f1008041104110411 = 3;
            objM28460464046404640464 = c0259.m28460464046404640464(list4, c0264);
            if (objM28460464046404640464 != coroutine_suspended) {
                list7 = list4;
                objectRef3 = objectRef;
                obj2 = objM28460464046404640464;
                List<? extends EnumC0085> list111 = list7;
                String str10 = str3;
                Map map8 = (Map) obj2;
                formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                float fCurrentTimeMillis4 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                if (map3 != null) {
                    i3 = f98604480448;
                    if ((i3 * (f98804480448 + i3)) % m2816044804480448() != 0) {
                        f98604480448 = 68;
                        f98704480448 = 84;
                    }
                    Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                }
                str6 = str10;
                list2.add(new LogsApplicationObject((String) null, map8, (String) null, (String) null, str10, formattedDateTime$sse_stNormalRelease, f984041104110411, (String) c0076.m2032045404540454(C0058.C0060.f80046304630463.m1946045404540454()), fCurrentTimeMillis4, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                List<? extends EnumC0085> list112 = list111;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list112, 10));
                it = list112.iterator();
                while (it.hasNext()) {
                    arrayList.add(((EnumC0085) it.next()).m2072043B043B043B043B043B());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                i2 = f98604480448;
                if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
                    f98604480448 = i;
                    f98704480448 = m28190448();
                }
                if (z3) {
                    mutableList.add("android_message_digest");
                    Object obj6 = objectRef3.element;
                    Intrinsics.checkNotNull(obj6);
                    c0264.f10060411041104110411 = c0259;
                    c0264.f101604110411 = str6;
                    c0264.f1010041104110411 = disabledLogs2;
                    c0264.f1013041104110411 = list2;
                    c0264.f10070411041104110411 = mutableList;
                    obj = null;
                    c0264.f1015041104110411 = null;
                    c0264.f10090411041104110411 = null;
                    c0264.f10120411041104110411 = null;
                    c0264.f1008041104110411 = 4;
                    objAwait = ((Deferred) obj6).await(c0264);
                    if (objAwait != coroutine_suspended) {
                        obj2 = objAwait;
                        list10 = mutableList;
                        c02512 = c0259;
                        list2.add((IApplicationObject) obj2);
                        list8 = list10;
                        list9 = list2;
                        c02511 = c02512;
                        DisabledLogs disabledLogs11 = disabledLogs2;
                        c0264.f10060411041104110411 = obj;
                        c0264.f101604110411 = obj;
                        c0264.f1010041104110411 = obj;
                        c0264.f1013041104110411 = obj;
                        c0264.f10070411041104110411 = obj;
                        c0264.f1015041104110411 = obj;
                        c0264.f10090411041104110411 = obj;
                        c0264.f10120411041104110411 = obj;
                        c0264.f1008041104110411 = 5;
                        objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs11, list8, c0264, 1, null);
                        if (objM2834046404640464 == coroutine_suspended) {
                            return objM2834046404640464;
                        }
                    }
                } else {
                    obj = null;
                    list8 = mutableList;
                    list9 = list2;
                    c02511 = c0259;
                    DisabledLogs disabledLogs12 = disabledLogs2;
                    c0264.f10060411041104110411 = obj;
                    c0264.f101604110411 = obj;
                    c0264.f1010041104110411 = obj;
                    c0264.f1013041104110411 = obj;
                    c0264.f10070411041104110411 = obj;
                    c0264.f1015041104110411 = obj;
                    c0264.f10090411041104110411 = obj;
                    c0264.f10120411041104110411 = obj;
                    c0264.f1008041104110411 = 5;
                    objM2834046404640464 = m2834046404640464(c02511, null, list9, str6, disabledLogs12, list8, c0264, 1, null);
                    if (objM2834046404640464 == coroutine_suspended) {
                        return objM2834046404640464;
                    }
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: ѤѤ046404640464Ѥ0464, reason: contains not printable characters */
    public final Object m28480464046404640464(List<String> list, String str, String str2, Continuation<? super Payload> continuation) {
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            String str4 = "MalwareSigfile";
            switch (str3.hashCode()) {
                case -2007264100:
                    if (!str3.equals("MW_SIG")) {
                        str4 = "";
                    }
                    break;
                case 3506402:
                    if (str3.equals("root")) {
                        str4 = "root";
                    } else {
                        int i = f98604480448;
                        if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
                            f98604480448 = m28190448();
                            f98704480448 = 23;
                        }
                        str4 = "";
                    }
                    break;
                case 617064404:
                    if (str3.equals("ROOT_SIG")) {
                        str4 = "root";
                    } else {
                        str4 = "";
                    }
                    break;
                case 782351549:
                    if (str3.equals("LOG_CONFIG")) {
                        int i2 = f98604480448;
                        if ((i2 * (m281704480448() + i2)) % f985044804480448 != 0) {
                            f98604480448 = 50;
                            f98704480448 = m28190448();
                        }
                        str4 = "log_config";
                    } else {
                        str4 = "";
                    }
                    break;
                case 834063317:
                    if (!str3.equals("malware")) {
                        str4 = "";
                    }
                    break;
                default:
                    str4 = "";
                    break;
            }
            arrayList.add(new ApplicationObject("request_delta", new DeltaAppObjData(str4, str, str2)));
        }
        int i3 = f98604480448;
        if (((f98804480448 + i3) * i3) % f985044804480448 != f98704480448) {
            f98604480448 = 44;
            f98704480448 = 5;
        }
        return m2834046404640464(this, null, arrayList, null, null, null, continuation, 29, null);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX INFO: renamed from: ѤѤ04640464Ѥ04640464, reason: contains not printable characters */
    public final Object m28490464046404640464(String str, Continuation<? super Payload> continuation) {
        InAuthenticatePendingMessageAppObjData inAuthenticatePendingMessageAppObjData;
        if (str != null) {
            inAuthenticatePendingMessageAppObjData = new InAuthenticatePendingMessageAppObjData((String) null, new InAuthenticateUniqueID(str), 1, (DefaultConstructorMarker) null);
            int iM28190448 = m28190448();
            if ((iM28190448 * (f98804480448 + iM28190448)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
        } else {
            inAuthenticatePendingMessageAppObjData = new InAuthenticatePendingMessageAppObjData((String) null, (InAuthenticateUniqueID) null, 3, (DefaultConstructorMarker) null);
            int i = f98604480448;
            if (((f98804480448 + i) * i) % f985044804480448 != f98704480448) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
        }
        return m2834046404640464(this, inAuthenticatePendingMessageAppObjData, null, null, null, null, continuation, 30, null);
    }

    /* JADX INFO: renamed from: ѤѤѤ0464046404640464, reason: contains not printable characters */
    public final Object m28500464046404640464(String str, Continuation<? super Payload> continuation) {
        if (str == null) {
            int i = f98604480448;
            if ((i * (f98804480448 + i)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
            str = "deviceToken";
        }
        InAuthenticateAppObjData inAuthenticateAppObjData = new InAuthenticateAppObjData((String) null, str, (String) null, (String) null, (String) null, (String) null, 61, (DefaultConstructorMarker) null);
        if (((m28190448() + m281704480448()) * m28190448()) % f985044804480448 != f98704480448) {
            f98604480448 = 76;
            f98704480448 = 61;
        }
        ApplicationObject applicationObject = new ApplicationObject("update_inauthenticate_enrollment", inAuthenticateAppObjData);
        int i2 = f98604480448;
        if (((f98804480448 + i2) * i2) % f985044804480448 != f98704480448) {
            f98604480448 = 95;
            f98704480448 = m28190448();
        }
        return m2834046404640464(this, applicationObject, null, null, null, null, continuation, 30, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX INFO: renamed from: ѧѧ0467ѧѧѧѧ, reason: contains not printable characters */
    public final Response m28510467(byte[] bArr) throws Exception {
        Intrinsics.checkNotNullParameter(bArr, "opaqueObject");
        Charset charset = Charsets.UTF_8;
        String str = new String(bArr, charset);
        byte[] bArrMo3098046B046B046B046B = null;
        if (!StringsKt.contains$default(str, "encryptedBody", false, 2, (Object) null)) {
            throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Invalid response from the server - " + str);
        }
        try {
            Payload payload = (Payload) this.f99204110411.m4001042404240424(str, Payload.class);
            C0487 c0487 = this.f99204110411;
            String str2 = new String(C0476.m3937047F047F047F(payload.getHeader().getData()), charset);
            if (((m28190448() + f98804480448) * m28190448()) % f985044804480448 != f98704480448) {
                f98604480448 = m28190448();
                f98704480448 = 49;
            }
            HeaderData headerData = (HeaderData) c0487.m4001042404240424(str2, HeaderData.class);
            if (headerData.getHeaderDataCrypto().getBroadcastMessage() && headerData.getHeaderDataCrypto().getBroadcastKey() != null) {
                byte[] bArrM306104670467 = C0303.m306104670467(this.f99304110411, EnumC0279.f1082041C041C, headerData.getHeaderDataCrypto().getBroadcastKey(), null, 4, null);
                if (((f98604480448 + m281704480448()) * f98604480448) % f985044804480448 != f98704480448) {
                    f98604480448 = 24;
                    f98704480448 = 73;
                }
                if (bArrM306104670467 != null) {
                    bArrMo3098046B046B046B046B = C0476.m3937047F047F047F(new String(bArrM306104670467, charset));
                }
            }
            if (bArrMo3098046B046B046B046B == null) {
                if (headerData.getHeaderDataCrypto().getWrappedSymEnckey() == null) {
                    throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Failed to validate response payload due to missing keys");
                }
                bArrMo3098046B046B046B046B = this.f9950411.mo3098046B046B046B046B(C0476.m3937047F047F047F(headerData.getHeaderDataCrypto().getWrappedSymEnckey()));
            }
            byte[] bArrMo3094046B046B046B046B = this.f9950411.mo3094046B046B046B046B(new SecretKeySpec(bArrMo3098046B046B046B046B, 0, bArrMo3098046B046B046B046B.length, "AES"), C0476.m3937047F047F047F(headerData.getHeaderDataCrypto().getIv()), C0476.m3937047F047F047F(payload.getEncryptedBody()));
            boolean gzip = payload.getHeader().getGzip();
            int i = f98604480448;
            if ((i * (m281704480448() + i)) % f985044804480448 != 0) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
            if (gzip) {
                bArrMo3094046B046B046B046B = m28400467(bArrMo3094046B046B046B046B);
            }
            C0303 c0303 = this.f99304110411;
            EnumC0279 enumC0279 = EnumC0279.f1080041C041C041C;
            int i2 = f98604480448;
            if (((f98804480448 + i2) * i2) % m2816044804480448() != f98704480448) {
                f98604480448 = m28190448();
                f98704480448 = m28190448();
            }
            c0303.m307804670467(enumC0279, "gzipSupport", String.valueOf(gzip));
            m28410467(this.f991041104110411.m31810407040704070407().m32150407040704070407(), bArrMo3094046B046B046B046B, headerData, payload);
            return (Response) this.f99204110411.m4001042404240424(new String(bArrMo3094046B046B046B046B, charset), Response.class);
        } catch (Exception e) {
            if (e instanceof InMobileException) {
                throw e;
            }
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "An unexpected error has occurred: " + message);
        }
    }
}
