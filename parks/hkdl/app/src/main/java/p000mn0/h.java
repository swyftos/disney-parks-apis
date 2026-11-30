package p000mn0;

import kn0.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j0;
import ln0.i;
import ln0.j;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0018\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lmn0/h;", "S", "T", "Lmn0/e;", "Lln0/i;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lkn0/a;", "onBufferOverflow", "<init>", "(Lln0/i;Lkotlin/coroutines/CoroutineContext;ILkn0/a;)V", "Lln0/j;", "collector", "newContext", "", "q", "(Lln0/j;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkn0/v;", "scope", "f", "(Lkn0/v;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collect", "", "toString", "()Ljava/lang/String;", "d", "Lln0/i;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class h<S, T> extends e<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @JvmField
    protected final i<S> flow;

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lln0/j;", "it", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<j<? super T>, Continuation<? super Unit>, Object> {
        int j;
        /* synthetic */ Object k;
        final /* synthetic */ h<S, T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h<S, T> hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, continuation);
            aVar.k = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j<? super T> jVar = (j) this.k;
                h<S, T> hVar = this.l;
                this.j = 1;
                if (hVar.r(jVar, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(j<? super T> jVar, Continuation<? super Unit> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(i<? extends S> iVar, CoroutineContext coroutineContext, int i, kn0.a aVar) {
        super(coroutineContext, i, aVar);
        this.flow = iVar;
    }

    static /* synthetic */ <S, T> Object o(h<S, T> hVar, j<? super T> jVar, Continuation<? super Unit> continuation) {
        if (hVar.capacity == -3) {
            CoroutineContext coroutineContext = continuation.get$context();
            CoroutineContext coroutineContextJ = j0.j(coroutineContext, hVar.context);
            if (Intrinsics.areEqual(coroutineContextJ, coroutineContext)) {
                Object objR = hVar.r(jVar, continuation);
                return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
            }
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.areEqual(coroutineContextJ.get(companion), coroutineContext.get(companion))) {
                Object objQ = hVar.q(jVar, coroutineContextJ, continuation);
                return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : Unit.INSTANCE;
            }
        }
        Object objCollect = super.collect(jVar, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    static /* synthetic */ <S, T> Object p(h<S, T> hVar, v<? super T> vVar, Continuation<? super Unit> continuation) {
        Object objR = hVar.r(new a0(vVar), continuation);
        return objR == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objR : Unit.INSTANCE;
    }

    private final Object q(j<? super T> jVar, CoroutineContext coroutineContext, Continuation<? super Unit> continuation) {
        return f.c(coroutineContext, f.d(jVar, continuation.get$context()), null, new a(this, null), continuation, 4, null);
    }

    @Override // p000mn0.e, ln0.i
    public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) {
        return o(this, jVar, continuation);
    }

    @Override // p000mn0.e
    protected Object f(v<? super T> vVar, Continuation<? super Unit> continuation) {
        return p(this, vVar, continuation);
    }

    protected abstract Object r(j<? super T> jVar, Continuation<? super Unit> continuation);

    @Override // p000mn0.e
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
