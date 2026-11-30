package com.onetrust.otpublishers.headless.cmp.api;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1", f = "CoroutineUtil.kt", i = {0, 0}, l = {55, 91, 96}, m = "invokeSuspend", n = {"$this$launch", "startTimeInMil"}, s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nCoroutineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$startNetworkCall$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,480:1\n1855#2,2:481\n*S KotlinDebug\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$startNetworkCall$1$1\n*L\n71#1:481,2\n*E\n"})
public final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    public long j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.b m;
    public final /* synthetic */ String n;
    public final /* synthetic */ OTPublishersHeadlessSDK o;
    public final /* synthetic */ JSONArray p;
    public final /* synthetic */ Ref.BooleanRef q;
    public final /* synthetic */ OTCallback r;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback j;
        public final /* synthetic */ OTResponse k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTCallback oTCallback, OTResponse oTResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = oTCallback;
            this.k = oTResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.j, this.k, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.j, this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.j.onSuccess(this.k);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1$3", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OTCallback oTCallback, Continuation<? super b> continuation) {
            super(2, continuation);
            this.j = oTCallback;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.j, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.j, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.j.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, "Failed to fetch OT CMP data", ""));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.onetrust.otpublishers.headless.cmp.api.b bVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONArray jSONArray, Ref.BooleanRef booleanRef, OTCallback oTCallback, Continuation<? super i> continuation) {
        super(2, continuation);
        this.m = bVar;
        this.n = str;
        this.o = oTPublishersHeadlessSDK;
        this.p = jSONArray;
        this.q = booleanRef;
        this.r = oTCallback;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        i iVar = new i(this.m, this.n, this.o, this.p, this.q, this.r, continuation);
        iVar.l = obj;
        return iVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f0, code lost:
    
        if (kotlinx.coroutines.i.g(r1, r3, r12) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010b, code lost:
    
        if (kotlinx.coroutines.i.g(r13, r1, r12) == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.k;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.j;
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
        p0 p0Var = (p0) this.l;
        jCurrentTimeMillis = System.currentTimeMillis();
        com.onetrust.otpublishers.headless.cmp.api.b bVar = this.m;
        List listListOf = CollectionsKt.listOf(new String[]{"PC", "VL"});
        String str = this.n;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.o;
        this.l = p0Var;
        this.j = jCurrentTimeMillis;
        this.k = 1;
        obj = com.onetrust.otpublishers.headless.cmp.api.b.d(bVar, listListOf, str, oTPublishersHeadlessSDK, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.onetrust.otpublishers.headless.cmp.h.i(System.currentTimeMillis(), jCurrentTimeMillis, 13);
        OTLogger.c("OTCMP", "OT CMP network call end time = " + System.currentTimeMillis());
        Ref.BooleanRef booleanRef = this.q;
        JSONArray jSONArray = this.p;
        for (JSONObject jSONObject : (List) obj) {
            System.out.println((Object) ("Network call completed with response: " + jSONObject));
            if (jSONObject.optString("PC").equals("error") || jSONObject.optString("VL").equals("error")) {
                booleanRef.element = false;
            }
            jSONArray.put(jSONObject);
        }
        JSONArray jSONArray2 = this.p;
        OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "OT data fetch successful.", jSONArray2 == null ? jSONArray2.toString() : JSONArrayInstrumentation.toString(jSONArray2));
        if (this.q.element) {
            p2 p2VarC = g1.c();
            a aVar = new a(this.r, oTResponse, null);
            this.l = null;
            this.k = 2;
        } else {
            OTLogger.c("OTCMP", "startNetworkCall: failed");
            p2 p2VarC2 = g1.c();
            b bVar2 = new b(this.r, null);
            this.l = null;
            this.k = 3;
        }
    }
}
