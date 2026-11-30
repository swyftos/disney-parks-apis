package f3;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.ScrollAxisRange;
import p002g3.a0;
import p002g3.v;
import p008n1.t1;
import x3.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lf3/b;", "Landroid/view/ScrollCaptureCallback;", "Lg3/v;", "node", "Lx3/p;", "viewportBoundsInWindow", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lf3/b$a;", "listener", "Landroid/view/View;", "composeView", "<init>", "(Lg3/v;Lx3/p;Lkotlinx/coroutines/p0;Lf3/b$a;Landroid/view/View;)V", "Landroid/view/ScrollCaptureSession;", "session", "captureArea", "e", "(Landroid/view/ScrollCaptureSession;Lx3/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "signal", "Ljava/util/function/Consumer;", "Landroid/graphics/Rect;", "onReady", "", "onScrollCaptureSearch", "(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V", "Ljava/lang/Runnable;", "onScrollCaptureStart", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V", "onComplete", "onScrollCaptureImageRequest", "(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V", "onScrollCaptureEnd", "(Ljava/lang/Runnable;)V", "a", "Lg3/v;", "b", "Lx3/p;", "c", "Lf3/b$a;", "d", "Landroid/view/View;", "Lkotlinx/coroutines/p0;", "Lf3/f;", "f", "Lf3/f;", "scrollTracker", "", "g", "I", "requestCount", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v node;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p viewportBoundsInWindow;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a listener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final View composeView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 coroutineScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final f3.f scrollTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int requestCount;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lf3/b$a;", "", "", "b", "()V", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: f3.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
    static final class C0151b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11386o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Runnable f11388q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0151b(Runnable runnable, Continuation<? super C0151b> continuation) {
            super(2, continuation);
            this.f11388q = runnable;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0151b(this.f11388q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11386o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f3.f fVar = b.this.scrollTracker;
                this.f11386o = 1;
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
            this.f11388q.run();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11389o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ScrollCaptureSession f11391q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Rect f11392r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Consumer<Rect> f11393s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11391q = scrollCaptureSession;
            this.f11392r = rect;
            this.f11393s = consumer;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(this.f11391q, this.f11392r, this.f11393s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11389o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                ScrollCaptureSession scrollCaptureSession = this.f11391q;
                p pVarD = p1.d(this.f11392r);
                this.f11389o = 1;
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
            this.f11393s.accept(p1.b((p) obj));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {132, 135}, m = "onScrollCaptureImageRequest", n = {"session", "captureArea", "targetMin", "targetMax", "session", "captureArea", "targetMin", "targetMax"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11394o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11395p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f11396q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f11397r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f11398s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f11400u;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11398s = obj;
            this.f11400u |= androidx.customview.widget.a.INVALID_ID;
            return b.this.e(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(J)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<Long, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f11401l = new e();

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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f11402o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f11403p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ float f11404q;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Object a(float f6, Continuation<? super Float> continuation) {
            return create(Float.valueOf(f6), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = b.this.new f(continuation);
            fVar.f11404q = ((Number) obj).floatValue();
            return fVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).floatValue(), (Continuation) obj2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            boolean z5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11403p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                float f6 = this.f11404q;
                Function2<h2.e, Continuation<? super h2.e>, Object> function2C = j.c(b.this.node);
                if (function2C == null) {
                    w2.a.c("Required value was null.");
                    throw new KotlinNothingValueException();
                }
                boolean reverseScrolling = ((ScrollAxisRange) b.this.node.getUnmergedConfig().j(a0.f11569a.O())).getReverseScrolling();
                if (reverseScrolling) {
                    f6 = -f6;
                }
                h2.e eVarD = h2.e.d(h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)));
                this.f11402o = reverseScrolling;
                this.f11403p = 1;
                obj = function2C.invoke(eVarD, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z5 = reverseScrolling;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z5 = this.f11402o;
                ResultKt.throwOnFailure(obj);
            }
            long packedValue = ((h2.e) obj).getPackedValue();
            return Boxing.boxFloat(z5 ? -Float.intBitsToFloat((int) (packedValue & 4294967295L)) : Float.intBitsToFloat((int) (packedValue & 4294967295L)));
        }
    }

    public b(@NotNull v vVar, @NotNull p pVar, @NotNull p0 p0Var, @NotNull a aVar, @NotNull View view) {
        this.node = vVar;
        this.viewportBoundsInWindow = pVar;
        this.listener = aVar;
        this.composeView = view;
        this.coroutineScope = q0.j(p0Var, f3.e.f11408a);
        this.scrollTracker = new f3.f(pVar.f(), new f(null));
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
            int i8 = dVar.f11400u;
            if ((i8 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar.f11400u = i8 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f11398s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = dVar.f11400u;
        if (i9 == 0) {
            ResultKt.throwOnFailure(obj);
            top = pVar.getTop();
            bottom = pVar.getBottom();
            f3.f fVar = this.scrollTracker;
            dVar.f11394o = scrollCaptureSession;
            dVar.f11395p = pVar;
            dVar.f11396q = top;
            dVar.f11397r = bottom;
            dVar.f11400u = 1;
            if (fVar.f(top, bottom, dVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i9 == 1) {
            int i10 = dVar.f11397r;
            int i11 = dVar.f11396q;
            p pVar3 = (p) dVar.f11395p;
            ScrollCaptureSession scrollCaptureSessionA = f3.a.a(dVar.f11394o);
            ResultKt.throwOnFailure(obj);
            top = i11;
            pVar = pVar3;
            bottom = i10;
            scrollCaptureSession = scrollCaptureSessionA;
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i7 = dVar.f11397r;
            i6 = dVar.f11396q;
            p pVar4 = (p) dVar.f11395p;
            ScrollCaptureSession scrollCaptureSessionA2 = f3.a.a(dVar.f11394o);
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
        e eVar = e.f11401l;
        dVar.f11394o = scrollCaptureSession;
        dVar.f11395p = pVar;
        dVar.f11396q = top;
        dVar.f11397r = bottom;
        dVar.f11400u = 2;
        if (t1.c(eVar, dVar) != coroutine_suspended) {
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

    public void onScrollCaptureEnd(@NotNull Runnable onReady) {
        kotlinx.coroutines.i.d(this.coroutineScope, r2.f, (r0) null, new C0151b(onReady, null), 2, (Object) null);
    }

    public void onScrollCaptureImageRequest(@NotNull ScrollCaptureSession session, @NotNull CancellationSignal signal, @NotNull Rect captureArea, @NotNull Consumer<Rect> onComplete) {
        f3.d.c(this.coroutineScope, signal, new c(session, captureArea, onComplete, null));
    }

    public void onScrollCaptureSearch(@NotNull CancellationSignal signal, @NotNull Consumer<Rect> onReady) {
        onReady.accept(p1.b(this.viewportBoundsInWindow));
    }

    public void onScrollCaptureStart(@NotNull ScrollCaptureSession session, @NotNull CancellationSignal signal, @NotNull Runnable onReady) {
        this.scrollTracker.d();
        this.requestCount = 0;
        this.listener.b();
        onReady.run();
    }
}
