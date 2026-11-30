package p004i1;

import a0.k;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import h2.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import m1.x0;
import org.jetbrains.annotations.NotNull;
import p001d0.e2;
import p001d0.k1;
import p001d0.l0;
import p008n1.b2;
import p008n1.q4;
import t2.PointerInputChange;
import t2.j0;
import t2.o;
import t2.q;
import t2.t0;
import t2.v0;
import x3.d;
import x3.n;
import x3.s;
import z2.d0;
import z2.h;
import z2.m;
import z2.x1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R+\u00104\u001a\u00020-2\u0006\u0010.\u001a\u00020-8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0014R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010=\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Li1/z1;", "Lz2/m;", "Lz2/x1;", "Lz2/h;", "Lz2/d0;", "Li1/i;", "state", "", "autoSwitchToMinute", "Li1/bi;", "selection", "La0/k;", "", "animationSpec", "<init>", "(Li1/i;ZILa0/k;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx3/r;", "size", "", "t", "(J)V", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "t0", "()V", "e3", "(Li1/i;ZILa0/k;)V", "c", "Li1/i;", "d", "Z", "e", "I", "f", "La0/k;", "g", "F", "offsetX", "h", "offsetY", "Lx3/n;", "<set-?>", "i", "Ln1/b2;", "b3", "()J", "d3", "center", "Lt2/v0;", "j", "Lt2/v0;", "pointerInputTapNode", "k", "pointerInputDragNode", "c3", "()F", "maxDist", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2144:1\n85#2:2145\n117#2,2:2146\n1#3:2148\n54#4:2149\n85#5:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n*L\n1491#1:2145\n1491#1:2146,2\n1553#1:2149\n1553#1:2150\n*E\n"})
public final class z1 extends m implements x1, h, d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean autoSwitchToMinute;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int selection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k<Float> animationSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float offsetX;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float offsetY;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 center;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v0 pointerInputTapNode;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v0 pointerInputDragNode;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: i1.z1$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", f = "TimePicker.kt", i = {}, l = {1532}, m = "invokeSuspend", n = {}, s = {})
        static final class C0194a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f15882o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ z1 f15883p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0194a(z1 z1Var, Continuation<? super C0194a> continuation) {
                super(2, continuation);
                this.f15883p = z1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0194a(this.f15883p, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15882o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.f15883p.autoSwitchToMinute) {
                        this.f15883p.state.b(bi.INSTANCE.b());
                    }
                    i iVar = this.f15883p.state;
                    k<Float> kVar = this.f15883p.animationSpec;
                    this.f15882o = 1;
                    if (iVar.z(kVar, this) == coroutine_suspended) {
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
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", f = "TimePicker.kt", i = {}, l = {1539}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n*L\n1537#1:2145\n1538#1:2148\n1537#1:2146\n1538#1:2149\n1537#1:2147\n1538#1:2150\n*E\n"})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f15884o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ z1 f15885p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ e f15886q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(z1 z1Var, e eVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f15885p = z1Var;
                this.f15886q = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f15885p, this.f15886q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                b bVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15884o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.f15885p.offsetX += Float.intBitsToFloat((int) (this.f15886q.getPackedValue() >> 32));
                    this.f15885p.offsetY += Float.intBitsToFloat((int) (this.f15886q.getPackedValue() & 4294967295L));
                    i iVar = this.f15885p.state;
                    float fY0 = th.Y0(this.f15885p.offsetY - n.j(this.f15885p.b3()), this.f15885p.offsetX - n.i(this.f15885p.b3()));
                    k kVar = this.f15885p.animationSpec;
                    this.f15884o = 1;
                    bVar = this;
                    if (i.B(iVar, fY0, kVar, false, bVar, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    bVar = this;
                }
                th.h1(bVar.f15885p.state, bVar.f15885p.offsetX, bVar.f15885p.offsetY, bVar.f15885p.c3(), bVar.f15885p.b3());
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(z1 z1Var) {
            i.d(z1Var.l2(), (CoroutineContext) null, (r0) null, new C0194a(z1Var, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(z1 z1Var, PointerInputChange pointerInputChange, e eVar) {
            i.d(z1Var.l2(), (CoroutineContext) null, (r0) null, new b(z1Var, eVar, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final z1 z1Var = z1.this;
            Function0 function0 = new Function0() { // from class: i1.x1
                public final Object invoke() {
                    return z1.a.c(z1Var);
                }
            };
            final z1 z1Var2 = z1.this;
            Object objP = l0.p(j0Var, null, function0, null, new Function2() { // from class: i1.y1
                public final Object invoke(Object obj, Object obj2) {
                    return z1.a.d(z1Var2, (PointerInputChange) obj, (e) obj2);
                }
            }, continuation, 5, null);
            return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "it", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$1\n*L\n1504#1:2145\n1505#1:2148\n1504#1:2146\n1505#1:2149\n1504#1:2147\n1505#1:2150\n*E\n"})
        static final class a extends SuspendLambda implements Function3<k1, e, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f15888o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ long f15889p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ z1 f15890q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z1 z1Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f15890q = z1Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m65invoked4ec7I((k1) obj, ((e) obj2).getPackedValue(), (Continuation) obj3);
            }

            /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m65invoked4ec7I(k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f15890q, continuation);
                aVar.f15889p = j6;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f15888o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                long j6 = this.f15889p;
                this.f15890q.offsetX = Float.intBitsToFloat((int) (j6 >> 32));
                this.f15890q.offsetY = Float.intBitsToFloat((int) (j6 & 4294967295L));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: i1.z1$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1", f = "TimePicker.kt", i = {}, l = {1509}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n*L\n1510#1:2145\n1511#1:2148\n1510#1:2146\n1511#1:2149\n1510#1:2147\n1511#1:2150\n*E\n"})
        static final class C0195b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f15891o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ z1 f15892p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ e f15893q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0195b(z1 z1Var, e eVar, Continuation<? super C0195b> continuation) {
                super(2, continuation);
                this.f15892p = z1Var;
                this.f15893q = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0195b(this.f15892p, this.f15893q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15891o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVar = this.f15892p.state;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f15893q.getPackedValue() >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f15893q.getPackedValue() & 4294967295L));
                    float fC3 = this.f15892p.c3();
                    boolean z5 = this.f15892p.autoSwitchToMinute;
                    long jB3 = this.f15892p.b3();
                    k kVar = this.f15892p.animationSpec;
                    this.f15891o = 1;
                    if (th.j1(iVar, fIntBitsToFloat, fIntBitsToFloat2, fC3, z5, jB3, kVar, this) == coroutine_suspended) {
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

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(z1 z1Var, e eVar) {
            i.d(z1Var.l2(), (CoroutineContext) null, (r0) null, new C0195b(z1Var, eVar, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(z1.this, null);
            final z1 z1Var = z1.this;
            Object objK = e2.k(j0Var, null, null, aVar, new Function1() { // from class: i1.a2
                public final Object invoke(Object obj) {
                    return z1.b.b(z1Var, (e) obj);
                }
            }, continuation, 3, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$updateNode$1", f = "TimePicker.kt", i = {}, l = {1581}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15894o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ i f15895p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k<Float> f15896q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, k<Float> kVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f15895p = iVar;
            this.f15896q = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f15895p, this.f15896q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15894o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = this.f15895p;
                k<Float> kVar = this.f15896q;
                this.f15894o = 1;
                if (iVar.q(kVar, this) == coroutine_suspended) {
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

    public /* synthetic */ z1(i iVar, boolean z5, int i6, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, z5, i6, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final long b3() {
        return ((n) this.center.getValue()).getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float c3() {
        d dVarL = z2.k.l(this);
        return (dVarL.T1(th.f15206h) * dVarL.r1(this.state.u())) / dVarL.r1(x0.f18967a.b());
    }

    private final void d3(long j6) {
        this.center.setValue(n.c(j6));
    }

    @Override // z2.x1
    public void d1(@NotNull o pointerEvent, @NotNull q pass, long bounds) {
        this.pointerInputTapNode.d1(pointerEvent, pass, bounds);
        this.pointerInputDragNode.d1(pointerEvent, pass, bounds);
    }

    public final void e3(@NotNull i state, boolean autoSwitchToMinute, int selection, @NotNull k<Float> animationSpec) {
        this.state = state;
        this.autoSwitchToMinute = autoSwitchToMinute;
        this.animationSpec = animationSpec;
        if (bi.f(this.selection, selection)) {
            return;
        }
        this.selection = selection;
        i.d(l2(), (CoroutineContext) null, (r0) null, new c(state, animationSpec, null), 3, (Object) null);
    }

    @Override // z2.d0
    public void t(long size) {
        d3(s.b(size));
        this.state.C(z2.k.l(this).v0((int) (size >> 32)));
    }

    @Override // z2.x1
    public void t0() {
        this.pointerInputTapNode.t0();
        this.pointerInputDragNode.t0();
    }

    private z1(i iVar, boolean z5, int i6, k<Float> kVar) {
        this.state = iVar;
        this.autoSwitchToMinute = z5;
        this.selection = i6;
        this.animationSpec = kVar;
        this.center = q4.d(n.c(n.INSTANCE.b()), null, 2, null);
        this.pointerInputTapNode = (v0) M2(t0.a(new b()));
        this.pointerInputDragNode = (v0) M2(t0.a(new a()));
    }
}
