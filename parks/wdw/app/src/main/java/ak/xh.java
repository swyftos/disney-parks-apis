package ak;

import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class xh implements g9 {

    @NotNull
    public final wj<Float> a;

    @NotNull
    public final bi b;

    @NotNull
    public final kotlinx.coroutines.p0 c;

    @Nullable
    public kotlinx.coroutines.f2 d;

    @NotNull
    public final ArrayList e;

    @NotNull
    public final Lazy f;
    public boolean g;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent", f = "PerformanceAgent.kt", i = {0, 1}, l = {72, 74}, m = "collect", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class a extends ContinuationImpl {
        public xh o;
        public JSONObject p;
        public String q;
        public /* synthetic */ Object r;
        public int t;

        public a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return xh.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent$reset$1", f = "PerformanceAgent.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return xh.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return xh.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bi biVar = xh.this.b;
                this.o = 1;
                if (biVar.c() == coroutine_suspended) {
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

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PerformanceAgent$start$1", f = "PerformanceAgent.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public /* synthetic */ class a extends AdaptedFunctionReference implements Function2<Float, Continuation<? super Unit>, Object>, SuspendFunction {
            public a(Object obj) {
                super(2, obj, xh.class, "store", "store(F)V", 4);
            }

            public final Object invoke(Object obj, Object obj2) {
                float fFloatValue = ((Number) obj).floatValue();
                xh xhVar = (xh) ((AdaptedFunctionReference) this).receiver;
                if (fFloatValue == 0.0f) {
                    xhVar.getClass();
                } else if (xhVar.e.size() < 300) {
                    xhVar.e.add(Float.valueOf(fFloatValue));
                } else {
                    xhVar.e.set(Random.Default.nextInt(xhVar.e.size() - 1), Float.valueOf(fFloatValue));
                }
                return Unit.INSTANCE;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return xh.this.new c(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return xh.this.new c((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.i iVarU = po0.k.U(xh.this.a.a(), new a(xh.this));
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

    public xh() {
        throw null;
    }

    @Override // ak.g9
    @NotNull
    public final int a() {
        return this.g ? 1 : 2;
    }

    @Override // ak.g9
    @NotNull
    public final cc b() {
        return cc.PERFORMANCE;
    }

    @Override // ak.g9
    public final void c() {
        this.e.clear();
        kotlinx.coroutines.i.d(this.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    @Override // ak.g9
    public final void start() {
        if (this.g) {
            return;
        }
        ((cj.c) this.f.getValue()).f("Start collecting " + this.a.getName() + " usage");
        this.d = kotlinx.coroutines.i.d(this.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(null), 3, (Object) null);
        this.g = true;
    }

    public xh(wj wjVar, bi biVar) {
        kotlinx.coroutines.l0 l0VarA = kotlinx.coroutines.g1.a();
        Intrinsics.checkNotNullParameter(l0VarA, "dispatcher");
        Intrinsics.checkNotNullParameter(wjVar, "performanceCollector");
        Intrinsics.checkNotNullParameter(biVar, "storage");
        this.a = wjVar;
        this.b = biVar;
        this.c = kotlinx.coroutines.q0.a(l0VarA);
        this.e = new ArrayList();
        this.f = LazyKt.lazy(ii.l);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g9
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        vi viVar;
        if (continuationImpl instanceof vi) {
            viVar = (vi) continuationImpl;
            int i = viVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                viVar.r = i - Integer.MIN_VALUE;
            } else {
                viVar = new vi(this, continuationImpl);
            }
        } else {
            viVar = new vi(this, continuationImpl);
        }
        Object obj = viVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = viVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.g) {
                kotlinx.coroutines.f2 f2Var = this.d;
                if (f2Var != null) {
                    kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                viVar.o = this;
                viVar.r = 1;
                if (c(viVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = viVar.o;
        ResultKt.throwOnFailure(obj);
        this.g = false;
        ((cj.c) this.f.getValue()).f("Stop collecting " + this.a.getName() + " usage");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g9
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) throws JSONException {
        a aVar;
        JSONObject jSONObject;
        xh xhVar;
        String str;
        StatisticRecord statisticRecord;
        JSONObject jSONObject2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.t = i - Integer.MIN_VALUE;
            } else {
                aVar = new a((ContinuationImpl) continuation);
            }
        } else {
            aVar = new a((ContinuationImpl) continuation);
        }
        Object obj = aVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.t;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.g) {
                aVar.o = this;
                aVar.t = 1;
                if (a(aVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = aVar.o;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = aVar.q;
            jSONObject = aVar.p;
            xhVar = aVar.o;
            ResultKt.throwOnFailure(obj);
        }
        statisticRecord = (StatisticRecord) obj;
        if (statisticRecord != null) {
            jSONObject2 = new JSONObject();
            jSONObject2.put("median", statisticRecord.a);
            jSONObject2.put("min", Float.valueOf(statisticRecord.b));
            jSONObject2.put("p10", Float.valueOf(statisticRecord.c));
            jSONObject2.put("count", statisticRecord.d);
            jSONObject2.put("avg", statisticRecord.e);
            jSONObject2.put("p90", Float.valueOf(statisticRecord.f));
            jSONObject2.put("max", Float.valueOf(statisticRecord.g));
        } else {
            jSONObject2 = null;
        }
        JSONObject jSONObjectPut = jSONObject.put(str, jSONObject2);
        ((cj.c) xhVar.f.getValue()).f(xhVar.a.getName() + " insight collected : " + jSONObjectPut);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "collected");
        return jSONObjectPut;
        JSONObject jSONObject3 = new JSONObject();
        String name = this.a.getName();
        bi biVar = this.b;
        aVar.o = this;
        aVar.p = jSONObject3;
        aVar.q = name;
        aVar.t = 2;
        Object objB = biVar.b(aVar);
        if (objB != coroutine_suspended) {
            jSONObject = jSONObject3;
            obj = objB;
            xhVar = this;
            str = name;
            statisticRecord = (StatisticRecord) obj;
            if (statisticRecord != null) {
                jSONObject2 = new JSONObject();
                jSONObject2.put("median", statisticRecord.a);
                jSONObject2.put("min", Float.valueOf(statisticRecord.b));
                jSONObject2.put("p10", Float.valueOf(statisticRecord.c));
                jSONObject2.put("count", statisticRecord.d);
                jSONObject2.put("avg", statisticRecord.e);
                jSONObject2.put("p90", Float.valueOf(statisticRecord.f));
                jSONObject2.put("max", Float.valueOf(statisticRecord.g));
            } else {
                jSONObject2 = null;
            }
            JSONObject jSONObjectPut2 = jSONObject.put(str, jSONObject2);
            ((cj.c) xhVar.f.getValue()).f(xhVar.a.getName() + " insight collected : " + jSONObjectPut2);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "collected");
            return jSONObjectPut2;
        }
        return coroutine_suspended;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public final java.lang.Object c(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r35v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */
}
