package ak;

import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTimeAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/TimeAgent\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,87:1\n215#2,2:88\n215#2,2:90\n*S KotlinDebug\n*F\n+ 1 TimeAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/TimeAgent\n*L\n63#1:88,2\n77#1:90,2\n*E\n"})
public final class mm implements g9 {

    @NotNull
    public final i a;

    @NotNull
    public final ak b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final kotlinx.coroutines.p0 d;
    public boolean e;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent", f = "TimeAgent.kt", i = {0, 0, 1, 1}, l = {60, 62}, m = "collect", n = {"this", "timeEventJson", "this", "timeEventJson"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class a extends ContinuationImpl {
        public mm o;
        public JSONObject p;
        public /* synthetic */ Object q;
        public int s;

        public a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return mm.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TimeAgent$reset$1", f = "TimeAgent.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return mm.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return mm.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ak akVar = mm.this.b;
                this.o = 1;
                if (akVar.c() == coroutine_suspended) {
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

    public mm(i iVar, ak akVar) {
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(iVar, "timeCollector");
        Intrinsics.checkNotNullParameter(akVar, "timeStorage");
        Intrinsics.checkNotNullParameter(l0VarB, "dispatcher");
        this.a = iVar;
        this.b = akVar;
        this.c = new cj.c("TimeAgent");
        this.d = kotlinx.coroutines.q0.a(l0VarB);
    }

    @Override // ak.g9
    @NotNull
    public final int a() {
        return this.e ? 1 : 2;
    }

    @Override // ak.g9
    @NotNull
    public final cc b() {
        return cc.TIME;
    }

    @Override // ak.g9
    public final void c() {
        this.a.c.clear();
        kotlinx.coroutines.i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    @Override // ak.g9
    public final void start() {
        if (this.e || !zi.c.a(pi.a.INSTANCE.a(), "telemetry_time")) {
            return;
        }
        this.e = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g9
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        xm xmVar;
        if (continuationImpl instanceof xm) {
            xmVar = (xm) continuationImpl;
            int i = xmVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmVar.r = i - Integer.MIN_VALUE;
            } else {
                xmVar = new xm(this, continuationImpl);
            }
        } else {
            xmVar = new xm(this, continuationImpl);
        }
        Object obj = xmVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = xmVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.e) {
                xmVar.o = this;
                xmVar.r = 1;
                if (c(xmVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = xmVar.o;
        ResultKt.throwOnFailure(obj);
        this.e = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g9
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
        a aVar;
        JSONObject jSONObject;
        mm mmVar;
        JSONObject jSONObject2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a((ContinuationImpl) continuation);
            }
        } else {
            aVar = new a((ContinuationImpl) continuation);
        }
        Object obj = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            jSONObject = new JSONObject();
            if (this.e) {
                aVar.o = this;
                aVar.p = jSONObject;
                aVar.s = 1;
                if (a(aVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            JSONObject jSONObject3 = aVar.p;
            mm mmVar2 = aVar.o;
            ResultKt.throwOnFailure(obj);
            jSONObject = jSONObject3;
            this = mmVar2;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject2 = aVar.p;
            mmVar = aVar.o;
            ResultKt.throwOnFailure(obj);
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            try {
                String str = (String) entry.getKey();
                StatisticRecord statisticRecord = (StatisticRecord) entry.getValue();
                statisticRecord.getClass();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("median", statisticRecord.a);
                jSONObject4.put("min", Float.valueOf(statisticRecord.b));
                jSONObject4.put("p10", Float.valueOf(statisticRecord.c));
                jSONObject4.put("count", statisticRecord.d);
                jSONObject4.put("avg", statisticRecord.e);
                jSONObject4.put("p90", Float.valueOf(statisticRecord.f));
                jSONObject4.put("max", Float.valueOf(statisticRecord.g));
                jSONObject2.put(str, jSONObject4);
            } catch (JSONException e) {
                wd.a(mmVar.c, "Failed to create Telemetry time event JSONObject", e);
            }
        }
        mmVar.c.f("Telemetry time measure collected: " + jSONObject2);
        return jSONObject2;
        ak akVar = this.b;
        aVar.o = this;
        aVar.p = jSONObject;
        aVar.s = 2;
        Object objB = akVar.b(aVar);
        if (objB != coroutine_suspended) {
            mmVar = this;
            jSONObject2 = jSONObject;
            obj = objB;
            while (r9.hasNext()) {
                String str2 = (String) entry.getKey();
                StatisticRecord statisticRecord2 = (StatisticRecord) entry.getValue();
                statisticRecord2.getClass();
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("median", statisticRecord2.a);
                jSONObject5.put("min", Float.valueOf(statisticRecord2.b));
                jSONObject5.put("p10", Float.valueOf(statisticRecord2.c));
                jSONObject5.put("count", statisticRecord2.d);
                jSONObject5.put("avg", statisticRecord2.e);
                jSONObject5.put("p90", Float.valueOf(statisticRecord2.f));
                jSONObject5.put("max", Float.valueOf(statisticRecord2.g));
                jSONObject2.put(str2, jSONObject5);
            }
            mmVar.c.f("Telemetry time measure collected: " + jSONObject2);
            return jSONObject2;
        }
        return coroutine_suspended;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v0 ??, still in use, count: 1, list:
          (r13v0 ?? I:??[OBJECT, ARRAY]) from 0x043a: MOVE (r9v5 ?? I:??[OBJECT, ARRAY]) = (r13v0 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final java.lang.Object c(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v0 ??, still in use, count: 1, list:
          (r13v0 ?? I:??[OBJECT, ARRAY]) from 0x043a: MOVE (r9v5 ?? I:??[OBJECT, ARRAY]) = (r13v0 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r38v0 ??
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
}
