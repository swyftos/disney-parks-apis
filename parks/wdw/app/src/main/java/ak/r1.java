package ak;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class r1 implements g9 {

    @NotNull
    public final e2 a;

    @NotNull
    public final dj.d b;

    @NotNull
    public final LinkedHashMap c;

    @NotNull
    public final kotlinx.coroutines.p0 d;

    @Nullable
    public kotlinx.coroutines.f2 e;
    public boolean f;

    @NotNull
    public final Lazy g;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.NetworkAgent$start$1", f = "NetworkAgent.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        /* JADX INFO: renamed from: ak.r1$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0013a extends AdaptedFunctionReference implements Function2<z2, Continuation<? super Unit>, Object>, SuspendFunction {
            public C0013a(Object obj) {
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

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return r1.this.new a(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return r1.this.new a((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r1 r1Var = r1.this;
                po0.i iVarU = po0.k.U(r1Var.a.a, new C0013a(r1Var));
                this.o = 1;
                if (po0.k.k(iVarU, this) == coroutine_suspended) {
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

    @Override // ak.g9
    @NotNull
    public final int a() {
        return this.f ? 1 : 2;
    }

    @Override // ak.g9
    @NotNull
    public final cc b() {
        return cc.NETWORK;
    }

    @Override // ak.g9
    public final void c() {
        if (this.f) {
            this.c.clear();
        }
    }

    @Override // ak.g9
    public final void start() {
        if (this.f || !zi.c.a(pi.a.INSTANCE.a(), "telemetry_network")) {
            return;
        }
        dj.d dVar = this.b;
        dj.c cVar = dj.c.TELEMETRY_NETWORK_MONITORING_RATE;
        int iD = dVar.d(cVar, -1);
        if (iD == -1) {
            iD = Random.Default.nextInt(100);
            this.b.j(cVar, iD);
        }
        if (iD < 0 || iD >= 11) {
            return;
        }
        ((cj.c) this.g.getValue()).f("Start collecting Network Metrics");
        this.e = kotlinx.coroutines.i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(null), 3, (Object) null);
        this.f = true;
    }

    public r1(e2 e2Var, dj.d dVar) {
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(e2Var, "networkMetricProvider");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(l0VarB, "dispatcher");
        this.a = e2Var;
        this.b = dVar;
        this.c = new LinkedHashMap();
        this.d = kotlinx.coroutines.q0.a(l0VarB);
        this.g = LazyKt.lazy(g1.l);
    }

    @Override // ak.g9
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        if (this.f) {
            kotlinx.coroutines.f2 f2Var = this.e;
            if (f2Var != null) {
                kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            this.f = false;
            ((cj.c) this.g.getValue()).f("Stop collecting Network Metrics");
        }
        return Unit.INSTANCE;
    }

    @Override // ak.g9
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) throws JSONException {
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
