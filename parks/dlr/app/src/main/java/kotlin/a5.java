package kotlin;

import a0.k;
import a0.v2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.g1;
import h2.e;
import j2.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.e2;
import p001d0.j1;
import p002g3.u;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import t2.j0;
import t2.t0;
import v1.v;
import x1.z;
import x2.d0;
import x3.b;
import x3.r;
import x3.y;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aG\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0086\u0001\u0010\u001e\u001a\u00020\r2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!\u001a-\u0010%\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010$\u001a\u00020\u0006H\u0003¢\u0006\u0004\b%\u0010&\u001a#\u0010,\u001a\u00020+2\n\u0010(\u001a\u0006\u0012\u0002\b\u00030'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-\"\u0014\u00100\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u0014\u00104\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/¨\u00066²\u0006\f\u00105\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lc1/h5;", "initialValue", "La0/k;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "skipHalfExpanded", "Lc1/g5;", "H", "(Lc1/h5;La0/k;Lkotlin/jvm/functions/Function1;ZLn1/m;II)Lc1/g5;", "Landroidx/compose/foundation/layout/f0;", "", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/e;", "modifier", "sheetState", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/x1;", "sheetShape", "Lx3/h;", "sheetElevation", "Landroidx/compose/ui/graphics/i0;", "sheetBackgroundColor", "sheetContentColor", "scrimColor", "Lkotlin/Function0;", "content", "p", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e;Lc1/g5;ZLandroidx/compose/ui/graphics/x1;FJJJLkotlin/jvm/functions/Function2;Ln1/m;II)V", "E", "(Landroidx/compose/ui/e;Lc1/g5;)Landroidx/compose/ui/e;", "color", "onDismiss", "visible", "w", "(JLkotlin/jvm/functions/Function0;ZLn1/m;I)V", "Lc1/p;", "state", "Ld0/j1;", "orientation", "Ls2/a;", "o", "(Lc1/p;Ld0/j1;)Ls2/a;", "a", "F", "ModalBottomSheetPositionalThreshold", "b", "ModalBottomSheetVelocityThreshold", "c", "MaxModalBottomSheetWidth", "alpha", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,590:1\n1282#2,6:591\n1282#2,6:598\n1282#2,3:611\n1285#2,3:615\n1282#2,6:692\n1282#2,6:702\n1282#2,6:708\n1282#2,6:719\n1282#2,6:725\n1282#2,6:731\n75#3:597\n607#4:604\n604#4,6:605\n605#5:614\n70#6:618\n67#6,9:619\n70#6:655\n67#6,9:656\n77#6:701\n77#6:717\n79#7,6:628\n86#7,3:643\n89#7,2:652\n79#7,6:665\n86#7,3:680\n89#7,2:689\n93#7:700\n93#7:716\n347#8,9:634\n356#8:654\n347#8,9:671\n356#8:691\n357#8,2:698\n357#8,2:714\n4206#9,6:646\n4206#9,6:683\n635#10:718\n59#11:737\n59#11:739\n59#11:741\n90#12:738\n90#12:740\n90#12:742\n85#13:743\n113#14:744\n113#14:745\n113#14:746\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt\n*L\n276#1:591,6\n297#1:598,6\n354#1:611,3\n354#1:615,3\n361#1:692,6\n376#1:702,6\n395#1:708,6\n497#1:719,6\n498#1:725,6\n509#1:731,6\n279#1:597\n354#1:604\n354#1:605,6\n354#1:614\n356#1:618\n356#1:619,9\n357#1:655\n357#1:656,9\n357#1:701\n356#1:717\n356#1:628,6\n356#1:643,3\n356#1:652,2\n357#1:665,6\n357#1:680,3\n357#1:689,2\n357#1:700\n356#1:716\n356#1:634,9\n356#1:654\n357#1:671,9\n357#1:691\n357#1:698,2\n356#1:714,2\n356#1:646,6\n357#1:683,6\n491#1:718\n454#1:737\n457#1:739\n458#1:741\n454#1:738\n457#1:740\n458#1:742\n493#1:743\n587#1:744\n588#1:745\n589#1:746\n*E\n"})
public final class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f8684a = x3.h.h(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f8685b = x3.h.h(125);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f8686c = x3.h.h(640);

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"c1/a5$a", "Ls2/a;", "", "Lh2/e;", "b", "(F)J", "Lx3/y;", "c", "(J)F", "a", "available", "Ls2/e;", "source", "P1", "(JI)J", "consumed", "g0", "(JJI)J", "E0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,590:1\n30#2:591\n53#3,3:592\n60#3:596\n70#3:599\n65#4:595\n69#4:598\n22#5:597\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n575#1:591\n575#1:592,3\n584#1:596\n584#1:599\n584#1:595\n584#1:598\n584#1:597\n*E\n"})
    public static final class a implements s2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p<?> f8687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j1 f8688b;

        /* JADX INFO: renamed from: c1.a5$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "ModalBottomSheet.kt", i = {0}, l = {570}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
        static final class C0113a extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            long f8689o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f8690p;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f8692r;

            C0113a(Continuation<? super C0113a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.f8690p = obj;
                this.f8692r |= androidx.customview.widget.a.INVALID_ID;
                return a.this.M(0L, 0L, this);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "ModalBottomSheet.kt", i = {0}, l = {561}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"})
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            long f8693o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f8694p;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f8696r;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.f8694p = obj;
                this.f8696r |= androidx.customview.widget.a.INVALID_ID;
                return a.this.E0(0L, this);
            }
        }

        a(p<?> pVar, j1 j1Var) {
            this.f8687a = pVar;
            this.f8688b = j1Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j6) {
            return Float.intBitsToFloat((int) (this.f8688b == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
        }

        private final long b(float f6) {
            j1 j1Var = this.f8688b;
            float f7 = j1Var == j1.Horizontal ? f6 : 0.0f;
            if (j1Var != j1.Vertical) {
                f6 = 0.0f;
            }
            return h2.e.e((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32));
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j6) {
            return this.f8688b == j1.Horizontal ? y.h(j6) : y.i(j6);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // s2.a
        public Object E0(long j6, Continuation<? super y> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i6 = bVar.f8696r;
                if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    bVar.f8696r = i6 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            Object obj = bVar.f8694p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = bVar.f8696r;
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                float fC = c(j6);
                float fE = this.f8687a.E();
                if (fC >= 0.0f || fE <= this.f8687a.r().e()) {
                    j6 = y.INSTANCE.a();
                } else {
                    p<?> pVar = this.f8687a;
                    bVar.f8693o = j6;
                    bVar.f8696r = 1;
                    if (pVar.K(fC, bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = bVar.f8693o;
                ResultKt.throwOnFailure(obj);
            }
            return y.b(j6);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // s2.a
        public Object M(long j6, long j7, Continuation<? super y> continuation) {
            C0113a c0113a;
            if (continuation instanceof C0113a) {
                c0113a = (C0113a) continuation;
                int i6 = c0113a.f8692r;
                if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    c0113a.f8692r = i6 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    c0113a = new C0113a(continuation);
                }
            } else {
                c0113a = new C0113a(continuation);
            }
            Object obj = c0113a.f8690p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = c0113a.f8692r;
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                p<?> pVar = this.f8687a;
                float fC = c(j7);
                c0113a.f8689o = j7;
                c0113a.f8692r = 1;
                if (pVar.K(fC, c0113a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j7 = c0113a.f8689o;
                ResultKt.throwOnFailure(obj);
            }
            return y.b(j7);
        }

        @Override // s2.a
        public long P1(long available, int source) {
            float fA = a(available);
            return (fA >= 0.0f || !s2.e.e(source, s2.e.INSTANCE.c())) ? h2.e.INSTANCE.c() : b(this.f8687a.q(fA));
        }

        @Override // s2.a
        public long g0(long consumed, long available, int source) {
            return s2.e.e(source, s2.e.INSTANCE.c()) ? b(this.f8687a.q(a(available))) : h2.e.INSTANCE.c();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8697o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g5 f8698p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g5 g5Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8698p = g5Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f8698p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8697o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                g5 g5Var = this.f8698p;
                this.f8697o = 1;
                if (g5Var.m(this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8699o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g5 f8700p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g5 g5Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8700p = g5Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f8700p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8699o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                g5 g5Var = this.f8700p;
                this.f8699o = 1;
                if (g5Var.m(this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", f = "ModalBottomSheet.kt", i = {}, l = {414}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8701o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g5 f8702p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(g5 g5Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f8702p = g5Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f8702p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8701o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                g5 g5Var = this.f8702p;
                this.f8701o = 1;
                if (g5Var.g(this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", f = "ModalBottomSheet.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8703o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g5 f8704p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g5 g5Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8704p = g5Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f8704p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8703o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                g5 g5Var = this.f8704p;
                this.f8703o = 1;
                if (g5Var.l(this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt$ModalBottomSheetLayout$1$4\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,590:1\n87#2:591\n83#2,10:592\n94#2:632\n79#3,6:602\n86#3,3:617\n89#3,2:626\n93#3:631\n347#4,9:608\n356#4,3:628\n4206#5,6:620\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt$ModalBottomSheetLayout$1$4\n*L\n439#1:591\n439#1:592,10\n439#1:632\n439#1:602,6\n439#1:617,3\n439#1:626,2\n439#1:631\n439#1:608,9\n439#1:628,3\n439#1:620,6\n*E\n"})
    static final class f implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f8705a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f8705a = function3;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1557535116, i6, -1, "androidx.compose.material.ModalBottomSheetLayout.<anonymous>.<anonymous> (ModalBottomSheet.kt:438)");
            }
            Function3<f0, m, Integer, Unit> function3 = this.f8705a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarA = c0.a(j.f3637a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            function3.invoke(g0.f3571a, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f8706a;

        g(Function0<Unit> function0) {
            this.f8706a = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(Function0 function0, h2.e eVar) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final Function0<Unit> function0 = this.f8706a;
            Object objK = e2.k(j0Var, null, null, null, new Function1() { // from class: c1.b5
                public final Object invoke(Object obj) {
                    return a5.g.b(function0, (e) obj);
                }
            }, continuation, 7, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8707a;

        static {
            int[] iArr = new int[h5.values().length];
            try {
                iArr[h5.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h5.HalfExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h5.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8707a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(long j6, v4 v4Var, j2.f fVar) {
        j2.f.O1(fVar, j6, 0L, 0L, RangesKt.coerceIn(x(v4Var), 0.0f, 1.0f), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(long j6, Function0 function0, boolean z5, int i6, m mVar, int i7) {
        w(j6, function0, z5, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final androidx.compose.ui.e E(androidx.compose.ui.e eVar, final g5 g5Var) {
        return androidx.compose.material.a.h(eVar, g5Var.h(), j1.Vertical, new Function2() { // from class: c1.y4
            public final Object invoke(Object obj, Object obj2) {
                return a5.F(g5Var, (r) obj, (b) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Pair F(final g5 g5Var, final r rVar, x3.b bVar) throws NoWhenBranchMatchedException {
        final float fK = x3.b.k(bVar.getValue());
        i1 i1VarA = androidx.compose.material.a.a(new Function1() { // from class: c1.q4
            public final Object invoke(Object obj) {
                return a5.G(fK, g5Var, rVar, (j1) obj);
            }
        });
        boolean z5 = g5Var.h().r().getSize() > 0;
        h5 h5VarI = g5Var.i();
        if (z5 || !i1VarA.d(h5VarI)) {
            int i6 = h.f8707a[g5Var.k().ordinal()];
            if (i6 == 1) {
                h5VarI = h5.Hidden;
            } else {
                if (i6 != 2 && i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                h5 h5Var = h5.HalfExpanded;
                if (!i1VarA.d(h5Var)) {
                    h5Var = h5.Expanded;
                    if (!i1VarA.d(h5Var)) {
                        h5Var = h5.Hidden;
                    }
                }
                h5VarI = h5Var;
            }
        }
        return TuplesKt.to(i1VarA, h5VarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(float f6, g5 g5Var, r rVar, j1 j1Var) {
        j1Var.a(h5.Hidden, f6);
        float f7 = f6 / 2.0f;
        if (!g5Var.n() && ((int) (rVar.getPackedValue() & 4294967295L)) > f7) {
            j1Var.a(h5.HalfExpanded, f7);
        }
        if (((int) (rVar.getPackedValue() & 4294967295L)) != 0) {
            j1Var.a(h5.Expanded, Math.max(0.0f, f6 - ((int) (rVar.getPackedValue() & 4294967295L))));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public static final g5 H(@NotNull final h5 h5Var, @Nullable k<Float> kVar, @Nullable Function1<? super h5, Boolean> function1, boolean z5, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 2) != 0) {
            kVar = l4.f9338a.a();
        }
        final k<Float> kVar2 = kVar;
        if ((i7 & 4) != 0) {
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: c1.m4
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(a5.I((h5) obj));
                    }
                };
                mVar.G(objN);
            }
            function1 = (Function1) objN;
        }
        final Function1<? super h5, Boolean> function2 = function1;
        final boolean z6 = (i7 & 8) != 0 ? false : z5;
        if (w.P()) {
            w.Y(-126412120, i6, -1, "androidx.compose.material.rememberModalBottomSheetState (ModalBottomSheet.kt:277)");
        }
        final x3.d dVar = (x3.d) mVar.l(g1.f());
        mVar.R(-1222943993, h5Var);
        Object[] objArr = {h5Var, kVar2, Boolean.valueOf(z6), function2, dVar};
        z<g5, ?> zVarC = g5.f9018d.c(kVar2, function2, z6, dVar);
        boolean z7 = true;
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && mVar.w(h5Var.ordinal())) || (i6 & 6) == 4) | mVar.changed(dVar) | ((((i6 & 896) ^ 384) > 256 && mVar.changed(function2)) || (i6 & 384) == 256) | mVar.P(kVar2);
        if ((((i6 & 7168) ^ 3072) <= 2048 || !mVar.t(z6)) && (i6 & 3072) != 2048) {
            z7 = false;
        }
        boolean z8 = zChanged | z7;
        Object objN2 = mVar.N();
        if (z8 || objN2 == m.INSTANCE.a()) {
            Object obj = new Function0() { // from class: c1.r4
                public final Object invoke() {
                    return a5.J(h5Var, dVar, function2, kVar2, z6);
                }
            };
            mVar.G(obj);
            objN2 = obj;
        }
        g5 g5Var = (g5) x1.h.i(objArr, zVarC, (Function0) objN2, mVar, 0);
        mVar.W();
        if (w.P()) {
            w.X();
        }
        return g5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(h5 h5Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g5 J(h5 h5Var, x3.d dVar, Function1 function1, k kVar, boolean z5) {
        return new g5(h5Var, dVar, function1, kVar, z5);
    }

    private static final s2.a o(p<?> pVar, j1 j1Var) {
        return new a(pVar, j1Var);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0110  */
    /* JADX WARN: Code duplicated, block: B:103:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x011d  */
    /* JADX WARN: Code duplicated, block: B:110:0x012c  */
    /* JADX WARN: Code duplicated, block: B:111:0x012e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0137  */
    /* JADX WARN: Code duplicated, block: B:140:0x018d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x018f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0192  */
    /* JADX WARN: Code duplicated, block: B:145:0x0198  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:159:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0202  */
    /* JADX WARN: Code duplicated, block: B:168:0x021c  */
    /* JADX WARN: Code duplicated, block: B:171:0x022f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0241  */
    /* JADX WARN: Code duplicated, block: B:177:0x0274  */
    /* JADX WARN: Code duplicated, block: B:180:0x0280  */
    /* JADX WARN: Code duplicated, block: B:181:0x0284  */
    /* JADX WARN: Code duplicated, block: B:184:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:192:0x0300  */
    /* JADX WARN: Code duplicated, block: B:193:0x0304  */
    /* JADX WARN: Code duplicated, block: B:196:0x0325  */
    /* JADX WARN: Code duplicated, block: B:198:0x0333  */
    /* JADX WARN: Code duplicated, block: B:201:0x0362  */
    /* JADX WARN: Code duplicated, block: B:203:0x0368  */
    /* JADX WARN: Code duplicated, block: B:206:0x037e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0380  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:212:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:214:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:216:0x03df  */
    /* JADX WARN: Code duplicated, block: B:219:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:222:0x0403  */
    /* JADX WARN: Code duplicated, block: B:225:0x0423  */
    /* JADX WARN: Code duplicated, block: B:227:0x0438  */
    /* JADX WARN: Code duplicated, block: B:229:0x043e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0453  */
    /* JADX WARN: Code duplicated, block: B:234:0x0499  */
    /* JADX WARN: Code duplicated, block: B:236:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:239:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX WARN: Code duplicated, block: B:99:0x010d  */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void p(@NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable androidx.compose.ui.e eVar, @Nullable g5 g5Var, boolean z5, @Nullable x1 x1Var, float f6, long j6, long j7, long j8, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        g5 g5Var2;
        int i9;
        boolean z6;
        int i10;
        x1 x1Var2;
        float f7;
        long j9;
        int i11;
        int i12;
        int i13;
        boolean z7;
        final androidx.compose.ui.e eVar2;
        final g5 g5Var3;
        final long j10;
        final boolean z8;
        final x1 x1Var3;
        final float f8;
        final long j11;
        final long j12;
        w3 w3VarC;
        boolean z9;
        final g5 g5VarH;
        x1 large;
        float fB;
        long jN;
        long jD;
        x1 x1Var4;
        float f9;
        long j13;
        long j14;
        long jC;
        int i14;
        int i15;
        ?? r6;
        Object objN;
        m.Companion companion;
        final p0 p0Var;
        j1 j1Var;
        int iA;
        Function0<z2.g> function0A;
        m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        androidx.compose.ui.e eVarF;
        int iA2;
        Function0<z2.g> function0A2;
        m mVarA2;
        Function2<z2.g, Integer, Unit> function2B2;
        boolean zP;
        Object objN2;
        h5 h5VarA;
        h5 h5Var;
        boolean z10;
        androidx.compose.ui.e eVarB;
        boolean z11;
        boolean zP2;
        Object objN3;
        boolean zChanged;
        Object objN4;
        boolean z12;
        int i16;
        int i17;
        int i18;
        m mVarA3 = mVar.A(-336264970);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA3.P(function3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i19 = i7 & 2;
        if (i19 == 0) {
            if ((i6 & 48) == 0) {
                i8 |= mVarA3.changed(eVar) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    g5Var2 = g5Var;
                    int i20 = mVarA3.P(g5Var2) ? 256 : 128;
                    i8 |= i20;
                } else {
                    g5Var2 = g5Var;
                }
                i8 |= i20;
            } else {
                g5Var2 = g5Var;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                i8 |= 3072;
                z6 = z5;
            } else {
                z6 = z5;
                if ((i6 & 3072) == 0) {
                    if (mVarA3.t(z6)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
            }
            if ((i6 & 24576) == 0) {
                x1Var2 = x1Var;
                if ((i7 & 16) == 0 || !mVarA3.changed(x1Var2)) {
                    i18 = 8192;
                } else {
                    i18 = 16384;
                }
                i8 |= i18;
            } else {
                x1Var2 = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    f7 = f6;
                    int i21 = mVarA3.u(f7) ? 131072 : 65536;
                    i8 |= i21;
                } else {
                    f7 = f6;
                }
                i8 |= i21;
            } else {
                f7 = f6;
            }
            if ((i6 & 1572864) == 0) {
                j9 = j6;
                if ((i7 & 64) == 0 || !mVarA3.x(j9)) {
                    i17 = 524288;
                } else {
                    i17 = 1048576;
                }
                i8 |= i17;
            } else {
                j9 = j6;
            }
            if ((12582912 & i6) != 0) {
                if ((i7 & 128) == 0 || !mVarA3.x(j7)) {
                    i16 = 4194304;
                } else {
                    i16 = 8388608;
                }
                i8 |= i16;
            }
            if ((100663296 & i6) == 0) {
                if ((i7 & 256) == 0) {
                    i11 = i19;
                    int i22 = mVarA3.x(j8) ? 67108864 : 33554432;
                    i8 |= i22;
                } else {
                    i11 = i19;
                }
                i8 |= i22;
            } else {
                i11 = i19;
            }
            if ((i7 & 512) != 0) {
                i8 |= 805306368;
            } else if ((i6 & 805306368) == 0) {
                if (mVarA3.P(function2)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i8 |= i12;
            }
            i13 = i8;
            if ((306783379 & i13) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA3.e(z7, i13 & 1)) {
                mVarA3.Q();
                if ((i6 & 1) != 0 || mVarA3.p()) {
                    if (i11 != 0) {
                        eVar = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar = eVar;
                    }
                    if ((i7 & 4) != 0) {
                        z9 = false;
                        g5VarH = H(h5.Hidden, null, null, false, mVarA3, 6, 14);
                        i13 &= -897;
                    } else {
                        z9 = false;
                        g5VarH = g5Var2;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 16) != 0) {
                        large = z3.f10204a.b(mVarA3, 6).getLarge();
                        i13 &= -57345;
                    } else {
                        large = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        fB = l4.f9338a.b();
                        i13 &= -458753;
                    } else {
                        fB = f6;
                    }
                    if ((i7 & 64) != 0) {
                        jN = z3.f10204a.a(mVarA3, 6).n();
                        i13 &= -3670017;
                    } else {
                        jN = j9;
                    }
                    if ((i7 & 128) != 0) {
                        jD = n0.d(jN, mVarA3, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jD = j7;
                    }
                    if ((i7 & 256) != 0) {
                        x1Var4 = large;
                        f9 = fB;
                        jC = l4.f9338a.c(mVarA3, z9 ? 1 : 0);
                        i14 = i13 & (-234881025);
                        j13 = jN;
                        j14 = jD;
                        i15 = -336264970;
                        r6 = z9;
                    } else {
                        x1Var4 = large;
                        f9 = fB;
                        j13 = jN;
                        j14 = jD;
                        z12 = z9;
                    }
                    androidx.compose.ui.e eVar3 = eVar;
                    mVarA3.H();
                    if (w.P()) {
                        w.Y(i15, i14, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:352)");
                    }
                    objN = mVarA3.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                        mVarA3.G(objN);
                    }
                    p0Var = (p0) objN;
                    j1Var = j1.Vertical;
                    b2.e.Companion companion2 = b2.e.INSTANCE;
                    d0 d0VarI = q.i(companion2.o(), r6);
                    iA = p008n1.h.a(mVarA3, r6);
                    i0 i0VarF = mVarA3.f();
                    long j15 = jC;
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVar3);
                    z2.g.Companion companion3 = z2.g.INSTANCE;
                    function0A = companion3.a();
                    if (mVarA3.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.getInserting()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI, companion3.e());
                    z4.b(mVarA, i0VarF, companion3.g());
                    function2B = companion3.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE, companion3.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                    eVarF = androidx.compose.ui.e.INSTANCE;
                    int i23 = i14;
                    androidx.compose.ui.e eVarF2 = i3.f(eVarF, 0.0f, 1, null);
                    d0 d0VarI2 = q.i(companion2.o(), false);
                    iA2 = p008n1.h.a(mVarA3, 0);
                    i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarF2);
                    function0A2 = companion3.a();
                    if (mVarA3.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.getInserting()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarI2, companion3.e());
                    z4.b(mVarA2, i0VarF2, companion3.g());
                    function2B2 = companion3.b();
                    if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                        mVarA2.G(Integer.valueOf(iA2));
                        mVarA2.c(Integer.valueOf(iA2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, companion3.f());
                    function2.invoke(mVarA3, Integer.valueOf((i23 >> 27) & 14));
                    zP = mVarA3.P(g5VarH) | mVarA3.P(p0Var);
                    objN2 = mVarA3.N();
                    if (zP || objN2 == companion.a()) {
                        objN2 = new Function0() { // from class: c1.s4
                            public final Object invoke() {
                                return a5.u(g5VarH, p0Var);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    Function0 function0 = (Function0) objN2;
                    h5VarA = g5VarH.h().A();
                    h5Var = h5.Hidden;
                    if (h5VarA != h5Var) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    w(j15, function0, z10, mVarA3, (i23 >> 24) & 14);
                    mVarA3.i();
                    androidx.compose.ui.e eVarH = i3.h(i3.y(wVar.h(eVarF, companion2.m()), 0.0f, f8686c, 1, null), 0.0f, 1, null);
                    if (z6) {
                        mVarA3.s(351375666);
                        zChanged = mVarA3.changed(g5VarH.h());
                        objN4 = mVarA3.N();
                        if (zChanged || objN4 == companion.a()) {
                            objN4 = o(g5VarH.h(), j1Var);
                            mVarA3.G(objN4);
                        }
                        eVarB = androidx.compose.ui.input.nestedscroll.a.b(eVarF, (s2.a) objN4, null, 2, null);
                        mVarA3.q();
                    } else {
                        mVarA3.s(1258275768);
                        mVarA3.q();
                        eVarB = eVarF;
                    }
                    androidx.compose.ui.e eVarE3 = E(eVarH.then(eVarB), g5VarH);
                    p<h5> pVarH = g5VarH.h();
                    if (z6 || g5VarH.h().v() == h5Var) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    androidx.compose.ui.e eVarE4 = androidx.compose.material.a.e(eVarE3, pVarH, j1Var, z11, false, null, false, 56, null);
                    if (z6) {
                        mVarA3.s(352377090);
                        zP2 = mVarA3.P(g5VarH) | mVarA3.P(p0Var);
                        objN3 = mVarA3.N();
                        if (zP2 || objN3 == companion.a()) {
                            objN3 = new Function1() { // from class: c1.t4
                                public final Object invoke(Object obj) {
                                    return a5.q(g5VarH, p0Var, (p002g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        eVarF = u.f(eVarF, false, (Function1) objN3, 1, null);
                        mVarA3.q();
                    } else {
                        mVarA3.s(1258354200);
                        mVarA3.q();
                    }
                    int i24 = i23 >> 12;
                    v7.c(eVarE4.then(eVarF), x1Var4, j13, j14, null, f9, v.e(-1557535116, true, new f(function3), mVarA3, 54), mVarA3, ((i23 >> 9) & 112) | 1572864 | (i24 & 896) | (i24 & 7168) | (i23 & 458752), 16);
                    mVarA3.i();
                    if (w.P()) {
                        w.X();
                    }
                    g5Var3 = g5VarH;
                    z8 = z6;
                    x1Var3 = x1Var4;
                    j10 = j13;
                    j11 = j14;
                    f8 = f9;
                    j12 = j15;
                    eVar2 = eVar3;
                } else {
                    mVarA3.n();
                    if ((i7 & 4) != 0) {
                        i13 &= -897;
                    }
                    if ((i7 & 16) != 0) {
                        i13 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        i13 &= -458753;
                    }
                    if ((i7 & 64) != 0) {
                        i13 &= -3670017;
                    }
                    if ((i7 & 128) != 0) {
                        i13 &= -29360129;
                    }
                    if ((i7 & 256) != 0) {
                        i13 &= -234881025;
                    }
                    j14 = j7;
                    z12 = false;
                    g5VarH = g5Var2;
                    f9 = f7;
                    j13 = j9;
                    x1Var4 = x1Var2;
                }
                i15 = -336264970;
                jC = j8;
                i14 = i13;
                r6 = z12;
                androidx.compose.ui.e eVar4 = eVar;
                mVarA3.H();
                if (w.P()) {
                    w.Y(i15, i14, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:352)");
                }
                objN = mVarA3.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                    mVarA3.G(objN);
                }
                p0Var = (p0) objN;
                j1Var = j1.Vertical;
                b2.e.Companion companion4 = b2.e.INSTANCE;
                d0 d0VarI3 = q.i(companion4.o(), r6);
                iA = p008n1.h.a(mVarA3, r6);
                i0 i0VarF3 = mVarA3.f();
                long j16 = jC;
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVar4);
                z2.g.Companion companion5 = z2.g.INSTANCE;
                function0A = companion5.a();
                if (mVarA3.B() == null) {
                    p008n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.getInserting()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI3, companion5.e());
                z4.b(mVarA, i0VarF3, companion5.g());
                function2B = companion5.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE5, companion5.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                eVarF = androidx.compose.ui.e.INSTANCE;
                int i25 = i14;
                androidx.compose.ui.e eVarF3 = i3.f(eVarF, 0.0f, 1, null);
                d0 d0VarI4 = q.i(companion4.o(), false);
                iA2 = p008n1.h.a(mVarA3, 0);
                i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarF3);
                function0A2 = companion5.a();
                if (mVarA3.B() == null) {
                    p008n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.getInserting()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarI4, companion5.e());
                z4.b(mVarA2, i0VarF4, companion5.g());
                function2B2 = companion5.b();
                if (mVarA2.getInserting()) {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iA2));
                    mVarA2.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA2, eVarE6, companion5.f());
                function2.invoke(mVarA3, Integer.valueOf((i25 >> 27) & 14));
                zP = mVarA3.P(g5VarH) | mVarA3.P(p0Var);
                objN2 = mVarA3.N();
                if (zP) {
                    objN2 = new Function0() { // from class: c1.s4
                        public final Object invoke() {
                            return a5.u(g5VarH, p0Var);
                        }
                    };
                    mVarA3.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: c1.s4
                        public final Object invoke() {
                            return a5.u(g5VarH, p0Var);
                        }
                    };
                    mVarA3.G(objN2);
                }
                Function0 function1 = (Function0) objN2;
                h5VarA = g5VarH.h().A();
                h5Var = h5.Hidden;
                if (h5VarA != h5Var) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                w(j16, function1, z10, mVarA3, (i25 >> 24) & 14);
                mVarA3.i();
                androidx.compose.ui.e eVarH2 = i3.h(i3.y(wVar2.h(eVarF, companion4.m()), 0.0f, f8686c, 1, null), 0.0f, 1, null);
                if (z6) {
                    mVarA3.s(351375666);
                    zChanged = mVarA3.changed(g5VarH.h());
                    objN4 = mVarA3.N();
                    if (zChanged) {
                        objN4 = o(g5VarH.h(), j1Var);
                        mVarA3.G(objN4);
                    } else {
                        objN4 = o(g5VarH.h(), j1Var);
                        mVarA3.G(objN4);
                    }
                    eVarB = androidx.compose.ui.input.nestedscroll.a.b(eVarF, (s2.a) objN4, null, 2, null);
                    mVarA3.q();
                } else {
                    mVarA3.s(1258275768);
                    mVarA3.q();
                    eVarB = eVarF;
                }
                androidx.compose.ui.e eVarE7 = E(eVarH2.then(eVarB), g5VarH);
                p<h5> pVarH2 = g5VarH.h();
                if (z6) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                androidx.compose.ui.e eVarE8 = androidx.compose.material.a.e(eVarE7, pVarH2, j1Var, z11, false, null, false, 56, null);
                if (z6) {
                    mVarA3.s(352377090);
                    zP2 = mVarA3.P(g5VarH) | mVarA3.P(p0Var);
                    objN3 = mVarA3.N();
                    if (zP2) {
                        objN3 = new Function1() { // from class: c1.t4
                            public final Object invoke(Object obj) {
                                return a5.q(g5VarH, p0Var, (p002g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: c1.t4
                            public final Object invoke(Object obj) {
                                return a5.q(g5VarH, p0Var, (p002g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    eVarF = u.f(eVarF, false, (Function1) objN3, 1, null);
                    mVarA3.q();
                } else {
                    mVarA3.s(1258354200);
                    mVarA3.q();
                }
                int i26 = i25 >> 12;
                v7.c(eVarE8.then(eVarF), x1Var4, j13, j14, null, f9, v.e(-1557535116, true, new f(function3), mVarA3, 54), mVarA3, ((i25 >> 9) & 112) | 1572864 | (i26 & 896) | (i26 & 7168) | (i25 & 458752), 16);
                mVarA3.i();
                if (w.P()) {
                    w.X();
                }
                g5Var3 = g5VarH;
                z8 = z6;
                x1Var3 = x1Var4;
                j10 = j13;
                j11 = j14;
                f8 = f9;
                j12 = j16;
                eVar2 = eVar4;
            } else {
                mVarA3.n();
                eVar2 = eVar;
                g5Var3 = g5Var2;
                j10 = j9;
                z8 = z6;
                x1Var3 = x1Var2;
                f8 = f6;
                j11 = j7;
                j12 = j8;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.u4
                    public final Object invoke(Object obj, Object obj2) {
                        return a5.v(function3, eVar2, g5Var3, z8, x1Var3, f8, j10, j11, j12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                g5Var2 = g5Var;
                if (mVarA3.P(g5Var2)) {
                }
                i8 |= i20;
            } else {
                g5Var2 = g5Var;
            }
            i8 |= i20;
        } else {
            g5Var2 = g5Var;
        }
        i9 = i7 & 8;
        if (i9 != 0) {
            i8 |= 3072;
            z6 = z5;
        } else {
            z6 = z5;
            if ((i6 & 3072) == 0) {
                if (mVarA3.t(z6)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
        }
        if ((i6 & 24576) == 0) {
            x1Var2 = x1Var;
            if ((i7 & 16) == 0) {
                i18 = 8192;
            } else {
                i18 = 8192;
            }
            i8 |= i18;
        } else {
            x1Var2 = x1Var;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                f7 = f6;
                if (mVarA3.u(f7)) {
                }
                i8 |= i21;
            } else {
                f7 = f6;
            }
            i8 |= i21;
        } else {
            f7 = f6;
        }
        if ((i6 & 1572864) == 0) {
            j9 = j6;
            if ((i7 & 64) == 0) {
                i17 = 524288;
            } else {
                i17 = 524288;
            }
            i8 |= i17;
        } else {
            j9 = j6;
        }
        if ((12582912 & i6) != 0) {
            if ((i7 & 128) == 0) {
                i16 = 4194304;
            } else {
                i16 = 4194304;
            }
            i8 |= i16;
        }
        if ((100663296 & i6) == 0) {
            if ((i7 & 256) == 0) {
                i11 = i19;
                if (mVarA3.x(j8)) {
                }
                i8 |= i22;
            } else {
                i11 = i19;
            }
            i8 |= i22;
        } else {
            i11 = i19;
        }
        if ((i7 & 512) != 0) {
            i8 |= 805306368;
        } else if ((i6 & 805306368) == 0) {
            if (mVarA3.P(function2)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i8 |= i12;
        }
        i13 = i8;
        if ((306783379 & i13) != 306783378) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA3.e(z7, i13 & 1)) {
            mVarA3.Q();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    eVar = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar = eVar;
                }
                if ((i7 & 4) != 0) {
                    z9 = false;
                    g5VarH = H(h5.Hidden, null, null, false, mVarA3, 6, 14);
                    i13 &= -897;
                } else {
                    z9 = false;
                    g5VarH = g5Var2;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 16) != 0) {
                    large = z3.f10204a.b(mVarA3, 6).getLarge();
                    i13 &= -57345;
                } else {
                    large = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    fB = l4.f9338a.b();
                    i13 &= -458753;
                } else {
                    fB = f6;
                }
                if ((i7 & 64) != 0) {
                    jN = z3.f10204a.a(mVarA3, 6).n();
                    i13 &= -3670017;
                } else {
                    jN = j9;
                }
                if ((i7 & 128) != 0) {
                    jD = n0.d(jN, mVarA3, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    x1Var4 = large;
                    f9 = fB;
                    jC = l4.f9338a.c(mVarA3, z9 ? 1 : 0);
                    i14 = i13 & (-234881025);
                    j13 = jN;
                    j14 = jD;
                    i15 = -336264970;
                    r6 = z9;
                } else {
                    x1Var4 = large;
                    f9 = fB;
                    j13 = jN;
                    j14 = jD;
                    z12 = z9;
                    i15 = -336264970;
                    jC = j8;
                    i14 = i13;
                    r6 = z12;
                }
            } else {
                if (i11 != 0) {
                    eVar = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar = eVar;
                }
                if ((i7 & 4) != 0) {
                    z9 = false;
                    g5VarH = H(h5.Hidden, null, null, false, mVarA3, 6, 14);
                    i13 &= -897;
                } else {
                    z9 = false;
                    g5VarH = g5Var2;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 16) != 0) {
                    large = z3.f10204a.b(mVarA3, 6).getLarge();
                    i13 &= -57345;
                } else {
                    large = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    fB = l4.f9338a.b();
                    i13 &= -458753;
                } else {
                    fB = f6;
                }
                if ((i7 & 64) != 0) {
                    jN = z3.f10204a.a(mVarA3, 6).n();
                    i13 &= -3670017;
                } else {
                    jN = j9;
                }
                if ((i7 & 128) != 0) {
                    jD = n0.d(jN, mVarA3, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jD = j7;
                }
                if ((i7 & 256) != 0) {
                    x1Var4 = large;
                    f9 = fB;
                    jC = l4.f9338a.c(mVarA3, z9 ? 1 : 0);
                    i14 = i13 & (-234881025);
                    j13 = jN;
                    j14 = jD;
                    i15 = -336264970;
                    r6 = z9;
                } else {
                    x1Var4 = large;
                    f9 = fB;
                    j13 = jN;
                    j14 = jD;
                    z12 = z9;
                    i15 = -336264970;
                    jC = j8;
                    i14 = i13;
                    r6 = z12;
                }
            }
            androidx.compose.ui.e eVar5 = eVar;
            mVarA3.H();
            if (w.P()) {
                w.Y(i15, i14, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:352)");
            }
            objN = mVarA3.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                mVarA3.G(objN);
            }
            p0Var = (p0) objN;
            j1Var = j1.Vertical;
            b2.e.Companion companion6 = b2.e.INSTANCE;
            d0 d0VarI5 = q.i(companion6.o(), r6);
            iA = p008n1.h.a(mVarA3, r6);
            i0 i0VarF5 = mVarA3.f();
            long j17 = jC;
            androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVar5);
            z2.g.Companion companion7 = z2.g.INSTANCE;
            function0A = companion7.a();
            if (mVarA3.B() == null) {
                p008n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.getInserting()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarI5, companion7.e());
            z4.b(mVarA, i0VarF5, companion7.g());
            function2B = companion7.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE9, companion7.f());
            androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
            eVarF = androidx.compose.ui.e.INSTANCE;
            int i27 = i14;
            androidx.compose.ui.e eVarF4 = i3.f(eVarF, 0.0f, 1, null);
            d0 d0VarI6 = q.i(companion6.o(), false);
            iA2 = p008n1.h.a(mVarA3, 0);
            i0 i0VarF6 = mVarA3.f();
            androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarF4);
            function0A2 = companion7.a();
            if (mVarA3.B() == null) {
                p008n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.getInserting()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarI6, companion7.e());
            z4.b(mVarA2, i0VarF6, companion7.g());
            function2B2 = companion7.b();
            if (mVarA2.getInserting()) {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA2, eVarE10, companion7.f());
            function2.invoke(mVarA3, Integer.valueOf((i27 >> 27) & 14));
            zP = mVarA3.P(g5VarH) | mVarA3.P(p0Var);
            objN2 = mVarA3.N();
            if (zP) {
                objN2 = new Function0() { // from class: c1.s4
                    public final Object invoke() {
                        return a5.u(g5VarH, p0Var);
                    }
                };
                mVarA3.G(objN2);
            } else {
                objN2 = new Function0() { // from class: c1.s4
                    public final Object invoke() {
                        return a5.u(g5VarH, p0Var);
                    }
                };
                mVarA3.G(objN2);
            }
            Function0 function4 = (Function0) objN2;
            h5VarA = g5VarH.h().A();
            h5Var = h5.Hidden;
            if (h5VarA != h5Var) {
                z10 = true;
            } else {
                z10 = false;
            }
            w(j17, function4, z10, mVarA3, (i27 >> 24) & 14);
            mVarA3.i();
            androidx.compose.ui.e eVarH3 = i3.h(i3.y(wVar3.h(eVarF, companion6.m()), 0.0f, f8686c, 1, null), 0.0f, 1, null);
            if (z6) {
                mVarA3.s(351375666);
                zChanged = mVarA3.changed(g5VarH.h());
                objN4 = mVarA3.N();
                if (zChanged) {
                    objN4 = o(g5VarH.h(), j1Var);
                    mVarA3.G(objN4);
                } else {
                    objN4 = o(g5VarH.h(), j1Var);
                    mVarA3.G(objN4);
                }
                eVarB = androidx.compose.ui.input.nestedscroll.a.b(eVarF, (s2.a) objN4, null, 2, null);
                mVarA3.q();
            } else {
                mVarA3.s(1258275768);
                mVarA3.q();
                eVarB = eVarF;
            }
            androidx.compose.ui.e eVarE11 = E(eVarH3.then(eVarB), g5VarH);
            p<h5> pVarH3 = g5VarH.h();
            if (z6) {
                z11 = false;
            } else {
                z11 = false;
            }
            androidx.compose.ui.e eVarE12 = androidx.compose.material.a.e(eVarE11, pVarH3, j1Var, z11, false, null, false, 56, null);
            if (z6) {
                mVarA3.s(352377090);
                zP2 = mVarA3.P(g5VarH) | mVarA3.P(p0Var);
                objN3 = mVarA3.N();
                if (zP2) {
                    objN3 = new Function1() { // from class: c1.t4
                        public final Object invoke(Object obj) {
                            return a5.q(g5VarH, p0Var, (p002g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: c1.t4
                        public final Object invoke(Object obj) {
                            return a5.q(g5VarH, p0Var, (p002g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                eVarF = u.f(eVarF, false, (Function1) objN3, 1, null);
                mVarA3.q();
            } else {
                mVarA3.s(1258354200);
                mVarA3.q();
            }
            int i28 = i27 >> 12;
            v7.c(eVarE12.then(eVarF), x1Var4, j13, j14, null, f9, v.e(-1557535116, true, new f(function3), mVarA3, 54), mVarA3, ((i27 >> 9) & 112) | 1572864 | (i28 & 896) | (i28 & 7168) | (i27 & 458752), 16);
            mVarA3.i();
            if (w.P()) {
                w.X();
            }
            g5Var3 = g5VarH;
            z8 = z6;
            x1Var3 = x1Var4;
            j10 = j13;
            j11 = j14;
            f8 = f9;
            j12 = j17;
            eVar2 = eVar5;
        } else {
            mVarA3.n();
            eVar2 = eVar;
            g5Var3 = g5Var2;
            j10 = j9;
            z8 = z6;
            x1Var3 = x1Var2;
            f8 = f6;
            j11 = j7;
            j12 = j8;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.u4
                public final Object invoke(Object obj, Object obj2) {
                    return a5.v(function3, eVar2, g5Var3, z8, x1Var3, f8, j10, j11, j12, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(final g5 g5Var, final p0 p0Var, p002g3.g0 g0Var) {
        if (g5Var.o()) {
            p002g3.d0.m(g0Var, null, new Function0() { // from class: c1.z4
                public final Object invoke() {
                    return Boolean.valueOf(a5.s(g5Var, p0Var));
                }
            }, 1, null);
            if (g5Var.h().v() == h5.HalfExpanded) {
                p002g3.d0.p(g0Var, null, new Function0() { // from class: c1.n4
                    public final Object invoke() {
                        return Boolean.valueOf(a5.t(g5Var, p0Var));
                    }
                }, 1, null);
            } else if (g5Var.j()) {
                p002g3.d0.e(g0Var, null, new Function0() { // from class: c1.o4
                    public final Object invoke() {
                        return Boolean.valueOf(a5.r(g5Var, p0Var));
                    }
                }, 1, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(g5 g5Var, p0 p0Var) {
        if (!((Boolean) g5Var.h().u().invoke(h5.HalfExpanded)).booleanValue()) {
            return true;
        }
        i.d(p0Var, (CoroutineContext) null, (r0) null, new e(g5Var, null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(g5 g5Var, p0 p0Var) {
        if (!((Boolean) g5Var.h().u().invoke(h5.Hidden)).booleanValue()) {
            return true;
        }
        i.d(p0Var, (CoroutineContext) null, (r0) null, new c(g5Var, null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(g5 g5Var, p0 p0Var) {
        if (!((Boolean) g5Var.h().u().invoke(h5.Expanded)).booleanValue()) {
            return true;
        }
        i.d(p0Var, (CoroutineContext) null, (r0) null, new d(g5Var, null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(g5 g5Var, p0 p0Var) {
        if (((Boolean) g5Var.h().u().invoke(h5.Hidden)).booleanValue()) {
            i.d(p0Var, (CoroutineContext) null, (r0) null, new b(g5Var, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function3 function3, androidx.compose.ui.e eVar, g5 g5Var, boolean z5, x1 x1Var, float f6, long j6, long j7, long j8, Function2 function2, int i6, int i7, m mVar, int i8) {
        p(function3, eVar, g5Var, z5, x1Var, f6, j6, j7, j8, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void w(final long j6, final Function0<Unit> function0, final boolean z5, m mVar, final int i6) {
        int i7;
        androidx.compose.ui.e eVarE;
        m mVarA = mVar.A(-526532668);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.x(j6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z5) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(-526532668, i7, -1, "androidx.compose.material.Scrim (ModalBottomSheet.kt:489)");
            }
            if (j6 != 16) {
                mVarA.s(-714009568);
                int i8 = i7;
                final v4<Float> v4VarE = a0.e.e(z5 ? 1.0f : 0.0f, new v2(0, 0, null, 7, null), 0.0f, null, null, mVarA, 48, 28);
                final String strA = r7.a(q7.INSTANCE.b(), mVarA, 6);
                if (z5) {
                    mVarA.s(-713791669);
                    androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                    int i9 = i8 & 112;
                    boolean z6 = i9 == 32;
                    Object objN = mVarA.N();
                    if (z6 || objN == m.INSTANCE.a()) {
                        objN = new g(function0);
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarC = t0.c(companion, function0, (PointerInputEventHandler) objN);
                    boolean zChanged = (i9 == 32) | mVarA.changed(strA);
                    Object objN2 = mVarA.N();
                    if (zChanged || objN2 == m.INSTANCE.a()) {
                        objN2 = new Function1() { // from class: c1.v4
                            public final Object invoke(Object obj) {
                                return a5.y(strA, function0, (p002g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    eVarE = u.e(eVarC, true, (Function1) objN2);
                    mVarA.q();
                } else {
                    mVarA.s(-713427946);
                    mVarA.q();
                    eVarE = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen = i3.f(androidx.compose.ui.e.INSTANCE, 0.0f, 1, null).then(eVarE);
                boolean zChanged2 = mVarA.changed(v4VarE) | ((i8 & 14) == 4);
                Object objN3 = mVarA.N();
                if (zChanged2 || objN3 == m.INSTANCE.a()) {
                    objN3 = new Function1() { // from class: c1.w4
                        public final Object invoke(Object obj) {
                            return a5.A(j6, v4VarE, (f) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.foundation.w.b(eVarThen, (Function1) objN3, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-713242690);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.x4
                public final Object invoke(Object obj, Object obj2) {
                    return a5.B(j6, function0, z5, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float x(v4<Float> v4Var) {
        return v4Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, final Function0 function0, p002g3.g0 g0Var) {
        p002g3.d0.f0(g0Var, str);
        p002g3.d0.C(g0Var, null, new Function0() { // from class: c1.p4
            public final Object invoke() {
                return Boolean.valueOf(a5.z(function0));
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(Function0 function0) {
        function0.invoke();
        return true;
    }
}
