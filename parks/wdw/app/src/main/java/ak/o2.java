package ak;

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
        this.e = po0.k.P(po0.k.U(this.a.b, new c(this)), this.d);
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
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super org.json.JSONObject> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ak.o2.a
            if (r0 == 0) goto L13
            r0 = r6
            ak.o2$a r0 = (ak.o2.a) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L1a
        L13:
            ak.o2$a r0 = new ak.o2$a
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            ak.o2 r5 = r0.o
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.g
            if (r6 == 0) goto L4e
            r0.o = r5
            r0.r = r4
            java.lang.Object r6 = r5.a(r0)
            if (r6 != r1) goto L4e
            goto L5b
        L4e:
            ak.ob r5 = r5.b
            r6 = 0
            r0.o = r6
            r0.r = r3
            java.lang.Object r6 = r5.b(r0)
            if (r6 != r1) goto L5c
        L5b:
            return r1
        L5c:
            java.util.List r6 = (java.util.List) r6
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.util.Iterator r6 = r6.iterator()
        L67:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r6.next()
            com.contentsquare.android.internal.core.telemetry.event.a r0 = (com.contentsquare.android.internal.core.telemetry.event.a) r0
            r0.a(r5)
            goto L67
        L77:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.o2.b(kotlin.coroutines.Continuation):java.lang.Object");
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
