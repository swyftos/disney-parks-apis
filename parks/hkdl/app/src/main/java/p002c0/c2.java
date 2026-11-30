package p002c0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.p;
import androidx.compose.foundation.j0;
import androidx.compose.foundation.r1;
import e2.e;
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
import u3.y;
import u3.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001c\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\"\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u00020\u001e*\u00020\u0015¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b+\u0010\u0019J\u0011\u0010,\u001a\u00020\u0015*\u00020\u001e¢\u0006\u0004\b,\u0010\u0017J\u0011\u0010-\u001a\u00020\u0014*\u00020\u0015¢\u0006\u0004\b-\u0010*J\u0011\u0010.\u001a\u00020\u0015*\u00020\u0015¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u00020\u001e*\u00020\u001e¢\u0006\u0004\b0\u0010\u0019J\u0017\u00101\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b1\u0010\u0019J \u00105\u001a\u0002042\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\nH\u0086@¢\u0006\u0004\b5\u00106J\u0018\u00108\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\n¢\u0006\u0004\b:\u0010;JC\u0010D\u001a\u0002042\b\b\u0002\u0010=\u001a\u00020<2'\u0010C\u001a#\b\u0001\u0012\u0004\u0012\u00020?\u0012\n\u0012\b\u0012\u0004\u0012\u0002040@\u0012\u0006\u0012\u0004\u0018\u00010A0>¢\u0006\u0002\bBH\u0086@¢\u0006\u0004\bD\u0010EJ?\u0010F\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\n¢\u0006\u0004\bH\u0010;R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010PR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010]\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\\\u0010T\u001a\u0004\bN\u0010;R\u0016\u0010_\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010,R\u0016\u0010b\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010;¨\u0006m"}, d2 = {"Lc0/c2;", "Lc0/o1;", "Lc0/y1;", "scrollableState", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Lc0/w0;", "flingBehavior", "Lc0/j1;", "orientation", "", "reverseDirection", "Lp2/b;", "nestedScrollDispatcher", "Lc0/i1;", "onScrollChangedDispatcher", "Lkotlin/Function0;", "isScrollableNodeAttached", "<init>", "(Lc0/y1;Landroidx/compose/foundation/OverscrollEffect;Lc0/w0;Lc0/j1;ZLp2/b;Lc0/i1;Lkotlin/jvm/functions/Function0;)V", "Lu3/y;", "", "H", "(J)F", "G", "(J)J", "newValue", "M", "(JF)J", "Lc0/p1;", "Le2/e;", "delta", "Lp2/e;", "source", "y", "(Lc0/p1;JI)J", "scroll", "t", "pixels", "D", "(F)Z", "J", "(F)J", "F", "I", "K", "A", "(F)F", "B", "c", "initialVelocity", "isMouseWheel", "", "x", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "available", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "()Z", "Landroidx/compose/foundation/r1;", "scrollPriority", "Lkotlin/Function2;", "Lc0/h1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "C", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "(Lc0/y1;Lc0/j1;Landroidx/compose/foundation/OverscrollEffect;ZLc0/w0;Lp2/b;)Z", "w", "Lc0/y1;", "u", "()Lc0/y1;", "setScrollableState", "(Lc0/y1;)V", "b", "Landroidx/compose/foundation/OverscrollEffect;", "Lc0/w0;", "d", "Lc0/j1;", "e", "Z", "f", "Lp2/b;", "g", "Lc0/i1;", "h", "Lkotlin/jvm/functions/Function0;", "value", "i", "isFlinging", "j", "latestScrollSource", "k", "Lc0/p1;", "outerStateScope", "c0/c2$c", "l", "Lc0/c2$c;", "nestedScrollScope", "Lkotlin/Function1;", "m", "Lkotlin/jvm/functions/Function1;", "performScrollForOverscroll", "v", "shouldDispatchOverscroll", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n30#2:1071\n30#2:1075\n53#3,3:1072\n53#3,3:1076\n60#3:1080\n70#3:1083\n65#4:1079\n69#4:1082\n22#5:1081\n1#6:1084\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic\n*L\n657#1:1071\n658#1:1075\n657#1:1072,3\n658#1:1076,3\n664#1:1080\n664#1:1083\n664#1:1079\n664#1:1082\n664#1:1081\n*E\n"})
public final class c2 implements o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private y1 scrollableState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private w0 flingBehavior;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private j1 orientation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private p2.b nestedScrollDispatcher;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private i1 onScrollChangedDispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Function0<Boolean> isScrollableNodeAttached;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isFlinging;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int latestScrollSource = p2.e.INSTANCE.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private p1 outerStateScope = p.f3141b;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final c nestedScrollScope = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Function1<e2.e, e2.e> performScrollForOverscroll = new Function1() { // from class: c0.b2
        public final Object invoke(Object obj) {
            return c2.z(this.f10060a, (e) obj);
        }
    };

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic", f = "Scrollable.kt", i = {0}, l = {800}, m = "doFlingAnimation-QWom1Mo", n = {"result"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10078j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f10079k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f10081m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10079k = obj;
            this.f10081m |= Integer.MIN_VALUE;
            return c2.this.a(0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/h1;", "", "<anonymous>", "(Lc0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", i = {}, l = {837}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10082j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10083k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f10084l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f10085m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private /* synthetic */ Object f10086n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f10088p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f10089q;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"c0/c2$b$a", "Lc0/p1;", "", "pixels", "e", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements p1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c2 f10090a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h1 f10091b;

            a(c2 c2Var, h1 h1Var) {
                this.f10090a = c2Var;
                this.f10091b = h1Var;
            }

            @Override // p002c0.p1
            public float e(float pixels) {
                boolean zD;
                if (j0.isFlingContinuationAtBoundsEnabled) {
                    zD = !((Boolean) this.f10090a.isScrollableNodeAttached.invoke()).booleanValue();
                } else {
                    zD = this.f10090a.D(pixels);
                }
                if (Math.abs(pixels) != 0.0f && zD) {
                    throw new x0();
                }
                c2 c2Var = this.f10090a;
                return c2Var.A(c2Var.I(this.f10091b.a(c2Var.B(c2Var.J(pixels)), p2.e.INSTANCE.a())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.LongRef longRef, long j6, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10088p = longRef;
            this.f10089q = j6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = c2.this.new b(this.f10088p, this.f10089q, continuation);
            bVar.f10086n = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            c2 c2Var;
            Ref.LongRef longRef;
            long j6;
            c2 c2Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10085m;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(c2.this, (h1) this.f10086n);
                c2Var = c2.this;
                Ref.LongRef longRef2 = this.f10088p;
                long j7 = this.f10089q;
                w0 w0Var = c2Var.flingBehavior;
                long j8 = longRef2.element;
                float fA = c2Var.A(c2Var.H(j7));
                this.f10086n = c2Var;
                this.f10082j = c2Var;
                this.f10083k = longRef2;
                this.f10084l = j8;
                this.f10085m = 1;
                Object objA = w0Var.a(aVar, fA, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longRef = longRef2;
                j6 = j8;
                obj = objA;
                c2Var2 = c2Var;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = this.f10084l;
                longRef = (Ref.LongRef) this.f10083k;
                c2Var = (c2) this.f10082j;
                c2Var2 = (c2) this.f10086n;
                ResultKt.throwOnFailure(obj);
            }
            longRef.element = c2Var.M(j6, c2Var2.A(((Number) obj).floatValue()));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"c0/c2$c", "Lc0/h1;", "Le2/e;", "offset", "Lp2/e;", "source", "b", "(JI)J", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n1#2:1071\n*E\n"})
    public static final class c implements h1 {
        c() {
        }

        @Override // p002c0.h1
        public long a(long offset, int source) {
            c2.this.latestScrollSource = source;
            OverscrollEffect overscrollEffect = c2.this.overscrollEffect;
            if (overscrollEffect != null && c2.this.v()) {
                return overscrollEffect.mo6applyToScrollRhakbz0(offset, c2.this.latestScrollSource, c2.this.performScrollForOverscroll);
            }
            return c2.this.y(c2.this.outerStateScope, offset, source);
        }

        @Override // p002c0.h1
        public long b(long offset, int source) {
            return c2.this.y(c2.this.outerStateScope, offset, source);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu3/y;", "velocity", "<anonymous>", "(Lu3/y;)Lu3/y;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {765, 768, 771}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
    static final class d extends SuspendLambda implements Function2<y, Continuation<? super y>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f10093j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10094k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ long f10095l;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Object a(long j6, Continuation<? super y> continuation) {
            return create(y.b(j6), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = c2.this.new d(continuation);
            dVar.f10095l = ((y) obj).getPackedValue();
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
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objC;
            long j6;
            Object objA;
            long j7;
            long j8;
            long j9;
            Object objA2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10094k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = this.f10095l;
                p2.b bVar = c2.this.nestedScrollDispatcher;
                this.f10095l = j10;
                this.f10094k = 1;
                objC = bVar.c(j10, this);
                if (objC != coroutine_suspended) {
                    j6 = j10;
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                j6 = this.f10095l;
                ResultKt.throwOnFailure(obj);
                objC = obj;
            } else if (i6 == 2) {
                j8 = this.f10093j;
                j7 = this.f10095l;
                ResultKt.throwOnFailure(obj);
                objA = obj;
                long packedValue = ((y) objA).getPackedValue();
                p2.b bVar2 = c2.this.nestedScrollDispatcher;
                long jK = y.k(j8, packedValue);
                this.f10095l = j7;
                this.f10093j = packedValue;
                this.f10094k = 3;
                j9 = packedValue;
                objA2 = bVar2.a(jK, j9, this);
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j11 = this.f10093j;
                long j12 = this.f10095l;
                ResultKt.throwOnFailure(obj);
                j7 = j12;
                j9 = j11;
                objA2 = obj;
            }
            return y.b(y.k(j7, y.k(j9, ((y) objA2).getPackedValue())));
            long jK2 = y.k(j6, ((y) objC).getPackedValue());
            c2 c2Var = c2.this;
            this.f10095l = j6;
            this.f10093j = jK2;
            this.f10094k = 2;
            objA = c2Var.a(jK2, this);
            if (objA != coroutine_suspended) {
                j7 = j6;
                j8 = jK2;
                long packedValue2 = ((y) objA).getPackedValue();
                p2.b bVar3 = c2.this.nestedScrollDispatcher;
                long jK3 = y.k(j8, packedValue2);
                this.f10095l = j7;
                this.f10093j = packedValue2;
                this.f10094k = 3;
                j9 = packedValue2;
                objA2 = bVar3.a(jK3, j9, this);
            }
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/p1;", "", "<anonymous>", "(Lc0/p1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", i = {}, l = {861}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10097j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f10098k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<h1, Continuation<? super Unit>, Object> f10100m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super h1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f10100m = function2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p1 p1Var, Continuation<? super Unit> continuation) {
            return create(p1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = c2.this.new e(this.f10100m, continuation);
            eVar.f10098k = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10097j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                c2.this.outerStateScope = (p1) this.f10098k;
                Function2<h1, Continuation<? super Unit>, Object> function2 = this.f10100m;
                c cVar = c2.this.nestedScrollScope;
                this.f10097j = 1;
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

    public c2(y1 y1Var, OverscrollEffect overscrollEffect, w0 w0Var, j1 j1Var, boolean z6, p2.b bVar, i1 i1Var, Function0<Boolean> function0) {
        this.scrollableState = y1Var;
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = w0Var;
        this.orientation = j1Var;
        this.reverseDirection = z6;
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
    public final long y(p1 p1Var, long j6, int i6) {
        long jD = this.nestedScrollDispatcher.d(j6, i6);
        long jP = e2.e.p(j6, jD);
        long jB = B(J(p1Var.e(I(B(F(jP))))));
        if (j0.isOnScrollChangedCallbackEnabled) {
            this.onScrollChangedDispatcher.U(jB);
        }
        return e2.e.q(e2.e.q(jD, jB), this.nestedScrollDispatcher.b(jB, e2.e.p(jP, jB), i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2.e z(c2 c2Var, e2.e eVar) {
        return e2.e.d(c2Var.y(c2Var.outerStateScope, eVar.getPackedValue(), c2Var.latestScrollSource));
    }

    public final float A(float f6) {
        return this.reverseDirection ? f6 * (-1) : f6;
    }

    public final long B(long j6) {
        return this.reverseDirection ? e2.e.r(j6, -1.0f) : j6;
    }

    public final Object C(r1 r1Var, Function2<? super h1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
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
        return this.orientation == j1.Horizontal ? e2.e.g(j6, 0.0f, 0.0f, 1, null) : e2.e.g(j6, 0.0f, 0.0f, 2, null);
    }

    public final float I(long j6) {
        return Float.intBitsToFloat((int) (this.orientation == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
    }

    public final long J(float f6) {
        if (f6 == 0.0f) {
            return e2.e.INSTANCE.c();
        }
        if (this.orientation == j1.Horizontal) {
            return e2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        return e2.e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    public final long K(float f6) {
        if (f6 == 0.0f) {
            return y.INSTANCE.a();
        }
        return this.orientation == j1.Horizontal ? z.a(f6, 0.0f) : z.a(0.0f, f6);
    }

    public final boolean L(y1 scrollableState, j1 orientation, OverscrollEffect overscrollEffect, boolean reverseDirection, w0 flingBehavior, p2.b nestedScrollDispatcher) {
        boolean z6;
        boolean z7 = true;
        if (Intrinsics.areEqual(this.scrollableState, scrollableState)) {
            z6 = false;
        } else {
            this.scrollableState = scrollableState;
            z6 = true;
        }
        this.overscrollEffect = overscrollEffect;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z6 = true;
        }
        if (this.reverseDirection != reverseDirection) {
            this.reverseDirection = reverseDirection;
        } else {
            z7 = z6;
        }
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        return z7;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p002c0.o1
    public Object a(long j6, Continuation<? super y> continuation) throws Throwable {
        a aVar;
        c2 c2Var;
        Throwable th;
        Ref.LongRef longRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10081m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f10081m = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f10079k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10081m;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) aVar.f10078j;
            try {
                ResultKt.throwOnFailure(obj);
                c2Var = this;
                c2Var.isFlinging = false;
                return y.b(longRef.element);
            } catch (Throwable th2) {
                th = th2;
                c2Var = this;
                c2Var.isFlinging = false;
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = j6;
        this.isFlinging = true;
        try {
            r1 r1Var = r1.Default;
            c2Var = this;
            try {
                b bVar = c2Var.new b(longRef2, j6, null);
                aVar.f10078j = longRef2;
                aVar.f10081m = 1;
                if (c2Var.C(r1Var, bVar, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longRef = longRef2;
                c2Var.isFlinging = false;
                return y.b(longRef.element);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                c2Var.isFlinging = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            c2Var = this;
        }
    }

    @Override // p002c0.o1
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsFlinging() {
        return this.isFlinging;
    }

    @Override // p002c0.o1
    public long c(long scroll) {
        return this.scrollableState.isScrollInProgress() ? e2.e.INSTANCE.c() : t(scroll);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final y1 getScrollableState() {
        return this.scrollableState;
    }

    public final boolean w() {
        return this.orientation == j1.Vertical;
    }

    public final Object x(long j6, boolean z6, Continuation<? super Unit> continuation) {
        if (z6 && !p.h(this.flingBehavior)) {
            return Unit.INSTANCE;
        }
        long jG = G(j6);
        d dVar = new d(null);
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (overscrollEffect == null || !v()) {
            Object objInvoke = dVar.invoke(y.b(jG), continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        Object objMo5applyToFlingBMRW4eQ = overscrollEffect.mo5applyToFlingBMRW4eQ(jG, dVar, continuation);
        return objMo5applyToFlingBMRW4eQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo5applyToFlingBMRW4eQ : Unit.INSTANCE;
    }
}
