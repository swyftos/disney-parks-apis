package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.ewcs.ConsentTokenErrorClassifier;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.google.gson.reflect.TypeToken;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InvalidParameterException;
import com.inmobile.InvalidResponseException;
import com.inmobile.MMEConstants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJC\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018Jm\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J=\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J-\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)JK\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010/Ju\u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\r2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010\f2\n\b\u0002\u00106\u001a\u0004\u0018\u000107H\u0086@ø\u0001\u0000¢\u0006\u0002\u00108J\u0019\u00109\u001a\u00020:2\u0006\u0010 \u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010;J%\u0010<\u001a\u00020:2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/inmobile/sse/MMECommon;", "", ConsentTokenErrorClassifier.CATEGORY_NETWORK, "Lcom/inmobile/sse/networking/NetworkRequestService;", "apiCore", "Lcom/inmobile/sse/core/api/ApiCore;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "(Lcom/inmobile/sse/networking/NetworkRequestService;Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "getFakeListRequestResponse", "", "", "requestList", "", "serverResponse", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFakeRegistrationResponse", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingMessagesFromServer", "Lcom/inmobile/InAuthenticateMessage;", "uID", "serverURL", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiate", "accountGuid", "serverKeysMessage", "", "applicationId", "advertisingId", "customMap", "serverUrl", "deviceToken", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListUpdate", "requestSelectionList", "deltaVersion", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAndHandlePayload", "data", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomerResponse", "response", "inAuthenticateMessage", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "logSelectionList", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregister", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1603#2,9:298\n1855#2:307\n1856#2:309\n1612#2:310\n1#3:308\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n*L\n78#1:298,9\n78#1:307\n78#1:309\n78#1:310\n78#1:308\n*E\n"})
public final class C0121 {

    /* JADX INFO: renamed from: Љ040904090409ЉЉ0409, reason: contains not printable characters */
    public static int f3970409040904090409 = 1;

    /* JADX INFO: renamed from: Љ0409Љ0409ЉЉ0409, reason: contains not printable characters */
    public static int f398040904090409 = 58;

    /* JADX INFO: renamed from: Љ0409ЉЉ0409Љ0409, reason: contains not printable characters */
    public static int f399040904090409 = 2;

    /* JADX INFO: renamed from: ЉЉ04090409ЉЉ0409, reason: contains not printable characters */
    public static int f400040904090409;

    /* JADX INFO: renamed from: З04170417ЗЗ04170417, reason: contains not printable characters */
    private final C0303 f4010417041704170417;

    /* JADX INFO: renamed from: З0417ЗЗЗ04170417, reason: contains not printable characters */
    private final C0356 f402041704170417;

    /* JADX INFO: renamed from: ЗЗ0417ЗЗ04170417, reason: contains not printable characters */
    private final C0487 f403041704170417;

    /* JADX INFO: renamed from: ЗЗЗЗЗ04170417, reason: contains not printable characters */
    private final C0483 f40404170417;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ααίίίίί, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3}, l = {217, 220, 223, 226}, m = "getFakeListRequestResponse", n = {"this", "requestList", "response", "this", "requestList", "response", "this", "requestList", "response", "response"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
    public static final class C0122 extends ContinuationImpl {

        /* JADX INFO: renamed from: З041704170417З04170417, reason: contains not printable characters */
        public Object f40504170417041704170417;

        /* JADX INFO: renamed from: З04170417З041704170417, reason: contains not printable characters */
        public int f40604170417041704170417;

        /* JADX INFO: renamed from: З0417З0417З04170417, reason: contains not printable characters */
        public Object f4070417041704170417;

        /* JADX INFO: renamed from: З0417ЗЗ041704170417, reason: contains not printable characters */
        public /* synthetic */ Object f4080417041704170417;

        /* JADX INFO: renamed from: ЗЗ04170417З04170417, reason: contains not printable characters */
        public Object f4090417041704170417;

        /* JADX INFO: renamed from: ЗЗЗ0417З04170417, reason: contains not printable characters */
        public Object f411041704170417;

        /* JADX INFO: renamed from: ЗЗЗЗ041704170417, reason: contains not printable characters */
        public Object f412041704170417;

        public C0122(Continuation<? super C0122> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Љ0409040904090409Љ0409, reason: contains not printable characters */
        public static int m223404090409040904090409() {
            return 1;
        }

        /* JADX INFO: renamed from: Љ0409Љ04090409Љ0409, reason: contains not printable characters */
        public static int m22350409040904090409() {
            return 75;
        }

        /* JADX INFO: renamed from: ЉЉ040904090409Љ0409, reason: contains not printable characters */
        public static int m22360409040904090409() {
            return 0;
        }

        /* JADX INFO: renamed from: ЉЉЉЉЉ04090409, reason: contains not printable characters */
        public static int m223704090409() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f4080417041704170417 = obj;
            this.f40604170417041704170417 |= Integer.MIN_VALUE;
            int iM22350409040904090409 = ((m22350409040904090409() + m223404090409040904090409()) * m22350409040904090409()) % m223704090409();
            m22360409040904090409();
            return C0121.m2222046F046F046F046F(C0121.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυυυϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0}, l = {237, 238}, m = "updateDeviceToken", n = {"this", "serverURL"}, s = {"L$0", "L$1"})
    public static final class C0123 extends ContinuationImpl {

        /* JADX INFO: renamed from: і0456іі0456іі, reason: contains not printable characters */
        public Object f41404560456;

        /* JADX INFO: renamed from: іі0456і0456іі, reason: contains not printable characters */
        public /* synthetic */ Object f41504560456;

        /* JADX INFO: renamed from: ііі04560456іі, reason: contains not printable characters */
        public int f41604560456;

        /* JADX INFO: renamed from: іііі0456іі, reason: contains not printable characters */
        public Object f4170456;

        public C0123(Continuation<? super C0123> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: а04300430ааа0430, reason: contains not printable characters */
        public static int m2238043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: а0430аааа0430, reason: contains not printable characters */
        public static int m223904300430() {
            return 94;
        }

        /* JADX INFO: renamed from: аа0430ааа0430, reason: contains not printable characters */
        public static int m224004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: ааа0430аа0430, reason: contains not printable characters */
        public static int m224104300430() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            int iM223904300430 = ((m223904300430() + m2238043004300430()) * m223904300430()) % m224104300430();
            m224004300430();
            this.f41504560456 = obj;
            this.f41604560456 |= Integer.MIN_VALUE;
            int iM223904300431 = m223904300430();
            int iM2238043004300430 = (iM223904300431 * (m2238043004300430() + iM223904300431)) % m224104300430();
            return C0121.this.m2231045C045C(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒυϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/MMECommon$sendCustomerResponse$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0124 extends TypeToken<Map<String, ?>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒϒϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/MMECommon$getPendingMessagesFromServer$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/inmobile/InAuthenticateMessage;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0125 extends TypeToken<List<? extends InAuthenticateMessage>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυϒυυϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1}, l = {62, 63, 67}, m = "unregister", n = {"this", "serverUrl", "$this$unregister_u24lambda_u240", "this"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class C0126 extends ContinuationImpl {

        /* JADX INFO: renamed from: і04560456іііі, reason: contains not printable characters */
        public Object f41804560456;

        /* JADX INFO: renamed from: і0456ііііі, reason: contains not printable characters */
        public Object f4200456;

        /* JADX INFO: renamed from: іі04560456ііі, reason: contains not printable characters */
        public int f42104560456;

        /* JADX INFO: renamed from: іі0456іііі, reason: contains not printable characters */
        public Object f4220456;

        /* JADX INFO: renamed from: ііі0456ііі, reason: contains not printable characters */
        public /* synthetic */ Object f4230456;

        public C0126(Continuation<? super C0126> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: а04300430а04300430а, reason: contains not printable characters */
        public static int m22420430043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: аа0430а04300430а, reason: contains not printable characters */
        public static int m2243043004300430() {
            return 43;
        }

        /* JADX INFO: renamed from: ааа043004300430а, reason: contains not printable characters */
        public static int m2244043004300430() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f4230456 = obj;
            int i = this.f42104560456;
            int iM2243043004300430 = m2243043004300430();
            int iM22420430043004300430 = (iM2243043004300430 * (m22420430043004300430() + iM2243043004300430)) % m2244043004300430();
            this.f42104560456 = i | Integer.MIN_VALUE;
            C0121 c0121 = C0121.this;
            int iM2243043004300431 = m2243043004300430();
            int iM22420430043004300431 = (iM2243043004300431 * (m22420430043004300430() + iM2243043004300431)) % m2244043004300430();
            return c0121.m2228045C045C(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυϒυϒϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {121, 122, Constants.DEFAULT_CARD_HEIGHT, 131, 144, 145, 155, 160}, m = "requestListUpdate", n = {"this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localRootVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localMwVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localLogConfigVersion"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class C0127 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѭ046D046D046Dѭ046Dѭ, reason: contains not printable characters */
        public Object f424046D046D046D046D;

        /* JADX INFO: renamed from: ѭ046D046Dѭѭ046Dѭ, reason: contains not printable characters */
        public Object f425046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭ046Dѭ046Dѭ, reason: contains not printable characters */
        public Object f426046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭѭѭ046Dѭ, reason: contains not printable characters */
        public Object f428046D046D;

        /* JADX INFO: renamed from: ѭѭ046D046Dѭ046Dѭ, reason: contains not printable characters */
        public Object f429046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046Dѭ046D046Dѭ, reason: contains not printable characters */
        public int f430046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046Dѭѭ046Dѭ, reason: contains not printable characters */
        public Object f431046D046D;

        /* JADX INFO: renamed from: ѭѭѭ046Dѭ046Dѭ, reason: contains not printable characters */
        public Object f432046D046D;

        /* JADX INFO: renamed from: ѭѭѭѭ046D046Dѭ, reason: contains not printable characters */
        public /* synthetic */ Object f433046D046D;

        public C0127(Continuation<? super C0127> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Љ0409Љ0409040904090409, reason: contains not printable characters */
        public static int m224504090409040904090409() {
            return 38;
        }

        /* JADX INFO: renamed from: ЉЉ04090409040904090409, reason: contains not printable characters */
        public static int m224604090409040904090409() {
            return 0;
        }

        /* JADX INFO: renamed from: а0430ааааа, reason: contains not printable characters */
        public static int m22470430() {
            return 1;
        }

        /* JADX INFO: renamed from: аа0430аааа, reason: contains not printable characters */
        public static int m22480430() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f433046D046D = obj;
            int i = this.f430046D046D046D;
            int iM224504090409040904090409 = ((m224504090409040904090409() + m22470430()) * m224504090409040904090409()) % m22480430();
            m224604090409040904090409();
            int iM2245040904090409040904010 = ((m224504090409040904090409() + m22470430()) * m224504090409040904090409()) % m22480430();
            m224604090409040904090409();
            this.f430046D046D046D = i | Integer.MIN_VALUE;
            return C0121.this.m2227045C045C(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυϒϒυϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0}, l = {192}, m = "sendAndHandlePayload", n = {"this"}, s = {"L$0"})
    public static final class C0128 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѭ046D046Dѭѭ046D046D, reason: contains not printable characters */
        public int f434046D046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭѭѭ046D046D, reason: contains not printable characters */
        public /* synthetic */ Object f435046D046D046D;

        /* JADX INFO: renamed from: ѭѭѭѭѭ046D046D, reason: contains not printable characters */
        public Object f437046D046D;

        public C0128(Continuation<? super C0128> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: а0430043004300430аа, reason: contains not printable characters */
        public static int m22490430043004300430() {
            return 36;
        }

        /* JADX INFO: renamed from: а0430ааа0430а, reason: contains not printable characters */
        public static int m225004300430() {
            return 2;
        }

        /* JADX INFO: renamed from: аа0430аа0430а, reason: contains not printable characters */
        public static int m225104300430() {
            return 0;
        }

        /* JADX INFO: renamed from: ааааа0430а, reason: contains not printable characters */
        public static int m22520430() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f435046D046D046D = obj;
            int i = this.f434046D046D046D046D;
            int iM22490430043004300430 = m22490430043004300430();
            if ((iM22490430043004300430 * (m22520430() + iM22490430043004300430)) % m225004300430() != 0) {
                int iM22490430043004300431 = ((m22490430043004300430() + m22520430()) * m22490430043004300430()) % m225004300430();
                m225104300430();
            }
            this.f434046D046D046D046D = i | Integer.MIN_VALUE;
            return C0121.m2220046F046F046F046F046F(C0121.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυϒϒϒϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1, 1, 2}, l = {202, 203, 204}, m = "getFakeRegistrationResponse", n = {"this", "fakeResponse", "this", "fakeResponse", "fakeResponse"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    public static final class C0129 extends ContinuationImpl {

        /* JADX INFO: renamed from: З0417З0417041704170417, reason: contains not printable characters */
        public Object f43804170417041704170417;

        /* JADX INFO: renamed from: ЗЗ04170417041704170417, reason: contains not printable characters */
        public Object f43904170417041704170417;

        /* JADX INFO: renamed from: ЗЗЗ0417041704170417, reason: contains not printable characters */
        public Object f4400417041704170417;

        /* JADX INFO: renamed from: ѭ046Dѭѭѭѭѭ, reason: contains not printable characters */
        public Object f442046D;

        /* JADX INFO: renamed from: ѭѭ046Dѭѭѭѭ, reason: contains not printable characters */
        public /* synthetic */ Object f443046D;

        /* JADX INFO: renamed from: ѭѭѭ046Dѭѭѭ, reason: contains not printable characters */
        public int f444046D;

        public C0129(Continuation<? super C0129> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Љ04090409ЉЉ04090409, reason: contains not printable characters */
        public static int m22530409040904090409() {
            return 1;
        }

        /* JADX INFO: renamed from: Љ0409ЉЉЉ04090409, reason: contains not printable characters */
        public static int m2254040904090409() {
            return 27;
        }

        /* JADX INFO: renamed from: ЉЉ0409ЉЉ04090409, reason: contains not printable characters */
        public static int m2255040904090409() {
            return 0;
        }

        /* JADX INFO: renamed from: ЉЉЉ0409Љ04090409, reason: contains not printable characters */
        public static int m2256040904090409() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            if (((m2254040904090409() + m22530409040904090409()) * m2254040904090409()) % m2256040904090409() != m2255040904090409()) {
                int iM2254040904090409 = ((m2254040904090409() + m22530409040904090409()) * m2254040904090409()) % m2256040904090409();
                m2255040904090409();
            }
            this.f443046D = obj;
            this.f444046D |= Integer.MIN_VALUE;
            return C0121.m2224046F046F046F046F(C0121.this, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒυυυϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0130 extends Lambda implements Function0<String> {

        /* JADX INFO: renamed from: і045604560456ііі, reason: contains not printable characters */
        public static final C0130 f445045604560456;

        static {
            int iM22580430043004300430 = m22580430043004300430();
            int iM225704300430043004300430 = (iM22580430043004300430 * (m225704300430043004300430() + iM22580430043004300430)) % m22600430();
            f445045604560456 = new C0130();
            int iM22580430043004300431 = ((m22580430043004300430() + m225704300430043004300430()) * m22580430043004300430()) % m22600430();
            m22590430043004300430();
        }

        public C0130() {
            super(0);
        }

        /* JADX INFO: renamed from: а04300430043004300430а, reason: contains not printable characters */
        public static int m225704300430043004300430() {
            return 1;
        }

        /* JADX INFO: renamed from: а0430а043004300430а, reason: contains not printable characters */
        public static int m22580430043004300430() {
            return 26;
        }

        /* JADX INFO: renamed from: аа0430043004300430а, reason: contains not printable characters */
        public static int m22590430043004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: аааааа0430, reason: contains not printable characters */
        public static int m22600430() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iM22580430043004300430 = m22580430043004300430();
            int iM225704300430043004300430 = (iM22580430043004300430 * (m225704300430043004300430() + iM22580430043004300430)) % m22600430();
            int iM22580430043004300431 = ((m22580430043004300430() + m225704300430043004300430()) * m22580430043004300430()) % m22600430();
            m22590430043004300430();
            return m2261046F046F046F046F046F();
        }

        /* JADX INFO: renamed from: ѯ046F046F046Fѯ046F046F, reason: contains not printable characters */
        public final String m2261046F046F046F046F046F() {
            int iM22580430043004300430 = ((m22580430043004300430() + m225704300430043004300430()) * m22580430043004300430()) % m22600430();
            m22590430043004300430();
            int iM22580430043004300431 = ((m22580430043004300430() + m225704300430043004300430()) * m22580430043004300430()) % m22600430();
            m22590430043004300430();
            return "Unregistration with the server failed. Cleanup will proceed anyway.";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒυυϒϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3", f = "MMECommon.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"acc"}, s = {"L$1"})
    @SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon$requestListUpdate$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1789#2,3:298\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon$requestListUpdate$3\n*L\n184#1:298,3\n*E\n"})
    public static final class C0131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, Object>>, Object> {

        /* JADX INFO: renamed from: ѭ046D046D046D046D046Dѭ, reason: contains not printable characters */
        public final /* synthetic */ Ref.BooleanRef f446046D046D046D046D046D;

        /* JADX INFO: renamed from: ѭ046D046Dѭ046D046Dѭ, reason: contains not printable characters */
        public Object f447046D046D046D046D;

        /* JADX INFO: renamed from: ѭ046D046Dѭѭѭ046D, reason: contains not printable characters */
        public final /* synthetic */ String f448046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭ046D046D046Dѭ, reason: contains not printable characters */
        public int f449046D046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭ046Dѭѭ046D, reason: contains not printable characters */
        public final /* synthetic */ List<String> f450046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭѭѭѭ046D, reason: contains not printable characters */
        public final /* synthetic */ List<String> f451046D046D;

        /* JADX INFO: renamed from: ѭѭ046D046D046D046Dѭ, reason: contains not printable characters */
        private /* synthetic */ Object f452046D046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046Dѭѭѭ046D, reason: contains not printable characters */
        public final /* synthetic */ C0121 f453046D046D;

        /* JADX INFO: renamed from: ѭѭѭ046D046D046Dѭ, reason: contains not printable characters */
        public Object f454046D046D046D;

        /* JADX INFO: renamed from: ѭѭѭ046Dѭѭ046D, reason: contains not printable characters */
        public final /* synthetic */ String f455046D046D;

        /* JADX INFO: renamed from: ѭѭѭѭѭѭ046D, reason: contains not printable characters */
        public final /* synthetic */ List<Deferred<Map<String, Object>>> f456046D;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒυυϒϒϒ$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$1", f = "MMECommon.kt", i = {}, l = {165, 168, 170}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ?>>, Object> {

            /* JADX INFO: renamed from: ѭ046D046D046Dѭѭ046D, reason: contains not printable characters */
            public final /* synthetic */ List<String> f457046D046D046D046D;

            /* JADX INFO: renamed from: ѭ046D046Dѭ046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ List<String> f458046D046D046D046D;

            /* JADX INFO: renamed from: ѭ046Dѭѭ046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ String f459046D046D046D;

            /* JADX INFO: renamed from: ѭѭ046D046Dѭѭ046D, reason: contains not printable characters */
            public int f460046D046D046D;

            /* JADX INFO: renamed from: ѭѭ046Dѭ046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ String f461046D046D046D;

            /* JADX INFO: renamed from: ѭѭѭѭ046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ C0121 f462046D046D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(List<String> list, C0121 c0121, String str, String str2, List<String> list2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.f457046D046D046D046D = list;
                this.f462046D046D = c0121;
                this.f459046D046D046D = str;
                this.f461046D046D046D = str2;
                this.f458046D046D046D046D = list2;
            }

            /* JADX INFO: renamed from: а043004300430ааа, reason: contains not printable characters */
            public static int m2267043004300430() {
                return 45;
            }

            /* JADX INFO: renamed from: а0430аа0430аа, reason: contains not printable characters */
            public static int m226804300430() {
                return 1;
            }

            /* JADX INFO: renamed from: аа0430а0430аа, reason: contains not printable characters */
            public static int m226904300430() {
                return 2;
            }

            /* JADX INFO: renamed from: аааа0430аа, reason: contains not printable characters */
            public static int m22700430() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.f457046D046D046D046D, this.f462046D046D, this.f459046D046D046D, this.f461046D046D046D, this.f458046D046D046D046D, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM2267043004300430 = ((m2267043004300430() + m226804300430()) * m2267043004300430()) % m226904300430();
                m22700430();
                return m2271046F046F046F((CoroutineScope) obj, (Continuation) obj2);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0082  */
            /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
            
                if (r7 == r0) goto L22;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Map map;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f460046D046D046D;
                int iM2267043004300430 = m2267043004300430();
                int iM226804300430 = (iM2267043004300430 * (m226804300430() + iM2267043004300430)) % m226904300430();
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.f457046D046D046D046D.remove("MW_SIG");
                    C0356 c0356M2226046F046F046F = C0121.m2226046F046F046F(this.f462046D046D);
                    List<String> listListOf = CollectionsKt.listOf("MW_SIG");
                    String str = this.f459046D046D046D;
                    this.f460046D046D046D = 1;
                    obj = c0356M2226046F046F046F.m335104290429(listListOf, str, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    map = (Map) obj;
                    int iM2267043004300431 = ((m2267043004300430() + m226804300430()) * m2267043004300430()) % m226904300430();
                    m22700430();
                    if (this.f457046D046D046D046D.isEmpty()) {
                        return map;
                    }
                    C0121 c0121 = this.f462046D046D;
                    List<String> list = this.f458046D046D046D046D;
                    this.f460046D046D046D = 3;
                    obj = C0121.m2222046F046F046F046F(c0121, list, map, this);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Map) obj;
                C0121 c0122 = this.f462046D046D;
                String str2 = this.f461046D046D046D;
                this.f460046D046D046D = 2;
                obj = C0121.m2220046F046F046F046F046F(c0122, str2, (byte[]) obj, this);
                if (obj != coroutine_suspended) {
                    map = (Map) obj;
                    int iM2267043004300432 = ((m2267043004300430() + m226804300430()) * m2267043004300430()) % m226904300430();
                    m22700430();
                    if (this.f457046D046D046D046D.isEmpty()) {
                        return map;
                    }
                    C0121 c0123 = this.f462046D046D;
                    List<String> list2 = this.f458046D046D046D046D;
                    this.f460046D046D046D = 3;
                    obj = C0121.m2222046F046F046F046F(c0123, list2, map, this);
                }
                return coroutine_suspended;
            }

            /* JADX INFO: renamed from: ѯѯѯ046Fѯ046F046F, reason: contains not printable characters */
            public final Object m2271046F046F046F(CoroutineScope coroutineScope, Continuation<? super Map<String, ?>> continuation) {
                int iM2267043004300430 = m2267043004300430();
                int iM226804300430 = (iM2267043004300430 * (m226804300430() + iM2267043004300430)) % m226904300430();
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒυυϒϒϒ$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$2", f = "MMECommon.kt", i = {}, l = {178, 179, 180}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ?>>, Object> {

            /* JADX INFO: renamed from: ѭ046D046D046D046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ String f463046D046D046D046D046D;

            /* JADX INFO: renamed from: ѭ046Dѭ046D046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ C0121 f464046D046D046D046D;

            /* JADX INFO: renamed from: ѭѭ046D046D046Dѭ046D, reason: contains not printable characters */
            public final /* synthetic */ List<String> f465046D046D046D046D;

            /* JADX INFO: renamed from: ѭѭѭ046D046Dѭ046D, reason: contains not printable characters */
            public int f466046D046D046D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C0121 c0121, List<String> list, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.f464046D046D046D046D = c0121;
                this.f465046D046D046D046D = list;
                this.f463046D046D046D046D046D = str;
            }

            /* JADX INFO: renamed from: а04300430а0430аа, reason: contains not printable characters */
            public static int m2272043004300430() {
                return 73;
            }

            /* JADX INFO: renamed from: а0430а04300430аа, reason: contains not printable characters */
            public static int m2273043004300430() {
                return 1;
            }

            /* JADX INFO: renamed from: аа043004300430аа, reason: contains not printable characters */
            public static int m2274043004300430() {
                return 2;
            }

            /* JADX INFO: renamed from: ааа04300430аа, reason: contains not printable characters */
            public static int m227504300430() {
                return 0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.f464046D046D046D046D, this.f465046D046D046D046D, this.f463046D046D046D046D046D, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iM2272043004300430 = m2272043004300430();
                int iM2273043004300430 = (iM2272043004300430 * (m2273043004300430() + iM2272043004300430)) % m2274043004300430();
                int iM2272043004300431 = m2272043004300430();
                int iM2273043004300431 = (iM2272043004300431 * (m2273043004300430() + iM2272043004300431)) % m2274043004300430();
                return m2276046F046F046F046F((CoroutineScope) obj, (Continuation) obj2);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
            
                if (r7 == r0) goto L18;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f466046D046D046D;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0356 c0356M2226046F046F046F = C0121.m2226046F046F046F(this.f464046D046D046D046D);
                    List<String> list = this.f465046D046D046D046D;
                    this.f466046D046D046D = 1;
                    obj = c0356M2226046F046F046F.m335504290429(list, null, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                C0121 c0121 = this.f464046D046D046D046D;
                List<String> list2 = this.f465046D046D046D046D;
                int iM2272043004300430 = ((m2272043004300430() + m2273043004300430()) * m2272043004300430()) % m2274043004300430();
                m227504300430();
                this.f466046D046D046D = 3;
                Object objM2222046F046F046F046F = C0121.m2222046F046F046F046F(c0121, list2, (Map) obj, this);
                if (objM2222046F046F046F046F != coroutine_suspended) {
                    return objM2222046F046F046F046F;
                }
                int iM2272043004300431 = m2272043004300430();
                int iM2273043004300430 = (iM2272043004300431 * (m2273043004300430() + iM2272043004300431)) % m2274043004300430();
                return coroutine_suspended;
                C0121 c0122 = this.f464046D046D046D046D;
                String str = this.f463046D046D046D046D046D;
                this.f466046D046D046D = 2;
                obj = C0121.m2220046F046F046F046F046F(c0122, str, (byte[]) obj, this);
            }

            /* JADX INFO: renamed from: ѯ046Fѯ046Fѯ046F046F, reason: contains not printable characters */
            public final Object m2276046F046F046F046F(CoroutineScope coroutineScope, Continuation<? super Map<String, ?>> continuation) {
                AnonymousClass2 anonymousClass2Create = create(coroutineScope, continuation);
                Unit unit = Unit.INSTANCE;
                int iM2272043004300430 = m2272043004300430();
                int iM2272043004300431 = m2272043004300430();
                int iM2273043004300430 = (iM2272043004300431 * (m2273043004300430() + iM2272043004300431)) % m2274043004300430();
                int iM2273043004300431 = (iM2272043004300430 * (m2273043004300430() + iM2272043004300430)) % m2274043004300430();
                return anonymousClass2Create.invokeSuspend(unit);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0131(Ref.BooleanRef booleanRef, List<Deferred<Map<String, Object>>> list, List<String> list2, C0121 c0121, String str, String str2, List<String> list3, Continuation<? super C0131> continuation) {
            super(2, continuation);
            this.f446046D046D046D046D046D = booleanRef;
            this.f456046D = list;
            this.f451046D046D = list2;
            this.f453046D046D = c0121;
            this.f448046D046D046D = str;
            this.f455046D046D = str2;
            this.f450046D046D046D = list3;
        }

        /* JADX INFO: renamed from: а04300430аааа, reason: contains not printable characters */
        public static int m226204300430() {
            return 11;
        }

        /* JADX INFO: renamed from: а0430а0430ааа, reason: contains not printable characters */
        public static int m226304300430() {
            return 2;
        }

        /* JADX INFO: renamed from: аа04300430ааа, reason: contains not printable characters */
        public static int m226404300430() {
            return 0;
        }

        /* JADX INFO: renamed from: ааа0430ааа, reason: contains not printable characters */
        public static int m22650430() {
            return 1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0131 c0131 = new C0131(this.f446046D046D046D046D046D, this.f456046D, this.f451046D046D, this.f453046D046D, this.f448046D046D046D, this.f455046D046D, this.f450046D046D046D, continuation);
            int iM226204300430 = m226204300430();
            int iM226204300431 = m226204300430();
            int iM22650430 = (iM226204300431 * (m22650430() + iM226204300431)) % m226304300430();
            int iM22650431 = (iM226204300430 * (m22650430() + iM226204300430)) % m226304300430();
            c0131.f452046D046D046D046D = obj;
            return c0131;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iM226204300430 = ((m226204300430() + m22650430()) * m226204300430()) % m226304300430();
            m226404300430();
            Object objM2266046F046F046F046F = m2266046F046F046F046F((CoroutineScope) obj, (Continuation) obj2);
            int iM226204300431 = ((m226204300430() + m22650430()) * m226204300430()) % m226304300430();
            m226404300430();
            return objM2266046F046F046F046F;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x008b  */
        /* JADX WARN: Code duplicated, block: B:19:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:21:0x00bf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x00c0  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00c0 -> B:23:0x00c1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0121.C0131.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: ѯѯ046F046Fѯ046F046F, reason: contains not printable characters */
        public final Object m2266046F046F046F046F(CoroutineScope coroutineScope, Continuation<? super Map<String, Object>> continuation) {
            int iM226204300430 = ((m226204300430() + m22650430()) * m226204300430()) % m226304300430();
            m226404300430();
            C0131 c0131Create = create(coroutineScope, continuation);
            Unit unit = Unit.INSTANCE;
            int iM226204300431 = ((m226204300430() + m22650430()) * m226204300430()) % m226304300430();
            m226404300430();
            return c0131Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒυϒυϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1}, l = {284, 286}, m = "sendCustomerResponse", n = {"this", "serverURL", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class C0132 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѭ046Dѭ046Dѭ046D046D, reason: contains not printable characters */
        public Object f468046D046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046D046Dѭ046D046D, reason: contains not printable characters */
        public /* synthetic */ Object f469046D046D046D046D;

        /* JADX INFO: renamed from: ѭѭѭ046Dѭ046D046D, reason: contains not printable characters */
        public Object f470046D046D046D;

        /* JADX INFO: renamed from: ѭѭѭѭ046D046D046D, reason: contains not printable characters */
        public int f471046D046D046D;

        public C0132(Continuation<? super C0132> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f469046D046D046D046D = obj;
            this.f471046D046D046D |= Integer.MIN_VALUE;
            return C0121.this.m2230045C045C(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒυϒϒϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1}, l = {247, 248}, m = "getPendingMessagesFromServer", n = {"this", "serverURL", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class C0133 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѭ046D046D046Dѭѭѭ, reason: contains not printable characters */
        public /* synthetic */ Object f472046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭ046Dѭѭѭ, reason: contains not printable characters */
        public Object f473046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭѭ046Dѭѭ, reason: contains not printable characters */
        public int f474046D046D;

        /* JADX INFO: renamed from: ѭѭ046D046Dѭѭѭ, reason: contains not printable characters */
        public Object f475046D046D;

        public C0133(Continuation<? super C0133> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Љ040904090409Љ04090409, reason: contains not printable characters */
        public static int m227704090409040904090409() {
            return 1;
        }

        /* JADX INFO: renamed from: Љ0409Љ0409Љ04090409, reason: contains not printable characters */
        public static int m22780409040904090409() {
            return 77;
        }

        /* JADX INFO: renamed from: ЉЉ04090409Љ04090409, reason: contains not printable characters */
        public static int m22790409040904090409() {
            return 0;
        }

        /* JADX INFO: renamed from: ЉЉЉЉ040904090409, reason: contains not printable characters */
        public static int m2280040904090409() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f472046D046D046D = obj;
            this.f474046D046D |= Integer.MIN_VALUE;
            C0121 c0121 = C0121.this;
            int iM22780409040904090409 = ((m22780409040904090409() + m227704090409040904090409()) * m22780409040904090409()) % m2280040904090409();
            m22790409040904090409();
            int iM227804090409040904010 = ((m22780409040904090409() + m227704090409040904090409()) * m22780409040904090409()) % m2280040904090409();
            m22790409040904090409();
            return c0121.m2229045C(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒϒυυϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1}, l = {97, 106}, m = "sendLogs", n = {"this", "serverURL", "updatedTransactionId", "this", "updatedTransactionId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class C0134 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѭ046D046Dѭ046D046D046D, reason: contains not printable characters */
        public Object f477046D046D046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭѭ046D046D046D, reason: contains not printable characters */
        public Object f479046D046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046D046D046D046D046D, reason: contains not printable characters */
        public int f480046D046D046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046Dѭ046D046D046D, reason: contains not printable characters */
        public Object f481046D046D046D046D;

        /* JADX INFO: renamed from: ѭѭѭ046D046D046D046D, reason: contains not printable characters */
        public /* synthetic */ Object f482046D046D046D046D;

        public C0134(Continuation<? super C0134> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: а043004300430а0430а, reason: contains not printable characters */
        public static int m22810430043004300430() {
            return 0;
        }

        /* JADX INFO: renamed from: а0430аа04300430а, reason: contains not printable characters */
        public static int m2282043004300430() {
            return 2;
        }

        /* JADX INFO: renamed from: аа04300430а0430а, reason: contains not printable characters */
        public static int m2283043004300430() {
            return 73;
        }

        /* JADX INFO: renamed from: аааа04300430а, reason: contains not printable characters */
        public static int m228404300430() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) {
            this.f482046D046D046D046D = obj;
            this.f480046D046D046D046D046D |= Integer.MIN_VALUE;
            int iM2283043004300430 = ((m2283043004300430() + m228404300430()) * m2283043004300430()) % m2282043004300430();
            m22810430043004300430();
            C0121 c0121 = C0121.this;
            int iM2283043004300431 = ((m2283043004300430() + m228404300430()) * m2283043004300430()) % m2282043004300430();
            m22810430043004300430();
            return c0121.m2233045C(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒϒϒυϒϒϒ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 2, 2, 3}, l = {40, DelegateType.PAST_VOYAGE_HEADER, DelegateType.PORT_ARRIVAL_CARD, 55}, m = "initiate", n = {"this", "customMap", "serverUrl", "deviceToken", "this", "serverUrl", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0"})
    public static final class C0135 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѭ046D046Dѭ046Dѭѭ, reason: contains not printable characters */
        public Object f484046D046D046D;

        /* JADX INFO: renamed from: ѭ046Dѭ046D046Dѭѭ, reason: contains not printable characters */
        public Object f485046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046D046D046Dѭѭ, reason: contains not printable characters */
        public /* synthetic */ Object f486046D046D046D;

        /* JADX INFO: renamed from: ѭѭ046Dѭ046Dѭѭ, reason: contains not printable characters */
        public Object f487046D046D;

        /* JADX INFO: renamed from: ѭѭѭ046D046Dѭѭ, reason: contains not printable characters */
        public Object f488046D046D;

        /* JADX INFO: renamed from: ѭѭѭѭѭ046Dѭ, reason: contains not printable characters */
        public int f489046D;

        public C0135(Continuation<? super C0135> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: Љ04090409Љ040904090409, reason: contains not printable characters */
        public static int m228504090409040904090409() {
            return 1;
        }

        /* JADX INFO: renamed from: Љ0409ЉЉ040904090409, reason: contains not printable characters */
        public static int m22860409040904090409() {
            return 12;
        }

        /* JADX INFO: renamed from: ЉЉ0409Љ040904090409, reason: contains not printable characters */
        public static int m22870409040904090409() {
            return 0;
        }

        /* JADX INFO: renamed from: ЉЉЉ0409040904090409, reason: contains not printable characters */
        public static int m22880409040904090409() {
            return 2;
        }

        public final Object invokeSuspend(Object obj) {
            this.f486046D046D046D = obj;
            int iM22860409040904090409 = m22860409040904090409();
            int iM228504090409040904090409 = (iM22860409040904090409 * (m228504090409040904090409() + iM22860409040904090409)) % m22880409040904090409();
            this.f489046D |= Integer.MIN_VALUE;
            C0121 c0121 = C0121.this;
            int iM228604090409040904010 = ((m22860409040904090409() + m228504090409040904090409()) * m22860409040904090409()) % m22880409040904090409();
            m22870409040904090409();
            return c0121.m2232045C(null, null, null, null, null, null, null, this);
        }
    }

    public C0121(C0483 c0483, C0356 c0356, C0487 c0487, C0303 c0303) {
        Intrinsics.checkNotNullParameter(c0483, ConsentTokenErrorClassifier.CATEGORY_NETWORK);
        Intrinsics.checkNotNullParameter(c0356, "apiCore");
        Intrinsics.checkNotNullParameter(c0487, "serializer");
        Intrinsics.checkNotNullParameter(c0303, "storage");
        this.f40404170417 = c0483;
        this.f402041704170417 = c0356;
        this.f403041704170417 = c0487;
        this.f4010417041704170417 = c0303;
    }

    /* JADX INFO: renamed from: Љ04090409Љ0409Љ0409, reason: contains not printable characters */
    public static int m22140409040904090409() {
        return 0;
    }

    /* JADX INFO: renamed from: ЉЉ0409Љ0409Љ0409, reason: contains not printable characters */
    public static int m2215040904090409() {
        return 79;
    }

    /* JADX INFO: renamed from: ЉЉЉ04090409Љ0409, reason: contains not printable characters */
    public static int m2216040904090409() {
        return 1;
    }

    /* JADX INFO: renamed from: ЉЉЉЉ0409Љ0409, reason: contains not printable characters */
    public static int m221704090409() {
        return 2;
    }

    /* JADX INFO: renamed from: ќ045C045C045Cќќќ, reason: contains not printable characters */
    public static /* synthetic */ Object m2218045C045C045C(C0121 c0121, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            mLEventType = null;
        }
        return c0121.m2233045C(list, map, str, str2, map2, mLEventType, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ќќќ045Cќќќ, reason: contains not printable characters */
    private final Object m2219045C(String str, byte[] bArr, Continuation<? super Map<String, ?>> continuation) {
        C0128 c0128;
        if (continuation instanceof C0128) {
            c0128 = (C0128) continuation;
            int i = c0128.f434046D046D046D046D;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0128.f434046D046D046D046D = i - Integer.MIN_VALUE;
            } else {
                c0128 = new C0128(continuation);
            }
        } else {
            c0128 = new C0128(continuation);
        }
        Object objM398904240424 = c0128.f435046D046D046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0128.f434046D046D046D046D;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM398904240424);
            C0483 c0483 = this.f40404170417;
            int i3 = f398040904090409;
            if ((i3 * (f3970409040904090409 + i3)) % f399040904090409 != 0) {
                f398040904090409 = m2215040904090409();
                f400040904090409 = 41;
            }
            c0128.f437046D046D = this;
            c0128.f434046D046D046D046D = 1;
            int i4 = f398040904090409;
            if ((i4 * (f3970409040904090409 + i4)) % f399040904090409 != 0) {
                f398040904090409 = 35;
                f400040904090409 = 78;
            }
            objM398904240424 = c0483.m398904240424(str, bArr, c0128);
            if (objM398904240424 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0121) c0128.f437046D046D;
            ResultKt.throwOnFailure(objM398904240424);
        }
        return this.f402041704170417.m33440429042904290429((byte[]) objM398904240424);
    }

    /* JADX INFO: renamed from: ѯ046F046Fѯ046F046F046F, reason: contains not printable characters */
    public static final /* synthetic */ Object m2220046F046F046F046F046F(C0121 c0121, String str, byte[] bArr, Continuation continuation) {
        int i = f398040904090409;
        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
            f398040904090409 = m2215040904090409();
            f400040904090409 = 22;
            if (((m2215040904090409() + f3970409040904090409) * m2215040904090409()) % f399040904090409 != f400040904090409) {
                f398040904090409 = 90;
                f400040904090409 = 28;
            }
        }
        return c0121.m2219045C(str, bArr, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:46:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:51:0x014f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:57:0x0173 A[PHI: r2 r9 r10
  0x0173: PHI (r2v14 java.util.List<java.lang.String>) = (r2v12 java.util.List<java.lang.String>), (r2v15 java.util.List<java.lang.String>) binds: [B:48:0x013a, B:56:0x016b] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r9v10 'this' rrdmyaixwdidvtq.αίαίίίί) = (r9v6 'this' rrdmyaixwdidvtq.αίαίίίί), (r9v14 'this' rrdmyaixwdidvtq.αίαίίίί) binds: [B:48:0x013a, B:56:0x016b] A[DONT_GENERATE, DONT_INLINE]
  0x0173: PHI (r10v8 java.util.Map) = (r10v6 java.util.Map), (r10v10 java.util.Map) binds: [B:48:0x013a, B:56:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x017b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0191  */
    /* JADX WARN: Code duplicated, block: B:65:0x019a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѯ046Fѯ046F046F046F046F, reason: contains not printable characters */
    private final Object m2221046F046F046F046F046F(List<String> list, Map<String, ?> map, Continuation<? super Map<String, ?>> continuation) {
        C0122 c0122;
        Map linkedHashMap;
        C0121 c0121;
        List<String> list2;
        Map map2;
        String str;
        List<String> list3;
        int i;
        List<String> list4;
        C0121 c0123;
        Map map3;
        String str2;
        Map map4;
        int i2;
        C0121 c0124;
        Map map5;
        String str3;
        String str4;
        Map map6;
        if (continuation instanceof C0122) {
            c0122 = (C0122) continuation;
            int i3 = c0122.f40604170417041704170417;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0122.f40604170417041704170417 = i3 - Integer.MIN_VALUE;
            } else {
                c0122 = new C0122(continuation);
            }
        } else {
            c0122 = new C0122(continuation);
        }
        int i4 = f398040904090409;
        if ((i4 * (f3970409040904090409 + i4)) % f399040904090409 != 0) {
            f398040904090409 = 74;
            f400040904090409 = m2215040904090409();
        }
        Object objM33460429042904290429 = c0122.f4080417041704170417;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c0122.f40604170417041704170417;
        if (i5 != 0) {
            if (i5 == 1) {
                str = (String) c0122.f412041704170417;
                map2 = (Map) c0122.f40504170417041704170417;
                linkedHashMap = (Map) c0122.f4090417041704170417;
                list2 = (List) c0122.f4070417041704170417;
                c0121 = (C0121) c0122.f411041704170417;
                ResultKt.throwOnFailure(objM33460429042904290429);
            } else {
                if (i5 == 2) {
                    str2 = (String) c0122.f412041704170417;
                    map3 = (Map) c0122.f40504170417041704170417;
                    linkedHashMap = (Map) c0122.f4090417041704170417;
                    list4 = (List) c0122.f4070417041704170417;
                    c0123 = (C0121) c0122.f411041704170417;
                    ResultKt.throwOnFailure(objM33460429042904290429);
                    Intrinsics.checkNotNull(objM33460429042904290429);
                    map3.put(str2, objM33460429042904290429);
                    this = c0123;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0356 c0356 = this.f402041704170417;
                        c0122.f411041704170417 = this;
                        c0122.f4070417041704170417 = list4;
                        c0122.f4090417041704170417 = map4;
                        i2 = f398040904090409;
                        if ((i2 * (f3970409040904090409 + i2)) % f399040904090409 != 0) {
                            f398040904090409 = 97;
                            f400040904090409 = m2215040904090409();
                        }
                        c0122.f40504170417041704170417 = map4;
                        c0122.f412041704170417 = "log_config";
                        c0122.f40604170417041704170417 = 3;
                        objM33460429042904290429 = c0356.m33460429042904290429("LOG_CONFIG", c0122);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            c0124 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objM33460429042904290429);
                            map4.put(str3, objM33460429042904290429);
                            map4 = map5;
                            this = c0124;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0356 c0357 = this.f402041704170417;
                            c0122.f411041704170417 = map4;
                            c0122.f4070417041704170417 = map4;
                            c0122.f4090417041704170417 = "model";
                            c0122.f40504170417041704170417 = null;
                            c0122.f412041704170417 = null;
                            c0122.f40604170417041704170417 = 4;
                            objM33460429042904290429 = c0357.m33460429042904290429("model", c0122);
                            if (objM33460429042904290429 != coroutine_suspended) {
                                str4 = "model";
                                map6 = map4;
                            }
                        }
                    } else {
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0356 c0358 = this.f402041704170417;
                        c0122.f411041704170417 = map4;
                        c0122.f4070417041704170417 = map4;
                        c0122.f4090417041704170417 = "model";
                        c0122.f40504170417041704170417 = null;
                        c0122.f412041704170417 = null;
                        c0122.f40604170417041704170417 = 4;
                        objM33460429042904290429 = c0358.m33460429042904290429("model", c0122);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i5 == 3) {
                    str3 = (String) c0122.f412041704170417;
                    map4 = (Map) c0122.f40504170417041704170417;
                    map5 = (Map) c0122.f4090417041704170417;
                    list4 = (List) c0122.f4070417041704170417;
                    c0124 = (C0121) c0122.f411041704170417;
                    ResultKt.throwOnFailure(objM33460429042904290429);
                    Intrinsics.checkNotNull(objM33460429042904290429);
                    map4.put(str3, objM33460429042904290429);
                    map4 = map5;
                    this = c0124;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0356 c0359 = this.f402041704170417;
                    c0122.f411041704170417 = map4;
                    c0122.f4070417041704170417 = map4;
                    c0122.f4090417041704170417 = "model";
                    c0122.f40504170417041704170417 = null;
                    c0122.f412041704170417 = null;
                    c0122.f40604170417041704170417 = 4;
                    objM33460429042904290429 = c0359.m33460429042904290429("model", c0122);
                    if (objM33460429042904290429 != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                    }
                    return coroutine_suspended;
                }
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c0122.f4090417041704170417;
                map4 = (Map) c0122.f4070417041704170417;
                map6 = (Map) c0122.f411041704170417;
                ResultKt.throwOnFailure(objM33460429042904290429);
            }
            Intrinsics.checkNotNull(objM33460429042904290429);
            map4.put(str4, objM33460429042904290429);
            return map6;
        }
        ResultKt.throwOnFailure(objM33460429042904290429);
        if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (C0449.m37690403(list, "ROOT_SIG", "root")) {
            C0356 c03510 = this.f402041704170417;
            c0122.f411041704170417 = this;
            c0122.f4070417041704170417 = list;
            c0122.f4090417041704170417 = linkedHashMap;
            c0122.f40504170417041704170417 = linkedHashMap;
            c0122.f412041704170417 = "root";
            c0122.f40604170417041704170417 = 1;
            objM33460429042904290429 = c03510.m33460429042904290429("ROOT_SIG", c0122);
            if (objM33460429042904290429 != coroutine_suspended) {
                c0121 = this;
                list2 = list;
                map2 = linkedHashMap;
                str = "root";
            }
        } else {
            list3 = list;
            i = f398040904090409;
            if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                f398040904090409 = 78;
                f400040904090409 = 34;
            }
            if (C0449.m37690403(list3, "MW_SIG", "malware")) {
                C0356 c03511 = this.f402041704170417;
                c0122.f411041704170417 = this;
                c0122.f4070417041704170417 = list;
                c0122.f4090417041704170417 = linkedHashMap;
                c0122.f40504170417041704170417 = linkedHashMap;
                c0122.f412041704170417 = "malware";
                c0122.f40604170417041704170417 = 2;
                objM33460429042904290429 = c03511.m33460429042904290429("MW_SIG", c0122);
                if (objM33460429042904290429 != coroutine_suspended) {
                    c0123 = this;
                    list4 = list;
                    map3 = linkedHashMap;
                    str2 = "malware";
                    Intrinsics.checkNotNull(objM33460429042904290429);
                    map3.put(str2, objM33460429042904290429);
                    this = c0123;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0356 c03512 = this.f402041704170417;
                        c0122.f411041704170417 = this;
                        c0122.f4070417041704170417 = list4;
                        c0122.f4090417041704170417 = map4;
                        i2 = f398040904090409;
                        if ((i2 * (f3970409040904090409 + i2)) % f399040904090409 != 0) {
                            f398040904090409 = 97;
                            f400040904090409 = m2215040904090409();
                        }
                        c0122.f40504170417041704170417 = map4;
                        c0122.f412041704170417 = "log_config";
                        c0122.f40604170417041704170417 = 3;
                        objM33460429042904290429 = c03512.m33460429042904290429("LOG_CONFIG", c0122);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            c0124 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objM33460429042904290429);
                            map4.put(str3, objM33460429042904290429);
                            map4 = map5;
                            this = c0124;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0356 c03513 = this.f402041704170417;
                            c0122.f411041704170417 = map4;
                            c0122.f4070417041704170417 = map4;
                            c0122.f4090417041704170417 = "model";
                            c0122.f40504170417041704170417 = null;
                            c0122.f412041704170417 = null;
                            c0122.f40604170417041704170417 = 4;
                            objM33460429042904290429 = c03513.m33460429042904290429("model", c0122);
                            if (objM33460429042904290429 != coroutine_suspended) {
                                str4 = "model";
                                map6 = map4;
                                Intrinsics.checkNotNull(objM33460429042904290429);
                                map4.put(str4, objM33460429042904290429);
                                return map6;
                            }
                        }
                    } else {
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0356 c03514 = this.f402041704170417;
                        c0122.f411041704170417 = map4;
                        c0122.f4070417041704170417 = map4;
                        c0122.f4090417041704170417 = "model";
                        c0122.f40504170417041704170417 = null;
                        c0122.f412041704170417 = null;
                        c0122.f40604170417041704170417 = 4;
                        objM33460429042904290429 = c03514.m33460429042904290429("model", c0122);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                            Intrinsics.checkNotNull(objM33460429042904290429);
                            map4.put(str4, objM33460429042904290429);
                            return map6;
                        }
                    }
                }
            } else {
                list4 = list;
                map4 = linkedHashMap;
                if (list4.contains("LOG_CONFIG")) {
                    C0356 c03515 = this.f402041704170417;
                    c0122.f411041704170417 = this;
                    c0122.f4070417041704170417 = list4;
                    c0122.f4090417041704170417 = map4;
                    i2 = f398040904090409;
                    if ((i2 * (f3970409040904090409 + i2)) % f399040904090409 != 0) {
                        f398040904090409 = 97;
                        f400040904090409 = m2215040904090409();
                    }
                    c0122.f40504170417041704170417 = map4;
                    c0122.f412041704170417 = "log_config";
                    c0122.f40604170417041704170417 = 3;
                    objM33460429042904290429 = c03515.m33460429042904290429("LOG_CONFIG", c0122);
                    if (objM33460429042904290429 != coroutine_suspended) {
                        c0124 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objM33460429042904290429);
                        map4.put(str3, objM33460429042904290429);
                        map4 = map5;
                        this = c0124;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0356 c03516 = this.f402041704170417;
                        c0122.f411041704170417 = map4;
                        c0122.f4070417041704170417 = map4;
                        c0122.f4090417041704170417 = "model";
                        c0122.f40504170417041704170417 = null;
                        c0122.f412041704170417 = null;
                        c0122.f40604170417041704170417 = 4;
                        objM33460429042904290429 = c03516.m33460429042904290429("model", c0122);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                            Intrinsics.checkNotNull(objM33460429042904290429);
                            map4.put(str4, objM33460429042904290429);
                            return map6;
                        }
                    }
                } else {
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0356 c03517 = this.f402041704170417;
                    c0122.f411041704170417 = map4;
                    c0122.f4070417041704170417 = map4;
                    c0122.f4090417041704170417 = "model";
                    c0122.f40504170417041704170417 = null;
                    c0122.f412041704170417 = null;
                    c0122.f40604170417041704170417 = 4;
                    objM33460429042904290429 = c03517.m33460429042904290429("model", c0122);
                    if (objM33460429042904290429 != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                        Intrinsics.checkNotNull(objM33460429042904290429);
                        map4.put(str4, objM33460429042904290429);
                        return map6;
                    }
                }
            }
        }
        return coroutine_suspended;
        Intrinsics.checkNotNull(objM33460429042904290429);
        map2.put(str, objM33460429042904290429);
        list = list2;
        this = c0121;
        list3 = list;
        i = f398040904090409;
        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
            f398040904090409 = 78;
            f400040904090409 = 34;
        }
        if (C0449.m37690403(list3, "MW_SIG", "malware")) {
            C0356 c03518 = this.f402041704170417;
            c0122.f411041704170417 = this;
            c0122.f4070417041704170417 = list;
            c0122.f4090417041704170417 = linkedHashMap;
            c0122.f40504170417041704170417 = linkedHashMap;
            c0122.f412041704170417 = "malware";
            c0122.f40604170417041704170417 = 2;
            objM33460429042904290429 = c03518.m33460429042904290429("MW_SIG", c0122);
            if (objM33460429042904290429 != coroutine_suspended) {
                c0123 = this;
                list4 = list;
                map3 = linkedHashMap;
                str2 = "malware";
                Intrinsics.checkNotNull(objM33460429042904290429);
                map3.put(str2, objM33460429042904290429);
                this = c0123;
                map4 = linkedHashMap;
                if (list4.contains("LOG_CONFIG")) {
                    C0356 c03519 = this.f402041704170417;
                    c0122.f411041704170417 = this;
                    c0122.f4070417041704170417 = list4;
                    c0122.f4090417041704170417 = map4;
                    i2 = f398040904090409;
                    if ((i2 * (f3970409040904090409 + i2)) % f399040904090409 != 0) {
                        f398040904090409 = 97;
                        f400040904090409 = m2215040904090409();
                    }
                    c0122.f40504170417041704170417 = map4;
                    c0122.f412041704170417 = "log_config";
                    c0122.f40604170417041704170417 = 3;
                    objM33460429042904290429 = c03519.m33460429042904290429("LOG_CONFIG", c0122);
                    if (objM33460429042904290429 != coroutine_suspended) {
                        c0124 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objM33460429042904290429);
                        map4.put(str3, objM33460429042904290429);
                        map4 = map5;
                        this = c0124;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0356 c035110 = this.f402041704170417;
                        c0122.f411041704170417 = map4;
                        c0122.f4070417041704170417 = map4;
                        c0122.f4090417041704170417 = "model";
                        c0122.f40504170417041704170417 = null;
                        c0122.f412041704170417 = null;
                        c0122.f40604170417041704170417 = 4;
                        objM33460429042904290429 = c035110.m33460429042904290429("model", c0122);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                            Intrinsics.checkNotNull(objM33460429042904290429);
                            map4.put(str4, objM33460429042904290429);
                            return map6;
                        }
                    }
                } else {
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0356 c035111 = this.f402041704170417;
                    c0122.f411041704170417 = map4;
                    c0122.f4070417041704170417 = map4;
                    c0122.f4090417041704170417 = "model";
                    c0122.f40504170417041704170417 = null;
                    c0122.f412041704170417 = null;
                    c0122.f40604170417041704170417 = 4;
                    objM33460429042904290429 = c035111.m33460429042904290429("model", c0122);
                    if (objM33460429042904290429 != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                        Intrinsics.checkNotNull(objM33460429042904290429);
                        map4.put(str4, objM33460429042904290429);
                        return map6;
                    }
                }
            }
        } else {
            list4 = list;
            map4 = linkedHashMap;
            if (list4.contains("LOG_CONFIG")) {
                C0356 c035112 = this.f402041704170417;
                c0122.f411041704170417 = this;
                c0122.f4070417041704170417 = list4;
                c0122.f4090417041704170417 = map4;
                i2 = f398040904090409;
                if ((i2 * (f3970409040904090409 + i2)) % f399040904090409 != 0) {
                    f398040904090409 = 97;
                    f400040904090409 = m2215040904090409();
                }
                c0122.f40504170417041704170417 = map4;
                c0122.f412041704170417 = "log_config";
                c0122.f40604170417041704170417 = 3;
                objM33460429042904290429 = c035112.m33460429042904290429("LOG_CONFIG", c0122);
                if (objM33460429042904290429 != coroutine_suspended) {
                    c0124 = this;
                    map5 = map4;
                    str3 = "log_config";
                    Intrinsics.checkNotNull(objM33460429042904290429);
                    map4.put(str3, objM33460429042904290429);
                    map4 = map5;
                    this = c0124;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0356 c035113 = this.f402041704170417;
                    c0122.f411041704170417 = map4;
                    c0122.f4070417041704170417 = map4;
                    c0122.f4090417041704170417 = "model";
                    c0122.f40504170417041704170417 = null;
                    c0122.f412041704170417 = null;
                    c0122.f40604170417041704170417 = 4;
                    objM33460429042904290429 = c035113.m33460429042904290429("model", c0122);
                    if (objM33460429042904290429 != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                        Intrinsics.checkNotNull(objM33460429042904290429);
                        map4.put(str4, objM33460429042904290429);
                        return map6;
                    }
                }
            } else {
                if (!list4.contains("model")) {
                    return map4;
                }
                C0356 c035114 = this.f402041704170417;
                c0122.f411041704170417 = map4;
                c0122.f4070417041704170417 = map4;
                c0122.f4090417041704170417 = "model";
                c0122.f40504170417041704170417 = null;
                c0122.f412041704170417 = null;
                c0122.f40604170417041704170417 = 4;
                objM33460429042904290429 = c035114.m33460429042904290429("model", c0122);
                if (objM33460429042904290429 != coroutine_suspended) {
                    str4 = "model";
                    map6 = map4;
                    Intrinsics.checkNotNull(objM33460429042904290429);
                    map4.put(str4, objM33460429042904290429);
                    return map6;
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: ѯ046Fѯѯ046F046F046F, reason: contains not printable characters */
    public static final /* synthetic */ Object m2222046F046F046F046F(C0121 c0121, List list, Map map, Continuation continuation) {
        int i = f398040904090409;
        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
            f398040904090409 = m2215040904090409();
            f400040904090409 = m2215040904090409();
        }
        int i2 = f398040904090409;
        if (((f3970409040904090409 + i2) * i2) % f399040904090409 != f400040904090409) {
            f398040904090409 = 45;
            f400040904090409 = m2215040904090409();
        }
        return c0121.m2221046F046F046F046F046F(list, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ѯѯ046F046F046F046F046F, reason: contains not printable characters */
    private final Object m2223046F046F046F046F046F(Continuation<? super Map<String, ?>> continuation) {
        C0129 c0129;
        Map linkedHashMap;
        C0121 c0121;
        String str;
        Map map;
        String str2;
        Map map2;
        Map map3;
        C0121 c0122;
        Object objM33460429042904290429;
        String str3;
        Map map4;
        Map map5;
        int i;
        if (continuation instanceof C0129) {
            c0129 = (C0129) continuation;
            int i2 = c0129.f444046D;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0129.f444046D = i2 - Integer.MIN_VALUE;
            } else {
                c0129 = new C0129(continuation);
            }
        } else {
            c0129 = new C0129(continuation);
        }
        Object objM334604290429042904210 = c0129.f443046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0129.f444046D;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objM334604290429042904210);
            linkedHashMap = new LinkedHashMap();
            C0356 c0356 = this.f402041704170417;
            c0129.f4400417041704170417 = this;
            c0129.f43804170417041704170417 = linkedHashMap;
            c0129.f43904170417041704170417 = linkedHashMap;
            c0129.f442046D = "root";
            c0129.f444046D = 1;
            objM334604290429042904210 = c0356.m33460429042904290429("ROOT_SIG", c0129);
            int i4 = f398040904090409;
            if (((f3970409040904090409 + i4) * i4) % f399040904090409 != f400040904090409) {
                f398040904090409 = m2215040904090409();
                f400040904090409 = 40;
            }
            if (objM334604290429042904210 != coroutine_suspended) {
                c0121 = this;
                str = "root";
                map = linkedHashMap;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str = (String) c0129.f442046D;
            linkedHashMap = (Map) c0129.f43904170417041704170417;
            map = (Map) c0129.f43804170417041704170417;
            c0121 = (C0121) c0129.f4400417041704170417;
            ResultKt.throwOnFailure(objM334604290429042904210);
        } else if (i3 == 2) {
            str2 = (String) c0129.f442046D;
            map2 = (Map) c0129.f43904170417041704170417;
            map3 = (Map) c0129.f43804170417041704170417;
            c0122 = (C0121) c0129.f4400417041704170417;
            ResultKt.throwOnFailure(objM334604290429042904210);
            Intrinsics.checkNotNull(objM334604290429042904210);
            map2.put(str2, objM334604290429042904210);
            C0356 c0357 = c0122.f402041704170417;
            c0129.f4400417041704170417 = map3;
            c0129.f43804170417041704170417 = map3;
            c0129.f43904170417041704170417 = "log_config";
            c0129.f442046D = null;
            c0129.f444046D = 3;
            objM33460429042904290429 = c0357.m33460429042904290429("LOG_CONFIG", c0129);
            if (objM33460429042904290429 != coroutine_suspended) {
                i = f398040904090409;
                if ((i * (f3970409040904090409 + i)) % f399040904090409 != 0) {
                    f398040904090409 = 72;
                    f400040904090409 = m2215040904090409();
                }
                return coroutine_suspended;
            }
            objM334604290429042904210 = objM33460429042904290429;
            str3 = "log_config";
            map4 = map3;
            map5 = map4;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c0129.f43904170417041704170417;
            map5 = (Map) c0129.f43804170417041704170417;
            map4 = (Map) c0129.f4400417041704170417;
            ResultKt.throwOnFailure(objM334604290429042904210);
        }
        Intrinsics.checkNotNull(objM334604290429042904210);
        map5.put(str3, objM334604290429042904210);
        return map4;
        Intrinsics.checkNotNull(objM334604290429042904210);
        linkedHashMap.put(str, objM334604290429042904210);
        C0356 c0358 = c0121.f402041704170417;
        c0129.f4400417041704170417 = c0121;
        c0129.f43804170417041704170417 = map;
        c0129.f43904170417041704170417 = map;
        c0129.f442046D = "malware";
        c0129.f444046D = 2;
        Object objM334604290429042904211 = c0358.m33460429042904290429("MW_SIG", c0129);
        if (objM334604290429042904211 != coroutine_suspended) {
            objM334604290429042904210 = objM334604290429042904211;
            str2 = "malware";
            map2 = map;
            map3 = map2;
            c0122 = c0121;
            Intrinsics.checkNotNull(objM334604290429042904210);
            map2.put(str2, objM334604290429042904210);
            C0356 c0359 = c0122.f402041704170417;
            c0129.f4400417041704170417 = map3;
            c0129.f43804170417041704170417 = map3;
            c0129.f43904170417041704170417 = "log_config";
            c0129.f442046D = null;
            c0129.f444046D = 3;
            objM33460429042904290429 = c0359.m33460429042904290429("LOG_CONFIG", c0129);
            if (objM33460429042904290429 != coroutine_suspended) {
                objM334604290429042904210 = objM33460429042904290429;
                str3 = "log_config";
                map4 = map3;
                map5 = map4;
                Intrinsics.checkNotNull(objM334604290429042904210);
                map5.put(str3, objM334604290429042904210);
                return map4;
            }
            i = f398040904090409;
            if ((i * (f3970409040904090409 + i)) % f399040904090409 != 0) {
                f398040904090409 = 72;
                f400040904090409 = m2215040904090409();
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: ѯѯ046Fѯ046F046F046F, reason: contains not printable characters */
    public static final /* synthetic */ Object m2224046F046F046F046F(C0121 c0121, Continuation continuation) {
        int i = f398040904090409;
        if (((f3970409040904090409 + i) * i) % f399040904090409 != m22140409040904090409()) {
            f398040904090409 = 74;
            f400040904090409 = m2215040904090409();
        }
        return c0121.m2223046F046F046F046F046F(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ѯѯѯ046F046F046F046F, reason: contains not printable characters */
    public static /* synthetic */ Object m2225046F046F046F046F(C0121 c0121, List list, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        int i2 = f398040904090409;
        int i3 = f3970409040904090409;
        int i4 = i2 * (i2 + i3);
        int i5 = f399040904090409;
        if (i4 % i5 != 0) {
            f398040904090409 = 88;
            f400040904090409 = 75;
            if (((i3 + 88) * 88) % i5 != 75) {
                f398040904090409 = m2215040904090409();
                f400040904090409 = m2215040904090409();
            }
        }
        return c0121.m2221046F046F046F046F046F(list, map, continuation);
    }

    /* JADX INFO: renamed from: ѯѯѯѯ046F046F046F, reason: contains not printable characters */
    public static final /* synthetic */ C0356 m2226046F046F046F(C0121 c0121) {
        C0356 c0356 = c0121.f402041704170417;
        int iM2215040904090409 = m2215040904090409();
        if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
            f398040904090409 = 56;
            f400040904090409 = m2215040904090409();
        }
        return c0356;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0206  */
    /* JADX WARN: Code duplicated, block: B:55:0x021b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0259 A[PHI: r1 r2 r4 r12 r13 r14
  0x0259: PHI (r1v15 kotlin.jvm.internal.Ref$BooleanRef) = (r1v7 kotlin.jvm.internal.Ref$BooleanRef), (r1v16 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:48:0x01e1, B:65:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x0259: PHI (r2v17 java.util.List) = (r2v9 java.util.List), (r2v22 java.util.List) binds: [B:48:0x01e1, B:65:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x0259: PHI (r4v17 java.lang.String) = (r4v7 java.lang.String), (r4v19 java.lang.String) binds: [B:48:0x01e1, B:65:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x0259: PHI (r12v27 java.lang.String) = (r12v18 java.lang.String), (r12v28 java.lang.String) binds: [B:48:0x01e1, B:65:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x0259: PHI (r13v22 java.util.List<java.lang.String>) = (r13v13 java.util.List<java.lang.String>), (r13v24 java.util.List<java.lang.String>) binds: [B:48:0x01e1, B:65:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x0259: PHI (r14v17 rrdmyaixwdidvtq.αίαίίίί) = (r14v10 rrdmyaixwdidvtq.αίαίίίί), (r14v18 rrdmyaixwdidvtq.αίαίίίί) binds: [B:48:0x01e1, B:65:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x025f  */
    /* JADX WARN: Code duplicated, block: B:71:0x027a  */
    /* JADX WARN: Code duplicated, block: B:75:0x029f  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:82:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:86:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0312 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0313  */
    /* JADX WARN: Code duplicated, block: B:95:0x032c  */
    /* JADX WARN: Code duplicated, block: B:99:0x034d A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x023a, code lost:
    
        if (r2 == r3) goto L98;
     */
    /* JADX INFO: renamed from: ќ045C045Cќќќќ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2227045C045C(List<String> list, String str, String str2, Continuation<? super Map<String, ?>> continuation) {
        C0127 c0127;
        List mutableList;
        C0121 c0121;
        List<String> list2;
        List list3;
        String str3;
        String str4;
        Ref.BooleanRef booleanRef;
        String str5;
        List<String> list4;
        Ref.BooleanRef booleanRef2;
        String str6;
        C0121 c0122;
        List list5;
        String str7;
        Object objM33460429042904290429;
        List list6;
        String str8;
        Object objM334604290429042904210;
        String str9;
        List list7;
        String str10;
        String str11;
        Object objM334604290429042904211;
        List list8;
        String str12;
        List<String> list9;
        C0121 c0123;
        String str13;
        Object objM334604290429042904212;
        List list10;
        String str14;
        int iM2215040904090409;
        Object objCoroutineScope;
        int i;
        Object objM2225046F046F046F046F;
        String str15;
        if (continuation instanceof C0127) {
            c0127 = (C0127) continuation;
            int i2 = c0127.f430046D046D046D;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0127.f430046D046D046D = i2 - Integer.MIN_VALUE;
            } else {
                c0127 = new C0127(continuation);
            }
        } else {
            c0127 = new C0127(continuation);
        }
        C0127 c0128 = c0127;
        Object objM334604290429042904213 = c0128.f433046D046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c0128.f430046D046D046D) {
            case 0:
                ResultKt.throwOnFailure(objM334604290429042904213);
                mutableList = CollectionsKt.toMutableList(list);
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                int i3 = f398040904090409;
                if ((i3 * (f3970409040904090409 + i3)) % f399040904090409 != 0) {
                    f398040904090409 = m2215040904090409();
                    f400040904090409 = m2215040904090409();
                }
                if (mutableList.isEmpty()) {
                    c0121 = this;
                    list2 = list;
                    list3 = mutableList;
                    str3 = str;
                    str4 = str2;
                    booleanRef = booleanRef3;
                    if (list3.isEmpty()) {
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        i = f398040904090409;
                        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                            f398040904090409 = m2215040904090409();
                            f400040904090409 = 30;
                        }
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 7;
                        objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                        if (objM2225046F046F046F046F != coroutine_suspended) {
                            return objM2225046F046F046F046F;
                        }
                    } else {
                        C0131 c0131 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                        iM2215040904090409 = m2215040904090409();
                        if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                            f398040904090409 = 87;
                            f400040904090409 = 27;
                        }
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 8;
                        objCoroutineScope = CoroutineScopeKt.coroutineScope(c0131, c0128);
                        if (objCoroutineScope != coroutine_suspended) {
                            return objCoroutineScope;
                        }
                    }
                } else if (C0449.m37690403(mutableList, "ROOT_SIG", "root")) {
                    C0356 c0356 = this.f402041704170417;
                    c0128.f428046D046D = this;
                    c0128.f431046D046D = list;
                    c0128.f425046D046D046D = str;
                    c0128.f432046D046D = str2;
                    c0128.f426046D046D046D = mutableList;
                    c0128.f429046D046D046D = booleanRef3;
                    c0128.f430046D046D046D = 1;
                    Object objM334604290429042904214 = c0356.m33460429042904290429("ROOT_SIG", c0128);
                    if (objM334604290429042904214 != coroutine_suspended) {
                        c0122 = this;
                        list5 = mutableList;
                        objM334604290429042904213 = objM334604290429042904214;
                        str5 = str;
                        list4 = list;
                        booleanRef2 = booleanRef3;
                        str6 = str2;
                        str7 = (String) objM334604290429042904213;
                        C0356 c0357 = c0122.f402041704170417;
                        c0128.f428046D046D = c0122;
                        c0128.f431046D046D = list4;
                        c0128.f425046D046D046D = str5;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = list5;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = str7;
                        c0128.f430046D046D046D = 2;
                        objM33460429042904290429 = c0357.m33460429042904290429("REMOTE_ROOT_SIG", c0128);
                        if (objM33460429042904290429 != coroutine_suspended) {
                            list6 = list5;
                            str8 = str7;
                            objM334604290429042904213 = objM33460429042904290429;
                            str10 = (String) objM334604290429042904213;
                            if (str10 != null && Intrinsics.areEqual(str10, str8)) {
                                list6.remove("ROOT_SIG");
                            }
                            mutableList = list6;
                            if (C0449.m37690403(mutableList, "MW_SIG", "malware")) {
                                C0356 c0358 = c0122.f402041704170417;
                                c0128.f428046D046D = c0122;
                                c0128.f431046D046D = list4;
                                c0128.f425046D046D046D = str5;
                                c0128.f432046D046D = str6;
                                c0128.f426046D046D046D = mutableList;
                                c0128.f429046D046D046D = booleanRef2;
                                c0128.f424046D046D046D046D = null;
                                if (((m2215040904090409() + f3970409040904090409) * m2215040904090409()) % f399040904090409 != f400040904090409) {
                                    f398040904090409 = m2215040904090409();
                                    f400040904090409 = 43;
                                }
                                c0128.f430046D046D046D = 3;
                                objM334604290429042904210 = c0358.m33460429042904290429("MW_SIG", c0128);
                                if (objM334604290429042904210 != coroutine_suspended) {
                                    str9 = str6;
                                    list7 = mutableList;
                                    objM334604290429042904213 = objM334604290429042904210;
                                    str11 = (String) objM334604290429042904213;
                                    C0356 c0359 = c0122.f402041704170417;
                                    c0128.f428046D046D = c0122;
                                    c0128.f431046D046D = list4;
                                    c0128.f425046D046D046D = str5;
                                    c0128.f432046D046D = str9;
                                    c0128.f426046D046D046D = list7;
                                    c0128.f429046D046D046D = booleanRef2;
                                    c0128.f424046D046D046D046D = str11;
                                    c0128.f430046D046D046D = 4;
                                    objM334604290429042904213 = c0359.m33460429042904290429("REMOTE_MW_SIG", c0128);
                                }
                                break;
                            } else if (mutableList.contains("LOG_CONFIG")) {
                                C0356 c03510 = c0122.f402041704170417;
                                c0128.f428046D046D = c0122;
                                c0128.f431046D046D = list4;
                                c0128.f425046D046D046D = str5;
                                c0128.f432046D046D = str6;
                                c0128.f426046D046D046D = mutableList;
                                c0128.f429046D046D046D = booleanRef2;
                                c0128.f424046D046D046D046D = null;
                                c0128.f430046D046D046D = 5;
                                objM334604290429042904211 = c03510.m33460429042904290429("LOG_CONFIG", c0128);
                                if (objM334604290429042904211 != coroutine_suspended) {
                                    List list11 = mutableList;
                                    objM334604290429042904213 = objM334604290429042904211;
                                    list8 = list11;
                                    str12 = str5;
                                    list9 = list4;
                                    c0123 = c0122;
                                    str13 = (String) objM334604290429042904213;
                                    C0356 c03511 = c0123.f402041704170417;
                                    c0128.f428046D046D = c0123;
                                    c0128.f431046D046D = list9;
                                    c0128.f425046D046D046D = str12;
                                    c0128.f432046D046D = str6;
                                    c0128.f426046D046D046D = list8;
                                    c0128.f429046D046D046D = booleanRef2;
                                    c0128.f424046D046D046D046D = str13;
                                    c0128.f430046D046D046D = 6;
                                    objM334604290429042904212 = c03511.m33460429042904290429("REMOTE_LOG_CONFIG", c0128);
                                    if (objM334604290429042904212 != coroutine_suspended) {
                                        list10 = list8;
                                        str14 = str13;
                                        objM334604290429042904213 = objM334604290429042904212;
                                        str15 = (String) objM334604290429042904213;
                                        if (str15 != null && Intrinsics.areEqual(str15, str14)) {
                                            list10.remove("LOG_CONFIG");
                                        }
                                        booleanRef = booleanRef2;
                                        str4 = str6;
                                        str3 = str12;
                                        list2 = list9;
                                        c0121 = c0123;
                                        list3 = list10;
                                        if (list3.isEmpty()) {
                                            c0128.f428046D046D = null;
                                            c0128.f431046D046D = null;
                                            c0128.f425046D046D046D = null;
                                            c0128.f432046D046D = null;
                                            i = f398040904090409;
                                            if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                                f398040904090409 = m2215040904090409();
                                                f400040904090409 = 30;
                                            }
                                            c0128.f426046D046D046D = null;
                                            c0128.f429046D046D046D = null;
                                            c0128.f424046D046D046D046D = null;
                                            c0128.f430046D046D046D = 7;
                                            objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                                            if (objM2225046F046F046F046F != coroutine_suspended) {
                                                return objM2225046F046F046F046F;
                                            }
                                        } else {
                                            C0131 c0132 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                                            iM2215040904090409 = m2215040904090409();
                                            if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                                f398040904090409 = 87;
                                                f400040904090409 = 27;
                                            }
                                            c0128.f428046D046D = null;
                                            c0128.f431046D046D = null;
                                            c0128.f425046D046D046D = null;
                                            c0128.f432046D046D = null;
                                            c0128.f426046D046D046D = null;
                                            c0128.f429046D046D046D = null;
                                            c0128.f424046D046D046D046D = null;
                                            c0128.f430046D046D046D = 8;
                                            objCoroutineScope = CoroutineScopeKt.coroutineScope(c0132, c0128);
                                            if (objCoroutineScope != coroutine_suspended) {
                                                return objCoroutineScope;
                                            }
                                        }
                                    }
                                }
                            } else {
                                list3 = mutableList;
                                str4 = str6;
                                str3 = str5;
                                list2 = list4;
                                c0121 = c0122;
                                booleanRef = booleanRef2;
                                if (list3.isEmpty()) {
                                    c0128.f428046D046D = null;
                                    c0128.f431046D046D = null;
                                    c0128.f425046D046D046D = null;
                                    c0128.f432046D046D = null;
                                    i = f398040904090409;
                                    if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                        f398040904090409 = m2215040904090409();
                                        f400040904090409 = 30;
                                    }
                                    c0128.f426046D046D046D = null;
                                    c0128.f429046D046D046D = null;
                                    c0128.f424046D046D046D046D = null;
                                    c0128.f430046D046D046D = 7;
                                    objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                                    if (objM2225046F046F046F046F != coroutine_suspended) {
                                        return objM2225046F046F046F046F;
                                    }
                                } else {
                                    C0131 c0133 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                                    iM2215040904090409 = m2215040904090409();
                                    if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                        f398040904090409 = 87;
                                        f400040904090409 = 27;
                                    }
                                    c0128.f428046D046D = null;
                                    c0128.f431046D046D = null;
                                    c0128.f425046D046D046D = null;
                                    c0128.f432046D046D = null;
                                    c0128.f426046D046D046D = null;
                                    c0128.f429046D046D046D = null;
                                    c0128.f424046D046D046D046D = null;
                                    c0128.f430046D046D046D = 8;
                                    objCoroutineScope = CoroutineScopeKt.coroutineScope(c0133, c0128);
                                    if (objCoroutineScope != coroutine_suspended) {
                                        return objCoroutineScope;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    str5 = str;
                    list4 = list;
                    booleanRef2 = booleanRef3;
                    str6 = str2;
                    c0122 = this;
                    if (C0449.m37690403(mutableList, "MW_SIG", "malware")) {
                        C0356 c03512 = c0122.f402041704170417;
                        c0128.f428046D046D = c0122;
                        c0128.f431046D046D = list4;
                        c0128.f425046D046D046D = str5;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = mutableList;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = null;
                        if (((m2215040904090409() + f3970409040904090409) * m2215040904090409()) % f399040904090409 != f400040904090409) {
                            f398040904090409 = m2215040904090409();
                            f400040904090409 = 43;
                        }
                        c0128.f430046D046D046D = 3;
                        objM334604290429042904210 = c03512.m33460429042904290429("MW_SIG", c0128);
                        if (objM334604290429042904210 != coroutine_suspended) {
                            str9 = str6;
                            list7 = mutableList;
                            objM334604290429042904213 = objM334604290429042904210;
                            str11 = (String) objM334604290429042904213;
                            C0356 c03513 = c0122.f402041704170417;
                            c0128.f428046D046D = c0122;
                            c0128.f431046D046D = list4;
                            c0128.f425046D046D046D = str5;
                            c0128.f432046D046D = str9;
                            c0128.f426046D046D046D = list7;
                            c0128.f429046D046D046D = booleanRef2;
                            c0128.f424046D046D046D046D = str11;
                            c0128.f430046D046D046D = 4;
                            objM334604290429042904213 = c03513.m33460429042904290429("REMOTE_MW_SIG", c0128);
                        }
                        break;
                    } else if (mutableList.contains("LOG_CONFIG")) {
                        C0356 c03514 = c0122.f402041704170417;
                        c0128.f428046D046D = c0122;
                        c0128.f431046D046D = list4;
                        c0128.f425046D046D046D = str5;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = mutableList;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 5;
                        objM334604290429042904211 = c03514.m33460429042904290429("LOG_CONFIG", c0128);
                        if (objM334604290429042904211 != coroutine_suspended) {
                            List list12 = mutableList;
                            objM334604290429042904213 = objM334604290429042904211;
                            list8 = list12;
                            str12 = str5;
                            list9 = list4;
                            c0123 = c0122;
                            str13 = (String) objM334604290429042904213;
                            C0356 c03515 = c0123.f402041704170417;
                            c0128.f428046D046D = c0123;
                            c0128.f431046D046D = list9;
                            c0128.f425046D046D046D = str12;
                            c0128.f432046D046D = str6;
                            c0128.f426046D046D046D = list8;
                            c0128.f429046D046D046D = booleanRef2;
                            c0128.f424046D046D046D046D = str13;
                            c0128.f430046D046D046D = 6;
                            objM334604290429042904212 = c03515.m33460429042904290429("REMOTE_LOG_CONFIG", c0128);
                            if (objM334604290429042904212 != coroutine_suspended) {
                                list10 = list8;
                                str14 = str13;
                                objM334604290429042904213 = objM334604290429042904212;
                                str15 = (String) objM334604290429042904213;
                                if (str15 != null) {
                                    list10.remove("LOG_CONFIG");
                                }
                                booleanRef = booleanRef2;
                                str4 = str6;
                                str3 = str12;
                                list2 = list9;
                                c0121 = c0123;
                                list3 = list10;
                                if (list3.isEmpty()) {
                                    c0128.f428046D046D = null;
                                    c0128.f431046D046D = null;
                                    c0128.f425046D046D046D = null;
                                    c0128.f432046D046D = null;
                                    i = f398040904090409;
                                    if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                        f398040904090409 = m2215040904090409();
                                        f400040904090409 = 30;
                                    }
                                    c0128.f426046D046D046D = null;
                                    c0128.f429046D046D046D = null;
                                    c0128.f424046D046D046D046D = null;
                                    c0128.f430046D046D046D = 7;
                                    objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                                    if (objM2225046F046F046F046F != coroutine_suspended) {
                                        return objM2225046F046F046F046F;
                                    }
                                } else {
                                    C0131 c0134 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                                    iM2215040904090409 = m2215040904090409();
                                    if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                        f398040904090409 = 87;
                                        f400040904090409 = 27;
                                    }
                                    c0128.f428046D046D = null;
                                    c0128.f431046D046D = null;
                                    c0128.f425046D046D046D = null;
                                    c0128.f432046D046D = null;
                                    c0128.f426046D046D046D = null;
                                    c0128.f429046D046D046D = null;
                                    c0128.f424046D046D046D046D = null;
                                    c0128.f430046D046D046D = 8;
                                    objCoroutineScope = CoroutineScopeKt.coroutineScope(c0134, c0128);
                                    if (objCoroutineScope != coroutine_suspended) {
                                        return objCoroutineScope;
                                    }
                                }
                            }
                        }
                    } else {
                        list3 = mutableList;
                        str4 = str6;
                        str3 = str5;
                        list2 = list4;
                        c0121 = c0122;
                        booleanRef = booleanRef2;
                        if (list3.isEmpty()) {
                            c0128.f428046D046D = null;
                            c0128.f431046D046D = null;
                            c0128.f425046D046D046D = null;
                            c0128.f432046D046D = null;
                            i = f398040904090409;
                            if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                f398040904090409 = m2215040904090409();
                                f400040904090409 = 30;
                            }
                            c0128.f426046D046D046D = null;
                            c0128.f429046D046D046D = null;
                            c0128.f424046D046D046D046D = null;
                            c0128.f430046D046D046D = 7;
                            objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                            if (objM2225046F046F046F046F != coroutine_suspended) {
                                return objM2225046F046F046F046F;
                            }
                        } else {
                            C0131 c0135 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                            iM2215040904090409 = m2215040904090409();
                            if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                f398040904090409 = 87;
                                f400040904090409 = 27;
                            }
                            c0128.f428046D046D = null;
                            c0128.f431046D046D = null;
                            c0128.f425046D046D046D = null;
                            c0128.f432046D046D = null;
                            c0128.f426046D046D046D = null;
                            c0128.f429046D046D046D = null;
                            c0128.f424046D046D046D046D = null;
                            c0128.f430046D046D046D = 8;
                            objCoroutineScope = CoroutineScopeKt.coroutineScope(c0135, c0128);
                            if (objCoroutineScope != coroutine_suspended) {
                                return objCoroutineScope;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) c0128.f429046D046D046D;
                List list13 = (List) c0128.f426046D046D046D;
                str6 = (String) c0128.f432046D046D;
                str5 = (String) c0128.f425046D046D046D;
                list4 = (List) c0128.f431046D046D;
                c0122 = (C0121) c0128.f428046D046D;
                ResultKt.throwOnFailure(objM334604290429042904213);
                booleanRef2 = booleanRef4;
                list5 = list13;
                str7 = (String) objM334604290429042904213;
                C0356 c03516 = c0122.f402041704170417;
                c0128.f428046D046D = c0122;
                c0128.f431046D046D = list4;
                c0128.f425046D046D046D = str5;
                c0128.f432046D046D = str6;
                c0128.f426046D046D046D = list5;
                c0128.f429046D046D046D = booleanRef2;
                c0128.f424046D046D046D046D = str7;
                c0128.f430046D046D046D = 2;
                objM33460429042904290429 = c03516.m33460429042904290429("REMOTE_ROOT_SIG", c0128);
                if (objM33460429042904290429 != coroutine_suspended) {
                    list6 = list5;
                    str8 = str7;
                    objM334604290429042904213 = objM33460429042904290429;
                    str10 = (String) objM334604290429042904213;
                    if (str10 != null) {
                        list6.remove("ROOT_SIG");
                    }
                    mutableList = list6;
                    if (C0449.m37690403(mutableList, "MW_SIG", "malware")) {
                        C0356 c03517 = c0122.f402041704170417;
                        c0128.f428046D046D = c0122;
                        c0128.f431046D046D = list4;
                        c0128.f425046D046D046D = str5;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = mutableList;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = null;
                        if (((m2215040904090409() + f3970409040904090409) * m2215040904090409()) % f399040904090409 != f400040904090409) {
                            f398040904090409 = m2215040904090409();
                            f400040904090409 = 43;
                        }
                        c0128.f430046D046D046D = 3;
                        objM334604290429042904210 = c03517.m33460429042904290429("MW_SIG", c0128);
                        if (objM334604290429042904210 != coroutine_suspended) {
                            str9 = str6;
                            list7 = mutableList;
                            objM334604290429042904213 = objM334604290429042904210;
                            str11 = (String) objM334604290429042904213;
                            C0356 c03518 = c0122.f402041704170417;
                            c0128.f428046D046D = c0122;
                            c0128.f431046D046D = list4;
                            c0128.f425046D046D046D = str5;
                            c0128.f432046D046D = str9;
                            c0128.f426046D046D046D = list7;
                            c0128.f429046D046D046D = booleanRef2;
                            c0128.f424046D046D046D046D = str11;
                            c0128.f430046D046D046D = 4;
                            objM334604290429042904213 = c03518.m33460429042904290429("REMOTE_MW_SIG", c0128);
                        }
                        break;
                    } else if (mutableList.contains("LOG_CONFIG")) {
                        C0356 c03519 = c0122.f402041704170417;
                        c0128.f428046D046D = c0122;
                        c0128.f431046D046D = list4;
                        c0128.f425046D046D046D = str5;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = mutableList;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 5;
                        objM334604290429042904211 = c03519.m33460429042904290429("LOG_CONFIG", c0128);
                        if (objM334604290429042904211 != coroutine_suspended) {
                            List list14 = mutableList;
                            objM334604290429042904213 = objM334604290429042904211;
                            list8 = list14;
                            str12 = str5;
                            list9 = list4;
                            c0123 = c0122;
                            str13 = (String) objM334604290429042904213;
                            C0356 c035110 = c0123.f402041704170417;
                            c0128.f428046D046D = c0123;
                            c0128.f431046D046D = list9;
                            c0128.f425046D046D046D = str12;
                            c0128.f432046D046D = str6;
                            c0128.f426046D046D046D = list8;
                            c0128.f429046D046D046D = booleanRef2;
                            c0128.f424046D046D046D046D = str13;
                            c0128.f430046D046D046D = 6;
                            objM334604290429042904212 = c035110.m33460429042904290429("REMOTE_LOG_CONFIG", c0128);
                            if (objM334604290429042904212 != coroutine_suspended) {
                                list10 = list8;
                                str14 = str13;
                                objM334604290429042904213 = objM334604290429042904212;
                                str15 = (String) objM334604290429042904213;
                                if (str15 != null) {
                                    list10.remove("LOG_CONFIG");
                                }
                                booleanRef = booleanRef2;
                                str4 = str6;
                                str3 = str12;
                                list2 = list9;
                                c0121 = c0123;
                                list3 = list10;
                                if (list3.isEmpty()) {
                                    c0128.f428046D046D = null;
                                    c0128.f431046D046D = null;
                                    c0128.f425046D046D046D = null;
                                    c0128.f432046D046D = null;
                                    i = f398040904090409;
                                    if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                        f398040904090409 = m2215040904090409();
                                        f400040904090409 = 30;
                                    }
                                    c0128.f426046D046D046D = null;
                                    c0128.f429046D046D046D = null;
                                    c0128.f424046D046D046D046D = null;
                                    c0128.f430046D046D046D = 7;
                                    objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                                    if (objM2225046F046F046F046F != coroutine_suspended) {
                                        return objM2225046F046F046F046F;
                                    }
                                } else {
                                    C0131 c0136 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                                    iM2215040904090409 = m2215040904090409();
                                    if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                        f398040904090409 = 87;
                                        f400040904090409 = 27;
                                    }
                                    c0128.f428046D046D = null;
                                    c0128.f431046D046D = null;
                                    c0128.f425046D046D046D = null;
                                    c0128.f432046D046D = null;
                                    c0128.f426046D046D046D = null;
                                    c0128.f429046D046D046D = null;
                                    c0128.f424046D046D046D046D = null;
                                    c0128.f430046D046D046D = 8;
                                    objCoroutineScope = CoroutineScopeKt.coroutineScope(c0136, c0128);
                                    if (objCoroutineScope != coroutine_suspended) {
                                        return objCoroutineScope;
                                    }
                                }
                            }
                        }
                    } else {
                        list3 = mutableList;
                        str4 = str6;
                        str3 = str5;
                        list2 = list4;
                        c0121 = c0122;
                        booleanRef = booleanRef2;
                        if (list3.isEmpty()) {
                            c0128.f428046D046D = null;
                            c0128.f431046D046D = null;
                            c0128.f425046D046D046D = null;
                            c0128.f432046D046D = null;
                            i = f398040904090409;
                            if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                f398040904090409 = m2215040904090409();
                                f400040904090409 = 30;
                            }
                            c0128.f426046D046D046D = null;
                            c0128.f429046D046D046D = null;
                            c0128.f424046D046D046D046D = null;
                            c0128.f430046D046D046D = 7;
                            objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                            if (objM2225046F046F046F046F != coroutine_suspended) {
                                return objM2225046F046F046F046F;
                            }
                        } else {
                            C0131 c0137 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                            iM2215040904090409 = m2215040904090409();
                            if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                f398040904090409 = 87;
                                f400040904090409 = 27;
                            }
                            c0128.f428046D046D = null;
                            c0128.f431046D046D = null;
                            c0128.f425046D046D046D = null;
                            c0128.f432046D046D = null;
                            c0128.f426046D046D046D = null;
                            c0128.f429046D046D046D = null;
                            c0128.f424046D046D046D046D = null;
                            c0128.f430046D046D046D = 8;
                            objCoroutineScope = CoroutineScopeKt.coroutineScope(c0137, c0128);
                            if (objCoroutineScope != coroutine_suspended) {
                                return objCoroutineScope;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                str8 = (String) c0128.f424046D046D046D046D;
                booleanRef2 = (Ref.BooleanRef) c0128.f429046D046D046D;
                List list15 = (List) c0128.f426046D046D046D;
                String str16 = (String) c0128.f432046D046D;
                String str17 = (String) c0128.f425046D046D046D;
                List<String> list16 = (List) c0128.f431046D046D;
                C0121 c0124 = (C0121) c0128.f428046D046D;
                ResultKt.throwOnFailure(objM334604290429042904213);
                list6 = list15;
                str6 = str16;
                str5 = str17;
                list4 = list16;
                c0122 = c0124;
                str10 = (String) objM334604290429042904213;
                if (str10 != null) {
                    list6.remove("ROOT_SIG");
                }
                mutableList = list6;
                if (C0449.m37690403(mutableList, "MW_SIG", "malware")) {
                    C0356 c035111 = c0122.f402041704170417;
                    c0128.f428046D046D = c0122;
                    c0128.f431046D046D = list4;
                    c0128.f425046D046D046D = str5;
                    c0128.f432046D046D = str6;
                    c0128.f426046D046D046D = mutableList;
                    c0128.f429046D046D046D = booleanRef2;
                    c0128.f424046D046D046D046D = null;
                    if (((m2215040904090409() + f3970409040904090409) * m2215040904090409()) % f399040904090409 != f400040904090409) {
                        f398040904090409 = m2215040904090409();
                        f400040904090409 = 43;
                    }
                    c0128.f430046D046D046D = 3;
                    objM334604290429042904210 = c035111.m33460429042904290429("MW_SIG", c0128);
                    if (objM334604290429042904210 != coroutine_suspended) {
                        str9 = str6;
                        list7 = mutableList;
                        objM334604290429042904213 = objM334604290429042904210;
                        str11 = (String) objM334604290429042904213;
                        C0356 c035112 = c0122.f402041704170417;
                        c0128.f428046D046D = c0122;
                        c0128.f431046D046D = list4;
                        c0128.f425046D046D046D = str5;
                        c0128.f432046D046D = str9;
                        c0128.f426046D046D046D = list7;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = str11;
                        c0128.f430046D046D046D = 4;
                        objM334604290429042904213 = c035112.m33460429042904290429("REMOTE_MW_SIG", c0128);
                    }
                    break;
                } else if (mutableList.contains("LOG_CONFIG")) {
                    C0356 c035113 = c0122.f402041704170417;
                    c0128.f428046D046D = c0122;
                    c0128.f431046D046D = list4;
                    c0128.f425046D046D046D = str5;
                    c0128.f432046D046D = str6;
                    c0128.f426046D046D046D = mutableList;
                    c0128.f429046D046D046D = booleanRef2;
                    c0128.f424046D046D046D046D = null;
                    c0128.f430046D046D046D = 5;
                    objM334604290429042904211 = c035113.m33460429042904290429("LOG_CONFIG", c0128);
                    if (objM334604290429042904211 != coroutine_suspended) {
                        List list17 = mutableList;
                        objM334604290429042904213 = objM334604290429042904211;
                        list8 = list17;
                        str12 = str5;
                        list9 = list4;
                        c0123 = c0122;
                        str13 = (String) objM334604290429042904213;
                        C0356 c035114 = c0123.f402041704170417;
                        c0128.f428046D046D = c0123;
                        c0128.f431046D046D = list9;
                        c0128.f425046D046D046D = str12;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = list8;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = str13;
                        c0128.f430046D046D046D = 6;
                        objM334604290429042904212 = c035114.m33460429042904290429("REMOTE_LOG_CONFIG", c0128);
                        if (objM334604290429042904212 != coroutine_suspended) {
                            list10 = list8;
                            str14 = str13;
                            objM334604290429042904213 = objM334604290429042904212;
                            str15 = (String) objM334604290429042904213;
                            if (str15 != null) {
                                list10.remove("LOG_CONFIG");
                            }
                            booleanRef = booleanRef2;
                            str4 = str6;
                            str3 = str12;
                            list2 = list9;
                            c0121 = c0123;
                            list3 = list10;
                            if (list3.isEmpty()) {
                                c0128.f428046D046D = null;
                                c0128.f431046D046D = null;
                                c0128.f425046D046D046D = null;
                                c0128.f432046D046D = null;
                                i = f398040904090409;
                                if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                    f398040904090409 = m2215040904090409();
                                    f400040904090409 = 30;
                                }
                                c0128.f426046D046D046D = null;
                                c0128.f429046D046D046D = null;
                                c0128.f424046D046D046D046D = null;
                                c0128.f430046D046D046D = 7;
                                objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                                if (objM2225046F046F046F046F != coroutine_suspended) {
                                    return objM2225046F046F046F046F;
                                }
                            } else {
                                C0131 c0138 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                                iM2215040904090409 = m2215040904090409();
                                if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                    f398040904090409 = 87;
                                    f400040904090409 = 27;
                                }
                                c0128.f428046D046D = null;
                                c0128.f431046D046D = null;
                                c0128.f425046D046D046D = null;
                                c0128.f432046D046D = null;
                                c0128.f426046D046D046D = null;
                                c0128.f429046D046D046D = null;
                                c0128.f424046D046D046D046D = null;
                                c0128.f430046D046D046D = 8;
                                objCoroutineScope = CoroutineScopeKt.coroutineScope(c0138, c0128);
                                if (objCoroutineScope != coroutine_suspended) {
                                    return objCoroutineScope;
                                }
                            }
                        }
                    }
                } else {
                    list3 = mutableList;
                    str4 = str6;
                    str3 = str5;
                    list2 = list4;
                    c0121 = c0122;
                    booleanRef = booleanRef2;
                    if (list3.isEmpty()) {
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        i = f398040904090409;
                        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                            f398040904090409 = m2215040904090409();
                            f400040904090409 = 30;
                        }
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 7;
                        objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                        if (objM2225046F046F046F046F != coroutine_suspended) {
                            return objM2225046F046F046F046F;
                        }
                    } else {
                        C0131 c0139 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                        iM2215040904090409 = m2215040904090409();
                        if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                            f398040904090409 = 87;
                            f400040904090409 = 27;
                        }
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 8;
                        objCoroutineScope = CoroutineScopeKt.coroutineScope(c0139, c0128);
                        if (objCoroutineScope != coroutine_suspended) {
                            return objCoroutineScope;
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) c0128.f429046D046D046D;
                List list18 = (List) c0128.f426046D046D046D;
                String str18 = (String) c0128.f432046D046D;
                String str19 = (String) c0128.f425046D046D046D;
                List<String> list19 = (List) c0128.f431046D046D;
                C0121 c0125 = (C0121) c0128.f428046D046D;
                ResultKt.throwOnFailure(objM334604290429042904213);
                c0122 = c0125;
                list4 = list19;
                str5 = str19;
                str9 = str18;
                list7 = list18;
                booleanRef2 = booleanRef5;
                str11 = (String) objM334604290429042904213;
                C0356 c035115 = c0122.f402041704170417;
                c0128.f428046D046D = c0122;
                c0128.f431046D046D = list4;
                c0128.f425046D046D046D = str5;
                c0128.f432046D046D = str9;
                c0128.f426046D046D046D = list7;
                c0128.f429046D046D046D = booleanRef2;
                c0128.f424046D046D046D046D = str11;
                c0128.f430046D046D046D = 4;
                objM334604290429042904213 = c035115.m33460429042904290429("REMOTE_MW_SIG", c0128);
                break;
            case 4:
                str11 = (String) c0128.f424046D046D046D046D;
                booleanRef2 = (Ref.BooleanRef) c0128.f429046D046D046D;
                list7 = (List) c0128.f426046D046D046D;
                str9 = (String) c0128.f432046D046D;
                str5 = (String) c0128.f425046D046D046D;
                list4 = (List) c0128.f431046D046D;
                c0122 = (C0121) c0128.f428046D046D;
                ResultKt.throwOnFailure(objM334604290429042904213);
                if (Intrinsics.areEqual((String) objM334604290429042904213, str11)) {
                    list7.remove("MW_SIG");
                } else if (C0303.m3059046704670467(c0122.f4010417041704170417, "mwSigListVersion", null, 2, null) != null) {
                    booleanRef2.element = true;
                }
                mutableList = list7;
                str6 = str9;
                if (mutableList.contains("LOG_CONFIG")) {
                    C0356 c035116 = c0122.f402041704170417;
                    c0128.f428046D046D = c0122;
                    c0128.f431046D046D = list4;
                    c0128.f425046D046D046D = str5;
                    c0128.f432046D046D = str6;
                    c0128.f426046D046D046D = mutableList;
                    c0128.f429046D046D046D = booleanRef2;
                    c0128.f424046D046D046D046D = null;
                    c0128.f430046D046D046D = 5;
                    objM334604290429042904211 = c035116.m33460429042904290429("LOG_CONFIG", c0128);
                    if (objM334604290429042904211 != coroutine_suspended) {
                        List list110 = mutableList;
                        objM334604290429042904213 = objM334604290429042904211;
                        list8 = list110;
                        str12 = str5;
                        list9 = list4;
                        c0123 = c0122;
                        str13 = (String) objM334604290429042904213;
                        C0356 c035117 = c0123.f402041704170417;
                        c0128.f428046D046D = c0123;
                        c0128.f431046D046D = list9;
                        c0128.f425046D046D046D = str12;
                        c0128.f432046D046D = str6;
                        c0128.f426046D046D046D = list8;
                        c0128.f429046D046D046D = booleanRef2;
                        c0128.f424046D046D046D046D = str13;
                        c0128.f430046D046D046D = 6;
                        objM334604290429042904212 = c035117.m33460429042904290429("REMOTE_LOG_CONFIG", c0128);
                        if (objM334604290429042904212 != coroutine_suspended) {
                            list10 = list8;
                            str14 = str13;
                            objM334604290429042904213 = objM334604290429042904212;
                            str15 = (String) objM334604290429042904213;
                            if (str15 != null) {
                                list10.remove("LOG_CONFIG");
                            }
                            booleanRef = booleanRef2;
                            str4 = str6;
                            str3 = str12;
                            list2 = list9;
                            c0121 = c0123;
                            list3 = list10;
                            if (list3.isEmpty()) {
                                c0128.f428046D046D = null;
                                c0128.f431046D046D = null;
                                c0128.f425046D046D046D = null;
                                c0128.f432046D046D = null;
                                i = f398040904090409;
                                if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                                    f398040904090409 = m2215040904090409();
                                    f400040904090409 = 30;
                                }
                                c0128.f426046D046D046D = null;
                                c0128.f429046D046D046D = null;
                                c0128.f424046D046D046D046D = null;
                                c0128.f430046D046D046D = 7;
                                objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                                if (objM2225046F046F046F046F != coroutine_suspended) {
                                    return objM2225046F046F046F046F;
                                }
                            } else {
                                C0131 c01310 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                                iM2215040904090409 = m2215040904090409();
                                if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                                    f398040904090409 = 87;
                                    f400040904090409 = 27;
                                }
                                c0128.f428046D046D = null;
                                c0128.f431046D046D = null;
                                c0128.f425046D046D046D = null;
                                c0128.f432046D046D = null;
                                c0128.f426046D046D046D = null;
                                c0128.f429046D046D046D = null;
                                c0128.f424046D046D046D046D = null;
                                c0128.f430046D046D046D = 8;
                                objCoroutineScope = CoroutineScopeKt.coroutineScope(c01310, c0128);
                                if (objCoroutineScope != coroutine_suspended) {
                                    return objCoroutineScope;
                                }
                            }
                        }
                    }
                } else {
                    list3 = mutableList;
                    str4 = str6;
                    str3 = str5;
                    list2 = list4;
                    c0121 = c0122;
                    booleanRef = booleanRef2;
                    if (list3.isEmpty()) {
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        i = f398040904090409;
                        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                            f398040904090409 = m2215040904090409();
                            f400040904090409 = 30;
                        }
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 7;
                        objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                        if (objM2225046F046F046F046F != coroutine_suspended) {
                            return objM2225046F046F046F046F;
                        }
                    } else {
                        C0131 c01311 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                        iM2215040904090409 = m2215040904090409();
                        if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                            f398040904090409 = 87;
                            f400040904090409 = 27;
                        }
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 8;
                        objCoroutineScope = CoroutineScopeKt.coroutineScope(c01311, c0128);
                        if (objCoroutineScope != coroutine_suspended) {
                            return objCoroutineScope;
                        }
                    }
                }
                return coroutine_suspended;
            case 5:
                Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) c0128.f429046D046D046D;
                List list20 = (List) c0128.f426046D046D046D;
                str6 = (String) c0128.f432046D046D;
                str12 = (String) c0128.f425046D046D046D;
                list9 = (List) c0128.f431046D046D;
                c0123 = (C0121) c0128.f428046D046D;
                ResultKt.throwOnFailure(objM334604290429042904213);
                booleanRef2 = booleanRef6;
                list8 = list20;
                str13 = (String) objM334604290429042904213;
                C0356 c035118 = c0123.f402041704170417;
                c0128.f428046D046D = c0123;
                c0128.f431046D046D = list9;
                c0128.f425046D046D046D = str12;
                c0128.f432046D046D = str6;
                c0128.f426046D046D046D = list8;
                c0128.f429046D046D046D = booleanRef2;
                c0128.f424046D046D046D046D = str13;
                c0128.f430046D046D046D = 6;
                objM334604290429042904212 = c035118.m33460429042904290429("REMOTE_LOG_CONFIG", c0128);
                if (objM334604290429042904212 != coroutine_suspended) {
                    list10 = list8;
                    str14 = str13;
                    objM334604290429042904213 = objM334604290429042904212;
                    str15 = (String) objM334604290429042904213;
                    if (str15 != null) {
                        list10.remove("LOG_CONFIG");
                    }
                    booleanRef = booleanRef2;
                    str4 = str6;
                    str3 = str12;
                    list2 = list9;
                    c0121 = c0123;
                    list3 = list10;
                    if (list3.isEmpty()) {
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        i = f398040904090409;
                        if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                            f398040904090409 = m2215040904090409();
                            f400040904090409 = 30;
                        }
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 7;
                        objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                        if (objM2225046F046F046F046F != coroutine_suspended) {
                            return objM2225046F046F046F046F;
                        }
                    } else {
                        C0131 c01312 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                        iM2215040904090409 = m2215040904090409();
                        if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                            f398040904090409 = 87;
                            f400040904090409 = 27;
                        }
                        c0128.f428046D046D = null;
                        c0128.f431046D046D = null;
                        c0128.f425046D046D046D = null;
                        c0128.f432046D046D = null;
                        c0128.f426046D046D046D = null;
                        c0128.f429046D046D046D = null;
                        c0128.f424046D046D046D046D = null;
                        c0128.f430046D046D046D = 8;
                        objCoroutineScope = CoroutineScopeKt.coroutineScope(c01312, c0128);
                        if (objCoroutineScope != coroutine_suspended) {
                            return objCoroutineScope;
                        }
                    }
                }
                return coroutine_suspended;
            case 6:
                str14 = (String) c0128.f424046D046D046D046D;
                booleanRef2 = (Ref.BooleanRef) c0128.f429046D046D046D;
                List list21 = (List) c0128.f426046D046D046D;
                String str20 = (String) c0128.f432046D046D;
                String str21 = (String) c0128.f425046D046D046D;
                List<String> list22 = (List) c0128.f431046D046D;
                C0121 c0126 = (C0121) c0128.f428046D046D;
                ResultKt.throwOnFailure(objM334604290429042904213);
                list10 = list21;
                str6 = str20;
                str12 = str21;
                list9 = list22;
                c0123 = c0126;
                str15 = (String) objM334604290429042904213;
                if (str15 != null) {
                    list10.remove("LOG_CONFIG");
                }
                booleanRef = booleanRef2;
                str4 = str6;
                str3 = str12;
                list2 = list9;
                c0121 = c0123;
                list3 = list10;
                if (list3.isEmpty()) {
                    c0128.f428046D046D = null;
                    c0128.f431046D046D = null;
                    c0128.f425046D046D046D = null;
                    c0128.f432046D046D = null;
                    i = f398040904090409;
                    if (((f3970409040904090409 + i) * i) % f399040904090409 != f400040904090409) {
                        f398040904090409 = m2215040904090409();
                        f400040904090409 = 30;
                    }
                    c0128.f426046D046D046D = null;
                    c0128.f429046D046D046D = null;
                    c0128.f424046D046D046D046D = null;
                    c0128.f430046D046D046D = 7;
                    objM2225046F046F046F046F = m2225046F046F046F046F(c0121, list2, null, c0128, 2, null);
                    if (objM2225046F046F046F046F != coroutine_suspended) {
                        return objM2225046F046F046F046F;
                    }
                } else {
                    C0131 c01313 = new C0131(booleanRef, new ArrayList(), list3, c0121, str3, str4, list2, null);
                    iM2215040904090409 = m2215040904090409();
                    if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                        f398040904090409 = 87;
                        f400040904090409 = 27;
                    }
                    c0128.f428046D046D = null;
                    c0128.f431046D046D = null;
                    c0128.f425046D046D046D = null;
                    c0128.f432046D046D = null;
                    c0128.f426046D046D046D = null;
                    c0128.f429046D046D046D = null;
                    c0128.f424046D046D046D046D = null;
                    c0128.f430046D046D046D = 8;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(c01313, c0128);
                    if (objCoroutineScope != coroutine_suspended) {
                        return objCoroutineScope;
                    }
                }
                return coroutine_suspended;
            case 7:
                ResultKt.throwOnFailure(objM334604290429042904213);
                return objM334604290429042904213;
            case 8:
                ResultKt.throwOnFailure(objM334604290429042904213);
                int i4 = f398040904090409;
                if (((f3970409040904090409 + i4) * i4) % f399040904090409 != f400040904090409) {
                    f398040904090409 = m2215040904090409();
                    f400040904090409 = 22;
                }
                return objM334604290429042904213;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        if (r7.m333904290429042904290429(r0) == r1) goto L46;
     */
    /* JADX INFO: renamed from: ќ045Cќќ045Cќќ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2228045C045C(String str, Continuation<? super Unit> continuation) {
        C0126 c0126;
        Object obj;
        Throwable th;
        C0121 c0121;
        if (continuation instanceof C0126) {
            c0126 = (C0126) continuation;
            int i = c0126.f42104560456;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0126.f42104560456 = i - Integer.MIN_VALUE;
            } else {
                c0126 = new C0126(continuation);
            }
        } else {
            c0126 = new C0126(continuation);
        }
        Object objM3350042904290429 = c0126.f4230456;
        int i2 = f398040904090409;
        if (((f3970409040904090409 + i2) * i2) % f399040904090409 != m22140409040904090409()) {
            f398040904090409 = m2215040904090409();
            f400040904090409 = m2215040904090409();
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0126.f42104560456;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objM3350042904290429);
                Result.Companion companion = Result.Companion;
                C0356 c0356 = this.f402041704170417;
                c0126.f4200456 = this;
                c0126.f4220456 = str;
                c0126.f41804560456 = this;
                c0126.f42104560456 = 1;
                objM3350042904290429 = c0356.m3350042904290429(c0126);
                if (objM3350042904290429 != coroutine_suspended) {
                    c0121 = this;
                }
                return coroutine_suspended;
            }
            if (i3 == 1) {
                this = (C0121) c0126.f41804560456;
                str = (String) c0126.f4220456;
                c0121 = (C0121) c0126.f4200456;
                try {
                    ResultKt.throwOnFailure(objM3350042904290429);
                } catch (Throwable th2) {
                    th = th2;
                    this = c0121;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } else if (i3 == 2) {
                this = (C0121) c0126.f4200456;
                ResultKt.throwOnFailure(objM3350042904290429);
                obj = Result.constructor-impl((byte[]) objM3350042904290429);
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    C0491.m4011047F047F047F(C0456.f1863043E043E, th, C0130.f445045604560456);
                }
                C0356 c0357 = this.f402041704170417;
                c0126.f4200456 = null;
                c0126.f4220456 = null;
                c0126.f41804560456 = null;
                c0126.f42104560456 = 3;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM3350042904290429);
            }
            int i4 = f398040904090409;
            if (((f3970409040904090409 + i4) * i4) % f399040904090409 != f400040904090409) {
                f398040904090409 = m2215040904090409();
                f400040904090409 = m2215040904090409();
            }
            return Unit.INSTANCE;
            C0483 c0483 = this.f40404170417;
            c0126.f4200456 = c0121;
            c0126.f4220456 = null;
            c0126.f41804560456 = null;
            c0126.f42104560456 = 2;
            objM3350042904290429 = c0483.m398904240424(str, (byte[]) objM3350042904290429, c0126);
            if (objM3350042904290429 != coroutine_suspended) {
                this = c0121;
                obj = Result.constructor-impl((byte[]) objM3350042904290429);
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    C0491.m4011047F047F047F(C0456.f1863043E043E, th, C0130.f445045604560456);
                }
                C0356 c0358 = this.f402041704170417;
                c0126.f4200456 = null;
                c0126.f4220456 = null;
                c0126.f41804560456 = null;
                c0126.f42104560456 = 3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
    
        if (r8 == r1) goto L26;
     */
    /* JADX INFO: renamed from: ќ045Cќќќќќ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2229045C(String str, String str2, Continuation<? super List<InAuthenticateMessage>> continuation) throws InvalidParameterException, InvalidResponseException {
        C0133 c0133;
        if (continuation instanceof C0133) {
            c0133 = (C0133) continuation;
            int i = c0133.f474046D046D;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0133.f474046D046D = i - Integer.MIN_VALUE;
            } else {
                c0133 = new C0133(continuation);
            }
        } else {
            c0133 = new C0133(continuation);
        }
        Object objM3348042904290429 = c0133.f472046D046D046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0133.f474046D046D;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM3348042904290429);
            if (str2 == null) {
                throw new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
            }
            C0356 c0356 = this.f402041704170417;
            c0133.f473046D046D = this;
            c0133.f475046D046D = str2;
            c0133.f474046D046D = 1;
            objM3348042904290429 = c0356.m3348042904290429(str, c0133);
            if (objM3348042904290429 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str2 = (String) c0133.f475046D046D;
            int iM2215040904090409 = m2215040904090409();
            if ((iM2215040904090409 * (f3970409040904090409 + iM2215040904090409)) % f399040904090409 != 0) {
                f398040904090409 = 48;
                f400040904090409 = 59;
            }
            this = (C0121) c0133.f473046D046D;
            ResultKt.throwOnFailure(objM3348042904290429);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0121) c0133.f473046D046D;
            ResultKt.throwOnFailure(objM3348042904290429);
        }
        Map map = (Map) objM3348042904290429;
        boolean zContainsKey = map.containsKey("messages");
        int i3 = f398040904090409;
        if ((i3 * (f3970409040904090409 + i3)) % f399040904090409 != 0) {
            f398040904090409 = 17;
            f400040904090409 = m2215040904090409();
        }
        if (!zContainsKey) {
            throw new InvalidResponseException("ERROR_DECRYPTING_OBJECT", "Failed to handle pending messages payload");
        }
        String strValueOf = String.valueOf(map.get("messages"));
        Type type = new C0125().getType();
        C0487 c0487 = this.f403041704170417;
        Intrinsics.checkNotNullExpressionValue(type, "typeToken");
        return c0487.m4001042404240424(strValueOf, type);
        c0133.f473046D046D = this;
        c0133.f475046D046D = null;
        c0133.f474046D046D = 2;
        objM3348042904290429 = this.m2219045C(str2, (byte[]) objM3348042904290429, c0133);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        if (r14 == r0) goto L39;
     */
    /* JADX INFO: renamed from: ќќ045C045Cќќќ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2230045C045C(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InvalidResponseException {
        C0132 c0132;
        if (continuation instanceof C0132) {
            c0132 = (C0132) continuation;
            int i = c0132.f471046D046D046D;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0132.f471046D046D046D = i - Integer.MIN_VALUE;
            } else {
                c0132 = new C0132(continuation);
            }
        } else {
            c0132 = new C0132(continuation);
        }
        C0132 c0133 = c0132;
        Object objM33590429 = c0133.f469046D046D046D046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0133.f471046D046D046D;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    str2 = (String) c0133.f468046D046D046D046D;
                    this = (C0121) c0133.f470046D046D046D;
                    ResultKt.throwOnFailure(objM33590429);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (C0121) c0133.f470046D046D046D;
                    int i3 = f398040904090409;
                    if ((i3 * (f3970409040904090409 + i3)) % m221704090409() != 0) {
                        f398040904090409 = 99;
                        f400040904090409 = 55;
                    }
                    ResultKt.throwOnFailure(objM33590429);
                }
                Type type = new C0124().getType();
                C0487 c0487 = this.f403041704170417;
                String strDecodeToString = StringsKt.decodeToString((byte[]) objM33590429);
                Intrinsics.checkNotNullExpressionValue(type, "typeToken");
                return c0487.m4001042404240424(strDecodeToString, type);
            }
            ResultKt.throwOnFailure(objM33590429);
            if (str.length() == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : RESPONSE", "The custom response message parameter is null or empty");
            }
            String confirmationID = inAuthenticateMessage.getConfirmationID();
            if (confirmationID == null || confirmationID.length() == 0) {
                throw new InvalidParameterException("INVALID INAUTHENTICATE MESSAGE", "InAuthenticateMessage is null or empty");
            }
            if (str2.length() == 0) {
                InvalidParameterException invalidParameterException = new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
                int i4 = f398040904090409;
                if ((i4 * (f3970409040904090409 + i4)) % f399040904090409 == 0) {
                    throw invalidParameterException;
                }
                f398040904090409 = m2215040904090409();
                f400040904090409 = 84;
                throw invalidParameterException;
            }
            C0356 c0356 = this.f402041704170417;
            c0133.f470046D046D046D = this;
            c0133.f468046D046D046D046D = str2;
            c0133.f471046D046D046D = 1;
            objM33590429 = c0356.m33590429(inAuthenticateMessage, str, str3, str4, c0133);
            if (objM33590429 != coroutine_suspended) {
            }
            return coroutine_suspended;
            byte[] bArr = (byte[]) objM33590429;
            C0483 c0483 = this.f40404170417;
            c0133.f470046D046D046D = this;
            c0133.f468046D046D046D046D = null;
            c0133.f471046D046D046D = 2;
            objM33590429 = c0483.m398904240424(str2, bArr, c0133);
        } catch (Exception e) {
            C0456.f1863043E043E.m3807047F047F047F047F("sendCustomerResponse", e);
            throw new InvalidResponseException("ERROR_DECRYPTING_OBJECT", "Failed to send customer response payload: " + e.getMessage());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r5.m398904240424(r7, r8, r0) == r1) goto L29;
     */
    /* JADX INFO: renamed from: ќќ045Cќ045Cќќ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2231045C045C(String str, String str2, Continuation<? super Unit> continuation) throws InvalidParameterException {
        C0123 c0123;
        if (continuation instanceof C0123) {
            c0123 = (C0123) continuation;
            int i = c0123.f41604560456;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0123.f41604560456 = i - Integer.MIN_VALUE;
            } else {
                c0123 = new C0123(continuation);
            }
        } else {
            c0123 = new C0123(continuation);
        }
        Object objM33430429042904290429 = c0123.f41504560456;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0123.f41604560456;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM33430429042904290429);
            if (str2 == null) {
                throw new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
            }
            C0356 c0356 = this.f402041704170417;
            c0123.f4170456 = this;
            c0123.f41404560456 = str2;
            c0123.f41604560456 = 1;
            objM33430429042904290429 = c0356.m33430429042904290429(str, c0123);
            if (objM33430429042904290429 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str2 = (String) c0123.f41404560456;
            this = (C0121) c0123.f4170456;
            if (((f398040904090409 + m2216040904090409()) * f398040904090409) % f399040904090409 != f400040904090409) {
                f398040904090409 = 89;
                f400040904090409 = 42;
            }
            ResultKt.throwOnFailure(objM33430429042904290429);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM33430429042904290429);
        }
        return Unit.INSTANCE;
        byte[] bArr = (byte[]) objM33430429042904290429;
        int i3 = f398040904090409;
        if ((i3 * (f3970409040904090409 + i3)) % f399040904090409 != 0) {
            f398040904090409 = m2215040904090409();
            f400040904090409 = m2215040904090409();
        }
        C0483 c0483 = this.f40404170417;
        c0123.f4170456 = null;
        c0123.f41404560456 = null;
        c0123.f41604560456 = 2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        if (r0 == r1) goto L42;
     */
    /* JADX INFO: renamed from: ќќ045Cќќќќ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2232045C(String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super Map<String, ?>> continuation) {
        C0135 c0135;
        Map<String, String> map2;
        String str6;
        String str7;
        if (continuation instanceof C0135) {
            c0135 = (C0135) continuation;
            int i = c0135.f489046D;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0135.f489046D = i - Integer.MIN_VALUE;
            } else {
                c0135 = new C0135(continuation);
            }
        } else {
            c0135 = new C0135(continuation);
        }
        C0135 c0136 = c0135;
        Object objM33420429042904290429 = c0136.f486046D046D046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0136.f489046D;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM33420429042904290429);
            C0356 c0356 = this.f402041704170417;
            c0136.f487046D046D = this;
            map2 = map;
            c0136.f484046D046D046D = map2;
            int i3 = f398040904090409;
            if (((f3970409040904090409 + i3) * i3) % f399040904090409 != f400040904090409) {
                f398040904090409 = m2215040904090409();
                f400040904090409 = 18;
            }
            str6 = str4;
            c0136.f488046D046D = str6;
            str7 = str5;
            c0136.f485046D046D046D = str7;
            c0136.f489046D = 1;
            if (c0356.m334104290429042904290429(str, bArr, str2, str3, c0136) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            String str8 = (String) c0136.f485046D046D046D;
            String str9 = (String) c0136.f488046D046D;
            Object obj = c0136.f484046D046D046D;
            int i4 = f398040904090409;
            if (((f3970409040904090409 + i4) * i4) % m221704090409() != f400040904090409) {
                f398040904090409 = 96;
                f400040904090409 = 94;
            }
            C0121 c0121 = (C0121) c0136.f487046D046D;
            ResultKt.throwOnFailure(objM33420429042904290429);
            str7 = str8;
            str6 = str9;
            map2 = (Map) obj;
            this = c0121;
        } else {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objM33420429042904290429);
                return objM33420429042904290429;
            }
            if (i2 == 3) {
                String str10 = (String) c0136.f484046D046D046D;
                C0121 c0122 = (C0121) c0136.f487046D046D;
                ResultKt.throwOnFailure(objM33420429042904290429);
                str6 = str10;
                this = c0122;
                C0483 c0483 = this.f40404170417;
                c0136.f487046D046D = this;
                c0136.f484046D046D046D = null;
                c0136.f489046D = 4;
                objM33420429042904290429 = c0483.m398904240424(str6, (byte[]) objM33420429042904290429, c0136);
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (C0121) c0136.f487046D046D;
                ResultKt.throwOnFailure(objM33420429042904290429);
            }
        }
        return this.f402041704170417.m33440429042904290429((byte[]) objM33420429042904290429);
        if (this.f402041704170417.m33540429042904290429()) {
            c0136.f487046D046D = null;
            c0136.f484046D046D046D = null;
            c0136.f488046D046D = null;
            c0136.f485046D046D046D = null;
            c0136.f489046D = 2;
            Object objM2223046F046F046F046F046F = this.m2223046F046F046F046F046F(c0136);
            if (objM2223046F046F046F046F046F != coroutine_suspended) {
                return objM2223046F046F046F046F046F;
            }
        } else {
            C0356 c0357 = this.f402041704170417;
            c0136.f487046D046D = this;
            c0136.f484046D046D046D = str6;
            c0136.f488046D046D = null;
            c0136.f485046D046D046D = null;
            c0136.f489046D = 3;
            objM33420429042904290429 = c0357.m33420429042904290429(map2, str7, c0136);
            if (objM33420429042904290429 != coroutine_suspended) {
                C0483 c0484 = this.f40404170417;
                c0136.f487046D046D = this;
                c0136.f484046D046D046D = null;
                c0136.f489046D = 4;
                objM33420429042904290429 = c0484.m398904240424(str6, (byte[]) objM33420429042904290429, c0136);
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: ќќќќ045Cќќ, reason: contains not printable characters */
    public final Object m2233045C(List<String> list, Map<String, String> map, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
        C0134 c0134;
        String string;
        String str3;
        C0121 c0121;
        String str4;
        if (continuation instanceof C0134) {
            c0134 = (C0134) continuation;
            int i = c0134.f480046D046D046D046D046D;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0134.f480046D046D046D046D046D = i - Integer.MIN_VALUE;
            } else {
                c0134 = new C0134(continuation);
            }
        } else {
            c0134 = new C0134(continuation);
        }
        C0134 c0135 = c0134;
        Object objM398904240424 = c0135.f482046D046D046D046D;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0135.f480046D046D046D046D046D;
        if (i2 != 0) {
            if (i2 == 1) {
                String str5 = (String) c0135.f477046D046D046D046D046D;
                str3 = (String) c0135.f481046D046D046D046D;
                C0121 c0122 = (C0121) c0135.f479046D046D046D046D;
                ResultKt.throwOnFailure(objM398904240424);
                string = str5;
                this = c0122;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c0135.f481046D046D046D046D;
                c0121 = (C0121) c0135.f479046D046D046D046D;
                ResultKt.throwOnFailure(objM398904240424);
            }
            c0121.f402041704170417.m33440429042904290429((byte[]) objM398904240424);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        ResultKt.throwOnFailure(objM398904240424);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EnumC0085 enumC0085M2077043B043B043B043B = EnumC0085.f203043E043E.m2077043B043B043B043B((String) it.next());
            if (enumC0085M2077043B043B043B043B != null) {
                arrayList.add(enumC0085M2077043B043B043B043B);
            }
        }
        if (((f398040904090409 + m2216040904090409()) * f398040904090409) % f399040904090409 != f400040904090409) {
            f398040904090409 = m2215040904090409();
            f400040904090409 = m2215040904090409();
        }
        boolean zContains = list.contains("android_message_digest");
        if (!zContains && arrayList.isEmpty() && !list.isEmpty()) {
            throw new InvalidParameterException("THE SELECTED LOGS ARE NOT IN THE SERVER LOG CONFIGURATION", "Selected logs are not in the server log config: " + list);
        }
        string = (str == null || str.length() == 0) ? UUID.randomUUID().toString() : str;
        Intrinsics.checkNotNullExpressionValue(string, "if (transactionId.isNull…  transactionId\n        }");
        C0356 c0356 = this.f402041704170417;
        c0135.f479046D046D046D046D = this;
        c0135.f481046D046D046D046D = str2;
        c0135.f477046D046D046D046D046D = string;
        c0135.f480046D046D046D046D046D = 1;
        Object objM335604290429 = c0356.m335604290429(arrayList, zContains, map, string, map2, mLEventType, c0135);
        int i3 = f398040904090409;
        if ((i3 * (f3970409040904090409 + i3)) % f399040904090409 != 0) {
            f398040904090409 = 69;
            f400040904090409 = m2215040904090409();
        }
        if (objM335604290429 != coroutine_suspended) {
            objM398904240424 = objM335604290429;
            str3 = str2;
        }
        return coroutine_suspended;
        C0483 c0483 = this.f40404170417;
        c0135.f479046D046D046D046D = this;
        c0135.f481046D046D046D046D = string;
        c0135.f477046D046D046D046D046D = null;
        c0135.f480046D046D046D046D046D = 2;
        objM398904240424 = c0483.m398904240424(str3, (byte[]) objM398904240424, c0135);
        if (objM398904240424 != coroutine_suspended) {
            c0121 = this;
            str4 = string;
            c0121.f402041704170417.m33440429042904290429((byte[]) objM398904240424);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        return coroutine_suspended;
    }
}
