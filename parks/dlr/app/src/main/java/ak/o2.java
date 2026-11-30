package ak;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nPublicUsageAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublicUsageAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/PublicUsageAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1#2:133\n1855#3,2:134\n*S KotlinDebug\n*F\n+ 1 PublicUsageAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/PublicUsageAgent\n*L\n72#1:134,2\n*E\n"})
public final class o2 implements g9 {

    @NotNull
    public final ea a;

    @NotNull
    public final ob b;

    @NotNull
    public final dj.d c;

    @NotNull
    public final kotlinx.coroutines.p0 d;

    @Nullable
    public kotlinx.coroutines.f2 e;

    @NotNull
    public final LinkedHashMap f;
    public boolean g;

    @NotNull
    public final cc h;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent", f = "PublicUsageAgent.kt", i = {0}, l = {69, 71}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public o2 o;
        public /* synthetic */ Object p;
        public int r;

        public a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return o2.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent$reset$1", f = "PublicUsageAgent.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return o2.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return o2.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ob obVar = o2.this.b;
                this.o = 1;
                if (obVar.c() == coroutine_suspended) {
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

    public /* synthetic */ class c extends AdaptedFunctionReference implements Function2<com.contentsquare.android.internal.core.telemetry.event.a, Continuation<? super Unit>, Object>, SuspendFunction {
        public c(o2 o2Var) {
            super(2, o2Var, o2.class, "store", "store(Lcom/contentsquare/android/internal/core/telemetry/event/TelemetryEvent;)V", 4);
        }

        public final Object invoke(Object obj, Object obj2) {
            com.contentsquare.android.internal.core.telemetry.event.a aVar = (com.contentsquare.android.internal.core.telemetry.event.a) obj;
            o2 o2Var = (o2) ((AdaptedFunctionReference) this).receiver;
            com.contentsquare.android.internal.core.telemetry.event.a aVar2 = (com.contentsquare.android.internal.core.telemetry.event.a) o2Var.f.get(aVar.getKey());
            if (aVar2 != null) {
                o2Var.f.put(aVar.getKey(), aVar2.b(aVar));
            } else {
                o2Var.f.put(aVar.getKey(), aVar);
            }
            return Unit.INSTANCE;
        }
    }

    public o2() {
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
        return this.h;
    }

    @Override // ak.g9
    public final void c() {
        this.f.clear();
        kotlinx.coroutines.i.d(this.d, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    @Override // ak.g9
    public final void start() {
        if (this.g || !zi.c.a(pi.a.INSTANCE.a(), "telemetry_public_usage")) {
            return;
        }
        dj.d dVar = this.c;
        dj.c cVar = dj.c.TELEMETRY_PUBLIC_USAGE_RATE;
        int iD = dVar.d(cVar, -1);
        if (iD == -1) {
            iD = Random.Default.nextInt(100);
            this.c.j(cVar, iD);
        }
        if (iD < 0 || iD >= 11) {
            return;
        }
        this.e = zm0.k.P(zm0.k.U(this.a.b, new c(this)), this.d);
        this.g = true;
    }

    public o2(ea eaVar, ob obVar, dj.d dVar) {
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(eaVar, "eventCollector");
        Intrinsics.checkNotNullParameter(obVar, "eventStorage");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(l0VarB, "dispatcher");
        this.a = eaVar;
        this.b = obVar;
        this.c = dVar;
        this.d = kotlinx.coroutines.q0.a(l0VarB);
        this.f = new LinkedHashMap();
        this.h = cc.API_USAGE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g9
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        a3 a3Var;
        if (continuationImpl instanceof a3) {
            a3Var = (a3) continuationImpl;
            int i = a3Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                a3Var.r = i - Integer.MIN_VALUE;
            } else {
                a3Var = new a3(this, continuationImpl);
            }
        } else {
            a3Var = new a3(this, continuationImpl);
        }
        Object obj = a3Var.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = a3Var.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.g) {
                kotlinx.coroutines.f2 f2Var = this.e;
                if (f2Var != null) {
                    kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                a3Var.o = this;
                a3Var.r = 1;
                if (c(a3Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = a3Var.o;
        ResultKt.throwOnFailure(obj);
        this.g = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r6 == r1) goto L23;
     */
    @Override // ak.g9
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.r = i - Integer.MIN_VALUE;
            } else {
                aVar = new a((ContinuationImpl) continuation);
            }
        } else {
            aVar = new a((ContinuationImpl) continuation);
        }
        Object objB = aVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (this.g) {
                aVar.o = this;
                aVar.r = 1;
                if (a(aVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = aVar.o;
            ResultKt.throwOnFailure(objB);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = ((List) objB).iterator();
        while (it.hasNext()) {
            ((com.contentsquare.android.internal.core.telemetry.event.a) it.next()).a(jSONObject);
        }
        return jSONObject;
        ob obVar = this.b;
        aVar.o = null;
        aVar.r = 2;
        objB = obVar.b(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        r3 r3Var;
        if (continuationImpl instanceof r3) {
            r3Var = (r3) continuationImpl;
            int i = r3Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                r3Var.r = i - Integer.MIN_VALUE;
            } else {
                r3Var = new r3(this, continuationImpl);
            }
        } else {
            r3Var = new r3(this, continuationImpl);
        }
        Object obj = r3Var.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = r3Var.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f.isEmpty()) {
                return Unit.INSTANCE;
            }
            ob obVar = this.b;
            List list = CollectionsKt.toList(this.f.values());
            r3Var.o = this;
            r3Var.r = 1;
            if (obVar.a(list, r3Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = r3Var.o;
            ResultKt.throwOnFailure(obj);
        }
        this.f.clear();
        return Unit.INSTANCE;
    }
}
