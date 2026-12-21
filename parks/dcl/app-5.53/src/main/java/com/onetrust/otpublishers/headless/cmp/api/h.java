package com.onetrust.otpublishers.headless.cmp.api;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1", f = "CoroutineUtil.kt", i = {0, 0}, l = {56, 101, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED}, m = "invokeSuspend", n = {"$this$launch", "startTimeInMil"}, s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nCoroutineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$startNetworkCall$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,521:1\n1855#2,2:522\n*S KotlinDebug\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$startNetworkCall$1$1\n*L\n72#1:522,2\n*E\n"})
public final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.a d;
    public final /* synthetic */ String e;
    public final /* synthetic */ OTPublishersHeadlessSDK f;
    public final /* synthetic */ JSONArray g;
    public final /* synthetic */ Ref.BooleanRef h;
    public final /* synthetic */ OTCallback i;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback a;
        public final /* synthetic */ OTResponse b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTCallback oTCallback, OTResponse oTResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.a = oTCallback;
            this.b = oTResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.a, this.b, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.a, this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.a.onSuccess(this.b);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1$3", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OTCallback oTCallback, Continuation<? super b> continuation) {
            super(2, continuation);
            this.a = oTCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.a, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.a.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, "Failed to fetch OT CMP data", ""));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(com.onetrust.otpublishers.headless.cmp.api.a aVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONArray jSONArray, Ref.BooleanRef booleanRef, OTCallback oTCallback, Continuation<? super h> continuation) {
        super(2, continuation);
        this.d = aVar;
        this.e = str;
        this.f = oTPublishersHeadlessSDK;
        this.g = jSONArray;
        this.h = booleanRef;
        this.i = oTCallback;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h hVar = new h(this.d, this.e, this.f, this.g, this.h, this.i, continuation);
        hVar.c = obj;
        return hVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0114, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r13) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0130, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r14, r1, r13) == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.a;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.c;
        jCurrentTimeMillis = System.currentTimeMillis();
        com.onetrust.otpublishers.headless.cmp.api.a aVar = this.d;
        List listListOf = CollectionsKt.listOf(new String[]{"PC", "VL"});
        String str = this.e;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f;
        this.c = coroutineScope;
        this.a = jCurrentTimeMillis;
        this.b = 1;
        obj = com.onetrust.otpublishers.headless.cmp.api.a.a(aVar, listListOf, str, oTPublishersHeadlessSDK, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.onetrust.otpublishers.headless.cmp.h.a(System.currentTimeMillis(), jCurrentTimeMillis, 13);
        OTLogger.a("OTCMP", "OT CMP network call end time = " + System.currentTimeMillis());
        Ref.BooleanRef booleanRef = this.h;
        JSONArray jSONArray = this.g;
        for (JSONObject jSONObject : (List) obj) {
            System.out.println((Object) ("Network call completed with response: " + jSONObject));
            if (jSONObject.optString("PC").equals("error") || jSONObject.optString("VL").equals("error")) {
                booleanRef.element = false;
            }
            jSONArray.put(jSONObject);
        }
        JSONArray jSONArray2 = this.g;
        OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "OT data fetch successful.", jSONArray2 == null ? jSONArray2.toString() : JSONArrayInstrumentation.toString(jSONArray2));
        if (this.h.element) {
            new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.d.a, ".OT_CMP_DEFAULT_USER").b().edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).putBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false).apply();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar2 = new a(this.i, oTResponse, null);
            this.c = null;
            this.b = 2;
        } else {
            OTLogger.a("OTCMP", "startNetworkCall: failed");
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            b bVar = new b(this.i, null);
            this.c = null;
            this.b = 3;
        }
    }
}
