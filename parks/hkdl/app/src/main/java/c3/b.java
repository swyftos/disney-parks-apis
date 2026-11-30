package c3;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import androidx.compose.ui.graphics.p1;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.r2;
import p004d3.ScrollAxisRange;
import p004d3.a0;
import p004d3.v;
import p008k1.g1;
import u3.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lc3/b;", "Landroid/view/ScrollCaptureCallback;", "Ld3/v;", "node", "Lu3/p;", "viewportBoundsInWindow", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lc3/b$a;", "listener", "Landroid/view/View;", "composeView", "<init>", "(Ld3/v;Lu3/p;Lkotlinx/coroutines/p0;Lc3/b$a;Landroid/view/View;)V", "Landroid/view/ScrollCaptureSession;", "session", "captureArea", "e", "(Landroid/view/ScrollCaptureSession;Lu3/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "signal", "Ljava/util/function/Consumer;", "Landroid/graphics/Rect;", "onReady", "", "onScrollCaptureSearch", "(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V", "Ljava/lang/Runnable;", "onScrollCaptureStart", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V", "onComplete", "onScrollCaptureImageRequest", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V", "onScrollCaptureEnd", "(Ljava/lang/Runnable;)V", "a", "Ld3/v;", "b", "Lu3/p;", "c", "Lc3/b$a;", "d", "Landroid/view/View;", "Lkotlinx/coroutines/p0;", "Lc3/f;", "f", "Lc3/f;", "scrollTracker", "", "g", "I", "requestCount", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v node;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p viewportBoundsInWindow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a listener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final View composeView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p0 coroutineScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c3.f scrollTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int requestCount;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lc3/b$a;", "", "", "b", "()V", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: c3.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
    static final class C0151b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10527j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Runnable f10529l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0151b(Runnable runnable, Continuation<? super C0151b> continuation) {
            super(2, continuation);
            this.f10529l = runnable;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0151b(this.f10529l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10527j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                c3.f fVar = b.this.scrollTracker;
                this.f10527j = 1;
                if (fVar.g(0.0f, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            b.this.listener.a();
            this.f10529l.run();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10530j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ ScrollCaptureSession f10532l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Rect f10533m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Consumer<Rect> f10534n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f10532l = scrollCaptureSession;
            this.f10533m = rect;
            this.f10534n = consumer;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(this.f10532l, this.f10533m, this.f10534n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10530j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                ScrollCaptureSession scrollCaptureSession = this.f10532l;
                p pVarD = p1.d(this.f10533m);
                this.f10530j = 1;
                obj = bVar.e(scrollCaptureSession, pVarD, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f10534n.accept(p1.b((p) obj));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {132, 135}, m = "onScrollCaptureImageRequest", n = {"session", "captureArea", "targetMin", "targetMax", "session", "captureArea", "targetMin", "targetMax"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10535j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10536k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10537l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f10538m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f10539n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10541p;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10539n = obj;
            this.f10541p |= Integer.MIN_VALUE;
            return b.this.e(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<Long, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f10542a = new e();

        e() {
            super(1);
        }

        public final void a(long j6) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).longValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "delta"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", f = "ComposeScrollCaptureCallback.android.kt", i = {0}, l = {88}, m = "invokeSuspend", n = {"reverseScrolling"}, s = {"Z$0"})
    @SourceDebugExtension({"SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,307:1\n91#2,5:308\n30#3:313\n53#4,3:314\n70#4:318\n69#5:317\n22#6:319\n*S KotlinDebug\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n*L\n75#1:308,5\n88#1:313\n88#1:314,3\n89#1:318\n89#1:317\n89#1:319\n*E\n"})
    static final class f extends SuspendLambda implements Function2<Float, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f10543j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f10544k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ float f10545l;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Object a(float f6, Continuation<? super Float> continuation) {
            return create(Float.valueOf(f6), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = b.this.new f(continuation);
            fVar.f10545l = ((Number) obj).floatValue();
            return fVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).floatValue(), (Continuation) obj2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            boolean z6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10544k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                float f6 = this.f10545l;
                Function2<e2.e, Continuation<? super e2.e>, Object> function2C = j.c(b.this.node);
                if (function2C == null) {
                    t2.a.c("Required value was null.");
                    throw new KotlinNothingValueException();
                }
                boolean reverseScrolling = ((ScrollAxisRange) b.this.node.getUnmergedConfig().i(a0.f11719a.O())).getReverseScrolling();
                if (reverseScrolling) {
                    f6 = -f6;
                }
                e2.e eVarD = e2.e.d(e2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)));
                this.f10543j = reverseScrolling;
                this.f10544k = 1;
                obj = function2C.invoke(eVarD, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z6 = reverseScrolling;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z6 = this.f10543j;
                ResultKt.throwOnFailure(obj);
            }
            long packedValue = ((e2.e) obj).getPackedValue();
            return Boxing.boxFloat(z6 ? -Float.intBitsToFloat((int) (packedValue & 4294967295L)) : Float.intBitsToFloat((int) (packedValue & 4294967295L)));
        }
    }

    public b(v vVar, p pVar, p0 p0Var, a aVar, View view) {
        this.node = vVar;
        this.viewportBoundsInWindow = pVar;
        this.listener = aVar;
        this.composeView = view;
        this.coroutineScope = q0.j(p0Var, c3.e.f10549a);
        this.scrollTracker = new c3.f(pVar.f(), new f(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ScrollCaptureSession scrollCaptureSession, p pVar, Continuation<? super p> continuation) {
        d dVar;
        int top;
        int bottom;
        p pVar2;
        int i6;
        ScrollCaptureSession scrollCaptureSession2;
        int i7;
        int iC;
        int iC2;
        p pVarC;
        Canvas canvasLockHardwareCanvas;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i8 = dVar.f10541p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                dVar.f10541p = i8 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f10539n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = dVar.f10541p;
        if (i9 == 0) {
            ResultKt.throwOnFailure(obj);
            top = pVar.getTop();
            bottom = pVar.getBottom();
            c3.f fVar = this.scrollTracker;
            dVar.f10535j = scrollCaptureSession;
            dVar.f10536k = pVar;
            dVar.f10537l = top;
            dVar.f10538m = bottom;
            dVar.f10541p = 1;
            if (fVar.f(top, bottom, dVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i9 == 1) {
            int i10 = dVar.f10538m;
            int i11 = dVar.f10537l;
            p pVar3 = (p) dVar.f10536k;
            ScrollCaptureSession scrollCaptureSessionA = c3.a.a(dVar.f10535j);
            ResultKt.throwOnFailure(obj);
            top = i11;
            pVar = pVar3;
            bottom = i10;
            scrollCaptureSession = scrollCaptureSessionA;
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i7 = dVar.f10538m;
            i6 = dVar.f10537l;
            p pVar4 = (p) dVar.f10536k;
            ScrollCaptureSession scrollCaptureSessionA2 = c3.a.a(dVar.f10535j);
            ResultKt.throwOnFailure(obj);
            scrollCaptureSession2 = scrollCaptureSessionA2;
            pVar2 = pVar4;
        }
        iC = this.scrollTracker.c(i6);
        iC2 = this.scrollTracker.c(i7);
        pVarC = p.c(pVar2, 0, iC, 0, iC2, 5, null);
        if (iC == iC2) {
            return p.INSTANCE.a();
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-pVarC.getLeft(), -pVarC.getTop());
            canvasLockHardwareCanvas.translate(-this.viewportBoundsInWindow.getLeft(), -this.viewportBoundsInWindow.getTop());
            this.composeView.getRootView().draw(canvasLockHardwareCanvas);
            return pVarC.m(0, MathKt.roundToInt(this.scrollTracker.getScrollAmount()));
        } finally {
            scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        e eVar = e.f10542a;
        dVar.f10535j = scrollCaptureSession;
        dVar.f10536k = pVar;
        dVar.f10537l = top;
        dVar.f10538m = bottom;
        dVar.f10541p = 2;
        if (g1.c(eVar, dVar) != coroutine_suspended) {
            pVar2 = pVar;
            i6 = top;
            scrollCaptureSession2 = scrollCaptureSession;
            i7 = bottom;
            iC = this.scrollTracker.c(i6);
            iC2 = this.scrollTracker.c(i7);
            pVarC = p.c(pVar2, 0, iC, 0, iC2, 5, null);
            if (iC == iC2) {
                return p.INSTANCE.a();
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-pVarC.getLeft(), -pVarC.getTop());
            canvasLockHardwareCanvas.translate(-this.viewportBoundsInWindow.getLeft(), -this.viewportBoundsInWindow.getTop());
            this.composeView.getRootView().draw(canvasLockHardwareCanvas);
            return pVarC.m(0, MathKt.roundToInt(this.scrollTracker.getScrollAmount()));
        }
        return coroutine_suspended;
    }

    public void onScrollCaptureEnd(Runnable onReady) {
        kotlinx.coroutines.i.d(this.coroutineScope, r2.a, (r0) null, new C0151b(onReady, null), 2, (Object) null);
    }

    public void onScrollCaptureImageRequest(ScrollCaptureSession session, CancellationSignal signal, Rect captureArea, Consumer<Rect> onComplete) {
        c3.d.c(this.coroutineScope, signal, new c(session, captureArea, onComplete, null));
    }

    public void onScrollCaptureSearch(CancellationSignal signal, Consumer<Rect> onReady) {
        onReady.accept(p1.b(this.viewportBoundsInWindow));
    }

    public void onScrollCaptureStart(ScrollCaptureSession session, CancellationSignal signal, Runnable onReady) {
        this.scrollTracker.d();
        this.requestCount = 0;
        this.listener.b();
        onReady.run();
    }
}
