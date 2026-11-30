package rrdmyaixwdidvtq;

import com.google.gson.reflect.TypeToken;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InvalidParameterException;
import com.inmobile.MMEConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wr0.c1;
import wr0.n1;
import wr0.p1;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJC\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018Jm\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J=\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J-\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)JK\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010/Ju\u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\r2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010\f2\n\b\u0002\u00106\u001a\u0004\u0018\u000107H\u0086@ø\u0001\u0000¢\u0006\u0002\u00108J\u0019\u00109\u001a\u00020:2\u0006\u0010 \u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010;J%\u0010<\u001a\u00020:2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/inmobile/sse/MMECommon;", "", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "apiCore", "Lcom/inmobile/sse/core/api/ApiCore;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "(Lcom/inmobile/sse/networking/NetworkRequestService;Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "getFakeListRequestResponse", "", "", "requestList", "", "serverResponse", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFakeRegistrationResponse", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingMessagesFromServer", "Lcom/inmobile/InAuthenticateMessage;", "uID", "serverURL", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiate", "accountGuid", "serverKeysMessage", "", "applicationId", "advertisingId", "customMap", "serverUrl", "deviceToken", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListUpdate", "requestSelectionList", "deltaVersion", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAndHandlePayload", "data", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomerResponse", "response", "inAuthenticateMessage", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "logSelectionList", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregister", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1603#2,9:298\n1855#2:307\n1856#2:309\n1612#2:310\n1#3:308\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n*L\n78#1:298,9\n78#1:307\n78#1:309\n78#1:310\n78#1:308\n*E\n"})
public final class C0044 {
    public static int e = 58;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;

    @NotNull
    private final n1 a;

    @NotNull
    private final C0090 b;

    @NotNull
    private final p1 c;

    @NotNull
    private final wr0.h0 d;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$a */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3}, l = {217, 220, 223, 226}, m = "getFakeListRequestResponse", n = {"this", "requestList", "response", "this", "requestList", "response", "this", "requestList", "response", "response"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
    public static final class a extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public /* synthetic */ Object t;
        public int v;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            int iL = ((l() + k()) * l()) % n();
            m();
            return C0044.p(C0044.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$b */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0}, l = {237, 238}, m = "updateDeviceToken", n = {"this", "serverURL"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iL = ((l() + k()) * l()) % n();
            m();
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            return C0044.this.j(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$c */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1}, l = {62, 63, 67}, m = "unregister", n = {"this", "serverUrl", "$this$unregister_u24lambda_u240", "this"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class c extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public /* synthetic */ Object r;
        public int t;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            int i = this.t;
            int iL = l();
            int iK = (iL * (k() + iL)) % m();
            this.t = i | Integer.MIN_VALUE;
            C0044 c0044 = C0044.this;
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % m();
            return c0044.g(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$d */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {121, 122, 130, 131, 144, 145, 155, 160}, m = "requestListUpdate", n = {"this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localRootVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localMwVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localLogConfigVersion"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class d extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public Object t;
        public Object u;
        public /* synthetic */ Object v;
        public int x;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.v = obj;
            int i = this.x;
            int iK = ((k() + m()) * k()) % n();
            l();
            int iK2 = ((k() + m()) * k()) % n();
            l();
            this.x = i | Integer.MIN_VALUE;
            return C0044.this.f(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$e */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0}, l = {192}, m = "sendAndHandlePayload", n = {"this"}, s = {"L$0"})
    public static final class e extends ContinuationImpl {
        public Object o;
        public /* synthetic */ Object p;
        public int r;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            int i = this.r;
            int iK = k();
            if ((iK * (n() + iK)) % l() != 0) {
                int iK2 = ((k() + n()) * k()) % l();
                m();
            }
            this.r = i | Integer.MIN_VALUE;
            return C0044.n(C0044.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$f */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1, 1, 2}, l = {202, 203, 204}, m = "getFakeRegistrationResponse", n = {"this", "fakeResponse", "this", "fakeResponse", "fakeResponse"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    public static final class f extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public /* synthetic */ Object s;
        public int u;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return C0044.r(C0044.this, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$g */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class g extends Lambda implements Function0<String> {
        public static final g l;

        static {
            int iG = g();
            int iF = (iG * (f() + iG)) % i();
            l = new g();
            int iG2 = ((g() + f()) * g()) % i();
            h();
        }

        public g() {
            super(0);
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 26;
        }

        public static int h() {
            return 0;
        }

        public static int i() {
            return 2;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            int iG = g();
            int iF = (iG * (f() + iG)) % i();
            int iG2 = ((g() + f()) * g()) % i();
            h();
            return j();
        }

        @NotNull
        public final String j() {
            int iG = ((g() + f()) * g()) % i();
            h();
            int iG2 = ((g() + f()) * g()) % i();
            h();
            return "Unregistration with the server failed. Cleanup will proceed anyway.";
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3", f = "MMECommon.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"acc"}, s = {"L$1"})
    @SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon$requestListUpdate$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1789#2,3:298\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon$requestListUpdate$3\n*L\n184#1:298,3\n*E\n"})
    public static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, Object>>, Object> {
        public Object o;
        public Object p;
        public int q;
        private /* synthetic */ Object r;
        public final /* synthetic */ Ref.BooleanRef s;
        public final /* synthetic */ List<kotlinx.coroutines.w0<Map<String, Object>>> t;
        public final /* synthetic */ List<String> u;
        public final /* synthetic */ C0044 v;
        public final /* synthetic */ String w;
        public final /* synthetic */ String x;
        public final /* synthetic */ List<String> y;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h$a */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$1", f = "MMECommon.kt", i = {}, l = {165, 168, 170}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, ?>>, Object> {
            public int o;
            public final /* synthetic */ List<String> p;
            public final /* synthetic */ C0044 q;
            public final /* synthetic */ String r;
            public final /* synthetic */ String s;
            public final /* synthetic */ List<String> t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, C0044 c0044, String str, String str2, List<String> list2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = list;
                this.q = c0044;
                this.r = str;
                this.s = str2;
                this.t = list2;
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

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.p, this.q, this.r, this.s, this.t, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iK = ((k() + l()) * k()) % m();
                n();
                return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0082  */
            /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
            
                if (r7 == r0) goto L22;
             */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.o
                    int r2 = k()
                    int r3 = l()
                    int r3 = r3 + r2
                    int r2 = r2 * r3
                    int r3 = m()
                    int r2 = r2 % r3
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L34
                    if (r1 == r4) goto L30
                    if (r1 == r3) goto L2c
                    if (r1 != r2) goto L24
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L8f
                L24:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L2c:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L62
                L30:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L53
                L34:
                    kotlin.ResultKt.throwOnFailure(r7)
                    java.util.List<java.lang.String> r7 = r6.p
                    java.lang.String r1 = "MW_SIG"
                    r7.remove(r1)
                    rrdmyaixwdidvtq.αίαίίίί r7 = r6.q
                    rrdmyaixwdidvtq.ψψψψψψξ r7 = rrdmyaixwdidvtq.C0044.t(r7)
                    java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
                    java.lang.String r5 = r6.r
                    r6.o = r4
                    java.lang.Object r7 = r7.q(r1, r5, r6)
                    if (r7 != r0) goto L53
                    goto L8e
                L53:
                    byte[] r7 = (byte[]) r7
                    rrdmyaixwdidvtq.αίαίίίί r1 = r6.q
                    java.lang.String r4 = r6.s
                    r6.o = r3
                    java.lang.Object r7 = rrdmyaixwdidvtq.C0044.n(r1, r4, r7, r6)
                    if (r7 != r0) goto L62
                    goto L8e
                L62:
                    java.util.Map r7 = (java.util.Map) r7
                    int r1 = k()
                    int r3 = l()
                    int r1 = r1 + r3
                    int r3 = k()
                    int r1 = r1 * r3
                    int r3 = m()
                    int r1 = r1 % r3
                    n()
                    java.util.List<java.lang.String> r1 = r6.p
                    boolean r1 = r1.isEmpty()
                    if (r1 == 0) goto L91
                    rrdmyaixwdidvtq.αίαίίίί r1 = r6.q
                    java.util.List<java.lang.String> r3 = r6.t
                    r6.o = r2
                    java.lang.Object r7 = rrdmyaixwdidvtq.C0044.p(r1, r3, r7, r6)
                    if (r7 != r0) goto L8f
                L8e:
                    return r0
                L8f:
                    java.util.Map r7 = (java.util.Map) r7
                L91:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Map<String, ?>> continuation) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h$b */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$2", f = "MMECommon.kt", i = {}, l = {178, 179, 180}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, ?>>, Object> {
            public int o;
            public final /* synthetic */ C0044 p;
            public final /* synthetic */ List<String> q;
            public final /* synthetic */ String r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C0044 c0044, List<String> list, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.p = c0044;
                this.q = list;
                this.r = str;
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

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.p, this.q, this.r, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                int iK2 = k();
                int iL2 = (iK2 * (l() + iK2)) % m();
                return o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
            
                if (r7 == r0) goto L18;
             */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.o
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L21
                    if (r1 == r3) goto L1d
                    if (r1 != r2) goto L15
                    kotlin.ResultKt.throwOnFailure(r7)
                    return r7
                L15:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1d:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L49
                L21:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L3a
                L25:
                    kotlin.ResultKt.throwOnFailure(r7)
                    rrdmyaixwdidvtq.αίαίίίί r7 = r6.p
                    rrdmyaixwdidvtq.ψψψψψψξ r7 = rrdmyaixwdidvtq.C0044.t(r7)
                    java.util.List<java.lang.String> r1 = r6.q
                    r6.o = r4
                    r4 = 0
                    java.lang.Object r7 = r7.y(r1, r4, r6)
                    if (r7 != r0) goto L3a
                    goto L48
                L3a:
                    byte[] r7 = (byte[]) r7
                    rrdmyaixwdidvtq.αίαίίίί r1 = r6.p
                    java.lang.String r4 = r6.r
                    r6.o = r3
                    java.lang.Object r7 = rrdmyaixwdidvtq.C0044.n(r1, r4, r7, r6)
                    if (r7 != r0) goto L49
                L48:
                    return r0
                L49:
                    java.util.Map r7 = (java.util.Map) r7
                    rrdmyaixwdidvtq.αίαίίίί r1 = r6.p
                    java.util.List<java.lang.String> r3 = r6.q
                    int r4 = k()
                    int r5 = l()
                    int r4 = r4 + r5
                    int r5 = k()
                    int r4 = r4 * r5
                    int r5 = m()
                    int r4 = r4 % r5
                    n()
                    r6.o = r2
                    java.lang.Object r6 = rrdmyaixwdidvtq.C0044.p(r1, r3, r7, r6)
                    if (r6 != r0) goto L7d
                    int r6 = k()
                    int r7 = l()
                    int r7 = r7 + r6
                    int r6 = r6 * r7
                    int r7 = m()
                    int r6 = r6 % r7
                    return r0
                L7d:
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.h.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Nullable
            public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Map<String, ?>> continuation) {
                b bVarCreate = create(p0Var, continuation);
                Unit unit = Unit.INSTANCE;
                int iK = k();
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
                int iL2 = (iK * (l() + iK)) % m();
                return bVarCreate.invokeSuspend(unit);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.BooleanRef booleanRef, List<kotlinx.coroutines.w0<Map<String, Object>>> list, List<String> list2, C0044 c0044, String str, String str2, List<String> list3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.s = booleanRef;
            this.t = list;
            this.u = list2;
            this.v = c0044;
            this.w = str;
            this.x = str2;
            this.y = list3;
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

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.s, this.t, this.u, this.v, this.w, this.x, this.y, continuation);
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = (iK * (n() + iK)) % l();
            hVar.r = obj;
            return hVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = ((k() + n()) * k()) % l();
            m();
            Object objO = o((kotlinx.coroutines.p0) obj, (Continuation) obj2);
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
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object o(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Map<String, Object>> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            h hVarCreate = create(p0Var, continuation);
            Unit unit = Unit.INSTANCE;
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return hVarCreate.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$i */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1}, l = {284, 286}, m = "sendCustomerResponse", n = {"this", "serverURL", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class i extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return C0044.this.i(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$j */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1}, l = {247, 248}, m = "getPendingMessagesFromServer", n = {"this", "serverURL", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class j extends ContinuationImpl {
        public Object o;
        public Object p;
        public /* synthetic */ Object q;
        public int s;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            C0044 c0044 = C0044.this;
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return c0044.h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$k */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1}, l = {97, 106}, m = "sendLogs", n = {"this", "serverURL", "updatedTransactionId", "this", "updatedTransactionId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class k extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public /* synthetic */ Object r;
        public int t;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            int iM = ((m() + n()) * m()) % l();
            k();
            C0044 c0044 = C0044.this;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return c0044.m(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$l */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 2, 2, 3}, l = {40, 49, 52, 55}, m = "initiate", n = {"this", "customMap", "serverUrl", "deviceToken", "this", "serverUrl", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0"})
    public static final class l extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public /* synthetic */ Object s;
        public int u;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            this.u |= Integer.MIN_VALUE;
            C0044 c0044 = C0044.this;
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return c0044.k(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒυϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/MMECommon$sendCustomerResponse$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0045 extends TypeToken<Map<String, ?>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒϒϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/MMECommon$getPendingMessagesFromServer$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/inmobile/InAuthenticateMessage;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0046 extends TypeToken<List<? extends InAuthenticateMessage>> {
    }

    public C0044(@NotNull n1 n1Var, @NotNull C0090 c0090, @NotNull p1 p1Var, @NotNull wr0.h0 h0Var) {
        Intrinsics.checkNotNullParameter(n1Var, "network");
        Intrinsics.checkNotNullParameter(c0090, "apiCore");
        Intrinsics.checkNotNullParameter(p1Var, "serializer");
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        this.a = n1Var;
        this.b = c0090;
        this.c = p1Var;
        this.d = h0Var;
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

    public static /* synthetic */ Object e(C0044 c0044, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            mLEventType = null;
        }
        return c0044.m(list, map, str, str2, map2, mLEventType, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object l(String str, byte[] bArr, Continuation<? super Map<String, ?>> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.r = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objD = eVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = eVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            n1 n1Var = this.a;
            int i4 = e;
            if ((i4 * (g + i4)) % h != 0) {
                e = b();
                f = 41;
            }
            eVar.o = this;
            eVar.r = 1;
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
            this = (C0044) eVar.o;
            ResultKt.throwOnFailure(objD);
        }
        return this.b.h((byte[]) objD);
    }

    public static final /* synthetic */ Object n(C0044 c0044, String str, byte[] bArr, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = b();
            f = 22;
            if (((b() + g) * b()) % h != f) {
                e = 90;
                f = 28;
            }
        }
        return c0044.l(str, bArr, continuation);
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
    private final Object o(List<String> list, Map<String, ?> map, Continuation<? super Map<String, ?>> continuation) {
        a aVar;
        Map linkedHashMap;
        C0044 c0044;
        List<String> list2;
        Map map2;
        String str;
        List<String> list3;
        int i2;
        List<String> list4;
        C0044 c0045;
        Map map3;
        String str2;
        Map map4;
        int i3;
        C0044 c0046;
        Map map5;
        String str3;
        String str4;
        Map map6;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i4 = aVar.v;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aVar.v = i4 - Integer.MIN_VALUE;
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
        Object objJ = aVar.t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = aVar.v;
        if (i6 != 0) {
            if (i6 == 1) {
                str = (String) aVar.s;
                map2 = (Map) aVar.r;
                linkedHashMap = (Map) aVar.q;
                list2 = (List) aVar.p;
                c0044 = (C0044) aVar.o;
                ResultKt.throwOnFailure(objJ);
            } else {
                if (i6 == 2) {
                    str2 = (String) aVar.s;
                    map3 = (Map) aVar.r;
                    linkedHashMap = (Map) aVar.q;
                    list4 = (List) aVar.p;
                    c0045 = (C0044) aVar.o;
                    ResultKt.throwOnFailure(objJ);
                    Intrinsics.checkNotNull(objJ);
                    map3.put(str2, objJ);
                    this = c0045;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0090 c0090 = this.b;
                        aVar.o = this;
                        aVar.p = list4;
                        aVar.q = map4;
                        i3 = e;
                        if ((i3 * (g + i3)) % h != 0) {
                            e = 97;
                            f = b();
                        }
                        aVar.r = map4;
                        aVar.s = "log_config";
                        aVar.v = 3;
                        objJ = c0090.j("LOG_CONFIG", aVar);
                        if (objJ != coroutine_suspended) {
                            c0046 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str3, objJ);
                            map4 = map5;
                            this = c0046;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0090 c0091 = this.b;
                            aVar.o = map4;
                            aVar.p = map4;
                            aVar.q = "model";
                            aVar.r = null;
                            aVar.s = null;
                            aVar.v = 4;
                            objJ = c0091.j("model", aVar);
                            if (objJ != coroutine_suspended) {
                                str4 = "model";
                                map6 = map4;
                            }
                        }
                    } else {
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0090 c0092 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c0092.j("model", aVar);
                        if (objJ != coroutine_suspended) {
                            str4 = "model";
                            map6 = map4;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i6 == 3) {
                    str3 = (String) aVar.s;
                    map4 = (Map) aVar.r;
                    map5 = (Map) aVar.q;
                    list4 = (List) aVar.p;
                    c0046 = (C0044) aVar.o;
                    ResultKt.throwOnFailure(objJ);
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str3, objJ);
                    map4 = map5;
                    this = c0046;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0090 c0093 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c0093.j("model", aVar);
                    if (objJ != coroutine_suspended) {
                        str4 = "model";
                        map6 = map4;
                    }
                    return coroutine_suspended;
                }
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) aVar.q;
                map4 = (Map) aVar.p;
                map6 = (Map) aVar.o;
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
            C0090 c0094 = this.b;
            aVar.o = this;
            aVar.p = list;
            aVar.q = linkedHashMap;
            aVar.r = linkedHashMap;
            aVar.s = "root";
            aVar.v = 1;
            objJ = c0094.j("ROOT_SIG", aVar);
            if (objJ != coroutine_suspended) {
                c0044 = this;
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
                C0090 c0095 = this.b;
                aVar.o = this;
                aVar.p = list;
                aVar.q = linkedHashMap;
                aVar.r = linkedHashMap;
                aVar.s = "malware";
                aVar.v = 2;
                objJ = c0095.j("MW_SIG", aVar);
                if (objJ != coroutine_suspended) {
                    c0045 = this;
                    list4 = list;
                    map3 = linkedHashMap;
                    str2 = "malware";
                    Intrinsics.checkNotNull(objJ);
                    map3.put(str2, objJ);
                    this = c0045;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0090 c0096 = this.b;
                        aVar.o = this;
                        aVar.p = list4;
                        aVar.q = map4;
                        i3 = e;
                        if ((i3 * (g + i3)) % h != 0) {
                            e = 97;
                            f = b();
                        }
                        aVar.r = map4;
                        aVar.s = "log_config";
                        aVar.v = 3;
                        objJ = c0096.j("LOG_CONFIG", aVar);
                        if (objJ != coroutine_suspended) {
                            c0046 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str3, objJ);
                            map4 = map5;
                            this = c0046;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0090 c0097 = this.b;
                            aVar.o = map4;
                            aVar.p = map4;
                            aVar.q = "model";
                            aVar.r = null;
                            aVar.s = null;
                            aVar.v = 4;
                            objJ = c0097.j("model", aVar);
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
                        C0090 c0098 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c0098.j("model", aVar);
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
                    C0090 c0099 = this.b;
                    aVar.o = this;
                    aVar.p = list4;
                    aVar.q = map4;
                    i3 = e;
                    if ((i3 * (g + i3)) % h != 0) {
                        e = 97;
                        f = b();
                    }
                    aVar.r = map4;
                    aVar.s = "log_config";
                    aVar.v = 3;
                    objJ = c0099.j("LOG_CONFIG", aVar);
                    if (objJ != coroutine_suspended) {
                        c0046 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str3, objJ);
                        map4 = map5;
                        this = c0046;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0090 c00910 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c00910.j("model", aVar);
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
                    C0090 c00911 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c00911.j("model", aVar);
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
        this = c0044;
        list3 = list;
        i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = 78;
            f = 34;
        }
        if (c1.a(list3, "MW_SIG", "malware")) {
            C0090 c00912 = this.b;
            aVar.o = this;
            aVar.p = list;
            aVar.q = linkedHashMap;
            aVar.r = linkedHashMap;
            aVar.s = "malware";
            aVar.v = 2;
            objJ = c00912.j("MW_SIG", aVar);
            if (objJ != coroutine_suspended) {
                c0045 = this;
                list4 = list;
                map3 = linkedHashMap;
                str2 = "malware";
                Intrinsics.checkNotNull(objJ);
                map3.put(str2, objJ);
                this = c0045;
                map4 = linkedHashMap;
                if (list4.contains("LOG_CONFIG")) {
                    C0090 c00913 = this.b;
                    aVar.o = this;
                    aVar.p = list4;
                    aVar.q = map4;
                    i3 = e;
                    if ((i3 * (g + i3)) % h != 0) {
                        e = 97;
                        f = b();
                    }
                    aVar.r = map4;
                    aVar.s = "log_config";
                    aVar.v = 3;
                    objJ = c00913.j("LOG_CONFIG", aVar);
                    if (objJ != coroutine_suspended) {
                        c0046 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str3, objJ);
                        map4 = map5;
                        this = c0046;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0090 c00914 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c00914.j("model", aVar);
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
                    C0090 c00915 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c00915.j("model", aVar);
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
                C0090 c00916 = this.b;
                aVar.o = this;
                aVar.p = list4;
                aVar.q = map4;
                i3 = e;
                if ((i3 * (g + i3)) % h != 0) {
                    e = 97;
                    f = b();
                }
                aVar.r = map4;
                aVar.s = "log_config";
                aVar.v = 3;
                objJ = c00916.j("LOG_CONFIG", aVar);
                if (objJ != coroutine_suspended) {
                    c0046 = this;
                    map5 = map4;
                    str3 = "log_config";
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str3, objJ);
                    map4 = map5;
                    this = c0046;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0090 c00917 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c00917.j("model", aVar);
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
                C0090 c00918 = this.b;
                aVar.o = map4;
                aVar.p = map4;
                aVar.q = "model";
                aVar.r = null;
                aVar.s = null;
                aVar.v = 4;
                objJ = c00918.j("model", aVar);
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

    public static final /* synthetic */ Object p(C0044 c0044, List list, Map map, Continuation continuation) {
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
        return c0044.o(list, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object q(Continuation<? super Map<String, ?>> continuation) {
        f fVar;
        Map linkedHashMap;
        C0044 c0044;
        String str;
        Map map;
        String str2;
        Map map2;
        Map map3;
        C0044 c0045;
        Object objJ;
        String str3;
        Map map4;
        Map map5;
        int i2;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i3 = fVar.u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fVar.u = i3 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objJ2 = fVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = fVar.u;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objJ2);
            linkedHashMap = new LinkedHashMap();
            C0090 c0090 = this.b;
            fVar.o = this;
            fVar.p = linkedHashMap;
            fVar.q = linkedHashMap;
            fVar.r = "root";
            fVar.u = 1;
            objJ2 = c0090.j("ROOT_SIG", fVar);
            int i5 = e;
            if (((g + i5) * i5) % h != f) {
                e = b();
                f = 40;
            }
            if (objJ2 != coroutine_suspended) {
                c0044 = this;
                str = "root";
                map = linkedHashMap;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            str = (String) fVar.r;
            linkedHashMap = (Map) fVar.q;
            map = (Map) fVar.p;
            c0044 = (C0044) fVar.o;
            ResultKt.throwOnFailure(objJ2);
        } else if (i4 == 2) {
            str2 = (String) fVar.r;
            map2 = (Map) fVar.q;
            map3 = (Map) fVar.p;
            c0045 = (C0044) fVar.o;
            ResultKt.throwOnFailure(objJ2);
            Intrinsics.checkNotNull(objJ2);
            map2.put(str2, objJ2);
            C0090 c0091 = c0045.b;
            fVar.o = map3;
            fVar.p = map3;
            fVar.q = "log_config";
            fVar.r = null;
            fVar.u = 3;
            objJ = c0091.j("LOG_CONFIG", fVar);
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
            str3 = (String) fVar.q;
            map5 = (Map) fVar.p;
            map4 = (Map) fVar.o;
            ResultKt.throwOnFailure(objJ2);
        }
        Intrinsics.checkNotNull(objJ2);
        map5.put(str3, objJ2);
        return map4;
        Intrinsics.checkNotNull(objJ2);
        linkedHashMap.put(str, objJ2);
        C0090 c0092 = c0044.b;
        fVar.o = c0044;
        fVar.p = map;
        fVar.q = map;
        fVar.r = "malware";
        fVar.u = 2;
        Object objJ3 = c0092.j("MW_SIG", fVar);
        if (objJ3 != coroutine_suspended) {
            objJ2 = objJ3;
            str2 = "malware";
            map2 = map;
            map3 = map2;
            c0045 = c0044;
            Intrinsics.checkNotNull(objJ2);
            map2.put(str2, objJ2);
            C0090 c0093 = c0045.b;
            fVar.o = map3;
            fVar.p = map3;
            fVar.q = "log_config";
            fVar.r = null;
            fVar.u = 3;
            objJ = c0093.j("LOG_CONFIG", fVar);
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

    public static final /* synthetic */ Object r(C0044 c0044, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != a()) {
            e = 74;
            f = b();
        }
        return c0044.q(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object s(C0044 c0044, List list, Map map, Continuation continuation, int i2, Object obj) {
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
        return c0044.o(list, map, continuation);
    }

    public static final /* synthetic */ C0090 t(C0044 c0044) {
        C0090 c0090 = c0044.b;
        int iB = b();
        if ((iB * (g + iB)) % h != 0) {
            e = 56;
            f = b();
        }
        return c0090;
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
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r23, @org.jetbrains.annotations.Nullable java.lang.String r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ?>> r26) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.f(java.util.List, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        if (r7.a(r0) == r1) goto L46;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:
    
        if (r8 == r1) goto L26;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(@org.jetbrains.annotations.Nullable java.lang.String r6, @org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.inmobile.InAuthenticateMessage>> r8) throws com.inmobile.InvalidParameterException, com.inmobile.InvalidResponseException {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.h(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        if (r14 == r0) goto L39;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull com.inmobile.InAuthenticateMessage r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.Nullable java.lang.String r12, @org.jetbrains.annotations.Nullable java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ?>> r14) throws com.inmobile.InvalidParameterException, com.inmobile.InvalidResponseException {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.i(java.lang.String, com.inmobile.InAuthenticateMessage, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r5.d(r7, r8, r0) == r1) goto L29;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(@org.jetbrains.annotations.Nullable java.lang.String r6, @org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws com.inmobile.InvalidParameterException {
        /*
            r5 = this;
            boolean r0 = r8 instanceof rrdmyaixwdidvtq.C0044.b
            if (r0 == 0) goto L13
            r0 = r8
            rrdmyaixwdidvtq.αίαίίίί$b r0 = (rrdmyaixwdidvtq.C0044.b) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            rrdmyaixwdidvtq.αίαίίίί$b r0 = new rrdmyaixwdidvtq.αίαίίίί$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L97
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.p
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.o
            rrdmyaixwdidvtq.αίαίίίί r5 = (rrdmyaixwdidvtq.C0044) r5
            int r6 = rrdmyaixwdidvtq.C0044.e
            int r2 = c()
            int r6 = r6 + r2
            int r2 = rrdmyaixwdidvtq.C0044.e
            int r6 = r6 * r2
            int r2 = rrdmyaixwdidvtq.C0044.h
            int r6 = r6 % r2
            int r2 = rrdmyaixwdidvtq.C0044.f
            if (r6 == r2) goto L56
            r6 = 89
            rrdmyaixwdidvtq.C0044.e = r6
            r6 = 42
            rrdmyaixwdidvtq.C0044.f = r6
        L56:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L5a:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 == 0) goto L9a
            rrdmyaixwdidvtq.ψψψψψψξ r8 = r5.b
            r0.o = r5
            r0.p = r7
            r0.s = r4
            java.lang.Object r8 = r8.g(r6, r0)
            if (r8 != r1) goto L6e
            goto L96
        L6e:
            byte[] r8 = (byte[]) r8
            int r6 = rrdmyaixwdidvtq.C0044.e
            int r2 = rrdmyaixwdidvtq.C0044.g
            int r2 = r2 + r6
            int r6 = r6 * r2
            int r2 = rrdmyaixwdidvtq.C0044.h
            int r6 = r6 % r2
            if (r6 == 0) goto L87
            int r6 = b()
            rrdmyaixwdidvtq.C0044.e = r6
            int r6 = b()
            rrdmyaixwdidvtq.C0044.f = r6
        L87:
            wr0.n1 r5 = r5.a
            r6 = 0
            r0.o = r6
            r0.p = r6
            r0.s = r3
            java.lang.Object r5 = r5.d(r7, r8, r0)
            if (r5 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L9a:
            com.inmobile.InvalidParameterException r5 = new com.inmobile.InvalidParameterException
            java.lang.String r6 = "MISSING PARAMETER: SERVER URL"
            java.lang.String r7 = "ServerURL parameter is null or empty"
            r5.<init>(r6, r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.j(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        if (r0 == r1) goto L42;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(@org.jetbrains.annotations.Nullable java.lang.String r15, @org.jetbrains.annotations.Nullable byte[] r16, @org.jetbrains.annotations.Nullable java.lang.String r17, @org.jetbrains.annotations.Nullable java.lang.String r18, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r19, @org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.Nullable java.lang.String r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ?>> r22) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0044.k(java.lang.String, byte[], java.lang.String, java.lang.String, java.util.Map, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    public final Object m(@NotNull List<String> list, @Nullable Map<String, String> map, @Nullable String str, @NotNull String str2, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
        k kVar;
        String string;
        String str3;
        C0044 c0044;
        String str4;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.t = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        k kVar2 = kVar;
        Object objD = kVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar2.t;
        if (i3 != 0) {
            if (i3 == 1) {
                String str5 = (String) kVar2.q;
                str3 = (String) kVar2.p;
                C0044 c0045 = (C0044) kVar2.o;
                ResultKt.throwOnFailure(objD);
                string = str5;
                this = c0045;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) kVar2.p;
                c0044 = (C0044) kVar2.o;
                ResultKt.throwOnFailure(objD);
            }
            c0044.b.h((byte[]) objD);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        ResultKt.throwOnFailure(objD);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            rrdmyaixwdidvtq.h hVarA = rrdmyaixwdidvtq.h.f11043E043E.a((String) it.next());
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
        C0090 c0090 = this.b;
        kVar2.o = this;
        kVar2.p = str2;
        kVar2.q = string;
        kVar2.t = 1;
        Object objD2 = c0090.D(arrayList, zContains, map, string, map2, mLEventType, kVar2);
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
        kVar2.o = this;
        kVar2.p = string;
        kVar2.q = null;
        kVar2.t = 2;
        objD = n1Var.d(str3, (byte[]) objD, kVar2);
        if (objD != coroutine_suspended) {
            c0044 = this;
            str4 = string;
            c0044.b.h((byte[]) objD);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        return coroutine_suspended;
    }
}
