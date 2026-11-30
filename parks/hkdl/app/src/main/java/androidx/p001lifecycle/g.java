package androidx.p001lifecycle;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BT\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00127\u0010\u000e\u001a3\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/lifecycle/g;", "T", "Landroidx/lifecycle/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/n0;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/lifecycle/Block;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "Landroidx/lifecycle/m0;", "source", "Lkotlinx/coroutines/i1;", "e", "(Landroidx/lifecycle/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onActive", "()V", "onInactive", "Landroidx/lifecycle/c;", "a", "Landroidx/lifecycle/c;", "blockRunner", "Landroidx/lifecycle/m;", "b", "Landroidx/lifecycle/m;", "emittedSource", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g<T> extends p0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private c<T> blockRunner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private m emittedSource;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", i = {}, l = {228}, m = "clearSource$lifecycle_livedata", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f8422j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ g<T> f8423k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f8424l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g<T> gVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f8423k = gVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f8422j = obj;
            this.f8424l |= Integer.MIN_VALUE;
            return this.f8423k.d(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", i = {0}, l = {221, 222}, m = "emitSource$lifecycle_livedata", n = {"source"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f8425j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f8426k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ g<T> f8427l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f8428m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g<T> gVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f8427l = gVar;
        }

        public final Object invokeSuspend(Object obj) {
            this.f8426k = obj;
            this.f8428m |= Integer.MIN_VALUE;
            return this.f8427l.e(null, this);
        }
    }

    public g(CoroutineContext coroutineContext, long j6, Function2<? super n0<T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        Intrinsics.checkNotNullParameter(function2, "block");
        this.blockRunner = new c<>(this, function2, j6, q0.a(g1.c().getImmediate().plus(coroutineContext).plus(b3.a(coroutineContext.get(f2.x0)))), new Function0() { // from class: androidx.lifecycle.f
            public final Object invoke() {
                return g.c(this.f8418a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(g gVar) {
        gVar.blockRunner = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f8424l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f8424l = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f8422j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f8424l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = this.emittedSource;
            if (mVar != null) {
                aVar.f8424l = 1;
                if (mVar.c(aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.emittedSource = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r7 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(m0<T> m0Var, Continuation<? super i1> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f8428m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f8428m = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        } else {
            bVar = new b(this, continuation);
        }
        Object objA = bVar.f8426k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f8428m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objA);
            bVar.f8425j = m0Var;
            bVar.f8428m = 1;
            if (d(bVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            m0Var = (m0) bVar.f8425j;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        m mVar = (m) objA;
        this.emittedSource = mVar;
        return mVar;
        bVar.f8425j = null;
        bVar.f8428m = 2;
        objA = i.a(this, m0Var, bVar);
    }

    @Override // androidx.p001lifecycle.p0, androidx.p001lifecycle.m0
    protected void onActive() {
        super.onActive();
        c<T> cVar = this.blockRunner;
        if (cVar != null) {
            cVar.h();
        }
    }

    @Override // androidx.p001lifecycle.p0, androidx.p001lifecycle.m0
    protected void onInactive() {
        super.onInactive();
        c<T> cVar = this.blockRunner;
        if (cVar != null) {
            cVar.g();
        }
    }
}
