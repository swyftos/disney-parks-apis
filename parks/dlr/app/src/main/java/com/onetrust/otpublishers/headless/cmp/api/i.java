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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Instrumented
@DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1", f = "CoroutineUtil.kt", i = {0, 0}, l = {55, 91, 96}, m = "invokeSuspend", n = {"$this$launch", "startTimeInMil"}, s = {"L$0", "J$0"})
@SourceDebugExtension({"SMAP\nCoroutineUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$startNetworkCall$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,480:1\n1855#2,2:481\n*S KotlinDebug\n*F\n+ 1 CoroutineUtil.kt\ncom/onetrust/otpublishers/headless/cmp/api/CoroutineUtil$startNetworkCall$1$1\n*L\n71#1:481,2\n*E\n"})
public final class i extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    public long o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.api.b r;
    public final /* synthetic */ String s;
    public final /* synthetic */ OTPublishersHeadlessSDK t;
    public final /* synthetic */ JSONArray u;
    public final /* synthetic */ Ref.BooleanRef v;
    public final /* synthetic */ OTCallback w;

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1$2", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback o;
        public final /* synthetic */ OTResponse p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OTCallback oTCallback, OTResponse oTResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.o = oTCallback;
            this.p = oTResponse;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.o, this.p, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.o, this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.o.onSuccess(this.p);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.onetrust.otpublishers.headless.cmp.api.CoroutineUtil$startNetworkCall$1$1$3", f = "CoroutineUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ OTCallback o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OTCallback oTCallback, Continuation<? super b> continuation) {
            super(2, continuation);
            this.o = oTCallback;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.o, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new b(this.o, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            this.o.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, "Failed to fetch OT CMP data", ""));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.onetrust.otpublishers.headless.cmp.api.b bVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONArray jSONArray, Ref.BooleanRef booleanRef, OTCallback oTCallback, Continuation<? super i> continuation) {
        super(2, continuation);
        this.r = bVar;
        this.s = str;
        this.t = oTPublishersHeadlessSDK;
        this.u = jSONArray;
        this.v = booleanRef;
        this.w = oTCallback;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        i iVar = new i(this.r, this.s, this.t, this.u, this.v, this.w, continuation);
        iVar.q = obj;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.p;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.o;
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
        p0 p0Var = (p0) this.q;
        jCurrentTimeMillis = System.currentTimeMillis();
        com.onetrust.otpublishers.headless.cmp.api.b bVar = this.r;
        List listListOf = CollectionsKt.listOf(new String[]{"PC", "VL"});
        String str = this.s;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.t;
        this.q = p0Var;
        this.o = jCurrentTimeMillis;
        this.p = 1;
        obj = com.onetrust.otpublishers.headless.cmp.api.b.d(bVar, listListOf, str, oTPublishersHeadlessSDK, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.onetrust.otpublishers.headless.cmp.h.i(System.currentTimeMillis(), jCurrentTimeMillis, 13);
        OTLogger.c("OTCMP", "OT CMP network call end time = " + System.currentTimeMillis());
        Ref.BooleanRef booleanRef = this.v;
        JSONArray jSONArray = this.u;
        for (JSONObject jSONObject : (List) obj) {
            System.out.println((Object) ("Network call completed with response: " + jSONObject));
            if (jSONObject.optString("PC").equals("error") || jSONObject.optString("VL").equals("error")) {
                booleanRef.element = false;
            }
            jSONArray.put(jSONObject);
        }
        JSONArray jSONArray2 = this.u;
        OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "OT data fetch successful.", jSONArray2 == null ? jSONArray2.toString() : JSONArrayInstrumentation.toString(jSONArray2));
        if (this.v.element) {
            p2 p2VarC = g1.c();
            a aVar = new a(this.w, oTResponse, null);
            this.q = null;
            this.p = 2;
        } else {
            OTLogger.c("OTCMP", "startNetworkCall: failed");
            p2 p2VarC2 = g1.c();
            b bVar2 = new b(this.w, null);
            this.q = null;
            this.p = 3;
        }
    }
}
