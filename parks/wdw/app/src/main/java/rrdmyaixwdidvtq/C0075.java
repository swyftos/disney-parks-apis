package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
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
import com.inmobile.sse.models.IAppObjectData;
import com.inmobile.sse.models.IApplicationObject;
import com.inmobile.sse.models.ModelVersion;
import com.inmobile.sse.models.NameValuePair;
import com.inmobile.sse.models.Payload;
import com.inmobile.sse.models.Response;
import com.inmobile.sse.models.RiskModelRequestPayload;
import com.inmobile.sse.models.appobjectdata.CustomLogAppObjData;
import com.inmobile.sse.models.appobjectdata.DeltaAppObjData;
import com.inmobile.sse.models.appobjectdata.InAuthenticateAppObjData;
import com.inmobile.sse.models.appobjectdata.InAuthenticatePendingMessageAppObjData;
import com.inmobile.sse.models.appobjectdata.InAuthenticateUniqueID;
import com.inmobile.sse.models.appobjectdata.RegistrationAppObjData;
import com.inmobile.sse.models.appobjectdata.SigFileAppObjData;
import com.inmobile.sse.models.appobjects.AFATokenApplicationObject;
import com.inmobile.sse.models.appobjects.AmdApplicationObject;
import com.inmobile.sse.models.appobjects.ApplicationObject;
import com.inmobile.sse.models.appobjects.CustomApplicationObject;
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
import kotlinx.serialization.json.JsonArray;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wr0.b1;
import wr0.f1;
import wr0.i1;
import wr0.j1;
import wr0.p1;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0001iB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010!\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b$\u0010%Je\u00101\u001a\u00020\u001a2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001d2\u0006\u0010)\u001a\u00020(2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/H\u0086@ø\u0001\u0000¢\u0006\u0004\b1\u00102J=\u00105\u001a\u0002042\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b5\u00106J[\u00109\u001a\u00020\u001a2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001d2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dH\u0082@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020\u001a2\b\u0010;\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b<\u0010=J3\u0010?\u001a\u00020\u001a2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010*2\b\u0010>\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bB\u0010CJ1\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001dH\u0080@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001b\u0010H\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bH\u0010=J\u0013\u0010I\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001d\u0010K\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bK\u0010=J\u000f\u0010L\u001a\u00020\u0015H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bR\u0010QJ\u0015\u0010U\u001a\u00020T2\u0006\u0010S\u001a\u00020N¢\u0006\u0004\bU\u0010VJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bZ\u0010[J/\u0010`\u001a\u00020Y2\u0006\u0010\\\u001a\u00020N2\u0006\u0010]\u001a\u00020N2\u0006\u0010_\u001a\u00020^2\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\b`\u0010aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010gR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010h\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006j"}, d2 = {"Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "", "Landroid/content/Context;", "context", "Lcom/inmobile/sse/core/crypto/ICrypto;", "crypto", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/core/api/EntitlementsService;", "entitlementsService", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/core/crypto/ICrypto;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/sse/core/api/EntitlementsService;Lcom/inmobile/sse/core/InMobileStateManager;)V", "Lcom/inmobile/sse/models/IApplicationObject;", "generateAndroidMessageDigestAppObj", "()Lcom/inmobile/sse/models/IApplicationObject;", "", "confirmationId", "response", "eventId", "priority", "Lcom/inmobile/sse/models/Payload;", "generateCustomerResponsePayload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requestList", "fromVersion", "toVersion", "generateDeltaRequestPayload", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "version", "generateListRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/snapshots/Snapshots;", "snapshots", "", "includeAndroidMessageDigest", "", "customLog", "transactionId", "Lcom/inmobile/sse/models/DisabledLogs;", "instructionSetImpact", "Lcom/inmobile/MLScoringLog;", "mlPayload", "generateLogPayload", "(Ljava/util/List;ZLjava/util/Map;Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Lcom/inmobile/MLScoringLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localLogConfig", "Lcom/inmobile/sse/models/Metadata;", "generateMetadata", "(Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applicationObject", "applicationObjects", "generatePayload", "(Lcom/inmobile/sse/models/IApplicationObject;Ljava/util/List;Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "generateRegistrationPayload", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/models/appobjects/ApplicationObject;", "generateRiskModelRequestPayload", "()Lcom/inmobile/sse/models/appobjects/ApplicationObject;", "generateSnapshots$sse_stNormalRelease", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateSnapshots", "payload", "generateUbaPayload", "generateUnregisterPayload", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateUpdateDeviceTokenPayload", "getRandomString", "()Ljava/lang/String;", "", "data", "gzipCompress", "([B)[B", "gzipDecompress", "opaqueObject", "Lcom/inmobile/sse/models/Response;", "handlePayload", "([B)Lcom/inmobile/sse/models/Response;", "Lcom/inmobile/sse/models/HeaderDataAntiReplay;", "antiReplayObj", "", "runReplayDetection", "(Lcom/inmobile/sse/models/HeaderDataAntiReplay;)V", "serverPubKey", "decryptedBody", "Lcom/inmobile/sse/models/HeaderData;", "headerData", "validatePayload", "([B[BLcom/inmobile/sse/models/HeaderData;Lcom/inmobile/sse/models/Payload;)V", "Landroid/content/Context;", "Lcom/inmobile/sse/core/crypto/ICrypto;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/core/api/EntitlementsService;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Lcom/inmobile/sse/core/InMobileStateManager;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n*L\n1#1,875:1\n1549#2:876\n1620#2,3:877\n1603#2,9:880\n1855#2:889\n1856#2:891\n1612#2:892\n1549#2:893\n1620#2,3:894\n766#2:898\n857#2,2:899\n1549#2:901\n1620#2,3:902\n1549#2:905\n1620#2,3:906\n1549#2:939\n1620#2,3:940\n1747#2,3:943\n748#2,10:946\n1#3:890\n1#3:897\n6#4,10:909\n6#4,10:919\n6#4,10:929\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore\n*L\n248#1:876\n248#1:877,3\n257#1:880,9\n257#1:889\n257#1:891\n257#1:892\n257#1:893\n257#1:894,3\n285#1:898\n285#1:899,2\n286#1:901\n286#1:902,3\n388#1:905\n388#1:906,3\n733#1:939\n733#1:940,3\n858#1:943,3\n866#1:946,10\n257#1:890\n448#1:909,10\n464#1:919,10\n466#1:929,10\n*E\n"})
public final class C0075 {

    @NotNull
    public static final f h;

    @NotNull
    private static final String i;
    public static int j = 91;
    public static int k = 1;
    public static int l = 2;
    public static int m;

    @NotNull
    private final Context a;

    @NotNull
    private final wr0.i0 b;

    @NotNull
    private final p1 c;

    @NotNull
    private final wr0.h0 d;

    @NotNull
    private final j e;

    @NotNull
    private final C0080 f;

    @NotNull
    private final j0 g;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/models/Payload;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/models/Payload;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateRegistrationPayload$2", f = "OpaqueObjectCore.kt", i = {0, 0, 1, 1, 1}, l = {109, 123, 185}, m = "invokeSuspend", n = {"$this$coroutineScope", "appObjects", "appObjects", "idData", "accountGuid"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateRegistrationPayload$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,875:1\n3792#2:876\n4307#2,2:877\n37#3,2:879\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateRegistrationPayload$2\n*L\n140#1:876\n140#1:877,2\n140#1:879,2\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Payload>, Object> {
        public Object o;
        public Object p;
        public int q;
        private /* synthetic */ Object r;
        public final /* synthetic */ Map<String, String> t;
        public final /* synthetic */ String u;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/security/PublicKey;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/security/PublicKey;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateRegistrationPayload$2$clientPubKey$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0076a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super PublicKey>, Object> {
            public int o;
            public final /* synthetic */ C0075 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0076a(C0075 c0075, Continuation<? super C0076a> continuation) {
                super(2, continuation);
                this.p = c0075;
            }

            public static int k() {
                return 71;
            }

            public static int l() {
                return 2;
            }

            public static int m() {
                return 0;
            }

            public static int n() {
                return 1;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C0076a c0076a = new C0076a(this.p, continuation);
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
                int iK2 = k();
                int iN2 = (iK2 * (n() + iK2)) % l();
                return c0076a;
            }

            @Nullable
            public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super PublicKey> continuation) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
                Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                int iK2 = ((k() + n()) * k()) % l();
                m();
                return objInvokeSuspend;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
                int iK2 = k();
                int iN2 = (iK2 * (n() + iK2)) % l();
                return e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                if (((k() + n()) * k()) % l() != m()) {
                    int iK = k();
                    int iN = (iK * (n() + iK)) % l();
                }
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0075.l(this.p).j();
                    return C0075.l(this.p).k();
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iK2 = k();
                int iN2 = (iK2 * (n() + iK2)) % l();
                throw illegalStateException;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, String> map, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.t = map;
            this.u = str;
        }

        public static int k() {
            return 51;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C0075.this.new a(this.t, this.u, continuation);
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            aVar.r = obj;
            return aVar;
        }

        @Nullable
        public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Payload> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            a aVarCreate = create(p0Var, continuation);
            int iK2 = k();
            if ((iK2 * (l() + iK2)) % m() != 0) {
                int iK3 = ((k() + l()) * k()) % m();
                n();
            }
            return aVarCreate.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objE = e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return objE;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0181  */
        /* JADX WARN: Code duplicated, block: B:26:0x0189  */
        /* JADX WARN: Code duplicated, block: B:30:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:33:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:36:0x023a  */
        /* JADX WARN: Code duplicated, block: B:38:0x023e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0282 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x018c A[SYNTHETIC] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlinx.coroutines.p0 p0Var;
            List arrayList;
            Object objA;
            rrdmyaixwdidvtq.f fVar;
            Object objAwait;
            String str;
            NameValuePair[] nameValuePairArr;
            ArrayList arrayList2;
            int i;
            String str2;
            Map<String, String> map;
            Object objB;
            String str3;
            NameValuePair nameValuePair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.q;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                p0Var = (kotlinx.coroutines.p0) this.r;
                arrayList = new ArrayList();
                C0075 c0075 = C0075.this;
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                j jVarC = C0075.C(c0075);
                rrdmyaixwdidvtq.a.b bVar = rrdmyaixwdidvtq.a.b.a;
                wr0.o[] oVarArr = {bVar.d(), bVar.j(), bVar.g(), bVar.f(), bVar.e(), bVar.i()};
                int iK2 = k();
                int iL2 = (iK2 * (l() + iK2)) % m();
                List<? extends wr0.o<?>> listListOf = CollectionsKt.listOf(oVarArr);
                this.r = p0Var;
                this.o = arrayList;
                this.q = 1;
                objA = jVarC.a(listListOf, this);
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                arrayList = (List) this.o;
                p0Var = (kotlinx.coroutines.p0) this.r;
                ResultKt.throwOnFailure(obj);
                objA = obj;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                String str4 = (String) this.p;
                fVar = (rrdmyaixwdidvtq.f) this.o;
                List list = (List) this.r;
                ResultKt.throwOnFailure(obj);
                str = str4;
                arrayList = list;
                objAwait = obj;
            }
            byte[] encoded = ((PublicKey) objAwait).getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "clientPubKey.await().encoded");
            String strE = f1.e(encoded);
            String strH = C0075.h();
            rrdmyaixwdidvtq.a.b bVar2 = rrdmyaixwdidvtq.a.b.a;
            String str5 = (String) fVar.e(bVar2.e());
            nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) fVar.e(bVar2.j())), new NameValuePair("ia_id_2", (String) fVar.e(bVar2.g())), new NameValuePair("ia_id_3", (String) fVar.e(bVar2.e())), new NameValuePair("anomaly_id_1", (String) fVar.e(bVar2.f())), new NameValuePair("resilientID", (String) fVar.f(bVar2.i()))};
            arrayList2 = new ArrayList();
            int iK3 = ((k() + l()) * k()) % m();
            n();
            for (i = 0; i < 5; i++) {
                nameValuePair = nameValuePairArr[i];
                if (nameValuePair.getValue() != null) {
                    arrayList2.add(nameValuePair);
                }
            }
            ApplicationObject applicationObject = new ApplicationObject("registration_request", new RegistrationAppObjData((String) null, strE, strE, str, (String) null, Boxing.boxBoolean(true), Boxing.boxBoolean(true), strH, (String) null, str5, (String) null, Boxing.boxBoolean(true), (NameValuePair[]) arrayList2.toArray(new NameValuePair[0]), 1297, (DefaultConstructorMarker) null));
            wr0.o<String> oVarD = rrdmyaixwdidvtq.a.b.a.d();
            int iK4 = ((k() + l()) * k()) % m();
            n();
            str2 = (String) fVar.e(oVarD);
            if (str2 != null) {
                Boxing.boxBoolean(arrayList.add(AFATokenApplicationObject.Companion.create(str2)));
            }
            map = this.t;
            if (map != null) {
                int iK5 = ((k() + l()) * k()) % m();
                n();
                Boxing.boxBoolean(arrayList.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), map, 1, (DefaultConstructorMarker) null))));
            }
            arrayList.add(applicationObject);
            if (C0080.e(C0075.this.f, wr0.k0.f209042B042B, false, 2, null)) {
                str3 = this.u;
                if (str3 == null) {
                    str3 = "deviceToken";
                }
                arrayList.add(new ApplicationObject("inauthenticate_enrollment", new InAuthenticateAppObjData((String) null, str3, (String) null, (String) null, (String) null, (String) null, 61, (DefaultConstructorMarker) null)));
            }
            List list2 = arrayList;
            C0075 c0076 = C0075.this;
            int iK6 = k();
            int iL3 = (iK6 * (l() + iK6)) % m();
            this.r = null;
            this.o = null;
            this.p = null;
            this.q = 3;
            objB = C0075.B(c0076, null, list2, null, null, null, this, 29, null);
            if (objB != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objB;
            kotlinx.coroutines.p0 p0Var2 = p0Var;
            fVar = (rrdmyaixwdidvtq.f) objA;
            C0076a c0076a = new C0076a(C0075.this, null);
            int iK7 = k();
            int iL4 = (iK7 * (l() + iK7)) % m();
            kotlinx.coroutines.w0 w0VarB = kotlinx.coroutines.i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, c0076a, 3, (Object) null);
            String strC = C0075.r(C0075.this).a().c();
            this.r = arrayList;
            this.o = fVar;
            this.p = strC;
            this.q = 2;
            objAwait = w0VarB.await(this);
            if (objAwait != coroutine_suspended) {
                str = strC;
                byte[] encoded2 = ((PublicKey) objAwait).getEncoded();
                Intrinsics.checkNotNullExpressionValue(encoded2, "clientPubKey.await().encoded");
                String strE2 = f1.e(encoded2);
                String strH2 = C0075.h();
                rrdmyaixwdidvtq.a.b bVar3 = rrdmyaixwdidvtq.a.b.a;
                String str6 = (String) fVar.e(bVar3.e());
                nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) fVar.e(bVar3.j())), new NameValuePair("ia_id_2", (String) fVar.e(bVar3.g())), new NameValuePair("ia_id_3", (String) fVar.e(bVar3.e())), new NameValuePair("anomaly_id_1", (String) fVar.e(bVar3.f())), new NameValuePair("resilientID", (String) fVar.f(bVar3.i()))};
                arrayList2 = new ArrayList();
                int iK8 = ((k() + l()) * k()) % m();
                n();
                while (i < 5) {
                    nameValuePair = nameValuePairArr[i];
                    if (nameValuePair.getValue() != null) {
                        arrayList2.add(nameValuePair);
                    }
                }
                ApplicationObject applicationObject2 = new ApplicationObject("registration_request", new RegistrationAppObjData((String) null, strE2, strE2, str, (String) null, Boxing.boxBoolean(true), Boxing.boxBoolean(true), strH2, (String) null, str6, (String) null, Boxing.boxBoolean(true), (NameValuePair[]) arrayList2.toArray(new NameValuePair[0]), 1297, (DefaultConstructorMarker) null));
                wr0.o<String> oVarD2 = rrdmyaixwdidvtq.a.b.a.d();
                int iK9 = ((k() + l()) * k()) % m();
                n();
                str2 = (String) fVar.e(oVarD2);
                if (str2 != null) {
                    Boxing.boxBoolean(arrayList.add(AFATokenApplicationObject.Companion.create(str2)));
                }
                map = this.t;
                if (map != null) {
                    int iK10 = ((k() + l()) * k()) % m();
                    n();
                    Boxing.boxBoolean(arrayList.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis()), map, 1, (DefaultConstructorMarker) null))));
                }
                arrayList.add(applicationObject2);
                if (C0080.e(C0075.this.f, wr0.k0.f209042B042B, false, 2, null)) {
                    str3 = this.u;
                    if (str3 == null) {
                        str3 = "deviceToken";
                    }
                    arrayList.add(new ApplicationObject("inauthenticate_enrollment", new InAuthenticateAppObjData((String) null, str3, (String) null, (String) null, (String) null, (String) null, 61, (DefaultConstructorMarker) null)));
                }
                List list3 = arrayList;
                C0075 c0077 = C0075.this;
                int iK11 = k();
                int iL5 = (iK11 * (l() + iK11)) % m();
                this.r = null;
                this.o = null;
                this.p = null;
                this.q = 3;
                objB = C0075.B(c0077, null, list3, null, null, null, this, 29, null);
                if (objB != coroutine_suspended) {
                    return objB;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore", f = "OpaqueObjectCore.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {340, 346, 355, 392, 396}, m = "generateLogPayload", n = {"this", "snapshots", "customLog", "transactionId", "instructionSetImpact", "appObjects", "includeAndroidMessageDigest", "this", "snapshots", "customLog", "transactionId", "instructionSetImpact", "appObjects", "idData", "amdDeferred", "includeAndroidMessageDigest", "logTimerStart", "this", "snapshots", "customLog", "transactionId", "instructionSetImpact", "appObjects", "idData", "amdDeferred", "includeAndroidMessageDigest", "logTimerStart", "this", "transactionId", "instructionSetImpact", "appObjects", "localLogConfig"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class b extends ContinuationImpl {
        public int A;
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public Object t;
        public Object u;
        public Object v;
        public boolean w;
        public long x;
        public /* synthetic */ Object y;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public static int k() {
            return 69;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.y = obj;
            int iK = ((k() + n()) * k()) % l();
            m();
            this.A |= Integer.MIN_VALUE;
            C0075 c0075 = C0075.this;
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            return c0075.s(null, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/models/Payload;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/models/Payload;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2", f = "OpaqueObjectCore.kt", i = {0, 0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7}, l = {553, 561, 603, 605, 606, 607, 623, 630}, m = "invokeSuspend", n = {"$this$coroutineScope", "appObjects", "$this$coroutineScope", "$this$coroutineScope", "bodyDigest", "ivEncoded", "encryptedBody", "encryptedAesKey", "headerDataAntiReplay", "pubKeyEncoded", "gzip", "$this$coroutineScope", "bodyDigest", "ivEncoded", "encryptedBody", "headerDataAntiReplay", "gzip", "$this$coroutineScope", "bodyDigest", "encryptedBody", "headerDataAntiReplay", "gzip", "$this$coroutineScope", "encryptedBody", "headerDataAntiReplay", "gzip", "encryptedBody", "headerDigest", "signature", "gzip", "payloadHeader", "payloadIntegrity"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1"})
    public static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Payload>, Object> {
        public final /* synthetic */ IApplicationObject A;
        public final /* synthetic */ List<IApplicationObject> B;
        public final /* synthetic */ C0075 C;
        public final /* synthetic */ String D;
        public final /* synthetic */ DisabledLogs E;
        public final /* synthetic */ List<String> F;
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public Object t;
        public Object u;
        public Object v;
        public boolean w;
        public int x;
        public int y;
        private /* synthetic */ Object z;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$bodyDigest$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
            public int o;
            public final /* synthetic */ byte[] p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(byte[] bArr, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = bArr;
            }

            public static int k() {
                return 1;
            }

            public static int l() {
                return 96;
            }

            public static int m() {
                return 0;
            }

            public static int n() {
                return 2;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.p, continuation);
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) obj;
                Continuation<? super String> continuation = (Continuation) obj2;
                int iL = l();
                int iK = k();
                int iL2 = ((l() + k()) * l()) % n();
                m();
                if (((iL + iK) * l()) % n() != m()) {
                    int iL3 = l();
                    int iK2 = (iL3 * (k() + iL3)) % n();
                }
                return o(p0Var, continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o == 0) {
                    ResultKt.throwOnFailure(obj);
                    int iL = l();
                    int iK = (iL * (k() + iL)) % n();
                    return f1.e(f1.c(this.p));
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                if (((l() + k()) * l()) % n() == m()) {
                    throw illegalStateException;
                }
                int iL2 = ((l() + k()) * l()) % n();
                m();
                throw illegalStateException;
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
                a aVarCreate = create(p0Var, continuation);
                if (((l() + k()) * l()) % n() != m()) {
                    int iL2 = l();
                    int iK2 = (iL2 * (k() + iL2)) % n();
                }
                return aVarCreate.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c$b */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$ivEncoded$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
            public int o;
            public final /* synthetic */ wr0.g0 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(wr0.g0 g0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.p = g0Var;
            }

            public static int k() {
                return 26;
            }

            public static int l() {
                return 1;
            }

            public static int m() {
                return 2;
            }

            public static int n() {
                return 0;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.p, continuation);
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                int iK2 = k();
                int iL2 = (iK2 * (l() + iK2)) % m();
                return bVar;
            }

            @Nullable
            public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
                int iK = k();
                if ((iK * (l() + iK)) % m() != 0) {
                    int iK2 = k();
                    int iL = (iK2 * (l() + iK2)) % m();
                }
                b bVarCreate = create(p0Var, continuation);
                int iK3 = ((k() + l()) * k()) % m();
                n();
                return bVarCreate.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                if (((k() + l()) * k()) % m() != n()) {
                    int iK = k();
                    int iL = (iK * (l() + iK)) % m();
                }
                return e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                int iK = ((k() + l()) * k()) % m();
                n();
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                byte[] bArrE = this.p.e();
                int iK2 = ((k() + l()) * k()) % m();
                n();
                return f1.e(bArrE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$encryptedBody$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0077c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
            public int o;
            public final /* synthetic */ wr0.g0 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0077c(wr0.g0 g0Var, Continuation<? super C0077c> continuation) {
                super(2, continuation);
                this.p = g0Var;
            }

            public static int k() {
                return 2;
            }

            public static int l() {
                return 10;
            }

            public static int m() {
                return 1;
            }

            public static int n() {
                return 0;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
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
                                    C0077c c0077c = new C0077c(this.p, continuation);
                                    if (((l() + m()) * l()) % k() != n()) {
                                        int iL = ((l() + m()) * l()) % k();
                                        n();
                                    }
                                    return c0077c;
                                }
                            }
                        }
                    }
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
                int iL = l();
                if ((iL * (m() + iL)) % k() != 0) {
                    int iL2 = l();
                    int iM = (iL2 * (m() + iL2)) % k();
                }
                return objO;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o == 0) {
                    ResultKt.throwOnFailure(obj);
                    return f1.e(this.p.f());
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                throw illegalStateException;
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
                int iL = ((l() + m()) * l()) % k();
                n();
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c$d */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$headerDataEncoded$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
            public int o;
            public final /* synthetic */ byte[] p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(byte[] bArr, Continuation<? super d> continuation) {
                super(2, continuation);
                this.p = bArr;
            }

            public static int k() {
                return 1;
            }

            public static int l() {
                return 55;
            }

            public static int m() {
                return 0;
            }

            public static int n() {
                return 2;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                d dVar = new d(this.p, continuation);
                if (((l() + k()) * l()) % n() != m()) {
                    int iL = ((l() + k()) * l()) % n();
                    m();
                }
                int iL2 = ((l() + k()) * l()) % n();
                m();
                return dVar;
            }

            @Nullable
            public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
                int iL = ((l() + k()) * l()) % n();
                m();
                int iL2 = ((l() + k()) * l()) % n();
                m();
                d dVarCreate = create(p0Var, continuation);
                int iL3 = ((l() + k()) * l()) % n();
                m();
                return dVarCreate.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iL = ((l() + k()) * l()) % n();
                m();
                int iL2 = l();
                int iK = (iL2 * (k() + iL2)) % n();
                return e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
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
                            return f1.e(this.p);
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c$e */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$signingPubKey$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
            public int o;
            public final /* synthetic */ C0075 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C0075 c0075, Continuation<? super e> continuation) {
                super(2, continuation);
                this.p = c0075;
            }

            public static int k() {
                return 31;
            }

            public static int l() {
                return 1;
            }

            public static int m() {
                return 2;
            }

            public static int n() {
                return 0;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                e eVar = new e(this.p, continuation);
                int iK = k();
                int iL = l();
                int iK2 = ((k() + l()) * k()) % m();
                n();
                int iK3 = (iK + iL) * k();
                int iM = m();
                int iK4 = ((k() + l()) * k()) % m();
                n();
                int i = iK3 % iM;
                n();
                return eVar;
            }

            @Nullable
            public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
                e eVarCreate = create(p0Var, continuation);
                Unit unit = Unit.INSTANCE;
                if (((k() + l()) * k()) % m() != n()) {
                    int iK = ((k() + l()) * k()) % m();
                    n();
                }
                return eVarCreate.invokeSuspend(unit);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                int iK2 = k();
                int iL2 = (iK2 * (l() + iK2)) % m();
                return e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o == 0) {
                    ResultKt.throwOnFailure(obj);
                    return f1.d(f1.c(C0075.r(this.p).a().b()));
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iK = k();
                if (((k() + l()) * k()) % m() != n()) {
                    int iK2 = ((k() + l()) * k()) % m();
                    n();
                }
                int iL = ((iK + l()) * k()) % m();
                n();
                throw illegalStateException;
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$c$f */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generatePayload$2$encryptedAesKey$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super String>, Object> {
            public int o;
            public final /* synthetic */ C0075 p;
            public final /* synthetic */ SecretKey q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(C0075 c0075, SecretKey secretKey, Continuation<? super f> continuation) {
                super(2, continuation);
                this.p = c0075;
                this.q = secretKey;
            }

            public static int k() {
                return 2;
            }

            public static int l() {
                return 12;
            }

            public static int m() {
                return 1;
            }

            public static int n() {
                return 0;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                f fVar = new f(this.p, this.q, continuation);
                int iL = l();
                int iM = m() + iL;
                int iL2 = l();
                int iM2 = (iL2 * (m() + iL2)) % k();
                if ((iL * iM) % k() != 0) {
                    int iL3 = ((l() + m()) * l()) % k();
                    n();
                }
                return fVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) obj;
                if (((l() + m()) * l()) % k() != n()) {
                    int iL = ((l() + m()) * l()) % k();
                    n();
                }
                return o(p0Var, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                wr0.i0 i0VarL = C0075.l(this.p);
                byte[] bArrF = C0075.r(this.p).a().f();
                byte[] encoded = this.q.getEncoded();
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                Intrinsics.checkNotNullExpressionValue(encoded, "aesKey.encoded");
                return f1.e(i0VarL.n(bArrF, encoded));
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super String> continuation) {
                if (((l() + m()) * l()) % k() != n()) {
                    int iL = l();
                    int iM = (iL * (m() + iL)) % k();
                }
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IApplicationObject iApplicationObject, List<? extends IApplicationObject> list, C0075 c0075, String str, DisabledLogs disabledLogs, List<String> list2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.A = iApplicationObject;
            this.B = list;
            this.C = c0075;
            this.D = str;
            this.E = disabledLogs;
            this.F = list2;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 68;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            c cVar = new c(this.A, this.B, this.C, this.D, this.E, this.F, continuation);
            int iL2 = ((l() + k()) * l()) % n();
            m();
            int iL3 = l();
            int iK2 = (iL3 * (k() + iL3)) % n();
            cVar.z = obj;
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = ((l() + k()) * l()) % n();
            m();
            return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x014c A[PHI: r2 r7 r8
  0x014c: PHI (r2v7 java.util.List) = (r2v3 java.util.List), (r2v19 java.util.List) binds: [B:32:0x020e, B:13:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r7v6 kotlinx.coroutines.p0) = (r7v2 kotlinx.coroutines.p0), (r7v14 kotlinx.coroutines.p0) binds: [B:32:0x020e, B:13:0x0129] A[DONT_GENERATE, DONT_INLINE]
  0x014c: PHI (r8v23 java.lang.Object) = (r8v16 java.lang.Object), (r8v35 java.lang.Object) binds: [B:32:0x020e, B:13:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:36:0x0268  */
        /* JADX WARN: Code duplicated, block: B:40:0x0332  */
        /* JADX WARN: Code duplicated, block: B:44:0x035e  */
        /* JADX WARN: Code duplicated, block: B:48:0x037c  */
        /* JADX WARN: Code duplicated, block: B:52:0x03a1  */
        /* JADX WARN: Code duplicated, block: B:56:0x043c  */
        /* JADX WARN: Code duplicated, block: B:60:0x0476  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x01bc, code lost:
        
            if (r8 == r1) goto L59;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r38) {
            /*
                Method dump skipped, instruction units count: 1174
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0075.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Payload> continuation) {
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            int iL = l();
            int iK = k();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            int i = iL * (iK + iL);
            int iL3 = ((l() + k()) * l()) % n();
            m();
            int iN = i % n();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateLogPayload$2", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        private /* synthetic */ Object p;
        public final /* synthetic */ Ref.ObjectRef<kotlinx.coroutines.w0<IApplicationObject>> q;
        public final /* synthetic */ C0075 r;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$d$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/models/IApplicationObject;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/models/IApplicationObject;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateLogPayload$2$1", f = "OpaqueObjectCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super IApplicationObject>, Object> {
            public int o;
            public final /* synthetic */ C0075 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0075 c0075, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = c0075;
            }

            public static int k() {
                return 1;
            }

            public static int l() {
                return 60;
            }

            public static int m() {
                return 0;
            }

            public static int n() {
                return 2;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.p, continuation);
                int iL = ((l() + k()) * l()) % n();
                m();
                int iL2 = l();
                if ((iL2 * (k() + iL2)) % n() != 0) {
                    int iL3 = l();
                    int iK = (iL3 * (k() + iL3)) % n();
                }
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iL = l();
                int iK = iL * (k() + iL);
                int iN = n();
                int iL2 = ((l() + k()) * l()) % n();
                m();
                int i = iK % iN;
                return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                if (((l() + k()) * l()) % n() != m()) {
                    int iL = l();
                    int iK = (iL * (k() + iL)) % n();
                }
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused) {
                        return C0075.e(this.p);
                    }
                }
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super IApplicationObject> continuation) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
                if (((l() + k()) * l()) % n() != m()) {
                    int iL2 = ((l() + k()) * l()) % n();
                    m();
                }
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<kotlinx.coroutines.w0<IApplicationObject>> objectRef, C0075 c0075, Continuation<? super d> continuation) {
            super(2, continuation);
            this.q = objectRef;
            this.r = c0075;
        }

        public static int k() {
            return 23;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.q, this.r, continuation);
            dVar.p = obj;
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            int iK2 = k();
            int iL2 = (iK2 * (l() + iK2)) % m();
            return objO;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            int iK2 = k();
            int iL2 = (iK2 * (l() + iK2)) % m();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.p;
            Ref.ObjectRef<kotlinx.coroutines.w0<IApplicationObject>> objectRef = this.q;
            int iK3 = ((k() + l()) * k()) % m();
            n();
            objectRef.element = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(this.r, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            int iK2 = k();
            if ((iK2 * (l() + iK2)) % m() != 0) {
                int iK3 = k();
                int iL2 = (iK3 * (l() + iK3)) % m();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$e */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/models/Metadata;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/models/Metadata;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateMetadata$2", f = "OpaqueObjectCore.kt", i = {0, 1, 1, 1, 2, 2}, l = {496, 510, 511}, m = "invokeSuspend", n = {"$this$coroutineScope", "idData", "emulatorData", "appId", "idData", "appId"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateMetadata$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,875:1\n3792#2:876\n4307#2,2:877\n37#3,2:879\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateMetadata$2\n*L\n519#1:876\n519#1:877,2\n519#1:879,2\n*E\n"})
    public static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super com.inmobile.sse.models.Metadata>, Object> {
        public Object o;
        public Object p;
        public Object q;
        public int r;
        public int s;
        private /* synthetic */ Object t;
        public final /* synthetic */ String v;
        public final /* synthetic */ DisabledLogs w;
        public final /* synthetic */ List<String> x;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$e$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/sse/models/EmulatorData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/sse/models/EmulatorData;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateMetadata$2$emulatorData$1", f = "OpaqueObjectCore.kt", i = {}, l = {503}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super EmulatorData>, Object> {
            public int o;
            public final /* synthetic */ C0075 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0075 c0075, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = c0075;
            }

            public static int k() {
                return 2;
            }

            public static int l() {
                return 76;
            }

            public static int m() {
                return 1;
            }

            public static int n() {
                return 0;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                return new a(this.p, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                int iL2 = ((l() + m()) * l()) % k();
                n();
                Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
                int iL3 = ((l() + m()) * l()) % k();
                n();
                return objO;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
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
                j1 j1Var = j1.a;
                C0075 c0075 = this.p;
                int iL2 = l();
                int iM2 = (iL2 * (m() + iL2)) % k();
                Context contextY = C0075.y(c0075);
                this.o = 1;
                Object objK = j1Var.k(contextY, this);
                return objK == coroutine_suspended ? coroutine_suspended : objK;
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super EmulatorData> continuation) {
                a aVarCreate = create(p0Var, continuation);
                int iL = (l() + m()) * l();
                int iL2 = ((l() + m()) * l()) % k();
                n();
                int iK = iL % k();
                n();
                return aVarCreate.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, DisabledLogs disabledLogs, List<String> list, Continuation<? super e> continuation) {
            super(2, continuation);
            this.v = str;
            this.w = disabledLogs;
            this.x = list;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 47;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            e eVar = C0075.this.new e(this.v, this.w, this.x, continuation);
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            if (((l() + m()) * l()) % k() != n()) {
                int iL2 = ((l() + m()) * l()) % k();
                n();
            }
            eVar.t = obj;
            return eVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            if (((l() + m()) * l()) % k() != n()) {
                int iL2 = l();
                int iM2 = (iL2 * (m() + iL2)) % k();
            }
            return objO;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:27:0x017e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0186  */
        /* JADX WARN: Code duplicated, block: B:35:0x0189 A[SYNTHETIC] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlinx.coroutines.p0 p0Var;
            Object objA;
            kotlinx.coroutines.w0 w0VarB;
            Object objAwait;
            String str;
            String str2;
            rrdmyaixwdidvtq.f fVar;
            int emulatorScore;
            Object objAwait2;
            String str3;
            rrdmyaixwdidvtq.f fVar2;
            NameValuePair[] nameValuePairArr;
            ArrayList arrayList;
            int i;
            NameValuePair nameValuePair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.s;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                p0Var = (kotlinx.coroutines.p0) this.t;
                int iL = l();
                int iM = (iL * (m() + iL)) % k();
                j jVarC = C0075.C(C0075.this);
                rrdmyaixwdidvtq.a.b bVar = rrdmyaixwdidvtq.a.b.a;
                List<? extends wr0.o<?>> listListOf = CollectionsKt.listOf(new wr0.o[]{bVar.j(), bVar.f(), bVar.g(), bVar.h(), bVar.e(), bVar.i()});
                this.t = p0Var;
                this.s = 1;
                objA = jVarC.a(listListOf, this);
                if (objA != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                p0Var = (kotlinx.coroutines.p0) this.t;
                ResultKt.throwOnFailure(obj);
                objA = obj;
            } else {
                if (i2 == 2) {
                    str2 = (String) this.q;
                    str = (String) this.p;
                    w0VarB = (kotlinx.coroutines.w0) this.o;
                    fVar = (rrdmyaixwdidvtq.f) this.t;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    emulatorScore = ((EmulatorData) objAwait).getEmulatorScore();
                    this.t = fVar;
                    this.o = str;
                    this.p = str2;
                    this.q = null;
                    this.r = emulatorScore;
                    this.s = 3;
                    objAwait2 = w0VarB.await(this);
                    if (objAwait2 != coroutine_suspended) {
                        str3 = str;
                        fVar2 = fVar;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = this.r;
                str2 = (String) this.p;
                String str4 = (String) this.o;
                fVar2 = (rrdmyaixwdidvtq.f) this.t;
                ResultKt.throwOnFailure(obj);
                emulatorScore = i3;
                str3 = str4;
                objAwait2 = obj;
            }
            String str5 = str2;
            String emulatorName = ((EmulatorData) objAwait2).getEmulatorName();
            rrdmyaixwdidvtq.a.b bVar2 = rrdmyaixwdidvtq.a.b.a;
            nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) fVar2.e(bVar2.j())), new NameValuePair("ia_id_2", (String) fVar2.e(bVar2.g())), new NameValuePair("ia_id_3", (String) fVar2.e(bVar2.e())), new NameValuePair("anomaly_id_1", (String) fVar2.e(bVar2.f())), new NameValuePair("device_id_1", (String) fVar2.e(bVar2.h())), new NameValuePair("resilientID", (String) fVar2.f(bVar2.i()))};
            arrayList = new ArrayList();
            for (i = 0; i < 6; i++) {
                nameValuePair = nameValuePairArr[i];
                if (nameValuePair.getValue() != null) {
                    arrayList.add(nameValuePair);
                }
            }
            NameValuePair[] nameValuePairArr2 = (NameValuePair[]) arrayList.toArray(new NameValuePair[0]);
            NameValuePair nameValuePair2 = new NameValuePair("api_level", String.valueOf(Build.VERSION.SDK_INT));
            int iL2 = ((l() + m()) * l()) % k();
            n();
            NameValuePair nameValuePair3 = new NameValuePair("manufacturer", Build.MANUFACTURER);
            int iL3 = ((l() + m()) * l()) % k();
            n();
            int iL4 = l();
            int iM2 = (iL4 * (m() + iL4)) % k();
            int iL5 = l();
            int iM3 = (iL5 * (m() + iL5)) % k();
            NameValuePair[] nameValuePairArr3 = {nameValuePair2, nameValuePair3, new NameValuePair("os_rom", b1.a.a(C0075.y(C0075.this))), new NameValuePair("model", Build.MODEL), new NameValuePair("device_type", Build.ID), new NameValuePair("architecture", Build.SUPPORTED_ABIS[0])};
            int iL6 = l();
            int iM4 = (iL6 * (m() + iL6)) % k();
            return new com.inmobile.sse.models.Metadata(str3, "ARXAN", emulatorScore, emulatorName, str5, (String) null, nameValuePairArr2, nameValuePairArr3, this.v, this.w, this.x, q0.a.a(C0075.x(C0075.this)), 32, (DefaultConstructorMarker) null);
            rrdmyaixwdidvtq.f fVar3 = (rrdmyaixwdidvtq.f) objA;
            w0VarB = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(C0075.this, null), 3, (Object) null);
            String strA = C0075.r(C0075.this).a().a();
            String strH = C0075.h();
            this.t = fVar3;
            this.o = w0VarB;
            this.p = strA;
            this.q = strH;
            this.s = 2;
            objAwait = w0VarB.await(this);
            if (objAwait != coroutine_suspended) {
                str = strA;
                str2 = strH;
                fVar = fVar3;
                emulatorScore = ((EmulatorData) objAwait).getEmulatorScore();
                this.t = fVar;
                this.o = str;
                this.p = str2;
                this.q = null;
                this.r = emulatorScore;
                this.s = 3;
                objAwait2 = w0VarB.await(this);
                if (objAwait2 != coroutine_suspended) {
                    str3 = str;
                    fVar2 = fVar;
                    String str6 = str2;
                    String emulatorName2 = ((EmulatorData) objAwait2).getEmulatorName();
                    rrdmyaixwdidvtq.a.b bVar3 = rrdmyaixwdidvtq.a.b.a;
                    nameValuePairArr = new NameValuePair[]{new NameValuePair("androidID", (String) fVar2.e(bVar3.j())), new NameValuePair("ia_id_2", (String) fVar2.e(bVar3.g())), new NameValuePair("ia_id_3", (String) fVar2.e(bVar3.e())), new NameValuePair("anomaly_id_1", (String) fVar2.e(bVar3.f())), new NameValuePair("device_id_1", (String) fVar2.e(bVar3.h())), new NameValuePair("resilientID", (String) fVar2.f(bVar3.i()))};
                    arrayList = new ArrayList();
                    while (i < 6) {
                        nameValuePair = nameValuePairArr[i];
                        if (nameValuePair.getValue() != null) {
                            arrayList.add(nameValuePair);
                        }
                    }
                    NameValuePair[] nameValuePairArr4 = (NameValuePair[]) arrayList.toArray(new NameValuePair[0]);
                    NameValuePair nameValuePair4 = new NameValuePair("api_level", String.valueOf(Build.VERSION.SDK_INT));
                    int iL7 = ((l() + m()) * l()) % k();
                    n();
                    NameValuePair nameValuePair5 = new NameValuePair("manufacturer", Build.MANUFACTURER);
                    int iL8 = ((l() + m()) * l()) % k();
                    n();
                    int iL9 = l();
                    int iM5 = (iL9 * (m() + iL9)) % k();
                    int iL10 = l();
                    int iM6 = (iL10 * (m() + iL10)) % k();
                    NameValuePair[] nameValuePairArr5 = {nameValuePair4, nameValuePair5, new NameValuePair("os_rom", b1.a.a(C0075.y(C0075.this))), new NameValuePair("model", Build.MODEL), new NameValuePair("device_type", Build.ID), new NameValuePair("architecture", Build.SUPPORTED_ABIS[0])};
                    int iL11 = l();
                    int iM7 = (iL11 * (m() + iL11)) % k();
                    return new com.inmobile.sse.models.Metadata(str3, "ARXAN", emulatorScore, emulatorName2, str6, (String) null, nameValuePairArr4, nameValuePairArr5, this.v, this.w, this.x, q0.a.a(C0075.x(C0075.this)), 32, (DefaultConstructorMarker) null);
                }
            }
            return coroutine_suspended;
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super com.inmobile.sse.models.Metadata> continuation) {
            int iL = ((l() + m()) * l()) % k();
            n();
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$f */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/inmobile/sse/core/payload/OpaqueObjectCore$Companion;", "", "<init>", "()V", "", "sdkVersion", "Ljava/lang/String;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f {
        private f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$g */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "Lkotlinx/serialization/json/JsonArray;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.payload.OpaqueObjectCore$generateSnapshots$2", f = "OpaqueObjectCore.kt", i = {0, 0}, l = {432}, m = "invokeSuspend", n = {"logsByDataId", "startTime"}, s = {"L$0", "J$0"})
    @SourceDebugExtension({"SMAP\nOpaqueObjectCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateSnapshots$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,875:1\n1603#2,9:876\n1855#2:885\n1856#2:888\n1612#2:889\n1179#2,2:894\n1253#2,4:896\n1#3:886\n1#3:887\n125#4:890\n152#4,3:891\n*S KotlinDebug\n*F\n+ 1 OpaqueObjectCore.kt\ncom/inmobile/sse/core/payload/OpaqueObjectCore$generateSnapshots$2\n*L\n429#1:876,9\n429#1:885\n429#1:888\n429#1:889\n441#1:894,2\n441#1:896,4\n429#1:887\n433#1:890\n433#1:891,3\n*E\n"})
    public static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, ? extends JsonArray>>, Object> {
        public long o;
        public Object p;
        public int q;
        public final /* synthetic */ List<h> r;
        public final /* synthetic */ C0075 s;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$g$a */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonArray;", "err", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function1<rrdmyaixwdidvtq.c, JsonArray> {
            public final /* synthetic */ h l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(1);
                this.l = hVar;
            }

            public static int f() {
                return 81;
            }

            public static int g() {
                return 2;
            }

            public static int h() {
                return 0;
            }

            public static int i() {
                return 1;
            }

            @NotNull
            public final JsonArray a(@NotNull rrdmyaixwdidvtq.c cVar) {
                Intrinsics.checkNotNullParameter(cVar, "err");
                s0.a.h(this.l.name() + " capture failed: " + cVar, new Object[0]);
                int iF = f();
                int i = (iF * (i() + iF)) % g();
                return new JsonArray(CollectionsKt.emptyList());
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                if (((f() + i()) * f()) % g() != h()) {
                    int iF = (f() + i()) * f();
                    int iF2 = ((f() + i()) * f()) % g();
                    h();
                    int iG = iF % g();
                    h();
                }
                return a((rrdmyaixwdidvtq.c) obj);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends h> list, C0075 c0075, Continuation<? super g> continuation) {
            super(2, continuation);
            this.r = list;
            this.s = c0075;
        }

        public static int k() {
            return 66;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            g gVar = new g(this.r, this.s, continuation);
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            int iK2 = k();
            int iL2 = iK2 * (l() + iK2);
            int iK3 = ((k() + l()) * k()) % m();
            n();
            int iM = iL2 % m();
            return gVar;
        }

        @Nullable
        public final Object e(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Map<String, JsonArray>> continuation) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = ((k() + l()) * k()) % m();
            n();
            Object objE = e((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return objE;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Map map;
            long j;
            Pair pair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.q;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<h> list = this.r;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    int iK = k();
                    int iL = (iK * (l() + iK)) % m();
                    h hVar = (h) obj2;
                    wr0.o<JsonArray> oVarM301043B = hVar.m301043B();
                    if (oVarM301043B != null) {
                        pair = TuplesKt.to(hVar, oVarM301043B);
                        int iK2 = ((k() + l()) * k()) % m();
                        n();
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                Map map2 = MapsKt.toMap(arrayList);
                j jVarC = C0075.C(this.s);
                List<? extends wr0.o<?>> list2 = CollectionsKt.toList(map2.values());
                this.p = map2;
                this.o = jCurrentTimeMillis;
                int iK3 = k();
                int iL2 = (iK3 * (l() + iK3)) % m();
                this.q = 1;
                Object objA = jVarC.a(list2, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objA;
                map = map2;
                j = jCurrentTimeMillis;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.o;
                map = (Map) this.p;
                ResultKt.throwOnFailure(obj);
            }
            rrdmyaixwdidvtq.f fVar = (rrdmyaixwdidvtq.f) obj;
            ArrayList<Pair> arrayList2 = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                int iK4 = ((k() + l()) * k()) % m();
                n();
                int iK5 = ((k() + l()) * k()) % m();
                n();
                h hVar2 = (h) entry.getKey();
                arrayList2.add(TuplesKt.to(hVar2, fVar.g((wr0.o) entry.getValue(), new a(hVar2))));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            s0.a.l(3, "GEN_LOG", "Log collection took: " + (jCurrentTimeMillis2 - j) + "ms", new Object[0]);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (Pair pair2 : arrayList2) {
                Pair pair3 = TuplesKt.to(((h) pair2.getFirst()).m300043B043B(), pair2.getSecond());
                linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$πλλλππλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/core/payload/OpaqueObjectCore$generateRiskModelRequestPayload$modelVersions$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "Lcom/inmobile/sse/models/ModelVersion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0078 extends TypeToken<Map<Integer, ModelVersion>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπλπ$ππλπλπλ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/payload/OpaqueObjectCore$runReplayDetection$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/ArrayDeque;", "Lcom/inmobile/sse/models/AntiReplay;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0079 extends TypeToken<ArrayDeque<AntiReplay>> {
    }

    static {
        int i2 = j;
        int i3 = k;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % l != m) {
            j = d();
            m = d();
            int iD = d();
            if ((iD * (k + iD)) % l != 0) {
                j = d();
                m = 58;
            }
        }
        if ((i4 * i2) % l != m) {
            j = d();
            m = 50;
        }
        h = new f(null);
        i = StringsKt.replace$default("Android-MME-ST-10.8.0", "-SNAPSHOT", "", false, 4, (Object) null);
    }

    public C0075(@NotNull Context context, @NotNull wr0.i0 i0Var, @NotNull p1 p1Var, @NotNull wr0.h0 h0Var, @NotNull j jVar, @NotNull C0080 c0080, @NotNull j0 j0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(i0Var, "crypto");
        Intrinsics.checkNotNullParameter(p1Var, "serializer");
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        Intrinsics.checkNotNullParameter(jVar, "dataManager");
        Intrinsics.checkNotNullParameter(c0080, "entitlementsService");
        Intrinsics.checkNotNullParameter(j0Var, "stateManager");
        this.a = context;
        this.b = i0Var;
        this.c = p1Var;
        this.d = h0Var;
        this.e = jVar;
        this.f = c0080;
        this.g = j0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final IApplicationObject A() throws Throwable {
        String strValueOf;
        String str;
        List listEmptyList;
        PackageInfo packageInfo;
        String packageName = this.a.getPackageName();
        int i2 = j;
        if (((k + i2) * i2) % l != m) {
            j = d();
            m = d();
        }
        String strD = null;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    packageInfo = ((PackageManager) Class.forName(C0054.m3450472047204720472("7tY\u0018~+\u0013\u000b>zd\u001by1$\u0010~\u001cI=Z`\t", (char) (C0089.m4010415041504150415() ^ 326587106), (char) (C0088.m40004150415() ^ (-125442567)), (char) (C0086.m394041504150415() ^ (-1960808923)))).getMethod(C0054.m34104720472047204720472("\u000bN1s~-?\u0010`\u0001h\u0019tc_}_", (char) (C0087.m398041504150415() ^ 1675860222), (char) (C0087.m398041504150415() ^ 1675860049)), null).invoke(this.a, null)).getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0L));
                    int i3 = j;
                    if (((k + i3) * i3) % l != m) {
                        j = d();
                        m = d();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } else {
                try {
                    packageInfo = ((PackageManager) Class.forName(C0054.m34104720472047204720472("\u001e,#20+'q(55<.8?y\u0010==D6JG", (char) (C0086.m394041504150415() ^ (-1960808931)), (char) (C0086.m394041504150415() ^ (-1960808926)))).getMethod(C0054.m34104720472047204720472("\u0012\u000f\u001dw\b\t\u0010\u0005\n\u0007m\u0001\r~\u0004\u0001\r", (char) (C0087.m398041504150415() ^ 1675860131), (char) (C0087.m398041504150415() ^ 1675860059)), null).invoke(this.a, null)).getPackageInfo(packageName, 0);
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
            strValueOf = String.valueOf(k4.a.a(packageInfo));
        } catch (PackageManager.NameNotFoundException unused) {
            strValueOf = null;
        } catch (Exception e4) {
            t0.c(e4);
            strValueOf = null;
        }
        if (strValueOf == null || strValueOf.length() == 0) {
            throw new InMobileFailedException("ERROR_GENERATING_OBJECT", "Failed to generate message digest, version code invalid");
        }
        int i4 = j;
        if ((i4 * (k + i4)) % l != 0) {
            j = d();
            m = 17;
        }
        try {
            str = this.a.getApplicationInfo().sourceDir;
        } catch (PackageManager.NameNotFoundException unused2) {
            str = null;
        } catch (Exception e5) {
            t0.c(e5);
            str = null;
        }
        if (str != null) {
            try {
                File file = new File(str);
                strD = file.exists() ? f1.d(f1.c(FilesKt.readBytes(file))) : "";
            } catch (PackageManager.NameNotFoundException unused3) {
            } catch (Exception e6) {
                t0.c(e6);
            }
        }
        if (strD == null || (listEmptyList = CollectionsKt.listOf(strD)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new AmdApplicationObject("android_message_digest", new AndroidMessageDigestContainer(CollectionsKt.listOf(new AndroidMessageDigest(packageName, strValueOf, listEmptyList))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object B(C0075 c0075, IApplicationObject iApplicationObject, List list, String str, DisabledLogs disabledLogs, List list2, Continuation continuation, int i2, Object obj) {
        List list3;
        if ((i2 & 1) != 0) {
            int i3 = j;
            if ((i3 * (k + i3)) % l != 0) {
                j = d();
                m = d();
            }
            iApplicationObject = null;
        }
        if ((i2 & 2) != 0) {
            list = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            disabledLogs = null;
        }
        if ((i2 & 16) != 0) {
            int i4 = j;
            if (((k + i4) * i4) % l != m) {
                j = 39;
                m = d();
            }
            list3 = null;
        } else {
            list3 = list2;
        }
        return c0075.o(iApplicationObject, list, str, disabledLogs, list3, continuation);
    }

    public static final /* synthetic */ j C(C0075 c0075) {
        int i2 = j;
        int i3 = k;
        if (((i2 + i3) * i2) % l != m) {
            j = 54;
            m = 10;
        }
        int i4 = j;
        int i5 = i3 + i4;
        int iD = d();
        if ((iD * (k + iD)) % l != 0) {
            j = 48;
            m = d();
        }
        if ((i5 * i4) % l != m) {
            j = 82;
            m = 6;
        }
        return c0075.e;
    }

    private final ApplicationObject D() {
        Map linkedHashMap;
        String strN = wr0.h0.n(this.d, "modelVersion", null, 2, null);
        if (strN != null) {
            Type type = new C0078().getType();
            p1 p1Var = this.c;
            Intrinsics.checkNotNullExpressionValue(type, EADetailsManagerImpl.TYPE);
            linkedHashMap = (Map) p1Var.f(strN, type);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            ModelVersion modelVersion = (ModelVersion) obj;
            if (!Intrinsics.areEqual(modelVersion.getVersion(), modelVersion.getRemoteVersion())) {
                int i2 = j;
                if (((k + i2) * i2) % a() != m) {
                    j = d();
                    m = d();
                }
                arrayList.add(obj);
            }
        }
        int i3 = j;
        if ((i3 * (k + i3)) % l != 0) {
            j = d();
            m = 97;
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

    public static final /* synthetic */ p1 E(C0075 c0075) {
        int i2 = j;
        if ((i2 * (k + i2)) % l != 0) {
            j = d();
            m = 79;
        }
        if (((d() + k) * d()) % l != m) {
            int iD = d();
            j = iD;
            m = 62;
            if (((k + iD) * iD) % l != 62) {
                j = 53;
                m = 34;
            }
        }
        return c0075.c;
    }

    public static final /* synthetic */ Object F(C0075 c0075, String str, DisabledLogs disabledLogs, List list, Continuation continuation) {
        int i2 = j;
        if (((k + i2) * i2) % a() != m) {
            int i3 = j;
            if ((i3 * (k + i3)) % l != 0) {
                j = d();
                m = 45;
            }
            j = 62;
            m = 11;
        }
        return c0075.k(str, disabledLogs, list, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:21:0x00af  */
    private final void G(HeaderDataAntiReplay headerDataAntiReplay) throws InvalidResponseException {
        List listEmptyList;
        List listSplit$default = StringsKt.split$default(headerDataAntiReplay.getMessageId(), new String[]{"."}, false, 0, 6, (Object) null);
        boolean z = false;
        if (Integer.parseInt((String) listSplit$default.get(0)) < 0) {
            InvalidResponseException invalidResponseException = new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Replay detection message version outdated");
            int i2 = j;
            if (((k + i2) * i2) % l == m) {
                throw invalidResponseException;
            }
            j = 24;
            m = d();
            throw invalidResponseException;
        }
        wr0.h0 h0Var = this.d;
        wr0.d0 d0Var = wr0.d0.f204041C041C;
        String strH = wr0.h0.h(h0Var, d0Var, "replayDetectionThreshold", null, 4, null);
        int i3 = strH != null ? Integer.parseInt(strH) : 43200000;
        long epochFromDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getEpochFromDateTime$sse_stNormalRelease(headerDataAntiReplay.getTime());
        long j2 = i3;
        if (System.currentTimeMillis() - epochFromDateTime$sse_stNormalRelease >= j2) {
            throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Replay detection message expired");
        }
        Type type = new C0079().getType();
        String strH2 = wr0.h0.h(this.d, d0Var, "replayDetectionList", null, 4, null);
        if (strH2 != null) {
            p1 p1Var = this.c;
            Intrinsics.checkNotNullExpressionValue(type, "typeToken");
            listEmptyList = (ArrayDeque) p1Var.f(strH2, type);
            int i4 = j;
            if (((k + i4) * i4) % l != c()) {
                j = d();
                m = d();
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
                if (((j + b()) * j) % l != m) {
                    j = d();
                    m = 9;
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
                int i5 = j;
                if ((i5 * (i5 + k)) % l != 0) {
                    j = 33;
                    m = 40;
                }
                if (jCurrentTimeMillis - antiReplay2.getMessageTs() >= j2) {
                    int i6 = j;
                    if ((i6 * (k + i6)) % l != 0) {
                        j = 85;
                        m = d();
                    }
                } else {
                    arrayList.add(obj);
                    z = true;
                }
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        mutableList.add(new AntiReplay(str, epochFromDateTime$sse_stNormalRelease));
        this.d.u(wr0.d0.f204041C041C, "replayDetectionList", this.c.e(mutableList));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final byte[] H(byte[] bArr) throws InMobileFailedException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i2 = j;
            if (((k + i2) * i2) % l != m) {
                j = 57;
                m = 46;
            }
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
                int i3 = j;
                if ((i3 * (k + i3)) % l != 0) {
                    j = d();
                    m = 90;
                }
                try {
                    byte[] bArr2 = new byte[NewHope.POLY_SIZE];
                    while (true) {
                        int i4 = gZIPInputStream.read(bArr2);
                        if (i4 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i4);
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(byteArrayOutputStream, th);
                            throw th;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    int i5 = j;
                    if (((k + i5) * i5) % l != c()) {
                        j = 96;
                        m = d();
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
        } catch (Exception e2) {
            s0.a.h("GZIP_DECOMPRESS_ERROR", e2);
            throw new InMobileFailedException("INVALID_OPAQUE_OBJECT", "Failed to decompress payload");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    private final void J(byte[] bArr, byte[] bArr2, HeaderData headerData, Payload payload) throws InvalidResponseException {
        byte[] bytes = payload.getHeader().getDigest().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        int i2 = j;
        if (((k + i2) * i2) % l != c()) {
            j = d();
            m = d();
        }
        byte[] bArrI = i1.i(payload.getIntegrity().getSignature());
        String strH = wr0.h0.h(this.d, wr0.d0.f204041C041C, "replayDetectionStatus", null, 4, null);
        if (strH == null || StringsKt.isBlank(strH)) {
            strH = "enable";
        }
        if (Intrinsics.areEqual(strH, "enable") && !headerData.getHeaderDataCrypto().getBroadcastMessage()) {
            G(headerData.getHeaderDataAntiReplay());
        }
        if (!this.b.e(bArr, bytes, bArrI)) {
            InvalidResponseException invalidResponseException = new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Failed to validate response payload signature");
            int i3 = j;
            if ((i3 * (k + i3)) % l == 0) {
                throw invalidResponseException;
            }
            j = 27;
            m = 88;
            throw invalidResponseException;
        }
        if (Intrinsics.areEqual(headerData.getHeaderDataCrypto().getBodyMd(), f1.e(f1.c(bArr2)))) {
            return;
        }
        InvalidResponseException invalidResponseException2 = new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Failed to validate response digest");
        int i4 = j;
        if ((i4 * (k + i4)) % l == 0) {
            throw invalidResponseException2;
        }
        j = 33;
        m = d();
        throw invalidResponseException2;
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 1;
    }

    public static int c() {
        return 0;
    }

    public static int d() {
        return 59;
    }

    public static final /* synthetic */ IApplicationObject e(C0075 c0075) {
        int i2 = j;
        if (((k + i2) * i2) % l != c()) {
            if (((d() + k) * d()) % a() != c()) {
                j = 45;
                m = d();
            }
            j = 25;
            m = d();
        }
        return c0075.A();
    }

    public static final /* synthetic */ String h() {
        int i2 = 1;
        while (true) {
            try {
                i2 /= 0;
                if (((j + b()) * j) % l != m) {
                    j = 9;
                    m = 83;
                }
            } catch (Exception unused) {
                j = 95;
                return i;
            }
        }
    }

    public static final /* synthetic */ byte[] j(C0075 c0075, byte[] bArr) {
        int i2 = j;
        if ((i2 * (k + i2)) % l != 0) {
            j = 13;
            int iD = d();
            m = iD;
            int i3 = j;
            if (((k + i3) * i3) % l != iD) {
                j = d();
                m = 65;
            }
        }
        int i4 = j;
        if ((i4 * (k + i4)) % l != 0) {
            j = d();
            m = d();
        }
        return c0075.t(bArr);
    }

    private final Object k(String str, DisabledLogs disabledLogs, List<String> list, Continuation<? super com.inmobile.sse.models.Metadata> continuation) {
        try {
            throw null;
        } catch (Exception unused) {
            j = 65;
            try {
                throw null;
            } catch (Exception unused2) {
                j = 87;
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                        int i2 = j;
                        if (((k + i2) * i2) % a() != m) {
                            if (((d() + b()) * d()) % l != m) {
                                j = 29;
                                m = 58;
                            }
                            j = 28;
                            m = d();
                        }
                    } catch (Exception unused3) {
                        j = 0;
                        return kotlinx.coroutines.q0.g(new e(str, disabledLogs, list, null), continuation);
                    }
                }
            }
        }
    }

    public static final /* synthetic */ wr0.i0 l(C0075 c0075) {
        int i2 = j;
        if ((i2 * (b() + i2)) % l != 0) {
            j = d();
            m = d();
        }
        wr0.i0 i0Var = c0075.b;
        int i3 = j;
        if (((k + i3) * i3) % l != m) {
            j = 39;
            m = d();
            int i4 = j;
            if ((i4 * (k + i4)) % l != 0) {
                j = d();
                m = d();
            }
        }
        return i0Var;
    }

    private final String m() {
        List listPlus = CollectionsKt.plus(new CharRange('a', 'z'), new CharRange('A', Matrix.MATRIX_TYPE_ZERO));
        CharRange charRange = new CharRange('0', '9');
        int i2 = j;
        if ((i2 * (k + i2)) % a() != 0) {
            j = d();
            m = d();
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
            int i3 = j;
            if ((i3 * (k + i3)) % a() != 0) {
                j = d();
                m = 79;
            }
            arrayList.add(ch);
        }
        return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final Object o(IApplicationObject iApplicationObject, List<? extends IApplicationObject> list, String str, DisabledLogs disabledLogs, List<String> list2, Continuation<? super Payload> continuation) {
        c cVar = new c(iApplicationObject, list, this, str, disabledLogs, list2, null);
        int i2 = j;
        int i3 = k;
        if (((i2 + i3) * i2) % l != 0) {
            j = 93;
            m = d();
        }
        if (((i2 + i3) * j) % l != m) {
            j = d();
            m = 85;
        }
        Object objG = kotlinx.coroutines.q0.g(cVar, continuation);
        int i4 = j;
        if (((k + i4) * i4) % l != m) {
            j = 64;
            m = d();
        }
        return objG;
    }

    public static final /* synthetic */ j0 r(C0075 c0075) {
        j0 j0Var = c0075.g;
        int i2 = j;
        if (((k + i2) * i2) % l != m) {
            if (((d() + b()) * d()) % l != m) {
                j = 31;
                m = d();
            }
            j = 21;
            m = 6;
            if (((k + 21) * 21) % l != c()) {
                j = d();
                m = d();
            }
        }
        return j0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final byte[] t(byte[] bArr) throws InMobileFailedException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                int i2 = j;
                if ((i2 * (k + i2)) % l != 0) {
                    j = 44;
                    m = d();
                }
                try {
                    gZIPOutputStream.write(bArr, 0, bArr.length);
                    Unit unit = Unit.INSTANCE;
                    if (((j + b()) * j) % l != m) {
                        j = 43;
                        m = d();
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
        } catch (Exception e2) {
            s0.a.h("GZIP_COMPRESS_ERROR", e2);
            throw new InMobileFailedException("ERROR_GENERATING_OBJECT", "Failed to compress payload");
        }
    }

    public static final /* synthetic */ String w(C0075 c0075) {
        int i2 = j;
        if ((i2 * (k + i2)) % l != 0) {
            j = d();
            m = 41;
        }
        String strM = c0075.m();
        int i3 = j;
        int iA = ((k + i3) * i3) % a();
        int i4 = j;
        if (((k + i4) * i4) % l != m) {
            j = d();
            m = 65;
        }
        if (iA != m) {
            j = 1;
            m = 8;
        }
        return strM;
    }

    public static final /* synthetic */ wr0.h0 x(C0075 c0075) {
        int i2 = j;
        if (((k + i2) * i2) % l != m) {
            j = 21;
            m = d();
        }
        return c0075.d;
    }

    public static final /* synthetic */ Context y(C0075 c0075) {
        int i2 = j;
        int i3 = k;
        int i4 = l;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = m;
        if (i5 != i6) {
            if (((i3 + i2) * i2) % i4 != i6) {
                j = d();
                m = d();
            }
            j = d();
            m = 50;
        }
        Context context = c0075.a;
        int i7 = j;
        if ((i7 * (k + i7)) % l != 0) {
            j = d();
            m = d();
        }
        return context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    @NotNull
    public final Response I(@NotNull byte[] bArr) throws Exception {
        Intrinsics.checkNotNullParameter(bArr, "opaqueObject");
        Charset charset = Charsets.UTF_8;
        String str = new String(bArr, charset);
        byte[] bArrL = null;
        if (!StringsKt.contains$default(str, "encryptedBody", false, 2, (Object) null)) {
            throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Invalid response from the server - " + str);
        }
        try {
            Payload payload = (Payload) this.c.f(str, Payload.class);
            p1 p1Var = this.c;
            String str2 = new String(i1.i(payload.getHeader().getData()), charset);
            if (((d() + k) * d()) % l != m) {
                j = d();
                m = 49;
            }
            HeaderData headerData = (HeaderData) p1Var.f(str2, HeaderData.class);
            if (headerData.getHeaderDataCrypto().getBroadcastMessage() && headerData.getHeaderDataCrypto().getBroadcastKey() != null) {
                byte[] bArrQ = wr0.h0.q(this.d, wr0.d0.f204041C041C, headerData.getHeaderDataCrypto().getBroadcastKey(), null, 4, null);
                if (((j + b()) * j) % l != m) {
                    j = 24;
                    m = 73;
                }
                if (bArrQ != null) {
                    bArrL = i1.i(new String(bArrQ, charset));
                }
            }
            if (bArrL == null) {
                if (headerData.getHeaderDataCrypto().getWrappedSymEnckey() == null) {
                    throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "Failed to validate response payload due to missing keys");
                }
                bArrL = this.b.l(i1.i(headerData.getHeaderDataCrypto().getWrappedSymEnckey()));
            }
            byte[] bArrD = this.b.d(new SecretKeySpec(bArrL, 0, bArrL.length, "AES"), i1.i(headerData.getHeaderDataCrypto().getIv()), i1.i(payload.getEncryptedBody()));
            boolean gzip = payload.getHeader().getGzip();
            int i2 = j;
            if ((i2 * (b() + i2)) % l != 0) {
                j = d();
                m = d();
            }
            if (gzip) {
                bArrD = H(bArrD);
            }
            wr0.h0 h0Var = this.d;
            wr0.d0 d0Var = wr0.d0.f202041C041C041C;
            int i3 = j;
            if (((k + i3) * i3) % a() != m) {
                j = d();
                m = d();
            }
            h0Var.u(d0Var, "gzipSupport", String.valueOf(gzip));
            J(this.g.a().b(), bArrD, headerData, payload);
            return (Response) this.c.f(new String(bArrD, charset), Response.class);
        } catch (Exception e2) {
            if (e2 instanceof InMobileException) {
                throw e2;
            }
            String message = e2.getMessage();
            if (message == null) {
                message = e2.toString();
            }
            throw new InvalidResponseException("INVALID_OPAQUE_OBJECT", "An unexpected error has occurred: " + message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    @Nullable
    public final Object f(@NotNull List<String> list, @Nullable String str, @NotNull Continuation<? super Payload> continuation) {
        ApplicationObject applicationObjectD;
        List<String> list2 = list;
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i2 = j;
        if ((i2 * (k + i2)) % l != 0) {
            j = 11;
            m = d();
        }
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                int i3 = j;
                if (((k + i3) * i3) % a() != m) {
                    j = d();
                    m = d();
                }
                for (String str3 : arrayList) {
                    if (str3 != null) {
                        arrayList2.add(str3);
                    }
                }
                int i4 = j;
                if ((i4 * (k + i4)) % a() != 0) {
                    j = d();
                    m = 74;
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                int i5 = j;
                if (((k + i5) * i5) % l != m) {
                    j = d();
                    m = d();
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new ApplicationObject("request", new SigFileAppObjData((String) it2.next(), list.size() == 1 ? str : null)));
                }
                List mutableList = CollectionsKt.toMutableList(arrayList3);
                if (list.contains("model") && (applicationObjectD = D()) != null) {
                    Boxing.boxBoolean(mutableList.add(applicationObjectD));
                }
                return B(this, null, mutableList, null, null, null, continuation, 29, null);
            }
            String str4 = (String) it.next();
            switch (str4.hashCode()) {
                case -2007264100:
                    int iD = d();
                    if ((iD * (k + iD)) % a() != 0) {
                        j = 91;
                        m = d();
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

    @Nullable
    public final Object g(@Nullable Map<String, String> map, @Nullable String str, @NotNull Continuation<? super Payload> continuation) {
        Object objG = kotlinx.coroutines.q0.g(new a(map, str, null), continuation);
        int i2 = j;
        if ((i2 * (k + i2)) % l != 0) {
            j = d();
            k = d();
        }
        return objG;
    }

    @Nullable
    public final Object i(@NotNull Continuation<? super Payload> continuation) {
        ApplicationObject applicationObject = new ApplicationObject("unregister", (IAppObjectData) null, 2, (DefaultConstructorMarker) null);
        int i2 = j;
        int i3 = (k + i2) * i2;
        int iA = a();
        int i4 = j;
        if ((i4 * (k + i4)) % l != 0) {
            j = 66;
            m = 3;
        }
        if (i3 % iA != m) {
            j = d();
            m = d();
            int i5 = j;
            if ((i5 * (k + i5)) % l != 0) {
                j = d();
                m = 89;
            }
        }
        return B(this, applicationObject, null, null, null, null, continuation, 30, null);
    }

    @Nullable
    public final Object n(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super Payload> continuation) {
        InAuthenticateAppObjData inAuthenticateAppObjData = new InAuthenticateAppObjData((String) null, (String) null, str, str2, str4, str3, 3, (DefaultConstructorMarker) null);
        int i2 = j;
        if ((i2 * (b() + i2)) % l != 0) {
            j = d();
            m = d();
        }
        int i3 = j;
        if (((k + i3) * i3) % l != m) {
            j = 83;
            m = d();
            if (((d() + k) * d()) % l != m) {
                j = 26;
                m = 94;
            }
        }
        return B(this, new ApplicationObject("acknowledge_inauthenticate_message", inAuthenticateAppObjData), null, null, null, null, continuation, 30, null);
    }

    @Nullable
    public final Object q(@NotNull List<? extends h> list, @NotNull Continuation<? super Map<String, ? extends List<?>>> continuation) {
        List<h> listC = wr0.v.a.c(list);
        int i2 = j;
        if (((k + i2) * i2) % l != m) {
            j = 56;
            m = d();
        }
        int i3 = j;
        if ((i3 * (k + i3)) % l != 0) {
            j = d();
            m = d();
        }
        Object objG = kotlinx.coroutines.q0.g(new g(listC, this, null), continuation);
        if (((d() + k) * d()) % l != m) {
            j = d();
            m = d();
        }
        return objG;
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
    @Nullable
    public final Object s(@NotNull List<? extends h> list, boolean z, @Nullable Map<String, String> map, @Nullable String str, @Nullable DisabledLogs disabledLogs, @Nullable MLScoringLog mLScoringLog, @NotNull Continuation<? super Payload> continuation) {
        b bVar;
        int i2;
        Map<String, String> map2;
        DisabledLogs disabledLogs2;
        boolean z2;
        List list2;
        List<? extends h> list3;
        String str2;
        C0075 c0075;
        Ref.ObjectRef objectRef;
        long jCurrentTimeMillis;
        Map<String, String> map3;
        List<? extends h> list4;
        rrdmyaixwdidvtq.f fVar;
        boolean z3;
        String str3;
        List<? extends h> list5;
        List list6;
        long j2;
        rrdmyaixwdidvtq.f fVar2;
        Map<String, String> map4;
        C0075 c0076;
        DisabledLogs disabledLogs3;
        String str4;
        Ref.ObjectRef objectRef2;
        String str5;
        Object objQ;
        List<? extends h> list7;
        Ref.ObjectRef objectRef3;
        String formattedDateTime$sse_stNormalRelease;
        String str6;
        ArrayList arrayList;
        Iterator<T> it;
        List mutableList;
        int i3;
        Object obj;
        List list8;
        List list9;
        C0075 c0077;
        Object objAwait;
        List list10;
        C0075 c0078;
        int i4;
        Object objB;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i5 = bVar.A;
            int i6 = j;
            if ((i6 * (k + i6)) % l != 0) {
                j = 38;
                m = d();
            }
            if ((i5 & Integer.MIN_VALUE) != 0) {
                bVar.A -= Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object obj2 = bVar2.y;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar2.A;
        if (i7 == 0) {
            i2 = 43;
            ResultKt.throwOnFailure(obj2);
            ArrayList arrayList2 = new ArrayList();
            int i8 = j;
            if ((i8 * (b() + i8)) % l != 0) {
                j = 23;
                m = d();
            }
            j jVar = this.e;
            rrdmyaixwdidvtq.a.b bVar3 = rrdmyaixwdidvtq.a.b.a;
            List<? extends wr0.o<?>> listListOf = CollectionsKt.listOf(new wr0.o[]{bVar3.d(), bVar3.e()});
            bVar2.o = this;
            bVar2.p = list;
            map2 = map;
            bVar2.q = map2;
            bVar2.r = str;
            disabledLogs2 = disabledLogs;
            bVar2.s = disabledLogs2;
            bVar2.t = arrayList2;
            z2 = z;
            bVar2.w = z2;
            bVar2.A = 1;
            Object objA = jVar.a(listListOf, bVar2);
            int i9 = j;
            if (((k + i9) * i9) % l != m) {
                j = d();
                m = 1;
            }
            if (objA != coroutine_suspended) {
                list2 = arrayList2;
                obj2 = objA;
                list3 = list;
                str2 = str;
                c0075 = this;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            i2 = 43;
            boolean z4 = bVar2.w;
            list2 = (List) bVar2.t;
            DisabledLogs disabledLogs4 = (DisabledLogs) bVar2.s;
            str2 = (String) bVar2.r;
            int i10 = j;
            if ((i10 * (k + i10)) % l != 0) {
                j = 58;
                m = 43;
            }
            map2 = (Map) bVar2.q;
            list3 = (List) bVar2.p;
            c0075 = (C0075) bVar2.o;
            ResultKt.throwOnFailure(obj2);
            z2 = z4;
            disabledLogs2 = disabledLogs4;
        } else {
            if (i7 == 2) {
                i2 = 43;
                j2 = bVar2.x;
                z3 = bVar2.w;
                objectRef2 = (Ref.ObjectRef) bVar2.v;
                fVar2 = (rrdmyaixwdidvtq.f) bVar2.u;
                list6 = (List) bVar2.t;
                disabledLogs3 = (DisabledLogs) bVar2.s;
                str4 = (String) bVar2.r;
                map4 = (Map) bVar2.q;
                list5 = (List) bVar2.p;
                c0076 = (C0075) bVar2.o;
                ResultKt.throwOnFailure(obj2);
                List list11 = list6;
                fVar = fVar2;
                jCurrentTimeMillis = j2;
                list2 = list11;
                objectRef = objectRef2;
                list4 = list5;
                map3 = map4;
                str3 = str4;
                disabledLogs2 = disabledLogs3;
                c0075 = c0076;
                str5 = (String) fVar.e(rrdmyaixwdidvtq.a.b.a.d());
                if (str5 != null) {
                    if (((d() + k) * d()) % l != m) {
                        j = 98;
                        m = d();
                    }
                    Boxing.boxBoolean(list2.add(AFATokenApplicationObject.Companion.create(str5)));
                }
                bVar2.o = c0075;
                bVar2.p = list4;
                bVar2.q = map3;
                bVar2.r = str3;
                bVar2.s = disabledLogs2;
                bVar2.t = list2;
                bVar2.u = fVar;
                bVar2.v = objectRef;
                bVar2.w = z3;
                bVar2.x = jCurrentTimeMillis;
                bVar2.A = 3;
                objQ = c0075.q(list4, bVar2);
                if (objQ != coroutine_suspended) {
                    list7 = list4;
                    objectRef3 = objectRef;
                    obj2 = objQ;
                    List<? extends h> list12 = list7;
                    String str7 = str3;
                    Map map5 = (Map) obj2;
                    formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                    float fCurrentTimeMillis = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                    if (map3 != null) {
                        i4 = j;
                        if ((i4 * (k + i4)) % a() != 0) {
                            j = 68;
                            m = 84;
                        }
                        Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                    }
                    str6 = str7;
                    list2.add(new LogsApplicationObject((String) null, map5, (String) null, (String) null, str7, formattedDateTime$sse_stNormalRelease, i, (String) fVar.e(rrdmyaixwdidvtq.a.b.a.e()), fCurrentTimeMillis, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                    List<? extends h> list13 = list12;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list13, 10));
                    it = list13.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((h) it.next()).m299043B043B043B043B043B());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    i3 = j;
                    if (((k + i3) * i3) % l != m) {
                        j = i2;
                        m = d();
                    }
                    if (z3) {
                        mutableList.add("android_message_digest");
                        Object obj3 = objectRef3.element;
                        Intrinsics.checkNotNull(obj3);
                        bVar2.o = c0075;
                        bVar2.p = str6;
                        bVar2.q = disabledLogs2;
                        bVar2.r = list2;
                        bVar2.s = mutableList;
                        obj = null;
                        bVar2.t = null;
                        bVar2.u = null;
                        bVar2.v = null;
                        bVar2.A = 4;
                        objAwait = ((kotlinx.coroutines.w0) obj3).await(bVar2);
                        if (objAwait != coroutine_suspended) {
                            obj2 = objAwait;
                            list10 = mutableList;
                            c0078 = c0075;
                        }
                    } else {
                        obj = null;
                        list8 = mutableList;
                        list9 = list2;
                        c0077 = c0075;
                        DisabledLogs disabledLogs5 = disabledLogs2;
                        bVar2.o = obj;
                        bVar2.p = obj;
                        bVar2.q = obj;
                        bVar2.r = obj;
                        bVar2.s = obj;
                        bVar2.t = obj;
                        bVar2.u = obj;
                        bVar2.v = obj;
                        bVar2.A = 5;
                        objB = B(c0077, null, list9, str6, disabledLogs5, list8, bVar2, 1, null);
                        if (objB == coroutine_suspended) {
                            return objB;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i7 == 3) {
                jCurrentTimeMillis = bVar2.x;
                z3 = bVar2.w;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) bVar2.v;
                fVar = (rrdmyaixwdidvtq.f) bVar2.u;
                int i11 = j;
                if ((i11 * (b() + i11)) % l != 0) {
                    j = d();
                    m = d();
                }
                List list14 = (List) bVar2.t;
                disabledLogs2 = (DisabledLogs) bVar2.s;
                str3 = (String) bVar2.r;
                map3 = (Map) bVar2.q;
                i2 = 43;
                List<? extends h> list15 = (List) bVar2.p;
                C0075 c0079 = (C0075) bVar2.o;
                ResultKt.throwOnFailure(obj2);
                list7 = list15;
                objectRef3 = objectRef4;
                list2 = list14;
                c0075 = c0079;
                List<? extends h> list16 = list7;
                String str8 = str3;
                Map map6 = (Map) obj2;
                formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                float fCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                if (map3 != null) {
                    i4 = j;
                    if ((i4 * (k + i4)) % a() != 0) {
                        j = 68;
                        m = 84;
                    }
                    Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                }
                str6 = str8;
                list2.add(new LogsApplicationObject((String) null, map6, (String) null, (String) null, str8, formattedDateTime$sse_stNormalRelease, i, (String) fVar.e(rrdmyaixwdidvtq.a.b.a.e()), fCurrentTimeMillis2, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                List<? extends h> list17 = list16;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
                it = list17.iterator();
                while (it.hasNext()) {
                    arrayList.add(((h) it.next()).m299043B043B043B043B043B());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                i3 = j;
                if (((k + i3) * i3) % l != m) {
                    j = i2;
                    m = d();
                }
                if (z3) {
                    mutableList.add("android_message_digest");
                    Object obj4 = objectRef3.element;
                    Intrinsics.checkNotNull(obj4);
                    bVar2.o = c0075;
                    bVar2.p = str6;
                    bVar2.q = disabledLogs2;
                    bVar2.r = list2;
                    bVar2.s = mutableList;
                    obj = null;
                    bVar2.t = null;
                    bVar2.u = null;
                    bVar2.v = null;
                    bVar2.A = 4;
                    objAwait = ((kotlinx.coroutines.w0) obj4).await(bVar2);
                    if (objAwait != coroutine_suspended) {
                        obj2 = objAwait;
                        list10 = mutableList;
                        c0078 = c0075;
                    }
                } else {
                    obj = null;
                    list8 = mutableList;
                    list9 = list2;
                    c0077 = c0075;
                    DisabledLogs disabledLogs6 = disabledLogs2;
                    bVar2.o = obj;
                    bVar2.p = obj;
                    bVar2.q = obj;
                    bVar2.r = obj;
                    bVar2.s = obj;
                    bVar2.t = obj;
                    bVar2.u = obj;
                    bVar2.v = obj;
                    bVar2.A = 5;
                    objB = B(c0077, null, list9, str6, disabledLogs6, list8, bVar2, 1, null);
                    if (objB == coroutine_suspended) {
                        return objB;
                    }
                }
                return coroutine_suspended;
            }
            if (i7 != 4) {
                if (i7 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return obj2;
            }
            list10 = (List) bVar2.s;
            list2 = (List) bVar2.r;
            DisabledLogs disabledLogs7 = (DisabledLogs) bVar2.q;
            str6 = (String) bVar2.p;
            c0078 = (C0075) bVar2.o;
            ResultKt.throwOnFailure(obj2);
            disabledLogs2 = disabledLogs7;
            obj = null;
        }
        list2.add((IApplicationObject) obj2);
        list8 = list10;
        list9 = list2;
        c0077 = c0078;
        DisabledLogs disabledLogs8 = disabledLogs2;
        bVar2.o = obj;
        bVar2.p = obj;
        bVar2.q = obj;
        bVar2.r = obj;
        bVar2.s = obj;
        bVar2.t = obj;
        bVar2.u = obj;
        bVar2.v = obj;
        bVar2.A = 5;
        objB = B(c0077, null, list9, str6, disabledLogs8, list8, bVar2, 1, null);
        if (objB == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objB;
        rrdmyaixwdidvtq.f fVar3 = (rrdmyaixwdidvtq.f) obj2;
        objectRef = new Ref.ObjectRef();
        jCurrentTimeMillis = System.currentTimeMillis();
        if (z2) {
            d dVar = new d(objectRef, c0075, null);
            bVar2.o = c0075;
            bVar2.p = list3;
            bVar2.q = map2;
            bVar2.r = str2;
            bVar2.s = disabledLogs2;
            bVar2.t = list2;
            bVar2.u = fVar3;
            bVar2.v = objectRef;
            bVar2.w = z2;
            bVar2.x = jCurrentTimeMillis;
            bVar2.A = 2;
            if (kotlinx.coroutines.q0.g(dVar, bVar2) != coroutine_suspended) {
                list5 = list3;
                list6 = list2;
                j2 = jCurrentTimeMillis;
                fVar2 = fVar3;
                z3 = z2;
                map4 = map2;
                c0076 = c0075;
                disabledLogs3 = disabledLogs2;
                str4 = str2;
                objectRef2 = objectRef;
                List list18 = list6;
                fVar = fVar2;
                jCurrentTimeMillis = j2;
                list2 = list18;
                objectRef = objectRef2;
                list4 = list5;
                map3 = map4;
                str3 = str4;
                disabledLogs2 = disabledLogs3;
                c0075 = c0076;
                str5 = (String) fVar.e(rrdmyaixwdidvtq.a.b.a.d());
                if (str5 != null) {
                    if (((d() + k) * d()) % l != m) {
                        j = 98;
                        m = d();
                    }
                    Boxing.boxBoolean(list2.add(AFATokenApplicationObject.Companion.create(str5)));
                }
                bVar2.o = c0075;
                bVar2.p = list4;
                bVar2.q = map3;
                bVar2.r = str3;
                bVar2.s = disabledLogs2;
                bVar2.t = list2;
                bVar2.u = fVar;
                bVar2.v = objectRef;
                bVar2.w = z3;
                bVar2.x = jCurrentTimeMillis;
                bVar2.A = 3;
                objQ = c0075.q(list4, bVar2);
                if (objQ != coroutine_suspended) {
                    list7 = list4;
                    objectRef3 = objectRef;
                    obj2 = objQ;
                    List<? extends h> list19 = list7;
                    String str9 = str3;
                    Map map7 = (Map) obj2;
                    formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                    float fCurrentTimeMillis3 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                    if (map3 != null) {
                        i4 = j;
                        if ((i4 * (k + i4)) % a() != 0) {
                            j = 68;
                            m = 84;
                        }
                        Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                    }
                    str6 = str9;
                    list2.add(new LogsApplicationObject((String) null, map7, (String) null, (String) null, str9, formattedDateTime$sse_stNormalRelease, i, (String) fVar.e(rrdmyaixwdidvtq.a.b.a.e()), fCurrentTimeMillis3, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                    List<? extends h> list110 = list19;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list110, 10));
                    it = list110.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((h) it.next()).m299043B043B043B043B043B());
                    }
                    mutableList = CollectionsKt.toMutableList(arrayList);
                    i3 = j;
                    if (((k + i3) * i3) % l != m) {
                        j = i2;
                        m = d();
                    }
                    if (z3) {
                        mutableList.add("android_message_digest");
                        Object obj5 = objectRef3.element;
                        Intrinsics.checkNotNull(obj5);
                        bVar2.o = c0075;
                        bVar2.p = str6;
                        bVar2.q = disabledLogs2;
                        bVar2.r = list2;
                        bVar2.s = mutableList;
                        obj = null;
                        bVar2.t = null;
                        bVar2.u = null;
                        bVar2.v = null;
                        bVar2.A = 4;
                        objAwait = ((kotlinx.coroutines.w0) obj5).await(bVar2);
                        if (objAwait != coroutine_suspended) {
                            obj2 = objAwait;
                            list10 = mutableList;
                            c0078 = c0075;
                            list2.add((IApplicationObject) obj2);
                            list8 = list10;
                            list9 = list2;
                            c0077 = c0078;
                            DisabledLogs disabledLogs9 = disabledLogs2;
                            bVar2.o = obj;
                            bVar2.p = obj;
                            bVar2.q = obj;
                            bVar2.r = obj;
                            bVar2.s = obj;
                            bVar2.t = obj;
                            bVar2.u = obj;
                            bVar2.v = obj;
                            bVar2.A = 5;
                            objB = B(c0077, null, list9, str6, disabledLogs9, list8, bVar2, 1, null);
                            if (objB == coroutine_suspended) {
                                return objB;
                            }
                        }
                    } else {
                        obj = null;
                        list8 = mutableList;
                        list9 = list2;
                        c0077 = c0075;
                        DisabledLogs disabledLogs10 = disabledLogs2;
                        bVar2.o = obj;
                        bVar2.p = obj;
                        bVar2.q = obj;
                        bVar2.r = obj;
                        bVar2.s = obj;
                        bVar2.t = obj;
                        bVar2.u = obj;
                        bVar2.v = obj;
                        bVar2.A = 5;
                        objB = B(c0077, null, list9, str6, disabledLogs10, list8, bVar2, 1, null);
                        if (objB == coroutine_suspended) {
                            return objB;
                        }
                    }
                }
            }
        } else {
            map3 = map2;
            list4 = list3;
            fVar = fVar3;
            z3 = z2;
            str3 = str2;
            str5 = (String) fVar.e(rrdmyaixwdidvtq.a.b.a.d());
            if (str5 != null) {
                if (((d() + k) * d()) % l != m) {
                    j = 98;
                    m = d();
                }
                Boxing.boxBoolean(list2.add(AFATokenApplicationObject.Companion.create(str5)));
            }
            bVar2.o = c0075;
            bVar2.p = list4;
            bVar2.q = map3;
            bVar2.r = str3;
            bVar2.s = disabledLogs2;
            bVar2.t = list2;
            bVar2.u = fVar;
            bVar2.v = objectRef;
            bVar2.w = z3;
            bVar2.x = jCurrentTimeMillis;
            bVar2.A = 3;
            objQ = c0075.q(list4, bVar2);
            if (objQ != coroutine_suspended) {
                list7 = list4;
                objectRef3 = objectRef;
                obj2 = objQ;
                List<? extends h> list111 = list7;
                String str10 = str3;
                Map map8 = (Map) obj2;
                formattedDateTime$sse_stNormalRelease = MMEUtilities.INSTANCE.getFormattedDateTime$sse_stNormalRelease(System.currentTimeMillis());
                float fCurrentTimeMillis4 = (System.currentTimeMillis() - jCurrentTimeMillis) / 1000.0f;
                if (map3 != null) {
                    i4 = j;
                    if ((i4 * (k + i4)) % a() != 0) {
                        j = 68;
                        m = 84;
                    }
                    Boxing.boxBoolean(list2.add(new CustomApplicationObject("custom_event", new CustomLogAppObjData((String) null, formattedDateTime$sse_stNormalRelease, map3, 1, (DefaultConstructorMarker) null))));
                }
                str6 = str10;
                list2.add(new LogsApplicationObject((String) null, map8, (String) null, (String) null, str10, formattedDateTime$sse_stNormalRelease, i, (String) fVar.e(rrdmyaixwdidvtq.a.b.a.e()), fCurrentTimeMillis4, (MLScoringLog) null, 525, (DefaultConstructorMarker) null));
                List<? extends h> list112 = list111;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list112, 10));
                it = list112.iterator();
                while (it.hasNext()) {
                    arrayList.add(((h) it.next()).m299043B043B043B043B043B());
                }
                mutableList = CollectionsKt.toMutableList(arrayList);
                i3 = j;
                if (((k + i3) * i3) % l != m) {
                    j = i2;
                    m = d();
                }
                if (z3) {
                    mutableList.add("android_message_digest");
                    Object obj6 = objectRef3.element;
                    Intrinsics.checkNotNull(obj6);
                    bVar2.o = c0075;
                    bVar2.p = str6;
                    bVar2.q = disabledLogs2;
                    bVar2.r = list2;
                    bVar2.s = mutableList;
                    obj = null;
                    bVar2.t = null;
                    bVar2.u = null;
                    bVar2.v = null;
                    bVar2.A = 4;
                    objAwait = ((kotlinx.coroutines.w0) obj6).await(bVar2);
                    if (objAwait != coroutine_suspended) {
                        obj2 = objAwait;
                        list10 = mutableList;
                        c0078 = c0075;
                        list2.add((IApplicationObject) obj2);
                        list8 = list10;
                        list9 = list2;
                        c0077 = c0078;
                        DisabledLogs disabledLogs11 = disabledLogs2;
                        bVar2.o = obj;
                        bVar2.p = obj;
                        bVar2.q = obj;
                        bVar2.r = obj;
                        bVar2.s = obj;
                        bVar2.t = obj;
                        bVar2.u = obj;
                        bVar2.v = obj;
                        bVar2.A = 5;
                        objB = B(c0077, null, list9, str6, disabledLogs11, list8, bVar2, 1, null);
                        if (objB == coroutine_suspended) {
                            return objB;
                        }
                    }
                } else {
                    obj = null;
                    list8 = mutableList;
                    list9 = list2;
                    c0077 = c0075;
                    DisabledLogs disabledLogs12 = disabledLogs2;
                    bVar2.o = obj;
                    bVar2.p = obj;
                    bVar2.q = obj;
                    bVar2.r = obj;
                    bVar2.s = obj;
                    bVar2.t = obj;
                    bVar2.u = obj;
                    bVar2.v = obj;
                    bVar2.A = 5;
                    objB = B(c0077, null, list9, str6, disabledLogs12, list8, bVar2, 1, null);
                    if (objB == coroutine_suspended) {
                        return objB;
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
    @Nullable
    public final Object u(@NotNull List<String> list, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super Payload> continuation) {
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
                        int i2 = j;
                        if ((i2 * (k + i2)) % l != 0) {
                            j = d();
                            m = 23;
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
                        int i3 = j;
                        if ((i3 * (b() + i3)) % l != 0) {
                            j = 50;
                            m = d();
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
        int i4 = j;
        if (((k + i4) * i4) % l != m) {
            j = 44;
            m = 5;
        }
        return B(this, null, arrayList, null, null, null, continuation, 29, null);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    @Nullable
    public final Object v(@Nullable String str, @NotNull Continuation<? super Payload> continuation) {
        InAuthenticatePendingMessageAppObjData inAuthenticatePendingMessageAppObjData;
        if (str != null) {
            inAuthenticatePendingMessageAppObjData = new InAuthenticatePendingMessageAppObjData((String) null, new InAuthenticateUniqueID(str), 1, (DefaultConstructorMarker) null);
            int iD = d();
            if ((iD * (k + iD)) % l != 0) {
                j = d();
                m = d();
            }
        } else {
            inAuthenticatePendingMessageAppObjData = new InAuthenticatePendingMessageAppObjData((String) null, (InAuthenticateUniqueID) null, 3, (DefaultConstructorMarker) null);
            int i2 = j;
            if (((k + i2) * i2) % l != m) {
                j = d();
                m = d();
            }
        }
        return B(this, inAuthenticatePendingMessageAppObjData, null, null, null, null, continuation, 30, null);
    }

    @Nullable
    public final Object z(@Nullable String str, @NotNull Continuation<? super Payload> continuation) {
        if (str == null) {
            int i2 = j;
            if ((i2 * (k + i2)) % l != 0) {
                j = d();
                m = d();
            }
            str = "deviceToken";
        }
        InAuthenticateAppObjData inAuthenticateAppObjData = new InAuthenticateAppObjData((String) null, str, (String) null, (String) null, (String) null, (String) null, 61, (DefaultConstructorMarker) null);
        if (((d() + b()) * d()) % l != m) {
            j = 76;
            m = 61;
        }
        ApplicationObject applicationObject = new ApplicationObject("update_inauthenticate_enrollment", inAuthenticateAppObjData);
        int i3 = j;
        if (((k + i3) * i3) % l != m) {
            j = 95;
            m = d();
        }
        return B(this, applicationObject, null, null, null, null, continuation, 30, null);
    }
}
