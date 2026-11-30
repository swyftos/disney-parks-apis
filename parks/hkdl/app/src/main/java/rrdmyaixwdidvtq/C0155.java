package rrdmyaixwdidvtq;

import android.content.pm.PackageManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidParameterException;
import com.inmobile.MLScoringLog;
import com.inmobile.MMEConstants;
import com.inmobile.MalwareCategory;
import com.inmobile.MalwareLog;
import com.inmobile.RootLog;
import com.inmobile.WhiteboxPolicy;
import com.inmobile.sse.models.DeltaResponse;
import com.inmobile.sse.models.DisabledLogs;
import com.inmobile.sse.models.ErrorData;
import com.inmobile.sse.models.MLModel;
import com.inmobile.sse.models.MalwareSigFile;
import com.inmobile.sse.models.MobileRiskModelResponse;
import com.inmobile.sse.models.ModelVersion;
import com.inmobile.sse.models.Models;
import com.inmobile.sse.models.Payload;
import com.inmobile.sse.models.RegistrationResponse;
import com.inmobile.sse.models.Response;
import com.inmobile.sse.models.ServerInstructionSet;
import com.inmobile.sse.models.ServerKeys;
import com.inmobile.sse.models.SigFileVersions;
import com.inmobile.sse.models.SignatureData;
import com.inmobile.sse.models.SignatureList;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import gq0.i1;
import gq0.p1;
import gq0.r1;
import java.io.File;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0085\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\"\u001a\u00020!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J-\u0010'\u001a\u00020!2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020!2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010(Jq\u00105\u001a\u00020!2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0$2\u0006\u0010-\u001a\u00020,2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020,\u0018\u00010.2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0086@ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020!2\b\u00107\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b8\u00109J7\u0010;\u001a\u00020!2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010.2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u00020!2\u0006\u0010=\u001a\u00020\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b>\u00109J\u0013\u0010?\u001a\u00020!H\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010\u001aJ\u001f\u0010@\u001a\u00020!2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b@\u00109J\u000f\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u0004\u0018\u00010\u001d2\b\u0010D\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\bE\u00109J\u001b\u0010G\u001a\u00020F2\u0006\u00104\u001a\u000203H\u0086@ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u0013\u0010J\u001a\u00020IH\u0086@ø\u0001\u0000¢\u0006\u0004\bJ\u0010\u001aJ\u001b\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020,H\u0086@ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ#\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0Q2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u00162\f\u0010U\u001a\b\u0012\u0004\u0012\u00020T0$H\u0002¢\u0006\u0004\bV\u0010WJ#\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010.2\b\u0010X\u001a\u0004\u0018\u00010!¢\u0006\u0004\bY\u0010ZJ\u001f\u0010^\u001a\u00020,2\u0006\u0010\\\u001a\u00020[2\b\b\u0002\u0010]\u001a\u00020,¢\u0006\u0004\b^\u0010_J?\u0010d\u001a\u00020\u00162\b\u0010`\u001a\u0004\u0018\u00010\u001d2\b\u0010a\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020,¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020,2\b\u0010:\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020,¢\u0006\u0004\bj\u0010gJ\u000f\u0010k\u001a\u00020\u0016H\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0016H\u0002¢\u0006\u0004\bm\u0010lJ\r\u0010n\u001a\u00020\u0016¢\u0006\u0004\bn\u0010lJ\u0017\u0010q\u001a\u00020\u00162\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJK\u0010s\u001a\u00020!2\b\u0010`\u001a\u0004\u0018\u00010\u001d2\b\u0010a\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\bs\u0010tJ?\u0010y\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u001d2\b\u0010p\u001a\u0004\u0018\u00010!2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\by\u0010zJ5\u0010{\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u001d2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\b{\u0010|J5\u0010}\u001a\u00020!2\b\u0010u\u001a\u0004\u0018\u00010\u001d2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\b}\u0010|J?\u0010~\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u001d2\b\u0010p\u001a\u0004\u0018\u00010!2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\b~\u0010zR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u007fR\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0080\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0081\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0084\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0086\u0001"}, d2 = {"Lcom/inmobile/sse/core/api/ApiCore;", "", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "opaqueObjectCore", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/core/api/EntitlementsService;", "entitlementsService", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "<init>", "(Lcom/inmobile/sse/core/payload/OpaqueObjectCore;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/sse/core/api/EntitlementsService;Lcom/inmobile/sse/core/InMobileStateManager;)V", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;)V", "destroyLocalState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "", "response", "eventId", MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, "", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requestList", Constants.versionKey, "generateDeltaRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateListRequestPayload", "Lcom/inmobile/sse/datacollection/snapshots/Snapshots;", "clientLogConfig", "", "includeAndroidMessageDigest", "", "customLog", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "generateLogPayload", "(Ljava/util/List;ZLjava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "generateRegistration", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payload", "generateUbaPayload", "generateUnregisterPayload", "generateUpdateDeviceTokenPayload", "Lcom/inmobile/sse/core/api/BiometricService;", "getBiometricServiceOrThrow", "()Lcom/inmobile/sse/core/api/BiometricService;", "listType", "getListVersion", "Lcom/inmobile/MLScoringLog;", "getLocalModelState", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "detectHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/models/Response$Obj;", "obj", "", "handleDeltaResponse", "(Lcom/inmobile/sse/models/Response$Obj;)Ljava/util/Map;", "Lcom/inmobile/sse/models/MLModel;", "mlModels", "handleMlResponse", "(Ljava/util/List;)V", "opaqueObject", "handlePayload", "([B)Ljava/util/Map;", "Lcom/inmobile/sse/core/api/Entitlements;", "entitlement", "defaultToTrue", "hasEntitlement", "(Lcom/inmobile/sse/core/api/Entitlements;Z)Z", "accountGuid", "serverKeysMessage", "applicationId", "advertisingId", "initialize", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "()Z", "isDeviceTokenUpdated", "(Ljava/lang/String;)Z", "isRegistered", "requireEntitlement", "()V", "requireInitialized", "requireRegistered", "Lcom/inmobile/sse/models/SignatureData;", "data", "storeSigList", "(Lcom/inmobile/sse/models/SignatureData;)V", "upgrade", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "whiteBoxUpdateItem", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/core/api/EntitlementsService;", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Lcom/inmobile/sse/core/InMobileStateManager;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApiCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiCore.kt\ncom/inmobile/sse/core/api/ApiCore\n+ 2 JsonSerializationService.kt\ncom/inmobile/sse/serialization/JsonSerializationServiceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1082:1\n80#2:1083\n1549#3:1084\n1620#3,3:1085\n766#3:1088\n857#3,2:1089\n1549#3:1101\n1620#3,3:1102\n766#3:1105\n857#3,2:1106\n1603#3,9:1108\n1855#3:1117\n1856#3:1119\n1612#3:1120\n1855#3,2:1122\n800#3,11:1129\n1855#3,2:1172\n1855#3,2:1174\n1855#3:1176\n766#3:1177\n857#3,2:1178\n1856#3:1180\n1855#3,2:1185\n1747#3,3:1188\n1747#3,3:1193\n6#4,10:1091\n6#4,10:1140\n6#4,10:1152\n6#4,10:1162\n1#5:1118\n1#5:1121\n215#6,2:1124\n215#6,2:1126\n215#6,2:1181\n215#6,2:1183\n215#6:1187\n216#6:1191\n215#6:1192\n216#6:1196\n77#7:1128\n13579#8,2:1150\n*S KotlinDebug\n*F\n+ 1 ApiCore.kt\ncom/inmobile/sse/core/api/ApiCore\n*L\n82#1:1083\n157#1:1084\n157#1:1085,3\n157#1:1088\n157#1:1089,2\n172#1:1101\n172#1:1102,3\n190#1:1105\n190#1:1106,2\n191#1:1108,9\n191#1:1117\n191#1:1119\n191#1:1120\n368#1:1122,2\n653#1:1129,11\n830#1:1172,2\n847#1:1174,2\n990#1:1176\n991#1:1177\n991#1:1178,2\n990#1:1180\n1021#1:1185,2\n1040#1:1188,3\n1057#1:1193,3\n162#1:1091,10\n783#1:1140,10\n824#1:1152,10\n826#1:1162,10\n191#1:1118\n371#1:1124,2\n456#1:1126,2\n1000#1:1181,2\n1010#1:1183,2\n1031#1:1187\n1031#1:1191\n1048#1:1192\n1048#1:1196\n653#1:1128\n792#1:1150,2\n*E\n"})
public final class C0155 {
    public static final j g = new j(null);
    private static final Regex h = new Regex("((\\d+)\\.(\\d+)\\.(\\d+))|((\\d+)\\.(\\d+))|(\\d+)");
    private static Map<MMEConstants.DISCLOSURES, Boolean> i = null;
    private static final byte[] j;
    public static int k = 17;
    public static int l = 0;
    public static int m = 1;
    public static int n = 2;
    private final C0140 a;
    private final p1 b;
    private final gq0.h0 c;
    private final rrdmyaixwdidvtq.j d;
    private final C0145 e;
    private final j0 f;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/MLScoringLog;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$getLocalModelState$2", f = "ApiCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super MLScoringLog>, Object> {
        public int j;
        public final /* synthetic */ MMEConstants.MLEventType k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MMEConstants.MLEventType mLEventType, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = mLEventType;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 37;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super MLScoringLog> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            if (((n() + l()) * n()) % m() != k()) {
                int iN2 = n();
                int iL = (iN2 * (l() + iN2)) % m();
            }
            return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.k, continuation);
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            int iN2 = ((n() + l()) * n()) % m();
            k();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super MLScoringLog> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            Object objA = a(p0Var, continuation);
            if (((n() + l()) * n()) % m() != k()) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            return objA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = n();
                int iL = (iN2 * (l() + iN2)) % m();
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return gq0.y.a.b(this.k);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0}, l = {554}, m = "whiteBoxCreateItem", n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public Object j;
        public Object k;
        public /* synthetic */ Object l;
        public int n;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iM = m();
            int iK = (iM * (k() + iM)) % l();
            this.l = obj;
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % l();
            this.n |= IntCompanionObject.MIN_VALUE;
            return C0155.this.M(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$c */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {136}, m = "generateUnregisterPayload", n = {"this"}, s = {"L$0"})
    public static final class c extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 57;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            int iK = ((k() + l()) * k()) % m();
            n();
            int i = this.m;
            int iK2 = ((k() + l()) * k()) % m();
            int iK3 = ((k() + l()) * k()) % m();
            n();
            n();
            this.m = i | IntCompanionObject.MIN_VALUE;
            return C0155.this.o(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)[B"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$generateDeltaRequestPayload$2", f = "ApiCore.kt", i = {}, l = {286, 289}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ List<String> l;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<String> list, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.l = list;
            this.m = str;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 13;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            int iL = ((l() + m()) * l()) % k();
            int iN = n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            if (iL != iN) {
                int iL3 = l();
                int iM2 = (iL3 * (m() + iL3)) % k();
            }
            return ((d) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C0155.this.new d(this.l, this.m, continuation);
            int iL = l();
            if ((iL * (m() + iL)) % k() != 0) {
                int iL2 = ((l() + m()) * l()) % k();
                n();
                int iL3 = ((l() + m()) * l()) % k();
                n();
            }
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            int iL2 = l();
            int iM2 = m();
            int iL3 = ((l() + m()) * l()) % k();
            n();
            int iL4 = ((iL2 + iM2) * l()) % k();
            n();
            return a(p0Var, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                rrdmyaixwdidvtq.j jVar = C0155.this.d;
                List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.l());
                this.j = 1;
                obj = jVar.a(listListOf, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            byte[] bytes = C0155.f(C0155.this).e((Payload) obj).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
            String str = (String) ((rrdmyaixwdidvtq.f) obj).f(rrdmyaixwdidvtq.a.a.l());
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            C0140 c0140W = C0155.w(C0155.this);
            List<String> list = this.l;
            String str2 = this.m;
            this.j = 2;
            obj = c0140W.u(list, str, str2, this);
            int iL2 = ((l() + m()) * l()) % k();
            n();
            int iL3 = l();
            int iM2 = (iL3 * (m() + iL3)) % k();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$e */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {}, l = {500}, m = "getListVersion", n = {}, s = {})
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public static int k() {
            return 78;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            this.j = obj;
            this.l |= IntCompanionObject.MIN_VALUE;
            int iK2 = k();
            if ((iK2 * (m() + iK2)) % l() != 0) {
                int iK3 = k();
                int iM2 = (iK3 * (m() + iK3)) % l();
            }
            return C0155.this.j(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$f */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class f extends Lambda implements Function1<JsonElement, CharSequence> {
        public static final f a;

        static {
            int iE = e();
            int iD = (iE * (d() + iE)) % b();
            a = new f();
            int iE2 = e();
            int iD2 = (iE2 * (d() + iE2)) % b();
        }

        public f() {
            super(1);
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 0;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 6;
        }

        public final CharSequence a(JsonElement it) {
            Intrinsics.checkNotNullParameter(it, "it");
            int iE = ((e() + d()) * e()) % b();
            int iE2 = e();
            int iD = (iE2 * (d() + iE2)) % b();
            c();
            String asString = it.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "it.asString");
            int iE3 = ((e() + d()) * e()) % b();
            c();
            return asString;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(JsonElement jsonElement) {
            CharSequence charSequenceA = a(jsonElement);
            if (((e() + d()) * e()) % b() != c()) {
                int iE = e();
                int iD = (iE * (d() + iE)) % b();
            }
            return charSequenceA;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$g */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {591}, m = "whiteBoxReadItem", n = {"this"}, s = {"L$0"})
    public static final class g extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            this.k = obj;
            int iK2 = k();
            int iL2 = (iK2 * (l() + iK2)) % m();
            int iK3 = ((k() + l()) * k()) % m();
            n();
            this.m |= IntCompanionObject.MIN_VALUE;
            return C0155.this.N(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$h */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {107}, m = "generateRegistration", n = {"this"}, s = {"L$0"})
    public static final class h extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public static int k() {
            return 57;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                    int iK = ((k() + l()) * k()) % m();
                    n();
                } catch (Exception unused) {
                    this.k = obj;
                    int iK2 = ((k() + l()) * k()) % m();
                    n();
                    this.m |= IntCompanionObject.MIN_VALUE;
                    return C0155.this.d(null, null, this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$i */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class i extends Lambda implements Function1<rrdmyaixwdidvtq.c, MalwareLog> {
        public static final i a;

        static {
            i iVar = new i();
            if (((e() + c()) * e()) % d() != b()) {
                int iE = e();
                int iC = (iE * (c() + iE)) % d();
            }
            a = iVar;
        }

        public i() {
            super(1);
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 1;
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 41;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final MalwareLog a(rrdmyaixwdidvtq.c result) throws InMobileException, InMobileFailedException {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!(result instanceof gq0.j)) {
                throw new InMobileFailedException("SIGFILE_CORRUPT", "Malware signature file is corrupt");
            }
            int iE = e();
            int iC = (iE * (c() + iE)) % d();
            int iE2 = e();
            int iE3 = ((e() + c()) * e()) % d();
            b();
            int iC2 = (iE2 * (c() + iE2)) % d();
            throw ((gq0.j) result).a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ MalwareLog invoke(rrdmyaixwdidvtq.c cVar) {
            int iE = e();
            int iC = (iE * (c() + iE)) % d();
            if (((e() + c()) * e()) % d() != b()) {
                int iE2 = e();
                int iC2 = (iE2 * (c() + iE2)) % d();
            }
            return a(cVar);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$j */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/inmobile/sse/core/api/ApiCore$Companion;", "", "<init>", "()V", "", "SENTINEL_READ", "[B", "Lkotlin/text/Regex;", "VERSION_REGEX", "Lkotlin/text/Regex;", "", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "Ljava/util/Map;", "getDisclosureMap$sse_stNormalRelease", "()Ljava/util/Map;", "setDisclosureMap$sse_stNormalRelease", "(Ljava/util/Map;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class j {
        public static int a = 71;
        public static int b = 1;
        public static int c = 2;

        private j() {
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 94;
        }

        public final Map<MMEConstants.DISCLOSURES, Boolean> a() {
            int i = a;
            if ((i * (b + i)) % b() != 0) {
                a = 20;
                b = 22;
            }
            int i2 = a;
            if ((i2 * (b + i2)) % c != 0) {
                a = c();
                b = c();
            }
            return C0155.n();
        }

        public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$k */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {129, 131, 132}, m = "upgrade", n = {"this", "accountGuid", "serverKeysMessage", "applicationId", "advertisingId", "deviceToken", "this", "deviceToken"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1"})
    public static final class k extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public /* synthetic */ Object p;
        public int r;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            int i = this.r | IntCompanionObject.MIN_VALUE;
            int iM = m();
            int iK = (iM * (k() + iM)) % l();
            this.r = i;
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % l();
            return C0155.this.P(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$l */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0, 0, 0, 0, 0, 0, 1}, l = {194, 196}, m = "generateLogPayload", n = {"this", "customLog", "transactionId", "logConfig", "selectedLogsDisabled", "snapshots", "includeAndroidMessageDigest", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0"})
    public static final class l extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public boolean p;
        public /* synthetic */ Object q;
        public int s;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 72;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= IntCompanionObject.MIN_VALUE;
            C0155 c0155 = C0155.this;
            int iL = ((l() + m()) * l()) % k();
            n();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            int iL3 = l();
            int iM2 = (iL3 * (m() + iL3)) % k();
            return c0155.D(null, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$m */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0}, l = {572}, m = "whiteBoxUpdateItem", n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class m extends ContinuationImpl {
        public Object j;
        public Object k;
        public /* synthetic */ Object l;
        public int n;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public static int k() {
            return 77;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= IntCompanionObject.MIN_VALUE;
            C0155 c0155 = C0155.this;
            int iK = ((k() + l()) * k()) % m();
            n();
            int iK2 = k();
            int iK3 = ((k() + l()) * k()) % m();
            n();
            int iL = (iK2 * (l() + iK2)) % m();
            return c0155.O(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$n */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/inmobile/RootLog;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$getRootDetectionState$2", f = "ApiCore.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
    public static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super RootLog>, Object> {
        public int j;
        public final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z, Continuation<? super n> continuation) {
            super(2, continuation);
            this.k = z;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 23;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super RootLog> continuation) {
            n nVar = (n) create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            if (((n() + l()) * n()) % m() != k()) {
                int iN = n();
                int iN2 = ((n() + l()) * n()) % m();
                k();
                int iL = (iN * (l() + iN)) % m();
            }
            return nVar.invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            n nVar = new n(this.k, continuation);
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            return nVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super RootLog> continuation) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            try {
                throw null;
            } catch (Exception unused) {
                int i = 0;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused2) {
                        return a(p0Var, continuation);
                    }
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iN = ((n() + l()) * n()) % m();
                k();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            u0 u0Var = u0.a;
            boolean z = this.k;
            int iN2 = ((n() + l()) * n()) % m();
            k();
            this.j = 1;
            Object objI = u0Var.i(z, this);
            if (objI != coroutine_suspended) {
                return objI;
            }
            int iN3 = n();
            int iL = (iN3 * (l() + iN3)) % m();
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$o */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {701}, m = "generateCustomerResponsePayload", n = {"this"}, s = {"L$0"})
    public static final class o extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 13;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            this.k = obj;
            this.m |= IntCompanionObject.MIN_VALUE;
            C0155 c0155 = C0155.this;
            int iL2 = ((l() + k()) * l()) % n();
            m();
            int iL3 = ((l() + k()) * l()) % n();
            m();
            return c0155.H(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$p */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {676}, m = "generateUpdateDeviceTokenPayload", n = {"this"}, s = {"L$0"})
    public static final class p extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public p(Continuation<? super p> continuation) {
            super(continuation);
        }

        public static int k() {
            return 45;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            int iK = ((k() + l()) * k()) % m();
            n();
            this.m |= IntCompanionObject.MIN_VALUE;
            C0155 c0155 = C0155.this;
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return c0155.g(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$q */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {617}, m = "whiteBoxDestroyItem", n = {"this"}, s = {"L$0"})
    public static final class q extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public q(Continuation<? super q> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 92;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= IntCompanionObject.MIN_VALUE;
            int iM = m();
            int iK = (iM * (k() + iM)) % l();
            C0155 c0155 = C0155.this;
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % l();
            return c0155.Q(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$r */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {682}, m = "generatePendingMessagesRequest", n = {"this"}, s = {"L$0"})
    public static final class r extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public r(Continuation<? super r> continuation) {
            super(continuation);
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 39;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            int iL = ((l() + m()) * l()) % k();
            n();
            this.m |= IntCompanionObject.MIN_VALUE;
            return C0155.this.l(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$s */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {}, l = {HttpStatusCodesKt.HTTP_TEMP_REDIRECT}, m = "getMalwareDetectionState", n = {}, s = {})
    public static final class s extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 79;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            this.j = obj;
            this.l |= IntCompanionObject.MIN_VALUE;
            C0155 c0155 = C0155.this;
            int iN3 = ((n() + l()) * n()) % m();
            k();
            return c0155.b(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξξψψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/ApiCore$generateLogPayload$disabledLogsFromServerInstructionSet$1$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0156 extends TypeToken<List<String>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξψψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/core/api/ApiCore$handleMlResponse$modelVersions$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "Lcom/inmobile/sse/models/ModelVersion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0157 extends TypeToken<Map<Integer, ModelVersion>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξξξψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/core/api/ApiCore$getListVersion$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "Lcom/inmobile/sse/models/ModelVersion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0158 extends TypeToken<Map<Integer, ModelVersion>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/ApiCore$handlePayload$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/HashMap;", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0159 extends TypeToken<HashMap<String, String>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξψψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)[B"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$generateListRequestPayload$2", f = "ApiCore.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0160 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ List<String> k;
        public final /* synthetic */ C0155 l;
        public final /* synthetic */ String m;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξψψξ$ψξψξψψξ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/ApiCore$generateListRequestPayload$2$1$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0161 extends TypeToken<List<String>> {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0160(List<String> list, C0155 c0155, String str, Continuation<? super C0160> continuation) {
            super(2, continuation);
            this.k = list;
            this.l = c0155;
            this.m = str;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 99;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        public final Object a(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            Continuation<Unit> continuationCreate = create(p0Var, continuation);
            int iL = l();
            int iM = (iL * (m() + iL)) % k();
            Object objInvokeSuspend = ((C0160) continuationCreate).invokeSuspend(Unit.INSTANCE);
            if (((l() + m()) * l()) % k() != n()) {
                int iL2 = l();
                int iM2 = (iL2 * (m() + iL2)) % k();
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0160 c0160 = new C0160(this.k, this.l, this.m, continuation);
            int iL = ((l() + m()) * l()) % k();
            n();
            return c0160;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super byte[]> continuation) {
            kotlinx.coroutines.p0 p0Var2 = p0Var;
            Continuation<? super byte[]> continuation2 = continuation;
            if (((l() + m()) * l()) % k() != n()) {
                int iL = ((l() + m()) * l()) % k();
                n();
                int iL2 = ((l() + m()) * l()) % k();
                n();
            }
            return a(p0Var2, continuation2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> mutableList = CollectionsKt.toMutableList((Collection) this.k);
                String strH = gq0.h0.h(C0155.A(this.l), gq0.d0.f1041C041C041C, "disabledLogs", null, 4, null);
                if (strH != null) {
                    C0155 c0155 = this.l;
                    Type typeToken = new C0161().getType();
                    p1 p1VarF = C0155.f(c0155);
                    Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
                    int iL = ((l() + m()) * l()) % k();
                    n();
                    List list = (List) p1VarF.f(strH, typeToken);
                    if (list.contains("root_check_logs")) {
                        int iL2 = l();
                        int iM = (iL2 * (m() + iL2)) % k();
                        mutableList.remove("ROOT_SIG");
                    }
                    if (list.contains("malware_info_logs")) {
                        mutableList.remove("MW_SIG");
                    }
                }
                C0140 c0140W = C0155.w(this.l);
                String str = this.m;
                this.j = 1;
                obj = c0140W.f(mutableList, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int iL3 = ((l() + m()) * l()) % k();
            n();
            byte[] bytes = C0155.f(this.l).e((Payload) obj).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }
    }

    static {
        int i2 = k;
        if ((i2 * (m + i2)) % n != 0) {
            k = 88;
            l = J();
        }
        j = new byte[0];
    }

    public C0155(C0140 opaqueObjectCore, p1 serializer, gq0.h0 storage, rrdmyaixwdidvtq.j dataManager, C0145 entitlementsService, j0 stateManager) {
        Intrinsics.checkNotNullParameter(opaqueObjectCore, "opaqueObjectCore");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(entitlementsService, "entitlementsService");
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.a = opaqueObjectCore;
        this.b = serializer;
        this.c = storage;
        this.d = dataManager;
        this.e = entitlementsService;
        this.f = stateManager;
    }

    public static final /* synthetic */ gq0.h0 A(C0155 c0155) {
        gq0.h0 h0Var = c0155.c;
        int iJ = (J() + m) * J();
        int i2 = n;
        int i3 = iJ % i2;
        int i4 = l;
        if (i3 != i4) {
            int i5 = k;
            if (((m + i5) * i5) % i2 != i4) {
                k = J();
                l = 12;
            }
            k = 45;
            l = 28;
            if ((45 * (m + 45)) % n != 0) {
                k = J();
                l = 31;
            }
        }
        return h0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final gq0.o0 B() throws InMobileFailedException {
        rrdmyaixwdidvtq.q.a aVar = rrdmyaixwdidvtq.q.f50040E040E040E;
        rrdmyaixwdidvtq.q qVar = rrdmyaixwdidvtq.q.f46040E040E040E040E040E;
        if (!aVar.b(qVar)) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("Biometrics features are only available in the \"" + qVar + "\" library versions, you are running \"" + aVar.a() + "\".", (String) null, 2, (DefaultConstructorMarker) null);
            int i2 = k;
            if ((i2 * (m + i2)) % n == 0) {
                throw inMobileFailedException;
            }
            k = 16;
            l = J();
            throw inMobileFailedException;
        }
        Set setH = n0.h();
        int i3 = k;
        int i4 = m;
        int i5 = i3 * (i3 + i4);
        int i6 = n;
        if (i5 % i6 != 0) {
            k = 7;
            l = 14;
        }
        int i7 = k;
        if (((i4 + i7) * i7) % i6 != l) {
            k = 5;
            l = 28;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setH) {
            if (obj instanceof gq0.o0) {
                arrayList.add(obj);
            }
        }
        gq0.q0 q0Var = (gq0.q0) CollectionsKt.firstOrNull((List) arrayList);
        if (q0Var != null) {
            return (gq0.o0) q0Var;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static /* synthetic */ boolean C(C0155 c0155, gq0.k0 k0Var, boolean z, int i2, Object obj) {
        int i3 = i2 & 2;
        int i4 = k + m;
        int iJ = J();
        int i5 = m;
        int i6 = iJ * (iJ + i5);
        int i7 = n;
        if (i6 % i7 != 0) {
            k = 58;
            l = 79;
        }
        int i8 = k;
        if ((i4 * i8) % i7 != l) {
            if ((i8 * (i5 + i8)) % i7 != 0) {
                k = 87;
                l = 87;
            }
            k = J();
            l = J();
        }
        if (i3 != 0) {
            z = true;
        }
        return c0155.k(k0Var, z);
    }

    public static int I() {
        return 0;
    }

    public static int J() {
        return 37;
    }

    public static int K() {
        return 1;
    }

    public static int L() {
        return 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final void e() throws InMobileFailedException {
        if (C(this, gq0.k0.f7042B042B, false, 2, null)) {
            return;
        }
        int i2 = 0;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                k = J();
                if (C(this, gq0.k0.f8042B042B, false, 2, null)) {
                    return;
                }
                InMobileFailedException inMobileFailedException = new InMobileFailedException("SDK_LICENSE: INMOBILE_NOT_PROVISIONED", "InMobile or InAuthenticate entitlement missing");
                if (((k + K()) * k) % n != l) {
                    k = J();
                    l = 36;
                }
                throw inMobileFailedException;
            }
        }
    }

    public static final /* synthetic */ p1 f(C0155 c0155) {
        int i2 = k;
        int i3 = m;
        int i4 = (i2 + i3) * i2;
        int i5 = n;
        if (((i2 + i3) * i2) % i5 != l) {
            if ((i2 * (i3 + i2)) % i5 != 0) {
                k = 51;
                l = J();
            }
            k = 39;
            l = 41;
        }
        if (i4 % n != l) {
            k = 55;
            l = 67;
        }
        return c0155.b;
    }

    public static final /* synthetic */ Map n() {
        Map<MMEConstants.DISCLOSURES, Boolean> map = i;
        int i2 = k;
        int i3 = m;
        int i4 = i2 + i3;
        int i5 = n;
        if (((i2 + i3) * i2) % i5 != l) {
            k = 67;
            l = 35;
        }
        int i6 = (i4 * i2) % i5;
        int i7 = l;
        if (i6 != i7) {
            int i8 = k;
            if (((i3 + i8) * i8) % i5 != i7) {
                k = 22;
                l = 55;
            }
            k = J();
            l = 66;
        }
        return map;
    }

    private final Map<String, String> p(Response.Obj obj) {
        String strReplace$default;
        String strS;
        Map additions;
        Map additions2;
        List<MalwareCategory> additions3;
        Map deletions;
        Map deletions2;
        List<MalwareCategory> deletions3;
        ArrayList arrayList;
        p1 p1Var = this.b;
        String string = obj.getData().toString();
        Intrinsics.checkNotNullExpressionValue(string, "obj.data.toString()");
        DeltaResponse deltaResponse = (DeltaResponse) p1Var.f(string, DeltaResponse.class);
        String type = deltaResponse.getType();
        if (type == null || (strReplace$default = StringsKt.replace$default(type, "malwareV2", "malware", false, 4, (Object) null)) == null) {
            strReplace$default = "malware";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(strReplace$default, deltaResponse.getCurrentVersion()));
        if (Intrinsics.areEqual(deltaResponse.getPreviousVersion(), deltaResponse.getCurrentVersion()) || (strS = this.c.s("mwSigList")) == null) {
            return mapMutableMapOf;
        }
        MalwareSigFile malwareSigFile = (MalwareSigFile) this.b.f(strS, MalwareSigFile.class);
        DeltaResponse.DeltaApplications applications = deltaResponse.getGroupDeltas().getApplications();
        if (applications != null && (deletions3 = applications.getDeletions()) != null) {
            for (MalwareCategory malwareCategory : deletions3) {
                List list = (List) malwareSigFile.getMalwareMap().get(malwareCategory.getName());
                if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (!Intrinsics.areEqual(malwareCategory, (MalwareCategory) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    malwareSigFile.getMalwareMap().remove(malwareCategory.getName());
                } else {
                    malwareSigFile.getMalwareMap().put(malwareCategory.getName(), CollectionsKt.toMutableList((Collection) arrayList));
                    int i2 = k;
                    if (((m + i2) * i2) % n != l) {
                        k = J();
                        l = J();
                    }
                }
            }
        }
        DeltaResponse.DeltaApps apps = deltaResponse.getGroupDeltas().getApps();
        if (apps != null && (deletions2 = apps.getDeletions()) != null) {
            for (Map.Entry entry : deletions2.entrySet()) {
                List list2 = (List) malwareSigFile.getMalwareMap().get(entry.getKey());
                if (list2 != null) {
                    if (list2.isEmpty()) {
                        malwareSigFile.getMalwareMap().remove(entry.getKey());
                    } else {
                        malwareSigFile.getMalwareMap().put(entry.getKey(), CollectionsKt.toMutableList((Collection) list2));
                    }
                }
            }
        }
        DeltaResponse.DeltaApps dexApps = deltaResponse.getGroupDeltas().getDexApps();
        if (dexApps != null && (deletions = dexApps.getDeletions()) != null) {
            for (Map.Entry entry2 : deletions.entrySet()) {
                List list3 = (List) malwareSigFile.getMalwareMap().get(entry2.getKey());
                if (list3 != null) {
                    if (list3.isEmpty()) {
                        int i3 = k;
                        if ((i3 * (m + i3)) % n != 0) {
                            k = J();
                            l = 43;
                        }
                        malwareSigFile.getMalwareMap().remove(entry2.getKey());
                        int i4 = k;
                        if (((m + i4) * i4) % L() != l) {
                            k = J();
                            l = 30;
                        }
                    } else {
                        int i5 = k;
                        if ((i5 * (m + i5)) % n != 0) {
                            k = 10;
                            l = 98;
                        }
                        malwareSigFile.getMalwareMap().put(entry2.getKey(), CollectionsKt.toMutableList((Collection) list3));
                    }
                }
            }
        }
        DeltaResponse.DeltaApplications applications2 = deltaResponse.getGroupDeltas().getApplications();
        if (applications2 != null && (additions3 = applications2.getAdditions()) != null) {
            for (MalwareCategory malwareCategory2 : additions3) {
                if (malwareSigFile.getMalwareMap().containsKey(malwareCategory2.getName())) {
                    List list4 = (List) malwareSigFile.getMalwareMap().get(malwareCategory2.getName());
                    if (list4 != null && !list4.contains(malwareCategory2)) {
                        int i6 = k;
                        if (((m + i6) * i6) % n != l) {
                            k = J();
                            l = J();
                        }
                        List list5 = (List) malwareSigFile.getMalwareMap().get(malwareCategory2.getName());
                        if (list5 != null) {
                            list5.add(malwareCategory2);
                        }
                    }
                } else {
                    malwareSigFile.getMalwareMap().put(malwareCategory2.getName(), CollectionsKt.mutableListOf(malwareCategory2));
                }
            }
        }
        DeltaResponse.DeltaApps apps2 = deltaResponse.getGroupDeltas().getApps();
        if (apps2 != null && (additions2 = apps2.getAdditions()) != null) {
            for (Map.Entry entry3 : additions2.entrySet()) {
                MalwareCategory malwareCategory3 = new MalwareCategory((String) entry3.getKey(), "", "", CollectionsKt.toMutableList((Collection) entry3.getValue()), new ArrayList(), false, 32, (DefaultConstructorMarker) null);
                if (malwareSigFile.getMalwareMap().containsKey(entry3.getKey())) {
                    List list6 = (List) malwareSigFile.getMalwareMap().get(entry3.getKey());
                    if (list6 != null) {
                        List list7 = list6;
                        if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                            Iterator it = list7.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    List sigList$sse_stNormalRelease = ((MalwareCategory) it.next()).getSigList$sse_stNormalRelease();
                                    if (!(sigList$sse_stNormalRelease instanceof Collection) || !sigList$sse_stNormalRelease.isEmpty()) {
                                        Iterator it2 = sigList$sse_stNormalRelease.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                int i7 = k;
                                                if ((i7 * (m + i7)) % n != 0) {
                                                    k = 30;
                                                    l = 37;
                                                }
                                                if (((List) entry3.getValue()).contains((String) it2.next())) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        List list8 = (List) malwareSigFile.getMalwareMap().get(entry3.getKey());
                        if (list8 != null) {
                            list8.add(malwareCategory3);
                        }
                    }
                } else {
                    malwareSigFile.getMalwareMap().put(entry3.getKey(), CollectionsKt.mutableListOf(malwareCategory3));
                }
            }
        }
        DeltaResponse.DeltaApps dexApps2 = deltaResponse.getGroupDeltas().getDexApps();
        if (dexApps2 != null && (additions = dexApps2.getAdditions()) != null) {
            for (Map.Entry entry4 : additions.entrySet()) {
                MalwareCategory malwareCategory4 = new MalwareCategory((String) entry4.getKey(), "", "", new ArrayList(), CollectionsKt.toMutableList((Collection) entry4.getValue()), false, 32, (DefaultConstructorMarker) null);
                if (malwareSigFile.getMalwareMap().containsKey(entry4.getKey())) {
                    List list9 = (List) malwareSigFile.getMalwareMap().get(entry4.getKey());
                    if (list9 != null) {
                        List list10 = list9;
                        if (!(list10 instanceof Collection) || !list10.isEmpty()) {
                            Iterator it3 = list10.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    List dexSigList$sse_stNormalRelease = ((MalwareCategory) it3.next()).getDexSigList$sse_stNormalRelease();
                                    if (!(dexSigList$sse_stNormalRelease instanceof Collection) || !dexSigList$sse_stNormalRelease.isEmpty()) {
                                        int i8 = k;
                                        if ((i8 * (m + i8)) % n != 0) {
                                            k = 55;
                                            l = 45;
                                        }
                                        Iterator it4 = dexSigList$sse_stNormalRelease.iterator();
                                        while (true) {
                                            if (((k + K()) * k) % n != I()) {
                                                k = 38;
                                                l = 38;
                                            }
                                            if (it4.hasNext()) {
                                                Object next = it4.next();
                                                int i9 = k;
                                                if (((m + i9) * i9) % n != l) {
                                                    k = 15;
                                                    l = 98;
                                                }
                                                boolean zContains = ((List) entry4.getValue()).contains((String) next);
                                                int i10 = k;
                                                if ((i10 * (m + i10)) % n != 0) {
                                                    k = 16;
                                                    l = J();
                                                }
                                                if (zContains) {
                                                    int i11 = k;
                                                    if ((i11 * (m + i11)) % n != 0) {
                                                        k = J();
                                                        l = J();
                                                    }
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        int i12 = k;
                        if (((m + i12) * i12) % n != l) {
                            k = 0;
                            l = J();
                        }
                        List list11 = (List) malwareSigFile.getMalwareMap().get(entry4.getKey());
                        if (list11 != null) {
                            list11.add(malwareCategory4);
                        }
                    }
                } else {
                    malwareSigFile.getMalwareMap().put(entry4.getKey(), CollectionsKt.mutableListOf(malwareCategory4));
                }
            }
        }
        malwareSigFile.setVersion(deltaResponse.getCurrentVersion());
        this.c.g("mwSigList", this.b.e(malwareSigFile));
        this.c.r("mwSigListVersion", malwareSigFile.getVersion());
        return mapMutableMapOf;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void r(SignatureData signatureData) {
        String strE;
        String strE2;
        gq0.h0 h0Var;
        String str;
        JsonElement jsonElement;
        JsonArray asJsonArray;
        List listMutableListOf;
        int i2;
        MalwareCategory malwareCategory;
        JsonArray asJsonArray2;
        MalwareCategory malwareCategory2;
        String type = signatureData.getType();
        JsonElement jsonElement2 = null;
        switch (type.hashCode()) {
            case -1624033999:
                if (!type.equals("malwareV2")) {
                    return;
                }
                try {
                    jsonElement2 = ((JsonElement) signatureData.getEntry().get(0)).getAsJsonObject().get("applications");
                    break;
                } catch (PackageManager.NameNotFoundException unused) {
                } catch (Exception e2) {
                    t0.c(e2);
                }
                if (jsonElement2 == null) {
                    int i3 = k;
                    if ((i3 * (m + i3)) % n != 0) {
                        k = 84;
                        l = J();
                        return;
                    }
                    return;
                }
                p1 p1Var = this.b;
                String string = jsonElement2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
                MalwareCategory[] malwareCategoryArr = (MalwareCategory[]) p1Var.f(string, MalwareCategory[].class);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i4 = k;
                if ((i4 * (K() + i4)) % n != 0) {
                    k = J();
                    l = 80;
                }
                for (MalwareCategory malwareCategory3 : malwareCategoryArr) {
                    if (linkedHashMap.containsKey(malwareCategory3.getName())) {
                        List list = (List) linkedHashMap.get(malwareCategory3.getName());
                        if (list != null) {
                            list.add(malwareCategory3);
                        }
                    } else {
                        String name = malwareCategory3.getName();
                        MalwareCategory[] malwareCategoryArr2 = new MalwareCategory[1];
                        int i5 = k;
                        if (((m + i5) * i5) % n != l) {
                            k = J();
                            l = J();
                        }
                        malwareCategoryArr2[0] = malwareCategory3;
                        linkedHashMap.put(name, CollectionsKt.mutableListOf(malwareCategoryArr2));
                    }
                }
                this.c.r("mwSigListVersion", signatureData.getVersion());
                this.c.r("remoteMwSigVersion", signatureData.getVersion());
                strE = this.b.e(new MalwareSigFile(signatureData.getVersion(), linkedHashMap));
                int i6 = k;
                if (((m + i6) * i6) % n != I()) {
                    k = J();
                    l = J();
                }
                break;
                break;
            case 3506402:
                if (type.equals("root")) {
                    strE2 = this.b.e(signatureData);
                    this.c.r("rootSigListVersion", signatureData.getVersion());
                    this.c.r("remoteRootSigVersion", signatureData.getVersion());
                    h0Var = this.c;
                    str = "rootSigList";
                    h0Var.g(str, strE2);
                    return;
                }
                return;
            case 834063317:
                if (!type.equals("malware")) {
                    return;
                }
                try {
                    jsonElement = ((JsonElement) signatureData.getEntry().get(0)).getAsJsonObject().get("apps");
                    if (jsonElement == null) {
                        jsonElement = ((JsonElement) signatureData.getEntry().get(1)).getAsJsonObject().get("apps");
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    jsonElement = null;
                } catch (Exception e3) {
                    t0.c(e3);
                    jsonElement = null;
                }
                try {
                    JsonElement jsonElement3 = ((JsonElement) signatureData.getEntry().get(1)).getAsJsonObject().get("dexApps");
                    if (jsonElement3 == null) {
                        jsonElement3 = ((JsonElement) signatureData.getEntry().get(0)).getAsJsonObject().get("dexApps");
                    }
                    jsonElement2 = jsonElement3;
                    break;
                } catch (PackageManager.NameNotFoundException unused3) {
                } catch (Exception e4) {
                    t0.c(e4);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (jsonElement != null && (asJsonArray2 = jsonElement.getAsJsonArray()) != null) {
                    Iterator it = asJsonArray2.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ((JsonElement) it.next()).getAsJsonObject().entrySet().iterator().next();
                        String appName = (String) entry.getKey();
                        String appSig = ((JsonElement) entry.getValue()).getAsString();
                        if (linkedHashMap2.containsKey(appName)) {
                            List list2 = (List) linkedHashMap2.get(appName);
                            if (list2 != null && (malwareCategory2 = (MalwareCategory) list2.get(0)) != null) {
                                List sigList$sse_stNormalRelease = malwareCategory2.getSigList$sse_stNormalRelease();
                                Intrinsics.checkNotNullExpressionValue(appSig, "appSig");
                                sigList$sse_stNormalRelease.add(appSig);
                                Intrinsics.checkNotNullExpressionValue(appName, "appName");
                                linkedHashMap2.put(appName, CollectionsKt.mutableListOf(malwareCategory2));
                                int i7 = k;
                                if ((i7 * (m + i7)) % n != 0) {
                                    k = 82;
                                    l = J();
                                }
                            }
                        } else {
                            Intrinsics.checkNotNullExpressionValue(appName, "appName");
                            Intrinsics.checkNotNullExpressionValue(appSig, "appSig");
                            MalwareCategory malwareCategory4 = new MalwareCategory(appName, "", "", CollectionsKt.mutableListOf(appSig), new ArrayList(), false, 32, (DefaultConstructorMarker) null);
                            int iJ = J();
                            if ((iJ * (m + iJ)) % n != 0) {
                                k = J();
                                l = 71;
                            }
                            linkedHashMap2.put(appName, CollectionsKt.mutableListOf(malwareCategory4));
                        }
                    }
                }
                if (jsonElement2 != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
                    Iterator it2 = asJsonArray.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((JsonElement) it2.next()).getAsJsonObject().entrySet().iterator().next();
                        String appName2 = (String) entry2.getKey();
                        String appSig2 = ((JsonElement) entry2.getValue()).getAsString();
                        if (linkedHashMap2.containsKey(appName2)) {
                            List list3 = (List) linkedHashMap2.get(appName2);
                            if (((k + K()) * k) % L() != l) {
                                k = 58;
                                l = 63;
                            }
                            if (list3 != null && (malwareCategory = (MalwareCategory) list3.get(0)) != null) {
                                List dexSigList$sse_stNormalRelease = malwareCategory.getDexSigList$sse_stNormalRelease();
                                Intrinsics.checkNotNullExpressionValue(appSig2, "appSig");
                                dexSigList$sse_stNormalRelease.add(appSig2);
                                Intrinsics.checkNotNullExpressionValue(appName2, "appName");
                                listMutableListOf = CollectionsKt.mutableListOf(malwareCategory);
                            }
                            i2 = k;
                            if (((m + i2) * i2) % n != l) {
                                k = 15;
                                l = J();
                            }
                        } else {
                            Intrinsics.checkNotNullExpressionValue(appName2, "appName");
                            ArrayList arrayList = new ArrayList();
                            Intrinsics.checkNotNullExpressionValue(appSig2, "appSig");
                            listMutableListOf = CollectionsKt.mutableListOf(new MalwareCategory(appName2, "", "", arrayList, CollectionsKt.mutableListOf(appSig2), false, 32, (DefaultConstructorMarker) null));
                        }
                        linkedHashMap2.put(appName2, listMutableListOf);
                        i2 = k;
                        if (((m + i2) * i2) % n != l) {
                            k = 15;
                            l = J();
                        }
                    }
                    int i8 = k;
                    if (((m + i8) * i8) % n != l) {
                        k = 86;
                        l = 40;
                    }
                }
                this.c.r("malwareV1", "malwareV1");
                this.c.r("mwSigListVersion", signatureData.getVersion());
                this.c.r("remoteMwSigVersion", signatureData.getVersion());
                strE = this.b.e(new MalwareSigFile(signatureData.getVersion(), linkedHashMap2));
                break;
            case 1961912477:
                if (type.equals("log_config")) {
                    strE2 = CollectionsKt.joinToString$default(signatureData.getEntry(), null, null, null, 0, null, f.a, 31, null);
                    this.c.r("logConfigListVersion", signatureData.getVersion());
                    this.c.r("remoteLogConfigVersion", signatureData.getVersion());
                    this.c.r("logConfigListVersion", signatureData.getVersion());
                    this.c.r("remoteLogConfigVersion", signatureData.getVersion());
                    h0Var = this.c;
                    str = "logConfigList";
                    h0Var.g(str, strE2);
                    return;
                }
                return;
            default:
                return;
        }
        this.c.g("mwSigList", strE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object u(C0155 c0155, Map map, String str, Continuation continuation, int i2, Object obj) throws InMobileFailedException {
        if ((i2 & 1) != 0) {
            map = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        Object objD = c0155.d(map, str, continuation);
        int iJ = J();
        if ((iJ * (m + iJ)) % n != 0) {
            k = J();
            l = J();
        }
        return objD;
    }

    public static final /* synthetic */ C0140 w(C0155 c0155) {
        int i2 = k;
        int i3 = m;
        if (((i2 + i3) * i2) % n != l) {
            k = 39;
            l = J();
        }
        if (((i2 + i3) * k) % n != l) {
            k = 25;
            l = J();
        }
        C0140 c0140 = c0155.a;
        int i4 = k;
        if ((i4 * (m + i4)) % n != 0) {
            k = J();
            l = J();
        }
        return c0140;
    }

    private final void x(List<MLModel> list) {
        Map linkedHashMap;
        ModelVersion modelVersion;
        int i2 = 0;
        while (true) {
            String str = "INMOBILE_ML_" + i2;
            if (gq0.h0.n(this.c, str, null, 2, null) == null) {
                break;
            }
            this.c.j(gq0.d0.f3041C041C, str);
            i2++;
        }
        if (list.isEmpty()) {
            return;
        }
        String strN = gq0.h0.n(this.c, "modelVersion", null, 2, null);
        if (strN != null) {
            Type type = new C0157().getType();
            p1 p1Var = this.b;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            linkedHashMap = (Map) p1Var.f(strN, type);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        s0.a.i();
        for (MLModel mLModel : list) {
            String str2 = "INMOBILE_ML_" + mLModel.getModel_id();
            if (mLModel.getEnabled()) {
                s0.a.i();
                if (linkedHashMap.get(Integer.valueOf(mLModel.getModel_id())) != null) {
                    Object obj = linkedHashMap.get(Integer.valueOf(mLModel.getModel_id()));
                    Intrinsics.checkNotNull(obj);
                    modelVersion = (ModelVersion) obj;
                } else {
                    ModelVersion modelVersion2 = new ModelVersion(mLModel.getModel_id(), (String) null, mLModel.getModel_version(), 2, (DefaultConstructorMarker) null);
                    int i3 = k;
                    if (((m + i3) * i3) % n != l) {
                        k = 34;
                        l = J();
                    }
                    modelVersion = modelVersion2;
                }
                if (mLModel.getModel_data() != null) {
                    gq0.h0 h0Var = this.c;
                    gq0.d0 d0Var = gq0.d0.f3041C041C;
                    int i4 = k;
                    if (((m + i4) * i4) % n != l) {
                        k = 12;
                        l = 84;
                    }
                    h0Var.u(d0Var, str2, this.b.e(mLModel));
                    modelVersion.setVersion(mLModel.getModel_version());
                }
                linkedHashMap.put(Integer.valueOf(mLModel.getModel_id()), modelVersion);
            } else {
                this.c.j(gq0.d0.f3041C041C, str2);
                linkedHashMap.remove(Integer.valueOf(mLModel.getModel_id()));
            }
        }
        gq0.h0 h0Var2 = this.c;
        int i5 = k;
        if (((m + i5) * i5) % n != l) {
            k = J();
            l = J();
        }
        h0Var2.r("modelVersion", this.b.e(linkedHashMap));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    private final void z() throws InMobileFailedException {
        int i2 = k;
        if ((i2 * (m + i2)) % n != 0) {
            k = 25;
            l = J();
        }
        if (this.f.h()) {
            return;
        }
        int i3 = k;
        if (((m + i3) * i3) % n != l) {
            k = 60;
            l = J();
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("SDK_NOT_INITIALIZED", "The device is not initialized");
        int i4 = k;
        if (((m + i4) * i4) % n == l) {
            throw inMobileFailedException;
        }
        k = J();
        l = 4;
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:108:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:112:0x0313  */
    /* JADX WARN: Code duplicated, block: B:46:0x014c  */
    /* JADX WARN: Code duplicated, block: B:59:0x019b  */
    public final Object D(List<? extends rrdmyaixwdidvtq.h> list, boolean z, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super byte[]> continuation) throws InMobileFailedException {
        l lVar;
        Collection collectionEmptyList;
        List listEmptyList;
        Collection collectionIntersect;
        List mutableList;
        List list2;
        Map<String, String> map3;
        String str2;
        C0155 c0155;
        boolean z2;
        List<? extends rrdmyaixwdidvtq.h> list3;
        MLScoringLog mLScoringLog;
        C0155 c0156;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.s;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                int i3 = k;
                if ((i3 * (m + i3)) % L() != 0) {
                    k = J();
                    l = J();
                }
                lVar.s = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objS = lVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = lVar.s;
        if (i4 != 0) {
            if (i4 == 1) {
                z2 = lVar.p;
                list3 = (List) lVar.o;
                list2 = (List) lVar.n;
                mutableList = (List) lVar.m;
                String str3 = (String) lVar.l;
                Map<String, String> map4 = (Map) lVar.k;
                c0155 = (C0155) lVar.j;
                ResultKt.throwOnFailure(objS);
                str2 = str3;
                map3 = map4;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0156 = (C0155) lVar.j;
                ResultKt.throwOnFailure(objS);
            }
            byte[] bytes = c0156.b.e((Payload) objS).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        ResultKt.throwOnFailure(objS);
        z();
        i();
        e();
        i = map2;
        gq0.h0 h0Var = this.c;
        int i5 = k;
        if ((i5 * (K() + i5)) % n != 0) {
            k = 17;
            l = J();
        }
        String strS = h0Var.s("logConfigList");
        if (strS != null) {
            int i6 = k;
            if ((i6 * (m + i6)) % n != 0) {
                k = J();
                l = 3;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) strS, new String[]{","}, false, 0, 6, (Object) null);
            if (listSplit$default != null) {
                List list4 = listSplit$default;
                int i7 = k;
                if ((i7 * (m + i7)) % n != 0) {
                    k = J();
                    l = 13;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                if (((J() + m) * J()) % n != l) {
                    k = 8;
                    l = 40;
                }
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                collectionEmptyList = new ArrayList();
                for (Object obj : arrayList) {
                    if (!StringsKt.isBlank((String) obj)) {
                        collectionEmptyList.add(obj);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        Collection collection = collectionEmptyList;
        String strH = gq0.h0.h(this.c, gq0.d0.f1041C041C041C, "disabledLogs", null, 4, null);
        if (strH != null) {
            Type typeToken = new C0156().getType();
            try {
                p1 p1Var = this.b;
                Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
                listEmptyList = (List) p1Var.f(strH, typeToken);
            } catch (PackageManager.NameNotFoundException unused) {
                listEmptyList = null;
            } catch (Exception e2) {
                t0.c(e2);
                listEmptyList = null;
            }
            int i8 = k;
            if (((m + i8) * i8) % n != I()) {
                k = J();
                l = J();
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (list.isEmpty()) {
            collectionIntersect = collection;
        } else {
            List<? extends rrdmyaixwdidvtq.h> list5 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((rrdmyaixwdidvtq.h) it2.next()).m1728043B043B043B043B043B());
            }
            collectionIntersect = CollectionsKt.intersect(arrayList2, collection);
        }
        mutableList = CollectionsKt.toMutableList(collectionIntersect);
        if (!C(this, gq0.k0.f7042B042B, false, 2, null)) {
            mutableList.retainAll(gq0.v.a.d());
        }
        if (mutableList.contains("root_check_logs") && mutableList.contains("root_deep_check_logs")) {
            mutableList.remove("root_check_logs");
        }
        List list6 = mutableList;
        if (((J() + m) * J()) % n != l) {
            k = 9;
            l = 25;
        }
        list2 = CollectionsKt.toList(CollectionsKt.intersect(list6, listEmptyList));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : mutableList) {
            if (!listEmptyList.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            rrdmyaixwdidvtq.h hVarA = rrdmyaixwdidvtq.h.f31043E043E.a((String) it3.next());
            if (hVarA != null) {
                int i9 = k;
                if (((m + i9) * i9) % n != l) {
                    k = 79;
                    l = J();
                }
                arrayList4.add(hVarA);
            }
        }
        int iJ = J();
        if ((iJ * (K() + iJ)) % n != 0) {
            k = J();
            l = 58;
        }
        if (mLEventType != null) {
            lVar.j = this;
            map3 = map;
            lVar.k = map3;
            str2 = str;
            lVar.l = str2;
            lVar.m = mutableList;
            lVar.n = list2;
            lVar.o = arrayList4;
            lVar.p = z;
            lVar.s = 1;
            Object objT = t(mLEventType, lVar);
            if (objT != coroutine_suspended) {
                list3 = arrayList4;
                objS = objT;
                c0155 = this;
                z2 = z;
            }
        } else {
            map3 = map;
            str2 = str;
            c0155 = this;
            z2 = z;
            list3 = arrayList4;
            mLScoringLog = null;
            C0140 c0140 = c0155.a;
            boolean z3 = !z2 || mutableList.contains("android_message_digest");
            DisabledLogs disabledLogs = new DisabledLogs(list2);
            lVar.j = c0155;
            lVar.k = null;
            lVar.l = null;
            lVar.m = null;
            lVar.n = null;
            lVar.o = null;
            lVar.s = 2;
            objS = c0140.s(list3, z3, map3, str2, disabledLogs, mLScoringLog, lVar);
            if (objS != coroutine_suspended) {
                c0156 = c0155;
                byte[] bytes2 = c0156.b.e((Payload) objS).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                return bytes2;
            }
        }
        return coroutine_suspended;
        mLScoringLog = (MLScoringLog) objS;
        C0140 c0141 = c0155.a;
        if (z2) {
        }
        DisabledLogs disabledLogs2 = new DisabledLogs(list2);
        lVar.j = c0155;
        lVar.k = null;
        lVar.l = null;
        lVar.m = null;
        lVar.n = null;
        lVar.o = null;
        lVar.s = 2;
        objS = c0141.s(list3, z3, map3, str2, disabledLogs2, mLScoringLog, lVar);
        if (objS != coroutine_suspended) {
            c0156 = c0155;
            byte[] bytes3 = c0156.b.e((Payload) objS).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
            return bytes3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final boolean E() throws InMobileFailedException {
        z();
        int iJ = (J() + m) * J();
        int i2 = n;
        int i3 = iJ % i2;
        int i4 = l;
        if (i3 != i4) {
            int i5 = k;
            int i6 = m;
            if (((i5 + i6) * i5) % i2 != i4) {
                k = 9;
                l = 16;
            }
            k = 59;
            l = 58;
            if ((59 * (i6 + 59)) % i2 != 0) {
                k = 3;
                l = 76;
            }
        }
        return B().a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final Object G(boolean z, Continuation<? super RootLog> continuation) throws InMobileFailedException {
        z();
        i();
        e();
        int i2 = k;
        if (((m + i2) * i2) % n != l) {
            k = 97;
            int iJ = J();
            l = iJ;
            int i3 = k;
            int i4 = m;
            int i5 = (i3 + i4) * i3;
            if (((i4 + i3) * i3) % n != iJ) {
                k = 49;
                l = J();
            }
            if (i5 % n != 0) {
                k = J();
                l = J();
            }
        }
        return kotlinx.coroutines.i.g(g1.b(), new n(z, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object H(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
        o oVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.m;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                oVar.m = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        o oVar2 = oVar;
        Object objN = oVar2.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar2.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objN);
            if (inAuthenticateMessage == null) {
                throw new InvalidParameterException("MISSING_PARAMETER : MESSAGES", "InAuthenticateMessage is null or empty");
            }
            z();
            C0140 c0140 = this.a;
            String confirmationID = inAuthenticateMessage.getConfirmationID();
            int i4 = k;
            if ((i4 * (m + i4)) % n != 0) {
                k = 3;
                l = J();
            }
            oVar2.j = this;
            oVar2.m = 1;
            objN = c0140.n(confirmationID, str, str2, str3, oVar2);
            if (objN == coroutine_suspended) {
                int i5 = k;
                if ((i5 * (m + i5)) % n != 0) {
                    k = J();
                    l = 55;
                }
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0155) oVar2.j;
            ResultKt.throwOnFailure(objN);
        }
        byte[] bytes = this.b.e((Payload) objN).getBytes(Charsets.UTF_8);
        int i6 = k;
        if (((m + i6) * i6) % n != l) {
            k = J();
            l = 39;
        }
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.n;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.n = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objE = bVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            int i4 = k;
            if (((m + i4) * i4) % n != l) {
                k = J();
                l = 77;
            }
            if (str == null || StringsKt.isBlank(str)) {
                int i5 = k;
                if ((i5 * (m + i5)) % n != 0) {
                    k = 43;
                    l = J();
                }
                throw new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
            }
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : DATA", "Data parameter is null or empty");
            }
            z();
            e();
            C0115 c0115 = C0115.a;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            bVar.j = this;
            bVar.k = bArr;
            bVar.n = 1;
            objE = c0115.e(str, "unread", whiteboxPolicyArr2, bVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) bVar.k;
            this = (C0155) bVar.j;
            ResultKt.throwOnFailure(objE);
        }
        this.c.l(gq0.d0.f2041C041C041C, (String) objE, bArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.m;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                gVar.m = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objE = gVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
            }
            z();
            e();
            C0115 c0115 = C0115.a;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            gVar.j = this;
            gVar.m = 1;
            objE = c0115.e(str, "allowed", whiteboxPolicyArr2, gVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0155) gVar.j;
            ResultKt.throwOnFailure(objE);
        }
        String str2 = (String) objE;
        gq0.h0 h0Var = this.c;
        gq0.d0 d0Var = gq0.d0.f2041C041C041C;
        if (!h0Var.v(d0Var, str2)) {
            throw new InMobileFailedException("FILE_DOES_NOT_EXIST", "The file does not exist in white box");
        }
        gq0.h0 h0Var2 = this.c;
        byte[] bArr = j;
        byte[] bArrF = h0Var2.f(d0Var, str2, bArr);
        if (bArrF != bArr && bArrF != null) {
            return bArrF;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("INTERNAL_ERROR", "Failed to read value from the white box");
        int iK = k + K();
        int i4 = k;
        if ((iK * i4) % n == l) {
            throw inMobileFailedException;
        }
        if ((i4 * (K() + i4)) % L() != 0) {
            k = 96;
            l = J();
        }
        k = 10;
        int iJ = J();
        l = iJ;
        int i5 = k;
        if (((m + i5) * i5) % n == iJ) {
            throw inMobileFailedException;
        }
        k = J();
        l = J();
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i2 = mVar.n;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                mVar.n = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object objE = mVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            if (str == null || StringsKt.isBlank(str)) {
                InvalidParameterException invalidParameterException = new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
                int i4 = k;
                if ((i4 * (m + i4)) % n == 0) {
                    throw invalidParameterException;
                }
                k = 89;
                l = J();
                throw invalidParameterException;
            }
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : DATA", "Data parameter is null or empty");
            }
            int i5 = k;
            if (((m + i5) * i5) % n != l) {
                k = 11;
                l = 31;
            }
            z();
            e();
            C0115 c0115 = C0115.a;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            mVar.j = this;
            mVar.k = bArr;
            mVar.n = 1;
            objE = c0115.e(str, "allowed", whiteboxPolicyArr2, mVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) mVar.k;
            this = (C0155) mVar.j;
            ResultKt.throwOnFailure(objE);
        }
        String str2 = (String) objE;
        gq0.h0 h0Var = this.c;
        gq0.d0 d0Var = gq0.d0.f2041C041C041C;
        int i6 = k;
        if (((m + i6) * i6) % n != l) {
            k = 17;
            l = 88;
        }
        if (!h0Var.v(d0Var, str2)) {
            throw new InMobileFailedException("FILE_DOES_NOT_EXIST", "The file does not exist in white box");
        }
        this.c.l(d0Var, str2, bArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P(String str, byte[] bArr, String str2, String str3, String str4, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
        k kVar;
        k kVar2;
        String str5;
        Object objU;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.r;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                kVar.r = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object obj = kVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : ACCOUNT_GUID", "AccountGUID is null or empty during initialize");
            }
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : SERVER_KEYS_MESSAGE", "ServerKeysMessage is null or empty during initialize");
            }
            j0 j0Var = this.f;
            kVar.j = this;
            kVar.k = str;
            kVar.l = bArr;
            kVar.m = str2;
            kVar.n = str3;
            kVar.o = str4;
            kVar.r = 1;
            if (j0Var.g(kVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str4 = (String) kVar.o;
            str3 = (String) kVar.n;
            str2 = (String) kVar.m;
            bArr = (byte[]) kVar.l;
            str = (String) kVar.k;
            this = (C0155) kVar.j;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = k;
                int i5 = m;
                int i6 = (i4 + i5) * i4;
                int i7 = n;
                if (((i5 + i4) * i4) % i7 != l) {
                    k = 22;
                    l = 72;
                }
                if (i6 % i7 != 0) {
                    k = 22;
                    l = J();
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            String str6 = (String) kVar.k;
            C0155 c0155 = (C0155) kVar.j;
            ResultKt.throwOnFailure(obj);
            str5 = str6;
            this = c0155;
            kVar2 = kVar;
        }
        kVar2.j = null;
        kVar2.k = null;
        kVar2.r = 3;
        objU = u(this, null, str5, kVar2, 1, null);
        if (objU != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objU;
        String str7 = str4;
        kVar.j = this;
        kVar.k = str7;
        kVar.l = null;
        kVar.m = null;
        kVar.n = null;
        kVar.o = null;
        kVar.r = 2;
        k kVar3 = kVar;
        Object objC = this.c(str, bArr, str2, str3, kVar3);
        kVar2 = kVar3;
        int i8 = k;
        if ((i8 * (m + i8)) % n != 0) {
            k = J();
            l = J();
        }
        if (objC != coroutine_suspended) {
            str5 = str7;
            kVar2.j = null;
            kVar2.k = null;
            kVar2.r = 3;
            objU = u(this, null, str5, kVar2, 1, null);
            if (objU != coroutine_suspended) {
                return objU;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        q qVar;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i2 = qVar.m;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                qVar.m = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        } else {
            qVar = new q(continuation);
        }
        Object objE = qVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = qVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objE);
            if (str != null) {
                boolean zIsBlank = StringsKt.isBlank(str);
                int i4 = k;
                if (((m + i4) * i4) % n != l) {
                    k = J();
                    l = J();
                }
                if (!zIsBlank) {
                    z();
                    e();
                    C0115 c0115 = C0115.a;
                    WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                    qVar.j = this;
                    qVar.m = 1;
                    objE = c0115.e(str, "removed", whiteboxPolicyArr2, qVar);
                    if (objE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            InvalidParameterException invalidParameterException = new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
            int i5 = k;
            if (((m + i5) * i5) % n == I()) {
                throw invalidParameterException;
            }
            k = J();
            l = 15;
            throw invalidParameterException;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (C0155) qVar.j;
        ResultKt.throwOnFailure(objE);
        String str2 = (String) objE;
        gq0.h0 h0Var = this.c;
        gq0.d0 d0Var = gq0.d0.f2041C041C041C;
        if (h0Var.v(d0Var, str2)) {
            this.c.j(d0Var, str2);
            return Unit.INSTANCE;
        }
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                k = 19;
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        k = 25;
                        throw new InMobileFailedException("FILE_DOES_NOT_EXIST", "The file does not exist in white box");
                    }
                }
            }
        }
    }

    public final Object a(Continuation<? super Unit> continuation) throws Throwable {
        Object objG = this.f.g(continuation);
        if (objG == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objG;
        }
        Unit unit = Unit.INSTANCE;
        int iJ = (J() + m) * J();
        int i2 = n;
        if (iJ % i2 != l) {
            int i3 = k;
            if ((i3 * (m + i3)) % i2 != 0) {
                k = J();
                l = 28;
            }
            int i4 = k;
            if ((i4 * (m + i4)) % n != 0) {
                k = 6;
                l = J();
            }
            k = 88;
            l = J();
        }
        return unit;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Continuation<? super MalwareLog> continuation) throws InMobileFailedException {
        s sVar;
        if (continuation instanceof s) {
            sVar = (s) continuation;
            int i2 = sVar.l;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                sVar.l = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                sVar = new s(continuation);
            }
        } else {
            sVar = new s(continuation);
        }
        Object objA = sVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            z();
            i();
            e();
            rrdmyaixwdidvtq.j jVar = this.d;
            int i4 = k;
            if ((i4 * (m + i4)) % n != 0) {
                k = J();
                l = 35;
            }
            List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.B());
            sVar.l = 1;
            objA = jVar.a(listListOf, sVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        return (MalwareLog) ((rrdmyaixwdidvtq.f) objA).g(rrdmyaixwdidvtq.a.a.B(), i.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    public final Object c(String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileFailedException {
        Object objM21constructorimpl;
        s0.a.i();
        r1.a.a();
        if (new File("/data/local/tmp/frida-server").exists() || new File("/data/local/tmp/re.frida.server").exists()) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("INITIALIZE_FAILED", "Initialize failed, device is compromised");
            int i2 = k;
            if (((m + i2) * i2) % n == l) {
                throw inMobileFailedException;
            }
            k = 29;
            l = 51;
            throw inMobileFailedException;
        }
        if (str == null || str.length() == 0) {
            throw new InvalidParameterException("MISSING_PARAMETER : ACCOUNT_GUID", "AccountGUID is null or empty during initialize");
        }
        if (bArr != null) {
            if (bArr.length != 0) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ServerKeys serverKeys = (ServerKeys) this.b.f(new String(bArr, Charsets.UTF_8), ServerKeys.class);
                    int i3 = k;
                    if (((m + i3) * i3) % n != l) {
                        k = 3;
                        l = J();
                    }
                    objM21constructorimpl = Result.m21constructorimpl(serverKeys);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl != null) {
                    s0.a.d(thM24exceptionOrNullimpl);
                    throw new InMobileFailedException("INTERNAL_ERROR", "Failed to deserialize the server keys");
                }
                Object objJ = j0.j(this.f, i1.k(str), (ServerKeys) objM21constructorimpl, str2 != null ? i1.k(str2) : null, str3, false, continuation, 16, null);
                return objJ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJ : Unit.INSTANCE;
            }
            int i4 = k;
            if (((m + i4) * i4) % n != l) {
                k = J();
                l = 14;
            }
        }
        throw new InvalidParameterException("MISSING_PARAMETER : SERVER_KEYS_MESSAGE", "ServerKeysMessage is null or empty during initialize");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    public final Object d(Map<String, String> map, String str, Continuation<? super byte[]> continuation) throws InMobileFailedException {
        h hVar;
        int i2 = k;
        if ((i2 * (m + i2)) % n != 0) {
            k = 22;
            l = J();
        }
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i3 = hVar.m;
            int i4 = k;
            if (((m + i4) * i4) % n != l) {
                k = J();
                l = 17;
            }
            if ((i3 & IntCompanionObject.MIN_VALUE) != 0) {
                hVar.m -= IntCompanionObject.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objG = hVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = hVar.m;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objG);
            z();
            C0140 c0140 = this.a;
            hVar.j = this;
            hVar.m = 1;
            objG = c0140.g(map, str, hVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = k;
            if ((i6 * (m + i6)) % n != 0) {
                k = 61;
                l = J();
            }
            this = (C0155) hVar.j;
            ResultKt.throwOnFailure(objG);
        }
        byte[] bytes = this.b.e((Payload) objG).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, Continuation<? super byte[]> continuation) throws InMobileFailedException {
        p pVar;
        if (continuation instanceof p) {
            pVar = (p) continuation;
            int i2 = pVar.m;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                pVar.m = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                pVar = new p(continuation);
            }
        } else {
            pVar = new p(continuation);
        }
        Object objZ = pVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = pVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objZ);
            z();
            gq0.h0 h0Var = this.c;
            gq0.d0 d0Var = gq0.d0.f1041C041C041C;
            Intrinsics.checkNotNull(str);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            h0Var.l(d0Var, "ia_device_token", bytes);
            C0140 c0140 = this.a;
            if (((J() + K()) * J()) % n != l) {
                k = 6;
                l = 83;
            }
            pVar.j = this;
            pVar.m = 1;
            objZ = c0140.z(str, pVar);
            if (objZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0155) pVar.j;
            ResultKt.throwOnFailure(objZ);
        }
        String strE = this.b.e((Payload) objZ);
        Charset charset = Charsets.UTF_8;
        int i4 = k;
        if ((i4 * (m + i4)) % L() != 0) {
            k = 23;
            l = 44;
        }
        byte[] bytes2 = strE.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        return bytes2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    public final Map<String, Object> h(byte[] bArr) throws InvalidParameterException, InMobileFailedException {
        String strReplace$default;
        String version;
        HashMap data;
        z();
        if (bArr == null || bArr.length == 0) {
            throw new InvalidParameterException("MISSING_PARAMETER : OPAQUE_OBJECT", "The payload from the server is null or empty");
        }
        C0140 c0140 = this.a;
        int i2 = k;
        if (((m + i2) * i2) % L() != l) {
            k = J();
            l = J();
        }
        Response responseI = c0140.I(bArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Response.Obj obj : responseI.getObjs()) {
            if (((k + K()) * k) % n != l) {
                k = 22;
                l = 22;
            }
            String type = obj.getType();
            switch (type.hashCode()) {
                case -1527847206:
                    if (type.equals("server_signature_list_version")) {
                        p1 p1Var = this.b;
                        String string = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "obj.data.toString()");
                        SigFileVersions sigFileVersions = (SigFileVersions) p1Var.f(string, SigFileVersions.class);
                        this.c.r("remoteRootSigVersion", sigFileVersions.getLatestRootVersion());
                        this.c.r("remoteMwSigVersion", sigFileVersions.getLatestMalwareVersion());
                        this.c.r("remoteLogConfigVersion", sigFileVersions.getLatestLogConfigVersion());
                    }
                    break;
                case -1230274300:
                    if (type.equals("broadcast_key_set")) {
                        Type typeToken = new C0159().getType();
                        p1 p1Var2 = this.b;
                        String string2 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "obj.data.toString()");
                        int i3 = k;
                        if ((i3 * (m + i3)) % n != 0) {
                            k = J();
                            l = 66;
                        }
                        Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
                        for (Map.Entry entry : ((HashMap) p1Var2.f(string2, typeToken)).entrySet()) {
                            this.c.u(gq0.d0.f3041C041C, (String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    break;
                case -967394447:
                    if (type.equals("mobile_risk_model_version_response")) {
                        p1 p1Var3 = this.b;
                        String string3 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "obj.data.toString()");
                        x(((Models) p1Var3.f(string3, Models.class)).getModels());
                    }
                    break;
                case -701856827:
                    if (type.equals("signature_list")) {
                        p1 p1Var4 = this.b;
                        String string4 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "obj.data.toString()");
                        SignatureData signatureData = (SignatureData) p1Var4.f(string4, SignatureData.class);
                        r(signatureData);
                        strReplace$default = StringsKt.replace$default(signatureData.getType(), "malwareV2", "malware", false, 4, (Object) null);
                        version = signatureData.getVersion();
                        linkedHashMap.put(strReplace$default, version);
                    }
                    break;
                case -486834123:
                    if (type.equals("server_instruction_set")) {
                        p1 p1Var5 = this.b;
                        String string5 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string5, "obj.data.toString()");
                        ServerInstructionSet serverInstructionSet = (ServerInstructionSet) p1Var5.f(string5, ServerInstructionSet.class);
                        gq0.h0 h0Var = this.c;
                        gq0.d0 d0Var = gq0.d0.f1041C041C041C;
                        h0Var.u(d0Var, "entitlements", serverInstructionSet.getLicense().getEntitlements().toString());
                        this.c.u(d0Var, "disabledLogs", serverInstructionSet.getSettings().getDisabledLogs().toString());
                        gq0.h0 h0Var2 = this.c;
                        gq0.d0 d0Var2 = gq0.d0.f3041C041C;
                        h0Var2.u(d0Var2, "replayDetectionStatus", serverInstructionSet.getSettings().getReplayDetection().getStatus());
                        gq0.h0 h0Var3 = this.c;
                        ServerInstructionSet.Settings settings = serverInstructionSet.getSettings();
                        int i4 = k;
                        if ((i4 * (m + i4)) % n != 0) {
                            k = J();
                            l = 14;
                        }
                        h0Var3.u(d0Var2, "replayDetectionThreshold", String.valueOf(settings.getReplayDetection().getThresholdTime() * ((long) PipesIterator.DEFAULT_QUEUE_SIZE)));
                        this.f.c();
                    }
                    break;
                case 96784904:
                    if (type.equals("error")) {
                        p1 p1Var6 = this.b;
                        String string6 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string6, "obj.data.toString()");
                        ErrorData errorData = (ErrorData) p1Var6.f(string6, ErrorData.class);
                        if (Intrinsics.areEqual(errorData.getType(), "license_expired")) {
                            throw new InMobileFailedException("SDK_LICENSE: NOT FOUND", "The SDK license is expired");
                        }
                        s0.a.h("HandlePayload error: " + errorData.getType(), new Object[0]);
                    } else {
                        continue;
                    }
                    break;
                case 395996394:
                    if (type.equals("mobile_risk_model_response")) {
                        p1 p1Var7 = this.b;
                        String string7 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string7, "obj.data.toString()");
                        x(((Models) p1Var7.f(string7, Models.class)).getModels());
                    }
                    break;
                case 425344570:
                    if (type.equals("response_delta")) {
                        linkedHashMap.putAll(p(obj));
                    }
                    break;
                case 479206663:
                    boolean zEquals = type.equals("registration_response");
                    int iJ = J();
                    if ((iJ * (m + iJ)) % n != 0) {
                        k = J();
                        l = 72;
                    }
                    if (zEquals) {
                        p1 p1Var8 = this.b;
                        String string8 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string8, "obj.data.toString()");
                        Object objF = p1Var8.f(string8, RegistrationResponse.class);
                        int i5 = k;
                        if ((i5 * (m + i5)) % n != 0) {
                            k = 74;
                            l = J();
                        }
                        RegistrationResponse registrationResponse = (RegistrationResponse) objF;
                        int i6 = k;
                        if ((i6 * (m + i6)) % n != 0) {
                            k = 63;
                            l = 4;
                        }
                        s0.a aVar = s0.a;
                        aVar.i();
                        MobileRiskModelResponse mlResponse = registrationResponse.getMlResponse();
                        if (mlResponse != null) {
                            x(mlResponse.getData().getModels());
                        }
                        aVar.i();
                        Iterator it = registrationResponse.getSignatureList().iterator();
                        while (it.hasNext()) {
                            r(((SignatureList) it.next()).getData());
                        }
                        linkedHashMap.putAll(registrationResponse.getVersions());
                        s0.a.i();
                        RegistrationResponse.BroadcastKey broadcastkey = registrationResponse.getBroadcastkey();
                        if (broadcastkey != null && (data = broadcastkey.getData()) != null) {
                            for (Map.Entry entry2 : data.entrySet()) {
                                gq0.h0 h0Var4 = this.c;
                                gq0.d0 d0Var3 = gq0.d0.f3041C041C;
                                int i7 = k;
                                if ((i7 * (m + i7)) % n != 0) {
                                    k = J();
                                    l = 54;
                                }
                                h0Var4.u(d0Var3, (String) entry2.getKey(), (String) entry2.getValue());
                            }
                        }
                        this.f.i();
                    }
                    break;
                case 564636813:
                    if (type.equals("customer_messages") && obj.getData().getAsJsonObject().get("items").isJsonArray()) {
                        linkedHashMap.putAll(MapsKt.mapOf(TuplesKt.to("result", obj.getData().toString())));
                        version = obj.getData().getAsJsonObject().get("items").toString();
                        Intrinsics.checkNotNullExpressionValue(version, "obj.data.asJsonObject[\"items\"].toString()");
                        strReplace$default = "messages";
                        linkedHashMap.put(strReplace$default, version);
                    }
                    break;
                default:
                    break;
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final void i() throws InMobileFailedException {
        if (!this.f.b()) {
            throw new InMobileFailedException("INMOBILE_SDK_NOT_REGISTERED", "The device is not registered");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object j(String str, Continuation<? super String> continuation) throws InvalidParameterException, InMobileFailedException {
        e eVar;
        Map linkedHashMap;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.l;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                eVar.l = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objA = eVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException("MISSING_PARAMETER : LIST_TYPE", "ListType parameter is null or empty");
            }
            z();
            i();
            switch (str.hashCode()) {
                case -2007264100:
                    if (str.equals("MW_SIG")) {
                        rrdmyaixwdidvtq.j jVar = this.d;
                        List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.l());
                        eVar.l = 1;
                        objA = jVar.a(listListOf, eVar);
                        if (objA == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case -1555211347:
                    if (str.equals("REMOTE_ROOT_SIG")) {
                        return gq0.h0.n(this.c, "remoteRootSigVersion", null, 2, null);
                    }
                    int i4 = k;
                    if (((m + i4) * i4) % n != l) {
                        k = 72;
                        l = 55;
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 104069929:
                    if (str.equals("model")) {
                        String strN = gq0.h0.n(this.c, "modelVersion", null, 2, null);
                        if (strN != null) {
                            Type type = new C0158().getType();
                            p1 p1Var = this.b;
                            Intrinsics.checkNotNullExpressionValue(type, "type");
                            linkedHashMap = (Map) p1Var.f(strN, type);
                            int i5 = k;
                            if ((i5 * (K() + i5)) % n != 0) {
                                k = 14;
                                l = J();
                            }
                        } else {
                            linkedHashMap = new LinkedHashMap();
                        }
                        return linkedHashMap.values().toString();
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 579460694:
                    if (str.equals("REMOTE_LOG_CONFIG")) {
                        return gq0.h0.n(this.c, "remoteLogConfigVersion", null, 2, null);
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 617064404:
                    if (str.equals("ROOT_SIG")) {
                        u0 u0Var = u0.a;
                        if (((k + K()) * k) % n != l) {
                            k = 15;
                            l = J();
                        }
                        return u0Var.l();
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 782351549:
                    if (str.equals("LOG_CONFIG")) {
                        return gq0.h0.n(this.c, "logConfigListVersion", null, 2, null);
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 1950247605:
                    if (str.equals("REMOTE_MW_SIG")) {
                        return gq0.h0.n(this.c, "remoteMwSigVersion", null, 2, null);
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                default:
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        return (String) ((rrdmyaixwdidvtq.f) objA).f(rrdmyaixwdidvtq.a.a.l());
    }

    public final boolean k(gq0.k0 entitlement, boolean z) {
        int i2 = 3;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                k = 38;
                int i3 = 5;
                while (true) {
                    try {
                        i3 /= 0;
                    } catch (Exception unused2) {
                        k = J();
                        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
                        return this.e.d(entitlement, z);
                    }
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    public final Object l(String str, Continuation<? super byte[]> continuation) throws InMobileFailedException {
        r rVar;
        int i2;
        if (continuation instanceof r) {
            rVar = (r) continuation;
            int i3 = rVar.m;
            if ((i3 & IntCompanionObject.MIN_VALUE) != 0) {
                int i4 = k;
                if ((i4 * (m + i4)) % n != 0) {
                    k = 91;
                    l = 33;
                }
                rVar.m = i3 - IntCompanionObject.MIN_VALUE;
            } else {
                rVar = new r(continuation);
                i2 = k;
                if (((m + i2) * i2) % n != l) {
                    k = 61;
                    l = 79;
                }
            }
        } else {
            rVar = new r(continuation);
            i2 = k;
            if (((m + i2) * i2) % n != l) {
                k = 61;
                l = 79;
            }
        }
        Object objV = rVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = rVar.m;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objV);
            z();
            C0140 c0140 = this.a;
            rVar.j = this;
            rVar.m = 1;
            objV = c0140.v(str, rVar);
            if (objV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0155) rVar.j;
            ResultKt.throwOnFailure(objV);
        }
        String strE = this.b.e((Payload) objV);
        Charset charset = Charsets.UTF_8;
        int i6 = k;
        if ((i6 * (m + i6)) % n != 0) {
            k = 78;
            l = 22;
        }
        byte[] bytes = strE.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final boolean m(String str) throws InMobileFailedException {
        z();
        String strH = gq0.h0.h(this.c, gq0.d0.f1041C041C041C, "ia_device_token", null, 4, null);
        int iK = k + K();
        int i2 = k;
        if ((iK * i2) % n != l) {
            if (((i2 + K()) * k) % n != l) {
                k = 83;
                l = 13;
            }
            k = J();
            l = J();
        }
        return StringsKt.equals$default(strH, str, false, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public final Object o(Continuation<? super byte[]> continuation) {
        c cVar;
        int i2;
        int i3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i4 = cVar.m;
            if ((i4 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar.m = i4 - IntCompanionObject.MIN_VALUE;
                int iJ = J();
                if ((iJ * (m + iJ)) % L() != 0) {
                    k = J();
                    i3 = 87;
                    l = i3;
                }
            } else {
                cVar = new c(continuation);
                i2 = k;
                if ((i2 * (m + i2)) % n != 0) {
                    k = J();
                    i3 = 52;
                    l = i3;
                }
            }
        } else {
            cVar = new c(continuation);
            i2 = k;
            if ((i2 * (m + i2)) % n != 0) {
                k = J();
                i3 = 52;
                l = i3;
            }
        }
        Object objI = cVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = cVar.m;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objI);
            C0140 c0140 = this.a;
            cVar.j = this;
            cVar.m = 1;
            objI = c0140.i(cVar);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0155) cVar.j;
            ResultKt.throwOnFailure(objI);
        }
        byte[] bytes = this.b.e((Payload) objI).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    public final Object q(List<String> list, String str, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            throw new InvalidParameterException("MISSING_PARAMETER : REQUEST_SELECTION_LIST", "Request list is null or empty");
        }
        if (!list.contains("MW_SIG") && !list.contains("malware")) {
            InvalidParameterException invalidParameterException = new InvalidParameterException("INVALID_REQUEST_SELECTION", "Request list contains an invalid value");
            if (((J() + m) * J()) % n == I()) {
                throw invalidParameterException;
            }
            k = 27;
            l = J();
            throw invalidParameterException;
        }
        z();
        i();
        e();
        if (((J() + m) * J()) % L() != l) {
            k = J();
            l = J();
        }
        if (str != null && !h.matches(str)) {
            throw new InvalidParameterException("INVALID_VERSION_FORMAT", "Invalid version format");
        }
        if (gq0.h0.n(this.c, "malwareV1", null, 2, null) == null) {
            return kotlinx.coroutines.q0.g(new d(list, str, null), continuation);
        }
        this.c.o("malwareV1");
        return y(list, str, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final void s(androidx.fragment.app.r activity, s.f.d promptInfo, s.f.a callback) throws InMobileFailedException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        z();
        i();
        int iJ = J();
        if ((iJ * (m + iJ)) % n != 0) {
            k = 93;
            l = J();
        }
        e();
        int i2 = k;
        if ((i2 * (m + i2)) % n != 0) {
            k = J();
            l = J();
        }
        B().e(activity, promptInfo, callback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    public final Object t(MMEConstants.MLEventType mLEventType, Continuation<? super MLScoringLog> continuation) throws InMobileFailedException {
        z();
        i();
        e();
        kotlinx.coroutines.l0 l0VarB = g1.b();
        a aVar = new a(mLEventType, null);
        int i2 = k;
        if (((m + i2) * i2) % n != l) {
            if ((i2 * (K() + i2)) % n != 0) {
                k = J();
                l = J();
            }
            k = 72;
            l = 38;
        }
        int i3 = k;
        if ((i3 * (m + i3)) % n != 0) {
            k = J();
            l = 0;
        }
        return kotlinx.coroutines.i.g(l0VarB, aVar, continuation);
    }

    public final boolean v() {
        int i2 = k;
        if ((i2 * (m + i2)) % n != 0) {
            k = 77;
            l = J();
        }
        boolean zB = this.f.b();
        int i3 = k;
        if (((m + i3) * i3) % n != l) {
            k = 65;
            l = 34;
        }
        return zB;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    public final Object y(List<String> list, String str, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            throw new InvalidParameterException("MISSING_PARAMETER : REQUEST_SELECTION_LIST", "Request list is null or empty");
        }
        z();
        i();
        e();
        if (str != null) {
            int i2 = k;
            if ((i2 * (m + i2)) % n != 0) {
                k = J();
                l = J();
            }
            Regex regex = h;
            int i3 = k;
            if (((m + i3) * i3) % L() != l) {
                k = 51;
                l = J();
            }
            if (!regex.matches(str)) {
                throw new InvalidParameterException("INVALID_VERSION_FORMAT", "Invalid version format");
            }
        }
        if (list.contains("LOG_CONFIG") || list.contains("ROOT_SIG") || list.contains("root") || list.contains("MW_SIG") || list.contains("malware") || list.contains("model")) {
            return kotlinx.coroutines.q0.g(new C0160(list, this, str, null), continuation);
        }
        throw new InvalidParameterException("INVALID_REQUEST_SELECTION", "Request list contains an invalid value");
    }
}
