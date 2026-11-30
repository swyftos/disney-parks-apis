package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.s;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.u0;
import com.baidu.location.LocationConst;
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
import p002c0.a0;
import p002c0.d1;
import p002c0.h1;
import p002c0.i1;
import p002c0.j1;
import p002c0.q1;
import p002c0.u1;
import p002c0.v;
import p002c0.w0;
import p002c0.y1;
import p004d3.d0;
import p004d3.f0;
import p010y.w;
import q2.PointerInputChange;
import u2.r;
import u3.y;
import w2.c2;
import w2.d2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BO\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010\u001bJO\u0010-\u001a\u00020\u00192=\u0010,\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00190%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190*\u0012\u0006\u0012\u0004\u0018\u00010+0$H\u0096@¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00192\u0006\u0010/\u001a\u00020!H\u0016¢\u0006\u0004\b0\u0010\u001bJ\u0017\u00101\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010\u001bJ\u000f\u00102\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u00103JU\u00104\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0019H\u0016¢\u0006\u0004\b6\u0010\u001dJ\u000f\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u0010\u001dJ\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010;J'\u0010C\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0013\u0010F\u001a\u00020\u0019*\u00020EH\u0016¢\u0006\u0004\bF\u0010GR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010O\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u00103R\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fRH\u0010m\u001a4\u0012\u0013\u0012\u00110h¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(i\u0012\u0013\u0012\u00110h¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\u000e\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR4\u0010o\u001a \b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0*\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010r\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010q¨\u0006s"}, d2 = {"Landroidx/compose/foundation/gestures/s;", "Landroidx/compose/foundation/gestures/m;", "Lo2/e;", "Lw2/c2;", "Lw2/h;", "Lc0/i1;", "Lc0/y1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Lc0/w0;", "flingBehavior", "Lc0/j1;", "orientation", "", "enabled", "reverseDirection", "Le0/m;", "interactionSource", "Lc0/s;", "bringIntoViewSpec", "<init>", "(Lc0/y1;Landroidx/compose/foundation/OverscrollEffect;Lc0/w0;Lc0/j1;ZZLe0/m;Lc0/s;)V", "Lu3/y;", "velocity", "", "B3", "(J)V", "z3", "()V", "G3", "D3", "y3", "Le2/e;", "delta", "U", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/g$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "f3", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "j3", "k3", "o3", "()Z", "F3", "(Lc0/y1;Lc0/j1;Landroidx/compose/foundation/OverscrollEffect;ZZLc0/w0;Le0/m;Lc0/s;)V", "v2", "F", "Lo2/b;", "event", "K1", "(Landroid/view/KeyEvent;)Z", "k0", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "Lu3/r;", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "Ld3/f0;", "D0", "(Ld3/f0;)V", "m", "Landroidx/compose/foundation/OverscrollEffect;", "n", "Lc0/w0;", "o", "Z", "q2", "shouldAutoInvalidate", "Lp2/b;", "p", "Lp2/b;", "nestedScrollDispatcher", "Lc0/q1;", "q", "Lc0/q1;", "scrollableContainerNode", "Lc0/a0;", "r", "Lc0/a0;", "defaultFlingBehavior", "Lc0/c2;", "s", "Lc0/c2;", "scrollingLogic", "Lc0/u1;", "t", "Lc0/u1;", "nestedScrollConnection", "Lc0/v;", "u", "Lc0/v;", "contentInViewNode", "", "x", "y", "v", "Lkotlin/jvm/functions/Function2;", "scrollByAction", "w", "scrollByOffsetAction", "Lc0/d1;", "Lc0/d1;", "mouseWheelScrollingLogic", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n59#2:1071\n54#2:1077\n90#3:1072\n53#3,3:1074\n85#3:1078\n53#3,3:1080\n30#4:1073\n30#4:1079\n103#5:1083\n35#5,5:1084\n104#5:1089\n1#6:1090\n*S KotlinDebug\n*F\n+ 1 Scrollable.kt\nandroidx/compose/foundation/gestures/ScrollableNode\n*L\n455#1:1071\n466#1:1077\n455#1:1072\n464#1:1074,3\n466#1:1078\n475#1:1080,3\n464#1:1073\n475#1:1079\n505#1:1083\n505#1:1084,5\n505#1:1089\n*E\n"})
public final class s extends m implements o2.e, c2, w2.h, i1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private OverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private w0 flingBehavior;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final p2.b nestedScrollDispatcher;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final q1 scrollableContainerNode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final a0 defaultFlingBehavior;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final p002c0.c2 scrollingLogic;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final u1 nestedScrollConnection;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final v contentInViewNode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Function2<? super Float, ? super Float, Boolean> scrollByAction;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Function2<? super e2.e, ? super Continuation<? super e2.e>, ? extends Object> scrollByOffsetAction;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private d1 mouseWheelScrollingLogic;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/h1;", "", "<anonymous>", "(Lc0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3170j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f3171k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, Continuation<? super Unit>, Object> f3172l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p002c0.c2 f3173m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2<? super Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, p002c0.c2 c2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3172l = function2;
            this.f3173m = c2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(h1 h1Var, p002c0.c2 c2Var, androidx.compose.foundation.gestures.g.b bVar) {
            h1Var.a(c2Var.F(bVar.getDelta()), p2.e.INSTANCE.b());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3172l, this.f3173m, continuation);
            aVar.f3171k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3170j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final h1 h1Var = (h1) this.f3171k;
                Function2<Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f3172l;
                final p002c0.c2 c2Var = this.f3173m;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.r
                    public final Object invoke(Object obj2) {
                        return s.a.d(h1Var, c2Var, (g.b) obj2);
                    }
                };
                this.f3170j = 1;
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3174j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f3176l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j6, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f3176l = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new c(this.f3176l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3174j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p002c0.c2 c2Var = s.this.scrollingLogic;
                long j6 = this.f3176l;
                this.f3174j = 1;
                if (c2Var.x(j6, false, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3177j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f3179l;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/h1;", "", "<anonymous>", "(Lc0/h1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", f = "Scrollable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f3180j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f3181k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ long f3182l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f3182l = j6;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
                return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f3182l, continuation);
                aVar.f3181k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f3180j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((h1) this.f3181k).b(this.f3182l, p2.e.INSTANCE.b());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j6, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f3179l = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new d(this.f3179l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3177j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p002c0.c2 c2Var = s.this.scrollingLogic;
                r1 r1Var = r1.UserInput;
                a aVar = new a(this.f3179l, null);
                this.f3177j = 1;
                if (c2Var.C(r1Var, aVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3183j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f3185l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j6, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3185l = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new e(this.f3185l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3183j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p002c0.c2 c2Var = s.this.scrollingLogic;
                long j6 = this.f3185l;
                this.f3183j = 1;
                if (c2Var.x(j6, true, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3186j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3188l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ float f3189m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f6, float f7, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f3188l = f6;
            this.f3189m = f7;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new f(this.f3188l, this.f3189m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3186j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p002c0.c2 c2Var = s.this.scrollingLogic;
                float f6 = this.f3188l;
                float f7 = this.f3189m;
                long jE = e2.e.e((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
                this.f3186j = 1;
                if (p.n(c2Var, jE, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Le2/e;", "offset", "<anonymous>", "(Le2/e;)Le2/e;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", i = {}, l = {532}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<e2.e, Continuation<? super e2.e>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3190j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ long f3191k;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Object a(long j6, Continuation<? super e2.e> continuation) {
            return create(e2.e.d(j6), continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = s.this.new g(continuation);
            gVar.f3191k = ((e2.e) obj).getPackedValue();
            return gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((e2.e) obj).getPackedValue(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3190j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            long j6 = this.f3191k;
            p002c0.c2 c2Var = s.this.scrollingLogic;
            this.f3190j = 1;
            Object objN = p.n(c2Var, j6, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }
    }

    public s(y1 y1Var, OverscrollEffect overscrollEffect, w0 w0Var, j1 j1Var, boolean z6, boolean z7, e0.m mVar, p002c0.s sVar) {
        super(p.f(), z6, mVar, j1Var);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = w0Var;
        p2.b bVar = new p2.b();
        this.nestedScrollDispatcher = bVar;
        this.scrollableContainerNode = (q1) M2(new q1(z6));
        a0 a0Var = new a0(w.c(p.i()), null, 2, null);
        this.defaultFlingBehavior = a0Var;
        OverscrollEffect overscrollEffect2 = this.overscrollEffect;
        w0 w0Var2 = this.flingBehavior;
        p002c0.c2 c2Var = new p002c0.c2(y1Var, overscrollEffect2, w0Var2 == null ? a0Var : w0Var2, j1Var, z7, bVar, this, new Function0() { // from class: c0.v1
            public final Object invoke() {
                return Boolean.valueOf(s.C3(this.f10474a));
            }
        });
        this.scrollingLogic = c2Var;
        u1 u1Var = new u1(c2Var, z6);
        this.nestedScrollConnection = u1Var;
        v vVar = (v) M2(new v(j1Var, c2Var, z7, sVar));
        this.contentInViewNode = vVar;
        M2(p2.d.c(u1Var, bVar));
        M2(androidx.compose.ui.focus.p.b(androidx.compose.ui.focus.s.INSTANCE.b(), null, 2, null));
        M2(new l0.e(vVar));
        M2(new u0(new Function1() { // from class: c0.w1
            public final Object invoke(Object obj) {
                return s.v3(this.f10479a, (r) obj);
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
        this.scrollByAction = new Function2() { // from class: c0.x1
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(s.E3(this.f10483a, ((Float) obj).floatValue(), ((Float) obj2).floatValue()));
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
            this.defaultFlingBehavior.g(w2.k.l(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v3(s sVar, u2.r rVar) {
        sVar.contentInViewNode.g3(rVar);
        return Unit.INSTANCE;
    }

    private final void y3() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }

    private final void z3() {
        if (this.mouseWheelScrollingLogic == null) {
            this.mouseWheelScrollingLogic = new d1(this.scrollingLogic, p002c0.p.a(this), new b(this), w2.k.l(this));
        }
        d1 d1Var = this.mouseWheelScrollingLogic;
        if (d1Var != null) {
            d1Var.y(l2());
        }
    }

    @Override // w2.c2
    public void D0(f0 f0Var) {
        if (getEnabled() && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            D3();
        }
        Function2<? super Float, ? super Float, Boolean> function2 = this.scrollByAction;
        if (function2 != null) {
            d0.U(f0Var, null, function2, 1, null);
        }
        Function2<? super e2.e, ? super Continuation<? super e2.e>, ? extends Object> function3 = this.scrollByOffsetAction;
        if (function3 != null) {
            d0.V(f0Var, function3);
        }
    }

    @Override // w2.j, w2.x1
    public void F() {
        w0();
        G3();
        d1 d1Var = this.mouseWheelScrollingLogic;
        if (d1Var != null) {
            d1Var.D(w2.k.l(this));
        }
    }

    public final void F3(y1 state, j1 orientation, OverscrollEffect overscrollEffect, boolean enabled, boolean reverseDirection, w0 flingBehavior, e0.m interactionSource, p002c0.s bringIntoViewSpec) {
        boolean z6;
        if (getEnabled() != enabled) {
            this.nestedScrollConnection.a(enabled);
            this.scrollableContainerNode.N2(enabled);
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z7 = z6;
        boolean zL = this.scrollingLogic.L(state, orientation, overscrollEffect, reverseDirection, flingBehavior == null ? this.defaultFlingBehavior : flingBehavior, this.nestedScrollDispatcher);
        this.contentInViewNode.j3(orientation, reverseDirection, bringIntoViewSpec);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        q3(p.f(), enabled, interactionSource, this.scrollingLogic.w() ? j1.Vertical : j1.Horizontal, zL);
        if (z7) {
            y3();
            d2.b(this);
        }
    }

    @Override // o2.e
    public boolean K1(KeyEvent event) {
        long jE;
        if (!getEnabled()) {
            return false;
        }
        long jA = o2.d.a(event);
        o2.a.Companion companion = o2.a.INSTANCE;
        if ((!o2.a.q(jA, companion.l()) && !o2.a.q(o2.d.a(event), companion.m())) || !o2.c.e(o2.d.b(event), o2.c.INSTANCE.a()) || o2.d.e(event)) {
            return false;
        }
        if (this.scrollingLogic.w()) {
            int viewportSize = (int) (this.contentInViewNode.getViewportSize() & 4294967295L);
            jE = e2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(o2.a.q(o2.d.a(event), companion.m()) ? viewportSize : -viewportSize)) & 4294967295L));
        } else {
            int viewportSize2 = (int) (this.contentInViewNode.getViewportSize() >> 32);
            jE = e2.e.e((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(o2.a.q(o2.d.a(event), companion.m()) ? viewportSize2 : -viewportSize2)) << 32));
        }
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new d(jE, null), 3, (Object) null);
        return true;
    }

    @Override // p002c0.i1
    public void U(long delta) {
        if (getIsAttached()) {
            w2.k.e(this, delta);
        }
    }

    @Override // androidx.compose.foundation.gestures.m, w2.x1
    public void U1(q2.o pointerEvent, q2.q pass, long bounds) {
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((Boolean) g3().invoke(listC.get(i6))).booleanValue()) {
                super.U1(pointerEvent, pass, bounds);
                break;
            }
        }
        if (getEnabled()) {
            if (pass == q2.q.Initial && q2.s.i(pointerEvent.getType(), q2.s.INSTANCE.f())) {
                z3();
            }
            d1 d1Var = this.mouseWheelScrollingLogic;
            if (d1Var != null) {
                d1Var.x(pointerEvent, pass, bounds);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.m
    public Object f3(Function2<? super Function1<? super androidx.compose.foundation.gestures.g.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        p002c0.c2 c2Var = this.scrollingLogic;
        Object objC = c2Var.C(r1.UserInput, new a(function2, c2Var, null), continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.m
    public void j3(long startedPosition) {
    }

    @Override // o2.e
    public boolean k0(KeyEvent event) {
        return false;
    }

    @Override // androidx.compose.foundation.gestures.m
    public void k3(long velocity) {
        kotlinx.coroutines.i.d(this.nestedScrollDispatcher.e(), (CoroutineContext) null, (r0) null, new c(velocity, null), 3, (Object) null);
    }

    @Override // androidx.compose.foundation.gestures.m
    /* JADX INFO: renamed from: o3 */
    public boolean getStartDragImmediately() {
        return this.scrollingLogic.E();
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        G3();
        d1 d1Var = this.mouseWheelScrollingLogic;
        if (d1Var != null) {
            d1Var.D(w2.k.l(this));
        }
    }
}
