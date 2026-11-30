package ak;

import androidx.preference.Preference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nAnalyticsPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,227:1\n21#2:228\n23#2:232\n53#2:233\n55#2:237\n53#2:238\n55#2:242\n53#2:243\n55#2:247\n53#2:248\n55#2:252\n50#3:229\n55#3:231\n50#3:234\n55#3:236\n50#3:239\n55#3:241\n50#3:244\n55#3:246\n50#3:249\n55#3:251\n107#4:230\n107#4:235\n107#4:240\n107#4:245\n107#4:250\n*S KotlinDebug\n*F\n+ 1 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n73#1:228\n73#1:232\n74#1:233\n74#1:237\n76#1:238\n76#1:242\n78#1:243\n78#1:247\n81#1:248\n81#1:252\n73#1:229\n73#1:231\n74#1:234\n74#1:236\n76#1:239\n76#1:241\n78#1:244\n78#1:246\n81#1:249\n81#1:251\n73#1:230\n74#1:235\n76#1:240\n78#1:245\n81#1:250\n*E\n"})
public final class rc implements ri.b {

    @NotNull
    public final oe a;

    @NotNull
    public final cj.c b;

    @NotNull
    public final kotlinx.coroutines.p0 c;

    @NotNull
    public final oo0.g<ti.a.AbstractC0313a<?>> d;

    @NotNull
    public final po0.i<JSONObject> e;

    @NotNull
    public final po0.c0<JSONObject> f;

    @Nullable
    public kotlinx.coroutines.f2 g;

    @Nullable
    public ri.d h;
    public boolean i;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$emitActionEventBuilder$1", f = "AnalyticsPipeline.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ ti.a.AbstractC0313a<?> q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ti.a.AbstractC0313a<?> abstractC0313a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = abstractC0313a;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return rc.this.new a(this.q, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return rc.this.new a(this.q, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                oo0.g<ti.a.AbstractC0313a<?>> gVar = rc.this.d;
                ti.a.AbstractC0313a<?> abstractC0313a = this.q;
                this.o = 1;
                if (gVar.r(abstractC0313a, this) == coroutine_suspended) {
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

    @JvmOverloads
    public rc(@NotNull oe oeVar) {
        Intrinsics.checkNotNullParameter(oeVar, "trackingState");
        kotlinx.coroutines.l0 l0VarLimitedParallelism = kotlinx.coroutines.g1.a().limitedParallelism(1);
        Intrinsics.checkNotNullParameter(oeVar, "trackingState");
        Intrinsics.checkNotNullParameter(l0VarLimitedParallelism, "coroutineDispatcher");
        this.a = oeVar;
        this.b = new cj.c("AnalyticsPipeline");
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(kotlinx.coroutines.b3.b((kotlinx.coroutines.f2) null, 1, (Object) null).plus(l0VarLimitedParallelism));
        this.c = p0VarA;
        oo0.g<ti.a.AbstractC0313a<?>> gVarB = oo0.j.b(Preference.DEFAULT_ORDER, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.d = gVarB;
        this.e = po0.k.A(new ig(po0.k.O(po0.k.A(new uf(po0.k.A(new hf(po0.k.A(new ue(new fe(po0.k.X(gVarB), this), this)), this)), this)), kotlinx.coroutines.g1.c().getImmediate()), this));
        this.f = po0.j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.i = true;
        kotlinx.coroutines.i.d(p0VarA, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new pc(this, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(rc rcVar, ti.a aVar, ContinuationImpl continuationImpl) {
        eh ehVar;
        rcVar.getClass();
        if (continuationImpl instanceof eh) {
            ehVar = (eh) continuationImpl;
            int i = ehVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                ehVar.r = i - Integer.MIN_VALUE;
            } else {
                ehVar = new eh(rcVar, continuationImpl);
            }
        } else {
            ehVar = new eh(rcVar, continuationImpl);
        }
        Object objB = ehVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ehVar.r;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                ri.d dVar = rcVar.h;
                if (dVar == null) {
                    return null;
                }
                ehVar.o = rcVar;
                ehVar.r = 1;
                objB = dVar.b(aVar, ehVar);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rcVar = ehVar.o;
                ResultKt.throwOnFailure(objB);
            }
            return (ti.a) objB;
        } catch (Throwable th2) {
            rcVar.b.i(th2, "Pipeline processing of an action event builder failed!");
            return null;
        }
    }

    @Override // ri.b
    public final void a(@NotNull ti.a.AbstractC0313a<?> abstractC0313a) {
        Intrinsics.checkNotNullParameter(abstractC0313a, "builder");
        kotlinx.coroutines.i.d(this.c, abstractC0313a.getEventAction() == -2 ? kotlinx.coroutines.g1.c() : kotlinx.coroutines.g1.c().getImmediate(), (kotlinx.coroutines.r0) null, new a(abstractC0313a, null), 2, (Object) null);
    }

    @Override // ri.b
    public final void b(@Nullable ri.d dVar) {
        this.h = dVar;
    }
}
