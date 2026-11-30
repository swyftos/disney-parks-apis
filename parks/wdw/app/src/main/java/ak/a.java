package ak;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nAppLifeCycleAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppLifeCycleAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/AppLifeCycleAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n1855#3,2:93\n*S KotlinDebug\n*F\n+ 1 AppLifeCycleAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/AppLifeCycleAgent\n*L\n56#1:93,2\n*E\n"})
public final class a implements g9 {

    @NotNull
    public final p0 a;

    @NotNull
    public final ob b;

    @NotNull
    public final kotlinx.coroutines.p0 c;
    public boolean d;

    /* JADX INFO: renamed from: ak.a$a, reason: collision with other inner class name */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent", f = "AppLifeCycleAgent.kt", i = {0}, l = {53, 55}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class C0005a extends ContinuationImpl {
        public a o;
        public /* synthetic */ Object p;
        public int r;

        public C0005a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return a.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent$reset$1", f = "AppLifeCycleAgent.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int o;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return a.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ob obVar = a.this.b;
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

    public a(p0 p0Var, ob obVar) {
        kotlinx.coroutines.l0 l0VarB = kotlinx.coroutines.g1.b();
        Intrinsics.checkNotNullParameter(p0Var, "appEventCollector");
        Intrinsics.checkNotNullParameter(obVar, "eventStorage");
        Intrinsics.checkNotNullParameter(l0VarB, "dispatcher");
        this.a = p0Var;
        this.b = obVar;
        this.c = kotlinx.coroutines.q0.a(l0VarB);
    }

    @Override // ak.g9
    @NotNull
    public final int a() {
        return this.d ? 1 : 2;
    }

    @Override // ak.g9
    @NotNull
    public final cc b() {
        return cc.APP_EVENT;
    }

    @Override // ak.g9
    public final void c() {
        kotlinx.coroutines.i.d(this.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    @Override // ak.g9
    public final void start() {
        if (this.d || !zi.c.a(pi.a.INSTANCE.a(), "telemetry_lifecycle")) {
            return;
        }
        this.d = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g9
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        u uVar;
        Object objA;
        if (continuationImpl instanceof u) {
            uVar = (u) continuationImpl;
            int i = uVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                uVar.r = i - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, continuationImpl);
            }
        } else {
            uVar = new u(this, continuationImpl);
        }
        Object obj = uVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = uVar.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.d) {
                p0 p0Var = this.a;
                List list = CollectionsKt.toList(p0Var.b.values());
                p0Var.b.clear();
                uVar.o = this;
                uVar.r = 1;
                if (list.isEmpty() || (objA = this.b.a(list, uVar)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = uVar.o;
        ResultKt.throwOnFailure(obj);
        this.d = false;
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
            boolean r0 = r6 instanceof ak.a.C0005a
            if (r0 == 0) goto L13
            r0 = r6
            ak.a$a r0 = (ak.a.C0005a) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L1a
        L13:
            ak.a$a r0 = new ak.a$a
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
            ak.a r5 = r0.o
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.d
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
        throw new UnsupportedOperationException("Method not decompiled: ak.a.b(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
