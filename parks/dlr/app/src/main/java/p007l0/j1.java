package p007l0;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.g2;
import p001d0.q1;
import p001d0.w0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ll0/j1;", "Ld0/w0;", "Ld0/g2;", "originalFlingBehavior", "Ll0/d1;", "pagerState", "<init>", "(Ld0/g2;Ll0/d1;)V", "Ld0/q1;", "", "initialVelocity", "a", "(Ld0/q1;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld0/g2;", "getOriginalFlingBehavior", "()Ld0/g2;", "b", "Ll0/d1;", "getPagerState", "()Ll0/d1;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerWrapperFlingBehavior\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,410:1\n1#2:411\n*E\n"})
final class j1 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g2 originalFlingBehavior;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d1 pagerState;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", i = {}, l = {385}, m = "performFling", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17796o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f17798q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17796o = obj;
            this.f17798q |= androidx.customview.widget.a.INVALID_ID;
            return j1.this.a(null, 0.0f, this);
        }
    }

    public j1(@NotNull g2 g2Var, @NotNull d1 d1Var) {
        this.originalFlingBehavior = g2Var;
        this.pagerState = d1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(j1 j1Var, q1 q1Var, float f6) {
        j1Var.pagerState.p0(q1Var, MathKt.roundToInt(j1Var.pagerState.G() != 0 ? f6 / j1Var.pagerState.G() : 0.0f) + j1Var.pagerState.s());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p001d0.w0
    @Nullable
    public Object a(@NotNull final q1 q1Var, float f6, @NotNull Continuation<? super Float> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f17798q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f17798q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objB = aVar.f17796o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f17798q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objB);
            g2 g2Var = this.originalFlingBehavior;
            Function1<? super Float, Unit> function1 = new Function1() { // from class: l0.i1
                public final Object invoke(Object obj) {
                    return j1.e(this.f17780a, q1Var, ((Float) obj).floatValue());
                }
            };
            aVar.f17798q = 1;
            objB = g2Var.b(q1Var, f6, function1, aVar);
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
            d1.Y(d1Var, d1Var.s(), 0.0f, 2, null);
        } else {
            Boxing.boxFloat(this.pagerState.t());
        }
        return Boxing.boxFloat(fFloatValue);
    }
}
