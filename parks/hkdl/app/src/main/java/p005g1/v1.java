package p005g1;

import androidx.compose.runtime.k0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.baidu.location.LocationConst;
import e2.e;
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
import p002c0.d2;
import p002c0.k1;
import p002c0.l0;
import p008k1.o1;
import q2.PointerInputChange;
import q2.j0;
import q2.o;
import q2.q;
import q2.t0;
import q2.v0;
import u3.d;
import u3.n;
import u3.s;
import w2.d0;
import w2.h;
import w2.m;
import w2.x1;
import z.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R+\u00104\u001a\u00020-2\u0006\u0010.\u001a\u00020-8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0014R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010=\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lg1/v1;", "Lw2/m;", "Lw2/x1;", "Lw2/h;", "Lw2/d0;", "Lg1/i;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "autoSwitchToMinute", "Lg1/tg;", "selection", "Lz/k;", "", "animationSpec", "<init>", "(Lg1/i;ZILz/k;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/r;", "size", "", "u", "(J)V", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "()V", "e3", "(Lg1/i;ZILz/k;)V", "c", "Lg1/i;", "d", "Z", "e", "I", "f", "Lz/k;", "g", "F", "offsetX", "h", "offsetY", "Lu3/n;", "<set-?>", "i", "Lk1/o1;", "b3", "()J", "d3", "center", "Lq2/v0;", "j", "Lq2/v0;", "pointerInputTapNode", "k", "pointerInputDragNode", "c3", "()F", "maxDist", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2144:1\n85#2:2145\n117#2,2:2146\n1#3:2148\n54#4:2149\n85#5:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode\n*L\n1491#1:2145\n1491#1:2146,2\n1553#1:2149\n1553#1:2150\n*E\n"})
public final class v1 extends m implements x1, h, d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private i state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean autoSwitchToMinute;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int selection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private k<Float> animationSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float offsetX;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float offsetY;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final o1 center;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final v0 pointerInputTapNode;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final v0 pointerInputDragNode;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: g1.v1$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", f = "TimePicker.kt", i = {}, l = {1532}, m = "invokeSuspend", n = {}, s = {})
        static final class C0199a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f15070j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ v1 f15071k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0199a(v1 v1Var, Continuation<? super C0199a> continuation) {
                super(2, continuation);
                this.f15071k = v1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0199a(this.f15071k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15070j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.f15071k.autoSwitchToMinute) {
                        this.f15071k.state.b(tg.INSTANCE.b());
                    }
                    i iVar = this.f15071k.state;
                    k<Float> kVar = this.f15071k.animationSpec;
                    this.f15070j = 1;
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

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f15072j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ v1 f15073k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ e f15074l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(v1 v1Var, e eVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f15073k = v1Var;
                this.f15074l = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f15073k, this.f15074l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                b bVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15072j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.f15073k.offsetX += Float.intBitsToFloat((int) (this.f15074l.getPackedValue() >> 32));
                    this.f15073k.offsetY += Float.intBitsToFloat((int) (this.f15074l.getPackedValue() & 4294967295L));
                    i iVar = this.f15073k.state;
                    float fY0 = lg.Y0(this.f15073k.offsetY - n.j(this.f15073k.b3()), this.f15073k.offsetX - n.i(this.f15073k.b3()));
                    k kVar = this.f15073k.animationSpec;
                    this.f15072j = 1;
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
                lg.h1(bVar.f15073k.state, bVar.f15073k.offsetX, bVar.f15073k.offsetY, bVar.f15073k.c3(), bVar.f15073k.b3());
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(v1 v1Var) {
            i.d(v1Var.l2(), (CoroutineContext) null, (r0) null, new C0199a(v1Var, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v1 v1Var, PointerInputChange pointerInputChange, e eVar) {
            i.d(v1Var.l2(), (CoroutineContext) null, (r0) null, new b(v1Var, eVar, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final v1 v1Var = v1.this;
            Function0 function0 = new Function0() { // from class: g1.t1
                public final Object invoke() {
                    return v1.a.c(v1Var);
                }
            };
            final v1 v1Var2 = v1.this;
            Object objP = l0.p(j0Var, null, function0, null, new Function2() { // from class: g1.u1
                public final Object invoke(Object obj, Object obj2) {
                    return v1.a.d(v1Var2, (PointerInputChange) obj, (e) obj2);
                }
            }, continuation, 5, null);
            return objP == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objP : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lc0/k1;", "Le2/e;", "it", "", "<anonymous>", "(Lc0/k1;Le2/e;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$1\n*L\n1504#1:2145\n1505#1:2148\n1504#1:2146\n1505#1:2149\n1504#1:2147\n1505#1:2150\n*E\n"})
        static final class a extends SuspendLambda implements Function3<k1, e, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f15076j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ long f15077k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ v1 f15078l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v1 v1Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f15078l = v1Var;
            }

            public final Object a(k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f15078l, continuation);
                aVar.f15077k = j6;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return a((k1) obj, ((e) obj2).getPackedValue(), (Continuation) obj3);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f15076j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                long j6 = this.f15077k;
                this.f15078l.offsetX = Float.intBitsToFloat((int) (j6 >> 32));
                this.f15078l.offsetY = Float.intBitsToFloat((int) (j6 & 4294967295L));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: g1.v1$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1", f = "TimePicker.kt", i = {}, l = {1509}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n*L\n1510#1:2145\n1511#1:2148\n1510#1:2146\n1511#1:2149\n1510#1:2147\n1511#1:2150\n*E\n"})
        static final class C0200b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f15079j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ v1 f15080k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ e f15081l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0200b(v1 v1Var, e eVar, Continuation<? super C0200b> continuation) {
                super(2, continuation);
                this.f15080k = v1Var;
                this.f15081l = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0200b(this.f15080k, this.f15081l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15079j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    i iVar = this.f15080k.state;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f15081l.getPackedValue() >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f15081l.getPackedValue() & 4294967295L));
                    float fC3 = this.f15080k.c3();
                    boolean z6 = this.f15080k.autoSwitchToMinute;
                    long jB3 = this.f15080k.b3();
                    k kVar = this.f15080k.animationSpec;
                    this.f15079j = 1;
                    if (lg.j1(iVar, fIntBitsToFloat, fIntBitsToFloat2, fC3, z6, jB3, kVar, this) == coroutine_suspended) {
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
        public static final Unit b(v1 v1Var, e eVar) {
            i.d(v1Var.l2(), (CoroutineContext) null, (r0) null, new C0200b(v1Var, eVar, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(v1.this, null);
            final v1 v1Var = v1.this;
            Object objK = d2.k(j0Var, null, null, aVar, new Function1() { // from class: g1.w1
                public final Object invoke(Object obj) {
                    return v1.b.b(v1Var, (e) obj);
                }
            }, continuation, 3, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ClockDialNode$updateNode$1", f = "TimePicker.kt", i = {}, l = {1581}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f15082j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ i f15083k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<Float> f15084l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, k<Float> kVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f15083k = iVar;
            this.f15084l = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f15083k, this.f15084l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15082j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = this.f15083k;
                k<Float> kVar = this.f15084l;
                this.f15082j = 1;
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

    public /* synthetic */ v1(i iVar, boolean z6, int i6, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, z6, i6, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final long b3() {
        return ((n) this.center.getValue()).getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float c3() {
        d dVarL = w2.k.l(this);
        return (dVarL.V1(lg.f13956h) * dVarL.o1(this.state.u())) / dVarL.o1(j1.v0.f18219a.b());
    }

    private final void d3(long j6) {
        this.center.setValue(n.c(j6));
    }

    @Override // w2.x1
    public void U1(o pointerEvent, q pass, long bounds) {
        this.pointerInputTapNode.U1(pointerEvent, pass, bounds);
        this.pointerInputDragNode.U1(pointerEvent, pass, bounds);
    }

    public final void e3(i state, boolean autoSwitchToMinute, int selection, k<Float> animationSpec) {
        this.state = state;
        this.autoSwitchToMinute = autoSwitchToMinute;
        this.animationSpec = animationSpec;
        if (tg.f(this.selection, selection)) {
            return;
        }
        this.selection = selection;
        i.d(l2(), (CoroutineContext) null, (r0) null, new c(state, animationSpec, null), 3, (Object) null);
    }

    @Override // w2.d0
    public void u(long size) {
        d3(s.b(size));
        this.state.C(w2.k.l(this).z0((int) (size >> 32)));
    }

    @Override // w2.x1
    public void w0() {
        this.pointerInputTapNode.w0();
        this.pointerInputDragNode.w0();
    }

    private v1(i iVar, boolean z6, int i6, k<Float> kVar) {
        this.state = iVar;
        this.autoSwitchToMinute = z6;
        this.selection = i6;
        this.animationSpec = kVar;
        this.center = k0.d(n.c(n.INSTANCE.b()), null, 2, null);
        this.pointerInputTapNode = (v0) M2(t0.a(new b()));
        this.pointerInputDragNode = (v0) M2(t0.a(new a()));
    }
}
