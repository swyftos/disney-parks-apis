package p003d;

import androidx.p000activity.BackEventCompat;
import e.a;
import java.util.concurrent.CancellationException;
import kn0.g;
import kn0.j;
import kn0.y;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014RS\u0010!\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u00100\u001a\u00020(2\u0006\u0010,\u001a\u00020(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b)\u0010/¨\u00061"}, d2 = {"Ld/q;", "Le/a;", "Lkotlinx/coroutines/p0;", "scope", "Ld/y;", "info", "<init>", "(Lkotlinx/coroutines/p0;Ld/y;)V", "", "k", "()V", "Landroidx/activity/e;", "event", "g", "(Landroidx/activity/e;)V", "f", "e", "d", "Lkotlinx/coroutines/p0;", "getScope", "()Lkotlinx/coroutines/p0;", "Lkotlin/Function2;", "Lln0/i;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "j", "()Lkotlin/jvm/functions/Function2;", "l", "(Lkotlin/jvm/functions/Function2;)V", "currentOnBack", "Lkn0/g;", "Lkn0/g;", "activeChannel", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/f2;", "activeJob", "", "h", "Z", "isPredictiveBack", "value", "c", "()Z", "(Z)V", "isBackEnabled", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p0 scope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Function2<? super ln0.i<BackEventCompat>, ? super Continuation<? super Unit>, ? extends Object> currentOnBack;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private g<BackEventCompat> activeChannel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private f2 activeJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isPredictiveBack;

    /* JADX INFO: renamed from: d.q$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lln0/i;", "Landroidx/activity/e;", "it", "", "<anonymous>", "(Lln0/i;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.activity.compose.ComposePredictiveBackHandler$currentOnBack$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<ln0.i<? extends BackEventCompat>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f11630j;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ln0.i<BackEventCompat> iVar, Continuation<? super Unit> continuation) {
            return create(iVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11630j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1", f = "PredictiveBackHandler.kt", i = {0}, l = {231}, m = "invokeSuspend", n = {"completed"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/ComposePredictiveBackHandler$launchNewGesture$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1#2:282\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f11631j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11632k;

        /* JADX INFO: renamed from: d.q$b$a, reason: from Kotlin metadata */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lln0/j;", "Landroidx/activity/e;", "", "it", "", "<anonymous>", "(Lln0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class j extends SuspendLambda implements Function3<ln0.j<? super BackEventCompat>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f11634j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Ref.BooleanRef f11635k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            j(Ref.BooleanRef booleanRef, Continuation<? super j> continuation) {
                super(3, continuation);
                this.f11635k = booleanRef;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ln0.j<? super BackEventCompat> jVar, Throwable th, Continuation<? super Unit> continuation) {
                return new j(this.f11635k, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11634j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f11635k.element = true;
                return Unit.INSTANCE;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11632k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (q.this.c()) {
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    Function2<ln0.i<BackEventCompat>, Continuation<? super Unit>, Object> function2J = q.this.j();
                    g gVar = q.this.activeChannel;
                    Intrinsics.checkNotNull(gVar);
                    ln0.i iVarS = k.S(k.r(gVar), new j(booleanRef2, null));
                    this.f11631j = booleanRef2;
                    this.f11632k = 1;
                    if (function2J.invoke(iVarS, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef = booleanRef2;
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.f11631j;
            ResultKt.throwOnFailure(obj);
            if (!booleanRef.element) {
                throw new IllegalStateException("You must collect the progress flow");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public q(p0 p0Var, PredictiveBackHandlerInfo predictiveBackHandlerInfo) {
        super(predictiveBackHandlerInfo);
        this.scope = p0Var;
        this.currentOnBack = new i(null);
    }

    private final void k() {
        this.activeChannel = j.b(-2, kn0.a.SUSPEND, (Function1) null, 4, (Object) null);
        this.activeJob = kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new b(null), 3, (Object) null);
    }

    @Override // e.a
    public boolean c() {
        return super.c();
    }

    @Override // e.a
    public void d() {
        g<BackEventCompat> gVar = this.activeChannel;
        if (gVar != null) {
            gVar.cancel(new CancellationException("onBack cancelled"));
        }
        f2 f2Var = this.activeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.activeChannel = null;
        this.activeJob = null;
        this.isPredictiveBack = false;
    }

    @Override // e.a
    public void e() {
        if (this.activeChannel != null && !this.isPredictiveBack) {
            d();
        }
        if (this.activeChannel == null) {
            this.isPredictiveBack = false;
            k();
        }
        g<BackEventCompat> gVar = this.activeChannel;
        if (gVar != null) {
            y.a.a(gVar, (Throwable) null, 1, (Object) null);
        }
        this.isPredictiveBack = false;
    }

    @Override // e.a
    public void f(BackEventCompat event) {
        g<BackEventCompat> gVar = this.activeChannel;
        if (gVar != null) {
            kn0.k.b(gVar.d(event));
        }
    }

    @Override // e.a
    public void g(BackEventCompat event) {
        d();
        if (c()) {
            this.isPredictiveBack = true;
            k();
        }
    }

    @Override // e.a
    public void h(boolean z6) {
        f2 f2Var;
        if (!z6 && super.c() && (f2Var = this.activeJob) != null && !f2Var.isActive()) {
            d();
        }
        super.h(z6);
    }

    public final Function2<ln0.i<BackEventCompat>, Continuation<? super Unit>, Object> j() {
        return this.currentOnBack;
    }

    public final void l(Function2<? super ln0.i<BackEventCompat>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.currentOnBack = function2;
    }
}
