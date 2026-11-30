package p008k1;

import com.baidu.location.BDLocation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J9\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00000\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lk1/w1;", "Lk1/e1;", "frameClock", "<init>", "(Lk1/e1;)V", "", "c", "()V", "d", "R", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeNanos", "onFrame", "i", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lk1/e1;", "Lk1/z0;", "b", "Lk1/z0;", "latch", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class w1 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e1 frameClock;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z0 latch = new z0();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.runtime.PausableMonotonicFrameClock", f = "PausableMonotonicFrameClock.kt", i = {0}, l = {61, BDLocation.TypeCriteriaException}, m = "withFrameNanos", n = {"onFrame"}, s = {"L$0"})
    static final class a<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f19213j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f19214k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f19216m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19214k = obj;
            this.f19216m |= Integer.MIN_VALUE;
            return w1.this.i(null, this);
        }
    }

    public w1(e1 e1Var) {
        this.frameClock = e1Var;
    }

    public final void c() {
        this.latch.d();
    }

    public final void d() {
        this.latch.f();
    }

    public <R> R fold(R r6, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) e1.a.a(this, r6, function2);
    }

    public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) e1.a.b(this, key);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p008k1.e1
    public <R> Object i(Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f19216m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f19216m = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f19214k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f19216m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            z0 z0Var = this.latch;
            aVar.f19213j = function1;
            aVar.f19216m = 1;
            if (z0Var.c(aVar) != coroutine_suspended) {
            }
        }
        if (i7 != 1) {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        function1 = (Function1) aVar.f19213j;
        ResultKt.throwOnFailure(obj);
        e1 e1Var = this.frameClock;
        aVar.f19213j = null;
        aVar.f19216m = 2;
        Object objI = e1Var.i(function1, aVar);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }

    public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return e1.a.c(this, key);
    }

    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return e1.a.d(this, coroutineContext);
    }
}
