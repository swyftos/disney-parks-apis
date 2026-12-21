package rrdmyaixwdidvtq;

import android.content.pm.PackageManager;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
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
import kotlin.Pair;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0085\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0016H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\"\u001a\u00020!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J-\u0010'\u001a\u00020!2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020!2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010(Jq\u00105\u001a\u00020!2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0$2\u0006\u0010-\u001a\u00020,2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020,\u0018\u00010.2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0086@ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020!2\b\u00107\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b8\u00109J7\u0010;\u001a\u00020!2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010.2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u001b\u0010>\u001a\u00020!2\u0006\u0010=\u001a\u00020\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b>\u00109J\u0013\u0010?\u001a\u00020!H\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010\u001aJ\u001f\u0010@\u001a\u00020!2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\b@\u00109J\u000f\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u0004\u0018\u00010\u001d2\b\u0010D\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\bE\u00109J\u001b\u0010G\u001a\u00020F2\u0006\u00104\u001a\u000203H\u0086@ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u0013\u0010J\u001a\u00020IH\u0086@ø\u0001\u0000¢\u0006\u0004\bJ\u0010\u001aJ\u001b\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020,H\u0086@ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ#\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0Q2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u00162\f\u0010U\u001a\b\u0012\u0004\u0012\u00020T0$H\u0002¢\u0006\u0004\bV\u0010WJ#\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010.2\b\u0010X\u001a\u0004\u0018\u00010!¢\u0006\u0004\bY\u0010ZJ\u001f\u0010^\u001a\u00020,2\u0006\u0010\\\u001a\u00020[2\b\b\u0002\u0010]\u001a\u00020,¢\u0006\u0004\b^\u0010_J?\u0010d\u001a\u00020\u00162\b\u0010`\u001a\u0004\u0018\u00010\u001d2\b\u0010a\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020,¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020,2\b\u0010:\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020,¢\u0006\u0004\bj\u0010gJ\u000f\u0010k\u001a\u00020\u0016H\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0016H\u0002¢\u0006\u0004\bm\u0010lJ\r\u0010n\u001a\u00020\u0016¢\u0006\u0004\bn\u0010lJ\u0017\u0010q\u001a\u00020\u00162\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJK\u0010s\u001a\u00020!2\b\u0010`\u001a\u0004\u0018\u00010\u001d2\b\u0010a\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001dH\u0086@ø\u0001\u0000¢\u0006\u0004\bs\u0010tJ?\u0010y\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u001d2\b\u0010p\u001a\u0004\u0018\u00010!2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\by\u0010zJ5\u0010{\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u001d2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\b{\u0010|J5\u0010}\u001a\u00020!2\b\u0010u\u001a\u0004\u0018\u00010\u001d2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\b}\u0010|J?\u0010~\u001a\u00020\u00162\b\u0010u\u001a\u0004\u0018\u00010\u001d2\b\u0010p\u001a\u0004\u0018\u00010!2\u0016\u0010x\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010w0v\"\u0004\u0018\u00010wH\u0086@ø\u0001\u0000¢\u0006\u0004\b~\u0010zR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u007fR\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0080\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0081\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0082\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0083\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0084\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0086\u0001"}, d2 = {"Lcom/inmobile/sse/core/api/ApiCore;", "", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "opaqueObjectCore", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "serializer", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "storage", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "Lcom/inmobile/sse/core/api/EntitlementsService;", "entitlementsService", "Lcom/inmobile/sse/core/InMobileStateManager;", "stateManager", "<init>", "(Lcom/inmobile/sse/core/payload/OpaqueObjectCore;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/datacollection/providers/DataManager;Lcom/inmobile/sse/core/api/EntitlementsService;Lcom/inmobile/sse/core/InMobileStateManager;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "promptInfo", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "callback", "", "authenticate", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Landroidx/biometric/BiometricPrompt$AuthenticationCallback;)V", "destroyLocalState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "", "response", "eventId", "priority", "", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requestList", "version", "generateDeltaRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateListRequestPayload", "Lcom/inmobile/sse/datacollection/snapshots/Snapshots;", "clientLogConfig", "", "includeAndroidMessageDigest", "", "customLog", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "generateLogPayload", "(Ljava/util/List;ZLjava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "generateRegistration", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payload", "generateUbaPayload", "generateUnregisterPayload", "generateUpdateDeviceTokenPayload", "Lcom/inmobile/sse/core/api/BiometricService;", "getBiometricServiceOrThrow", "()Lcom/inmobile/sse/core/api/BiometricService;", "listType", "getListVersion", "Lcom/inmobile/MLScoringLog;", "getLocalModelState", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "detectHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/models/Response$Obj;", "obj", "", "handleDeltaResponse", "(Lcom/inmobile/sse/models/Response$Obj;)Ljava/util/Map;", "Lcom/inmobile/sse/models/MLModel;", "mlModels", "handleMlResponse", "(Ljava/util/List;)V", "opaqueObject", "handlePayload", "([B)Ljava/util/Map;", "Lcom/inmobile/sse/core/api/Entitlements;", "entitlement", "defaultToTrue", "hasEntitlement", "(Lcom/inmobile/sse/core/api/Entitlements;Z)Z", "accountGuid", "serverKeysMessage", "applicationId", "advertisingId", "initialize", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "()Z", "isDeviceTokenUpdated", "(Ljava/lang/String;)Z", "isRegistered", "requireEntitlement", "()V", "requireInitialized", "requireRegistered", "Lcom/inmobile/sse/models/SignatureData;", "data", "storeSigList", "(Lcom/inmobile/sse/models/SignatureData;)V", "upgrade", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "whiteBoxUpdateItem", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/core/api/EntitlementsService;", "Lcom/inmobile/sse/core/payload/OpaqueObjectCore;", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "Lcom/inmobile/sse/core/InMobileStateManager;", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nApiCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiCore.kt\ncom/inmobile/sse/core/api/ApiCore\n+ 2 JsonSerializationService.kt\ncom/inmobile/sse/serialization/JsonSerializationServiceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 TryOrNull.kt\ncom/inmobile/sse/syntax/TryOrNullKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 MMECore.kt\ncom/inmobile/sse/core/MMECore$Companion\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1082:1\n80#2:1083\n1549#3:1084\n1620#3,3:1085\n766#3:1088\n857#3,2:1089\n1549#3:1101\n1620#3,3:1102\n766#3:1105\n857#3,2:1106\n1603#3,9:1108\n1855#3:1117\n1856#3:1119\n1612#3:1120\n1855#3,2:1122\n800#3,11:1129\n1855#3,2:1172\n1855#3,2:1174\n1855#3:1176\n766#3:1177\n857#3,2:1178\n1856#3:1180\n1855#3,2:1185\n1747#3,3:1188\n1747#3,3:1193\n6#4,10:1091\n6#4,10:1140\n6#4,10:1152\n6#4,10:1162\n1#5:1118\n1#5:1121\n215#6,2:1124\n215#6,2:1126\n215#6,2:1181\n215#6,2:1183\n215#6:1187\n216#6:1191\n215#6:1192\n216#6:1196\n77#7:1128\n13579#8,2:1150\n*S KotlinDebug\n*F\n+ 1 ApiCore.kt\ncom/inmobile/sse/core/api/ApiCore\n*L\n82#1:1083\n157#1:1084\n157#1:1085,3\n157#1:1088\n157#1:1089,2\n172#1:1101\n172#1:1102,3\n190#1:1105\n190#1:1106,2\n191#1:1108,9\n191#1:1117\n191#1:1119\n191#1:1120\n368#1:1122,2\n653#1:1129,11\n830#1:1172,2\n847#1:1174,2\n990#1:1176\n991#1:1177\n991#1:1178,2\n990#1:1180\n1021#1:1185,2\n1040#1:1188,3\n1057#1:1193,3\n162#1:1091,10\n783#1:1140,10\n824#1:1152,10\n826#1:1162,10\n191#1:1118\n371#1:1124,2\n456#1:1126,2\n1000#1:1181,2\n1010#1:1183,2\n1031#1:1187\n1031#1:1191\n1048#1:1192\n1048#1:1196\n653#1:1128\n792#1:1150,2\n*E\n"})
public final class C0356 {

    /* JADX INFO: renamed from: Р0420Р0420РР0420, reason: contains not printable characters */
    private static Map<MMEConstants.DISCLOSURES, Boolean> f1457042004200420 = null;

    /* JADX INFO: renamed from: РР04200420РР0420, reason: contains not printable characters */
    private static final byte[] f1458042004200420;

    /* JADX INFO: renamed from: ж04360436жж04360436, reason: contains not printable characters */
    public static int f14600436043604360436 = 1;

    /* JADX INFO: renamed from: ж0436жжж04360436, reason: contains not printable characters */
    public static int f1461043604360436 = 17;

    /* JADX INFO: renamed from: жж0436жж04360436, reason: contains not printable characters */
    public static int f1462043604360436 = 0;

    /* JADX INFO: renamed from: жжж0436ж04360436, reason: contains not printable characters */
    public static int f1463043604360436 = 2;

    /* JADX INFO: renamed from: Р04200420042004200420Р, reason: contains not printable characters */
    private final C0487 f146404200420042004200420;

    /* JADX INFO: renamed from: Р04200420РРР0420, reason: contains not printable characters */
    private final C0329 f1465042004200420;

    /* JADX INFO: renamed from: Р0420РРРР0420, reason: contains not printable characters */
    private final C0089 f146604200420;

    /* JADX INFO: renamed from: РР0420042004200420Р, reason: contains not printable characters */
    private final C0259 f14670420042004200420;

    /* JADX INFO: renamed from: РР0420РРР0420, reason: contains not printable characters */
    private final C0281 f146804200420;

    /* JADX INFO: renamed from: РРРРРР0420, reason: contains not printable characters */
    private final C0303 f14690420;

    /* JADX INFO: renamed from: Р0420Р042004200420Р, reason: contains not printable characters */
    public static final C0368 f14560420042004200420 = new C0368(null);

    /* JADX INFO: renamed from: РРР0420РР0420, reason: contains not printable characters */
    private static final Regex f145904200420 = new Regex("((\\d+)\\.(\\d+)\\.(\\d+))|((\\d+)\\.(\\d+))|(\\d+)");

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξξξψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$getLocalModelState$2", f = "ApiCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0357 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: с044104410441с0441с, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f14700441044104410441;

        /* JADX INFO: renamed from: сс04410441с0441с, reason: contains not printable characters */
        public int f1471044104410441;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0357(MMEConstants.MLEventType mLEventType, Continuation<? super C0357> continuation) {
            super(2, continuation);
            this.f14700441044104410441 = mLEventType;
        }

        /* JADX INFO: renamed from: д04340434дддд, reason: contains not printable characters */
        public static int m336504340434() {
            return 0;
        }

        /* JADX INFO: renamed from: д0434ддддд, reason: contains not printable characters */
        public static int m33660434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд0434дддд, reason: contains not printable characters */
        public static int m33670434() {
            return 2;
        }

        /* JADX INFO: renamed from: хх04450445044504450445, reason: contains not printable characters */
        public static int m336804450445044504450445() {
            return 37;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0357 c0357 = new C0357(this.f14700441044104410441, continuation);
            int iM336804450445044504450445 = m336804450445044504450445();
            int iM33660434 = (iM336804450445044504450445 * (m33660434() + iM336804450445044504450445)) % m33670434();
            int iM336804450445044504450446 = ((m336804450445044504450445() + m33660434()) * m336804450445044504450445()) % m33670434();
            m336504340434();
            return c0357;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM336804450445044504450445 = ((m336804450445044504450445() + m33660434()) * m336804450445044504450445()) % m33670434();
            m336504340434();
            Object objM336904290429 = m336904290429((CoroutineScope) obj, (Continuation) obj2);
            if (((m336804450445044504450445() + m33660434()) * m336804450445044504450445()) % m33670434() != m336504340434()) {
                int iM336804450445044504450446 = ((m336804450445044504450445() + m33660434()) * m336804450445044504450445()) % m33670434();
                m336504340434();
            }
            return objM336904290429;
        }

        public final Object invokeSuspend(Object obj) {
            int iM336804450445044504450445 = m336804450445044504450445();
            if ((iM336804450445044504450445 * (m33660434() + iM336804450445044504450445)) % m33670434() != 0) {
                int iM336804450445044504450446 = m336804450445044504450445();
                int iM33660434 = (iM336804450445044504450446 * (m33660434() + iM336804450445044504450446)) % m33670434();
            }
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1471044104410441 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return C0208.f7590439043904390439.m2663042504250425(this.f14700441044104410441);
        }

        /* JADX INFO: renamed from: ЩЩЩ0429Щ0429Щ, reason: contains not printable characters */
        public final Object m336904290429(CoroutineScope coroutineScope, Continuation<? super MLScoringLog> continuation) {
            int iM336804450445044504450445 = ((m336804450445044504450445() + m33660434()) * m336804450445044504450445()) % m33670434();
            m336504340434();
            if (((m336804450445044504450445() + m33660434()) * m336804450445044504450445()) % m33670434() != m336504340434()) {
                int iM336804450445044504450446 = m336804450445044504450445();
                int iM33660434 = (iM336804450445044504450446 * (m33660434() + iM336804450445044504450446)) % m33670434();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξξψξξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0}, l = {554}, m = "whiteBoxCreateItem", n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class C0358 extends ContinuationImpl {

        /* JADX INFO: renamed from: с0441сс0441с0441, reason: contains not printable characters */
        public Object f1473044104410441;

        /* JADX INFO: renamed from: сс0441с0441с0441, reason: contains not printable characters */
        public /* synthetic */ Object f1474044104410441;

        /* JADX INFO: renamed from: ссс04410441с0441, reason: contains not printable characters */
        public int f1475044104410441;

        /* JADX INFO: renamed from: сссс0441с0441, reason: contains not printable characters */
        public Object f147604410441;

        public C0358(Continuation<? super C0358> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: д0434д043404340434д, reason: contains not printable characters */
        public static int m33700434043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд0434043404340434д, reason: contains not printable characters */
        public static int m33710434043404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: ддд043404340434д, reason: contains not printable characters */
        public static int m3372043404340434() {
            return 32;
        }

        public final Object invokeSuspend(Object obj) {
            int iM3372043404340434 = m3372043404340434();
            int iM33700434043404340434 = (iM3372043404340434 * (m33700434043404340434() + iM3372043404340434)) % m33710434043404340434();
            this.f1474044104410441 = obj;
            int iM3372043404340435 = m3372043404340434();
            int iM33700434043404340435 = (iM3372043404340435 * (m33700434043404340434() + iM3372043404340435)) % m33710434043404340434();
            this.f1475044104410441 |= Integer.MIN_VALUE;
            return C0356.this.m3360046B046B(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξξψψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/ApiCore$generateLogPayload$disabledLogsFromServerInstructionSet$1$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0359 extends TypeToken<List<String>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξψξψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {136}, m = "generateUnregisterPayload", n = {"this"}, s = {"L$0"})
    public static final class C0360 extends ContinuationImpl {

        /* JADX INFO: renamed from: с04410441с0441сс, reason: contains not printable characters */
        public Object f1477044104410441;

        /* JADX INFO: renamed from: сс044104410441сс, reason: contains not printable characters */
        public int f1479044104410441;

        /* JADX INFO: renamed from: ссс04410441сс, reason: contains not printable characters */
        public /* synthetic */ Object f148004410441;

        public C0360(Continuation<? super C0360> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х04450445хх04450445, reason: contains not printable characters */
        public static int m33730445044504450445() {
            return 57;
        }

        /* JADX INFO: renamed from: х0445х0445х04450445, reason: contains not printable characters */
        public static int m33740445044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: хх04450445х04450445, reason: contains not printable characters */
        public static int m33750445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: ххх0445х04450445, reason: contains not printable characters */
        public static int m3376044504450445() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f148004410441 = obj;
            int iM33730445044504450445 = ((m33730445044504450445() + m33740445044504450445()) * m33730445044504450445()) % m33750445044504450445();
            m3376044504450445();
            int i = this.f1479044104410441;
            int iM33730445044504450446 = ((m33730445044504450445() + m33740445044504450445()) * m33730445044504450445()) % m33750445044504450445();
            int iM33730445044504450447 = ((m33730445044504450445() + m33740445044504450445()) * m33730445044504450445()) % m33750445044504450445();
            m3376044504450445();
            m3376044504450445();
            this.f1479044104410441 = i | Integer.MIN_VALUE;
            return C0356.this.m3350042904290429(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξψψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/core/api/ApiCore$handleMlResponse$modelVersions$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "Lcom/inmobile/sse/models/ModelVersion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0361 extends TypeToken<Map<Integer, ModelVersion>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξξψψψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$generateDeltaRequestPayload$2", f = "ApiCore.kt", i = {}, l = {286, 289}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Р04200420Р0420Р0420, reason: contains not printable characters */
        public int f14810420042004200420;

        /* JADX INFO: renamed from: Р0420Р04200420Р0420, reason: contains not printable characters */
        public final /* synthetic */ List<String> f14820420042004200420;

        /* JADX INFO: renamed from: РР042004200420Р0420, reason: contains not printable characters */
        public final /* synthetic */ String f14830420042004200420;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0362(List<String> list, String str, Continuation<? super C0362> continuation) {
            super(2, continuation);
            this.f14820420042004200420 = list;
            this.f14830420042004200420 = str;
        }

        /* JADX INFO: renamed from: х04450445х04450445х, reason: contains not printable characters */
        public static int m33770445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: х0445хх04450445х, reason: contains not printable characters */
        public static int m3378044504450445() {
            return 13;
        }

        /* JADX INFO: renamed from: хх0445х04450445х, reason: contains not printable characters */
        public static int m3379044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: ххх044504450445х, reason: contains not printable characters */
        public static int m3380044504450445() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0362 c0362 = C0356.this.new C0362(this.f14820420042004200420, this.f14830420042004200420, continuation);
            int iM3378044504450445 = m3378044504450445();
            if ((iM3378044504450445 * (m3379044504450445() + iM3378044504450445)) % m33770445044504450445() != 0) {
                int iM3378044504450446 = ((m3378044504450445() + m3379044504450445()) * m3378044504450445()) % m33770445044504450445();
                m3380044504450445();
                int iM3378044504450447 = ((m3378044504450445() + m3379044504450445()) * m3378044504450445()) % m33770445044504450445();
                m3380044504450445();
            }
            return c0362;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM3378044504450445 = m3378044504450445();
            int iM3379044504450445 = (iM3378044504450445 * (m3379044504450445() + iM3378044504450445)) % m33770445044504450445();
            int iM3378044504450446 = m3378044504450445();
            int iM3379044504450446 = m3379044504450445();
            int iM3378044504450447 = ((m3378044504450445() + m3379044504450445()) * m3378044504450445()) % m33770445044504450445();
            m3380044504450445();
            int iM3378044504450448 = ((iM3378044504450446 + iM3379044504450446) * m3378044504450445()) % m33770445044504450445();
            m3380044504450445();
            return m338104290429((CoroutineScope) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
        
            if (r6 == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f14810420042004200420;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0089 c0089 = C0356.this.f146604200420;
                List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.f80453045304530453.m190404230423());
                this.f14810420042004200420 = 1;
                obj = c0089.m209004230423042304230423(listListOf, this);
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
            byte[] bytes = C0356.m33230429042904290429(C0356.this).m40000424042404240424((Payload) obj).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
            String str = (String) ((C0076) obj).m2033045404540454(C0058.f80453045304530453.m190404230423());
            int iM3378044504450445 = m3378044504450445();
            int iM3379044504450445 = (iM3378044504450445 * (m3379044504450445() + iM3378044504450445)) % m33770445044504450445();
            C0259 c0259M3328042904290429 = C0356.m3328042904290429(C0356.this);
            List<String> list = this.f14820420042004200420;
            String str2 = this.f14830420042004200420;
            this.f14810420042004200420 = 2;
            obj = c0259M3328042904290429.m28480464046404640464(list, str, str2, this);
            int iM3378044504450446 = ((m3378044504450445() + m3379044504450445()) * m3378044504450445()) % m33770445044504450445();
            m3380044504450445();
            int iM3378044504450447 = m3378044504450445();
            int iM3379044504450446 = (iM3378044504450447 * (m3379044504450445() + iM3378044504450447)) % m33770445044504450445();
        }

        /* JADX INFO: renamed from: ЩЩ0429ЩЩ0429Щ, reason: contains not printable characters */
        public final Object m338104290429(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            int iM3378044504450445 = ((m3378044504450445() + m3379044504450445()) * m3378044504450445()) % m33770445044504450445();
            int iM3380044504450445 = m3380044504450445();
            int iM3378044504450446 = m3378044504450445();
            int iM3379044504450445 = (iM3378044504450446 * (m3379044504450445() + iM3378044504450446)) % m33770445044504450445();
            if (iM3378044504450445 != iM3380044504450445) {
                int iM3378044504450447 = m3378044504450445();
                int iM3379044504450446 = (iM3378044504450447 * (m3379044504450445() + iM3378044504450447)) % m33770445044504450445();
            }
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξψξξψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {}, l = {500}, m = "getListVersion", n = {}, s = {})
    public static final class C0363 extends ContinuationImpl {

        /* JADX INFO: renamed from: с04410441сс0441с, reason: contains not printable characters */
        public /* synthetic */ Object f1485044104410441;

        /* JADX INFO: renamed from: с0441с0441с0441с, reason: contains not printable characters */
        public int f1486044104410441;

        public C0363(Continuation<? super C0363> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х04450445х044504450445, reason: contains not printable characters */
        public static int m338204450445044504450445() {
            return 78;
        }

        /* JADX INFO: renamed from: х0445х0445044504450445, reason: contains not printable characters */
        public static int m338304450445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: ххх0445044504450445, reason: contains not printable characters */
        public static int m33840445044504450445() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            int iM338204450445044504450445 = m338204450445044504450445();
            int iM33840445044504450445 = (iM338204450445044504450445 * (m33840445044504450445() + iM338204450445044504450445)) % m338304450445044504450445();
            this.f1485044104410441 = obj;
            this.f1486044104410441 |= Integer.MIN_VALUE;
            int iM338204450445044504450446 = m338204450445044504450445();
            if ((iM338204450445044504450446 * (m33840445044504450445() + iM338204450445044504450446)) % m338304450445044504450445() != 0) {
                int iM338204450445044504450447 = m338204450445044504450445();
                int iM33840445044504450446 = (iM338204450445044504450447 * (m33840445044504450445() + iM338204450445044504450447)) % m338304450445044504450445();
            }
            return C0356.this.m33460429042904290429(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξψξψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0364 extends Lambda implements Function1<JsonElement, CharSequence> {

        /* JADX INFO: renamed from: сс0441044104410441с, reason: contains not printable characters */
        public static final C0364 f14880441044104410441;

        static {
            int iM338804340434 = m338804340434();
            int iM3387043404340434 = (iM338804340434 * (m3387043404340434() + iM338804340434)) % m33850434043404340434();
            f14880441044104410441 = new C0364();
            int iM338804340435 = m338804340434();
            int iM3387043404340435 = (iM338804340435 * (m3387043404340434() + iM338804340435)) % m33850434043404340434();
        }

        public C0364() {
            super(1);
        }

        /* JADX INFO: renamed from: д043404340434д0434д, reason: contains not printable characters */
        public static int m33850434043404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: д0434д0434д0434д, reason: contains not printable characters */
        public static int m3386043404340434() {
            return 0;
        }

        /* JADX INFO: renamed from: дд04340434д0434д, reason: contains not printable characters */
        public static int m3387043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: ддд0434д0434д, reason: contains not printable characters */
        public static int m338804340434() {
            return 6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            CharSequence charSequenceM33890429042904290429 = m33890429042904290429((JsonElement) obj);
            if (((m338804340434() + m3387043404340434()) * m338804340434()) % m33850434043404340434() != m3386043404340434()) {
                int iM338804340434 = m338804340434();
                int iM3387043404340434 = (iM338804340434 * (m3387043404340434() + iM338804340434)) % m33850434043404340434();
            }
            return charSequenceM33890429042904290429;
        }

        /* JADX INFO: renamed from: Щ042904290429Щ0429Щ, reason: contains not printable characters */
        public final CharSequence m33890429042904290429(JsonElement jsonElement) {
            Intrinsics.checkNotNullParameter(jsonElement, "it");
            int iM338804340434 = ((m338804340434() + m3387043404340434()) * m338804340434()) % m33850434043404340434();
            int iM338804340435 = m338804340434();
            int iM3387043404340434 = (iM338804340435 * (m3387043404340434() + iM338804340435)) % m33850434043404340434();
            m3386043404340434();
            String asString = jsonElement.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "it.asString");
            int iM338804340436 = ((m338804340434() + m3387043404340434()) * m338804340434()) % m33850434043404340434();
            m3386043404340434();
            return asString;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξψψξξξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {591}, m = "whiteBoxReadItem", n = {"this"}, s = {"L$0"})
    public static final class C0365 extends ContinuationImpl {

        /* JADX INFO: renamed from: с0441ссс04410441, reason: contains not printable characters */
        public Object f1490044104410441;

        /* JADX INFO: renamed from: сс0441сс04410441, reason: contains not printable characters */
        public /* synthetic */ Object f1491044104410441;

        /* JADX INFO: renamed from: ссс0441с04410441, reason: contains not printable characters */
        public int f1492044104410441;

        public C0365(Continuation<? super C0365> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: д04340434ддд0434, reason: contains not printable characters */
        public static int m3390043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: д0434д0434дд0434, reason: contains not printable characters */
        public static int m3391043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд04340434дд0434, reason: contains not printable characters */
        public static int m3392043404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: ддд0434дд0434, reason: contains not printable characters */
        public static int m339304340434() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            int iM3390043404340434 = m3390043404340434();
            int iM3391043404340434 = (iM3390043404340434 * (m3391043404340434() + iM3390043404340434)) % m3392043404340434();
            this.f1491044104410441 = obj;
            int iM3390043404340435 = m3390043404340434();
            int iM3391043404340435 = (iM3390043404340435 * (m3391043404340434() + iM3390043404340435)) % m3392043404340434();
            int iM3390043404340436 = ((m3390043404340434() + m3391043404340434()) * m3390043404340434()) % m3392043404340434();
            m339304340434();
            this.f1492044104410441 |= Integer.MIN_VALUE;
            return C0356.this.m3361046B046B(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξψψξψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {107}, m = "generateRegistration", n = {"this"}, s = {"L$0"})
    public static final class C0366 extends ContinuationImpl {

        /* JADX INFO: renamed from: с04410441сссс, reason: contains not printable characters */
        public Object f149304410441;

        /* JADX INFO: renamed from: сс04410441ссс, reason: contains not printable characters */
        public int f149504410441;

        /* JADX INFO: renamed from: ссс0441ссс, reason: contains not printable characters */
        public /* synthetic */ Object f14960441;

        public C0366(Continuation<? super C0366> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х04450445х0445х0445, reason: contains not printable characters */
        public static int m33940445044504450445() {
            return 57;
        }

        /* JADX INFO: renamed from: х0445х04450445х0445, reason: contains not printable characters */
        public static int m33950445044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: хх044504450445х0445, reason: contains not printable characters */
        public static int m33960445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: ххх04450445х0445, reason: contains not printable characters */
        public static int m3397044504450445() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                    int iM33940445044504450445 = ((m33940445044504450445() + m33950445044504450445()) * m33940445044504450445()) % m33960445044504450445();
                    m3397044504450445();
                } catch (Exception unused) {
                    this.f14960441 = obj;
                    int iM33940445044504450446 = ((m33940445044504450445() + m33950445044504450445()) * m33940445044504450445()) % m33960445044504450445();
                    m3397044504450445();
                    this.f149504410441 |= Integer.MIN_VALUE;
                    return C0356.this.m33420429042904290429(null, null, this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξψψψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;", "result", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0367 extends Lambda implements Function1<InterfaceC0064, MalwareLog> {

        /* JADX INFO: renamed from: с04410441с04410441с, reason: contains not printable characters */
        public static final C0367 f14970441044104410441;

        static {
            C0367 c0367 = new C0367();
            if (((m34010434() + m339904340434()) * m34010434()) % m340004340434() != m3398043404340434()) {
                int iM34010434 = m34010434();
                int iM339904340434 = (iM34010434 * (m339904340434() + iM34010434)) % m340004340434();
            }
            f14970441044104410441 = c0367;
        }

        public C0367() {
            super(1);
        }

        /* JADX INFO: renamed from: д04340434д0434дд, reason: contains not printable characters */
        public static int m3398043404340434() {
            return 0;
        }

        /* JADX INFO: renamed from: д0434дд0434дд, reason: contains not printable characters */
        public static int m339904340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд0434д0434дд, reason: contains not printable characters */
        public static int m340004340434() {
            return 2;
        }

        /* JADX INFO: renamed from: дддд0434дд, reason: contains not printable characters */
        public static int m34010434() {
            return 41;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM34010434 = m34010434();
            int iM339904340434 = (iM34010434 * (m339904340434() + iM34010434)) % m340004340434();
            if (((m34010434() + m339904340434()) * m34010434()) % m340004340434() != m3398043404340434()) {
                int iM34010435 = m34010434();
                int iM339904340435 = (iM34010435 * (m339904340434() + iM34010435)) % m340004340434();
            }
            return m3402042904290429((InterfaceC0064) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: renamed from: Щ0429Щ0429Щ0429Щ, reason: contains not printable characters */
        public final MalwareLog m3402042904290429(InterfaceC0064 interfaceC0064) throws InMobileException, InMobileFailedException {
            Intrinsics.checkNotNullParameter(interfaceC0064, "result");
            if (!(interfaceC0064 instanceof C0088)) {
                throw new InMobileFailedException("SIGFILE_CORRUPT", "Malware signature file is corrupt");
            }
            int iM34010434 = m34010434();
            int iM339904340434 = (iM34010434 * (m339904340434() + iM34010434)) % m340004340434();
            int iM34010435 = m34010434();
            int iM34010436 = ((m34010434() + m339904340434()) * m34010434()) % m340004340434();
            m3398043404340434();
            int iM339904340435 = (iM34010435 * (m339904340434() + iM34010435)) % m340004340434();
            throw ((C0088) interfaceC0064).m2082042304230423();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψξψψψψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/inmobile/sse/core/api/ApiCore$Companion;", "", "()V", "SENTINEL_READ", "", "VERSION_REGEX", "Lkotlin/text/Regex;", "disclosureMap", "", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "getDisclosureMap$sse_stNormalRelease", "()Ljava/util/Map;", "setDisclosureMap$sse_stNormalRelease", "(Ljava/util/Map;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0368 {

        /* JADX INFO: renamed from: х04450445х0445хх, reason: contains not printable characters */
        public static int f1498044504450445 = 71;

        /* JADX INFO: renamed from: х0445х04450445хх, reason: contains not printable characters */
        public static int f1499044504450445 = 2;

        /* JADX INFO: renamed from: ххх04450445хх, reason: contains not printable characters */
        public static int f150004450445 = 1;

        private C0368() {
        }

        public /* synthetic */ C0368(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: х0445044504450445хх, reason: contains not printable characters */
        public static int m34030445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: хх044504450445хх, reason: contains not printable characters */
        public static int m3404044504450445() {
            return 94;
        }

        /* JADX INFO: renamed from: ЩЩЩЩЩ0429Щ, reason: contains not printable characters */
        public final Map<MMEConstants.DISCLOSURES, Boolean> m34050429() {
            int i = f1498044504450445;
            if ((i * (f150004450445 + i)) % m34030445044504450445() != 0) {
                f1498044504450445 = 20;
                f150004450445 = 22;
            }
            int i2 = f1498044504450445;
            if ((i2 * (f150004450445 + i2)) % f1499044504450445 != 0) {
                f1498044504450445 = m3404044504450445();
                f150004450445 = m3404044504450445();
            }
            return C0356.m3324042904290429();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξξξψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/core/api/ApiCore$getListVersion$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "Lcom/inmobile/sse/models/ModelVersion;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0369 extends TypeToken<Map<Integer, ModelVersion>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξξψξξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {129, 131, 132}, m = "upgrade", n = {"this", "accountGuid", "serverKeysMessage", "applicationId", "advertisingId", "deviceToken", "this", "deviceToken"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1"})
    public static final class C0370 extends ContinuationImpl {

        /* JADX INFO: renamed from: с04410441044104410441с, reason: contains not printable characters */
        public Object f150104410441044104410441;

        /* JADX INFO: renamed from: с044104410441сс0441, reason: contains not printable characters */
        public int f15020441044104410441;

        /* JADX INFO: renamed from: с04410441ссс0441, reason: contains not printable characters */
        public Object f1503044104410441;

        /* JADX INFO: renamed from: с0441с0441сс0441, reason: contains not printable characters */
        public /* synthetic */ Object f1504044104410441;

        /* JADX INFO: renamed from: с0441сссс0441, reason: contains not printable characters */
        public Object f150504410441;

        /* JADX INFO: renamed from: сс0441ссс0441, reason: contains not printable characters */
        public Object f150704410441;

        /* JADX INFO: renamed from: ссс0441сс0441, reason: contains not printable characters */
        public Object f150804410441;

        /* JADX INFO: renamed from: сссссс0441, reason: contains not printable characters */
        public Object f15090441;

        public C0370(Continuation<? super C0370> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: д0434дд04340434д, reason: contains not printable characters */
        public static int m3406043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд0434д04340434д, reason: contains not printable characters */
        public static int m3407043404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: дддд04340434д, reason: contains not printable characters */
        public static int m340804340434() {
            return 10;
        }

        public final Object invokeSuspend(Object obj) {
            this.f1504044104410441 = obj;
            int i = this.f15020441044104410441 | Integer.MIN_VALUE;
            int iM340804340434 = m340804340434();
            int iM3406043404340434 = (iM340804340434 * (m3406043404340434() + iM340804340434)) % m3407043404340434();
            this.f15020441044104410441 = i;
            int iM340804340435 = m340804340434();
            int iM3406043404340435 = (iM340804340435 * (m3406043404340434() + iM340804340435)) % m3407043404340434();
            return C0356.this.m3363046B(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξξψψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0, 0, 0, 0, 0, 0, 1}, l = {194, 196}, m = "generateLogPayload", n = {"this", "customLog", "transactionId", "logConfig", "selectedLogsDisabled", "snapshots", "includeAndroidMessageDigest", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0"})
    public static final class C0371 extends ContinuationImpl {

        /* JADX INFO: renamed from: Р042004200420Р04200420, reason: contains not printable characters */
        public Object f151004200420042004200420;

        /* JADX INFO: renamed from: Р04200420РР04200420, reason: contains not printable characters */
        public Object f15120420042004200420;

        /* JADX INFO: renamed from: Р0420Р0420Р04200420, reason: contains not printable characters */
        public Object f15130420042004200420;

        /* JADX INFO: renamed from: Р0420РР042004200420, reason: contains not printable characters */
        public boolean f15140420042004200420;

        /* JADX INFO: renamed from: РР04200420Р04200420, reason: contains not printable characters */
        public Object f15150420042004200420;

        /* JADX INFO: renamed from: РР0420Р042004200420, reason: contains not printable characters */
        public /* synthetic */ Object f15160420042004200420;

        /* JADX INFO: renamed from: РРР0420042004200420, reason: contains not printable characters */
        public int f15170420042004200420;

        /* JADX INFO: renamed from: РРР0420Р04200420, reason: contains not printable characters */
        public Object f1518042004200420;

        /* JADX INFO: renamed from: РРРР042004200420, reason: contains not printable characters */
        public Object f1519042004200420;

        public C0371(Continuation<? super C0371> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х04450445ххх0445, reason: contains not printable characters */
        public static int m3409044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: х0445хххх0445, reason: contains not printable characters */
        public static int m341004450445() {
            return 72;
        }

        /* JADX INFO: renamed from: хх0445ххх0445, reason: contains not printable characters */
        public static int m341104450445() {
            return 1;
        }

        /* JADX INFO: renamed from: ххх0445хх0445, reason: contains not printable characters */
        public static int m341204450445() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f15160420042004200420 = obj;
            this.f15170420042004200420 |= Integer.MIN_VALUE;
            C0356 c0356 = C0356.this;
            int iM341004450445 = ((m341004450445() + m341104450445()) * m341004450445()) % m3409044504450445();
            m341204450445();
            int iM341004450446 = m341004450445();
            int iM341104450445 = (iM341004450446 * (m341104450445() + iM341004450446)) % m3409044504450445();
            int iM341004450447 = m341004450445();
            int iM341104450446 = (iM341004450447 * (m341104450445() + iM341004450447)) % m3409044504450445();
            return c0356.m335604290429(null, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξψξξξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0, 0}, l = {572}, m = "whiteBoxUpdateItem", n = {"this", "data"}, s = {"L$0", "L$1"})
    public static final class C0372 extends ContinuationImpl {

        /* JADX INFO: renamed from: с044104410441с04410441, reason: contains not printable characters */
        public /* synthetic */ Object f152004410441044104410441;

        /* JADX INFO: renamed from: с0441с0441с04410441, reason: contains not printable characters */
        public Object f15210441044104410441;

        /* JADX INFO: renamed from: с0441сс044104410441, reason: contains not printable characters */
        public int f15220441044104410441;

        /* JADX INFO: renamed from: сс04410441с04410441, reason: contains not printable characters */
        public Object f15230441044104410441;

        public C0372(Continuation<? super C0372> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: д043404340434дд0434, reason: contains not printable characters */
        public static int m34130434043404340434() {
            return 77;
        }

        /* JADX INFO: renamed from: д0434дд0434д0434, reason: contains not printable characters */
        public static int m3414043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд0434д0434д0434, reason: contains not printable characters */
        public static int m3415043404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: дддд0434д0434, reason: contains not printable characters */
        public static int m341604340434() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f152004410441044104410441 = obj;
            this.f15220441044104410441 |= Integer.MIN_VALUE;
            C0356 c0356 = C0356.this;
            int iM34130434043404340434 = ((m34130434043404340434() + m3414043404340434()) * m34130434043404340434()) % m3415043404340434();
            m341604340434();
            int iM34130434043404340435 = m34130434043404340434();
            int iM34130434043404340436 = ((m34130434043404340434() + m3414043404340434()) * m34130434043404340434()) % m3415043404340434();
            m341604340434();
            int iM3414043404340434 = (iM34130434043404340435 * (m3414043404340434() + iM34130434043404340435)) % m3415043404340434();
            return c0356.m3362046B046B(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξψψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$getRootDetectionState$2", f = "ApiCore.kt", i = {}, l = {330}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0373 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: с0441с044104410441с, reason: contains not printable characters */
        public final /* synthetic */ boolean f15250441044104410441;

        /* JADX INFO: renamed from: ссс044104410441с, reason: contains not printable characters */
        public int f1526044104410441;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0373(boolean z, Continuation<? super C0373> continuation) {
            super(2, continuation);
            this.f15250441044104410441 = z;
        }

        /* JADX INFO: renamed from: д0434043404340434дд, reason: contains not printable characters */
        public static int m34170434043404340434() {
            return 0;
        }

        /* JADX INFO: renamed from: д0434д04340434дд, reason: contains not printable characters */
        public static int m3418043404340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд043404340434дд, reason: contains not printable characters */
        public static int m3419043404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: ддд04340434дд, reason: contains not printable characters */
        public static int m342004340434() {
            return 23;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0373 c0373 = new C0373(this.f15250441044104410441, continuation);
            int iM342004340434 = m342004340434();
            int iM3418043404340434 = (iM342004340434 * (m3418043404340434() + iM342004340434)) % m3419043404340434();
            return c0373;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM342004340434 = m342004340434();
            int iM3418043404340434 = (iM342004340434 * (m3418043404340434() + iM342004340434)) % m3419043404340434();
            try {
                throw null;
            } catch (Exception unused) {
                int i = 0;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused2) {
                        return m3421042904290429((CoroutineScope) obj, (Continuation) obj2);
                    }
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1526044104410441;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM342004340434 = ((m342004340434() + m3418043404340434()) * m342004340434()) % m3419043404340434();
                m34170434043404340434();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0459 c0459 = C0459.f1880047804780478;
            boolean z = this.f15250441044104410441;
            int iM342004340435 = ((m342004340434() + m3418043404340434()) * m342004340434()) % m3419043404340434();
            m34170434043404340434();
            this.f1526044104410441 = 1;
            Object objM3831047204720472 = c0459.m3831047204720472(z, this);
            if (objM3831047204720472 != coroutine_suspended) {
                return objM3831047204720472;
            }
            int iM342004340436 = m342004340434();
            int iM3418043404340434 = (iM342004340436 * (m3418043404340434() + iM342004340436)) % m3419043404340434();
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ЩЩ04290429Щ0429Щ, reason: contains not printable characters */
        public final Object m3421042904290429(CoroutineScope coroutineScope, Continuation<? super RootLog> continuation) {
            C0373 c0373Create = create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            if (((m342004340434() + m3418043404340434()) * m342004340434()) % m3419043404340434() != m34170434043404340434()) {
                int iM342004340434 = m342004340434();
                int iM342004340435 = ((m342004340434() + m3418043404340434()) * m342004340434()) % m3419043404340434();
                m34170434043404340434();
                int iM3418043404340434 = (iM342004340434 * (m3418043404340434() + iM342004340434)) % m3419043404340434();
            }
            return c0373Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψξψψψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {701}, m = "generateCustomerResponsePayload", n = {"this"}, s = {"L$0"})
    public static final class C0374 extends ContinuationImpl {

        /* JADX INFO: renamed from: Р042004200420РР0420, reason: contains not printable characters */
        public Object f15270420042004200420;

        /* JADX INFO: renamed from: РР0420Р0420Р0420, reason: contains not printable characters */
        public int f1529042004200420;

        /* JADX INFO: renamed from: РРРР0420Р0420, reason: contains not printable characters */
        public /* synthetic */ Object f153004200420;

        public C0374(Continuation<? super C0374> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х044504450445х0445х, reason: contains not printable characters */
        public static int m34220445044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: х0445х0445х0445х, reason: contains not printable characters */
        public static int m3423044504450445() {
            return 13;
        }

        /* JADX INFO: renamed from: хх04450445х0445х, reason: contains not printable characters */
        public static int m3424044504450445() {
            return 0;
        }

        /* JADX INFO: renamed from: хххх04450445х, reason: contains not printable characters */
        public static int m342504450445() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            int iM3423044504450445 = m3423044504450445();
            int iM34220445044504450445 = (iM3423044504450445 * (m34220445044504450445() + iM3423044504450445)) % m342504450445();
            this.f153004200420 = obj;
            this.f1529042004200420 |= Integer.MIN_VALUE;
            C0356 c0356 = C0356.this;
            int iM3423044504450446 = ((m3423044504450445() + m34220445044504450445()) * m3423044504450445()) % m342504450445();
            m3424044504450445();
            int iM3423044504450447 = ((m3423044504450445() + m34220445044504450445()) * m3423044504450445()) % m342504450445();
            m3424044504450445();
            return c0356.m33590429(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξξψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {676}, m = "generateUpdateDeviceTokenPayload", n = {"this"}, s = {"L$0"})
    public static final class C0375 extends ContinuationImpl {

        /* JADX INFO: renamed from: с0441044104410441сс, reason: contains not printable characters */
        public Object f15310441044104410441;

        /* JADX INFO: renamed from: сс0441сс0441с, reason: contains not printable characters */
        public int f153304410441;

        /* JADX INFO: renamed from: ссссс0441с, reason: contains not printable characters */
        public /* synthetic */ Object f15340441;

        public C0375(Continuation<? super C0375> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х044504450445х04450445, reason: contains not printable characters */
        public static int m342604450445044504450445() {
            return 45;
        }

        /* JADX INFO: renamed from: х0445хх044504450445, reason: contains not printable characters */
        public static int m34270445044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: хх0445х044504450445, reason: contains not printable characters */
        public static int m34280445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: хххх044504450445, reason: contains not printable characters */
        public static int m3429044504450445() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f15340441 = obj;
            int iM342604450445044504450445 = ((m342604450445044504450445() + m34270445044504450445()) * m342604450445044504450445()) % m34280445044504450445();
            m3429044504450445();
            this.f153304410441 |= Integer.MIN_VALUE;
            C0356 c0356 = C0356.this;
            int iM342604450445044504450446 = ((m342604450445044504450445() + m34270445044504450445()) * m342604450445044504450445()) % m34280445044504450445();
            m3429044504450445();
            return c0356.m33430429042904290429(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξψξξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/ApiCore$handlePayload$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/HashMap;", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0376 extends TypeToken<HashMap<String, String>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξψψξ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore$generateListRequestPayload$2", f = "ApiCore.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0377 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Р0420042004200420Р0420, reason: contains not printable characters */
        public int f153504200420042004200420;

        /* JADX INFO: renamed from: Р0420РРР04200420, reason: contains not printable characters */
        public final /* synthetic */ C0356 f1536042004200420;

        /* JADX INFO: renamed from: РР0420РР04200420, reason: contains not printable characters */
        public final /* synthetic */ String f1537042004200420;

        /* JADX INFO: renamed from: РРРРР04200420, reason: contains not printable characters */
        public final /* synthetic */ List<String> f153804200420;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψξψψξ$ψξψξψψξ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/ApiCore$generateListRequestPayload$2$1$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0378 extends TypeToken<List<String>> {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0377(List<String> list, C0356 c0356, String str, Continuation<? super C0377> continuation) {
            super(2, continuation);
            this.f153804200420 = list;
            this.f1536042004200420 = c0356;
            this.f1537042004200420 = str;
        }

        /* JADX INFO: renamed from: х04450445044504450445х, reason: contains not printable characters */
        public static int m343004450445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: х0445х044504450445х, reason: contains not printable characters */
        public static int m34310445044504450445() {
            return 99;
        }

        /* JADX INFO: renamed from: хх0445044504450445х, reason: contains not printable characters */
        public static int m34320445044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: хххххх0445, reason: contains not printable characters */
        public static int m34330445() {
            return 0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0377 c0377 = new C0377(this.f153804200420, this.f1536042004200420, this.f1537042004200420, continuation);
            int iM34310445044504450445 = ((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445();
            m34330445();
            return c0377;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation<? super byte[]> continuation = (Continuation) obj2;
            if (((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445() != m34330445()) {
                int iM34310445044504450445 = ((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445();
                m34330445();
                int iM34310445044504450446 = ((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445();
                m34330445();
            }
            return m3434042904290429(coroutineScope, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f153504200420042004200420;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> mutableList = CollectionsKt.toMutableList(this.f153804200420);
                String strM30570467046704670467 = C0303.m30570467046704670467(C0356.m3331042904290429(this.f1536042004200420), EnumC0279.f1080041C041C041C, "disabledLogs", null, 4, null);
                if (strM30570467046704670467 != null) {
                    C0356 c0356 = this.f1536042004200420;
                    Type type = new C0378().getType();
                    C0487 c0487M33230429042904290429 = C0356.m33230429042904290429(c0356);
                    Intrinsics.checkNotNullExpressionValue(type, "typeToken");
                    int iM34310445044504450445 = ((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445();
                    m34330445();
                    List list = (List) c0487M33230429042904290429.m4001042404240424(strM30570467046704670467, type);
                    if (list.contains("root_check_logs")) {
                        int iM34310445044504450446 = m34310445044504450445();
                        int iM34320445044504450445 = (iM34310445044504450446 * (m34320445044504450445() + iM34310445044504450446)) % m343004450445044504450445();
                        mutableList.remove("ROOT_SIG");
                    }
                    if (list.contains("malware_info_logs")) {
                        mutableList.remove("MW_SIG");
                    }
                }
                C0259 c0259M3328042904290429 = C0356.m3328042904290429(this.f1536042004200420);
                String str = this.f1537042004200420;
                this.f153504200420042004200420 = 1;
                obj = c0259M3328042904290429.m284204640464046404640464(mutableList, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            int iM34310445044504450447 = ((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445();
            m34330445();
            byte[] bytes = C0356.m33230429042904290429(this.f1536042004200420).m40000424042404240424((Payload) obj).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }

        /* JADX INFO: renamed from: Щ04290429ЩЩ0429Щ, reason: contains not printable characters */
        public final Object m3434042904290429(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            C0377 c0377Create = create(coroutineScope, continuation);
            int iM34310445044504450445 = m34310445044504450445();
            int iM34320445044504450445 = (iM34310445044504450445 * (m34320445044504450445() + iM34310445044504450445)) % m343004450445044504450445();
            Object objInvokeSuspend = c0377Create.invokeSuspend(Unit.INSTANCE);
            if (((m34310445044504450445() + m34320445044504450445()) * m34310445044504450445()) % m343004450445044504450445() != m34330445()) {
                int iM34310445044504450446 = m34310445044504450445();
                int iM34320445044504450446 = (iM34310445044504450446 * (m34320445044504450445() + iM34310445044504450446)) % m343004450445044504450445();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψψξξξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {617}, m = "whiteBoxDestroyItem", n = {"this"}, s = {"L$0"})
    public static final class C0379 extends ContinuationImpl {

        /* JADX INFO: renamed from: с0441с04410441с0441, reason: contains not printable characters */
        public Object f15400441044104410441;

        /* JADX INFO: renamed from: сс044104410441с0441, reason: contains not printable characters */
        public /* synthetic */ Object f15410441044104410441;

        /* JADX INFO: renamed from: ссссс04410441, reason: contains not printable characters */
        public int f154204410441;

        public C0379(Continuation<? super C0379> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: д0434дддд0434, reason: contains not printable characters */
        public static int m343504340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд0434ддд0434, reason: contains not printable characters */
        public static int m343604340434() {
            return 2;
        }

        /* JADX INFO: renamed from: дддддд0434, reason: contains not printable characters */
        public static int m34370434() {
            return 92;
        }

        public final Object invokeSuspend(Object obj) {
            this.f15410441044104410441 = obj;
            this.f154204410441 |= Integer.MIN_VALUE;
            int iM34370434 = m34370434();
            int iM343504340434 = (iM34370434 * (m343504340434() + iM34370434)) % m343604340434();
            C0356 c0356 = C0356.this;
            int iM34370435 = m34370434();
            int iM343504340435 = (iM34370435 * (m343504340434() + iM34370435)) % m343604340434();
            return c0356.m3364046B(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψψξψξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {0}, l = {682}, m = "generatePendingMessagesRequest", n = {"this"}, s = {"L$0"})
    public static final class C0380 extends ContinuationImpl {

        /* JADX INFO: renamed from: Р0420Р0420042004200420, reason: contains not printable characters */
        public Object f154304200420042004200420;

        /* JADX INFO: renamed from: РР04200420042004200420, reason: contains not printable characters */
        public /* synthetic */ Object f154404200420042004200420;

        /* JADX INFO: renamed from: сс0441сссс, reason: contains not printable characters */
        public int f15460441;

        public C0380(Continuation<? super C0380> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: х044504450445хх0445, reason: contains not printable characters */
        public static int m34380445044504450445() {
            return 2;
        }

        /* JADX INFO: renamed from: х0445х0445хх0445, reason: contains not printable characters */
        public static int m3439044504450445() {
            return 39;
        }

        /* JADX INFO: renamed from: хх04450445хх0445, reason: contains not printable characters */
        public static int m3440044504450445() {
            return 1;
        }

        /* JADX INFO: renamed from: хххх0445х0445, reason: contains not printable characters */
        public static int m344104450445() {
            return 0;
        }

        public final Object invokeSuspend(Object obj) {
            this.f154404200420042004200420 = obj;
            int iM3439044504450445 = ((m3439044504450445() + m3440044504450445()) * m3439044504450445()) % m34380445044504450445();
            m344104450445();
            this.f15460441 |= Integer.MIN_VALUE;
            return C0356.this.m3348042904290429(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ψψψψψψξ$ψψψψψξξ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.core.api.ApiCore", f = "ApiCore.kt", i = {}, l = {307}, m = "getMalwareDetectionState", n = {}, s = {})
    public static final class C0381 extends ContinuationImpl {

        /* JADX INFO: renamed from: сс0441с04410441с, reason: contains not printable characters */
        public int f1548044104410441;

        /* JADX INFO: renamed from: сссс04410441с, reason: contains not printable characters */
        public /* synthetic */ Object f154904410441;

        public C0381(Continuation<? super C0381> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: д043404340434ддд, reason: contains not printable characters */
        public static int m3442043404340434() {
            return 0;
        }

        /* JADX INFO: renamed from: д0434д0434ддд, reason: contains not printable characters */
        public static int m344304340434() {
            return 1;
        }

        /* JADX INFO: renamed from: дд04340434ддд, reason: contains not printable characters */
        public static int m344404340434() {
            return 2;
        }

        /* JADX INFO: renamed from: ддд0434ддд, reason: contains not printable characters */
        public static int m34450434() {
            return 79;
        }

        public final Object invokeSuspend(Object obj) {
            int iM34450434 = m34450434();
            if ((iM34450434 * (m344304340434() + iM34450434)) % m344404340434() != 0) {
                int iM34450435 = ((m34450434() + m344304340434()) * m34450434()) % m344404340434();
                m3442043404340434();
            }
            this.f154904410441 = obj;
            this.f1548044104410441 |= Integer.MIN_VALUE;
            C0356 c0356 = C0356.this;
            int iM34450436 = ((m34450434() + m344304340434()) * m34450434()) % m344404340434();
            m3442043404340434();
            return c0356.m334004290429042904290429(this);
        }
    }

    static {
        int i = f1461043604360436;
        if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
            f1461043604360436 = 88;
            f1462043604360436 = m33360436043604360436();
        }
        f1458042004200420 = new byte[0];
    }

    public C0356(C0259 c0259, C0487 c0487, C0303 c0303, C0089 c0089, C0281 c0281, C0329 c0329) {
        Intrinsics.checkNotNullParameter(c0259, "opaqueObjectCore");
        Intrinsics.checkNotNullParameter(c0487, "serializer");
        Intrinsics.checkNotNullParameter(c0303, "storage");
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        Intrinsics.checkNotNullParameter(c0281, "entitlementsService");
        Intrinsics.checkNotNullParameter(c0329, "stateManager");
        this.f14670420042004200420 = c0259;
        this.f146404200420042004200420 = c0487;
        this.f14690420 = c0303;
        this.f146604200420 = c0089;
        this.f146804200420 = c0281;
        this.f1465042004200420 = c0329;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Щ04290429Щ042904290429, reason: contains not printable characters */
    private final void m332204290429042904290429() throws InMobileFailedException {
        if (m3333042904290429(this, EnumC0311.f1220042B042B, false, 2, null)) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f1461043604360436 = m33360436043604360436();
                if (m3333042904290429(this, EnumC0311.f1221042B042B, false, 2, null)) {
                    return;
                }
                InMobileFailedException inMobileFailedException = new InMobileFailedException("SDK_LICENSE: INMOBILE_NOT_PROVISIONED", "InMobile or InAuthenticate entitlement missing");
                if (((f1461043604360436 + m333704360436043604360436()) * f1461043604360436) % f1463043604360436 != f1462043604360436) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = 36;
                }
                throw inMobileFailedException;
            }
        }
    }

    /* JADX INFO: renamed from: Щ04290429Щ04290429Щ, reason: contains not printable characters */
    public static final /* synthetic */ C0487 m33230429042904290429(C0356 c0356) {
        int i = f1461043604360436;
        int i2 = f14600436043604360436;
        int i3 = (i + i2) * i;
        int i4 = f1463043604360436;
        if (((i + i2) * i) % i4 != f1462043604360436) {
            if ((i * (i2 + i)) % i4 != 0) {
                f1461043604360436 = 51;
                f1462043604360436 = m33360436043604360436();
            }
            f1461043604360436 = 39;
            f1462043604360436 = 41;
        }
        if (i3 % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 55;
            f1462043604360436 = 67;
        }
        return c0356.f146404200420042004200420;
    }

    /* JADX INFO: renamed from: Щ0429ЩЩ04290429Щ, reason: contains not printable characters */
    public static final /* synthetic */ Map m3324042904290429() {
        Map<MMEConstants.DISCLOSURES, Boolean> map = f1457042004200420;
        int i = f1461043604360436;
        int i2 = f14600436043604360436;
        int i3 = i + i2;
        int i4 = f1463043604360436;
        if (((i + i2) * i) % i4 != f1462043604360436) {
            f1461043604360436 = 67;
            f1462043604360436 = 35;
        }
        int i5 = (i3 * i) % i4;
        int i6 = f1462043604360436;
        if (i5 != i6) {
            int i7 = f1461043604360436;
            if (((i2 + i7) * i7) % i4 != i6) {
                f1461043604360436 = 22;
                f1462043604360436 = 55;
            }
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = 66;
        }
        return map;
    }

    /* JADX INFO: renamed from: Щ0429ЩЩЩ04290429, reason: contains not printable characters */
    private final Map<String, String> m3325042904290429(Response.Obj obj) {
        String strReplace$default;
        String strM3077046704670467;
        Map additions;
        Map additions2;
        List<MalwareCategory> additions3;
        Map deletions;
        Map deletions2;
        List<MalwareCategory> deletions3;
        ArrayList arrayList;
        C0487 c0487 = this.f146404200420042004200420;
        String string = obj.getData().toString();
        Intrinsics.checkNotNullExpressionValue(string, "obj.data.toString()");
        DeltaResponse deltaResponse = (DeltaResponse) c0487.m4001042404240424(string, DeltaResponse.class);
        String type = deltaResponse.getType();
        if (type == null || (strReplace$default = StringsKt.replace$default(type, "malwareV2", "malware", false, 4, (Object) null)) == null) {
            strReplace$default = "malware";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(strReplace$default, deltaResponse.getCurrentVersion())});
        if (Intrinsics.areEqual(deltaResponse.getPreviousVersion(), deltaResponse.getCurrentVersion()) || (strM3077046704670467 = this.f14690420.m3077046704670467("mwSigList")) == null) {
            return mapMutableMapOf;
        }
        MalwareSigFile malwareSigFile = (MalwareSigFile) this.f146404200420042004200420.m4001042404240424(strM3077046704670467, MalwareSigFile.class);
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
                    malwareSigFile.getMalwareMap().put(malwareCategory.getName(), CollectionsKt.toMutableList(arrayList));
                    int i = f1461043604360436;
                    if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
                        f1461043604360436 = m33360436043604360436();
                        f1462043604360436 = m33360436043604360436();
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
                        malwareSigFile.getMalwareMap().put(entry.getKey(), CollectionsKt.toMutableList(list2));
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
                        int i2 = f1461043604360436;
                        if ((i2 * (f14600436043604360436 + i2)) % f1463043604360436 != 0) {
                            f1461043604360436 = m33360436043604360436();
                            f1462043604360436 = 43;
                        }
                        malwareSigFile.getMalwareMap().remove(entry2.getKey());
                        int i3 = f1461043604360436;
                        if (((f14600436043604360436 + i3) * i3) % m33380436043604360436() != f1462043604360436) {
                            f1461043604360436 = m33360436043604360436();
                            f1462043604360436 = 30;
                        }
                    } else {
                        int i4 = f1461043604360436;
                        if ((i4 * (f14600436043604360436 + i4)) % f1463043604360436 != 0) {
                            f1461043604360436 = 10;
                            f1462043604360436 = 98;
                        }
                        malwareSigFile.getMalwareMap().put(entry2.getKey(), CollectionsKt.toMutableList(list3));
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
                        int i5 = f1461043604360436;
                        if (((f14600436043604360436 + i5) * i5) % f1463043604360436 != f1462043604360436) {
                            f1461043604360436 = m33360436043604360436();
                            f1462043604360436 = m33360436043604360436();
                        }
                        List list5 = (List) malwareSigFile.getMalwareMap().get(malwareCategory2.getName());
                        if (list5 != null) {
                            list5.add(malwareCategory2);
                        }
                    }
                } else {
                    malwareSigFile.getMalwareMap().put(malwareCategory2.getName(), CollectionsKt.mutableListOf(new MalwareCategory[]{malwareCategory2}));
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
                                                int i6 = f1461043604360436;
                                                if ((i6 * (f14600436043604360436 + i6)) % f1463043604360436 != 0) {
                                                    f1461043604360436 = 30;
                                                    f1462043604360436 = 37;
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
                    malwareSigFile.getMalwareMap().put(entry3.getKey(), CollectionsKt.mutableListOf(new MalwareCategory[]{malwareCategory3}));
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
                                        int i7 = f1461043604360436;
                                        if ((i7 * (f14600436043604360436 + i7)) % f1463043604360436 != 0) {
                                            f1461043604360436 = 55;
                                            f1462043604360436 = 45;
                                        }
                                        Iterator it4 = dexSigList$sse_stNormalRelease.iterator();
                                        while (true) {
                                            if (((f1461043604360436 + m333704360436043604360436()) * f1461043604360436) % f1463043604360436 != m333504360436043604360436()) {
                                                f1461043604360436 = 38;
                                                f1462043604360436 = 38;
                                            }
                                            if (it4.hasNext()) {
                                                Object next = it4.next();
                                                int i8 = f1461043604360436;
                                                if (((f14600436043604360436 + i8) * i8) % f1463043604360436 != f1462043604360436) {
                                                    f1461043604360436 = 15;
                                                    f1462043604360436 = 98;
                                                }
                                                boolean zContains = ((List) entry4.getValue()).contains((String) next);
                                                int i9 = f1461043604360436;
                                                if ((i9 * (f14600436043604360436 + i9)) % f1463043604360436 != 0) {
                                                    f1461043604360436 = 16;
                                                    f1462043604360436 = m33360436043604360436();
                                                }
                                                if (zContains) {
                                                    int i10 = f1461043604360436;
                                                    if ((i10 * (f14600436043604360436 + i10)) % f1463043604360436 != 0) {
                                                        f1461043604360436 = m33360436043604360436();
                                                        f1462043604360436 = m33360436043604360436();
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
                        int i11 = f1461043604360436;
                        if (((f14600436043604360436 + i11) * i11) % f1463043604360436 != f1462043604360436) {
                            f1461043604360436 = 0;
                            f1462043604360436 = m33360436043604360436();
                        }
                        List list11 = (List) malwareSigFile.getMalwareMap().get(entry4.getKey());
                        if (list11 != null) {
                            list11.add(malwareCategory4);
                        }
                    }
                } else {
                    malwareSigFile.getMalwareMap().put(entry4.getKey(), CollectionsKt.mutableListOf(new MalwareCategory[]{malwareCategory4}));
                }
            }
        }
        malwareSigFile.setVersion(deltaResponse.getCurrentVersion());
        this.f14690420.m3070046704670467("mwSigList", this.f146404200420042004200420.m40000424042404240424(malwareSigFile));
        this.f14690420.m307604670467("mwSigListVersion", malwareSigFile.getVersion());
        return mapMutableMapOf;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: ЩЩ04290429042904290429, reason: contains not printable characters */
    private final void m332604290429042904290429(SignatureData signatureData) {
        String strM40000424042404240424;
        String strM40000424042404240425;
        C0303 c0303;
        String str;
        JsonElement jsonElement;
        JsonArray asJsonArray;
        List listMutableListOf;
        int i;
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
                } catch (Exception e) {
                    C0458.m3817047F047F047F(e);
                }
                if (jsonElement2 == null) {
                    int i2 = f1461043604360436;
                    if ((i2 * (f14600436043604360436 + i2)) % f1463043604360436 != 0) {
                        f1461043604360436 = 84;
                        f1462043604360436 = m33360436043604360436();
                        return;
                    }
                    return;
                }
                C0487 c0487 = this.f146404200420042004200420;
                String string = jsonElement2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
                MalwareCategory[] malwareCategoryArr = (MalwareCategory[]) c0487.m4001042404240424(string, MalwareCategory[].class);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i3 = f1461043604360436;
                if ((i3 * (m333704360436043604360436() + i3)) % f1463043604360436 != 0) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = 80;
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
                        int i4 = f1461043604360436;
                        if (((f14600436043604360436 + i4) * i4) % f1463043604360436 != f1462043604360436) {
                            f1461043604360436 = m33360436043604360436();
                            f1462043604360436 = m33360436043604360436();
                        }
                        malwareCategoryArr2[0] = malwareCategory3;
                        linkedHashMap.put(name, CollectionsKt.mutableListOf(malwareCategoryArr2));
                    }
                }
                this.f14690420.m307604670467("mwSigListVersion", signatureData.getVersion());
                this.f14690420.m307604670467("remoteMwSigVersion", signatureData.getVersion());
                strM40000424042404240424 = this.f146404200420042004200420.m40000424042404240424(new MalwareSigFile(signatureData.getVersion(), linkedHashMap));
                int i5 = f1461043604360436;
                if (((f14600436043604360436 + i5) * i5) % f1463043604360436 != m333504360436043604360436()) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = m33360436043604360436();
                }
                break;
                break;
            case 3506402:
                if (type.equals("root")) {
                    strM40000424042404240425 = this.f146404200420042004200420.m40000424042404240424(signatureData);
                    this.f14690420.m307604670467("rootSigListVersion", signatureData.getVersion());
                    this.f14690420.m307604670467("remoteRootSigVersion", signatureData.getVersion());
                    c0303 = this.f14690420;
                    str = "rootSigList";
                    c0303.m3070046704670467(str, strM40000424042404240425);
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
                } catch (Exception e2) {
                    C0458.m3817047F047F047F(e2);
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
                } catch (Exception e3) {
                    C0458.m3817047F047F047F(e3);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (jsonElement != null && (asJsonArray2 = jsonElement.getAsJsonArray()) != null) {
                    Iterator it = asJsonArray2.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ((JsonElement) it.next()).getAsJsonObject().entrySet().iterator().next();
                        String str2 = (String) entry.getKey();
                        String asString = ((JsonElement) entry.getValue()).getAsString();
                        if (linkedHashMap2.containsKey(str2)) {
                            List list2 = (List) linkedHashMap2.get(str2);
                            if (list2 != null && (malwareCategory2 = (MalwareCategory) list2.get(0)) != null) {
                                List sigList$sse_stNormalRelease = malwareCategory2.getSigList$sse_stNormalRelease();
                                Intrinsics.checkNotNullExpressionValue(asString, "appSig");
                                sigList$sse_stNormalRelease.add(asString);
                                Intrinsics.checkNotNullExpressionValue(str2, "appName");
                                linkedHashMap2.put(str2, CollectionsKt.mutableListOf(new MalwareCategory[]{malwareCategory2}));
                                int i6 = f1461043604360436;
                                if ((i6 * (f14600436043604360436 + i6)) % f1463043604360436 != 0) {
                                    f1461043604360436 = 82;
                                    f1462043604360436 = m33360436043604360436();
                                }
                            }
                        } else {
                            Intrinsics.checkNotNullExpressionValue(str2, "appName");
                            Intrinsics.checkNotNullExpressionValue(asString, "appSig");
                            MalwareCategory malwareCategory4 = new MalwareCategory(str2, "", "", CollectionsKt.mutableListOf(new String[]{asString}), new ArrayList(), false, 32, (DefaultConstructorMarker) null);
                            int iM33360436043604360436 = m33360436043604360436();
                            if ((iM33360436043604360436 * (f14600436043604360436 + iM33360436043604360436)) % f1463043604360436 != 0) {
                                f1461043604360436 = m33360436043604360436();
                                f1462043604360436 = 71;
                            }
                            linkedHashMap2.put(str2, CollectionsKt.mutableListOf(new MalwareCategory[]{malwareCategory4}));
                        }
                    }
                }
                if (jsonElement2 != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
                    Iterator it2 = asJsonArray.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((JsonElement) it2.next()).getAsJsonObject().entrySet().iterator().next();
                        String str3 = (String) entry2.getKey();
                        String asString2 = ((JsonElement) entry2.getValue()).getAsString();
                        if (linkedHashMap2.containsKey(str3)) {
                            List list3 = (List) linkedHashMap2.get(str3);
                            if (((f1461043604360436 + m333704360436043604360436()) * f1461043604360436) % m33380436043604360436() != f1462043604360436) {
                                f1461043604360436 = 58;
                                f1462043604360436 = 63;
                            }
                            if (list3 != null && (malwareCategory = (MalwareCategory) list3.get(0)) != null) {
                                List dexSigList$sse_stNormalRelease = malwareCategory.getDexSigList$sse_stNormalRelease();
                                Intrinsics.checkNotNullExpressionValue(asString2, "appSig");
                                dexSigList$sse_stNormalRelease.add(asString2);
                                Intrinsics.checkNotNullExpressionValue(str3, "appName");
                                listMutableListOf = CollectionsKt.mutableListOf(new MalwareCategory[]{malwareCategory});
                            }
                            i = f1461043604360436;
                            if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
                                f1461043604360436 = 15;
                                f1462043604360436 = m33360436043604360436();
                            }
                        } else {
                            Intrinsics.checkNotNullExpressionValue(str3, "appName");
                            ArrayList arrayList = new ArrayList();
                            Intrinsics.checkNotNullExpressionValue(asString2, "appSig");
                            listMutableListOf = CollectionsKt.mutableListOf(new MalwareCategory[]{new MalwareCategory(str3, "", "", arrayList, CollectionsKt.mutableListOf(new String[]{asString2}), false, 32, (DefaultConstructorMarker) null)});
                        }
                        linkedHashMap2.put(str3, listMutableListOf);
                        i = f1461043604360436;
                        if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
                            f1461043604360436 = 15;
                            f1462043604360436 = m33360436043604360436();
                        }
                    }
                    int i7 = f1461043604360436;
                    if (((f14600436043604360436 + i7) * i7) % f1463043604360436 != f1462043604360436) {
                        f1461043604360436 = 86;
                        f1462043604360436 = 40;
                    }
                }
                this.f14690420.m307604670467("malwareV1", "malwareV1");
                this.f14690420.m307604670467("mwSigListVersion", signatureData.getVersion());
                this.f14690420.m307604670467("remoteMwSigVersion", signatureData.getVersion());
                strM40000424042404240424 = this.f146404200420042004200420.m40000424042404240424(new MalwareSigFile(signatureData.getVersion(), linkedHashMap2));
                break;
            case 1961912477:
                if (type.equals("log_config")) {
                    strM40000424042404240425 = CollectionsKt.joinToString$default(signatureData.getEntry(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, C0364.f14880441044104410441, 31, (Object) null);
                    this.f14690420.m307604670467("logConfigListVersion", signatureData.getVersion());
                    this.f14690420.m307604670467("remoteLogConfigVersion", signatureData.getVersion());
                    this.f14690420.m307604670467("logConfigListVersion", signatureData.getVersion());
                    this.f14690420.m307604670467("remoteLogConfigVersion", signatureData.getVersion());
                    c0303 = this.f14690420;
                    str = "logConfigList";
                    c0303.m3070046704670467(str, strM40000424042404240425);
                    return;
                }
                return;
            default:
                return;
        }
        this.f14690420.m3070046704670467("mwSigList", strM40000424042404240424);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ЩЩ04290429ЩЩ0429, reason: contains not printable characters */
    public static /* synthetic */ Object m3327042904290429(C0356 c0356, Map map, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        Object objM33420429042904290429 = c0356.m33420429042904290429(map, str, continuation);
        int iM33360436043604360436 = m33360436043604360436();
        if ((iM33360436043604360436 * (f14600436043604360436 + iM33360436043604360436)) % f1463043604360436 != 0) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        return objM33420429042904290429;
    }

    /* JADX INFO: renamed from: ЩЩ0429Щ04290429Щ, reason: contains not printable characters */
    public static final /* synthetic */ C0259 m3328042904290429(C0356 c0356) {
        int i = f1461043604360436;
        int i2 = f14600436043604360436;
        if (((i + i2) * i) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 39;
            f1462043604360436 = m33360436043604360436();
        }
        if (((i + i2) * f1461043604360436) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 25;
            f1462043604360436 = m33360436043604360436();
        }
        C0259 c0259 = c0356.f14670420042004200420;
        int i3 = f1461043604360436;
        if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 != 0) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        return c0259;
    }

    /* JADX INFO: renamed from: ЩЩ0429ЩЩ04290429, reason: contains not printable characters */
    private final void m3329042904290429(List<MLModel> list) {
        Map linkedHashMap;
        ModelVersion modelVersion;
        int i = 0;
        while (true) {
            String str = "INMOBILE_ML_" + i;
            if (C0303.m3059046704670467(this.f14690420, str, null, 2, null) == null) {
                break;
            }
            this.f14690420.m3072046704670467(EnumC0279.f1082041C041C, str);
            i++;
        }
        if (list.isEmpty()) {
            return;
        }
        String strM3059046704670467 = C0303.m3059046704670467(this.f14690420, "modelVersion", null, 2, null);
        if (strM3059046704670467 != null) {
            Type type = new C0361().getType();
            C0487 c0487 = this.f146404200420042004200420;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            linkedHashMap = (Map) c0487.m4001042404240424(strM3059046704670467, type);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        C0456.f1863043E043E.m3808047F047F047F();
        for (MLModel mLModel : list) {
            String str2 = "INMOBILE_ML_" + mLModel.getModel_id();
            if (mLModel.getEnabled()) {
                C0456.f1863043E043E.m3808047F047F047F();
                if (linkedHashMap.get(Integer.valueOf(mLModel.getModel_id())) != null) {
                    Object obj = linkedHashMap.get(Integer.valueOf(mLModel.getModel_id()));
                    Intrinsics.checkNotNull(obj);
                    modelVersion = (ModelVersion) obj;
                } else {
                    ModelVersion modelVersion2 = new ModelVersion(mLModel.getModel_id(), (String) null, mLModel.getModel_version(), 2, (DefaultConstructorMarker) null);
                    int i2 = f1461043604360436;
                    if (((f14600436043604360436 + i2) * i2) % f1463043604360436 != f1462043604360436) {
                        f1461043604360436 = 34;
                        f1462043604360436 = m33360436043604360436();
                    }
                    modelVersion = modelVersion2;
                }
                if (mLModel.getModel_data() != null) {
                    C0303 c0303 = this.f14690420;
                    EnumC0279 enumC0279 = EnumC0279.f1082041C041C;
                    int i3 = f1461043604360436;
                    if (((f14600436043604360436 + i3) * i3) % f1463043604360436 != f1462043604360436) {
                        f1461043604360436 = 12;
                        f1462043604360436 = 84;
                    }
                    c0303.m307804670467(enumC0279, str2, this.f146404200420042004200420.m40000424042404240424(mLModel));
                    modelVersion.setVersion(mLModel.getModel_version());
                }
                linkedHashMap.put(Integer.valueOf(mLModel.getModel_id()), modelVersion);
            } else {
                this.f14690420.m3072046704670467(EnumC0279.f1082041C041C, str2);
                linkedHashMap.remove(Integer.valueOf(mLModel.getModel_id()));
            }
        }
        C0303 c0304 = this.f14690420;
        int i4 = f1461043604360436;
        if (((f14600436043604360436 + i4) * i4) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        c0304.m307604670467("modelVersion", this.f146404200420042004200420.m40000424042404240424(linkedHashMap));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЩЩЩ0429042904290429, reason: contains not printable characters */
    private final void m33300429042904290429() throws InMobileFailedException {
        int i = f1461043604360436;
        if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
            f1461043604360436 = 25;
            f1462043604360436 = m33360436043604360436();
        }
        if (this.f1465042004200420.m3186040704070407()) {
            return;
        }
        int i2 = f1461043604360436;
        if (((f14600436043604360436 + i2) * i2) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 60;
            f1462043604360436 = m33360436043604360436();
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("SDK_NOT_INITIALIZED", "The device is not initialized");
        int i3 = f1461043604360436;
        if (((f14600436043604360436 + i3) * i3) % f1463043604360436 == f1462043604360436) {
            throw inMobileFailedException;
        }
        f1461043604360436 = m33360436043604360436();
        f1462043604360436 = 4;
        throw inMobileFailedException;
    }

    /* JADX INFO: renamed from: ЩЩЩ042904290429Щ, reason: contains not printable characters */
    public static final /* synthetic */ C0303 m3331042904290429(C0356 c0356) {
        C0303 c0303 = c0356.f14690420;
        int iM33360436043604360436 = (m33360436043604360436() + f14600436043604360436) * m33360436043604360436();
        int i = f1463043604360436;
        int i2 = iM33360436043604360436 % i;
        int i3 = f1462043604360436;
        if (i2 != i3) {
            int i4 = f1461043604360436;
            if (((f14600436043604360436 + i4) * i4) % i != i3) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 12;
            }
            f1461043604360436 = 45;
            f1462043604360436 = 28;
            if ((45 * (f14600436043604360436 + 45)) % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 31;
            }
        }
        return c0303;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЩЩЩ04290429Щ0429, reason: contains not printable characters */
    private final InterfaceC0335 m3332042904290429() throws InMobileFailedException {
        EnumC0179.C0180 c0180 = EnumC0179.f640040E040E040E;
        EnumC0179 enumC0179 = EnumC0179.f636040E040E040E040E040E;
        if (!c0180.m252804000400(enumC0179)) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("Biometrics features are only available in the \"" + enumC0179 + "\" library versions, you are running \"" + c0180.m2527040004000400() + "\".", (String) null, 2, (DefaultConstructorMarker) null);
            int i = f1461043604360436;
            if ((i * (f14600436043604360436 + i)) % f1463043604360436 == 0) {
                throw inMobileFailedException;
            }
            f1461043604360436 = 16;
            f1462043604360436 = m33360436043604360436();
            throw inMobileFailedException;
        }
        Set setM3281040704070407 = C0351.m3281040704070407();
        int i2 = f1461043604360436;
        int i3 = f14600436043604360436;
        int i4 = i2 * (i2 + i3);
        int i5 = f1463043604360436;
        if (i4 % i5 != 0) {
            f1461043604360436 = 7;
            f1462043604360436 = 14;
        }
        int i6 = f1461043604360436;
        if (((i3 + i6) * i6) % i5 != f1462043604360436) {
            f1461043604360436 = 5;
            f1462043604360436 = 28;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM3281040704070407) {
            if (obj instanceof InterfaceC0335) {
                arrayList.add(obj);
            }
        }
        InterfaceC0345 interfaceC0345 = (InterfaceC0345) CollectionsKt.firstOrNull(arrayList);
        if (interfaceC0345 != null) {
            return (InterfaceC0335) interfaceC0345;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: ЩЩЩ0429Щ04290429, reason: contains not printable characters */
    public static /* synthetic */ boolean m3333042904290429(C0356 c0356, EnumC0311 enumC0311, boolean z, int i, Object obj) {
        int i2 = i & 2;
        int i3 = f1461043604360436 + f14600436043604360436;
        int iM33360436043604360436 = m33360436043604360436();
        int i4 = f14600436043604360436;
        int i5 = iM33360436043604360436 * (iM33360436043604360436 + i4);
        int i6 = f1463043604360436;
        if (i5 % i6 != 0) {
            f1461043604360436 = 58;
            f1462043604360436 = 79;
        }
        int i7 = f1461043604360436;
        if ((i3 * i7) % i6 != f1462043604360436) {
            if ((i7 * (i4 + i7)) % i6 != 0) {
                f1461043604360436 = 87;
                f1462043604360436 = 87;
            }
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        if (i2 != 0) {
            z = true;
        }
        return c0356.m33470429042904290429(enumC0311, z);
    }

    /* JADX INFO: renamed from: ж0436ж0436043604360436, reason: contains not printable characters */
    public static int m333504360436043604360436() {
        return 0;
    }

    /* JADX INFO: renamed from: ж0436ж0436ж04360436, reason: contains not printable characters */
    public static int m33360436043604360436() {
        return 37;
    }

    /* JADX INFO: renamed from: жж04360436043604360436, reason: contains not printable characters */
    public static int m333704360436043604360436() {
        return 1;
    }

    /* JADX INFO: renamed from: жжж0436043604360436, reason: contains not printable characters */
    public static int m33380436043604360436() {
        return 2;
    }

    /* JADX INFO: renamed from: Щ04290429042904290429Щ, reason: contains not printable characters */
    public final Object m333904290429042904290429(Continuation<? super Unit> continuation) throws Throwable {
        Object objM3185040704070407 = this.f1465042004200420.m3185040704070407(continuation);
        if (objM3185040704070407 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objM3185040704070407;
        }
        Unit unit = Unit.INSTANCE;
        int iM33360436043604360436 = (m33360436043604360436() + f14600436043604360436) * m33360436043604360436();
        int i = f1463043604360436;
        if (iM33360436043604360436 % i != f1462043604360436) {
            int i2 = f1461043604360436;
            if ((i2 * (f14600436043604360436 + i2)) % i != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 28;
            }
            int i3 = f1461043604360436;
            if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 != 0) {
                f1461043604360436 = 6;
                f1462043604360436 = m33360436043604360436();
            }
            f1461043604360436 = 88;
            f1462043604360436 = m33360436043604360436();
        }
        return unit;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Щ0429042904290429Щ0429, reason: contains not printable characters */
    public final Object m334004290429042904290429(Continuation<? super MalwareLog> continuation) throws InMobileFailedException {
        C0381 c0381;
        if (continuation instanceof C0381) {
            c0381 = (C0381) continuation;
            int i = c0381.f1548044104410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0381.f1548044104410441 = i - Integer.MIN_VALUE;
            } else {
                c0381 = new C0381(continuation);
            }
        } else {
            c0381 = new C0381(continuation);
        }
        Object objM209004230423042304230423 = c0381.f154904410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0381.f1548044104410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM209004230423042304230423);
            m33300429042904290429();
            m334504290429042904290429();
            m332204290429042904290429();
            C0089 c0089 = this.f146604200420;
            int i3 = f1461043604360436;
            if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 35;
            }
            List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.f80453045304530453.m19200423());
            c0381.f1548044104410441 = 1;
            objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0381);
            if (objM209004230423042304230423 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM209004230423042304230423);
        }
        return (MalwareLog) ((C0076) objM209004230423042304230423).m203404540454(C0058.f80453045304530453.m19200423(), C0367.f14970441044104410441);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: renamed from: Щ042904290429Щ04290429, reason: contains not printable characters */
    public final Object m334104290429042904290429(String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileFailedException {
        Object obj;
        C0456.f1863043E043E.m3808047F047F047F();
        C0490.f20000478047804780478.m4005040304030403();
        if (new File("/data/local/tmp/frida-server").exists() || new File("/data/local/tmp/re.frida.server").exists()) {
            InMobileFailedException inMobileFailedException = new InMobileFailedException("INITIALIZE_FAILED", "Initialize failed, device is compromised");
            int i = f1461043604360436;
            if (((f14600436043604360436 + i) * i) % f1463043604360436 == f1462043604360436) {
                throw inMobileFailedException;
            }
            f1461043604360436 = 29;
            f1462043604360436 = 51;
            throw inMobileFailedException;
        }
        if (str == null || str.length() == 0) {
            throw new InvalidParameterException("MISSING_PARAMETER : ACCOUNT_GUID", "AccountGUID is null or empty during initialize");
        }
        if (bArr != null) {
            if (bArr.length != 0) {
                try {
                    Result.Companion companion = Result.Companion;
                    ServerKeys serverKeys = (ServerKeys) this.f146404200420042004200420.m4001042404240424(new String(bArr, Charsets.UTF_8), ServerKeys.class);
                    int i2 = f1461043604360436;
                    if (((f14600436043604360436 + i2) * i2) % f1463043604360436 != f1462043604360436) {
                        f1461043604360436 = 3;
                        f1462043604360436 = m33360436043604360436();
                    }
                    obj = Result.constructor-impl(serverKeys);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    C0456.f1863043E043E.m3803047F047F047F047F047F(th2);
                    throw new InMobileFailedException("INTERNAL_ERROR", "Failed to deserialize the server keys");
                }
                Object objM317604070407 = C0329.m317604070407(this.f1465042004200420, C0476.m3939047F047F(str), (ServerKeys) obj, str2 != null ? C0476.m3939047F047F(str2) : null, str3, false, continuation, 16, null);
                return objM317604070407 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM317604070407 : Unit.INSTANCE;
            }
            int i3 = f1461043604360436;
            if (((f14600436043604360436 + i3) * i3) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 14;
            }
        }
        throw new InvalidParameterException("MISSING_PARAMETER : SERVER_KEYS_MESSAGE", "ServerKeysMessage is null or empty during initialize");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    /* JADX INFO: renamed from: Щ042904290429ЩЩ0429, reason: contains not printable characters */
    public final Object m33420429042904290429(Map<String, String> map, String str, Continuation<? super byte[]> continuation) {
        C0366 c0366;
        int i = f1461043604360436;
        if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
            f1461043604360436 = 22;
            f1462043604360436 = m33360436043604360436();
        }
        if (continuation instanceof C0366) {
            c0366 = (C0366) continuation;
            int i2 = c0366.f149504410441;
            int i3 = f1461043604360436;
            if (((f14600436043604360436 + i3) * i3) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 17;
            }
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0366.f149504410441 -= Integer.MIN_VALUE;
            } else {
                c0366 = new C0366(continuation);
            }
        } else {
            c0366 = new C0366(continuation);
        }
        Object objM284304640464046404640464 = c0366.f14960441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0366.f149504410441;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objM284304640464046404640464);
            m33300429042904290429();
            C0259 c0259 = this.f14670420042004200420;
            c0366.f149304410441 = this;
            c0366.f149504410441 = 1;
            objM284304640464046404640464 = c0259.m284304640464046404640464(map, str, c0366);
            if (objM284304640464046404640464 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = f1461043604360436;
            if ((i5 * (f14600436043604360436 + i5)) % f1463043604360436 != 0) {
                f1461043604360436 = 61;
                f1462043604360436 = m33360436043604360436();
            }
            this = (C0356) c0366.f149304410441;
            ResultKt.throwOnFailure(objM284304640464046404640464);
        }
        byte[] bytes = this.f146404200420042004200420.m40000424042404240424((Payload) objM284304640464046404640464).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Щ04290429Щ0429Щ0429, reason: contains not printable characters */
    public final Object m33430429042904290429(String str, Continuation<? super byte[]> continuation) {
        C0375 c0375;
        if (continuation instanceof C0375) {
            c0375 = (C0375) continuation;
            int i = c0375.f153304410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0375.f153304410441 = i - Integer.MIN_VALUE;
            } else {
                c0375 = new C0375(continuation);
            }
        } else {
            c0375 = new C0375(continuation);
        }
        Object objM28500464046404640464 = c0375.f15340441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0375.f153304410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM28500464046404640464);
            m33300429042904290429();
            C0303 c0303 = this.f14690420;
            EnumC0279 enumC0279 = EnumC0279.f1080041C041C041C;
            Intrinsics.checkNotNull(str);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            c0303.m307304670467(enumC0279, "ia_device_token", bytes);
            C0259 c0259 = this.f14670420042004200420;
            if (((m33360436043604360436() + m333704360436043604360436()) * m33360436043604360436()) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = 6;
                f1462043604360436 = 83;
            }
            c0375.f15310441044104410441 = this;
            c0375.f153304410441 = 1;
            objM28500464046404640464 = c0259.m28500464046404640464(str, c0375);
            if (objM28500464046404640464 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0356) c0375.f15310441044104410441;
            ResultKt.throwOnFailure(objM28500464046404640464);
        }
        String strM40000424042404240424 = this.f146404200420042004200420.m40000424042404240424((Payload) objM28500464046404640464);
        Charset charset = Charsets.UTF_8;
        int i3 = f1461043604360436;
        if ((i3 * (f14600436043604360436 + i3)) % m33380436043604360436() != 0) {
            f1461043604360436 = 23;
            f1462043604360436 = 44;
        }
        byte[] bytes2 = strM40000424042404240424.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        return bytes2;
    }

    /* JADX INFO: renamed from: Щ04290429ЩЩ04290429, reason: contains not printable characters */
    public final Map<String, Object> m33440429042904290429(byte[] bArr) {
        String strReplace$default;
        String version;
        HashMap data;
        m33300429042904290429();
        if (bArr == null || bArr.length == 0) {
            throw new InvalidParameterException("MISSING_PARAMETER : OPAQUE_OBJECT", "The payload from the server is null or empty");
        }
        C0259 c0259 = this.f14670420042004200420;
        int i = f1461043604360436;
        if (((f14600436043604360436 + i) * i) % m33380436043604360436() != f1462043604360436) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        Response responseM28510467 = c0259.m28510467(bArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Response.Obj obj : responseM28510467.getObjs()) {
            if (((f1461043604360436 + m333704360436043604360436()) * f1461043604360436) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = 22;
                f1462043604360436 = 22;
            }
            String type = obj.getType();
            switch (type.hashCode()) {
                case -1527847206:
                    if (type.equals("server_signature_list_version")) {
                        C0487 c0487 = this.f146404200420042004200420;
                        String string = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "obj.data.toString()");
                        SigFileVersions sigFileVersions = (SigFileVersions) c0487.m4001042404240424(string, SigFileVersions.class);
                        this.f14690420.m307604670467("remoteRootSigVersion", sigFileVersions.getLatestRootVersion());
                        this.f14690420.m307604670467("remoteMwSigVersion", sigFileVersions.getLatestMalwareVersion());
                        this.f14690420.m307604670467("remoteLogConfigVersion", sigFileVersions.getLatestLogConfigVersion());
                    }
                    break;
                case -1230274300:
                    if (type.equals("broadcast_key_set")) {
                        Type type2 = new C0376().getType();
                        C0487 c0488 = this.f146404200420042004200420;
                        String string2 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "obj.data.toString()");
                        int i2 = f1461043604360436;
                        if ((i2 * (f14600436043604360436 + i2)) % f1463043604360436 != 0) {
                            f1461043604360436 = m33360436043604360436();
                            f1462043604360436 = 66;
                        }
                        Intrinsics.checkNotNullExpressionValue(type2, "typeToken");
                        for (Map.Entry entry : ((HashMap) c0488.m4001042404240424(string2, type2)).entrySet()) {
                            this.f14690420.m307804670467(EnumC0279.f1082041C041C, (String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    break;
                case -967394447:
                    if (type.equals("mobile_risk_model_version_response")) {
                        C0487 c0489 = this.f146404200420042004200420;
                        String string3 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "obj.data.toString()");
                        m3329042904290429(((Models) c0489.m4001042404240424(string3, Models.class)).getModels());
                    }
                    break;
                case -701856827:
                    if (type.equals("signature_list")) {
                        C0487 c04810 = this.f146404200420042004200420;
                        String string4 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "obj.data.toString()");
                        SignatureData signatureData = (SignatureData) c04810.m4001042404240424(string4, SignatureData.class);
                        m332604290429042904290429(signatureData);
                        strReplace$default = StringsKt.replace$default(signatureData.getType(), "malwareV2", "malware", false, 4, (Object) null);
                        version = signatureData.getVersion();
                        linkedHashMap.put(strReplace$default, version);
                    }
                    break;
                case -486834123:
                    if (type.equals("server_instruction_set")) {
                        C0487 c04811 = this.f146404200420042004200420;
                        String string5 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string5, "obj.data.toString()");
                        ServerInstructionSet serverInstructionSet = (ServerInstructionSet) c04811.m4001042404240424(string5, ServerInstructionSet.class);
                        C0303 c0303 = this.f14690420;
                        EnumC0279 enumC0279 = EnumC0279.f1080041C041C041C;
                        c0303.m307804670467(enumC0279, "entitlements", serverInstructionSet.getLicense().getEntitlements().toString());
                        this.f14690420.m307804670467(enumC0279, "disabledLogs", serverInstructionSet.getSettings().getDisabledLogs().toString());
                        C0303 c0304 = this.f14690420;
                        EnumC0279 enumC02710 = EnumC0279.f1082041C041C;
                        c0304.m307804670467(enumC02710, "replayDetectionStatus", serverInstructionSet.getSettings().getReplayDetection().getStatus());
                        C0303 c0305 = this.f14690420;
                        ServerInstructionSet.Settings settings = serverInstructionSet.getSettings();
                        int i3 = f1461043604360436;
                        if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 != 0) {
                            f1461043604360436 = m33360436043604360436();
                            f1462043604360436 = 14;
                        }
                        c0305.m307804670467(enumC02710, "replayDetectionThreshold", String.valueOf(settings.getReplayDetection().getThresholdTime() * ((long) 1000)));
                        this.f1465042004200420.m31830407040704070407();
                    }
                    break;
                case 96784904:
                    if (type.equals(AnalyticsConstants.WEB_FLOW_ERROR)) {
                        C0487 c04812 = this.f146404200420042004200420;
                        String string6 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string6, "obj.data.toString()");
                        ErrorData errorData = (ErrorData) c04812.m4001042404240424(string6, ErrorData.class);
                        if (Intrinsics.areEqual(errorData.getType(), "license_expired")) {
                            throw new InMobileFailedException("SDK_LICENSE: NOT FOUND", "The SDK license is expired");
                        }
                        C0456.f1863043E043E.m3807047F047F047F047F("HandlePayload error: " + errorData.getType(), new Object[0]);
                    } else {
                        continue;
                    }
                    break;
                case 395996394:
                    if (type.equals("mobile_risk_model_response")) {
                        C0487 c04813 = this.f146404200420042004200420;
                        String string7 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string7, "obj.data.toString()");
                        m3329042904290429(((Models) c04813.m4001042404240424(string7, Models.class)).getModels());
                    }
                    break;
                case 425344570:
                    if (type.equals("response_delta")) {
                        linkedHashMap.putAll(m3325042904290429(obj));
                    }
                    break;
                case 479206663:
                    boolean zEquals = type.equals("registration_response");
                    int iM33360436043604360436 = m33360436043604360436();
                    if ((iM33360436043604360436 * (f14600436043604360436 + iM33360436043604360436)) % f1463043604360436 != 0) {
                        f1461043604360436 = m33360436043604360436();
                        f1462043604360436 = 72;
                    }
                    if (zEquals) {
                        C0487 c04814 = this.f146404200420042004200420;
                        String string8 = obj.getData().toString();
                        Intrinsics.checkNotNullExpressionValue(string8, "obj.data.toString()");
                        Object objM4001042404240424 = c04814.m4001042404240424(string8, RegistrationResponse.class);
                        int i4 = f1461043604360436;
                        if ((i4 * (f14600436043604360436 + i4)) % f1463043604360436 != 0) {
                            f1461043604360436 = 74;
                            f1462043604360436 = m33360436043604360436();
                        }
                        RegistrationResponse registrationResponse = (RegistrationResponse) objM4001042404240424;
                        int i5 = f1461043604360436;
                        if ((i5 * (f14600436043604360436 + i5)) % f1463043604360436 != 0) {
                            f1461043604360436 = 63;
                            f1462043604360436 = 4;
                        }
                        C0456.C0457 c0457 = C0456.f1863043E043E;
                        c0457.m3808047F047F047F();
                        MobileRiskModelResponse mlResponse = registrationResponse.getMlResponse();
                        if (mlResponse != null) {
                            m3329042904290429(mlResponse.getData().getModels());
                        }
                        c0457.m3808047F047F047F();
                        Iterator it = registrationResponse.getSignatureList().iterator();
                        while (it.hasNext()) {
                            m332604290429042904290429(((SignatureList) it.next()).getData());
                        }
                        linkedHashMap.putAll(registrationResponse.getVersions());
                        C0456.f1863043E043E.m3808047F047F047F();
                        RegistrationResponse.BroadcastKey broadcastkey = registrationResponse.getBroadcastkey();
                        if (broadcastkey != null && (data = broadcastkey.getData()) != null) {
                            for (Map.Entry entry2 : data.entrySet()) {
                                C0303 c0306 = this.f14690420;
                                EnumC0279 enumC02711 = EnumC0279.f1082041C041C;
                                int i6 = f1461043604360436;
                                if ((i6 * (f14600436043604360436 + i6)) % f1463043604360436 != 0) {
                                    f1461043604360436 = m33360436043604360436();
                                    f1462043604360436 = 54;
                                }
                                c0306.m307804670467(enumC02711, (String) entry2.getKey(), (String) entry2.getValue());
                            }
                        }
                        this.f1465042004200420.m3187040704070407();
                    }
                    break;
                case 564636813:
                    if (type.equals("customer_messages") && obj.getData().getAsJsonObject().get(OnBoardMetricsAnalyticsConstants.ITEMS).isJsonArray()) {
                        linkedHashMap.putAll(MapsKt.mapOf(TuplesKt.to("result", obj.getData().toString())));
                        version = obj.getData().getAsJsonObject().get(OnBoardMetricsAnalyticsConstants.ITEMS).toString();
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
    /* JADX INFO: renamed from: Щ0429Щ0429042904290429, reason: contains not printable characters */
    public final void m334504290429042904290429() throws InMobileFailedException {
        if (!this.f1465042004200420.m31820407040704070407()) {
            throw new InMobileFailedException("INMOBILE_SDK_NOT_REGISTERED", "The device is not registered");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Щ0429Щ04290429Щ0429, reason: contains not printable characters */
    public final Object m33460429042904290429(String str, Continuation<? super String> continuation) {
        C0363 c0363;
        Map linkedHashMap;
        if (continuation instanceof C0363) {
            c0363 = (C0363) continuation;
            int i = c0363.f1486044104410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0363.f1486044104410441 = i - Integer.MIN_VALUE;
            } else {
                c0363 = new C0363(continuation);
            }
        } else {
            c0363 = new C0363(continuation);
        }
        Object objM209004230423042304230423 = c0363.f1485044104410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0363.f1486044104410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM209004230423042304230423);
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException("MISSING_PARAMETER : LIST_TYPE", "ListType parameter is null or empty");
            }
            m33300429042904290429();
            m334504290429042904290429();
            switch (str.hashCode()) {
                case -2007264100:
                    if (str.equals("MW_SIG")) {
                        C0089 c0089 = this.f146604200420;
                        List<? extends C0114<?>> listListOf = CollectionsKt.listOf(C0058.f80453045304530453.m190404230423());
                        c0363.f1486044104410441 = 1;
                        objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0363);
                        if (objM209004230423042304230423 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case -1555211347:
                    if (str.equals("REMOTE_ROOT_SIG")) {
                        return C0303.m3059046704670467(this.f14690420, "remoteRootSigVersion", null, 2, null);
                    }
                    int i3 = f1461043604360436;
                    if (((f14600436043604360436 + i3) * i3) % f1463043604360436 != f1462043604360436) {
                        f1461043604360436 = 72;
                        f1462043604360436 = 55;
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 104069929:
                    if (str.equals("model")) {
                        String strM3059046704670467 = C0303.m3059046704670467(this.f14690420, "modelVersion", null, 2, null);
                        if (strM3059046704670467 != null) {
                            Type type = new C0369().getType();
                            C0487 c0487 = this.f146404200420042004200420;
                            Intrinsics.checkNotNullExpressionValue(type, "type");
                            linkedHashMap = (Map) c0487.m4001042404240424(strM3059046704670467, type);
                            int i4 = f1461043604360436;
                            if ((i4 * (m333704360436043604360436() + i4)) % f1463043604360436 != 0) {
                                f1461043604360436 = 14;
                                f1462043604360436 = m33360436043604360436();
                            }
                        } else {
                            linkedHashMap = new LinkedHashMap();
                        }
                        return linkedHashMap.values().toString();
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 579460694:
                    if (str.equals("REMOTE_LOG_CONFIG")) {
                        return C0303.m3059046704670467(this.f14690420, "remoteLogConfigVersion", null, 2, null);
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 617064404:
                    if (str.equals("ROOT_SIG")) {
                        C0459 c0459 = C0459.f1880047804780478;
                        if (((f1461043604360436 + m333704360436043604360436()) * f1461043604360436) % f1463043604360436 != f1462043604360436) {
                            f1461043604360436 = 15;
                            f1462043604360436 = m33360436043604360436();
                        }
                        return c0459.m3832047204720472();
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 782351549:
                    if (str.equals("LOG_CONFIG")) {
                        return C0303.m3059046704670467(this.f14690420, "logConfigListVersion", null, 2, null);
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                case 1950247605:
                    if (str.equals("REMOTE_MW_SIG")) {
                        return C0303.m3059046704670467(this.f14690420, "remoteMwSigVersion", null, 2, null);
                    }
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
                default:
                    throw new InvalidParameterException("MISSING_SIGFILE", "Could not find a valid sigfile");
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objM209004230423042304230423);
        return (String) ((C0076) objM209004230423042304230423).m2033045404540454(C0058.f80453045304530453.m190404230423());
    }

    /* JADX INFO: renamed from: Щ0429Щ0429Щ04290429, reason: contains not printable characters */
    public final boolean m33470429042904290429(EnumC0311 enumC0311, boolean z) {
        int i = 3;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f1461043604360436 = 38;
                int i2 = 5;
                while (true) {
                    try {
                        i2 /= 0;
                    } catch (Exception unused2) {
                        f1461043604360436 = m33360436043604360436();
                        Intrinsics.checkNotNullParameter(enumC0311, "entitlement");
                        return this.f146804200420.m2956046B046B(enumC0311, z);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX INFO: renamed from: Щ0429Щ0429ЩЩ0429, reason: contains not printable characters */
    public final Object m3348042904290429(String str, Continuation<? super byte[]> continuation) {
        C0380 c0380;
        int i;
        if (continuation instanceof C0380) {
            c0380 = (C0380) continuation;
            int i2 = c0380.f15460441;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                int i3 = f1461043604360436;
                if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 != 0) {
                    f1461043604360436 = 91;
                    f1462043604360436 = 33;
                }
                c0380.f15460441 = i2 - Integer.MIN_VALUE;
            } else {
                c0380 = new C0380(continuation);
                i = f1461043604360436;
                if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
                    f1461043604360436 = 61;
                    f1462043604360436 = 79;
                }
            }
        } else {
            c0380 = new C0380(continuation);
            i = f1461043604360436;
            if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = 61;
                f1462043604360436 = 79;
            }
        }
        Object objM28490464046404640464 = c0380.f154404200420042004200420;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0380.f15460441;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objM28490464046404640464);
            m33300429042904290429();
            C0259 c0259 = this.f14670420042004200420;
            c0380.f154304200420042004200420 = this;
            c0380.f15460441 = 1;
            objM28490464046404640464 = c0259.m28490464046404640464(str, c0380);
            if (objM28490464046404640464 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0356) c0380.f154304200420042004200420;
            ResultKt.throwOnFailure(objM28490464046404640464);
        }
        String strM40000424042404240424 = this.f146404200420042004200420.m40000424042404240424((Payload) objM28490464046404640464);
        Charset charset = Charsets.UTF_8;
        int i5 = f1461043604360436;
        if ((i5 * (f14600436043604360436 + i5)) % f1463043604360436 != 0) {
            f1461043604360436 = 78;
            f1462043604360436 = 22;
        }
        byte[] bytes = strM40000424042404240424.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: Щ0429ЩЩ042904290429, reason: contains not printable characters */
    public final boolean m33490429042904290429(String str) throws InMobileFailedException {
        m33300429042904290429();
        String strM30570467046704670467 = C0303.m30570467046704670467(this.f14690420, EnumC0279.f1080041C041C041C, "ia_device_token", null, 4, null);
        int iM333704360436043604360436 = f1461043604360436 + m333704360436043604360436();
        int i = f1461043604360436;
        if ((iM333704360436043604360436 * i) % f1463043604360436 != f1462043604360436) {
            if (((i + m333704360436043604360436()) * f1461043604360436) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = 83;
                f1462043604360436 = 13;
            }
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        return StringsKt.equals$default(strM30570467046704670467, str, false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX INFO: renamed from: Щ0429ЩЩ0429Щ0429, reason: contains not printable characters */
    public final Object m3350042904290429(Continuation<? super byte[]> continuation) {
        C0360 c0360;
        int i;
        int i2;
        if (continuation instanceof C0360) {
            c0360 = (C0360) continuation;
            int i3 = c0360.f1479044104410441;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0360.f1479044104410441 = i3 - Integer.MIN_VALUE;
                int iM33360436043604360436 = m33360436043604360436();
                if ((iM33360436043604360436 * (f14600436043604360436 + iM33360436043604360436)) % m33380436043604360436() != 0) {
                    f1461043604360436 = m33360436043604360436();
                    i2 = 87;
                    f1462043604360436 = i2;
                }
            } else {
                c0360 = new C0360(continuation);
                i = f1461043604360436;
                if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
                    f1461043604360436 = m33360436043604360436();
                    i2 = 52;
                    f1462043604360436 = i2;
                }
            }
        } else {
            c0360 = new C0360(continuation);
            i = f1461043604360436;
            if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                i2 = 52;
                f1462043604360436 = i2;
            }
        }
        Object objM284404640464046404640464 = c0360.f148004410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c0360.f1479044104410441;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objM284404640464046404640464);
            C0259 c0259 = this.f14670420042004200420;
            c0360.f1477044104410441 = this;
            c0360.f1479044104410441 = 1;
            objM284404640464046404640464 = c0259.m284404640464046404640464(c0360);
            if (objM284404640464046404640464 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0356) c0360.f1477044104410441;
            ResultKt.throwOnFailure(objM284404640464046404640464);
        }
        byte[] bytes = this.f146404200420042004200420.m40000424042404240424((Payload) objM284404640464046404640464).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: renamed from: Щ0429ЩЩЩЩ0429, reason: contains not printable characters */
    public final Object m335104290429(List<String> list, String str, Continuation<? super byte[]> continuation) {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            throw new InvalidParameterException("MISSING_PARAMETER : REQUEST_SELECTION_LIST", "Request list is null or empty");
        }
        if (!list.contains("MW_SIG") && !list.contains("malware")) {
            InvalidParameterException invalidParameterException = new InvalidParameterException("INVALID_REQUEST_SELECTION", "Request list contains an invalid value");
            if (((m33360436043604360436() + f14600436043604360436) * m33360436043604360436()) % f1463043604360436 == m333504360436043604360436()) {
                throw invalidParameterException;
            }
            f1461043604360436 = 27;
            f1462043604360436 = m33360436043604360436();
            throw invalidParameterException;
        }
        m33300429042904290429();
        m334504290429042904290429();
        m332204290429042904290429();
        if (((m33360436043604360436() + f14600436043604360436) * m33360436043604360436()) % m33380436043604360436() != f1462043604360436) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        if (str != null && !f145904200420.matches(str)) {
            throw new InvalidParameterException("INVALID_VERSION_FORMAT", "Invalid version format");
        }
        if (C0303.m3059046704670467(this.f14690420, "malwareV1", null, 2, null) == null) {
            return CoroutineScopeKt.coroutineScope(new C0362(list, str, null), continuation);
        }
        this.f14690420.m3075046704670467("malwareV1");
        return m335504290429(list, str, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЩЩ0429042904290429Щ, reason: contains not printable characters */
    public final void m33520429042904290429(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback) throws InMobileFailedException {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        Intrinsics.checkNotNullParameter(authenticationCallback, "callback");
        m33300429042904290429();
        m334504290429042904290429();
        int iM33360436043604360436 = m33360436043604360436();
        if ((iM33360436043604360436 * (f14600436043604360436 + iM33360436043604360436)) % f1463043604360436 != 0) {
            f1461043604360436 = 93;
            f1462043604360436 = m33360436043604360436();
        }
        m332204290429042904290429();
        int i = f1461043604360436;
        if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        m3332042904290429().m3205046B046B046B046B(fragmentActivity, promptInfo, authenticationCallback);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЩЩ042904290429Щ0429, reason: contains not printable characters */
    public final Object m33530429042904290429(MMEConstants.MLEventType mLEventType, Continuation<? super MLScoringLog> continuation) throws InMobileFailedException {
        m33300429042904290429();
        m334504290429042904290429();
        m332204290429042904290429();
        CoroutineDispatcher io = Dispatchers.getIO();
        C0357 c0357 = new C0357(mLEventType, null);
        int i = f1461043604360436;
        if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
            if ((i * (m333704360436043604360436() + i)) % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = m33360436043604360436();
            }
            f1461043604360436 = 72;
            f1462043604360436 = 38;
        }
        int i2 = f1461043604360436;
        if ((i2 * (f14600436043604360436 + i2)) % f1463043604360436 != 0) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = 0;
        }
        return BuildersKt.withContext(io, c0357, continuation);
    }

    /* JADX INFO: renamed from: ЩЩ0429Щ042904290429, reason: contains not printable characters */
    public final boolean m33540429042904290429() {
        int i = f1461043604360436;
        if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
            f1461043604360436 = 77;
            f1462043604360436 = m33360436043604360436();
        }
        boolean zM31820407040704070407 = this.f1465042004200420.m31820407040704070407();
        int i2 = f1461043604360436;
        if (((f14600436043604360436 + i2) * i2) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 65;
            f1462043604360436 = 34;
        }
        return zM31820407040704070407;
    }

    /* JADX INFO: renamed from: ЩЩ0429ЩЩЩ0429, reason: contains not printable characters */
    public final Object m335504290429(List<String> list, String str, Continuation<? super byte[]> continuation) {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            throw new InvalidParameterException("MISSING_PARAMETER : REQUEST_SELECTION_LIST", "Request list is null or empty");
        }
        m33300429042904290429();
        m334504290429042904290429();
        m332204290429042904290429();
        if (str != null) {
            int i = f1461043604360436;
            if ((i * (f14600436043604360436 + i)) % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = m33360436043604360436();
            }
            Regex regex = f145904200420;
            int i2 = f1461043604360436;
            if (((f14600436043604360436 + i2) * i2) % m33380436043604360436() != f1462043604360436) {
                f1461043604360436 = 51;
                f1462043604360436 = m33360436043604360436();
            }
            if (!regex.matches(str)) {
                throw new InvalidParameterException("INVALID_VERSION_FORMAT", "Invalid version format");
            }
        }
        if (list.contains("LOG_CONFIG") || list.contains("ROOT_SIG") || list.contains("root") || list.contains("MW_SIG") || list.contains("malware") || list.contains("model")) {
            return CoroutineScopeKt.coroutineScope(new C0377(list, this, str, null), continuation);
        }
        throw new InvalidParameterException("INVALID_REQUEST_SELECTION", "Request list contains an invalid value");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:112:0x0311  */
    /* JADX WARN: Code duplicated, block: B:46:0x014c  */
    /* JADX WARN: Code duplicated, block: B:59:0x019b  */
    /* JADX INFO: renamed from: ЩЩЩ0429ЩЩ0429, reason: contains not printable characters */
    public final Object m335604290429(List<? extends EnumC0085> list, boolean z, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super byte[]> continuation) {
        C0371 c0371;
        Collection collectionEmptyList;
        List listEmptyList;
        Collection collectionIntersect;
        List mutableList;
        List list2;
        Map<String, String> map3;
        String str2;
        C0356 c0356;
        boolean z2;
        List<? extends EnumC0085> list3;
        MLScoringLog mLScoringLog;
        C0356 c0357;
        if (continuation instanceof C0371) {
            c0371 = (C0371) continuation;
            int i = c0371.f15170420042004200420;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = f1461043604360436;
                if ((i2 * (f14600436043604360436 + i2)) % m33380436043604360436() != 0) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = m33360436043604360436();
                }
                c0371.f15170420042004200420 = i - Integer.MIN_VALUE;
            } else {
                c0371 = new C0371(continuation);
            }
        } else {
            c0371 = new C0371(continuation);
        }
        Object objM2847046404640464 = c0371.f15160420042004200420;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0371.f15170420042004200420;
        if (i3 != 0) {
            if (i3 == 1) {
                z2 = c0371.f15140420042004200420;
                list3 = (List) c0371.f1519042004200420;
                list2 = (List) c0371.f151004200420042004200420;
                mutableList = (List) c0371.f15150420042004200420;
                String str3 = (String) c0371.f15130420042004200420;
                Map<String, String> map4 = (Map) c0371.f1518042004200420;
                c0356 = (C0356) c0371.f15120420042004200420;
                ResultKt.throwOnFailure(objM2847046404640464);
                str2 = str3;
                map3 = map4;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0357 = (C0356) c0371.f15120420042004200420;
                ResultKt.throwOnFailure(objM2847046404640464);
            }
            byte[] bytes = c0357.f146404200420042004200420.m40000424042404240424((Payload) objM2847046404640464).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        ResultKt.throwOnFailure(objM2847046404640464);
        m33300429042904290429();
        m334504290429042904290429();
        m332204290429042904290429();
        f1457042004200420 = map2;
        C0303 c0303 = this.f14690420;
        int i4 = f1461043604360436;
        if ((i4 * (m333704360436043604360436() + i4)) % f1463043604360436 != 0) {
            f1461043604360436 = 17;
            f1462043604360436 = m33360436043604360436();
        }
        String strM3077046704670467 = c0303.m3077046704670467("logConfigList");
        if (strM3077046704670467 != null) {
            int i5 = f1461043604360436;
            if ((i5 * (f14600436043604360436 + i5)) % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 3;
            }
            List listSplit$default = StringsKt.split$default(strM3077046704670467, new String[]{AnalyticsConstants.ANALYTICS_DELIMITER}, false, 0, 6, (Object) null);
            if (listSplit$default != null) {
                List list4 = listSplit$default;
                int i6 = f1461043604360436;
                if ((i6 * (f14600436043604360436 + i6)) % f1463043604360436 != 0) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = 13;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                if (((m33360436043604360436() + f14600436043604360436) * m33360436043604360436()) % f1463043604360436 != f1462043604360436) {
                    f1461043604360436 = 8;
                    f1462043604360436 = 40;
                }
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.trim((String) it.next()).toString());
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
        String strM30570467046704670467 = C0303.m30570467046704670467(this.f14690420, EnumC0279.f1080041C041C041C, "disabledLogs", null, 4, null);
        if (strM30570467046704670467 != null) {
            Type type = new C0359().getType();
            try {
                C0487 c0487 = this.f146404200420042004200420;
                Intrinsics.checkNotNullExpressionValue(type, "typeToken");
                listEmptyList = (List) c0487.m4001042404240424(strM30570467046704670467, type);
            } catch (PackageManager.NameNotFoundException unused) {
                listEmptyList = null;
            } catch (Exception e) {
                C0458.m3817047F047F047F(e);
                listEmptyList = null;
            }
            int i7 = f1461043604360436;
            if (((f14600436043604360436 + i7) * i7) % f1463043604360436 != m333504360436043604360436()) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = m33360436043604360436();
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
            List<? extends EnumC0085> list5 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((EnumC0085) it2.next()).m2072043B043B043B043B043B());
            }
            collectionIntersect = CollectionsKt.intersect(arrayList2, collection);
        }
        mutableList = CollectionsKt.toMutableList(collectionIntersect);
        if (!m3333042904290429(this, EnumC0311.f1220042B042B, false, 2, null)) {
            mutableList.retainAll(C0177.f624040E040E040E040E.m25130400());
        }
        if (mutableList.contains("root_check_logs") && mutableList.contains("root_deep_check_logs")) {
            mutableList.remove("root_check_logs");
        }
        List list6 = mutableList;
        if (((m33360436043604360436() + f14600436043604360436) * m33360436043604360436()) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 9;
            f1462043604360436 = 25;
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
            EnumC0085 enumC0085M2077043B043B043B043B = EnumC0085.f203043E043E.m2077043B043B043B043B((String) it3.next());
            if (enumC0085M2077043B043B043B043B != null) {
                int i8 = f1461043604360436;
                if (((f14600436043604360436 + i8) * i8) % f1463043604360436 != f1462043604360436) {
                    f1461043604360436 = 79;
                    f1462043604360436 = m33360436043604360436();
                }
                arrayList4.add(enumC0085M2077043B043B043B043B);
            }
        }
        int iM33360436043604360436 = m33360436043604360436();
        if ((iM33360436043604360436 * (m333704360436043604360436() + iM33360436043604360436)) % f1463043604360436 != 0) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = 58;
        }
        if (mLEventType != null) {
            c0371.f15120420042004200420 = this;
            map3 = map;
            c0371.f1518042004200420 = map3;
            str2 = str;
            c0371.f15130420042004200420 = str2;
            c0371.f15150420042004200420 = mutableList;
            c0371.f151004200420042004200420 = list2;
            c0371.f1519042004200420 = arrayList4;
            c0371.f15140420042004200420 = z;
            c0371.f15170420042004200420 = 1;
            Object objM33530429042904290429 = m33530429042904290429(mLEventType, c0371);
            if (objM33530429042904290429 != coroutine_suspended) {
                list3 = arrayList4;
                objM2847046404640464 = objM33530429042904290429;
                c0356 = this;
                z2 = z;
            }
        } else {
            map3 = map;
            str2 = str;
            c0356 = this;
            z2 = z;
            list3 = arrayList4;
            mLScoringLog = null;
            C0259 c0259 = c0356.f14670420042004200420;
            boolean z3 = !z2 || mutableList.contains("android_message_digest");
            DisabledLogs disabledLogs = new DisabledLogs(list2);
            c0371.f15120420042004200420 = c0356;
            c0371.f1518042004200420 = null;
            c0371.f15130420042004200420 = null;
            c0371.f15150420042004200420 = null;
            c0371.f151004200420042004200420 = null;
            c0371.f1519042004200420 = null;
            c0371.f15170420042004200420 = 2;
            objM2847046404640464 = c0259.m2847046404640464(list3, z3, map3, str2, disabledLogs, mLScoringLog, c0371);
            if (objM2847046404640464 != coroutine_suspended) {
                c0357 = c0356;
                byte[] bytes2 = c0357.f146404200420042004200420.m40000424042404240424((Payload) objM2847046404640464).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                return bytes2;
            }
        }
        return coroutine_suspended;
        mLScoringLog = (MLScoringLog) objM2847046404640464;
        C0259 c02510 = c0356.f14670420042004200420;
        if (z2) {
        }
        DisabledLogs disabledLogs2 = new DisabledLogs(list2);
        c0371.f15120420042004200420 = c0356;
        c0371.f1518042004200420 = null;
        c0371.f15130420042004200420 = null;
        c0371.f15150420042004200420 = null;
        c0371.f151004200420042004200420 = null;
        c0371.f1519042004200420 = null;
        c0371.f15170420042004200420 = 2;
        objM2847046404640464 = c02510.m2847046404640464(list3, z3, map3, str2, disabledLogs2, mLScoringLog, c0371);
        if (objM2847046404640464 != coroutine_suspended) {
            c0357 = c0356;
            byte[] bytes3 = c0357.f146404200420042004200420.m40000424042404240424((Payload) objM2847046404640464).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
            return bytes3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЩЩЩЩ042904290429, reason: contains not printable characters */
    public final boolean m3357042904290429() throws InMobileFailedException {
        m33300429042904290429();
        int iM33360436043604360436 = (m33360436043604360436() + f14600436043604360436) * m33360436043604360436();
        int i = f1463043604360436;
        int i2 = iM33360436043604360436 % i;
        int i3 = f1462043604360436;
        if (i2 != i3) {
            int i4 = f1461043604360436;
            int i5 = f14600436043604360436;
            if (((i4 + i5) * i4) % i != i3) {
                f1461043604360436 = 9;
                f1462043604360436 = 16;
            }
            f1461043604360436 = 59;
            f1462043604360436 = 58;
            if ((59 * (i5 + 59)) % i != 0) {
                f1461043604360436 = 3;
                f1462043604360436 = 76;
            }
        }
        return m3332042904290429().m3207046B046B046B();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: renamed from: ЩЩЩЩЩ04290429, reason: contains not printable characters */
    public final Object m335804290429(boolean z, Continuation<? super RootLog> continuation) throws InMobileFailedException {
        m33300429042904290429();
        m334504290429042904290429();
        m332204290429042904290429();
        int i = f1461043604360436;
        if (((f14600436043604360436 + i) * i) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 97;
            int iM33360436043604360436 = m33360436043604360436();
            f1462043604360436 = iM33360436043604360436;
            int i2 = f1461043604360436;
            int i3 = f14600436043604360436;
            int i4 = (i2 + i3) * i2;
            if (((i3 + i2) * i2) % f1463043604360436 != iM33360436043604360436) {
                f1461043604360436 = 49;
                f1462043604360436 = m33360436043604360436();
            }
            if (i4 % f1463043604360436 != 0) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = m33360436043604360436();
            }
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new C0373(z, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: ЩЩЩЩЩЩ0429, reason: contains not printable characters */
    public final Object m33590429(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super byte[]> continuation) {
        C0374 c0374;
        if (continuation instanceof C0374) {
            c0374 = (C0374) continuation;
            int i = c0374.f1529042004200420;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0374.f1529042004200420 = i - Integer.MIN_VALUE;
            } else {
                c0374 = new C0374(continuation);
            }
        } else {
            c0374 = new C0374(continuation);
        }
        C0374 c0375 = c0374;
        Object objM28450464046404640464 = c0375.f153004200420;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0375.f1529042004200420;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM28450464046404640464);
            if (inAuthenticateMessage == null) {
                throw new InvalidParameterException("MISSING_PARAMETER : MESSAGES", "InAuthenticateMessage is null or empty");
            }
            m33300429042904290429();
            C0259 c0259 = this.f14670420042004200420;
            String confirmationID = inAuthenticateMessage.getConfirmationID();
            int i3 = f1461043604360436;
            if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 != 0) {
                f1461043604360436 = 3;
                f1462043604360436 = m33360436043604360436();
            }
            c0375.f15270420042004200420 = this;
            c0375.f1529042004200420 = 1;
            objM28450464046404640464 = c0259.m28450464046404640464(confirmationID, str, str2, str3, c0375);
            if (objM28450464046404640464 == coroutine_suspended) {
                int i4 = f1461043604360436;
                if ((i4 * (f14600436043604360436 + i4)) % f1463043604360436 != 0) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = 55;
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0356) c0375.f15270420042004200420;
            ResultKt.throwOnFailure(objM28450464046404640464);
        }
        byte[] bytes = this.f146404200420042004200420.m40000424042404240424((Payload) objM28450464046404640464).getBytes(Charsets.UTF_8);
        int i5 = f1461043604360436;
        if (((f14600436043604360436 + i5) * i5) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = 39;
        }
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѫ046B046Bѫѫѫѫ, reason: contains not printable characters */
    public final Object m3360046B046B(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        C0358 c0358;
        if (continuation instanceof C0358) {
            c0358 = (C0358) continuation;
            int i = c0358.f1475044104410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0358.f1475044104410441 = i - Integer.MIN_VALUE;
            } else {
                c0358 = new C0358(continuation);
            }
        } else {
            c0358 = new C0358(continuation);
        }
        Object objM27330472047204720472 = c0358.f1474044104410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0358.f1475044104410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM27330472047204720472);
            int i3 = f1461043604360436;
            if (((f14600436043604360436 + i3) * i3) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = m33360436043604360436();
                f1462043604360436 = 77;
            }
            if (str == null || StringsKt.isBlank(str)) {
                int i4 = f1461043604360436;
                if ((i4 * (f14600436043604360436 + i4)) % f1463043604360436 != 0) {
                    f1461043604360436 = 43;
                    f1462043604360436 = m33360436043604360436();
                }
                throw new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
            }
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : DATA", "Data parameter is null or empty");
            }
            m33300429042904290429();
            m332204290429042904290429();
            C0226 c0226 = C0226.f848043D043D043D043D043D;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            c0358.f147604410441 = this;
            c0358.f1473044104410441 = bArr;
            c0358.f1475044104410441 = 1;
            objM27330472047204720472 = c0226.m27330472047204720472(str, "unread", whiteboxPolicyArr2, c0358);
            if (objM27330472047204720472 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) c0358.f1473044104410441;
            this = (C0356) c0358.f147604410441;
            ResultKt.throwOnFailure(objM27330472047204720472);
        }
        this.f14690420.m307304670467(EnumC0279.f1081041C041C041C, (String) objM27330472047204720472, bArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѫ046Bѫ046Bѫѫѫ, reason: contains not printable characters */
    public final Object m3361046B046B(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        C0365 c0365;
        if (continuation instanceof C0365) {
            c0365 = (C0365) continuation;
            int i = c0365.f1492044104410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0365.f1492044104410441 = i - Integer.MIN_VALUE;
            } else {
                c0365 = new C0365(continuation);
            }
        } else {
            c0365 = new C0365(continuation);
        }
        Object objM27330472047204720472 = c0365.f1491044104410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0365.f1492044104410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM27330472047204720472);
            if (str == null || StringsKt.isBlank(str)) {
                throw new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
            }
            m33300429042904290429();
            m332204290429042904290429();
            C0226 c0226 = C0226.f848043D043D043D043D043D;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            c0365.f1490044104410441 = this;
            c0365.f1492044104410441 = 1;
            objM27330472047204720472 = c0226.m27330472047204720472(str, "allowed", whiteboxPolicyArr2, c0365);
            if (objM27330472047204720472 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0356) c0365.f1490044104410441;
            ResultKt.throwOnFailure(objM27330472047204720472);
        }
        String str2 = (String) objM27330472047204720472;
        C0303 c0303 = this.f14690420;
        EnumC0279 enumC0279 = EnumC0279.f1081041C041C041C;
        if (!c0303.m30790467(enumC0279, str2)) {
            throw new InMobileFailedException("FILE_DOES_NOT_EXIST", "The file does not exist in white box");
        }
        C0303 c0304 = this.f14690420;
        byte[] bArr = f1458042004200420;
        byte[] bArrM3069046704670467 = c0304.m3069046704670467(enumC0279, str2, bArr);
        if (bArrM3069046704670467 != bArr && bArrM3069046704670467 != null) {
            return bArrM3069046704670467;
        }
        InMobileFailedException inMobileFailedException = new InMobileFailedException("INTERNAL_ERROR", "Failed to read value from the white box");
        int iM333704360436043604360436 = f1461043604360436 + m333704360436043604360436();
        int i3 = f1461043604360436;
        if ((iM333704360436043604360436 * i3) % f1463043604360436 == f1462043604360436) {
            throw inMobileFailedException;
        }
        if ((i3 * (m333704360436043604360436() + i3)) % m33380436043604360436() != 0) {
            f1461043604360436 = 96;
            f1462043604360436 = m33360436043604360436();
        }
        f1461043604360436 = 10;
        int iM33360436043604360436 = m33360436043604360436();
        f1462043604360436 = iM33360436043604360436;
        int i4 = f1461043604360436;
        if (((f14600436043604360436 + i4) * i4) % f1463043604360436 == iM33360436043604360436) {
            throw inMobileFailedException;
        }
        f1461043604360436 = m33360436043604360436();
        f1462043604360436 = m33360436043604360436();
        throw inMobileFailedException;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѫѫ046B046Bѫѫѫ, reason: contains not printable characters */
    public final Object m3362046B046B(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        C0372 c0372;
        if (continuation instanceof C0372) {
            c0372 = (C0372) continuation;
            int i = c0372.f15220441044104410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0372.f15220441044104410441 = i - Integer.MIN_VALUE;
            } else {
                c0372 = new C0372(continuation);
            }
        } else {
            c0372 = new C0372(continuation);
        }
        Object objM27330472047204720472 = c0372.f152004410441044104410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0372.f15220441044104410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM27330472047204720472);
            if (str == null || StringsKt.isBlank(str)) {
                InvalidParameterException invalidParameterException = new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
                int i3 = f1461043604360436;
                if ((i3 * (f14600436043604360436 + i3)) % f1463043604360436 == 0) {
                    throw invalidParameterException;
                }
                f1461043604360436 = 89;
                f1462043604360436 = m33360436043604360436();
                throw invalidParameterException;
            }
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : DATA", "Data parameter is null or empty");
            }
            int i4 = f1461043604360436;
            if (((f14600436043604360436 + i4) * i4) % f1463043604360436 != f1462043604360436) {
                f1461043604360436 = 11;
                f1462043604360436 = 31;
            }
            m33300429042904290429();
            m332204290429042904290429();
            C0226 c0226 = C0226.f848043D043D043D043D043D;
            WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            c0372.f15210441044104410441 = this;
            c0372.f15230441044104410441 = bArr;
            c0372.f15220441044104410441 = 1;
            objM27330472047204720472 = c0226.m27330472047204720472(str, "allowed", whiteboxPolicyArr2, c0372);
            if (objM27330472047204720472 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) c0372.f15230441044104410441;
            this = (C0356) c0372.f15210441044104410441;
            ResultKt.throwOnFailure(objM27330472047204720472);
        }
        String str2 = (String) objM27330472047204720472;
        C0303 c0303 = this.f14690420;
        EnumC0279 enumC0279 = EnumC0279.f1081041C041C041C;
        int i5 = f1461043604360436;
        if (((f14600436043604360436 + i5) * i5) % f1463043604360436 != f1462043604360436) {
            f1461043604360436 = 17;
            f1462043604360436 = 88;
        }
        if (!c0303.m30790467(enumC0279, str2)) {
            throw new InMobileFailedException("FILE_DOES_NOT_EXIST", "The file does not exist in white box");
        }
        this.f14690420.m307304670467(enumC0279, str2, bArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѫѫ046Bѫѫѫѫ, reason: contains not printable characters */
    public final Object m3363046B(String str, byte[] bArr, String str2, String str3, String str4, Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
        C0370 c0370;
        C0370 c0371;
        String str5;
        Object objM3327042904290429;
        if (continuation instanceof C0370) {
            c0370 = (C0370) continuation;
            int i = c0370.f15020441044104410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0370.f15020441044104410441 = i - Integer.MIN_VALUE;
            } else {
                c0370 = new C0370(continuation);
            }
        } else {
            c0370 = new C0370(continuation);
        }
        Object obj = c0370.f1504044104410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0370.f15020441044104410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (str == null || str.length() == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : ACCOUNT_GUID", "AccountGUID is null or empty during initialize");
            }
            if (bArr == null || bArr.length == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : SERVER_KEYS_MESSAGE", "ServerKeysMessage is null or empty during initialize");
            }
            C0329 c0329 = this.f1465042004200420;
            c0370.f150104410441044104410441 = this;
            c0370.f15090441 = str;
            c0370.f150504410441 = bArr;
            c0370.f150704410441 = str2;
            c0370.f1503044104410441 = str3;
            c0370.f150804410441 = str4;
            c0370.f15020441044104410441 = 1;
            if (c0329.m3185040704070407(c0370) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str4 = (String) c0370.f150804410441;
            str3 = (String) c0370.f1503044104410441;
            str2 = (String) c0370.f150704410441;
            bArr = (byte[]) c0370.f150504410441;
            str = (String) c0370.f15090441;
            this = (C0356) c0370.f150104410441044104410441;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = f1461043604360436;
                int i4 = f14600436043604360436;
                int i5 = (i3 + i4) * i3;
                int i6 = f1463043604360436;
                if (((i4 + i3) * i3) % i6 != f1462043604360436) {
                    f1461043604360436 = 22;
                    f1462043604360436 = 72;
                }
                if (i5 % i6 != 0) {
                    f1461043604360436 = 22;
                    f1462043604360436 = m33360436043604360436();
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            String str6 = (String) c0370.f15090441;
            C0356 c0356 = (C0356) c0370.f150104410441044104410441;
            ResultKt.throwOnFailure(obj);
            str5 = str6;
            this = c0356;
            c0371 = c0370;
        }
        c0371.f150104410441044104410441 = null;
        c0371.f15090441 = null;
        c0371.f15020441044104410441 = 3;
        objM3327042904290429 = m3327042904290429(this, null, str5, c0371, 1, null);
        if (objM3327042904290429 != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objM3327042904290429;
        String str7 = str4;
        c0370.f150104410441044104410441 = this;
        c0370.f15090441 = str7;
        c0370.f150504410441 = null;
        c0370.f150704410441 = null;
        c0370.f1503044104410441 = null;
        c0370.f150804410441 = null;
        c0370.f15020441044104410441 = 2;
        C0370 c0372 = c0370;
        Object objM334104290429042904290429 = this.m334104290429042904290429(str, bArr, str2, str3, c0372);
        c0371 = c0372;
        int i7 = f1461043604360436;
        if ((i7 * (f14600436043604360436 + i7)) % f1463043604360436 != 0) {
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = m33360436043604360436();
        }
        if (objM334104290429042904290429 != coroutine_suspended) {
            str5 = str7;
            c0371.f150104410441044104410441 = null;
            c0371.f15090441 = null;
            c0371.f15020441044104410441 = 3;
            objM3327042904290429 = m3327042904290429(this, null, str5, c0371, 1, null);
            if (objM3327042904290429 != coroutine_suspended) {
                return objM3327042904290429;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѫѫѫ046Bѫѫѫ, reason: contains not printable characters */
    public final Object m3364046B(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileException, InMobileFailedException {
        C0379 c0379;
        if (continuation instanceof C0379) {
            c0379 = (C0379) continuation;
            int i = c0379.f154204410441;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0379.f154204410441 = i - Integer.MIN_VALUE;
            } else {
                c0379 = new C0379(continuation);
            }
        } else {
            c0379 = new C0379(continuation);
        }
        Object objM27330472047204720472 = c0379.f15410441044104410441;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0379.f154204410441;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM27330472047204720472);
            if (str != null) {
                boolean zIsBlank = StringsKt.isBlank(str);
                int i3 = f1461043604360436;
                if (((f14600436043604360436 + i3) * i3) % f1463043604360436 != f1462043604360436) {
                    f1461043604360436 = m33360436043604360436();
                    f1462043604360436 = m33360436043604360436();
                }
                if (!zIsBlank) {
                    m33300429042904290429();
                    m332204290429042904290429();
                    C0226 c0226 = C0226.f848043D043D043D043D043D;
                    WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                    c0379.f15400441044104410441 = this;
                    c0379.f154204410441 = 1;
                    objM27330472047204720472 = c0226.m27330472047204720472(str, "removed", whiteboxPolicyArr2, c0379);
                    if (objM27330472047204720472 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            InvalidParameterException invalidParameterException = new InvalidParameterException("MISSING_PARAMETER : NAME", "Name parameter is null or empty");
            int i4 = f1461043604360436;
            if (((f14600436043604360436 + i4) * i4) % f1463043604360436 == m333504360436043604360436()) {
                throw invalidParameterException;
            }
            f1461043604360436 = m33360436043604360436();
            f1462043604360436 = 15;
            throw invalidParameterException;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (C0356) c0379.f15400441044104410441;
        ResultKt.throwOnFailure(objM27330472047204720472);
        String str2 = (String) objM27330472047204720472;
        C0303 c0303 = this.f14690420;
        EnumC0279 enumC0279 = EnumC0279.f1081041C041C041C;
        if (c0303.m30790467(enumC0279, str2)) {
            this.f14690420.m3072046704670467(enumC0279, str2);
            return Unit.INSTANCE;
        }
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1461043604360436 = 19;
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        f1461043604360436 = 25;
                        throw new InMobileFailedException("FILE_DOES_NOT_EXIST", "The file does not exist in white box");
                    }
                }
            }
        }
    }
}
