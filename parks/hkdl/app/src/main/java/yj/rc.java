package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nAnalyticsPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,227:1\n21#2:228\n23#2:232\n53#2:233\n55#2:237\n53#2:238\n55#2:242\n53#2:243\n55#2:247\n53#2:248\n55#2:252\n50#3:229\n55#3:231\n50#3:234\n55#3:236\n50#3:239\n55#3:241\n50#3:244\n55#3:246\n50#3:249\n55#3:251\n107#4:230\n107#4:235\n107#4:240\n107#4:245\n107#4:250\n*S KotlinDebug\n*F\n+ 1 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n73#1:228\n73#1:232\n74#1:233\n74#1:237\n76#1:238\n76#1:242\n78#1:243\n78#1:247\n81#1:248\n81#1:252\n73#1:229\n73#1:231\n74#1:234\n74#1:236\n76#1:239\n76#1:241\n78#1:244\n78#1:246\n81#1:249\n81#1:251\n73#1:230\n74#1:235\n76#1:240\n78#1:245\n81#1:250\n*E\n"})
public final class rc implements pi.b {
    public final oe a;
    public final aj.c b;
    public final kotlinx.coroutines.p0 c;
    public final kn0.g<ri.a.AbstractC0243a<?>> d;
    public final ln0.i<JSONObject> e;
    public final ln0.c0<JSONObject> f;
    public kotlinx.coroutines.f2 g;
    public pi.d h;
    public boolean i;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$emitActionEventBuilder$1", f = "AnalyticsPipeline.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ ri.a.AbstractC0243a<?> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ri.a.AbstractC0243a<?> abstractC0243a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = abstractC0243a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return rc.this.new a(this.l, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return rc.this.new a(this.l, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g<ri.a.AbstractC0243a<?>> gVar = rc.this.d;
                ri.a.AbstractC0243a<?> abstractC0243a = this.l;
                this.j = 1;
                if (gVar.o(abstractC0243a, this) == coroutine_suspended) {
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
    public rc(oe oeVar) {
        Intrinsics.checkNotNullParameter(oeVar, "trackingState");
        kotlinx.coroutines.l0 l0VarLimitedParallelism = kotlinx.coroutines.g1.a().limitedParallelism(1);
        Intrinsics.checkNotNullParameter(oeVar, "trackingState");
        Intrinsics.checkNotNullParameter(l0VarLimitedParallelism, "coroutineDispatcher");
        this.a = oeVar;
        this.b = new aj.c("AnalyticsPipeline");
        kotlinx.coroutines.p0 p0VarA = kotlinx.coroutines.q0.a(kotlinx.coroutines.b3.b((kotlinx.coroutines.f2) null, 1, (Object) null).plus(l0VarLimitedParallelism));
        this.c = p0VarA;
        kn0.g<ri.a.AbstractC0243a<?>> gVarB = kn0.j.b(Integer.MAX_VALUE, (kn0.a) null, (Function1) null, 6, (Object) null);
        this.d = gVarB;
        this.e = ln0.k.A(new ig(ln0.k.N(ln0.k.A(new uf(ln0.k.A(new hf(ln0.k.A(new ue(new fe(ln0.k.W(gVarB), this), this)), this)), this)), kotlinx.coroutines.g1.c().getImmediate()), this));
        this.f = ln0.j0.b(0, 0, (kn0.a) null, 7, (Object) null);
        this.i = true;
        kotlinx.coroutines.i.d(p0VarA, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new pc(this, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(rc rcVar, ri.a aVar, ContinuationImpl continuationImpl) {
        eh ehVar;
        rcVar.getClass();
        if (continuationImpl instanceof eh) {
            ehVar = (eh) continuationImpl;
            int i = ehVar.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                ehVar.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                ehVar = new eh(rcVar, continuationImpl);
            }
        } else {
            ehVar = new eh(rcVar, continuationImpl);
        }
        Object objA = ehVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ehVar.m;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                pi.d dVar = rcVar.h;
                if (dVar == null) {
                    return null;
                }
                ehVar.j = rcVar;
                ehVar.m = 1;
                objA = dVar.a(aVar, ehVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rcVar = ehVar.j;
                ResultKt.throwOnFailure(objA);
            }
            return (ri.a) objA;
        } catch (Throwable th2) {
            rcVar.b.i(th2, "Pipeline processing of an action event builder failed!");
            return null;
        }
    }

    @Override // pi.b
    public final void a(pi.d dVar) {
        this.h = dVar;
    }

    @Override // pi.b
    public final void b(ri.a.AbstractC0243a<?> abstractC0243a) {
        Intrinsics.checkNotNullParameter(abstractC0243a, "builder");
        kotlinx.coroutines.i.d(this.c, abstractC0243a.getEventAction() == -2 ? kotlinx.coroutines.g1.c() : kotlinx.coroutines.g1.c().getImmediate(), (kotlinx.coroutines.r0) null, new a(abstractC0243a, null), 2, (Object) null);
    }
}
