package yj;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r1 implements g9 {
    public final e2 a;
    public final bj.d b;
    public final LinkedHashMap c;
    public final kotlinx.coroutines.p0 d;
    public kotlinx.coroutines.f2 e;
    public boolean f;
    public final Lazy g;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.NetworkAgent$start$1", f = "NetworkAgent.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;

        /* JADX INFO: renamed from: yj.r1$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0322a extends AdaptedFunctionReference implements Function2<z2, Continuation<? super Unit>, Object>, SuspendFunction {
            public C0322a(Object obj) {
                super(2, obj, r1.class, "store", "store(Lcom/contentsquare/android/internal/core/telemetry/event/NetworkMetric;)V", 4);
            }

            public final Object invoke(Object obj, Object obj2) {
                z2 z2Var = (z2) obj;
                r1 r1Var = (r1) ((AdaptedFunctionReference) this).receiver;
                r1.c(r1Var.c, StringsKt.substringBefore$default(z2Var.d, "?", (String) null, 2, (Object) null) + ".upload", z2Var.a);
                r1.c(r1Var.c, StringsKt.substringBefore$default(z2Var.d, "?", (String) null, 2, (Object) null) + ".download", z2Var.b);
                if (z2Var.c) {
                    r1.c(r1Var.c, StringsKt.substringBefore$default(z2Var.d, "?", (String) null, 2, (Object) null) + ".failure", 1L);
                } else {
                    r1.c(r1Var.c, StringsKt.substringBefore$default(z2Var.d, "?", (String) null, 2, (Object) null) + ".success", 1L);
                }
                return Unit.INSTANCE;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r1.this.new a(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return r1.this.new a((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r1 r1Var = r1.this;
                ln0.i iVarT = ln0.k.T(r1Var.a.a, new C0322a(r1Var));
                this.j = 1;
                if (ln0.k.k(iVarT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public r1() {
        throw null;
    }

    @Override // yj.g9
    public final int a() {
        return this.f ? 1 : 2;
    }

    @Override // yj.g9
    public final cc b() {
        return cc.NETWORK;
    }

    @Override // yj.g9
    public final void c() {
        if (this.f) {
            this.c.clear();
        }
    }

    @Override // yj.g9
    public final void start() {
        if (this.f || !xi.c.a(ni.a.INSTANCE.a(), "telemetry_network")) {
            return;
        }
        bj.d dVar = this.b;
        bj.c cVar = bj.c.TELEMETRY_NETWORK_MONITORING_RATE;
        int iD = dVar.d(cVar, -1);
        if (iD == -1) {
            iD = Random.Default.nextInt(100);
            this.b.j(cVar, iD);
        }
        if (iD < 0 || iD >= 11) {
            return;
        }
        ((aj.c) this.g.getValue()).f("Start collecting Network Metrics");
        this.e = kotlinx.coroutines.i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(null), 3, (Object) null);
        this.f = true;
    }

    public r1(e2 e2Var, bj.d dVar) {
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(e2Var, "networkMetricProvider");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(l0VarB, "dispatcher");
        this.a = e2Var;
        this.b = dVar;
        this.c = new LinkedHashMap();
        this.d = kotlinx.coroutines.q0.a(l0VarB);
        this.g = LazyKt.lazy(g1.a);
    }

    @Override // yj.g9
    public final Object a(ContinuationImpl continuationImpl) {
        if (this.f) {
            kotlinx.coroutines.f2 f2Var = this.e;
            if (f2Var != null) {
                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            this.f = false;
            ((aj.c) this.g.getValue()).f("Stop collecting Network Metrics");
        }
        return Unit.INSTANCE;
    }

    @Override // yj.g9
    public final Object b(Continuation<? super JSONObject> continuation) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.a.getClass();
        LinkedHashMap linkedHashMap = this.c;
        Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        JSONObject jSONObjectPut = jSONObject.put("network", new JSONObject(linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(network…ct(storage as Map<*, *>))");
        return jSONObjectPut;
    }

    public static void c(Map map, String str, long j) {
        if (j <= 0) {
            return;
        }
        Long l = (Long) map.get(str);
        map.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + j));
    }
}
