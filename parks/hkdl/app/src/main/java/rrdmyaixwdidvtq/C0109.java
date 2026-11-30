package rrdmyaixwdidvtq;

import com.google.gson.reflect.TypeToken;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidParameterException;
import com.inmobile.InvalidResponseException;
import com.inmobile.MMEConstants;
import gq0.c1;
import gq0.n1;
import gq0.p1;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJC\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018Jm\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J=\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J-\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)JK\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010/Ju\u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\r2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010\f2\n\b\u0002\u00106\u001a\u0004\u0018\u000107H\u0086@ø\u0001\u0000¢\u0006\u0002\u00108J\u0019\u00109\u001a\u00020:2\u0006\u0010 \u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010;J%\u0010<\u001a\u00020:2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/inmobile/sse/MMECommon;", "", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "apiCore", "Lcom/inmobile/sse/core/api/ApiCore;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "(Lcom/inmobile/sse/networking/NetworkRequestService;Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "getFakeListRequestResponse", "", "", "requestList", "", "serverResponse", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFakeRegistrationResponse", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingMessagesFromServer", "Lcom/inmobile/InAuthenticateMessage;", "uID", "serverURL", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiate", "accountGuid", "serverKeysMessage", "", "applicationId", "advertisingId", "customMap", "serverUrl", "deviceToken", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListUpdate", "requestSelectionList", "deltaVersion", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAndHandlePayload", "data", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomerResponse", "response", "inAuthenticateMessage", "eventId", MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "logSelectionList", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregister", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1603#2,9:298\n1855#2:307\n1856#2:309\n1612#2:310\n1#3:308\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n*L\n78#1:298,9\n78#1:307\n78#1:309\n78#1:310\n78#1:308\n*E\n"})
public final class C0109 {
    public static int e = 58;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;
    private final n1 a;
    private final C0155 b;
    private final p1 c;
    private final gq0.h0 d;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$a */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3}, l = {217, 220, 223, 226}, m = "getFakeListRequestResponse", n = {"this", "requestList", "response", "this", "requestList", "response", "this", "requestList", "response", "response"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
    public static final class a extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public /* synthetic */ Object o;
        public int q;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 75;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= IntCompanionObject.MIN_VALUE;
            int iL = ((l() + k()) * l()) % n();
            m();
            return C0109.p(C0109.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0}, l = {237, 238}, m = "updateDeviceToken", n = {"this", "serverURL"}, s = {"L$0", "L$1"})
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
            return 94;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iL = ((l() + k()) * l()) % n();
            m();
            this.l = obj;
            this.n |= IntCompanionObject.MIN_VALUE;
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return C0109.this.j(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$c */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1}, l = {62, 63, 67}, m = "unregister", n = {"this", "serverUrl", "$this$unregister_u24lambda_u240", "this"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class c extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public /* synthetic */ Object m;
        public int o;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 43;
        }

        public static int m() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            int i = this.o;
            int iL = l();
            int iK = (iL * (k() + iL)) % m();
            this.o = i | IntCompanionObject.MIN_VALUE;
            C0109 c0109 = C0109.this;
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % m();
            return c0109.g(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$d */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {121, 122, 130, 131, 144, 145, 155, 160}, m = "requestListUpdate", n = {"this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localRootVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localMwVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localLogConfigVersion"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class d extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public static int k() {
            return 38;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            int i = this.s;
            int iK = ((k() + m()) * k()) % n();
            l();
            int i2 = i | IntCompanionObject.MIN_VALUE;
            int iK2 = ((k() + m()) * k()) % n();
            l();
            this.s = i2;
            return C0109.this.f(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$e */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0}, l = {192}, m = "sendAndHandlePayload", n = {"this"}, s = {"L$0"})
    public static final class e extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public static int k() {
            return 36;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            int i = this.m;
            int iK = k();
            if ((iK * (n() + iK)) % l() != 0) {
                int iK2 = ((k() + n()) * k()) % l();
                m();
            }
            this.m = i | IntCompanionObject.MIN_VALUE;
            return C0109.n(C0109.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$f */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1, 1, 2}, l = {202, 203, 204}, m = "getFakeRegistrationResponse", n = {"this", "fakeResponse", "this", "fakeResponse", "fakeResponse"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    public static final class f extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public /* synthetic */ Object n;
        public int p;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 27;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            this.n = obj;
            this.p |= IntCompanionObject.MIN_VALUE;
            return C0109.r(C0109.this, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$g */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class g extends Lambda implements Function0<String> {
        public static final g a;

        static {
            int iB = b();
            int iA = (iB * (a() + iB)) % d();
            a = new g();
            int iB2 = ((b() + a()) * b()) % d();
            c();
        }

        public g() {
            super(0);
        }

        public static int a() {
            return 1;
        }

        public static int b() {
            return 26;
        }

        public static int c() {
            return 0;
        }

        public static int d() {
            return 2;
        }

        public final String e() {
            int iB = ((b() + a()) * b()) % d();
            c();
            int iB2 = ((b() + a()) * b()) % d();
            c();
            return "Unregistration with the server failed. Cleanup will proceed anyway.";
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            int iB = b();
            int iA = (iB * (a() + iB)) % d();
            int iB2 = ((b() + a()) * b()) % d();
            c();
            return e();
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3", f = "MMECommon.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"acc"}, s = {"L$1"})
    @SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon$requestListUpdate$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1789#2,3:298\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon$requestListUpdate$3\n*L\n184#1:298,3\n*E\n"})
    public static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, Object>>, Object> {
        public Object j;
        public Object k;
        public int l;
        private /* synthetic */ Object m;
        public final /* synthetic */ Ref.BooleanRef n;
        public final /* synthetic */ List<kotlinx.coroutines.w0<Map<String, Object>>> o;
        public final /* synthetic */ List<String> p;
        public final /* synthetic */ C0109 q;
        public final /* synthetic */ String r;
        public final /* synthetic */ String s;
        public final /* synthetic */ List<String> t;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h$a */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$1", f = "MMECommon.kt", i = {}, l = {165, 168, 170}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, ?>>, Object> {
            public int j;
            public final /* synthetic */ List<String> k;
            public final /* synthetic */ C0109 l;
            public final /* synthetic */ String m;
            public final /* synthetic */ String n;
            public final /* synthetic */ List<String> o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, C0109 c0109, String str, String str2, List<String> list2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = list;
                this.l = c0109;
                this.m = str;
                this.n = str2;
                this.o = list2;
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
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, this.l, this.m, this.n, this.o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Map<String, ?>> continuation) {
                int iK = ((k() + l()) * k()) % m();
                n();
                return o(p0Var, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
            /* JADX WARN: Code duplicated, block: B:20:0x0082  */
            /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
            
                if (r7 == r0) goto L22;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
                Map map;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.k.remove("MW_SIG");
                    C0155 c0155T = C0109.t(this.l);
                    List<String> listListOf = CollectionsKt.listOf("MW_SIG");
                    String str = this.m;
                    this.j = 1;
                    obj = c0155T.q(listListOf, str, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    map = (Map) obj;
                    int iK2 = ((k() + l()) * k()) % m();
                    n();
                    if (this.k.isEmpty()) {
                        return map;
                    }
                    C0109 c0109 = this.l;
                    List<String> list = this.o;
                    this.j = 3;
                    obj = C0109.p(c0109, list, map, this);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Map) obj;
                C0109 c01010 = this.l;
                String str2 = this.n;
                this.j = 2;
                obj = C0109.n(c01010, str2, (byte[]) obj, this);
                if (obj != coroutine_suspended) {
                    map = (Map) obj;
                    int iK3 = ((k() + l()) * k()) % m();
                    n();
                    if (this.k.isEmpty()) {
                        return map;
                    }
                    C0109 c01011 = this.l;
                    List<String> list2 = this.o;
                    this.j = 3;
                    obj = C0109.p(c01011, list2, map, this);
                }
                return coroutine_suspended;
            }

            public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Map<String, ?>> continuation) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                return ((a) create(p0Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h$b */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$2", f = "MMECommon.kt", i = {}, l = {178, 179, 180}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, ?>>, Object> {
            public int j;
            public final /* synthetic */ C0109 k;
            public final /* synthetic */ List<String> l;
            public final /* synthetic */ String m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C0109 c0109, List<String> list, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.k = c0109;
                this.l = list;
                this.m = str;
            }

            public static int k() {
                return 73;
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
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.k, this.l, this.m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Map<String, ?>> continuation) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                int iK2 = k();
                int iL2 = (iK2 * (l() + iK2)) % m();
                return o(p0Var, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
            
                if (r7 == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0155 c0155T = C0109.t(this.k);
                    List<String> list = this.l;
                    this.j = 1;
                    obj = c0155T.y(list, null, this);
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
                C0109 c0109 = this.k;
                List<String> list2 = this.l;
                int iK = ((k() + l()) * k()) % m();
                n();
                this.j = 3;
                Object objP = C0109.p(c0109, list2, (Map) obj, this);
                if (objP != coroutine_suspended) {
                    return objP;
                }
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
                return coroutine_suspended;
                C0109 c01010 = this.k;
                String str = this.m;
                this.j = 2;
                obj = C0109.n(c01010, str, (byte[]) obj, this);
            }

            public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Map<String, ?>> continuation) {
                b bVar = (b) create(p0Var, continuation);
                Unit unit = Unit.INSTANCE;
                int iK = k();
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
                int iL2 = (iK * (l() + iK)) % m();
                return bVar.invokeSuspend(unit);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.BooleanRef booleanRef, List<kotlinx.coroutines.w0<Map<String, Object>>> list, List<String> list2, C0109 c0109, String str, String str2, List<String> list3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.n = booleanRef;
            this.o = list;
            this.p = list2;
            this.q = c0109;
            this.r = str;
            this.s = str2;
            this.t = list3;
        }

        public static int k() {
            return 11;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.n, this.o, this.p, this.q, this.r, this.s, this.t, continuation);
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = (iK * (n() + iK)) % l();
            hVar.m = obj;
            return hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Map<String, Object>> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            Object objO = o(p0Var, continuation);
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return objO;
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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0109.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object o(kotlinx.coroutines.p0 p0Var, Continuation<? super Map<String, Object>> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            h hVar = (h) create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return hVar.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$i */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1}, l = {284, 286}, m = "sendCustomerResponse", n = {"this", "serverURL", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class i extends ContinuationImpl {
        public Object j;
        public Object k;
        public /* synthetic */ Object l;
        public int n;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= IntCompanionObject.MIN_VALUE;
            return C0109.this.i(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$j */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1}, l = {247, 248}, m = "getPendingMessagesFromServer", n = {"this", "serverURL", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class j extends ContinuationImpl {
        public Object j;
        public Object k;
        public /* synthetic */ Object l;
        public int n;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 77;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= IntCompanionObject.MIN_VALUE;
            C0109 c0109 = C0109.this;
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return c0109.h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$k */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1}, l = {97, 106}, m = "sendLogs", n = {"this", "serverURL", "updatedTransactionId", "this", "updatedTransactionId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class k extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public /* synthetic */ Object m;
        public int o;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 73;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= IntCompanionObject.MIN_VALUE;
            int iM = ((m() + n()) * m()) % l();
            k();
            C0109 c0109 = C0109.this;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return c0109.m(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$l */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 2, 2, 3}, l = {40, 49, 52, 55}, m = "initiate", n = {"this", "customMap", "serverUrl", "deviceToken", "this", "serverUrl", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0"})
    public static final class l extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public /* synthetic */ Object n;
        public int p;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 12;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            this.p |= IntCompanionObject.MIN_VALUE;
            C0109 c0109 = C0109.this;
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return c0109.k(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒυϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/MMECommon$sendCustomerResponse$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0110 extends TypeToken<Map<String, ?>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒϒϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/MMECommon$getPendingMessagesFromServer$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/inmobile/InAuthenticateMessage;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0111 extends TypeToken<List<? extends InAuthenticateMessage>> {
    }

    public C0109(n1 network, C0155 apiCore, p1 serializer, gq0.h0 storage) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(apiCore, "apiCore");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.a = network;
        this.b = apiCore;
        this.c = serializer;
        this.d = storage;
    }

    public static int a() {
        return 0;
    }

    public static int b() {
        return 79;
    }

    public static int c() {
        return 1;
    }

    public static int d() {
        return 2;
    }

    public static /* synthetic */ Object e(C0109 c0109, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            mLEventType = null;
        }
        return c0109.m(list, map, str, str2, map2, mLEventType, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object l(String str, byte[] bArr, Continuation<? super Map<String, ?>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.m;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                eVar.m = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objD = eVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            n1 n1Var = this.a;
            int i4 = e;
            if ((i4 * (g + i4)) % h != 0) {
                e = b();
                f = 41;
            }
            eVar.j = this;
            eVar.m = 1;
            int i5 = e;
            if ((i5 * (g + i5)) % h != 0) {
                e = 35;
                f = 78;
            }
            objD = n1Var.d(str, bArr, eVar);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0109) eVar.j;
            ResultKt.throwOnFailure(objD);
        }
        return this.b.h((byte[]) objD);
    }

    public static final /* synthetic */ Object n(C0109 c0109, String str, byte[] bArr, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = b();
            f = 22;
            if (((b() + g) * b()) % h != f) {
                e = 90;
                f = 28;
            }
        }
        return c0109.l(str, bArr, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110  */
    /* JADX WARN: Code duplicated, block: B:43:0x0126  */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:55:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174 A[PHI: r2 r9 r10
  0x0174: PHI (r2v14 java.util.List<java.lang.String>) = (r2v12 java.util.List<java.lang.String>), (r2v15 java.util.List<java.lang.String>) binds: [B:48:0x013b, B:56:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r9v10 'this' rrdmyaixwdidvtq.αίαίίίί) = (r9v6 'this' rrdmyaixwdidvtq.αίαίίίί), (r9v14 'this' rrdmyaixwdidvtq.αίαίίίί) binds: [B:48:0x013b, B:56:0x016c] A[DONT_GENERATE, DONT_INLINE]
  0x0174: PHI (r10v8 java.util.Map) = (r10v6 java.util.Map), (r10v10 java.util.Map) binds: [B:48:0x013b, B:56:0x016c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x017c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x019b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object o(List<String> list, Map<String, ?> map, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InMobileFailedException {
        a aVar;
        Map linkedHashMap;
        C0109 c0109;
        List<String> list2;
        Map map2;
        String str;
        List<String> list3;
        int i2;
        List<String> list4;
        C0109 c01010;
        Map map3;
        String str2;
        Map map4;
        int i3;
        C0109 c01011;
        Map map5;
        String str3;
        String str4;
        Map map6;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i4 = aVar.q;
            if ((i4 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.q = i4 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        int i5 = e;
        if ((i5 * (g + i5)) % h != 0) {
            e = 74;
            f = b();
        }
        Object objJ = aVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = aVar.q;
        if (i6 != 0) {
            if (i6 == 1) {
                str = (String) aVar.n;
                map2 = (Map) aVar.m;
                linkedHashMap = (Map) aVar.l;
                list2 = (List) aVar.k;
                c0109 = (C0109) aVar.j;
                ResultKt.throwOnFailure(objJ);
            } else {
                if (i6 == 2) {
                    str2 = (String) aVar.n;
                    map3 = (Map) aVar.m;
                    linkedHashMap = (Map) aVar.l;
                    list4 = (List) aVar.k;
                    c01010 = (C0109) aVar.j;
                    ResultKt.throwOnFailure(objJ);
                    Intrinsics.checkNotNull(objJ);
                    map3.put(str2, objJ);
                    this = c01010;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0155 c0155 = this.b;
                        aVar.j = this;
                        aVar.k = list4;
                        aVar.l = map4;
                        i3 = e;
                        if ((i3 * (g + i3)) % h != 0) {
                            e = 97;
                            f = b();
                        }
                        aVar.m = map4;
                        aVar.n = "log_config";
                        aVar.q = 3;
                        objJ = c0155.j("LOG_CONFIG", aVar);
                        if (objJ != coroutine_suspended) {
                            c01011 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str3, objJ);
                            map4 = map5;
                            this = c01011;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0155 c0156 = this.b;
                            aVar.j = map4;
                            aVar.k = map4;
                            aVar.l = "model";
                            aVar.m = null;
                            aVar.n = null;
                            aVar.q = 4;
                            objJ = c0156.j("model", aVar);
                            if (objJ != coroutine_suspended) {
                                str4 = "model";
                                map6 = map4;
                            }
                        }
                    } else {
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0155 c0157 = this.b;
                        aVar.j = map4;
                        aVar.k = map4;
                        aVar.l = "model";
                        aVar.m = null;
                        aVar.n = null;
                        aVar.q = 4;
                        objJ = c0157.j("model", aVar);
                        if (objJ != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i6 == 3) {
                    str3 = (String) aVar.n;
                    map4 = (Map) aVar.m;
                    map5 = (Map) aVar.l;
                    list4 = (List) aVar.k;
                    c01011 = (C0109) aVar.j;
                    ResultKt.throwOnFailure(objJ);
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str3, objJ);
                    map4 = map5;
                    this = c01011;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0155 c0158 = this.b;
                    aVar.j = map4;
                    aVar.k = map4;
                    aVar.l = "model";
                    aVar.m = null;
                    aVar.n = null;
                    aVar.q = 4;
                    objJ = c0158.j("model", aVar);
                    if (objJ != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                    }
                    return coroutine_suspended;
                }
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) aVar.l;
                map4 = (Map) aVar.k;
                map6 = (Map) aVar.j;
                ResultKt.throwOnFailure(objJ);
            }
            Intrinsics.checkNotNull(objJ);
            map4.put(str4, objJ);
            return map6;
        }
        ResultKt.throwOnFailure(objJ);
        if (map == null || (linkedHashMap = MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (c1.a(list, "ROOT_SIG", "root")) {
            C0155 c0159 = this.b;
            aVar.j = this;
            aVar.k = list;
            aVar.l = linkedHashMap;
            aVar.m = linkedHashMap;
            aVar.n = "root";
            aVar.q = 1;
            objJ = c0159.j("ROOT_SIG", aVar);
            if (objJ != coroutine_suspended) {
                c0109 = this;
                list2 = list;
                map2 = linkedHashMap;
                str = "root";
            }
        } else {
            list3 = list;
            i2 = e;
            if (((g + i2) * i2) % h != f) {
                e = 78;
                f = 34;
            }
            if (c1.a(list3, "MW_SIG", "malware")) {
                C0155 c01510 = this.b;
                aVar.j = this;
                aVar.k = list;
                aVar.l = linkedHashMap;
                aVar.m = linkedHashMap;
                aVar.n = "malware";
                aVar.q = 2;
                objJ = c01510.j("MW_SIG", aVar);
                if (objJ != coroutine_suspended) {
                    c01010 = this;
                    list4 = list;
                    map3 = linkedHashMap;
                    str2 = "malware";
                    Intrinsics.checkNotNull(objJ);
                    map3.put(str2, objJ);
                    this = c01010;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0155 c01511 = this.b;
                        aVar.j = this;
                        aVar.k = list4;
                        aVar.l = map4;
                        i3 = e;
                        if ((i3 * (g + i3)) % h != 0) {
                            e = 97;
                            f = b();
                        }
                        aVar.m = map4;
                        aVar.n = "log_config";
                        aVar.q = 3;
                        objJ = c01511.j("LOG_CONFIG", aVar);
                        if (objJ != coroutine_suspended) {
                            c01011 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str3, objJ);
                            map4 = map5;
                            this = c01011;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0155 c01512 = this.b;
                            aVar.j = map4;
                            aVar.k = map4;
                            aVar.l = "model";
                            aVar.m = null;
                            aVar.n = null;
                            aVar.q = 4;
                            objJ = c01512.j("model", aVar);
                            if (objJ != coroutine_suspended) {
                                str4 = "model";
                                map6 = map4;
                                Intrinsics.checkNotNull(objJ);
                                map4.put(str4, objJ);
                                return map6;
                            }
                        }
                    } else {
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0155 c01513 = this.b;
                        aVar.j = map4;
                        aVar.k = map4;
                        aVar.l = "model";
                        aVar.m = null;
                        aVar.n = null;
                        aVar.q = 4;
                        objJ = c01513.j("model", aVar);
                        if (objJ != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str4, objJ);
                            return map6;
                        }
                    }
                }
            } else {
                list4 = list;
                map4 = linkedHashMap;
                if (list4.contains("LOG_CONFIG")) {
                    C0155 c01514 = this.b;
                    aVar.j = this;
                    aVar.k = list4;
                    aVar.l = map4;
                    i3 = e;
                    if ((i3 * (g + i3)) % h != 0) {
                        e = 97;
                        f = b();
                    }
                    aVar.m = map4;
                    aVar.n = "log_config";
                    aVar.q = 3;
                    objJ = c01514.j("LOG_CONFIG", aVar);
                    if (objJ != coroutine_suspended) {
                        c01011 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str3, objJ);
                        map4 = map5;
                        this = c01011;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0155 c01515 = this.b;
                        aVar.j = map4;
                        aVar.k = map4;
                        aVar.l = "model";
                        aVar.m = null;
                        aVar.n = null;
                        aVar.q = 4;
                        objJ = c01515.j("model", aVar);
                        if (objJ != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str4, objJ);
                            return map6;
                        }
                    }
                } else {
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0155 c01516 = this.b;
                    aVar.j = map4;
                    aVar.k = map4;
                    aVar.l = "model";
                    aVar.m = null;
                    aVar.n = null;
                    aVar.q = 4;
                    objJ = c01516.j("model", aVar);
                    if (objJ != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str4, objJ);
                        return map6;
                    }
                }
            }
        }
        return coroutine_suspended;
        Intrinsics.checkNotNull(objJ);
        map2.put(str, objJ);
        list = list2;
        this = c0109;
        list3 = list;
        i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = 78;
            f = 34;
        }
        if (c1.a(list3, "MW_SIG", "malware")) {
            C0155 c01517 = this.b;
            aVar.j = this;
            aVar.k = list;
            aVar.l = linkedHashMap;
            aVar.m = linkedHashMap;
            aVar.n = "malware";
            aVar.q = 2;
            objJ = c01517.j("MW_SIG", aVar);
            if (objJ != coroutine_suspended) {
                c01010 = this;
                list4 = list;
                map3 = linkedHashMap;
                str2 = "malware";
                Intrinsics.checkNotNull(objJ);
                map3.put(str2, objJ);
                this = c01010;
                map4 = linkedHashMap;
                if (list4.contains("LOG_CONFIG")) {
                    C0155 c01518 = this.b;
                    aVar.j = this;
                    aVar.k = list4;
                    aVar.l = map4;
                    i3 = e;
                    if ((i3 * (g + i3)) % h != 0) {
                        e = 97;
                        f = b();
                    }
                    aVar.m = map4;
                    aVar.n = "log_config";
                    aVar.q = 3;
                    objJ = c01518.j("LOG_CONFIG", aVar);
                    if (objJ != coroutine_suspended) {
                        c01011 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str3, objJ);
                        map4 = map5;
                        this = c01011;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0155 c01519 = this.b;
                        aVar.j = map4;
                        aVar.k = map4;
                        aVar.l = "model";
                        aVar.m = null;
                        aVar.n = null;
                        aVar.q = 4;
                        objJ = c01519.j("model", aVar);
                        if (objJ != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str4, objJ);
                            return map6;
                        }
                    }
                } else {
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0155 c015110 = this.b;
                    aVar.j = map4;
                    aVar.k = map4;
                    aVar.l = "model";
                    aVar.m = null;
                    aVar.n = null;
                    aVar.q = 4;
                    objJ = c015110.j("model", aVar);
                    if (objJ != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str4, objJ);
                        return map6;
                    }
                }
            }
        } else {
            list4 = list;
            map4 = linkedHashMap;
            if (list4.contains("LOG_CONFIG")) {
                C0155 c015111 = this.b;
                aVar.j = this;
                aVar.k = list4;
                aVar.l = map4;
                i3 = e;
                if ((i3 * (g + i3)) % h != 0) {
                    e = 97;
                    f = b();
                }
                aVar.m = map4;
                aVar.n = "log_config";
                aVar.q = 3;
                objJ = c015111.j("LOG_CONFIG", aVar);
                if (objJ != coroutine_suspended) {
                    c01011 = this;
                    map5 = map4;
                    str3 = "log_config";
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str3, objJ);
                    map4 = map5;
                    this = c01011;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0155 c015112 = this.b;
                    aVar.j = map4;
                    aVar.k = map4;
                    aVar.l = "model";
                    aVar.m = null;
                    aVar.n = null;
                    aVar.q = 4;
                    objJ = c015112.j("model", aVar);
                    if (objJ != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str4, objJ);
                        return map6;
                    }
                }
            } else {
                if (!list4.contains("model")) {
                    return map4;
                }
                C0155 c015113 = this.b;
                aVar.j = map4;
                aVar.k = map4;
                aVar.l = "model";
                aVar.m = null;
                aVar.n = null;
                aVar.q = 4;
                objJ = c015113.j("model", aVar);
                if (objJ != coroutine_suspended) {
                    str4 = "model";
                    map6 = map4;
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str4, objJ);
                    return map6;
                }
            }
        }
        return coroutine_suspended;
    }

    public static final /* synthetic */ Object p(C0109 c0109, List list, Map map, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = b();
            f = b();
        }
        int i3 = e;
        if (((g + i3) * i3) % h != f) {
            e = 45;
            f = b();
        }
        return c0109.o(list, map, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:30:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object q(Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InMobileFailedException {
        f fVar;
        Map linkedHashMap;
        C0109 c0109;
        String str;
        Map map;
        String str2;
        Map map2;
        Map map3;
        C0109 c01010;
        Object objJ;
        String str3;
        Map map4;
        Map map5;
        int i2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i3 = fVar.p;
            if ((i3 & IntCompanionObject.MIN_VALUE) != 0) {
                fVar.p = i3 - IntCompanionObject.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objJ2 = fVar.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = fVar.p;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objJ2);
            linkedHashMap = new LinkedHashMap();
            C0155 c0155 = this.b;
            fVar.j = this;
            fVar.k = linkedHashMap;
            fVar.l = linkedHashMap;
            fVar.m = "root";
            fVar.p = 1;
            objJ2 = c0155.j("ROOT_SIG", fVar);
            int i5 = e;
            if (((g + i5) * i5) % h != f) {
                e = b();
                f = 40;
            }
            if (objJ2 != coroutine_suspended) {
                c0109 = this;
                str = "root";
                map = linkedHashMap;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            str = (String) fVar.m;
            linkedHashMap = (Map) fVar.l;
            map = (Map) fVar.k;
            c0109 = (C0109) fVar.j;
            ResultKt.throwOnFailure(objJ2);
        } else if (i4 == 2) {
            str2 = (String) fVar.m;
            map2 = (Map) fVar.l;
            map3 = (Map) fVar.k;
            c01010 = (C0109) fVar.j;
            ResultKt.throwOnFailure(objJ2);
            Intrinsics.checkNotNull(objJ2);
            map2.put(str2, objJ2);
            C0155 c0156 = c01010.b;
            fVar.j = map3;
            fVar.k = map3;
            fVar.l = "log_config";
            fVar.m = null;
            fVar.p = 3;
            objJ = c0156.j("LOG_CONFIG", fVar);
            if (objJ != coroutine_suspended) {
                i2 = e;
                if ((i2 * (g + i2)) % h != 0) {
                    e = 72;
                    f = b();
                }
                return coroutine_suspended;
            }
            objJ2 = objJ;
            str3 = "log_config";
            map4 = map3;
            map5 = map4;
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) fVar.l;
            map5 = (Map) fVar.k;
            map4 = (Map) fVar.j;
            ResultKt.throwOnFailure(objJ2);
        }
        Intrinsics.checkNotNull(objJ2);
        map5.put(str3, objJ2);
        return map4;
        Intrinsics.checkNotNull(objJ2);
        linkedHashMap.put(str, objJ2);
        C0155 c0157 = c0109.b;
        fVar.j = c0109;
        fVar.k = map;
        fVar.l = map;
        fVar.m = "malware";
        fVar.p = 2;
        Object objJ3 = c0157.j("MW_SIG", fVar);
        if (objJ3 != coroutine_suspended) {
            objJ2 = objJ3;
            str2 = "malware";
            map2 = map;
            map3 = map2;
            c01010 = c0109;
            Intrinsics.checkNotNull(objJ2);
            map2.put(str2, objJ2);
            C0155 c0158 = c01010.b;
            fVar.j = map3;
            fVar.k = map3;
            fVar.l = "log_config";
            fVar.m = null;
            fVar.p = 3;
            objJ = c0158.j("LOG_CONFIG", fVar);
            if (objJ != coroutine_suspended) {
                objJ2 = objJ;
                str3 = "log_config";
                map4 = map3;
                map5 = map4;
                Intrinsics.checkNotNull(objJ2);
                map5.put(str3, objJ2);
                return map4;
            }
            i2 = e;
            if ((i2 * (g + i2)) % h != 0) {
                e = 72;
                f = b();
            }
        }
        return coroutine_suspended;
    }

    public static final /* synthetic */ Object r(C0109 c0109, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != a()) {
            e = 74;
            f = b();
        }
        return c0109.q(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object s(C0109 c0109, List list, Map map, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            map = null;
        }
        int i3 = e;
        int i4 = g;
        int i5 = i3 * (i3 + i4);
        int i6 = h;
        if (i5 % i6 != 0) {
            e = 88;
            f = 75;
            if (((i4 + 88) * 88) % i6 != 75) {
                e = b();
                f = b();
            }
        }
        return c0109.o(list, map, continuation);
    }

    public static final /* synthetic */ C0155 t(C0109 c0109) {
        C0155 c0155 = c0109.b;
        int iB = b();
        if ((iB * (g + iB)) % h != 0) {
            e = 56;
            f = b();
        }
        return c0155;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:39:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0207  */
    /* JADX WARN: Code duplicated, block: B:55:0x021c  */
    /* JADX WARN: Code duplicated, block: B:66:0x025a A[PHI: r1 r2 r4 r12 r13 r14
  0x025a: PHI (r1v15 kotlin.jvm.internal.Ref$BooleanRef) = (r1v7 kotlin.jvm.internal.Ref$BooleanRef), (r1v16 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:48:0x01e2, B:65:0x0258] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r2v17 java.util.List) = (r2v9 java.util.List), (r2v22 java.util.List) binds: [B:48:0x01e2, B:65:0x0258] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r4v17 java.lang.String) = (r4v7 java.lang.String), (r4v19 java.lang.String) binds: [B:48:0x01e2, B:65:0x0258] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r12v27 java.lang.String) = (r12v18 java.lang.String), (r12v28 java.lang.String) binds: [B:48:0x01e2, B:65:0x0258] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r13v22 java.util.List<java.lang.String>) = (r13v13 java.util.List<java.lang.String>), (r13v24 java.util.List<java.lang.String>) binds: [B:48:0x01e2, B:65:0x0258] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r14v17 rrdmyaixwdidvtq.αίαίίίί) = (r14v10 rrdmyaixwdidvtq.αίαίίίί), (r14v18 rrdmyaixwdidvtq.αίαίίίί) binds: [B:48:0x01e2, B:65:0x0258] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0260  */
    /* JADX WARN: Code duplicated, block: B:71:0x027b  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:78:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:82:0x02be  */
    /* JADX WARN: Code duplicated, block: B:86:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:88:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0313 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0314  */
    /* JADX WARN: Code duplicated, block: B:95:0x032d  */
    /* JADX WARN: Code duplicated, block: B:99:0x034e A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x023b, code lost:
    
        if (r2 == r3) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List<String> list, String str, String str2, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InMobileFailedException {
        d dVar;
        List mutableList;
        C0109 c0109;
        List<String> list2;
        List list3;
        String str3;
        String str4;
        Ref.BooleanRef booleanRef;
        String str5;
        List<String> list4;
        Ref.BooleanRef booleanRef2;
        String str6;
        C0109 c01010;
        List list5;
        String str7;
        Object objJ;
        List list6;
        String str8;
        Object objJ2;
        String str9;
        List list7;
        String str10;
        String str11;
        Object objJ3;
        List list8;
        String str12;
        List<String> list9;
        C0109 c01011;
        String str13;
        Object objJ4;
        List list10;
        String str14;
        int iB;
        Object objG;
        int i2;
        Object objS;
        String str15;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.s;
            if ((i3 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar.s = i3 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objJ5 = dVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (dVar2.s) {
            case 0:
                ResultKt.throwOnFailure(objJ5);
                mutableList = CollectionsKt.toMutableList((Collection) list);
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                int i4 = e;
                if ((i4 * (g + i4)) % h != 0) {
                    e = b();
                    f = b();
                }
                if (mutableList.isEmpty()) {
                    c0109 = this;
                    list2 = list;
                    list3 = mutableList;
                    str3 = str;
                    str4 = str2;
                    booleanRef = booleanRef3;
                    if (list3.isEmpty()) {
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 7;
                        objS = s(c0109, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 8;
                        objG = kotlinx.coroutines.q0.g(hVar, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                } else if (c1.a(mutableList, "ROOT_SIG", "root")) {
                    C0155 c0155 = this.b;
                    dVar2.j = this;
                    dVar2.k = list;
                    dVar2.l = str;
                    dVar2.m = str2;
                    dVar2.n = mutableList;
                    dVar2.o = booleanRef3;
                    dVar2.s = 1;
                    Object objJ6 = c0155.j("ROOT_SIG", dVar2);
                    if (objJ6 != coroutine_suspended) {
                        c01010 = this;
                        list5 = mutableList;
                        objJ5 = objJ6;
                        str5 = str;
                        list4 = list;
                        booleanRef2 = booleanRef3;
                        str6 = str2;
                        str7 = (String) objJ5;
                        C0155 c0156 = c01010.b;
                        dVar2.j = c01010;
                        dVar2.k = list4;
                        dVar2.l = str5;
                        dVar2.m = str6;
                        dVar2.n = list5;
                        dVar2.o = booleanRef2;
                        dVar2.p = str7;
                        dVar2.s = 2;
                        objJ = c0156.j("REMOTE_ROOT_SIG", dVar2);
                        if (objJ != coroutine_suspended) {
                            list6 = list5;
                            str8 = str7;
                            objJ5 = objJ;
                            str10 = (String) objJ5;
                            if (str10 != null && Intrinsics.areEqual(str10, str8)) {
                                list6.remove("ROOT_SIG");
                            }
                            mutableList = list6;
                            if (c1.a(mutableList, "MW_SIG", "malware")) {
                                C0155 c0157 = c01010.b;
                                dVar2.j = c01010;
                                dVar2.k = list4;
                                dVar2.l = str5;
                                dVar2.m = str6;
                                dVar2.n = mutableList;
                                dVar2.o = booleanRef2;
                                dVar2.p = null;
                                if (((b() + g) * b()) % h != f) {
                                    e = b();
                                    f = 43;
                                }
                                dVar2.s = 3;
                                objJ2 = c0157.j("MW_SIG", dVar2);
                                if (objJ2 != coroutine_suspended) {
                                    str9 = str6;
                                    list7 = mutableList;
                                    objJ5 = objJ2;
                                    str11 = (String) objJ5;
                                    C0155 c0158 = c01010.b;
                                    dVar2.j = c01010;
                                    dVar2.k = list4;
                                    dVar2.l = str5;
                                    dVar2.m = str9;
                                    dVar2.n = list7;
                                    dVar2.o = booleanRef2;
                                    dVar2.p = str11;
                                    dVar2.s = 4;
                                    objJ5 = c0158.j("REMOTE_MW_SIG", dVar2);
                                }
                                break;
                            } else if (mutableList.contains("LOG_CONFIG")) {
                                C0155 c0159 = c01010.b;
                                dVar2.j = c01010;
                                dVar2.k = list4;
                                dVar2.l = str5;
                                dVar2.m = str6;
                                dVar2.n = mutableList;
                                dVar2.o = booleanRef2;
                                dVar2.p = null;
                                dVar2.s = 5;
                                objJ3 = c0159.j("LOG_CONFIG", dVar2);
                                if (objJ3 != coroutine_suspended) {
                                    List list11 = mutableList;
                                    objJ5 = objJ3;
                                    list8 = list11;
                                    str12 = str5;
                                    list9 = list4;
                                    c01011 = c01010;
                                    str13 = (String) objJ5;
                                    C0155 c01510 = c01011.b;
                                    dVar2.j = c01011;
                                    dVar2.k = list9;
                                    dVar2.l = str12;
                                    dVar2.m = str6;
                                    dVar2.n = list8;
                                    dVar2.o = booleanRef2;
                                    dVar2.p = str13;
                                    dVar2.s = 6;
                                    objJ4 = c01510.j("REMOTE_LOG_CONFIG", dVar2);
                                    if (objJ4 != coroutine_suspended) {
                                        list10 = list8;
                                        str14 = str13;
                                        objJ5 = objJ4;
                                        str15 = (String) objJ5;
                                        if (str15 != null && Intrinsics.areEqual(str15, str14)) {
                                            list10.remove("LOG_CONFIG");
                                        }
                                        booleanRef = booleanRef2;
                                        str4 = str6;
                                        str3 = str12;
                                        list2 = list9;
                                        c0109 = c01011;
                                        list3 = list10;
                                        if (list3.isEmpty()) {
                                            dVar2.j = null;
                                            dVar2.k = null;
                                            dVar2.l = null;
                                            dVar2.m = null;
                                            i2 = e;
                                            if (((g + i2) * i2) % h != f) {
                                                e = b();
                                                f = 30;
                                            }
                                            dVar2.n = null;
                                            dVar2.o = null;
                                            dVar2.p = null;
                                            dVar2.s = 7;
                                            objS = s(c0109, list2, null, dVar2, 2, null);
                                            if (objS != coroutine_suspended) {
                                                return objS;
                                            }
                                        } else {
                                            h hVar2 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                                            iB = b();
                                            if ((iB * (g + iB)) % h != 0) {
                                                e = 87;
                                                f = 27;
                                            }
                                            dVar2.j = null;
                                            dVar2.k = null;
                                            dVar2.l = null;
                                            dVar2.m = null;
                                            dVar2.n = null;
                                            dVar2.o = null;
                                            dVar2.p = null;
                                            dVar2.s = 8;
                                            objG = kotlinx.coroutines.q0.g(hVar2, dVar2);
                                            if (objG != coroutine_suspended) {
                                                return objG;
                                            }
                                        }
                                    }
                                }
                            } else {
                                list3 = mutableList;
                                str4 = str6;
                                str3 = str5;
                                list2 = list4;
                                c0109 = c01010;
                                booleanRef = booleanRef2;
                                if (list3.isEmpty()) {
                                    dVar2.j = null;
                                    dVar2.k = null;
                                    dVar2.l = null;
                                    dVar2.m = null;
                                    i2 = e;
                                    if (((g + i2) * i2) % h != f) {
                                        e = b();
                                        f = 30;
                                    }
                                    dVar2.n = null;
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.s = 7;
                                    objS = s(c0109, list2, null, dVar2, 2, null);
                                    if (objS != coroutine_suspended) {
                                        return objS;
                                    }
                                } else {
                                    h hVar3 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                                    iB = b();
                                    if ((iB * (g + iB)) % h != 0) {
                                        e = 87;
                                        f = 27;
                                    }
                                    dVar2.j = null;
                                    dVar2.k = null;
                                    dVar2.l = null;
                                    dVar2.m = null;
                                    dVar2.n = null;
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.s = 8;
                                    objG = kotlinx.coroutines.q0.g(hVar3, dVar2);
                                    if (objG != coroutine_suspended) {
                                        return objG;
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
                    c01010 = this;
                    if (c1.a(mutableList, "MW_SIG", "malware")) {
                        C0155 c01511 = c01010.b;
                        dVar2.j = c01010;
                        dVar2.k = list4;
                        dVar2.l = str5;
                        dVar2.m = str6;
                        dVar2.n = mutableList;
                        dVar2.o = booleanRef2;
                        dVar2.p = null;
                        if (((b() + g) * b()) % h != f) {
                            e = b();
                            f = 43;
                        }
                        dVar2.s = 3;
                        objJ2 = c01511.j("MW_SIG", dVar2);
                        if (objJ2 != coroutine_suspended) {
                            str9 = str6;
                            list7 = mutableList;
                            objJ5 = objJ2;
                            str11 = (String) objJ5;
                            C0155 c01512 = c01010.b;
                            dVar2.j = c01010;
                            dVar2.k = list4;
                            dVar2.l = str5;
                            dVar2.m = str9;
                            dVar2.n = list7;
                            dVar2.o = booleanRef2;
                            dVar2.p = str11;
                            dVar2.s = 4;
                            objJ5 = c01512.j("REMOTE_MW_SIG", dVar2);
                        }
                        break;
                    } else if (mutableList.contains("LOG_CONFIG")) {
                        C0155 c01513 = c01010.b;
                        dVar2.j = c01010;
                        dVar2.k = list4;
                        dVar2.l = str5;
                        dVar2.m = str6;
                        dVar2.n = mutableList;
                        dVar2.o = booleanRef2;
                        dVar2.p = null;
                        dVar2.s = 5;
                        objJ3 = c01513.j("LOG_CONFIG", dVar2);
                        if (objJ3 != coroutine_suspended) {
                            List list12 = mutableList;
                            objJ5 = objJ3;
                            list8 = list12;
                            str12 = str5;
                            list9 = list4;
                            c01011 = c01010;
                            str13 = (String) objJ5;
                            C0155 c01514 = c01011.b;
                            dVar2.j = c01011;
                            dVar2.k = list9;
                            dVar2.l = str12;
                            dVar2.m = str6;
                            dVar2.n = list8;
                            dVar2.o = booleanRef2;
                            dVar2.p = str13;
                            dVar2.s = 6;
                            objJ4 = c01514.j("REMOTE_LOG_CONFIG", dVar2);
                            if (objJ4 != coroutine_suspended) {
                                list10 = list8;
                                str14 = str13;
                                objJ5 = objJ4;
                                str15 = (String) objJ5;
                                if (str15 != null) {
                                    list10.remove("LOG_CONFIG");
                                }
                                booleanRef = booleanRef2;
                                str4 = str6;
                                str3 = str12;
                                list2 = list9;
                                c0109 = c01011;
                                list3 = list10;
                                if (list3.isEmpty()) {
                                    dVar2.j = null;
                                    dVar2.k = null;
                                    dVar2.l = null;
                                    dVar2.m = null;
                                    i2 = e;
                                    if (((g + i2) * i2) % h != f) {
                                        e = b();
                                        f = 30;
                                    }
                                    dVar2.n = null;
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.s = 7;
                                    objS = s(c0109, list2, null, dVar2, 2, null);
                                    if (objS != coroutine_suspended) {
                                        return objS;
                                    }
                                } else {
                                    h hVar4 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                                    iB = b();
                                    if ((iB * (g + iB)) % h != 0) {
                                        e = 87;
                                        f = 27;
                                    }
                                    dVar2.j = null;
                                    dVar2.k = null;
                                    dVar2.l = null;
                                    dVar2.m = null;
                                    dVar2.n = null;
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.s = 8;
                                    objG = kotlinx.coroutines.q0.g(hVar4, dVar2);
                                    if (objG != coroutine_suspended) {
                                        return objG;
                                    }
                                }
                            }
                        }
                    } else {
                        list3 = mutableList;
                        str4 = str6;
                        str3 = str5;
                        list2 = list4;
                        c0109 = c01010;
                        booleanRef = booleanRef2;
                        if (list3.isEmpty()) {
                            dVar2.j = null;
                            dVar2.k = null;
                            dVar2.l = null;
                            dVar2.m = null;
                            i2 = e;
                            if (((g + i2) * i2) % h != f) {
                                e = b();
                                f = 30;
                            }
                            dVar2.n = null;
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.s = 7;
                            objS = s(c0109, list2, null, dVar2, 2, null);
                            if (objS != coroutine_suspended) {
                                return objS;
                            }
                        } else {
                            h hVar5 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                            iB = b();
                            if ((iB * (g + iB)) % h != 0) {
                                e = 87;
                                f = 27;
                            }
                            dVar2.j = null;
                            dVar2.k = null;
                            dVar2.l = null;
                            dVar2.m = null;
                            dVar2.n = null;
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.s = 8;
                            objG = kotlinx.coroutines.q0.g(hVar5, dVar2);
                            if (objG != coroutine_suspended) {
                                return objG;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) dVar2.o;
                List list13 = (List) dVar2.n;
                str6 = (String) dVar2.m;
                str5 = (String) dVar2.l;
                list4 = (List) dVar2.k;
                c01010 = (C0109) dVar2.j;
                ResultKt.throwOnFailure(objJ5);
                booleanRef2 = booleanRef4;
                list5 = list13;
                str7 = (String) objJ5;
                C0155 c01515 = c01010.b;
                dVar2.j = c01010;
                dVar2.k = list4;
                dVar2.l = str5;
                dVar2.m = str6;
                dVar2.n = list5;
                dVar2.o = booleanRef2;
                dVar2.p = str7;
                dVar2.s = 2;
                objJ = c01515.j("REMOTE_ROOT_SIG", dVar2);
                if (objJ != coroutine_suspended) {
                    list6 = list5;
                    str8 = str7;
                    objJ5 = objJ;
                    str10 = (String) objJ5;
                    if (str10 != null) {
                        list6.remove("ROOT_SIG");
                    }
                    mutableList = list6;
                    if (c1.a(mutableList, "MW_SIG", "malware")) {
                        C0155 c01516 = c01010.b;
                        dVar2.j = c01010;
                        dVar2.k = list4;
                        dVar2.l = str5;
                        dVar2.m = str6;
                        dVar2.n = mutableList;
                        dVar2.o = booleanRef2;
                        dVar2.p = null;
                        if (((b() + g) * b()) % h != f) {
                            e = b();
                            f = 43;
                        }
                        dVar2.s = 3;
                        objJ2 = c01516.j("MW_SIG", dVar2);
                        if (objJ2 != coroutine_suspended) {
                            str9 = str6;
                            list7 = mutableList;
                            objJ5 = objJ2;
                            str11 = (String) objJ5;
                            C0155 c01517 = c01010.b;
                            dVar2.j = c01010;
                            dVar2.k = list4;
                            dVar2.l = str5;
                            dVar2.m = str9;
                            dVar2.n = list7;
                            dVar2.o = booleanRef2;
                            dVar2.p = str11;
                            dVar2.s = 4;
                            objJ5 = c01517.j("REMOTE_MW_SIG", dVar2);
                        }
                        break;
                    } else if (mutableList.contains("LOG_CONFIG")) {
                        C0155 c01518 = c01010.b;
                        dVar2.j = c01010;
                        dVar2.k = list4;
                        dVar2.l = str5;
                        dVar2.m = str6;
                        dVar2.n = mutableList;
                        dVar2.o = booleanRef2;
                        dVar2.p = null;
                        dVar2.s = 5;
                        objJ3 = c01518.j("LOG_CONFIG", dVar2);
                        if (objJ3 != coroutine_suspended) {
                            List list14 = mutableList;
                            objJ5 = objJ3;
                            list8 = list14;
                            str12 = str5;
                            list9 = list4;
                            c01011 = c01010;
                            str13 = (String) objJ5;
                            C0155 c01519 = c01011.b;
                            dVar2.j = c01011;
                            dVar2.k = list9;
                            dVar2.l = str12;
                            dVar2.m = str6;
                            dVar2.n = list8;
                            dVar2.o = booleanRef2;
                            dVar2.p = str13;
                            dVar2.s = 6;
                            objJ4 = c01519.j("REMOTE_LOG_CONFIG", dVar2);
                            if (objJ4 != coroutine_suspended) {
                                list10 = list8;
                                str14 = str13;
                                objJ5 = objJ4;
                                str15 = (String) objJ5;
                                if (str15 != null) {
                                    list10.remove("LOG_CONFIG");
                                }
                                booleanRef = booleanRef2;
                                str4 = str6;
                                str3 = str12;
                                list2 = list9;
                                c0109 = c01011;
                                list3 = list10;
                                if (list3.isEmpty()) {
                                    dVar2.j = null;
                                    dVar2.k = null;
                                    dVar2.l = null;
                                    dVar2.m = null;
                                    i2 = e;
                                    if (((g + i2) * i2) % h != f) {
                                        e = b();
                                        f = 30;
                                    }
                                    dVar2.n = null;
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.s = 7;
                                    objS = s(c0109, list2, null, dVar2, 2, null);
                                    if (objS != coroutine_suspended) {
                                        return objS;
                                    }
                                } else {
                                    h hVar6 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                                    iB = b();
                                    if ((iB * (g + iB)) % h != 0) {
                                        e = 87;
                                        f = 27;
                                    }
                                    dVar2.j = null;
                                    dVar2.k = null;
                                    dVar2.l = null;
                                    dVar2.m = null;
                                    dVar2.n = null;
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.s = 8;
                                    objG = kotlinx.coroutines.q0.g(hVar6, dVar2);
                                    if (objG != coroutine_suspended) {
                                        return objG;
                                    }
                                }
                            }
                        }
                    } else {
                        list3 = mutableList;
                        str4 = str6;
                        str3 = str5;
                        list2 = list4;
                        c0109 = c01010;
                        booleanRef = booleanRef2;
                        if (list3.isEmpty()) {
                            dVar2.j = null;
                            dVar2.k = null;
                            dVar2.l = null;
                            dVar2.m = null;
                            i2 = e;
                            if (((g + i2) * i2) % h != f) {
                                e = b();
                                f = 30;
                            }
                            dVar2.n = null;
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.s = 7;
                            objS = s(c0109, list2, null, dVar2, 2, null);
                            if (objS != coroutine_suspended) {
                                return objS;
                            }
                        } else {
                            h hVar7 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                            iB = b();
                            if ((iB * (g + iB)) % h != 0) {
                                e = 87;
                                f = 27;
                            }
                            dVar2.j = null;
                            dVar2.k = null;
                            dVar2.l = null;
                            dVar2.m = null;
                            dVar2.n = null;
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.s = 8;
                            objG = kotlinx.coroutines.q0.g(hVar7, dVar2);
                            if (objG != coroutine_suspended) {
                                return objG;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                str8 = (String) dVar2.p;
                booleanRef2 = (Ref.BooleanRef) dVar2.o;
                List list15 = (List) dVar2.n;
                String str16 = (String) dVar2.m;
                String str17 = (String) dVar2.l;
                List<String> list16 = (List) dVar2.k;
                C0109 c01012 = (C0109) dVar2.j;
                ResultKt.throwOnFailure(objJ5);
                list6 = list15;
                str6 = str16;
                str5 = str17;
                list4 = list16;
                c01010 = c01012;
                str10 = (String) objJ5;
                if (str10 != null) {
                    list6.remove("ROOT_SIG");
                }
                mutableList = list6;
                if (c1.a(mutableList, "MW_SIG", "malware")) {
                    C0155 c015110 = c01010.b;
                    dVar2.j = c01010;
                    dVar2.k = list4;
                    dVar2.l = str5;
                    dVar2.m = str6;
                    dVar2.n = mutableList;
                    dVar2.o = booleanRef2;
                    dVar2.p = null;
                    if (((b() + g) * b()) % h != f) {
                        e = b();
                        f = 43;
                    }
                    dVar2.s = 3;
                    objJ2 = c015110.j("MW_SIG", dVar2);
                    if (objJ2 != coroutine_suspended) {
                        str9 = str6;
                        list7 = mutableList;
                        objJ5 = objJ2;
                        str11 = (String) objJ5;
                        C0155 c015111 = c01010.b;
                        dVar2.j = c01010;
                        dVar2.k = list4;
                        dVar2.l = str5;
                        dVar2.m = str9;
                        dVar2.n = list7;
                        dVar2.o = booleanRef2;
                        dVar2.p = str11;
                        dVar2.s = 4;
                        objJ5 = c015111.j("REMOTE_MW_SIG", dVar2);
                    }
                    break;
                } else if (mutableList.contains("LOG_CONFIG")) {
                    C0155 c015112 = c01010.b;
                    dVar2.j = c01010;
                    dVar2.k = list4;
                    dVar2.l = str5;
                    dVar2.m = str6;
                    dVar2.n = mutableList;
                    dVar2.o = booleanRef2;
                    dVar2.p = null;
                    dVar2.s = 5;
                    objJ3 = c015112.j("LOG_CONFIG", dVar2);
                    if (objJ3 != coroutine_suspended) {
                        List list17 = mutableList;
                        objJ5 = objJ3;
                        list8 = list17;
                        str12 = str5;
                        list9 = list4;
                        c01011 = c01010;
                        str13 = (String) objJ5;
                        C0155 c015113 = c01011.b;
                        dVar2.j = c01011;
                        dVar2.k = list9;
                        dVar2.l = str12;
                        dVar2.m = str6;
                        dVar2.n = list8;
                        dVar2.o = booleanRef2;
                        dVar2.p = str13;
                        dVar2.s = 6;
                        objJ4 = c015113.j("REMOTE_LOG_CONFIG", dVar2);
                        if (objJ4 != coroutine_suspended) {
                            list10 = list8;
                            str14 = str13;
                            objJ5 = objJ4;
                            str15 = (String) objJ5;
                            if (str15 != null) {
                                list10.remove("LOG_CONFIG");
                            }
                            booleanRef = booleanRef2;
                            str4 = str6;
                            str3 = str12;
                            list2 = list9;
                            c0109 = c01011;
                            list3 = list10;
                            if (list3.isEmpty()) {
                                dVar2.j = null;
                                dVar2.k = null;
                                dVar2.l = null;
                                dVar2.m = null;
                                i2 = e;
                                if (((g + i2) * i2) % h != f) {
                                    e = b();
                                    f = 30;
                                }
                                dVar2.n = null;
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.s = 7;
                                objS = s(c0109, list2, null, dVar2, 2, null);
                                if (objS != coroutine_suspended) {
                                    return objS;
                                }
                            } else {
                                h hVar8 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                                iB = b();
                                if ((iB * (g + iB)) % h != 0) {
                                    e = 87;
                                    f = 27;
                                }
                                dVar2.j = null;
                                dVar2.k = null;
                                dVar2.l = null;
                                dVar2.m = null;
                                dVar2.n = null;
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.s = 8;
                                objG = kotlinx.coroutines.q0.g(hVar8, dVar2);
                                if (objG != coroutine_suspended) {
                                    return objG;
                                }
                            }
                        }
                    }
                } else {
                    list3 = mutableList;
                    str4 = str6;
                    str3 = str5;
                    list2 = list4;
                    c0109 = c01010;
                    booleanRef = booleanRef2;
                    if (list3.isEmpty()) {
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 7;
                        objS = s(c0109, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar9 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 8;
                        objG = kotlinx.coroutines.q0.g(hVar9, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) dVar2.o;
                List list18 = (List) dVar2.n;
                String str18 = (String) dVar2.m;
                String str19 = (String) dVar2.l;
                List<String> list19 = (List) dVar2.k;
                C0109 c01013 = (C0109) dVar2.j;
                ResultKt.throwOnFailure(objJ5);
                c01010 = c01013;
                list4 = list19;
                str5 = str19;
                str9 = str18;
                list7 = list18;
                booleanRef2 = booleanRef5;
                str11 = (String) objJ5;
                C0155 c015114 = c01010.b;
                dVar2.j = c01010;
                dVar2.k = list4;
                dVar2.l = str5;
                dVar2.m = str9;
                dVar2.n = list7;
                dVar2.o = booleanRef2;
                dVar2.p = str11;
                dVar2.s = 4;
                objJ5 = c015114.j("REMOTE_MW_SIG", dVar2);
                break;
            case 4:
                str11 = (String) dVar2.p;
                booleanRef2 = (Ref.BooleanRef) dVar2.o;
                list7 = (List) dVar2.n;
                str9 = (String) dVar2.m;
                str5 = (String) dVar2.l;
                list4 = (List) dVar2.k;
                c01010 = (C0109) dVar2.j;
                ResultKt.throwOnFailure(objJ5);
                if (Intrinsics.areEqual((String) objJ5, str11)) {
                    list7.remove("MW_SIG");
                } else if (gq0.h0.n(c01010.d, "mwSigListVersion", null, 2, null) != null) {
                    booleanRef2.element = true;
                }
                mutableList = list7;
                str6 = str9;
                if (mutableList.contains("LOG_CONFIG")) {
                    C0155 c015115 = c01010.b;
                    dVar2.j = c01010;
                    dVar2.k = list4;
                    dVar2.l = str5;
                    dVar2.m = str6;
                    dVar2.n = mutableList;
                    dVar2.o = booleanRef2;
                    dVar2.p = null;
                    dVar2.s = 5;
                    objJ3 = c015115.j("LOG_CONFIG", dVar2);
                    if (objJ3 != coroutine_suspended) {
                        List list110 = mutableList;
                        objJ5 = objJ3;
                        list8 = list110;
                        str12 = str5;
                        list9 = list4;
                        c01011 = c01010;
                        str13 = (String) objJ5;
                        C0155 c015116 = c01011.b;
                        dVar2.j = c01011;
                        dVar2.k = list9;
                        dVar2.l = str12;
                        dVar2.m = str6;
                        dVar2.n = list8;
                        dVar2.o = booleanRef2;
                        dVar2.p = str13;
                        dVar2.s = 6;
                        objJ4 = c015116.j("REMOTE_LOG_CONFIG", dVar2);
                        if (objJ4 != coroutine_suspended) {
                            list10 = list8;
                            str14 = str13;
                            objJ5 = objJ4;
                            str15 = (String) objJ5;
                            if (str15 != null) {
                                list10.remove("LOG_CONFIG");
                            }
                            booleanRef = booleanRef2;
                            str4 = str6;
                            str3 = str12;
                            list2 = list9;
                            c0109 = c01011;
                            list3 = list10;
                            if (list3.isEmpty()) {
                                dVar2.j = null;
                                dVar2.k = null;
                                dVar2.l = null;
                                dVar2.m = null;
                                i2 = e;
                                if (((g + i2) * i2) % h != f) {
                                    e = b();
                                    f = 30;
                                }
                                dVar2.n = null;
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.s = 7;
                                objS = s(c0109, list2, null, dVar2, 2, null);
                                if (objS != coroutine_suspended) {
                                    return objS;
                                }
                            } else {
                                h hVar10 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                                iB = b();
                                if ((iB * (g + iB)) % h != 0) {
                                    e = 87;
                                    f = 27;
                                }
                                dVar2.j = null;
                                dVar2.k = null;
                                dVar2.l = null;
                                dVar2.m = null;
                                dVar2.n = null;
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.s = 8;
                                objG = kotlinx.coroutines.q0.g(hVar10, dVar2);
                                if (objG != coroutine_suspended) {
                                    return objG;
                                }
                            }
                        }
                    }
                } else {
                    list3 = mutableList;
                    str4 = str6;
                    str3 = str5;
                    list2 = list4;
                    c0109 = c01010;
                    booleanRef = booleanRef2;
                    if (list3.isEmpty()) {
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 7;
                        objS = s(c0109, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar11 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 8;
                        objG = kotlinx.coroutines.q0.g(hVar11, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                }
                return coroutine_suspended;
            case 5:
                Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) dVar2.o;
                List list20 = (List) dVar2.n;
                str6 = (String) dVar2.m;
                str12 = (String) dVar2.l;
                list9 = (List) dVar2.k;
                c01011 = (C0109) dVar2.j;
                ResultKt.throwOnFailure(objJ5);
                booleanRef2 = booleanRef6;
                list8 = list20;
                str13 = (String) objJ5;
                C0155 c015117 = c01011.b;
                dVar2.j = c01011;
                dVar2.k = list9;
                dVar2.l = str12;
                dVar2.m = str6;
                dVar2.n = list8;
                dVar2.o = booleanRef2;
                dVar2.p = str13;
                dVar2.s = 6;
                objJ4 = c015117.j("REMOTE_LOG_CONFIG", dVar2);
                if (objJ4 != coroutine_suspended) {
                    list10 = list8;
                    str14 = str13;
                    objJ5 = objJ4;
                    str15 = (String) objJ5;
                    if (str15 != null) {
                        list10.remove("LOG_CONFIG");
                    }
                    booleanRef = booleanRef2;
                    str4 = str6;
                    str3 = str12;
                    list2 = list9;
                    c0109 = c01011;
                    list3 = list10;
                    if (list3.isEmpty()) {
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 7;
                        objS = s(c0109, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar12 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.j = null;
                        dVar2.k = null;
                        dVar2.l = null;
                        dVar2.m = null;
                        dVar2.n = null;
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.s = 8;
                        objG = kotlinx.coroutines.q0.g(hVar12, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                }
                return coroutine_suspended;
            case 6:
                str14 = (String) dVar2.p;
                booleanRef2 = (Ref.BooleanRef) dVar2.o;
                List list21 = (List) dVar2.n;
                String str20 = (String) dVar2.m;
                String str21 = (String) dVar2.l;
                List<String> list22 = (List) dVar2.k;
                C0109 c01014 = (C0109) dVar2.j;
                ResultKt.throwOnFailure(objJ5);
                list10 = list21;
                str6 = str20;
                str12 = str21;
                list9 = list22;
                c01011 = c01014;
                str15 = (String) objJ5;
                if (str15 != null) {
                    list10.remove("LOG_CONFIG");
                }
                booleanRef = booleanRef2;
                str4 = str6;
                str3 = str12;
                list2 = list9;
                c0109 = c01011;
                list3 = list10;
                if (list3.isEmpty()) {
                    dVar2.j = null;
                    dVar2.k = null;
                    dVar2.l = null;
                    dVar2.m = null;
                    i2 = e;
                    if (((g + i2) * i2) % h != f) {
                        e = b();
                        f = 30;
                    }
                    dVar2.n = null;
                    dVar2.o = null;
                    dVar2.p = null;
                    dVar2.s = 7;
                    objS = s(c0109, list2, null, dVar2, 2, null);
                    if (objS != coroutine_suspended) {
                        return objS;
                    }
                } else {
                    h hVar13 = new h(booleanRef, new ArrayList(), list3, c0109, str3, str4, list2, null);
                    iB = b();
                    if ((iB * (g + iB)) % h != 0) {
                        e = 87;
                        f = 27;
                    }
                    dVar2.j = null;
                    dVar2.k = null;
                    dVar2.l = null;
                    dVar2.m = null;
                    dVar2.n = null;
                    dVar2.o = null;
                    dVar2.p = null;
                    dVar2.s = 8;
                    objG = kotlinx.coroutines.q0.g(hVar13, dVar2);
                    if (objG != coroutine_suspended) {
                        return objG;
                    }
                }
                return coroutine_suspended;
            case 7:
                ResultKt.throwOnFailure(objJ5);
                return objJ5;
            case 8:
                ResultKt.throwOnFailure(objJ5);
                int i5 = e;
                if (((g + i5) * i5) % h != f) {
                    e = b();
                    f = 22;
                }
                return objJ5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        if (r7.a(r0) == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, Continuation<? super Unit> continuation) {
        c cVar;
        Object objM21constructorimpl;
        Throwable thM24exceptionOrNullimpl;
        C0109 c0109;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.o;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar.o = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objO = cVar.m;
        int i3 = e;
        if (((g + i3) * i3) % h != a()) {
            e = b();
            f = b();
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = cVar.o;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objO);
                Result.Companion companion = Result.INSTANCE;
                C0155 c0155 = this.b;
                cVar.j = this;
                cVar.k = str;
                cVar.l = this;
                cVar.o = 1;
                objO = c0155.o(cVar);
                if (objO != coroutine_suspended) {
                    c0109 = this;
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                this = (C0109) cVar.l;
                str = (String) cVar.k;
                c0109 = (C0109) cVar.j;
                try {
                    ResultKt.throwOnFailure(objO);
                } catch (Throwable th) {
                    th = th;
                    this = c0109;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                }
            } else if (i4 == 2) {
                this = (C0109) cVar.j;
                ResultKt.throwOnFailure(objO);
                objM21constructorimpl = Result.m21constructorimpl((byte[]) objO);
                thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl != null) {
                    w0.f(s0.a, thM24exceptionOrNullimpl, g.a);
                }
                C0155 c0156 = this.b;
                cVar.j = null;
                cVar.k = null;
                cVar.l = null;
                cVar.o = 3;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objO);
            }
            int i5 = e;
            if (((g + i5) * i5) % h != f) {
                e = b();
                f = b();
            }
            return Unit.INSTANCE;
            n1 n1Var = this.a;
            cVar.j = c0109;
            cVar.k = null;
            cVar.l = null;
            cVar.o = 2;
            objO = n1Var.d(str, (byte[]) objO, cVar);
            if (objO != coroutine_suspended) {
                this = c0109;
                objM21constructorimpl = Result.m21constructorimpl((byte[]) objO);
                thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                if (thM24exceptionOrNullimpl != null) {
                    w0.f(s0.a, thM24exceptionOrNullimpl, g.a);
                }
                C0155 c0157 = this.b;
                cVar.j = null;
                cVar.k = null;
                cVar.l = null;
                cVar.o = 3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
    
        if (r8 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, String str2, Continuation<? super List<InAuthenticateMessage>> continuation) throws InvalidParameterException, InvalidResponseException, InMobileFailedException {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.n;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                jVar.n = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objL = jVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objL);
            if (str2 == null) {
                throw new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
            }
            C0155 c0155 = this.b;
            jVar.j = this;
            jVar.k = str2;
            jVar.n = 1;
            objL = c0155.l(str, jVar);
            if (objL != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str2 = (String) jVar.k;
            int iB = b();
            if ((iB * (g + iB)) % h != 0) {
                e = 48;
                f = 59;
            }
            this = (C0109) jVar.j;
            ResultKt.throwOnFailure(objL);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0109) jVar.j;
            ResultKt.throwOnFailure(objL);
        }
        Map map = (Map) objL;
        boolean zContainsKey = map.containsKey("messages");
        int i4 = e;
        if ((i4 * (g + i4)) % h != 0) {
            e = 17;
            f = b();
        }
        if (!zContainsKey) {
            throw new InvalidResponseException("ERROR_DECRYPTING_OBJECT", "Failed to handle pending messages payload");
        }
        String strValueOf = String.valueOf(map.get("messages"));
        Type typeToken = new C0111().getType();
        p1 p1Var = this.c;
        Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
        return p1Var.f(strValueOf, typeToken);
        jVar.j = this;
        jVar.k = null;
        jVar.n = 2;
        objL = this.l(str2, (byte[]) objL, jVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        if (r14 == r0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InvalidResponseException, InMobileFailedException {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.n;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                iVar.n = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        i iVar2 = iVar;
        Object objH = iVar2.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar2.n;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    str2 = (String) iVar2.k;
                    this = (C0109) iVar2.j;
                    ResultKt.throwOnFailure(objH);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (C0109) iVar2.j;
                    int i4 = e;
                    if ((i4 * (g + i4)) % d() != 0) {
                        e = 99;
                        f = 55;
                    }
                    ResultKt.throwOnFailure(objH);
                }
                Type typeToken = new C0110().getType();
                p1 p1Var = this.c;
                String strDecodeToString = StringsKt.decodeToString((byte[]) objH);
                Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
                return p1Var.f(strDecodeToString, typeToken);
            }
            ResultKt.throwOnFailure(objH);
            if (str.length() == 0) {
                throw new InvalidParameterException("MISSING_PARAMETER : RESPONSE", "The custom response message parameter is null or empty");
            }
            String confirmationID = inAuthenticateMessage.getConfirmationID();
            if (confirmationID == null || confirmationID.length() == 0) {
                throw new InvalidParameterException("INVALID INAUTHENTICATE MESSAGE", "InAuthenticateMessage is null or empty");
            }
            if (str2.length() == 0) {
                InvalidParameterException invalidParameterException = new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
                int i5 = e;
                if ((i5 * (g + i5)) % h == 0) {
                    throw invalidParameterException;
                }
                e = b();
                f = 84;
                throw invalidParameterException;
            }
            C0155 c0155 = this.b;
            iVar2.j = this;
            iVar2.k = str2;
            iVar2.n = 1;
            objH = c0155.H(inAuthenticateMessage, str, str3, str4, iVar2);
            if (objH != coroutine_suspended) {
            }
            return coroutine_suspended;
            byte[] bArr = (byte[]) objH;
            n1 n1Var = this.a;
            iVar2.j = this;
            iVar2.k = null;
            iVar2.n = 2;
            objH = n1Var.d(str2, bArr, iVar2);
        } catch (Exception e2) {
            s0.a.h("sendCustomerResponse", e2);
            throw new InvalidResponseException("ERROR_DECRYPTING_OBJECT", "Failed to send customer response payload: " + e2.getMessage());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r5.d(r7, r8, r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, String str2, Continuation<? super Unit> continuation) throws InvalidParameterException, InMobileFailedException {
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
        Object objG = bVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            if (str2 == null) {
                throw new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
            }
            C0155 c0155 = this.b;
            bVar.j = this;
            bVar.k = str2;
            bVar.n = 1;
            objG = c0155.g(str, bVar);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str2 = (String) bVar.k;
            this = (C0109) bVar.j;
            if (((e + c()) * e) % h != f) {
                e = 89;
                f = 42;
            }
            ResultKt.throwOnFailure(objG);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        return Unit.INSTANCE;
        byte[] bArr = (byte[]) objG;
        int i4 = e;
        if ((i4 * (g + i4)) % h != 0) {
            e = b();
            f = b();
        }
        n1 n1Var = this.a;
        bVar.j = null;
        bVar.k = null;
        bVar.n = 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        if (r0 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InMobileFailedException {
        l lVar;
        Map<String, String> map2;
        String str6;
        String str7;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.p;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                lVar.p = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        l lVar2 = lVar;
        Object objD = lVar2.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar2.p;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            C0155 c0155 = this.b;
            lVar2.j = this;
            map2 = map;
            lVar2.k = map2;
            int i4 = e;
            if (((g + i4) * i4) % h != f) {
                e = b();
                f = 18;
            }
            str6 = str4;
            lVar2.l = str6;
            str7 = str5;
            lVar2.m = str7;
            lVar2.p = 1;
            if (c0155.c(str, bArr, str2, str3, lVar2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            String str8 = (String) lVar2.m;
            String str9 = (String) lVar2.l;
            Object obj = lVar2.k;
            int i5 = e;
            if (((g + i5) * i5) % d() != f) {
                e = 96;
                f = 94;
            }
            C0109 c0109 = (C0109) lVar2.j;
            ResultKt.throwOnFailure(objD);
            str7 = str8;
            str6 = str9;
            map2 = (Map) obj;
            this = c0109;
        } else {
            if (i3 == 2) {
                ResultKt.throwOnFailure(objD);
                return objD;
            }
            if (i3 == 3) {
                String str10 = (String) lVar2.k;
                C0109 c01010 = (C0109) lVar2.j;
                ResultKt.throwOnFailure(objD);
                str6 = str10;
                this = c01010;
                n1 n1Var = this.a;
                lVar2.j = this;
                lVar2.k = null;
                lVar2.p = 4;
                objD = n1Var.d(str6, (byte[]) objD, lVar2);
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (C0109) lVar2.j;
                ResultKt.throwOnFailure(objD);
            }
        }
        return this.b.h((byte[]) objD);
        if (this.b.v()) {
            lVar2.j = null;
            lVar2.k = null;
            lVar2.l = null;
            lVar2.m = null;
            lVar2.p = 2;
            Object objQ = this.q(lVar2);
            if (objQ != coroutine_suspended) {
                return objQ;
            }
        } else {
            C0155 c0156 = this.b;
            lVar2.j = this;
            lVar2.k = str6;
            lVar2.l = null;
            lVar2.m = null;
            lVar2.p = 3;
            objD = c0156.d(map2, str7, lVar2);
            if (objD != coroutine_suspended) {
                n1 n1Var2 = this.a;
                lVar2.j = this;
                lVar2.k = null;
                lVar2.p = 4;
                objD = n1Var2.d(str6, (byte[]) objD, lVar2);
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object m(List<String> list, Map<String, String> map, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InMobileFailedException {
        k kVar;
        String string;
        String str3;
        C0109 c0109;
        String str4;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.o;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                kVar.o = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        k kVar2 = kVar;
        Object objD = kVar2.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar2.o;
        if (i3 != 0) {
            if (i3 == 1) {
                String str5 = (String) kVar2.l;
                str3 = (String) kVar2.k;
                C0109 c01010 = (C0109) kVar2.j;
                ResultKt.throwOnFailure(objD);
                string = str5;
                this = c01010;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) kVar2.k;
                c0109 = (C0109) kVar2.j;
                ResultKt.throwOnFailure(objD);
            }
            c0109.b.h((byte[]) objD);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        ResultKt.throwOnFailure(objD);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            rrdmyaixwdidvtq.h hVarA = rrdmyaixwdidvtq.h.f31043E043E.a((String) it.next());
            if (hVarA != null) {
                arrayList.add(hVarA);
            }
        }
        if (((e + c()) * e) % h != f) {
            e = b();
            f = b();
        }
        boolean zContains = list.contains("android_message_digest");
        if (!zContains && arrayList.isEmpty() && !list.isEmpty()) {
            throw new InvalidParameterException("THE SELECTED LOGS ARE NOT IN THE SERVER LOG CONFIGURATION", "Selected logs are not in the server log config: " + list);
        }
        string = (str == null || str.length() == 0) ? UUID.randomUUID().toString() : str;
        Intrinsics.checkNotNullExpressionValue(string, "if (transactionId.isNull…  transactionId\n        }");
        C0155 c0155 = this.b;
        kVar2.j = this;
        kVar2.k = str2;
        kVar2.l = string;
        kVar2.o = 1;
        Object objD2 = c0155.D(arrayList, zContains, map, string, map2, mLEventType, kVar2);
        int i4 = e;
        if ((i4 * (g + i4)) % h != 0) {
            e = 69;
            f = b();
        }
        if (objD2 != coroutine_suspended) {
            objD = objD2;
            str3 = str2;
        }
        return coroutine_suspended;
        n1 n1Var = this.a;
        kVar2.j = this;
        kVar2.k = string;
        kVar2.l = null;
        kVar2.o = 2;
        objD = n1Var.d(str3, (byte[]) objD, kVar2);
        if (objD != coroutine_suspended) {
            c0109 = this;
            str4 = string;
            c0109.b.h((byte[]) objD);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        return coroutine_suspended;
    }
}
