package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nAppLifeCycleAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppLifeCycleAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/AppLifeCycleAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n1855#3,2:93\n*S KotlinDebug\n*F\n+ 1 AppLifeCycleAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/AppLifeCycleAgent\n*L\n56#1:93,2\n*E\n"})
public final class a implements g9 {
    public final p0 a;
    public final ob b;
    public final kotlinx.coroutines.p0 c;
    public boolean d;

    /* JADX INFO: renamed from: yj.a$a, reason: collision with other inner class name */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent", f = "AppLifeCycleAgent.kt", i = {0}, l = {53, 55}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class C0314a extends ContinuationImpl {
        public a j;
        public /* synthetic */ Object k;
        public int m;

        public C0314a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= LinearLayoutManager.INVALID_OFFSET;
            return a.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent$reset$1", f = "AppLifeCycleAgent.kt", i = {}, l = {BmTrackAnimation.TRACK_BACKWARD}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public int j;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return a.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ob obVar = a.this.b;
                this.j = 1;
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

    @Override // yj.g9
    public final int a() {
        return this.d ? 1 : 2;
    }

    @Override // yj.g9
    public final cc b() {
        return cc.APP_EVENT;
    }

    @Override // yj.g9
    public final void c() {
        kotlinx.coroutines.i.d(this.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
    }

    @Override // yj.g9
    public final void start() {
        if (this.d || !xi.c.a(ni.a.INSTANCE.a(), "telemetry_lifecycle")) {
            return;
        }
        this.d = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // yj.g9
    public final Object a(ContinuationImpl continuationImpl) {
        u uVar;
        Object objA;
        if (continuationImpl instanceof u) {
            uVar = (u) continuationImpl;
            int i = uVar.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                uVar.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                uVar = new u(this, continuationImpl);
            }
        } else {
            uVar = new u(this, continuationImpl);
        }
        Object obj = uVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = uVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.d) {
                p0 p0Var = this.a;
                List list = CollectionsKt.toList(p0Var.b.values());
                p0Var.b.clear();
                uVar.j = this;
                uVar.m = 1;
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
        this = uVar.j;
        ResultKt.throwOnFailure(obj);
        this.d = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r6 == r1) goto L23;
     */
    @Override // yj.g9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Continuation<? super JSONObject> continuation) {
        C0314a c0314a;
        if (continuation instanceof C0314a) {
            c0314a = (C0314a) continuation;
            int i = c0314a.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                c0314a.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                c0314a = new C0314a((ContinuationImpl) continuation);
            }
        } else {
            c0314a = new C0314a((ContinuationImpl) continuation);
        }
        Object objB = c0314a.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0314a.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (this.d) {
                c0314a.j = this;
                c0314a.m = 1;
                if (a(c0314a) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = c0314a.j;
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
        c0314a.j = null;
        c0314a.m = 2;
        objB = obVar.b(c0314a);
    }
}
