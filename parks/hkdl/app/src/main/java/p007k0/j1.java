package p007k0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import p002c0.f2;
import p002c0.p1;
import p002c0.w0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lk0/j1;", "Lc0/w0;", "Lc0/f2;", "originalFlingBehavior", "Lk0/d1;", "pagerState", "<init>", "(Lc0/f2;Lk0/d1;)V", "Lc0/p1;", "", "initialVelocity", "a", "(Lc0/p1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc0/f2;", "getOriginalFlingBehavior", "()Lc0/f2;", "b", "Lk0/d1;", "getPagerState", "()Lk0/d1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerWrapperFlingBehavior\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,410:1\n1#2:411\n*E\n"})
final class j1 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f2 originalFlingBehavior;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d1 pagerState;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", i = {}, l = {385}, m = "performFling", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f18869j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f18871l;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18869j = obj;
            this.f18871l |= Integer.MIN_VALUE;
            return j1.this.a(null, 0.0f, this);
        }
    }

    public j1(f2 f2Var, d1 d1Var) {
        this.originalFlingBehavior = f2Var;
        this.pagerState = d1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(j1 j1Var, p1 p1Var, float f6) {
        j1Var.pagerState.o0(p1Var, MathKt.roundToInt(j1Var.pagerState.F() != 0 ? f6 / j1Var.pagerState.F() : 0.0f) + j1Var.pagerState.s());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p002c0.w0
    public Object a(final p1 p1Var, float f6, Continuation<? super Float> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f18871l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f18871l = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objB = aVar.f18869j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f18871l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objB);
            f2 f2Var = this.originalFlingBehavior;
            Function1<? super Float, Unit> function1 = new Function1() { // from class: k0.i1
                public final Object invoke(Object obj) {
                    return j1.e(this.f18853a, p1Var, ((Float) obj).floatValue());
                }
            };
            aVar.f18871l = 1;
            objB = f2Var.b(p1Var, f6, function1, aVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        float fFloatValue = ((Number) objB).floatValue();
        if (this.pagerState.t() != 0.0f && Math.abs(this.pagerState.t()) < 0.001d) {
            d1 d1Var = this.pagerState;
            d1.X(d1Var, d1Var.s(), 0.0f, 2, null);
        } else {
            Boxing.boxFloat(this.pagerState.t());
        }
        return Boxing.boxFloat(fFloatValue);
    }
}
