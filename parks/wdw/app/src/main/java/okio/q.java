package okio;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/u;", "", "a", "(Landroidx/lifecycle/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/d0;", "observer", "b", "(Landroidx/lifecycle/u;Landroidx/lifecycle/d0;)V", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nlifecycles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 lifecycles.kt\ncoil3/util/LifecyclesKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n426#2,11:42\n1#3:53\n*S KotlinDebug\n*F\n+ 1 lifecycles.kt\ncoil3/util/LifecyclesKt\n*L\n21#1:42,11\n*E\n"})
public final class q {

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.util.LifecyclesKt", f = "lifecycles.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {42}, m = "awaitStarted", n = {"$this$awaitStarted", "observer", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "L$1", "I$0"})
    static final class a extends ContinuationImpl {
        Object o;
        Object p;
        int q;
        /* synthetic */ Object r;
        int s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.r = obj;
            this.s |= Integer.MIN_VALUE;
            return q.a(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dc/q$b", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/e0;", "owner", "", "onStart", "(Landroidx/lifecycle/e0;)V", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class b implements DefaultLifecycleObserver {
        final /* synthetic */ n<Unit> a;

        b(n<? super Unit> nVar) {
            this.a = nVar;
        }

        public void onStart(e0 owner) {
            n<Unit> nVar = this.a;
            Result.Companion companion = Result.Companion;
            nVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object a(@NotNull u uVar, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        u uVar2;
        Ref.ObjectRef objectRef;
        Throwable th;
        d0 d0Var;
        d0 d0Var2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aVar.p;
            uVar2 = (u) aVar.o;
            try {
                ResultKt.throwOnFailure(obj);
                d0Var2 = (d0) objectRef.element;
                if (d0Var2 != null) {
                    uVar2.d(d0Var2);
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                d0Var = (d0) objectRef.element;
                if (d0Var != null) {
                    uVar2.d(d0Var);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        if (uVar.b().isAtLeast(u.b.STARTED)) {
            return Unit.INSTANCE;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            aVar.o = uVar;
            aVar.p = objectRef2;
            aVar.q = 0;
            aVar.s = 1;
            p pVar = new p(IntrinsicsKt.intercepted(aVar), 1);
            pVar.C();
            d0 bVar = new b(pVar);
            objectRef2.element = bVar;
            Intrinsics.checkNotNull(bVar);
            uVar.a(bVar);
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(aVar);
            }
            if (objU == coroutine_suspended) {
                return coroutine_suspended;
            }
            uVar2 = uVar;
            objectRef = objectRef2;
            d0Var2 = (d0) objectRef.element;
            if (d0Var2 != null) {
                uVar2.d(d0Var2);
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            uVar2 = uVar;
            objectRef = objectRef2;
            th = th3;
            d0Var = (d0) objectRef.element;
            if (d0Var != null) {
                uVar2.d(d0Var);
            }
            throw th;
        }
    }

    public static final void b(@NotNull u uVar, @NotNull d0 d0Var) {
        uVar.d(d0Var);
        uVar.a(d0Var);
    }
}
