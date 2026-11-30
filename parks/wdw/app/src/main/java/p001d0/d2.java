package p001d0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.p;
import androidx.compose.foundation.j0;
import androidx.compose.foundation.r1;
import h2.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.y;
import x3.z;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001c\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\"\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u00020\u001e*\u00020\u0015¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b+\u0010\u0019J\u0011\u0010,\u001a\u00020\u0015*\u00020\u001e¢\u0006\u0004\b,\u0010\u0017J\u0011\u0010-\u001a\u00020\u0014*\u00020\u0015¢\u0006\u0004\b-\u0010*J\u0011\u0010.\u001a\u00020\u0015*\u00020\u0015¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b0\u0010\u0019J\u0017\u00101\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b1\u0010\u0019J \u00105\u001a\u0002042\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\nH\u0086@¢\u0006\u0004\b5\u00106J\u0018\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\n¢\u0006\u0004\b:\u0010;JC\u0010D\u001a\u0002042\b\b\u0002\u0010=\u001a\u00020<2'\u0010C\u001a#\b\u0001\u0012\u0004\u0012\u00020?\u0012\n\u0012\b\u0012\u0004\u0012\u0002040@\u0012\u0006\u0012\u0004\u0018\u00010A0>¢\u0006\u0002\bBH\u0086@¢\u0006\u0004\bD\u0010EJ?\u0010F\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\n¢\u0006\u0004\bH\u0010;R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010PR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010]\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\\\u0010T\u001a\u0004\bN\u0010;R\u0016\u0010_\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010,R\u0016\u0010b\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010;¨\u0006m"}, d2 = {"Ld0/d2;", "Ld0/p1;", "Ld0/z1;", "scrollableState", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Ld0/w0;", "flingBehavior", "Ld0/j1;", "orientation", "", "reverseDirection", "Ls2/b;", "nestedScrollDispatcher", "Ld0/i1;", "onScrollChangedDispatcher", "Lkotlin/Function0;", "isScrollableNodeAttached", "<init>", "(Ld0/z1;Landroidx/compose/foundation/OverscrollEffect;Ld0/w0;Ld0/j1;ZLs2/b;Ld0/i1;Lkotlin/jvm/functions/Function0;)V", "Lx3/y;", "", "H", "(J)F", "G", "(J)J", "newValue", "M", "(JF)J", "Ld0/q1;", "Lh2/e;", "delta", "Ls2/e;", "source", "y", "(Ld0/q1;JI)J", "scroll", "t", "pixels", "D", "(F)Z", "J", "(F)J", "F", "I", "K", "A", "(F)F", "B", "c", "initialVelocity", "isMouseWheel", "", "x", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "()Z", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Ld0/h1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "C", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "(Ld0/z1;Ld0/j1;Landroidx/compose/foundation/OverscrollEffect;ZLd0/w0;Ls2/b;)Z", "w", "Ld0/z1;", "u", "()Ld0/z1;", "setScrollableState", "(Ld0/z1;)V", "b", "Landroidx/compose/foundation/OverscrollEffect;", "Ld0/w0;", "d", "Ld0/j1;", "e", "Z", "f", "Ls2/b;", "g", "Ld0/i1;", "h", "Lkotlin/jvm/functions/Function0;", "value", "i", "isFlinging", "j", "latestScrollSource", "k", "Ld0/q1;", "outerStateScope", "d0/d2$c", "l", "Ld0/d2$c;", "nestedScrollScope", "Lkotlin/Function1;", "m", "Lkotlin/jvm/functions/Function1;", "performScrollForOverscroll", "v", "shouldDispatchOverscroll", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n30#2:1071\n30#2:1075\n53#3,3:1072\n53#3,3:1076\n60#3:1080\n70#3:1083\n65#4:1079\n69#4:1082\n22#5:1081\n1#6:1084\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n*L\n657#1:1071\n658#1:1075\n657#1:1072,3\n658#1:1076,3\n664#1:1080\n664#1:1083\n664#1:1079\n664#1:1082\n664#1:1081\n*E\n"})
public final class d2 implements p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private z1 scrollableState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private w0 flingBehavior;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j1 orientation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2.b nestedScrollDispatcher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i1 onScrollChangedDispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Boolean> isScrollableNodeAttached;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isFlinging;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int latestScrollSource = s2.e.INSTANCE.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private q1 outerStateScope = p.f3320b;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c nestedScrollScope = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<h2.e, h2.e> performScrollForOverscroll = new Function1() { // from class: d0.c2
        public final Object invoke(Object obj) {
            return d2.z(this.f10329a, (e) obj);
        }
    };

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", i = {0}, l = {800}, m = "doFlingAnimation-QWom1Mo", n = {"result"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10404o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10405p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10407r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10405p = obj;
            this.f10407r |= androidx.customview.widget.a.INVALID_ID;
            return d2.this.a(0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/h1;", "", "<anonymous>", "(Ld0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", i = {}, l = {837}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10408o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10409p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f10410q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10411r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f10412s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f10414u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f10415v;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"d0/d2$b$a", "Ld0/q1;", "", "pixels", "e", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements q1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d2 f10416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h1 f10417b;

            a(d2 d2Var, h1 h1Var) {
                this.f10416a = d2Var;
                this.f10417b = h1Var;
            }

            @Override // p001d0.q1
            public float e(float pixels) {
                boolean zD;
                if (j0.isFlingContinuationAtBoundsEnabled) {
                    zD = !((Boolean) this.f10416a.isScrollableNodeAttached.invoke()).booleanValue();
                } else {
                    zD = this.f10416a.D(pixels);
                }
                if (Math.abs(pixels) != 0.0f && zD) {
                    throw new x0();
                }
                d2 d2Var = this.f10416a;
                return d2Var.A(d2Var.I(this.f10417b.a(d2Var.B(d2Var.J(pixels)), s2.e.INSTANCE.b())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.LongRef longRef, long j6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10414u = longRef;
            this.f10415v = j6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = d2.this.new b(this.f10414u, this.f10415v, continuation);
            bVar.f10412s = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            d2 d2Var;
            Ref.LongRef longRef;
            long j6;
            d2 d2Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10411r;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(d2.this, (h1) this.f10412s);
                d2Var = d2.this;
                Ref.LongRef longRef2 = this.f10414u;
                long j7 = this.f10415v;
                w0 w0Var = d2Var.flingBehavior;
                long j8 = longRef2.element;
                float fA = d2Var.A(d2Var.H(j7));
                this.f10412s = d2Var;
                this.f10408o = d2Var;
                this.f10409p = longRef2;
                this.f10410q = j8;
                this.f10411r = 1;
                Object objA = w0Var.a(aVar, fA, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longRef = longRef2;
                j6 = j8;
                obj = objA;
                d2Var2 = d2Var;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = this.f10410q;
                longRef = (Ref.LongRef) this.f10409p;
                d2Var = (d2) this.f10408o;
                d2Var2 = (d2) this.f10412s;
                ResultKt.throwOnFailure(obj);
            }
            longRef.element = d2Var.M(j6, d2Var2.A(((Number) obj).floatValue()));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"d0/d2$c", "Ld0/h1;", "Lh2/e;", "offset", "Ls2/e;", "source", "b", "(JI)J", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n1#2:1071\n*E\n"})
    public static final class c implements h1 {
        c() {
        }

        @Override // p001d0.h1
        public long a(long offset, int source) {
            d2.this.latestScrollSource = source;
            OverscrollEffect overscrollEffect = d2.this.overscrollEffect;
            if (overscrollEffect != null && d2.this.v()) {
                return overscrollEffect.mo8applyToScrollRhakbz0(offset, d2.this.latestScrollSource, d2.this.performScrollForOverscroll);
            }
            return d2.this.y(d2.this.outerStateScope, offset, source);
        }

        @Override // p001d0.h1
        public long b(long offset, int source) {
            return d2.this.y(d2.this.outerStateScope, offset, source);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx3/y;", "velocity", "<anonymous>", "(Lx3/y;)Lx3/y;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {765, 768, 771}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
    static final class d extends SuspendLambda implements Function2<y, Continuation<? super y>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f10419o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10420p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ long f10421q;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Object a(long j6, Continuation<? super y> continuation) {
            return create(y.b(j6), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = d2.this.new d(continuation);
            dVar.f10421q = ((y) obj).getPackedValue();
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((y) obj).getPackedValue(), (Continuation) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r0 == r6) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r13.f10420p
                r1 = 3
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L35
                if (r0 == r3) goto L2e
                if (r0 == r2) goto L25
                if (r0 != r1) goto L1d
                long r0 = r13.f10419o
                long r2 = r13.f10421q
                kotlin.ResultKt.throwOnFailure(r14)
                r7 = r2
                r3 = r0
                r0 = r14
                goto L88
            L1d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L25:
                long r2 = r13.f10419o
                long r7 = r13.f10421q
                kotlin.ResultKt.throwOnFailure(r14)
                r0 = r14
                goto L68
            L2e:
                long r3 = r13.f10421q
                kotlin.ResultKt.throwOnFailure(r14)
                r0 = r14
                goto L4c
            L35:
                kotlin.ResultKt.throwOnFailure(r14)
                long r7 = r13.f10421q
                d0.d2 r0 = p001d0.d2.this
                s2.b r0 = p001d0.d2.g(r0)
                r13.f10421q = r7
                r13.f10420p = r3
                java.lang.Object r0 = r0.c(r7, r13)
                if (r0 != r6) goto L4b
                goto L87
            L4b:
                r3 = r7
            L4c:
                x3.y r0 = (x3.y) r0
                long r7 = r0.getPackedValue()
                long r7 = x3.y.k(r3, r7)
                d0.d2 r0 = p001d0.d2.this
                r13.f10421q = r3
                r13.f10419o = r7
                r13.f10420p = r2
                java.lang.Object r0 = r0.a(r7, r13)
                if (r0 != r6) goto L65
                goto L87
            L65:
                r11 = r7
                r7 = r3
                r2 = r11
            L68:
                x3.y r0 = (x3.y) r0
                long r9 = r0.getPackedValue()
                d0.d2 r0 = p001d0.d2.this
                s2.b r0 = p001d0.d2.g(r0)
                long r2 = x3.y.k(r2, r9)
                r13.f10421q = r7
                r13.f10419o = r9
                r13.f10420p = r1
                r5 = r13
                r1 = r2
                r3 = r9
                java.lang.Object r0 = r0.a(r1, r3, r5)
                if (r0 != r6) goto L88
            L87:
                return r6
            L88:
                x3.y r0 = (x3.y) r0
                long r0 = r0.getPackedValue()
                long r0 = x3.y.k(r3, r0)
                long r0 = x3.y.k(r7, r0)
                x3.y r0 = x3.y.b(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.d2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/q1;", "", "<anonymous>", "(Ld0/q1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", i = {}, l = {861}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<q1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10423o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10424p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<h1, Continuation<? super Unit>, Object> f10426r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super h1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f10426r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = d2.this.new e(this.f10426r, continuation);
            eVar.f10424p = obj;
            return eVar;
        }

        public final Object invoke(q1 q1Var, Continuation<? super Unit> continuation) {
            return create(q1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10423o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d2.this.outerStateScope = (q1) this.f10424p;
                Function2<h1, Continuation<? super Unit>, Object> function2 = this.f10426r;
                c cVar = d2.this.nestedScrollScope;
                this.f10423o = 1;
                if (function2.invoke(cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public d2(@NotNull z1 z1Var, @Nullable OverscrollEffect overscrollEffect, @NotNull w0 w0Var, @NotNull j1 j1Var, boolean z5, @NotNull s2.b bVar, @NotNull i1 i1Var, @NotNull Function0<Boolean> function0) {
        this.scrollableState = z1Var;
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = w0Var;
        this.orientation = j1Var;
        this.reverseDirection = z5;
        this.nestedScrollDispatcher = bVar;
        this.onScrollChangedDispatcher = i1Var;
        this.isScrollableNodeAttached = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D(float pixels) {
        if (pixels <= 0.0f || this.scrollableState.getCanScrollForward()) {
            return (pixels < 0.0f && !this.scrollableState.getCanScrollBackward()) || !((Boolean) this.isScrollableNodeAttached.invoke()).booleanValue();
        }
        return true;
    }

    private final long G(long j6) {
        return this.orientation == j1.Horizontal ? y.e(j6, 0.0f, 0.0f, 1, null) : y.e(j6, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float H(long j6) {
        return this.orientation == j1.Horizontal ? y.h(j6) : y.i(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M(long j6, float f6) {
        return this.orientation == j1.Horizontal ? y.e(j6, f6, 0.0f, 2, null) : y.e(j6, 0.0f, f6, 1, null);
    }

    private final long t(long scroll) {
        return J(A(this.scrollableState.dispatchRawDelta(A(I(scroll)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v() {
        return this.scrollableState.getCanScrollForward() || this.scrollableState.getCanScrollBackward();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(q1 q1Var, long j6, int i6) {
        long jD = this.nestedScrollDispatcher.d(j6, i6);
        long jP = h2.e.p(j6, jD);
        long jB = B(J(q1Var.e(I(B(F(jP))))));
        if (j0.isOnScrollChangedCallbackEnabled) {
            this.onScrollChangedDispatcher.Y(jB);
        }
        return h2.e.q(h2.e.q(jD, jB), this.nestedScrollDispatcher.b(jB, h2.e.p(jP, jB), i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e z(d2 d2Var, h2.e eVar) {
        return h2.e.d(d2Var.y(d2Var.outerStateScope, eVar.getPackedValue(), d2Var.latestScrollSource));
    }

    public final float A(float f6) {
        return this.reverseDirection ? f6 * (-1) : f6;
    }

    public final long B(long j6) {
        return this.reverseDirection ? h2.e.r(j6, -1.0f) : j6;
    }

    @Nullable
    public final Object C(@NotNull r1 r1Var, @NotNull Function2<? super h1, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = this.scrollableState.scroll(r1Var, new e(function2, null), continuation);
        return objScroll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objScroll : Unit.INSTANCE;
    }

    public final boolean E() {
        if (this.scrollableState.isScrollInProgress()) {
            return true;
        }
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        return overscrollEffect != null ? overscrollEffect.isInProgress() : false;
    }

    public final long F(long j6) {
        return this.orientation == j1.Horizontal ? h2.e.g(j6, 0.0f, 0.0f, 1, null) : h2.e.g(j6, 0.0f, 0.0f, 2, null);
    }

    public final float I(long j6) {
        return Float.intBitsToFloat((int) (this.orientation == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
    }

    public final long J(float f6) {
        if (f6 == 0.0f) {
            return h2.e.INSTANCE.c();
        }
        if (this.orientation == j1.Horizontal) {
            return h2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return h2.e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    public final long K(float f6) {
        if (f6 == 0.0f) {
            return y.INSTANCE.a();
        }
        return this.orientation == j1.Horizontal ? z.a(f6, 0.0f) : z.a(0.0f, f6);
    }

    public final boolean L(@NotNull z1 scrollableState, @NotNull j1 orientation, @Nullable OverscrollEffect overscrollEffect, boolean reverseDirection, @NotNull w0 flingBehavior, @NotNull s2.b nestedScrollDispatcher) {
        boolean z5;
        boolean z6 = true;
        if (Intrinsics.areEqual(this.scrollableState, scrollableState)) {
            z5 = false;
        } else {
            this.scrollableState = scrollableState;
            z5 = true;
        }
        this.overscrollEffect = overscrollEffect;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z5 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z6 = z5;
        }
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        return z6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p001d0.p1
    @Nullable
    public Object a(long j6, @NotNull Continuation<? super y> continuation) throws Throwable {
        a aVar;
        d2 d2Var;
        Throwable th;
        Ref.LongRef longRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10407r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f10407r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f10405p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10407r;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) aVar.f10404o;
            try {
                ResultKt.throwOnFailure(obj);
                d2Var = this;
                d2Var.isFlinging = false;
                return y.b(longRef.element);
            } catch (Throwable th2) {
                th = th2;
                d2Var = this;
                d2Var.isFlinging = false;
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = j6;
        this.isFlinging = true;
        try {
            r1 r1Var = r1.Default;
            d2Var = this;
            try {
                b bVar = d2Var.new b(longRef2, j6, null);
                aVar.f10404o = longRef2;
                aVar.f10407r = 1;
                if (d2Var.C(r1Var, bVar, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longRef = longRef2;
                d2Var.isFlinging = false;
                return y.b(longRef.element);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                d2Var.isFlinging = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            d2Var = this;
        }
    }

    @Override // p001d0.p1
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsFlinging() {
        return this.isFlinging;
    }

    @Override // p001d0.p1
    public long c(long scroll) {
        return this.scrollableState.isScrollInProgress() ? h2.e.INSTANCE.c() : t(scroll);
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final z1 getScrollableState() {
        return this.scrollableState;
    }

    public final boolean w() {
        return this.orientation == j1.Vertical;
    }

    @Nullable
    public final Object x(long j6, boolean z5, @NotNull Continuation<? super Unit> continuation) {
        if (z5 && !p.h(this.flingBehavior)) {
            return Unit.INSTANCE;
        }
        long jG = G(j6);
        d dVar = new d(null);
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (overscrollEffect == null || !v()) {
            Object objInvoke = dVar.invoke(y.b(jG), continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        Object objMo7applyToFlingBMRW4eQ = overscrollEffect.mo7applyToFlingBMRW4eQ(jG, dVar, continuation);
        return objMo7applyToFlingBMRW4eQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7applyToFlingBMRW4eQ : Unit.INSTANCE;
    }
}
