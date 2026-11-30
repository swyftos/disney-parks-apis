package ak;

import java.util.Iterator;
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
import org.json.JSONObject;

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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
        C0005a c0005a;
        if (continuation instanceof C0005a) {
            c0005a = (C0005a) continuation;
            int i = c0005a.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0005a.r = i - Integer.MIN_VALUE;
            } else {
                c0005a = new C0005a((ContinuationImpl) continuation);
            }
        } else {
            c0005a = new C0005a((ContinuationImpl) continuation);
        }
        Object objB = c0005a.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0005a.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (this.d) {
                c0005a.o = this;
                c0005a.r = 1;
                if (a(c0005a) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = c0005a.o;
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
        c0005a.o = null;
        c0005a.r = 2;
        objB = obVar.b(c0005a);
    }
}
