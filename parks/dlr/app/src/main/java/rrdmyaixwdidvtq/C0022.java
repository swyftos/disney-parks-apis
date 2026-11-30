package rrdmyaixwdidvtq;

import com.disney.wdpro.ma.orion.ui.experiences.parkselector.OrionParkSelectorModalActivity;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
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
import jq0.c1;
import jq0.n1;
import jq0.p1;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJC\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018Jm\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J=\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\u0010%\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J-\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)JK\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010/Ju\u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\r2\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u00010\f2\n\b\u0002\u00106\u001a\u0004\u0018\u000107H\u0086@ø\u0001\u0000¢\u0006\u0002\u00108J\u0019\u00109\u001a\u00020:2\u0006\u0010 \u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010;J%\u0010<\u001a\u00020:2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, d2 = {"Lcom/inmobile/sse/MMECommon;", "", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "apiCore", "Lcom/inmobile/sse/core/api/ApiCore;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "(Lcom/inmobile/sse/networking/NetworkRequestService;Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/serialization/JsonSerializationService;Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;)V", "getFakeListRequestResponse", "", "", "requestList", "", "serverResponse", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFakeRegistrationResponse", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingMessagesFromServer", "Lcom/inmobile/InAuthenticateMessage;", "uID", "serverURL", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiate", "accountGuid", "serverKeysMessage", "", "applicationId", "advertisingId", "customMap", "serverUrl", "deviceToken", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestListUpdate", "requestSelectionList", "deltaVersion", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAndHandlePayload", "data", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCustomerResponse", "response", "inAuthenticateMessage", "eventId", "priority", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "logSelectionList", "transactionId", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregister", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMECommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1603#2,9:298\n1855#2:307\n1856#2:309\n1612#2:310\n1#3:308\n*S KotlinDebug\n*F\n+ 1 MMECommon.kt\ncom/inmobile/sse/MMECommon\n*L\n78#1:298,9\n78#1:307\n78#1:309\n78#1:310\n78#1:308\n*E\n"})
public final class C0022 {
    public static int e = 58;
    public static int f = 0;
    public static int g = 1;
    public static int h = 2;

    @NotNull
    private final n1 a;

    @NotNull
    private final C0068 b;

    @NotNull
    private final p1 c;

    @NotNull
    private final jq0.h0 d;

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
            return C0022.p(C0022.this, null, null, this);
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
            return C0022.this.j(null, null, this);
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
            C0022 c0022 = C0022.this;
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % m();
            return c0022.g(null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$d */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS}, l = {121, 122, 130, 131, 144, 145, 155, 160}, m = "requestListUpdate", n = {"this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localRootVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localMwVersion", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "this", "requestSelectionList", "deltaVersion", "serverURL", "selectionList", "malwareDelta", "localLogConfigVersion"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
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
            return C0022.this.f(null, null, null, this);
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
            return C0022.n(C0022.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$f */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 1, 1, 2}, l = {OppErrorCodes.CART_VAL_ERR_FULFILLMENT_TIME, OppErrorCodes.CART_VAL_ERR_ALCOHOL_LIMIT, OppErrorCodes.CART_VAL_ERR_INVALID_SELECTION}, m = "getFakeRegistrationResponse", n = {"this", "fakeResponse", "this", "fakeResponse", "fakeResponse"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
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
            return C0022.r(C0022.this, this);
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
        public final /* synthetic */ C0022 v;
        public final /* synthetic */ String w;
        public final /* synthetic */ String x;
        public final /* synthetic */ List<String> y;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$h$a */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.inmobile.sse.MMECommon$requestListUpdate$3$1", f = "MMECommon.kt", i = {}, l = {165, 168, 170}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Map<String, ?>>, Object> {
            public int o;
            public final /* synthetic */ List<String> p;
            public final /* synthetic */ C0022 q;
            public final /* synthetic */ String r;
            public final /* synthetic */ String s;
            public final /* synthetic */ List<String> t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, C0022 c0022, String str, String str2, List<String> list2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = list;
                this.q = c0022;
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
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) {
                Map map;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.p.remove("MW_SIG");
                    C0068 c0068T = C0022.t(this.q);
                    List<String> listListOf = CollectionsKt.listOf("MW_SIG");
                    String str = this.r;
                    this.o = 1;
                    obj = c0068T.q(listListOf, str, this);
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
                    if (this.p.isEmpty()) {
                        return map;
                    }
                    C0022 c0022 = this.q;
                    List<String> list = this.t;
                    this.o = 3;
                    obj = C0022.p(c0022, list, map, this);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Map) obj;
                C0022 c0023 = this.q;
                String str2 = this.s;
                this.o = 2;
                obj = C0022.n(c0023, str2, (byte[]) obj, this);
                if (obj != coroutine_suspended) {
                    map = (Map) obj;
                    int iK3 = ((k() + l()) * k()) % m();
                    n();
                    if (this.p.isEmpty()) {
                        return map;
                    }
                    C0022 c0024 = this.q;
                    List<String> list2 = this.t;
                    this.o = 3;
                    obj = C0022.p(c0024, list2, map, this);
                }
                return coroutine_suspended;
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
            public final /* synthetic */ C0022 p;
            public final /* synthetic */ List<String> q;
            public final /* synthetic */ String r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C0022 c0022, List<String> list, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.p = c0022;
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
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0068 c0068T = C0022.t(this.p);
                    List<String> list = this.q;
                    this.o = 1;
                    obj = c0068T.y(list, null, this);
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
                C0022 c0022 = this.p;
                List<String> list2 = this.q;
                int iK = ((k() + l()) * k()) % m();
                n();
                this.o = 3;
                Object objP = C0022.p(c0022, list2, (Map) obj, this);
                if (objP != coroutine_suspended) {
                    return objP;
                }
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
                return coroutine_suspended;
                C0022 c0023 = this.p;
                String str = this.r;
                this.o = 2;
                obj = C0022.n(c0023, str, (byte[]) obj, this);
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
        public h(Ref.BooleanRef booleanRef, List<kotlinx.coroutines.w0<Map<String, Object>>> list, List<String> list2, C0022 c0022, String str, String str2, List<String> list3, Continuation<? super h> continuation) {
            super(2, continuation);
            this.s = booleanRef;
            this.t = list;
            this.u = list2;
            this.v = c0022;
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
            throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.C0022.h.invokeSuspend(java.lang.Object):java.lang.Object");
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
            return C0022.this.i(null, null, null, null, null, this);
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
            C0022 c0022 = C0022.this;
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return c0022.h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$k */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 1, 1}, l = {97, OppErrorCodes.INVALID_ORDER_PARAMETERS}, m = "sendLogs", n = {"this", "serverURL", "updatedTransactionId", "this", "updatedTransactionId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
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
            C0022 c0022 = C0022.this;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return c0022.m(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$l */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMECommon", f = "MMECommon.kt", i = {0, 0, 0, 0, 2, 2, 3}, l = {40, 49, 52, OrionParkSelectorModalActivity.PARK_SELECTED_RESPONSE_CODE}, m = "initiate", n = {"this", "customMap", "serverUrl", "deviceToken", "this", "serverUrl", "this"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0"})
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
            C0022 c0022 = C0022.this;
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return c0022.k(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒυϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/inmobile/sse/MMECommon$sendCustomerResponse$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0023 extends TypeToken<Map<String, ?>> {
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.αίαίίίί$ϒυυϒϒϒϒ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/MMECommon$getPendingMessagesFromServer$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/inmobile/InAuthenticateMessage;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0024 extends TypeToken<List<? extends InAuthenticateMessage>> {
    }

    public C0022(@NotNull n1 n1Var, @NotNull C0068 c0068, @NotNull p1 p1Var, @NotNull jq0.h0 h0Var) {
        Intrinsics.checkNotNullParameter(n1Var, "network");
        Intrinsics.checkNotNullParameter(c0068, "apiCore");
        Intrinsics.checkNotNullParameter(p1Var, "serializer");
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        this.a = n1Var;
        this.b = c0068;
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

    public static /* synthetic */ Object e(C0022 c0022, List list, Map map, String str, String str2, Map map2, MMEConstants.MLEventType mLEventType, Continuation continuation, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            mLEventType = null;
        }
        return c0022.m(list, map, str, str2, map2, mLEventType, continuation);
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
            this = (C0022) eVar.o;
            ResultKt.throwOnFailure(objD);
        }
        return this.b.h((byte[]) objD);
    }

    public static final /* synthetic */ Object n(C0022 c0022, String str, byte[] bArr, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = b();
            f = 22;
            if (((b() + g) * b()) % h != f) {
                e = 90;
                f = 28;
            }
        }
        return c0022.l(str, bArr, continuation);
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
        C0022 c0022;
        List<String> list2;
        Map map2;
        String str;
        List<String> list3;
        int i2;
        List<String> list4;
        C0022 c0023;
        Map map3;
        String str2;
        Map map4;
        int i3;
        C0022 c0024;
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
                c0022 = (C0022) aVar.o;
                ResultKt.throwOnFailure(objJ);
            } else {
                if (i6 == 2) {
                    str2 = (String) aVar.s;
                    map3 = (Map) aVar.r;
                    linkedHashMap = (Map) aVar.q;
                    list4 = (List) aVar.p;
                    c0023 = (C0022) aVar.o;
                    ResultKt.throwOnFailure(objJ);
                    Intrinsics.checkNotNull(objJ);
                    map3.put(str2, objJ);
                    this = c0023;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0068 c0068 = this.b;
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
                        objJ = c0068.j("LOG_CONFIG", aVar);
                        if (objJ != coroutine_suspended) {
                            c0024 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str3, objJ);
                            map4 = map5;
                            this = c0024;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0068 c0069 = this.b;
                            aVar.o = map4;
                            aVar.p = map4;
                            aVar.q = "model";
                            aVar.r = null;
                            aVar.s = null;
                            aVar.v = 4;
                            objJ = c0069.j("model", aVar);
                            if (objJ != coroutine_suspended) {
                                str4 = "model";
                                map6 = map4;
                            }
                        }
                    } else {
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0068 c00610 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c00610.j("model", aVar);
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
                    c0024 = (C0022) aVar.o;
                    ResultKt.throwOnFailure(objJ);
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str3, objJ);
                    map4 = map5;
                    this = c0024;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0068 c00611 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c00611.j("model", aVar);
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
            C0068 c00612 = this.b;
            aVar.o = this;
            aVar.p = list;
            aVar.q = linkedHashMap;
            aVar.r = linkedHashMap;
            aVar.s = "root";
            aVar.v = 1;
            objJ = c00612.j("ROOT_SIG", aVar);
            if (objJ != coroutine_suspended) {
                c0022 = this;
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
                C0068 c00613 = this.b;
                aVar.o = this;
                aVar.p = list;
                aVar.q = linkedHashMap;
                aVar.r = linkedHashMap;
                aVar.s = "malware";
                aVar.v = 2;
                objJ = c00613.j("MW_SIG", aVar);
                if (objJ != coroutine_suspended) {
                    c0023 = this;
                    list4 = list;
                    map3 = linkedHashMap;
                    str2 = "malware";
                    Intrinsics.checkNotNull(objJ);
                    map3.put(str2, objJ);
                    this = c0023;
                    map4 = linkedHashMap;
                    if (list4.contains("LOG_CONFIG")) {
                        C0068 c00614 = this.b;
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
                        objJ = c00614.j("LOG_CONFIG", aVar);
                        if (objJ != coroutine_suspended) {
                            c0024 = this;
                            map5 = map4;
                            str3 = "log_config";
                            Intrinsics.checkNotNull(objJ);
                            map4.put(str3, objJ);
                            map4 = map5;
                            this = c0024;
                            if (!list4.contains("model")) {
                                return map4;
                            }
                            C0068 c00615 = this.b;
                            aVar.o = map4;
                            aVar.p = map4;
                            aVar.q = "model";
                            aVar.r = null;
                            aVar.s = null;
                            aVar.v = 4;
                            objJ = c00615.j("model", aVar);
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
                        C0068 c00616 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c00616.j("model", aVar);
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
                    C0068 c00617 = this.b;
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
                    objJ = c00617.j("LOG_CONFIG", aVar);
                    if (objJ != coroutine_suspended) {
                        c0024 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str3, objJ);
                        map4 = map5;
                        this = c0024;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0068 c00618 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c00618.j("model", aVar);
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
                    C0068 c00619 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c00619.j("model", aVar);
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
        this = c0022;
        list3 = list;
        i2 = e;
        if (((g + i2) * i2) % h != f) {
            e = 78;
            f = 34;
        }
        if (c1.a(list3, "MW_SIG", "malware")) {
            C0068 c006110 = this.b;
            aVar.o = this;
            aVar.p = list;
            aVar.q = linkedHashMap;
            aVar.r = linkedHashMap;
            aVar.s = "malware";
            aVar.v = 2;
            objJ = c006110.j("MW_SIG", aVar);
            if (objJ != coroutine_suspended) {
                c0023 = this;
                list4 = list;
                map3 = linkedHashMap;
                str2 = "malware";
                Intrinsics.checkNotNull(objJ);
                map3.put(str2, objJ);
                this = c0023;
                map4 = linkedHashMap;
                if (list4.contains("LOG_CONFIG")) {
                    C0068 c006111 = this.b;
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
                    objJ = c006111.j("LOG_CONFIG", aVar);
                    if (objJ != coroutine_suspended) {
                        c0024 = this;
                        map5 = map4;
                        str3 = "log_config";
                        Intrinsics.checkNotNull(objJ);
                        map4.put(str3, objJ);
                        map4 = map5;
                        this = c0024;
                        if (!list4.contains("model")) {
                            return map4;
                        }
                        C0068 c006112 = this.b;
                        aVar.o = map4;
                        aVar.p = map4;
                        aVar.q = "model";
                        aVar.r = null;
                        aVar.s = null;
                        aVar.v = 4;
                        objJ = c006112.j("model", aVar);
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
                    C0068 c006113 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c006113.j("model", aVar);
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
                C0068 c006114 = this.b;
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
                objJ = c006114.j("LOG_CONFIG", aVar);
                if (objJ != coroutine_suspended) {
                    c0024 = this;
                    map5 = map4;
                    str3 = "log_config";
                    Intrinsics.checkNotNull(objJ);
                    map4.put(str3, objJ);
                    map4 = map5;
                    this = c0024;
                    if (!list4.contains("model")) {
                        return map4;
                    }
                    C0068 c006115 = this.b;
                    aVar.o = map4;
                    aVar.p = map4;
                    aVar.q = "model";
                    aVar.r = null;
                    aVar.s = null;
                    aVar.v = 4;
                    objJ = c006115.j("model", aVar);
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
                C0068 c006116 = this.b;
                aVar.o = map4;
                aVar.p = map4;
                aVar.q = "model";
                aVar.r = null;
                aVar.s = null;
                aVar.v = 4;
                objJ = c006116.j("model", aVar);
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

    public static final /* synthetic */ Object p(C0022 c0022, List list, Map map, Continuation continuation) {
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
        return c0022.o(list, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object q(Continuation<? super Map<String, ?>> continuation) {
        f fVar;
        Map linkedHashMap;
        C0022 c0022;
        String str;
        Map map;
        String str2;
        Map map2;
        Map map3;
        C0022 c0023;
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
            C0068 c0068 = this.b;
            fVar.o = this;
            fVar.p = linkedHashMap;
            fVar.q = linkedHashMap;
            fVar.r = "root";
            fVar.u = 1;
            objJ2 = c0068.j("ROOT_SIG", fVar);
            int i5 = e;
            if (((g + i5) * i5) % h != f) {
                e = b();
                f = 40;
            }
            if (objJ2 != coroutine_suspended) {
                c0022 = this;
                str = "root";
                map = linkedHashMap;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            str = (String) fVar.r;
            linkedHashMap = (Map) fVar.q;
            map = (Map) fVar.p;
            c0022 = (C0022) fVar.o;
            ResultKt.throwOnFailure(objJ2);
        } else if (i4 == 2) {
            str2 = (String) fVar.r;
            map2 = (Map) fVar.q;
            map3 = (Map) fVar.p;
            c0023 = (C0022) fVar.o;
            ResultKt.throwOnFailure(objJ2);
            Intrinsics.checkNotNull(objJ2);
            map2.put(str2, objJ2);
            C0068 c0069 = c0023.b;
            fVar.o = map3;
            fVar.p = map3;
            fVar.q = "log_config";
            fVar.r = null;
            fVar.u = 3;
            objJ = c0069.j("LOG_CONFIG", fVar);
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
        C0068 c00610 = c0022.b;
        fVar.o = c0022;
        fVar.p = map;
        fVar.q = map;
        fVar.r = "malware";
        fVar.u = 2;
        Object objJ3 = c00610.j("MW_SIG", fVar);
        if (objJ3 != coroutine_suspended) {
            objJ2 = objJ3;
            str2 = "malware";
            map2 = map;
            map3 = map2;
            c0023 = c0022;
            Intrinsics.checkNotNull(objJ2);
            map2.put(str2, objJ2);
            C0068 c00611 = c0023.b;
            fVar.o = map3;
            fVar.p = map3;
            fVar.q = "log_config";
            fVar.r = null;
            fVar.u = 3;
            objJ = c00611.j("LOG_CONFIG", fVar);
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

    public static final /* synthetic */ Object r(C0022 c0022, Continuation continuation) {
        int i2 = e;
        if (((g + i2) * i2) % h != a()) {
            e = 74;
            f = b();
        }
        return c0022.q(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object s(C0022 c0022, List list, Map map, Continuation continuation, int i2, Object obj) {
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
        return c0022.o(list, map, continuation);
    }

    public static final /* synthetic */ C0068 t(C0022 c0022) {
        C0068 c0068 = c0022.b;
        int iB = b();
        if ((iB * (g + iB)) % h != 0) {
            e = 56;
            f = b();
        }
        return c0068;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull List<String> list, @Nullable String str, @NotNull String str2, @NotNull Continuation<? super Map<String, ?>> continuation) {
        d dVar;
        List mutableList;
        C0022 c0022;
        List<String> list2;
        List list3;
        String str3;
        String str4;
        Ref.BooleanRef booleanRef;
        String str5;
        List<String> list4;
        Ref.BooleanRef booleanRef2;
        String str6;
        C0022 c0023;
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
        C0022 c0024;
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
            int i3 = dVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.x = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objJ5 = dVar2.v;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (dVar2.x) {
            case 0:
                ResultKt.throwOnFailure(objJ5);
                mutableList = CollectionsKt.toMutableList(list);
                Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                int i4 = e;
                if ((i4 * (g + i4)) % h != 0) {
                    e = b();
                    f = b();
                }
                if (mutableList.isEmpty()) {
                    c0022 = this;
                    list2 = list;
                    list3 = mutableList;
                    str3 = str;
                    str4 = str2;
                    booleanRef = booleanRef3;
                    if (list3.isEmpty()) {
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 7;
                        objS = s(c0022, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 8;
                        objG = kotlinx.coroutines.q0.g(hVar, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                } else if (c1.a(mutableList, "ROOT_SIG", "root")) {
                    C0068 c0068 = this.b;
                    dVar2.o = this;
                    dVar2.p = list;
                    dVar2.q = str;
                    dVar2.r = str2;
                    dVar2.s = mutableList;
                    dVar2.t = booleanRef3;
                    dVar2.x = 1;
                    Object objJ6 = c0068.j("ROOT_SIG", dVar2);
                    if (objJ6 != coroutine_suspended) {
                        c0023 = this;
                        list5 = mutableList;
                        objJ5 = objJ6;
                        str5 = str;
                        list4 = list;
                        booleanRef2 = booleanRef3;
                        str6 = str2;
                        str7 = (String) objJ5;
                        C0068 c0069 = c0023.b;
                        dVar2.o = c0023;
                        dVar2.p = list4;
                        dVar2.q = str5;
                        dVar2.r = str6;
                        dVar2.s = list5;
                        dVar2.t = booleanRef2;
                        dVar2.u = str7;
                        dVar2.x = 2;
                        objJ = c0069.j("REMOTE_ROOT_SIG", dVar2);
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
                                C0068 c00610 = c0023.b;
                                dVar2.o = c0023;
                                dVar2.p = list4;
                                dVar2.q = str5;
                                dVar2.r = str6;
                                dVar2.s = mutableList;
                                dVar2.t = booleanRef2;
                                dVar2.u = null;
                                if (((b() + g) * b()) % h != f) {
                                    e = b();
                                    f = 43;
                                }
                                dVar2.x = 3;
                                objJ2 = c00610.j("MW_SIG", dVar2);
                                if (objJ2 != coroutine_suspended) {
                                    str9 = str6;
                                    list7 = mutableList;
                                    objJ5 = objJ2;
                                    str11 = (String) objJ5;
                                    C0068 c00611 = c0023.b;
                                    dVar2.o = c0023;
                                    dVar2.p = list4;
                                    dVar2.q = str5;
                                    dVar2.r = str9;
                                    dVar2.s = list7;
                                    dVar2.t = booleanRef2;
                                    dVar2.u = str11;
                                    dVar2.x = 4;
                                    objJ5 = c00611.j("REMOTE_MW_SIG", dVar2);
                                }
                                break;
                            } else if (mutableList.contains("LOG_CONFIG")) {
                                C0068 c00612 = c0023.b;
                                dVar2.o = c0023;
                                dVar2.p = list4;
                                dVar2.q = str5;
                                dVar2.r = str6;
                                dVar2.s = mutableList;
                                dVar2.t = booleanRef2;
                                dVar2.u = null;
                                dVar2.x = 5;
                                objJ3 = c00612.j("LOG_CONFIG", dVar2);
                                if (objJ3 != coroutine_suspended) {
                                    List list11 = mutableList;
                                    objJ5 = objJ3;
                                    list8 = list11;
                                    str12 = str5;
                                    list9 = list4;
                                    c0024 = c0023;
                                    str13 = (String) objJ5;
                                    C0068 c00613 = c0024.b;
                                    dVar2.o = c0024;
                                    dVar2.p = list9;
                                    dVar2.q = str12;
                                    dVar2.r = str6;
                                    dVar2.s = list8;
                                    dVar2.t = booleanRef2;
                                    dVar2.u = str13;
                                    dVar2.x = 6;
                                    objJ4 = c00613.j("REMOTE_LOG_CONFIG", dVar2);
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
                                        c0022 = c0024;
                                        list3 = list10;
                                        if (list3.isEmpty()) {
                                            dVar2.o = null;
                                            dVar2.p = null;
                                            dVar2.q = null;
                                            dVar2.r = null;
                                            i2 = e;
                                            if (((g + i2) * i2) % h != f) {
                                                e = b();
                                                f = 30;
                                            }
                                            dVar2.s = null;
                                            dVar2.t = null;
                                            dVar2.u = null;
                                            dVar2.x = 7;
                                            objS = s(c0022, list2, null, dVar2, 2, null);
                                            if (objS != coroutine_suspended) {
                                                return objS;
                                            }
                                        } else {
                                            h hVar2 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                                            iB = b();
                                            if ((iB * (g + iB)) % h != 0) {
                                                e = 87;
                                                f = 27;
                                            }
                                            dVar2.o = null;
                                            dVar2.p = null;
                                            dVar2.q = null;
                                            dVar2.r = null;
                                            dVar2.s = null;
                                            dVar2.t = null;
                                            dVar2.u = null;
                                            dVar2.x = 8;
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
                                c0022 = c0023;
                                booleanRef = booleanRef2;
                                if (list3.isEmpty()) {
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.q = null;
                                    dVar2.r = null;
                                    i2 = e;
                                    if (((g + i2) * i2) % h != f) {
                                        e = b();
                                        f = 30;
                                    }
                                    dVar2.s = null;
                                    dVar2.t = null;
                                    dVar2.u = null;
                                    dVar2.x = 7;
                                    objS = s(c0022, list2, null, dVar2, 2, null);
                                    if (objS != coroutine_suspended) {
                                        return objS;
                                    }
                                } else {
                                    h hVar3 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                                    iB = b();
                                    if ((iB * (g + iB)) % h != 0) {
                                        e = 87;
                                        f = 27;
                                    }
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.q = null;
                                    dVar2.r = null;
                                    dVar2.s = null;
                                    dVar2.t = null;
                                    dVar2.u = null;
                                    dVar2.x = 8;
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
                    c0023 = this;
                    if (c1.a(mutableList, "MW_SIG", "malware")) {
                        C0068 c00614 = c0023.b;
                        dVar2.o = c0023;
                        dVar2.p = list4;
                        dVar2.q = str5;
                        dVar2.r = str6;
                        dVar2.s = mutableList;
                        dVar2.t = booleanRef2;
                        dVar2.u = null;
                        if (((b() + g) * b()) % h != f) {
                            e = b();
                            f = 43;
                        }
                        dVar2.x = 3;
                        objJ2 = c00614.j("MW_SIG", dVar2);
                        if (objJ2 != coroutine_suspended) {
                            str9 = str6;
                            list7 = mutableList;
                            objJ5 = objJ2;
                            str11 = (String) objJ5;
                            C0068 c00615 = c0023.b;
                            dVar2.o = c0023;
                            dVar2.p = list4;
                            dVar2.q = str5;
                            dVar2.r = str9;
                            dVar2.s = list7;
                            dVar2.t = booleanRef2;
                            dVar2.u = str11;
                            dVar2.x = 4;
                            objJ5 = c00615.j("REMOTE_MW_SIG", dVar2);
                        }
                        break;
                    } else if (mutableList.contains("LOG_CONFIG")) {
                        C0068 c00616 = c0023.b;
                        dVar2.o = c0023;
                        dVar2.p = list4;
                        dVar2.q = str5;
                        dVar2.r = str6;
                        dVar2.s = mutableList;
                        dVar2.t = booleanRef2;
                        dVar2.u = null;
                        dVar2.x = 5;
                        objJ3 = c00616.j("LOG_CONFIG", dVar2);
                        if (objJ3 != coroutine_suspended) {
                            List list12 = mutableList;
                            objJ5 = objJ3;
                            list8 = list12;
                            str12 = str5;
                            list9 = list4;
                            c0024 = c0023;
                            str13 = (String) objJ5;
                            C0068 c00617 = c0024.b;
                            dVar2.o = c0024;
                            dVar2.p = list9;
                            dVar2.q = str12;
                            dVar2.r = str6;
                            dVar2.s = list8;
                            dVar2.t = booleanRef2;
                            dVar2.u = str13;
                            dVar2.x = 6;
                            objJ4 = c00617.j("REMOTE_LOG_CONFIG", dVar2);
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
                                c0022 = c0024;
                                list3 = list10;
                                if (list3.isEmpty()) {
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.q = null;
                                    dVar2.r = null;
                                    i2 = e;
                                    if (((g + i2) * i2) % h != f) {
                                        e = b();
                                        f = 30;
                                    }
                                    dVar2.s = null;
                                    dVar2.t = null;
                                    dVar2.u = null;
                                    dVar2.x = 7;
                                    objS = s(c0022, list2, null, dVar2, 2, null);
                                    if (objS != coroutine_suspended) {
                                        return objS;
                                    }
                                } else {
                                    h hVar4 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                                    iB = b();
                                    if ((iB * (g + iB)) % h != 0) {
                                        e = 87;
                                        f = 27;
                                    }
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.q = null;
                                    dVar2.r = null;
                                    dVar2.s = null;
                                    dVar2.t = null;
                                    dVar2.u = null;
                                    dVar2.x = 8;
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
                        c0022 = c0023;
                        booleanRef = booleanRef2;
                        if (list3.isEmpty()) {
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.q = null;
                            dVar2.r = null;
                            i2 = e;
                            if (((g + i2) * i2) % h != f) {
                                e = b();
                                f = 30;
                            }
                            dVar2.s = null;
                            dVar2.t = null;
                            dVar2.u = null;
                            dVar2.x = 7;
                            objS = s(c0022, list2, null, dVar2, 2, null);
                            if (objS != coroutine_suspended) {
                                return objS;
                            }
                        } else {
                            h hVar5 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                            iB = b();
                            if ((iB * (g + iB)) % h != 0) {
                                e = 87;
                                f = 27;
                            }
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.q = null;
                            dVar2.r = null;
                            dVar2.s = null;
                            dVar2.t = null;
                            dVar2.u = null;
                            dVar2.x = 8;
                            objG = kotlinx.coroutines.q0.g(hVar5, dVar2);
                            if (objG != coroutine_suspended) {
                                return objG;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) dVar2.t;
                List list13 = (List) dVar2.s;
                str6 = (String) dVar2.r;
                str5 = (String) dVar2.q;
                list4 = (List) dVar2.p;
                c0023 = (C0022) dVar2.o;
                ResultKt.throwOnFailure(objJ5);
                booleanRef2 = booleanRef4;
                list5 = list13;
                str7 = (String) objJ5;
                C0068 c00618 = c0023.b;
                dVar2.o = c0023;
                dVar2.p = list4;
                dVar2.q = str5;
                dVar2.r = str6;
                dVar2.s = list5;
                dVar2.t = booleanRef2;
                dVar2.u = str7;
                dVar2.x = 2;
                objJ = c00618.j("REMOTE_ROOT_SIG", dVar2);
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
                        C0068 c00619 = c0023.b;
                        dVar2.o = c0023;
                        dVar2.p = list4;
                        dVar2.q = str5;
                        dVar2.r = str6;
                        dVar2.s = mutableList;
                        dVar2.t = booleanRef2;
                        dVar2.u = null;
                        if (((b() + g) * b()) % h != f) {
                            e = b();
                            f = 43;
                        }
                        dVar2.x = 3;
                        objJ2 = c00619.j("MW_SIG", dVar2);
                        if (objJ2 != coroutine_suspended) {
                            str9 = str6;
                            list7 = mutableList;
                            objJ5 = objJ2;
                            str11 = (String) objJ5;
                            C0068 c006110 = c0023.b;
                            dVar2.o = c0023;
                            dVar2.p = list4;
                            dVar2.q = str5;
                            dVar2.r = str9;
                            dVar2.s = list7;
                            dVar2.t = booleanRef2;
                            dVar2.u = str11;
                            dVar2.x = 4;
                            objJ5 = c006110.j("REMOTE_MW_SIG", dVar2);
                        }
                        break;
                    } else if (mutableList.contains("LOG_CONFIG")) {
                        C0068 c006111 = c0023.b;
                        dVar2.o = c0023;
                        dVar2.p = list4;
                        dVar2.q = str5;
                        dVar2.r = str6;
                        dVar2.s = mutableList;
                        dVar2.t = booleanRef2;
                        dVar2.u = null;
                        dVar2.x = 5;
                        objJ3 = c006111.j("LOG_CONFIG", dVar2);
                        if (objJ3 != coroutine_suspended) {
                            List list14 = mutableList;
                            objJ5 = objJ3;
                            list8 = list14;
                            str12 = str5;
                            list9 = list4;
                            c0024 = c0023;
                            str13 = (String) objJ5;
                            C0068 c006112 = c0024.b;
                            dVar2.o = c0024;
                            dVar2.p = list9;
                            dVar2.q = str12;
                            dVar2.r = str6;
                            dVar2.s = list8;
                            dVar2.t = booleanRef2;
                            dVar2.u = str13;
                            dVar2.x = 6;
                            objJ4 = c006112.j("REMOTE_LOG_CONFIG", dVar2);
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
                                c0022 = c0024;
                                list3 = list10;
                                if (list3.isEmpty()) {
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.q = null;
                                    dVar2.r = null;
                                    i2 = e;
                                    if (((g + i2) * i2) % h != f) {
                                        e = b();
                                        f = 30;
                                    }
                                    dVar2.s = null;
                                    dVar2.t = null;
                                    dVar2.u = null;
                                    dVar2.x = 7;
                                    objS = s(c0022, list2, null, dVar2, 2, null);
                                    if (objS != coroutine_suspended) {
                                        return objS;
                                    }
                                } else {
                                    h hVar6 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                                    iB = b();
                                    if ((iB * (g + iB)) % h != 0) {
                                        e = 87;
                                        f = 27;
                                    }
                                    dVar2.o = null;
                                    dVar2.p = null;
                                    dVar2.q = null;
                                    dVar2.r = null;
                                    dVar2.s = null;
                                    dVar2.t = null;
                                    dVar2.u = null;
                                    dVar2.x = 8;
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
                        c0022 = c0023;
                        booleanRef = booleanRef2;
                        if (list3.isEmpty()) {
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.q = null;
                            dVar2.r = null;
                            i2 = e;
                            if (((g + i2) * i2) % h != f) {
                                e = b();
                                f = 30;
                            }
                            dVar2.s = null;
                            dVar2.t = null;
                            dVar2.u = null;
                            dVar2.x = 7;
                            objS = s(c0022, list2, null, dVar2, 2, null);
                            if (objS != coroutine_suspended) {
                                return objS;
                            }
                        } else {
                            h hVar7 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                            iB = b();
                            if ((iB * (g + iB)) % h != 0) {
                                e = 87;
                                f = 27;
                            }
                            dVar2.o = null;
                            dVar2.p = null;
                            dVar2.q = null;
                            dVar2.r = null;
                            dVar2.s = null;
                            dVar2.t = null;
                            dVar2.u = null;
                            dVar2.x = 8;
                            objG = kotlinx.coroutines.q0.g(hVar7, dVar2);
                            if (objG != coroutine_suspended) {
                                return objG;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                str8 = (String) dVar2.u;
                booleanRef2 = (Ref.BooleanRef) dVar2.t;
                List list15 = (List) dVar2.s;
                String str16 = (String) dVar2.r;
                String str17 = (String) dVar2.q;
                List<String> list16 = (List) dVar2.p;
                C0022 c0025 = (C0022) dVar2.o;
                ResultKt.throwOnFailure(objJ5);
                list6 = list15;
                str6 = str16;
                str5 = str17;
                list4 = list16;
                c0023 = c0025;
                str10 = (String) objJ5;
                if (str10 != null) {
                    list6.remove("ROOT_SIG");
                }
                mutableList = list6;
                if (c1.a(mutableList, "MW_SIG", "malware")) {
                    C0068 c006113 = c0023.b;
                    dVar2.o = c0023;
                    dVar2.p = list4;
                    dVar2.q = str5;
                    dVar2.r = str6;
                    dVar2.s = mutableList;
                    dVar2.t = booleanRef2;
                    dVar2.u = null;
                    if (((b() + g) * b()) % h != f) {
                        e = b();
                        f = 43;
                    }
                    dVar2.x = 3;
                    objJ2 = c006113.j("MW_SIG", dVar2);
                    if (objJ2 != coroutine_suspended) {
                        str9 = str6;
                        list7 = mutableList;
                        objJ5 = objJ2;
                        str11 = (String) objJ5;
                        C0068 c006114 = c0023.b;
                        dVar2.o = c0023;
                        dVar2.p = list4;
                        dVar2.q = str5;
                        dVar2.r = str9;
                        dVar2.s = list7;
                        dVar2.t = booleanRef2;
                        dVar2.u = str11;
                        dVar2.x = 4;
                        objJ5 = c006114.j("REMOTE_MW_SIG", dVar2);
                    }
                    break;
                } else if (mutableList.contains("LOG_CONFIG")) {
                    C0068 c006115 = c0023.b;
                    dVar2.o = c0023;
                    dVar2.p = list4;
                    dVar2.q = str5;
                    dVar2.r = str6;
                    dVar2.s = mutableList;
                    dVar2.t = booleanRef2;
                    dVar2.u = null;
                    dVar2.x = 5;
                    objJ3 = c006115.j("LOG_CONFIG", dVar2);
                    if (objJ3 != coroutine_suspended) {
                        List list17 = mutableList;
                        objJ5 = objJ3;
                        list8 = list17;
                        str12 = str5;
                        list9 = list4;
                        c0024 = c0023;
                        str13 = (String) objJ5;
                        C0068 c006116 = c0024.b;
                        dVar2.o = c0024;
                        dVar2.p = list9;
                        dVar2.q = str12;
                        dVar2.r = str6;
                        dVar2.s = list8;
                        dVar2.t = booleanRef2;
                        dVar2.u = str13;
                        dVar2.x = 6;
                        objJ4 = c006116.j("REMOTE_LOG_CONFIG", dVar2);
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
                            c0022 = c0024;
                            list3 = list10;
                            if (list3.isEmpty()) {
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.q = null;
                                dVar2.r = null;
                                i2 = e;
                                if (((g + i2) * i2) % h != f) {
                                    e = b();
                                    f = 30;
                                }
                                dVar2.s = null;
                                dVar2.t = null;
                                dVar2.u = null;
                                dVar2.x = 7;
                                objS = s(c0022, list2, null, dVar2, 2, null);
                                if (objS != coroutine_suspended) {
                                    return objS;
                                }
                            } else {
                                h hVar8 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                                iB = b();
                                if ((iB * (g + iB)) % h != 0) {
                                    e = 87;
                                    f = 27;
                                }
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.q = null;
                                dVar2.r = null;
                                dVar2.s = null;
                                dVar2.t = null;
                                dVar2.u = null;
                                dVar2.x = 8;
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
                    c0022 = c0023;
                    booleanRef = booleanRef2;
                    if (list3.isEmpty()) {
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 7;
                        objS = s(c0022, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar9 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 8;
                        objG = kotlinx.coroutines.q0.g(hVar9, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) dVar2.t;
                List list18 = (List) dVar2.s;
                String str18 = (String) dVar2.r;
                String str19 = (String) dVar2.q;
                List<String> list19 = (List) dVar2.p;
                C0022 c0026 = (C0022) dVar2.o;
                ResultKt.throwOnFailure(objJ5);
                c0023 = c0026;
                list4 = list19;
                str5 = str19;
                str9 = str18;
                list7 = list18;
                booleanRef2 = booleanRef5;
                str11 = (String) objJ5;
                C0068 c006117 = c0023.b;
                dVar2.o = c0023;
                dVar2.p = list4;
                dVar2.q = str5;
                dVar2.r = str9;
                dVar2.s = list7;
                dVar2.t = booleanRef2;
                dVar2.u = str11;
                dVar2.x = 4;
                objJ5 = c006117.j("REMOTE_MW_SIG", dVar2);
                break;
            case 4:
                str11 = (String) dVar2.u;
                booleanRef2 = (Ref.BooleanRef) dVar2.t;
                list7 = (List) dVar2.s;
                str9 = (String) dVar2.r;
                str5 = (String) dVar2.q;
                list4 = (List) dVar2.p;
                c0023 = (C0022) dVar2.o;
                ResultKt.throwOnFailure(objJ5);
                if (Intrinsics.areEqual((String) objJ5, str11)) {
                    list7.remove("MW_SIG");
                } else if (jq0.h0.n(c0023.d, "mwSigListVersion", null, 2, null) != null) {
                    booleanRef2.element = true;
                }
                mutableList = list7;
                str6 = str9;
                if (mutableList.contains("LOG_CONFIG")) {
                    C0068 c006118 = c0023.b;
                    dVar2.o = c0023;
                    dVar2.p = list4;
                    dVar2.q = str5;
                    dVar2.r = str6;
                    dVar2.s = mutableList;
                    dVar2.t = booleanRef2;
                    dVar2.u = null;
                    dVar2.x = 5;
                    objJ3 = c006118.j("LOG_CONFIG", dVar2);
                    if (objJ3 != coroutine_suspended) {
                        List list110 = mutableList;
                        objJ5 = objJ3;
                        list8 = list110;
                        str12 = str5;
                        list9 = list4;
                        c0024 = c0023;
                        str13 = (String) objJ5;
                        C0068 c006119 = c0024.b;
                        dVar2.o = c0024;
                        dVar2.p = list9;
                        dVar2.q = str12;
                        dVar2.r = str6;
                        dVar2.s = list8;
                        dVar2.t = booleanRef2;
                        dVar2.u = str13;
                        dVar2.x = 6;
                        objJ4 = c006119.j("REMOTE_LOG_CONFIG", dVar2);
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
                            c0022 = c0024;
                            list3 = list10;
                            if (list3.isEmpty()) {
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.q = null;
                                dVar2.r = null;
                                i2 = e;
                                if (((g + i2) * i2) % h != f) {
                                    e = b();
                                    f = 30;
                                }
                                dVar2.s = null;
                                dVar2.t = null;
                                dVar2.u = null;
                                dVar2.x = 7;
                                objS = s(c0022, list2, null, dVar2, 2, null);
                                if (objS != coroutine_suspended) {
                                    return objS;
                                }
                            } else {
                                h hVar10 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                                iB = b();
                                if ((iB * (g + iB)) % h != 0) {
                                    e = 87;
                                    f = 27;
                                }
                                dVar2.o = null;
                                dVar2.p = null;
                                dVar2.q = null;
                                dVar2.r = null;
                                dVar2.s = null;
                                dVar2.t = null;
                                dVar2.u = null;
                                dVar2.x = 8;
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
                    c0022 = c0023;
                    booleanRef = booleanRef2;
                    if (list3.isEmpty()) {
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 7;
                        objS = s(c0022, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar11 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 8;
                        objG = kotlinx.coroutines.q0.g(hVar11, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                }
                return coroutine_suspended;
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) dVar2.t;
                List list20 = (List) dVar2.s;
                str6 = (String) dVar2.r;
                str12 = (String) dVar2.q;
                list9 = (List) dVar2.p;
                c0024 = (C0022) dVar2.o;
                ResultKt.throwOnFailure(objJ5);
                booleanRef2 = booleanRef6;
                list8 = list20;
                str13 = (String) objJ5;
                C0068 c0061110 = c0024.b;
                dVar2.o = c0024;
                dVar2.p = list9;
                dVar2.q = str12;
                dVar2.r = str6;
                dVar2.s = list8;
                dVar2.t = booleanRef2;
                dVar2.u = str13;
                dVar2.x = 6;
                objJ4 = c0061110.j("REMOTE_LOG_CONFIG", dVar2);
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
                    c0022 = c0024;
                    list3 = list10;
                    if (list3.isEmpty()) {
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        i2 = e;
                        if (((g + i2) * i2) % h != f) {
                            e = b();
                            f = 30;
                        }
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 7;
                        objS = s(c0022, list2, null, dVar2, 2, null);
                        if (objS != coroutine_suspended) {
                            return objS;
                        }
                    } else {
                        h hVar12 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                        iB = b();
                        if ((iB * (g + iB)) % h != 0) {
                            e = 87;
                            f = 27;
                        }
                        dVar2.o = null;
                        dVar2.p = null;
                        dVar2.q = null;
                        dVar2.r = null;
                        dVar2.s = null;
                        dVar2.t = null;
                        dVar2.u = null;
                        dVar2.x = 8;
                        objG = kotlinx.coroutines.q0.g(hVar12, dVar2);
                        if (objG != coroutine_suspended) {
                            return objG;
                        }
                    }
                }
                return coroutine_suspended;
            case OppOrderState.CANCELLED /* 6 */:
                str14 = (String) dVar2.u;
                booleanRef2 = (Ref.BooleanRef) dVar2.t;
                List list21 = (List) dVar2.s;
                String str20 = (String) dVar2.r;
                String str21 = (String) dVar2.q;
                List<String> list22 = (List) dVar2.p;
                C0022 c0027 = (C0022) dVar2.o;
                ResultKt.throwOnFailure(objJ5);
                list10 = list21;
                str6 = str20;
                str12 = str21;
                list9 = list22;
                c0024 = c0027;
                str15 = (String) objJ5;
                if (str15 != null) {
                    list10.remove("LOG_CONFIG");
                }
                booleanRef = booleanRef2;
                str4 = str6;
                str3 = str12;
                list2 = list9;
                c0022 = c0024;
                list3 = list10;
                if (list3.isEmpty()) {
                    dVar2.o = null;
                    dVar2.p = null;
                    dVar2.q = null;
                    dVar2.r = null;
                    i2 = e;
                    if (((g + i2) * i2) % h != f) {
                        e = b();
                        f = 30;
                    }
                    dVar2.s = null;
                    dVar2.t = null;
                    dVar2.u = null;
                    dVar2.x = 7;
                    objS = s(c0022, list2, null, dVar2, 2, null);
                    if (objS != coroutine_suspended) {
                        return objS;
                    }
                } else {
                    h hVar13 = new h(booleanRef, new ArrayList(), list3, c0022, str3, str4, list2, null);
                    iB = b();
                    if ((iB * (g + iB)) % h != 0) {
                        e = 87;
                        f = 27;
                    }
                    dVar2.o = null;
                    dVar2.p = null;
                    dVar2.q = null;
                    dVar2.r = null;
                    dVar2.s = null;
                    dVar2.t = null;
                    dVar2.u = null;
                    dVar2.x = 8;
                    objG = kotlinx.coroutines.q0.g(hVar13, dVar2);
                    if (objG != coroutine_suspended) {
                        return objG;
                    }
                }
                return coroutine_suspended;
            case OppOrderState.REFUNDED /* 7 */:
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        c cVar;
        Object obj;
        Throwable th;
        C0022 c0022;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.t = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objO = cVar.r;
        int i3 = e;
        if (((g + i3) * i3) % h != a()) {
            e = b();
            f = b();
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = cVar.t;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objO);
                Result.Companion companion = Result.Companion;
                C0068 c0068 = this.b;
                cVar.o = this;
                cVar.p = str;
                cVar.q = this;
                cVar.t = 1;
                objO = c0068.o(cVar);
                if (objO != coroutine_suspended) {
                    c0022 = this;
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                this = (C0022) cVar.q;
                str = (String) cVar.p;
                c0022 = (C0022) cVar.o;
                try {
                    ResultKt.throwOnFailure(objO);
                } catch (Throwable th2) {
                    th = th2;
                    this = c0022;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } else if (i4 == 2) {
                this = (C0022) cVar.o;
                ResultKt.throwOnFailure(objO);
                obj = Result.constructor-impl((byte[]) objO);
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    w0.f(s0.a, th, g.l);
                }
                C0068 c0069 = this.b;
                cVar.o = null;
                cVar.p = null;
                cVar.q = null;
                cVar.t = 3;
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
            cVar.o = c0022;
            cVar.p = null;
            cVar.q = null;
            cVar.t = 2;
            objO = n1Var.d(str, (byte[]) objO, cVar);
            if (objO != coroutine_suspended) {
                this = c0022;
                obj = Result.constructor-impl((byte[]) objO);
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    w0.f(s0.a, th, g.l);
                }
                C0068 c00610 = this.b;
                cVar.o = null;
                cVar.p = null;
                cVar.q = null;
                cVar.t = 3;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super List<InAuthenticateMessage>> continuation) throws InvalidParameterException, InvalidResponseException {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.s = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objL = jVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.s;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objL);
            if (str2 == null) {
                throw new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
            }
            C0068 c0068 = this.b;
            jVar.o = this;
            jVar.p = str2;
            jVar.s = 1;
            objL = c0068.l(str, jVar);
            if (objL != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str2 = (String) jVar.p;
            int iB = b();
            if ((iB * (g + iB)) % h != 0) {
                e = 48;
                f = 59;
            }
            this = (C0022) jVar.o;
            ResultKt.throwOnFailure(objL);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (C0022) jVar.o;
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
        Type type = new C0024().getType();
        p1 p1Var = this.c;
        Intrinsics.checkNotNullExpressionValue(type, "typeToken");
        return p1Var.f(strValueOf, type);
        jVar.o = this;
        jVar.p = null;
        jVar.s = 2;
        objL = this.l(str2, (byte[]) objL, jVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b9, code lost:
    
        if (r14 == r0) goto L39;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(@NotNull String str, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InvalidResponseException {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.s = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        i iVar2 = iVar;
        Object objH = iVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar2.s;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    str2 = (String) iVar2.p;
                    this = (C0022) iVar2.o;
                    ResultKt.throwOnFailure(objH);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (C0022) iVar2.o;
                    int i4 = e;
                    if ((i4 * (g + i4)) % d() != 0) {
                        e = 99;
                        f = 55;
                    }
                    ResultKt.throwOnFailure(objH);
                }
                Type type = new C0023().getType();
                p1 p1Var = this.c;
                String strDecodeToString = StringsKt.decodeToString((byte[]) objH);
                Intrinsics.checkNotNullExpressionValue(type, "typeToken");
                return p1Var.f(strDecodeToString, type);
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
            C0068 c0068 = this.b;
            iVar2.o = this;
            iVar2.p = str2;
            iVar2.s = 1;
            objH = c0068.H(inAuthenticateMessage, str, str3, str4, iVar2);
            if (objH != coroutine_suspended) {
            }
            return coroutine_suspended;
            byte[] bArr = (byte[]) objH;
            n1 n1Var = this.a;
            iVar2.o = this;
            iVar2.p = null;
            iVar2.s = 2;
            objH = n1Var.d(str2, bArr, iVar2);
        } catch (Exception e2) {
            s0.a.h("sendCustomerResponse", e2);
            throw new InvalidResponseException("ERROR_DECRYPTING_OBJECT", "Failed to send customer response payload: " + e2.getMessage());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        if (r5.d(r7, r8, r0) == r1) goto L29;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super Unit> continuation) throws InvalidParameterException {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.s = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objG = bVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.s;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objG);
            if (str2 == null) {
                throw new InvalidParameterException("MISSING PARAMETER: SERVER URL", "ServerURL parameter is null or empty");
            }
            C0068 c0068 = this.b;
            bVar.o = this;
            bVar.p = str2;
            bVar.s = 1;
            objG = c0068.g(str, bVar);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str2 = (String) bVar.p;
            this = (C0022) bVar.o;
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
        bVar.o = null;
        bVar.p = null;
        bVar.s = 2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        if (r0 == r1) goto L42;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(@Nullable String str, @Nullable byte[] bArr, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @NotNull String str4, @Nullable String str5, @NotNull Continuation<? super Map<String, ?>> continuation) {
        l lVar;
        Map<String, String> map2;
        String str6;
        String str7;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.u;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.u = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        l lVar2 = lVar;
        Object objD = lVar2.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar2.u;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objD);
            C0068 c0068 = this.b;
            lVar2.o = this;
            map2 = map;
            lVar2.p = map2;
            int i4 = e;
            if (((g + i4) * i4) % h != f) {
                e = b();
                f = 18;
            }
            str6 = str4;
            lVar2.q = str6;
            str7 = str5;
            lVar2.r = str7;
            lVar2.u = 1;
            if (c0068.c(str, bArr, str2, str3, lVar2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            String str8 = (String) lVar2.r;
            String str9 = (String) lVar2.q;
            Object obj = lVar2.p;
            int i5 = e;
            if (((g + i5) * i5) % d() != f) {
                e = 96;
                f = 94;
            }
            C0022 c0022 = (C0022) lVar2.o;
            ResultKt.throwOnFailure(objD);
            str7 = str8;
            str6 = str9;
            map2 = (Map) obj;
            this = c0022;
        } else {
            if (i3 == 2) {
                ResultKt.throwOnFailure(objD);
                return objD;
            }
            if (i3 == 3) {
                String str10 = (String) lVar2.p;
                C0022 c0023 = (C0022) lVar2.o;
                ResultKt.throwOnFailure(objD);
                str6 = str10;
                this = c0023;
                n1 n1Var = this.a;
                lVar2.o = this;
                lVar2.p = null;
                lVar2.u = 4;
                objD = n1Var.d(str6, (byte[]) objD, lVar2);
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (C0022) lVar2.o;
                ResultKt.throwOnFailure(objD);
            }
        }
        return this.b.h((byte[]) objD);
        if (this.b.v()) {
            lVar2.o = null;
            lVar2.p = null;
            lVar2.q = null;
            lVar2.r = null;
            lVar2.u = 2;
            Object objQ = this.q(lVar2);
            if (objQ != coroutine_suspended) {
                return objQ;
            }
        } else {
            C0068 c0069 = this.b;
            lVar2.o = this;
            lVar2.p = str6;
            lVar2.q = null;
            lVar2.r = null;
            lVar2.u = 3;
            objD = c0069.d(map2, str7, lVar2);
            if (objD != coroutine_suspended) {
                n1 n1Var2 = this.a;
                lVar2.o = this;
                lVar2.p = null;
                lVar2.u = 4;
                objD = n1Var2.d(str6, (byte[]) objD, lVar2);
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    public final Object m(@NotNull List<String> list, @Nullable Map<String, String> map, @Nullable String str, @NotNull String str2, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
        k kVar;
        String string;
        String str3;
        C0022 c0022;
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
                C0022 c0023 = (C0022) kVar2.o;
                ResultKt.throwOnFailure(objD);
                string = str5;
                this = c0023;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) kVar2.p;
                c0022 = (C0022) kVar2.o;
                ResultKt.throwOnFailure(objD);
            }
            c0022.b.h((byte[]) objD);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        ResultKt.throwOnFailure(objD);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            rrdmyaixwdidvtq.h hVarA = rrdmyaixwdidvtq.h.f30043E043E.a((String) it.next());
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
        C0068 c0068 = this.b;
        kVar2.o = this;
        kVar2.p = str2;
        kVar2.q = string;
        kVar2.t = 1;
        Object objD2 = c0068.D(arrayList, zContains, map, string, map2, mLEventType, kVar2);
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
            c0022 = this;
            str4 = string;
            c0022.b.h((byte[]) objD);
            return MapsKt.mapOf(TuplesKt.to("transactionId", str4));
        }
        return coroutine_suspended;
    }
}
