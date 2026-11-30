package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.s;
import androidx.compose.foundation.u0;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.a0;
import p001d0.d1;
import p001d0.d2;
import p001d0.h1;
import p001d0.i1;
import p001d0.j1;
import p001d0.r1;
import p001d0.v;
import p001d0.v1;
import p001d0.w0;
import p001d0.z1;
import p002g3.d0;
import p002g3.g0;
import p010z.w;
import t2.PointerInputChange;
import x2.r;
import x3.y;
import z2.c2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BO\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010\u001bJO\u0010-\u001a\u00020\u00192=\u0010,\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00190%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190*\u0012\u0006\u0012\u0004\u0018\u00010+0$H\u0096@¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00192\u0006\u0010/\u001a\u00020!H\u0016¢\u0006\u0004\b0\u0010\u001bJ\u0017\u00101\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010\u001bJ\u000f\u00102\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u00103JU\u00104\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u0010\u001dJ\u000f\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u0010\u001dJ\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010;J'\u0010C\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0013\u0010F\u001a\u00020\u0019*\u00020EH\u0016¢\u0006\u0004\bF\u0010GR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010O\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u00103R\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fRH\u0010m\u001a4\u0012\u0013\u0012\u00110h¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(i\u0012\u0013\u0012\u00110h¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\u000e\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR4\u0010o\u001a \b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0*\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010r\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010q¨\u0006s"}, d2 = {"Landroidx/compose/foundation/gestures/s;", "Landroidx/compose/foundation/gestures/m;", "Lr2/e;", "Lz2/c2;", "Lz2/h;", "Ld0/i1;", "Ld0/z1;", "state", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Ld0/w0;", "flingBehavior", "Ld0/j1;", "orientation", "", "enabled", "reverseDirection", "Lf0/m;", "interactionSource", "Ld0/s;", "bringIntoViewSpec", "<init>", "(Ld0/z1;Landroidx/compose/foundation/OverscrollEffect;Ld0/w0;Ld0/j1;ZZLf0/m;Ld0/s;)V", "Lx3/y;", "velocity", "", "B3", "(J)V", "z3", "()V", "G3", "D3", "y3", "Lh2/e;", "delta", "Y", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/g$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "f3", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "j3", "k3", "o3", "()Z", "F3", "(Ld0/z1;Ld0/j1;Landroidx/compose/foundation/OverscrollEffect;ZZLd0/w0;Lf0/m;Ld0/s;)V", "v2", "E", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "J1", "(Landroid/view/KeyEvent;)Z", "m0", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "Lx3/r;", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "Lg3/g0;", "C0", "(Lg3/g0;)V", "m", "Landroidx/compose/foundation/OverscrollEffect;", "n", "Ld0/w0;", "o", "Z", "q2", "shouldAutoInvalidate", "Ls2/b;", "p", "Ls2/b;", "nestedScrollDispatcher", "Ld0/r1;", "q", "Ld0/r1;", "scrollableContainerNode", "Ld0/a0;", "r", "Ld0/a0;", "defaultFlingBehavior", "Ld0/d2;", "s", "Ld0/d2;", "scrollingLogic", "Ld0/v1;", "t", "Ld0/v1;", "nestedScrollConnection", "Ld0/v;", "u", "Ld0/v;", "contentInViewNode", "", "x", "y", "v", "Lkotlin/jvm/functions/Function2;", "scrollByAction", "w", "scrollByOffsetAction", "Ld0/d1;", "Ld0/d1;", "mouseWheelScrollingLogic", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n59#2:1071\n54#2:1077\n90#3:1072\n53#3,3:1074\n85#3:1078\n53#3,3:1080\n30#4:1073\n30#4:1079\n103#5:1083\n35#5,5:1084\n104#5:1089\n1#6:1090\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n*L\n455#1:1071\n466#1:1077\n455#1:1072\n464#1:1074,3\n466#1:1078\n475#1:1080,3\n464#1:1073\n475#1:1079\n505#1:1083\n505#1:1084,5\n505#1:1089\n*E\n"})
public final class s extends m implements r2.e, c2, z2.h, i1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private w0 flingBehavior;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2.b nestedScrollDispatcher;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1 scrollableContainerNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0 defaultFlingBehavior;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d2 scrollingLogic;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v1 nestedScrollConnection;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v contentInViewNode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<? super Float, ? super Float, Boolean> scrollByAction;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<? super h2.e, ? super Continuation<? super h2.e>, ? extends Object> scrollByOffsetAction;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private d1 mouseWheelScrollingLogic;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/h1;", "", "<anonymous>", "(Ld0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3352o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3353p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, Continuation<? super Unit>, Object> f3354q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d2 f3355r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2<? super Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, d2 d2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3354q = function2;
            this.f3355r = d2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(h1 h1Var, d2 d2Var, androidx.compose.foundation.gestures.g.b bVar) {
            h1Var.a(d2Var.F(bVar.getDelta()), s2.e.INSTANCE.c());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3354q, this.f3355r, continuation);
            aVar.f3353p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3352o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final h1 h1Var = (h1) this.f3353p;
                Function2<Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f3354q;
                final d2 d2Var = this.f3355r;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.r
                    public final Object invoke(Object obj2) {
                        return s.a.d(h1Var, d2Var, (g.b) obj2);
                    }
                };
                this.f3352o = 1;
                if (function2.invoke(function1, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends AdaptedFunctionReference implements Function2<y, Continuation<? super Unit>, Object>, SuspendFunction {
        b(Object obj) {
            super(2, obj, s.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
        }

        public final Object a(long j6, Continuation<? super Unit> continuation) {
            return s.A3((s) ((AdaptedFunctionReference) this).receiver, j6, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((y) obj).getPackedValue(), (Continuation) obj2);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3356o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f3358q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j6, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f3358q = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new c(this.f3358q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3356o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d2 d2Var = s.this.scrollingLogic;
                long j6 = this.f3358q;
                this.f3356o = 1;
                if (d2Var.x(j6, false, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", f = "Scrollable.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3359o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f3361q;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/h1;", "", "<anonymous>", "(Ld0/h1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f3362o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f3363p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ long f3364q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f3364q = j6;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
                return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f3364q, continuation);
                aVar.f3363p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f3362o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((h1) this.f3363p).b(this.f3364q, s2.e.INSTANCE.c());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j6, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f3361q = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new d(this.f3361q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3359o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d2 d2Var = s.this.scrollingLogic;
                androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.UserInput;
                a aVar = new a(this.f3361q, null);
                this.f3359o = 1;
                if (d2Var.C(r1Var, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onWheelScrollStopped$1", f = "Scrollable.kt", i = {}, l = {357}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3365o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f3367q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j6, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3367q = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new e(this.f3367q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3365o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d2 d2Var = s.this.scrollingLogic;
                long j6 = this.f3367q;
                this.f3365o = 1;
                if (d2Var.x(j6, true, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", i = {}, l = {528}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode$setScrollSemanticsActions$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1070:1\n30#2:1071\n53#3,3:1072\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode$setScrollSemanticsActions$1$1\n*L\n528#1:1071\n528#1:1072,3\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3368o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f3370q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f3371r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f6, float f7, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f3370q = f6;
            this.f3371r = f7;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new f(this.f3370q, this.f3371r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3368o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d2 d2Var = s.this.scrollingLogic;
                float f6 = this.f3370q;
                float f7 = this.f3371r;
                long jE = h2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
                this.f3368o = 1;
                if (p.n(d2Var, jE, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh2/e;", "offset", "<anonymous>", "(Lh2/e;)Lh2/e;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {532}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<h2.e, Continuation<? super h2.e>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3372o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ long f3373p;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Object a(long j6, Continuation<? super h2.e> continuation) {
            return create(h2.e.d(j6), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = s.this.new g(continuation);
            gVar.f3373p = ((h2.e) obj).getPackedValue();
            return gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((h2.e) obj).getPackedValue(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3372o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            long j6 = this.f3373p;
            d2 d2Var = s.this.scrollingLogic;
            this.f3372o = 1;
            Object objN = p.n(d2Var, j6, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }
    }

    public s(@NotNull z1 z1Var, @Nullable OverscrollEffect overscrollEffect, @Nullable w0 w0Var, @NotNull j1 j1Var, boolean z5, boolean z6, @Nullable f0.m mVar, @Nullable p001d0.s sVar) {
        super(p.f(), z5, mVar, j1Var);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = w0Var;
        s2.b bVar = new s2.b();
        this.nestedScrollDispatcher = bVar;
        this.scrollableContainerNode = (r1) M2(new r1(z5));
        a0 a0Var = new a0(w.c(p.i()), null, 2, null);
        this.defaultFlingBehavior = a0Var;
        OverscrollEffect overscrollEffect2 = this.overscrollEffect;
        w0 w0Var2 = this.flingBehavior;
        d2 d2Var = new d2(z1Var, overscrollEffect2, w0Var2 == null ? a0Var : w0Var2, j1Var, z6, bVar, this, new Function0() { // from class: d0.w1
            public final Object invoke() {
                return Boolean.valueOf(s.C3(this.f10979a));
            }
        });
        this.scrollingLogic = d2Var;
        v1 v1Var = new v1(d2Var, z5);
        this.nestedScrollConnection = v1Var;
        v vVar = (v) M2(new v(j1Var, d2Var, z6, sVar));
        this.contentInViewNode = vVar;
        M2(s2.d.c(v1Var, bVar));
        M2(androidx.compose.ui.focus.p.b(androidx.compose.ui.focus.s.INSTANCE.b(), null, 2, null));
        M2(new m0.e(vVar));
        M2(new u0(new Function1() { // from class: d0.x1
            public final Object invoke(Object obj) {
                return s.v3(this.f10983a, (r) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object A3(s sVar, long j6, Continuation continuation) {
        sVar.B3(j6);
        return Unit.INSTANCE;
    }

    private final void B3(long velocity) {
        kotlinx.coroutines.i.d(this.nestedScrollDispatcher.e(), (CoroutineContext) null, (r0) null, new e(velocity, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C3(s sVar) {
        return sVar.getIsAttached();
    }

    private final void D3() {
        this.scrollByAction = new Function2() { // from class: d0.y1
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(s.E3(this.f11000a, ((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            }
        };
        this.scrollByOffsetAction = new g(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E3(s sVar, float f6, float f7) {
        kotlinx.coroutines.i.d(sVar.l2(), (CoroutineContext) null, (r0) null, sVar.new f(f6, f7, null), 3, (Object) null);
        return true;
    }

    private final void G3() {
        if (getIsAttached()) {
            this.defaultFlingBehavior.g(z2.k.l(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v3(s sVar, x2.r rVar) {
        sVar.contentInViewNode.g3(rVar);
        return Unit.INSTANCE;
    }

    private final void y3() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }

    private final void z3() {
        if (this.mouseWheelScrollingLogic == null) {
            this.mouseWheelScrollingLogic = new d1(this.scrollingLogic, p001d0.p.a(this), new b(this), z2.k.l(this));
        }
        d1 d1Var = this.mouseWheelScrollingLogic;
        if (d1Var != null) {
            d1Var.y(l2());
        }
    }

    @Override // z2.c2
    public void C0(@NotNull g0 g0Var) {
        if (getEnabled() && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            D3();
        }
        Function2<? super Float, ? super Float, Boolean> function2 = this.scrollByAction;
        if (function2 != null) {
            d0.W(g0Var, null, function2, 1, null);
        }
        Function2<? super h2.e, ? super Continuation<? super h2.e>, ? extends Object> function3 = this.scrollByOffsetAction;
        if (function3 != null) {
            d0.X(g0Var, function3);
        }
    }

    @Override // z2.j, z2.x1
    public void E() {
        t0();
        G3();
        d1 d1Var = this.mouseWheelScrollingLogic;
        if (d1Var != null) {
            d1Var.D(z2.k.l(this));
        }
    }

    public final void F3(@NotNull z1 state, @NotNull j1 orientation, @Nullable OverscrollEffect overscrollEffect, boolean enabled, boolean reverseDirection, @Nullable w0 flingBehavior, @Nullable f0.m interactionSource, @Nullable p001d0.s bringIntoViewSpec) {
        boolean z5;
        if (getEnabled() != enabled) {
            this.nestedScrollConnection.a(enabled);
            this.scrollableContainerNode.N2(enabled);
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z6 = z5;
        boolean zL = this.scrollingLogic.L(state, orientation, overscrollEffect, reverseDirection, flingBehavior == null ? this.defaultFlingBehavior : flingBehavior, this.nestedScrollDispatcher);
        this.contentInViewNode.j3(orientation, reverseDirection, bringIntoViewSpec);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        q3(p.f(), enabled, interactionSource, this.scrollingLogic.w() ? j1.Vertical : j1.Horizontal, zL);
        if (z6) {
            y3();
            z2.d2.b(this);
        }
    }

    @Override // r2.e
    public boolean J1(@NotNull KeyEvent event) {
        long jE;
        if (!getEnabled()) {
            return false;
        }
        long jA = r2.d.a(event);
        r2.a.Companion companion = r2.a.INSTANCE;
        if ((!r2.a.s(jA, companion.n()) && !r2.a.s(r2.d.a(event), companion.o())) || !r2.c.e(r2.d.b(event), r2.c.INSTANCE.a()) || r2.d.e(event)) {
            return false;
        }
        if (this.scrollingLogic.w()) {
            int viewportSize = (int) (this.contentInViewNode.getViewportSize() & 4294967295L);
            jE = h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(r2.a.s(r2.d.a(event), companion.o()) ? viewportSize : -viewportSize)) & 4294967295L));
        } else {
            int viewportSize2 = (int) (this.contentInViewNode.getViewportSize() >> 32);
            jE = h2.e.e((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(r2.a.s(r2.d.a(event), companion.o()) ? viewportSize2 : -viewportSize2)) << 32));
        }
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new d(jE, null), 3, (Object) null);
        return true;
    }

    @Override // p001d0.i1
    public void Y(long delta) {
        if (getIsAttached()) {
            z2.k.e(this, delta);
        }
    }

    @Override // androidx.compose.foundation.gestures.m, z2.x1
    public void d1(@NotNull t2.o pointerEvent, @NotNull t2.q pass, long bounds) {
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((Boolean) g3().invoke(listC.get(i6))).booleanValue()) {
                super.d1(pointerEvent, pass, bounds);
                break;
            }
        }
        if (getEnabled()) {
            if (pass == t2.q.Initial && t2.s.i(pointerEvent.getType(), t2.s.INSTANCE.f())) {
                z3();
            }
            d1 d1Var = this.mouseWheelScrollingLogic;
            if (d1Var != null) {
                d1Var.x(pointerEvent, pass, bounds);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.m
    @Nullable
    public Object f3(@NotNull Function2<? super Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        d2 d2Var = this.scrollingLogic;
        Object objC = d2Var.C(androidx.compose.foundation.r1.UserInput, new a(function2, d2Var, null), continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.m
    public void j3(long startedPosition) {
    }

    @Override // androidx.compose.foundation.gestures.m
    public void k3(long velocity) {
        kotlinx.coroutines.i.d(this.nestedScrollDispatcher.e(), (CoroutineContext) null, (r0) null, new c(velocity, null), 3, (Object) null);
    }

    @Override // r2.e
    public boolean m0(@NotNull KeyEvent event) {
        return false;
    }

    @Override // androidx.compose.foundation.gestures.m
    /* JADX INFO: renamed from: o3 */
    public boolean getStartDragImmediately() {
        return this.scrollingLogic.E();
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        G3();
        d1 d1Var = this.mouseWheelScrollingLogic;
        if (d1Var != null) {
            d1Var.D(z2.k.l(this));
        }
    }
}
